/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Parrot
 *  org.bukkit.entity.Parrot$Variant
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Parrot;

@TraitName(value="parrottrait")
public class ParrotTrait
extends Trait {
    @Persist
    private Parrot.Variant variant = Parrot.Variant.BLUE;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public ParrotTrait() {
        super($e$0);
    }

    public Parrot.Variant getVariant() {
        return this.variant;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Parrot) {
            Parrot parrot = (Parrot)this.npc.getCosmeticEntity();
            parrot.setVariant(this.variant);
        }
    }

    public void setVariant(Parrot.Variant variant) {
        this.variant = variant;
    }

    @Command(km={"npc"}, kv="parrot (--variant variant)", kn="", ks={"parrot"}, kr=1, kq=1, fO="nexusnpc.npc.parrot")
    @Requirements(kQ=true, kP=true, kM={EntityType.PARROT})
    public static void parrot(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"variant"}) Parrot.Variant variant) {
        ParrotTrait parrotTrait = nPC.l(ParrotTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (variant == null) {
                throw new CommandException($e$2, lp.h(Parrot.Variant.values()));
            }
            parrotTrait.setVariant(variant);
            string = string + Messaging.c($e$3, lp.a(variant));
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("oa1cFLdoYLJp+G8=", 38078881);
        $e$1 = nL.h("HfvCIBWY+Q==", -1599253894);
        $e$2 = nL.h("/RNbgLbhqyF//u1a4RHqhwFh8UnFy6FTYCisf1PFqcR5f4ji8r0k+1N+QI8=", 746569288);
        $e$3 = nL.h("uUCx2s2ti/XGKMSwtHeTtMylSsZdGkGHpyWIJrLR0lkwv83u3apM5Q==", 1527956991);
    }
}

