package site.scalarstudios.scalarpowergens.item;

import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import site.scalarstudios.scalarpower.item.ScalarPowerCreativeTabs;
import site.scalarstudios.scalarpowergens.block.SPGBlocks;

public class SPGCreativeTabs {
    public static void registerTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == ScalarPowerCreativeTabs.SCALAR_POWER_TAB.get()) {
            event.accept(SPGBlocks.COAL_GENERATOR.get());
        }
    }
}
