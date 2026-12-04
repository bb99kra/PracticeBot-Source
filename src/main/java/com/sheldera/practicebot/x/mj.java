/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  org.bukkit.Bukkit
 *  org.bukkit.craftbukkit.CraftServer
 *  org.bukkit.craftbukkit.entity.CraftPlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.nms.v26_1_R1.entity.EntityHumanNPC;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.ia;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;

public class mj
extends CraftPlayer
implements hz,
ia {
    private final he bSk;
    private static final /* synthetic */ String bSl;

    public mj(EntityHumanNPC entityHumanNPC) {
        super((CraftServer)Bukkit.getServer(), (ServerPlayer)entityHumanNPC);
        this.bSk = entityHumanNPC.bRX;
        this.bSk.l(Inventory.class);
    }

    public boolean canSee(Entity entity) {
        if (entity != null && entity.getType().name().contains(bSl)) {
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
        return this.bSk;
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
        bSl = nL.h("Le5MgQEa8rFMoQ==", 1906078085);
    }
}

