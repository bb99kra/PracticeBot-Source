/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Mob
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Mob;

@TraitName(value="targetable")
public class TargetableTrait
extends Trait {
    @Persist
    private Boolean targetable;
    private Set<UUID> targeters;
    private static boolean SUPPORTS_GET_ENTITY;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public TargetableTrait() {
        super($e$0);
    }

    public void addTargeter(UUID uUID) {
        if (this.targeters == null) {
            this.targeters = new HashSet<UUID>();
        }
        this.targeters.add(uUID);
    }

    public void clearTargeters() {
        if (this.targeters == null) {
            return;
        }
        if (SUPPORTS_GET_ENTITY) {
            for (UUID uUID : this.targeters) {
                Entity entity = Bukkit.getEntity((UUID)uUID);
                if (!(entity instanceof Mob) || !entity.isValid()) continue;
                ((Mob)entity).setTarget(null);
            }
        }
        this.targeters = null;
    }

    public boolean isTargetable() {
        return this.targetable == null ? !this.npc.nt() : this.targetable;
    }

    @Override
    public void onDespawn() {
        this.clearTargeters();
    }

    public void removeTargeter(UUID uUID) {
        if (this.targeters != null) {
            this.targeters.remove(uUID);
        }
    }

    public void setTargetable(boolean bl2) {
        if (Boolean.valueOf(bl2).equals(this.targetable)) {
            return;
        }
        this.targetable = bl2;
        if (!bl2) {
            this.clearTargeters();
        }
    }

    static {
        $e$0 = nL.h("DaPUlLj7GBCSRQ==", -1259901770);
        $e$1 = nL.h("1Fq0EQ+gAreZ", -990469678);
        SUPPORTS_GET_ENTITY = true;
        try {
            Bukkit.class.getMethod($e$1, UUID.class);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            SUPPORTS_GET_ENTITY = false;
        }
    }
}

