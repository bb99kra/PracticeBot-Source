/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.MushroomCow
 *  org.bukkit.entity.MushroomCow$Variant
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
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.MushroomCow;

@TraitName(value="mushroomcowtrait")
public class MushroomCowTrait
extends Trait {
    @Persist(value="variant")
    private MushroomCow.Variant variant;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public MushroomCowTrait() {
        super($e$0);
    }

    public MushroomCow.Variant getVariant() {
        return this.variant;
    }

    @Override
    public void onSpawn() {
        this.setVariant(this.variant);
    }

    @Override
    public void run() {
        if (this.variant != null && this.npc.getCosmeticEntity() instanceof MushroomCow) {
            ((MushroomCow)this.npc.getCosmeticEntity()).setVariant(this.variant);
        }
    }

    public void setVariant(MushroomCow.Variant variant) {
        this.variant = variant;
    }

    @Command(km={"npc"}, kv="mushroomcow (--variant [variant])", kn="", ks={"mushroomcow", "mooshroom"}, kr=1, kq=1, fO="nexusnpc.npc.mushroomcow")
    @Requirements(kQ=true, kP=true)
    public static void mushroomcow(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"variant"}) MushroomCow.Variant variant) {
        if (!nPC.nq().name().equals($e$1) && !nPC.nq().name().equals($e$2)) {
            throw new CommandUsageException();
        }
        MushroomCowTrait mushroomCowTrait = nPC.l(MushroomCowTrait.class);
        boolean bl2 = false;
        if (commandContext.bz($e$3)) {
            if (variant == null) {
                Messaging.a(commandSender, $e$4, lp.h(MushroomCow.Variant.values()));
                return;
            }
            mushroomCowTrait.setVariant(variant);
            Messaging.b(commandSender, $e$5, nPC.jx(), variant);
            bl2 = true;
        }
        if (!bl2) {
            throw new CommandUsageException();
        }
    }

    static {
        $e$0 = nL.h("DGD7ALvUGbuXkfeCM42nBA==", -1694913963);
        $e$1 = nL.h("74hAqUigIqew", 1391484700);
        $e$2 = nL.h("FmuZWCjLHfinX1BV", -1328088464);
        $e$3 = nL.h("436UEKxb/A==", -1895528693);
        $e$4 = nL.h("XV/qWi5xCdbOjQFiZRB7o6TYtap734QABe+OYGxBGbsf3pqJqTdEY6B6ahK54m4rDg==", -190675034);
        $e$5 = nL.h("RGMFbMV+QuyfxXUwWTs67qk+vghzV/Kn3qFLsaXhlRPGs3GjfAjVzqT5vbUk", -1820192833);
    }
}

