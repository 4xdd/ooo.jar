package nothing.its.real.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;

import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.init.Ashes1ashesModBlocks;
public class Ashes1ashesModItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(Registries.ITEM, "ashes1ashes");
    public static final DeferredHolder<Item, Item> NETHERW_ARTBLOCK = Ashes1ashesModItems.block(Ashes1ashesModBlocks.NETHERW_ARTBLOCK);
    public static final DeferredHolder<Item, Item> SMILE = Ashes1ashesModItems.block(Ashes1ashesModBlocks.SMILE);
    public static final DeferredHolder<Item, Item> OJO = Ashes1ashesModItems.block(Ashes1ashesModBlocks.OJO);

    private static DeferredHolder<Item, Item> block(DeferredHolder<Block, Block> block) {
        return REGISTRY.register(block.getId().getPath(), () -> new BlockItem((Block)block.get(), new Item.Properties()));
    }
}

