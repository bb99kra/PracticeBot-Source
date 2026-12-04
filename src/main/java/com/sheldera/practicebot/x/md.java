/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.IInventory
 *  net.minecraft.world.entity.player.EntityHuman
 *  net.minecraft.world.entity.player.PlayerInventory
 *  net.minecraft.world.inventory.ContainerAccess
 *  net.minecraft.world.inventory.ContainerAnvil
 *  org.bukkit.craftbukkit.v1_21_R7.inventory.view.CraftAnvilView
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.AnvilInventory
 *  org.bukkit.inventory.Inventory
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.me;
import net.minecraft.world.IInventory;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.player.PlayerInventory;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.world.inventory.ContainerAnvil;
import org.bukkit.craftbukkit.v1_21_R7.inventory.view.CraftAnvilView;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.Inventory;

public final class md
extends ContainerAnvil {
    private final Inventory bRB;
    private CraftAnvilView bRC;

    public md(NMSImpl nMSImpl, int n2, PlayerInventory playerInventory, ContainerAccess containerAccess, Inventory inventory) {
        super(n2, playerInventory, containerAccess);
        this.bRB = inventory;
    }

    protected void a(EntityHuman entityHuman, IInventory iInventory) {
    }

    public void l() {
        super.l();
        this.y.a(0);
    }

    public CraftAnvilView getBukkitView() {
        if (this.bRC == null) {
            this.bRC = new CraftAnvilView((HumanEntity)this.r.getBukkitEntity(), (AnvilInventory)new me(this.q.getLocation(), this.s, (IInventory)this.t, this, this.bRB), (ContainerAnvil)this);
        }
        return this.bRC;
    }
}

