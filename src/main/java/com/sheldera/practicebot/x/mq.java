/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  net.minecraft.advancements.AdvancementHolder
 *  net.minecraft.advancements.AdvancementProgress
 *  net.minecraft.server.PlayerAdvancements
 *  net.minecraft.server.ServerAdvancementManager
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.players.PlayerList
 */
package com.sheldera.practicebot.x;

import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ms;
import java.lang.invoke.MethodHandle;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.ServerAdvancementManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;

public class mq
extends PlayerAdvancements {
    private static final MethodHandle bSw = lc.d(PlayerAdvancements.class, Map.class);
    private static final List<MethodHandle> bSx = lc.b(PlayerAdvancements.class, Set.class);

    public mq(DataFixer dataFixer, PlayerList playerList, ServerPlayer serverPlayer) {
        super(dataFixer, playerList, (ServerAdvancementManager)new ms(), NexusCoreAPI.ie().toPath(), serverPlayer);
        this.save();
    }

    public boolean award(AdvancementHolder advancementHolder, String string) {
        return false;
    }

    public void flushDirty(ServerPlayer serverPlayer, boolean bl2) {
    }

    public AdvancementProgress getOrStartProgress(AdvancementHolder advancementHolder) {
        return new AdvancementProgress();
    }

    public void reload(ServerAdvancementManager serverAdvancementManager) {
    }

    public boolean revoke(AdvancementHolder advancementHolder, String string) {
        return false;
    }

    public void save() {
        mq.a(this);
    }

    public void setPlayer(ServerPlayer serverPlayer) {
    }

    public void setSelectedTab(AdvancementHolder advancementHolder) {
    }

    public void stopListening() {
        super.stopListening();
    }

    private static void a(PlayerAdvancements playerAdvancements) {
        playerAdvancements.stopListening();
        try {
            bSw.invoke(playerAdvancements).clear();
            for (MethodHandle methodHandle : bSx) {
                methodHandle.invoke(playerAdvancements).clear();
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

