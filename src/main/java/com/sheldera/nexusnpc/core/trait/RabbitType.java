/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Rabbit
 *  org.bukkit.entity.Rabbit$Type
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Rabbit;

@TraitName(value="rabbittype")
public class RabbitType
extends Trait {
    @Persist
    private Rabbit.Type type = Rabbit.Type.BROWN;
    private static final /* synthetic */ String $e$0;

    public RabbitType() {
        super($e$0);
    }

    public Rabbit.Type getRabbitType() {
        return this.type;
    }

    @Override
    public void onSpawn() {
        if (this.npc.getCosmeticEntity() instanceof Rabbit) {
            ((Rabbit)this.npc.getCosmeticEntity()).setRabbitType(this.type);
        }
    }

    public void setType(Rabbit.Type type) {
        this.type = type;
        this.onSpawn();
    }

    static {
        $e$0 = nL.h("BICCyeIfUCKDOg==", 1713273080);
    }
}

