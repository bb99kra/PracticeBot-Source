/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.EntityPlayer
 *  org.bukkit.Bukkit
 *  org.bukkit.craftbukkit.v1_21_R7.CraftServer
 *  org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.nms.v1_21_R7.entity.EntityHumanNPC;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.ia;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R7.CraftServer;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;

public class lw
extends CraftPlayer
implements hz,
ia {
    private final he bOq;
    private static final /* synthetic */ String bOr;

    public lw(EntityHumanNPC entityHumanNPC) {
        super((CraftServer)Bukkit.getServer(), (EntityPlayer)entityHumanNPC);
        this.bOq = entityHumanNPC.bOd;
        this.bOq.l(Inventory.class);
    }

    public boolean canSee(Entity entity) {
        if (entity != null && entity.getType().name().contains(bOr)) {
            return false;
        }
        return super.canSee(entity);
    }

    public EntityHumanNPC getHandle() {
        return (EntityHumanNPC)this.entity;
    }

    public List<MetadataValue> getMetadata(String string) {
        return ((CraftServer)Bukkit.getServer()).getEntityMetadata().getMetadata((Object)this, string);
    }

    @Override
    public NPC getNPC() {
        return this.bOq;
    }

    @Override
    public hZ getUnderlying() {
        return (hZ)this.entity;
    }

    public boolean hasMetadata(String string) {
        return ((CraftServer)Bukkit.getServer()).getEntityMetadata().hasMetadata((Object)this, string);
    }

    public void removeMetadata(String string, Plugin plugin) {
        ((CraftServer)Bukkit.getServer()).getEntityMetadata().removeMetadata((Object)this, string, plugin);
    }

    public void setMetadata(String string, MetadataValue metadataValue) {
        ((CraftServer)Bukkit.getServer()).getEntityMetadata().setMetadata((Object)this, string, metadataValue);
    }

    static {
        bOr = nL.h("VvsZ/P4tp1xaKg==", 471528733);
    }
}

