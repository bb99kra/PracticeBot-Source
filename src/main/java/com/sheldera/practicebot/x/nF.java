/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AnvilMenu
 *  net.minecraft.world.inventory.ContainerLevelAccess
 *  org.bukkit.craftbukkit.inventory.view.CraftAnvilView
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.AnvilInventory
 *  org.bukkit.inventory.Inventory
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.nG;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import org.bukkit.craftbukkit.inventory.view.CraftAnvilView;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.Inventory;

public final class nF
extends AnvilMenu {
    private final Inventory bZY;
    private CraftAnvilView bVO;

    public nF(NMSImpl nMSImpl, int n2, net.minecraft.world.entity.player.Inventory inventory, ContainerLevelAccess containerLevelAccess, Inventory inventory2) {
        super(n2, inventory, containerLevelAccess);
        this.bZY = inventory2;
    }

    protected void clearContainer(Player player, Container container) {
    }

    public void createResult() {
        super.createResult();
        this.cost.set(0);
    }

    public CraftAnvilView getBukkitView() {
        if (this.bVO == null) {
            this.bVO = new CraftAnvilView((HumanEntity)this.player.getBukkitEntity(), (AnvilInventory)new nG(this.access.getLocation(), this.inputSlots, (Container)this.resultSlots, this, this.bZY), (AnvilMenu)this);
        }
        return this.bVO;
    }
}

