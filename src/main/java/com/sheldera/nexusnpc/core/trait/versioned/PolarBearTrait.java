/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.PolarBear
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
import org.bukkit.entity.EntityType;
import org.bukkit.entity.PolarBear;

@TraitName(value="polarbeartrait")
public class PolarBearTrait
extends Trait {
    @Persist
    private boolean rearing;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public PolarBearTrait() {
        super($e$0);
    }

    public boolean isRearing() {
        return this.rearing;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof PolarBear) {
            lc.setPolarBearRearing(this.npc.getCosmeticEntity(), this.rearing);
        }
    }

    public void setRearing(boolean bl2) {
        this.rearing = bl2;
    }

    @Command(km={"npc"}, kv="polarbear (-r)", kn="", ks={"polarbear"}, kr=1, kq=1, ko="r", fO="nexusnpc.npc.polarbear")
    @Requirements(kQ=true, kP=true, kM={EntityType.POLAR_BEAR})
    public static void polarbear(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        PolarBearTrait polarBearTrait = nPC.l(PolarBearTrait.class);
        String string = "";
        if (commandContext.a('r')) {
            polarBearTrait.setRearing(!polarBearTrait.isRearing());
            string = string + Messaging.c(polarBearTrait.isRearing() ? $e$1 : $e$2, nPC.jx());
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string);
    }

    static {
        $e$0 = nL.h("rWG3Bo6ppRrn/hdFml8=", 1509250975);
        $e$1 = nL.h("pER54xzQkEHayMKjsv5iXr3yG1rUYV42ZwCGLAhkV2W+tu29OWYTgpMkHw==", 186263390);
        $e$2 = nL.h("banmdGbD6HadwxL+e4mGTupxVhM8rk5t8YS+WKwU52RQyJncdgyQsOKc1Z4J", 50480084);
    }
}

