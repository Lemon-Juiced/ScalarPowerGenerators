package site.scalarstudios.scalarpowergens;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = ScalarPowerGenerators.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ScalarPowerGenerators.MODID, value = Dist.CLIENT)
public class ScalarPowerGeneratorsClient {
    public ScalarPowerGeneratorsClient(ModContainer container) {}

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {}
}
