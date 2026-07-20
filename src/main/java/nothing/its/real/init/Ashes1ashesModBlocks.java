/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package nothing.its.real.init;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;
import nothing.its.real.block.NetherwARTBLOCKBlock;
import nothing.its.real.block.OjoBlock;
import nothing.its.real.block.SmileBlock;

public class Ashes1ashesModBlocks {
    public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.BLOCKS, (String)"ashes1ashes");
    public static final RegistryObject<Block> NETHERW_ARTBLOCK = REGISTRY.register("netherw_artblock", () -> new NetherwARTBLOCKBlock());
    public static final RegistryObject<Block> SMILE = REGISTRY.register("smile", () -> new SmileBlock());
    public static final RegistryObject<Block> OJO = REGISTRY.register("ojo", () -> new OjoBlock());
}

