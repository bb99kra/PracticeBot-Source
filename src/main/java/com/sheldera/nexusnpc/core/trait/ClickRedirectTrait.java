/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCAddTraitEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import org.bukkit.event.EventHandler;

@TraitName(value="clickredirecttrait")
public class ClickRedirectTrait
extends Trait {
    private NPC redirectTo;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public ClickRedirectTrait() {
        super($e$0);
    }

    public ClickRedirectTrait(NPC nPC) {
        this();
        this.redirectTo = nPC;
    }

    public NPC getRedirectToNPC() {
        return this.redirectTo;
    }

    @Override
    public void linkToNPC(NPC nPC) {
        super.linkToNPC(nPC);
        if (this.redirectTo != null && this.redirectTo.o(PlayerFilter.class)) {
            this.redirectTo.l(PlayerFilter.class).addChildNPC(nPC);
        }
    }

    @Override
    public void load(DataKey dataKey) {
        this.redirectTo = NexusCoreAPI.il().o(UUID.fromString(dataKey.getString($e$1)));
    }

    @EventHandler
    public void onTraitAdd(NPCAddTraitEvent nPCAddTraitEvent) {
        if (nPCAddTraitEvent.getNPC() == this.redirectTo && nPCAddTraitEvent.lH() instanceof PlayerFilter) {
            ((PlayerFilter)nPCAddTraitEvent.lH()).addChildNPC(this.npc);
        }
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.B($e$1);
        if (this.redirectTo == null) {
            return;
        }
        dataKey.setString($e$1, this.redirectTo.iE().toString());
    }

    static {
        $e$0 = nL.h("ReEaC8nkBuAiI1aRs5FXRftu", 1814248194);
        $e$1 = nL.h("OLS7YA==", -1443864366);
    }
}

