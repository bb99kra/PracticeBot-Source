/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Bee
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Bee;
import org.bukkit.entity.EntityType;

@TraitName(value="beetrait")
public class BeeTrait
extends Trait {
    @Persist
    private int anger;
    @Persist
    private boolean nectar = false;
    @Persist
    private boolean stung = false;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;

    public BeeTrait() {
        super($e$0);
    }

    public boolean hasNectar() {
        return this.nectar;
    }

    public boolean hasStung() {
        return this.stung;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Bee) {
            Bee bee = (Bee)this.npc.getCosmeticEntity();
            bee.setHasStung(this.stung);
            bee.setAnger(this.anger);
            bee.setHasNectar(this.nectar);
        }
    }

    public void setAnger(int n2) {
        this.anger = n2;
    }

    public void setNectar(boolean bl2) {
        this.nectar = bl2;
    }

    public void setStung(boolean bl2) {
        this.stung = bl2;
    }

    @Command(km={"npc"}, kv="bee (-s/-n) --anger anger", kn="", ks={"bee"}, kr=1, kq=1, ko="sn", fO="nexusnpc.npc.bee")
    @Requirements(kQ=true, kP=true, kM={EntityType.BEE})
    public static void bee(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"anger"}) Integer n2) {
        BeeTrait beeTrait = nPC.l(BeeTrait.class);
        String string = "";
        if (n2 != null) {
            if (n2 < 0) {
                throw new CommandException($e$1);
            }
            beeTrait.setAnger(n2);
            string = string + ' ' + Messaging.c($e$2, commandContext.bv($e$3));
        }
        if (commandContext.a('s')) {
            beeTrait.setStung(!beeTrait.hasStung());
            string = string + ' ' + (beeTrait.hasStung() ? Messaging.c($e$4, nPC.jx()) : Messaging.c($e$5, nPC.jx()));
        }
        if (commandContext.a('n')) {
            beeTrait.setNectar(!beeTrait.hasNectar());
            string = string + ' ' + (beeTrait.hasNectar() ? Messaging.c($e$6, nPC.jx()) : Messaging.c($e$7, nPC.jx()));
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("KMeRVODjVgQ=", 1855137663);
        $e$1 = nL.h("FaD0fN69SF1DXFOXS0PL1Evu8kRSMIMfjmY/SWb272xKBAJ9WoJb", -1369771688);
        $e$2 = nL.h("w+s44G3dkqyNQYmy1bqhNL4P0aGLlmt6hiIJ1dSJCzaeaDM=", -426899180);
        $e$3 = nL.h("tuZg3Rs=", -1763371256);
        $e$4 = nL.h("OxNvmrzHXBOZbHAhx7d4rwAQX7pQAIEJpTuAmDoAXdUGyp4=", 2009943823);
        $e$5 = nL.h("0VgqFj8tWN9iQ8neQ29J43cwVTC/J+mlhLWdmsAw1ZfS7w4=", 1988198925);
        $e$6 = nL.h("AV6aMvxMRfvK+H6/Nj7wFyMKLzqmRnzs0qcJGqn54vHNXbEd", -2047121616);
        $e$7 = nL.h("LQqaPoIWyvFAGzK5CUU/cGQ16MOvupGIzc/rkh+UtMnGXNM=", 419506445);
    }
}

