package nothing.its.real.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DeferredRegister;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.init.Ashes1ashesModBlocks;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class Ashes1ashesModTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create((ResourceKey)Registries.CREATIVE_MODE_TAB, (String)"ashes1ashes");

    @SubscribeEvent
    public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
        if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            tabData.accept((ItemLike)((Block)Ashes1ashesModBlocks.NETHERW_ARTBLOCK.get()).asItem());
            tabData.accept((ItemLike)((Block)Ashes1ashesModBlocks.SMILE.get()).asItem());
            tabData.accept((ItemLike)((Block)Ashes1ashesModBlocks.OJO.get()).asItem());
        }
    }
}

