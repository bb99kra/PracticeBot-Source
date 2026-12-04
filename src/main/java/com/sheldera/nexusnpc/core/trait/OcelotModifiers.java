/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Ocelot
 *  org.bukkit.entity.Ocelot$Type
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.core.trait.versioned.CatTrait;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Ocelot;

@TraitName(value="ocelotmodifiers")
public class OcelotModifiers
extends Trait {
    @Persist(value="sitting")
    private boolean sitting;
    @Persist(value="type")
    private Ocelot.Type type = Ocelot.Type.WILD_OCELOT;
    private static boolean SUPPORTS_CAT_TYPE;
    private static final /* synthetic */ String $e$0;

    public OcelotModifiers() {
        super($e$0);
    }

    private void migrateToCat() {
        this.npc.l(CatTrait.class).setSitting(this.sitting);
        this.npc.l(CatTrait.class).setType(this.type);
    }

    @Override
    public void onSpawn() {
        this.updateModifiers();
    }

    public void setSitting(boolean bl2) {
        this.sitting = bl2;
        this.updateModifiers();
    }

    public void setType(Ocelot.Type type) {
        this.type = type;
        this.updateModifiers();
    }

    public boolean supportsOcelotType() {
        return SUPPORTS_CAT_TYPE;
    }

    private void updateModifiers() {
        if (!(this.npc.getCosmeticEntity() instanceof Ocelot)) {
            return;
        }
        Ocelot ocelot = (Ocelot)this.npc.getCosmeticEntity();
        lc.setSitting(ocelot, this.sitting);
        if (!SUPPORTS_CAT_TYPE) {
            this.migrateToCat();
            return;
        }
        try {
            ocelot.setCatType(this.type);
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            this.migrateToCat();
            SUPPORTS_CAT_TYPE = false;
        }
    }

    static {
        $e$0 = nL.h("NT1Ih3y3LfOycyz8BS1R", 550255715);
        SUPPORTS_CAT_TYPE = true;
    }
}

