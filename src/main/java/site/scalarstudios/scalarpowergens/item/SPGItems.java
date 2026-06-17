package site.scalarstudios.scalarpowergens.item;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.scalarpowergens.ScalarPowerGenerators;

public class SPGItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ScalarPowerGenerators.MODID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
