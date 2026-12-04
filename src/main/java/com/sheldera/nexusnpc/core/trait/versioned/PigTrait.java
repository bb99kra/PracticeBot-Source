/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Pig
 *  org.bukkit.entity.Pig$Variant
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
import org.bukkit.entity.Pig;

@TraitName(value="pigtrait")
public class PigTrait
extends Trait {
    @Persist
    private Pig.Variant variant;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public PigTrait() {
        super($e$0);
    }

    public Pig.Variant getVariant() {
        return this.variant;
    }

    @Override
    public void run() {
        if (this.variant != null && this.npc.getCosmeticEntity() instanceof Pig) {
            Pig pig = (Pig)this.npc.getCosmeticEntity();
            pig.setVariant(this.variant);
        }
    }

    public void setVariant(Pig.Variant variant) {
        this.variant = variant;
    }

    @Command(km={"npc"}, kv="pig (--variant variant)", kn="", ks={"pig"}, kr=1, kq=1, fO="nexusnpc.npc.pig")
    @Requirements(kQ=true, kP=true, kM={EntityType.PIG})
    public static void pig(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"variant"}) Pig.Variant variant) {
        PigTrait pigTrait = nPC.l(PigTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (variant == null) {
                throw new CommandException($e$2, lp.af(Pig.Variant.class));
            }
            pigTrait.setVariant(variant);
            string = string + Messaging.c($e$3, variant.getKey().getKey());
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("+6E3VLRzAjg=", 1059524628);
        $e$1 = nL.h("oKG5ttVyRg==", 628903598);
        $e$2 = nL.h("D+spT5Ayv7BPuNfibd7pFuJt4loSTpKEHdfhoBDdZoUQfi8r3GLlsrs=", -501209335);
        $e$3 = nL.h("oYkg4Stmb7OdVH9wFSXRH4QD/7oaLUcFlBeqDK6a5Jhbm7TQsQ==", 1281978905);
    }
}

