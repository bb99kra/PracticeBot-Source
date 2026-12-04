/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Allay
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Allay;
import org.bukkit.entity.EntityType;

@TraitName(value="allaytrait")
public class AllayTrait
extends Trait {
    @Persist
    private boolean dancing = false;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public AllayTrait() {
        super($e$0);
    }

    public boolean isDancing() {
        return this.dancing;
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !(this.npc.getCosmeticEntity() instanceof Allay)) {
            return;
        }
        lc.setAllayDancing(this.npc.getCosmeticEntity(), this.dancing);
    }

    public void setDancing(boolean bl2) {
        this.dancing = bl2;
    }

    @Command(km={"npc"}, kv="allay (-d(ancing))", kn="", ks={"allay"}, kr=1, kq=1, ko="d", fO="nexusnpc.npc.allay")
    @Requirements(kQ=true, kP=true, kM={EntityType.ALLAY})
    public static void allay(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        AllayTrait allayTrait = nPC.l(AllayTrait.class);
        String string = "";
        if (commandContext.a('d')) {
            allayTrait.setDancing(!allayTrait.isDancing());
            string = string + ' ' + (allayTrait.isDancing() ? Messaging.c($e$1, nPC.jx()) : Messaging.c($e$2, nPC.jx()));
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("kJXJMcq+nVpTHw==", -221461404);
        $e$1 = nL.h("p3ORPbHbZxAaykew/rakmbi8yhQS2JbCyisNdXWK5aL8pYQRzRPn", 994417488);
        $e$2 = nL.h("Ptqi8g75dVfkYkk8Oqa9N+V/KbrksCfPQSbuyTq87gN41Nc7dS7SnG0=", 1622443702);
    }
}

