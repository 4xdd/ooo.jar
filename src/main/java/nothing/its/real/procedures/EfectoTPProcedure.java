/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.LevelAccessor
 */
package nothing.its.real.procedures;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import nothing.its.real.network.Ashes1ashesModVariables;

public class EfectoTPProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionX == 0.0 && ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionY == 0.0 && ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionZ == 0.0) {
            Entity _ent = entity;
            _ent.m_6021_((double)world.m_6106_().m_6789_(), (double)world.m_6106_().m_6527_(), (double)world.m_6106_().m_6526_());
            if (_ent instanceof ServerPlayer) {
                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                _serverPlayer.f_8906_.m_9774_((double)world.m_6106_().m_6789_(), (double)world.m_6106_().m_6527_(), (double)world.m_6106_().m_6526_(), _ent.m_146908_(), _ent.m_146909_());
            }
        } else {
            Entity _ent = entity;
            _ent.m_6021_(((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionX, ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionY, ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionZ);
            if (_ent instanceof ServerPlayer) {
                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                _serverPlayer.f_8906_.m_9774_(((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionX, ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionY, ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).playerPosicionZ, _ent.m_146908_(), _ent.m_146909_());
            }
        }
    }
}

