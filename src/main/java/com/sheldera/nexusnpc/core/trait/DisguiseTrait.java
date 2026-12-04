/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.hc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

@TraitName(value="disguise")
public class DisguiseTrait
extends Trait {
    private hb synthetic;
    @Persist
    private EntityType type;
    private static final /* synthetic */ String $e$0;

    public DisguiseTrait() {
        super($e$0);
    }

    public void disguiseAsType(EntityType entityType) {
        this.type = entityType;
        if (this.npc.nv()) {
            this.npc.a(DespawnReason.PENDING_RESPAWN);
            this.npc.i(this.npc.nr());
        }
    }

    public Entity getCosmeticEntity() {
        if (this.type == null || this.synthetic == null) {
            return null;
        }
        return this.synthetic.getBukkitEntity();
    }

    public EntityType getDisguiseType() {
        return this.type;
    }

    @Override
    public void onDespawn() {
        this.synthetic = null;
    }

    @Override
    public void onSpawn() {
        if (this.type == null) {
            return;
        }
        this.synthetic = hc.f(this.type);
        this.synthetic.create(this.npc.jw().getLocation(), this.npc);
    }

    static {
        $e$0 = nL.h("eNMkiR5YT+k=", 1183490971);
    }
}

