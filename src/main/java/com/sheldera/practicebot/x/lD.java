/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  net.minecraft.advancements.AdvancementHolder
 *  net.minecraft.advancements.AdvancementProgress
 *  net.minecraft.server.AdvancementDataPlayer
 *  net.minecraft.server.AdvancementDataWorld
 *  net.minecraft.server.level.EntityPlayer
 *  net.minecraft.server.players.PlayerList
 */
package com.sheldera.practicebot.x;

import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.lF;
import com.sheldera.practicebot.x.lc;
import java.lang.invoke.MethodHandle;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.server.AdvancementDataPlayer;
import net.minecraft.server.AdvancementDataWorld;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.players.PlayerList;

public class lD
extends AdvancementDataPlayer {
    private static final MethodHandle bOC = lc.d(AdvancementDataPlayer.class, Map.class);
    private static final List<MethodHandle> bOD = lc.b(AdvancementDataPlayer.class, Set.class);

    public lD(DataFixer dataFixer, PlayerList playerList, EntityPlayer entityPlayer) {
        super(dataFixer, playerList, (AdvancementDataWorld)new lF(), NexusCoreAPI.ie().toPath(), entityPlayer);
        this.b();
    }

    public boolean a(AdvancementHolder advancementHolder, String string) {
        return false;
    }

    public void a(EntityPlayer entityPlayer, boolean bl2) {
    }

    public AdvancementProgress b(AdvancementHolder advancementHolder) {
        return new AdvancementProgress();
    }

    public void a(AdvancementDataWorld advancementDataWorld) {
    }

    public boolean b(AdvancementHolder advancementHolder, String string) {
        return false;
    }

    public void b() {
        lD.a(this);
    }

    public void a(EntityPlayer entityPlayer) {
    }

    public void a(AdvancementHolder advancementHolder) {
    }

    public void a() {
        super.a();
    }

    private static void a(AdvancementDataPlayer advancementDataPlayer) {
        advancementDataPlayer.a();
        try {
            bOC.invoke(advancementDataPlayer).clear();
            for (MethodHandle methodHandle : bOD) {
                methodHandle.invoke(advancementDataPlayer).clear();
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

