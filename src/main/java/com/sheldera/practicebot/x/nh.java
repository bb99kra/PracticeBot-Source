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

public class nh
extends ServerStatsCounter {
    private static final JsonElement bWH;
    private static final /* synthetic */ String bWI;
    private static final /* synthetic */ String bWJ;

    public nh() {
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
        return bWH;
    }

    static {
        bWI = nL.h("uUqhKQE=", -1413538727);
        bWJ = nL.h("HfFoGaWF48JAisc=", -442607861);
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(bWI, (JsonElement)new JsonObject());
        jsonObject.addProperty(bWJ, (Number)SharedConstants.getCurrentVersion().dataVersion().version());
        bWH = jsonObject;
    }
}

