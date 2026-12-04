/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ClientInformation
 *  net.minecraft.server.level.WorldServer
 *  org.bukkit.Location
 *  org.bukkit.craftbukkit.v1_21_R7.CraftWorld
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.nms.v1_21_R7.entity.EntityHumanNPC;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hQ;
import com.sheldera.practicebot.x.ha;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.WorldServer;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R7.CraftWorld;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class lx
extends ha {
    @Override
    protected Entity createEntity(Location location, NPC nPC) {
        WorldServer worldServer = ((CraftWorld)location.getWorld()).getHandle();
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
        EntityHumanNPC entityHumanNPC = new EntityHumanNPC(MinecraftServer.getServer(), worldServer, gameProfile, ClientInformation.a(), nPC);
        entityHumanNPC.a(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
        hQ hQ2 = entityHumanNPC.getSkinTracker().ql();
        if (hQ2 != null) {
            hQ2.a(entityHumanNPC);
        }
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

