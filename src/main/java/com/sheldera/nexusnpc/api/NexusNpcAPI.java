/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.NexusEquipmentSlot;
import com.sheldera.nexusnpc.api.NexusInteractionStats;
import com.sheldera.nexusnpc.api.NexusNpcCreateRequest;
import com.sheldera.nexusnpc.api.NexusNpcDescriptor;
import com.sheldera.nexusnpc.api.NexusTrigger;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;

public interface NexusNpcAPI {
    public static final String aor = nL.h("VxDu", 962832312);

    public CompletableFuture<NPC> a(NexusNpcCreateRequest var1);

    public CompletableFuture<Boolean> f(UUID var1);

    public CompletableFuture<Void> a(NPC var1, Player var2, NexusTrigger var3);

    public Optional<NPC> bf(String var1);

    public Optional<NPC> g(UUID var1);

    public NexusInteractionStats l(NPC var1);

    public String getApiVersion();

    public String c(UUID var1, NPC var2, String var3, String var4);

    public String m(NPC var1);

    public List<NexusNpcDescriptor> hy();

    public void g(Player var1, NPC var2);

    public void h(Player var1, NPC var2);

    public CompletableFuture<Boolean> a(NPC var1, NexusEquipmentSlot var2, String var3, String var4);

    public CompletableFuture<Boolean> d(NPC var1, String var2);

    public void d(UUID var1, NPC var2, String var3, String var4);

    public CompletableFuture<Boolean> e(NPC var1, String var2);
}

