/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.level.PlayerChunkMap$EntityTracker
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.kV;
import java.util.function.Consumer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerChunkMap;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class lX
implements kV {
    final /* synthetic */ PlayerChunkMap.EntityTracker bRg;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public lX(NMSImpl nMSImpl, PlayerChunkMap.EntityTracker entityTracker) {
        this.bRg = entityTracker;
    }

    @Override
    public void link(Player player) {
        this.bRg.b((EntityPlayer)NMSImpl.a((LivingEntity)player));
    }

    @Override
    public void run() {
    }

    @Override
    public void unlink(Player player) {
        this.bRg.a((EntityPlayer)NMSImpl.a((LivingEntity)player));
    }

    @Override
    public void unlinkAll(Consumer<Player> consumer) {
        this.bRg.a();
    }
}

