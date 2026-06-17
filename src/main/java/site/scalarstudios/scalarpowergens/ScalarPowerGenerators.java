package site.scalarstudios.scalarpowergens;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import site.scalarstudios.scalarpowergens.block.SPGBlockEntities;
import site.scalarstudios.scalarpowergens.block.SPGBlocks;
import site.scalarstudios.scalarpowergens.gui.SPGMenus;
import site.scalarstudios.scalarpowergens.item.SPGCreativeTabs;
import site.scalarstudios.scalarpowergens.item.SPGItems;

@Mod(ScalarPowerGenerators.MODID)
public class ScalarPowerGenerators {
    public static final String MODID = "scalarpowergens";

    public ScalarPowerGenerators(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        // Register Items and Blocks
        SPGItems.register(modEventBus);
        SPGBlocks.register(modEventBus);

        // Register Block Entities and Menus
        SPGBlockEntities.register(modEventBus);
        SPGMenus.register(modEventBus);

        modEventBus.addListener(SPGCreativeTabs::registerTabs);

        NeoForge.EVENT_BUS.register(this);
    }

    private void commonSetup(FMLCommonSetupEvent event) {}

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {}
}
