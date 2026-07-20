/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package nothing.its.real.init;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;
import nothing.its.real.init.Ashes1ashesModBlocks;

public class Ashes1ashesModItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ITEMS, (String)"ashes1ashes");
    public static final RegistryObject<Item> NETHERW_ARTBLOCK = Ashes1ashesModItems.block(Ashes1ashesModBlocks.NETHERW_ARTBLOCK);
    public static final RegistryObject<Item> SMILE = Ashes1ashesModItems.block(Ashes1ashesModBlocks.SMILE);
    public static final RegistryObject<Item> OJO = Ashes1ashesModItems.block(Ashes1ashesModBlocks.OJO);

    private static RegistryObject<Item> block(RegistryObject<Block> block) {
        return REGISTRY.register(block.getId().m_135815_(), () -> new BlockItem((Block)block.get(), new Item.Properties()));
    }
}

