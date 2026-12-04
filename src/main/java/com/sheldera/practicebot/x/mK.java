/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ChunkMap$TrackedEntity
 *  net.minecraft.server.level.ServerPlayer
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.kV;
import java.util.function.Consumer;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class mK
implements kV {
    final /* synthetic */ ChunkMap.TrackedEntity bVs;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public mK(NMSImpl nMSImpl, ChunkMap.TrackedEntity trackedEntity) {
        this.bVs = trackedEntity;
    }

    @Override
    public void link(Player player) {
        this.bVs.updatePlayer((ServerPlayer)NMSImpl.b((LivingEntity)player));
    }

    @Override
    public void run() {
    }

    @Override
    public void unlink(Player player) {
        this.bVs.removePlayer((ServerPlayer)NMSImpl.b((LivingEntity)player));
    }

    @Override
    public void unlinkAll(Consumer<Player> consumer) {
        this.bVs.broadcastRemoved();
    }
}

