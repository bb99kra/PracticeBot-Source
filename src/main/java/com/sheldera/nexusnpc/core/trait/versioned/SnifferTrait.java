/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Sniffer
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
import com.sheldera.practicebot.x.kd;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Sniffer;

@TraitName(value="sniffertrait")
public class SnifferTrait
extends Trait {
    @Persist
    private kd state = null;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public SnifferTrait() {
        super($e$0);
    }

    public kd getState() {
        return this.state;
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !(this.npc.getCosmeticEntity() instanceof Sniffer)) {
            return;
        }
        lc.setSnifferState(this.npc.getCosmeticEntity(), this.state);
    }

    public void setState(kd kd2) {
        this.state = kd2;
    }

    @Command(km={"npc"}, kv="sniffer (--state [state])", kn="", ks={"sniffer"}, kr=1, kq=1, fO="nexusnpc.npc.sniffer")
    @Requirements(kQ=true, kP=true, kM={EntityType.SNIFFER})
    public static void sniffer(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"state"}) kd kd2) {
        SnifferTrait snifferTrait = nPC.l(SnifferTrait.class);
        String string = "";
        if (kd2 != null) {
            snifferTrait.setState(kd2);
            string = string + ' ' + Messaging.c($e$1, new Object[]{nPC.jx(), kd2});
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("nbzD9gfLi19YRY57", 1627791243);
        $e$1 = nL.h("A1KHFIf2VwDv6yyqEzNh7XfTJ+bFmbI+agykbWUS2XMW4XONBj9G", -1731909386);
    }
}

