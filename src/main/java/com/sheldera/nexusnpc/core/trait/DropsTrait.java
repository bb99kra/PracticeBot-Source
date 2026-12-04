/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.iB;
import com.sheldera.practicebot.x.iC;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

@TraitName(value="dropstrait")
public class DropsTrait
extends Trait {
    @Persist(nG=true)
    public List<iC> drops = new ArrayList<iC>();
    private static final /* synthetic */ String $e$0;

    public DropsTrait() {
        super($e$0);
    }

    public void displayEditor(Player player) {
        InventoryMenu.c(new iB(this)).c((HumanEntity)player);
    }

    @TraitEventHandler
    public void onNPCDeath(NPCDeathEvent nPCDeathEvent) {
        Random random = lp.sW();
        for (iC iC2 : this.drops) {
            if (!(random.nextDouble() < iC2.chance)) continue;
            nPCDeathEvent.lm().add(iC2.drop.clone());
        }
    }

    static {
        $e$0 = nL.h("pLysnICCIKqrig==", 849876215);
    }
}

