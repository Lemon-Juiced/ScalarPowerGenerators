package site.scalarstudios.scalarpowergens.gui;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import site.scalarstudios.scalarpowergens.ScalarPowerGenerators;
import site.scalarstudios.scalarpowergens.block.generator.coal.CoalGeneratorScreen;

@EventBusSubscriber(modid = ScalarPowerGenerators.MODID, value = Dist.CLIENT)
public class SPGClientEvents {
    @SubscribeEvent
    static void onScreenRegistry(RegisterMenuScreensEvent event) {
        event.register(SPGMenus.COAL_GENERATOR_MENU.get(), CoalGeneratorScreen::new);
    }
}
