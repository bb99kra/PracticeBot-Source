/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ClientInformation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  org.bukkit.Location
 *  org.bukkit.craftbukkit.CraftWorld
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.nms.v26_2_R1.entity.EntityHumanNPC;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hQ;
import com.sheldera.practicebot.x.ha;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import org.bukkit.Location;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class mY
extends ha {
    @Override
    protected Entity createEntity(Location location, NPC nPC) {
        ServerLevel serverLevel = ((CraftWorld)location.getWorld()).getHandle();
        String string = nPC.mX();
        String string2 = string.length() > 16 ? string.substring(0, 16) : string;
        UUID uUID = nPC.na();
        String string3 = lp.s(uUID);
        if (nPC.ne()) {
            string2 = string3;
        }
        if (gw.USE_SCOREBOARD_TEAMS.asBoolean()) {
            nPC.l(ScoreboardTrait.class).createTeam(string2);
        }
        GameProfile gameProfile = new GameProfile(uUID, string2);
        EntityHumanNPC entityHumanNPC = new EntityHumanNPC(MinecraftServer.getServer(), serverLevel, gameProfile, ClientInformation.createDefault(), nPC);
        entityHumanNPC.absSnapTo(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
        hQ hQ2 = entityHumanNPC.getSkinTracker().ql();
        if (hQ2 != null) {
            hQ2.a(entityHumanNPC);
        }
        NMSImpl.clearFluidTracker(nPC, (net.minecraft.world.entity.Entity)entityHumanNPC);
        if (NMSImpl.MOONRISE_IS_REAL_PLAYER != null) {
            try {
                NMSImpl.MOONRISE_IS_REAL_PLAYER.invoke(entityHumanNPC, !nPC.nw());
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        NexusCoreAPI.in().a(() -> {
            if (this.getBukkitEntity() == null || !this.getBukkitEntity().isValid() || this.getBukkitEntity() != entityHumanNPC.getBukkitEntity()) {
                return;
            }
            lc.addOrRemoveFromPlayerList((Entity)this.getBukkitEntity(), nPC.nw());
        }, 20L);
        entityHumanNPC.getBukkitEntity().setSleepingIgnored(true);
        return entityHumanNPC.getBukkitEntity();
    }

    public Player getBukkitEntity() {
        return (Player)super.getBukkitEntity();
    }
}

