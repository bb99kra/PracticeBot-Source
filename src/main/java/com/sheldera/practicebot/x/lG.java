/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.datafixers.DataFixer
 *  net.minecraft.SharedConstants
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.stats.ServerStatisticManager
 *  net.minecraft.stats.Statistic
 *  net.minecraft.world.entity.player.EntityHuman
 */
package com.sheldera.practicebot.x;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.nL;
import net.minecraft.SharedConstants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.stats.ServerStatisticManager;
import net.minecraft.stats.Statistic;
import net.minecraft.world.entity.player.EntityHuman;

public class lG
extends ServerStatisticManager {
    private static final JsonElement bOE;
    private static final /* synthetic */ String bOF;
    private static final /* synthetic */ String bOG;

    public lG() {
        super(MinecraftServer.getServer(), NexusCoreAPI.ie().toPath());
    }

    public void c() {
    }

    public void a(DataFixer dataFixer, JsonElement jsonElement) {
    }

    public void a() {
    }

    public void a(EntityPlayer entityPlayer) {
    }

    public void a(EntityHuman entityHuman, Statistic<?> statistic, int n2) {
    }

    protected JsonElement b() {
        return bOE;
    }

    static {
        bOF = nL.h("3qlJxCc=", 298242621);
        bOG = nL.h("LpQuBANusUlqYVE=", 1923464831);
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(bOF, (JsonElement)new JsonObject());
        jsonObject.addProperty(bOG, (Number)SharedConstants.b().a().b());
        bOE = jsonObject;
    }
}

