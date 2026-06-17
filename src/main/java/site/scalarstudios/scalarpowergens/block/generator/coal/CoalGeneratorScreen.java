package site.scalarstudios.scalarpowergens.block.generator.coal;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

import java.util.Locale;

public class CoalGeneratorScreen extends AbstractContainerScreen<CoalGeneratorMenu> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("scalarpowergens", "textures/gui/coal_generator.png");

    private static final int TEXTURE_WIDTH = 256;
    private static final int TEXTURE_HEIGHT = 256;

    // Right side of GUI, same row as FE/t and burn-time text on the left
    private static final int ENERGY_CENTER_X = 134;
    private static final int ENERGY_TOP_Y = 34; // matches LEFT_INFO_Y

    private static final int STATIC_TEXT_COLOR = 0xFF4A4A4A;
    private static final float ENERGY_TEXT_SCALE = 0.85F;
    private static final int LEFT_INFO_Y = 34;

    public CoalGeneratorScreen(CoalGeneratorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 166);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int x = this.leftPos;
        int y = this.topPos;

        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x, y, 0.0F, 0.0F, this.imageWidth, this.imageHeight, TEXTURE_WIDTH, TEXTURE_HEIGHT);

        // Energy fraction display with gradient color
        int energyColor = computeEnergyColor(menu.getEnergy(), menu.getEnergyCapacity());
        String currentText = formatEnergy(menu.getEnergy());
        String maxText = formatEnergy(menu.getEnergyCapacity());

        int currentScaledW = Math.round(this.font.width(currentText) * ENERGY_TEXT_SCALE);
        int maxScaledW = Math.round(this.font.width(maxText) * ENERGY_TEXT_SCALE);
        int dividerHalfW = Math.max(currentScaledW, maxScaledW) / 2 + 2;

        int fracX = x + ENERGY_CENTER_X;
        int currentX = fracX - currentScaledW / 2;
        int maxX = fracX - maxScaledW / 2;
        int scaledLineH = Math.round(this.font.lineHeight * ENERGY_TEXT_SCALE);
        int dividerY = y + ENERGY_TOP_Y + scaledLineH + 2;
        int maxY = dividerY + 2;

        graphics.fill(fracX - dividerHalfW, dividerY, fracX + dividerHalfW, dividerY + 1, energyColor);

        graphics.pose().pushMatrix();
        graphics.pose().scale(ENERGY_TEXT_SCALE, ENERGY_TEXT_SCALE);
        graphics.text(this.font, currentText,
                Math.round(currentX / ENERGY_TEXT_SCALE), Math.round((y + ENERGY_TOP_Y) / ENERGY_TEXT_SCALE),
                energyColor, false);
        graphics.text(this.font, maxText,
                Math.round(maxX / ENERGY_TEXT_SCALE), Math.round(maxY / ENERGY_TEXT_SCALE),
                energyColor, false);
        graphics.pose().popMatrix();

        // FE/t display
        int activeFePerTick = (menu.getBurnTime() > 0 && menu.getEnergy() < menu.getEnergyCapacity())
                ? Math.min(menu.getFePerTick(), menu.getEnergyCapacity() - menu.getEnergy())
                : 0;
        String feText = activeFePerTick + " FE/t";
        int feTextX = x + (82 - this.font.width(feText)) / 2;
        graphics.text(this.font, feText, feTextX, y + LEFT_INFO_Y, STATIC_TEXT_COLOR, false);

        if (menu.getBurnTime() > 0) {
            int seconds = Math.max(1, Math.round(menu.getBurnTime() / 20.0f));
            String burnText = seconds + "s";
            int burnTextX = x + (82 - this.font.width(burnText)) / 2;
            graphics.text(this.font, burnText, burnTextX, y + 44, STATIC_TEXT_COLOR, false);
        }
    }

    // Gradient: dark red -> dark orange -> dark yellow -> dark green
    private static int computeEnergyColor(int energy, int capacity) {
        if (capacity <= 0) return 0xFF8B0000;
        float t = Math.min(1.0f, Math.max(0.0f, (float) energy / capacity));
        // Max channel value capped at 180 to keep colors dark enough to read on GUI backgrounds
        int max = 180;
        int r = t < 0.5f ? max : Math.round(max * (1.0f - t) * 2.0f);
        int g = t < 0.5f ? Math.round(max * t * 2.0f) : max;
        return 0xFF000000 | (r << 16) | (g << 8);
    }

    private static String formatEnergy(int value) {
        if (value >= 1000) {
            return String.format(Locale.ROOT, "%.1fkFE", value / 1000.0);
        }
        return value + "FE";
    }
}
