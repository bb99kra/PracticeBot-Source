/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.EntityType;

@TraitName(value="type")
public class MobType
extends Trait {
    private EntityType type = EntityType.PLAYER;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public MobType() {
        super($e$0);
    }

    public EntityType getType() {
        return this.type;
    }

    @Override
    public void load(DataKey dataKey) {
        try {
            this.type = dataKey.getString("").equals($e$1) ? EntityType.ZOMBIFIED_PIGLIN : EntityType.valueOf((String)dataKey.getString(""));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.type = EntityType.fromName((String)dataKey.getString(""));
        }
        if (this.type == null) {
            this.type = EntityType.PLAYER;
        }
        this.npc.c(this.type);
    }

    @Override
    public void onSpawn() {
        this.type = this.npc.jw().getType();
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.setString("", this.type.name());
    }

    public void setType(EntityType entityType) {
        this.type = entityType;
    }

    public String toString() {
        return $e$2 + this.type + $e$3;
    }

    static {
        $e$0 = nL.h("OOdb6Q==", 436434739);
        $e$1 = nL.h("OZuUb0lz2h91iQ==", -984229172);
        $e$2 = nL.h("wfFAUnxhr+E=", -94832016);
        $e$3 = nL.h("hw==", 2130158025);
    }
}

