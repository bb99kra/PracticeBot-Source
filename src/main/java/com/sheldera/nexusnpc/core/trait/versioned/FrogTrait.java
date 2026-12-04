/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Frog
 *  org.bukkit.entity.Frog$Variant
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
import com.sheldera.nexusnpc.api.util.OldEnumCompat$FrogVariantEnum;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Frog;

@TraitName(value="frogtrait")
public class FrogTrait
extends Trait {
    @Persist
    private Frog.Variant variant;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public FrogTrait() {
        super($e$0);
    }

    public Frog.Variant getVariant() {
        return this.variant;
    }

    @Override
    public void run() {
        if (this.variant != null && this.npc.getCosmeticEntity() instanceof Frog) {
            Frog frog = (Frog)this.npc.getCosmeticEntity();
            frog.setVariant(this.variant);
        }
    }

    public void setVariant(Frog.Variant variant) {
        this.variant = variant;
    }

    @Command(km={"npc"}, kv="frog (--variant variant)", kn="", ks={"frog"}, kr=1, kq=1, fO="nexusnpc.npc.frog")
    @Requirements(kQ=true, kP=true, kM={EntityType.FROG})
    public static void frog(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"variant"}) Frog.Variant variant) {
        FrogTrait frogTrait = nPC.l(FrogTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (variant == null) {
                throw new CommandException($e$2, lp.h(OldEnumCompat$FrogVariantEnum.oz()));
            }
            frogTrait.setVariant(variant);
            string = string + Messaging.c($e$3, variant);
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("codOiFtg25ke", 638186628);
        $e$1 = nL.h("TValvCdPig==", 798768442);
        $e$2 = nL.h("nkxTxi3hqNpqQEZSNNM8YgBcCqFxiMCfi4jeeFSToHBFD1Ky9+NdyZDD", -1531334339);
        $e$3 = nL.h("GTvtaUa8C5tve7ziJQYQ2pOFDUkD+1eRkQvFXWwejmz+gWNuK6U=", 1048181323);
    }
}

