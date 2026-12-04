/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.npc;

import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

public interface NPCRegistry
extends Iterable<NPC> {
    public NPC a(EntityType var1, String var2);

    public NPC a(EntityType var1, String var2, Location var3);

    public NPC a(EntityType var1, UUID var2, int var3, String var4);

    public NPC a(EntityType var1, String var2, ItemStack var3);

    public void aj(NPC var1);

    public void nz();

    public void b(DespawnReason var1);

    public NPC N(int var1);

    public NPC h(UUID var1);

    public NPC o(UUID var1);

    public String jx();

    public NPC e(Entity var1);

    public boolean f(Entity var1);

    public void nA();

    public Iterable<NPC> nB();
}

