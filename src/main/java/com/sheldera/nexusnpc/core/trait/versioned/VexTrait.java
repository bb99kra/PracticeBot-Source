/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Vex
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Vex;

@TraitName(value="vextrait")
public class VexTrait
extends Trait {
    @Persist(value="charging")
    private Boolean charging;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public VexTrait() {
        super($e$0);
    }

    @Override
    public void run() {
        if (this.charging != null && this.npc.getCosmeticEntity() instanceof Vex) {
            ((Vex)this.npc.getCosmeticEntity()).setCharging(this.charging.booleanValue());
        }
    }

    private void setCharging(Boolean bl2) {
        this.charging = bl2;
    }

    @Command(km={"npc"}, kv="vex (--charging [charging])", kn="", ks={"vex"}, kr=1, kq=1, fO="nexusnpc.npc.vex")
    @Requirements(kQ=true, kP=true, kM={EntityType.VEX})
    public static void shulker(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"charging"}) Boolean bl2) {
        VexTrait vexTrait = nPC.l(VexTrait.class);
        boolean bl3 = false;
        if (bl2 != null) {
            vexTrait.setCharging(bl2);
            Messaging.b(commandSender, $e$1, nPC.jx(), bl2);
            bl3 = true;
        }
        if (!bl3) {
            throw new CommandUsageException();
        }
    }

    static {
        $e$0 = nL.h("9WJBTQx01F4=", 1661291037);
        $e$1 = nL.h("Cg6aAMAexd1QDLHnpf/ihbZ4VsOczCX3aI1GLxOh8jJ9jccDjRk=", 378352137);
    }
}

