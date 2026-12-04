/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Art
 *  org.bukkit.entity.Painting
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Art;
import org.bukkit.entity.Painting;

@TraitName(value="paintingtrait")
public class PaintingTrait
extends Trait {
    @Persist(value="art")
    private Art art;
    private static final /* synthetic */ String $e$0;

    public PaintingTrait() {
        super($e$0);
    }

    @Override
    public void run() {
        if (!(this.npc.jw() instanceof Painting)) {
            return;
        }
        Painting painting = (Painting)this.npc.jw();
        if (this.art != null) {
            painting.setArt(this.art);
        }
    }

    public void setArt(Art art) {
        this.art = art;
    }

    static {
        $e$0 = nL.h("ohZ712eO5cAwl5PffQ==", -2139145569);
    }
}

