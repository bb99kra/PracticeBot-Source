/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.datafixers.DataFixer
 *  net.minecraft.SharedConstants
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.stats.ServerStatsCounter
 *  net.minecraft.stats.Stat
 *  net.minecraft.world.entity.player.Player
 */
package com.sheldera.practicebot.x;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.nL;
import net.minecraft.SharedConstants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.ServerStatsCounter;
import net.minecraft.stats.Stat;
import net.minecraft.world.entity.player.Player;

public class mt
extends ServerStatsCounter {
    private static final JsonElement bSy;
    private static final /* synthetic */ String bSz;
    private static final /* synthetic */ String bSA;

    public mt() {
        super(MinecraftServer.getServer(), NexusCoreAPI.ie().toPath());
    }

    public void markAllDirty() {
    }

    public void parse(DataFixer dataFixer, JsonElement jsonElement) {
    }

    public void save() {
    }

    public void sendStats(ServerPlayer serverPlayer) {
    }

    public void setValue(Player player, Stat<?> stat, int n2) {
    }

    protected JsonElement toJson() {
        return bSy;
    }

    static {
        bSz = nL.h("sVpRHkA=", 1794653443);
        bSA = nL.h("oy2gaJim2xZNyms=", -1022634987);
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(bSz, (JsonElement)new JsonObject());
        jsonObject.addProperty(bSA, (Number)SharedConstants.getCurrentVersion().dataVersion().version());
        bSy = jsonObject;
    }
}

