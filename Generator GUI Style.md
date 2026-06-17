# Generator GUI Style Spec
This document defines the visual style for all generator GUIs in Scalar Power: Generators.
Apply this spec when implementing a new generator screen.

## Layout
The GUI is **176 × 166 px**. It is divided into three horizontal zones:

```text
┌──────────────────────────────────────────────────────────────┐
│   Left (0–82px)    │  Center (82–94px)  │  Right (82–176px)  │
│   Input info       │   Input slot(s)    │   Output info      │
└──────────────────────────────────────────────────────────────┘
```

- **Left Zone** — Info about the input: generation rate (`X FE/t`) and time remaining on current input (`Xs`). Both centered horizontally within the 0–82px band.
- **Center Zone** — The input slot, if the generator consumes a fuel/item. Passive generators (no input) leave this empty.
- **Right Zone** — The output info: energy fraction display centered around x=134 (i.e., `ENERGY_X(130) + ENERGY_WIDTH(8)/2`).

## Left Zone — Input Info
| Element          | Y position | Centering                               | Color               |
|------------------|------------|-----------------------------------------|---------------------|
| Rate (`X FE/t`)  | `y + 34`   | `x + (82 - font.width(text)) / 2`       | `STATIC_TEXT_COLOR` |
| Time (`Xs`)      | `y + 44`   | `x + (82 - font.width(text)) / 2`       | `STATIC_TEXT_COLOR` |

- `STATIC_TEXT_COLOR = 0xFF4A4A4A`
- Rate shows `0 FE/t` when the generator is idle or storage is full.
- Time only renders when `burnTime > 0`. For passive generators with no discrete burn cycle, omit this row.

## Right Zone — Energy Fraction
Displays current energy over max energy as a visual fraction with a divider line between them.

### Positioning
- Horizontal Center: `x + 134`
- Top of Fraction: `y + 34` (Same row as the FE/t label on the left)

### Layout (Top → Bottom)
```
  1.2kFE        ← current energy, centered
  ────────      ← thin 1px horizontal divider
  20.0kFE       ← max energy, centered
```

### Text Scale
`ENERGY_TEXT_SCALE = 0.85F` applied via `graphics.pose().scale(...)`.

### Divider Width
`max(scaledWidth(currentText), scaledWidth(maxText)) / 2 + 2` pixels either side of center.

### Gradient Color
All three elements (top text, divider, bottom text) share the same computed color:

```
t = clamp(energy / capacity, 0.0, 1.0)

if t < 0.5:  r = 180,                g = round(180 * t * 2)
else:        r = round(180 * (1-t) * 2),  g = 180

color = 0xFF000000 | (r << 16) | (g << 8)
```

Gradient Stops (Approximate):
| Fill % | Color        |
|--------|--------------|
| 0%     | Dark red     |
| 25%    | Dark orange  |
| 50%    | Dark yellow  |
| 75%    | Yellow-green |
| 100%   | Dark green   |


## Number Formatting
```java
if (value >= 1000)  →  "%.1fkFE"   (e.g. "1.2kFE", "20.0kFE")
else                →  valueFE     (e.g. "500FE")
```

## Passive Generator Variation
For generators with no fuel slot (barometric, water mill, etc.):
- Omit the center input slot.
- Replace the left `Xs` burn time row with whatever passive condition info is relevant (e.g. altitude, flow level).
- All other styling (color, scale, fraction format) remains identical.
