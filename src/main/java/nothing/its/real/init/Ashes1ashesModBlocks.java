package nothing.its.real.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;

import nothing.its.real.block.NetherwARTBLOCKBlock;
import nothing.its.real.block.OjoBlock;
import nothing.its.real.block.SmileBlock;
public class Ashes1ashesModBlocks {
    public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, "ashes1ashes");
    public static final DeferredHolder<Block, Block> NETHERW_ARTBLOCK = REGISTRY.register("netherw_artblock", () -> new NetherwARTBLOCKBlock());
    public static final DeferredHolder<Block, Block> SMILE = REGISTRY.register("smile", () -> new SmileBlock());
    public static final DeferredHolder<Block, Block> OJO = REGISTRY.register("ojo", () -> new OjoBlock());
}

