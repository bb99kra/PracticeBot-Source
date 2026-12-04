/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Panda
 *  org.bukkit.entity.Panda$Gene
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
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Panda;

@TraitName(value="pandatrait")
public class PandaTrait
extends Trait {
    @Persist
    private boolean eating;
    @Persist
    private Panda.Gene hiddenGene;
    @Persist
    private Panda.Gene mainGene = Panda.Gene.NORMAL;
    @Persist
    private boolean rolling;
    @Persist
    private boolean sitting;
    @Persist
    private boolean sneezing;
    private static boolean SUPPORT_ROLLING_SNEEZING;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;
    private static final /* synthetic */ String $e$c;
    private static final /* synthetic */ String $e$d;

    public PandaTrait() {
        super($e$0);
    }

    public Panda.Gene getHiddenGene() {
        return this.hiddenGene;
    }

    public Panda.Gene getMainGene() {
        return this.mainGene;
    }

    public boolean isEating() {
        return this.eating;
    }

    public boolean isRolling() {
        return this.rolling;
    }

    public boolean isSitting() {
        return this.sitting;
    }

    public boolean isSneezing() {
        return this.sneezing;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Panda) {
            Panda panda = (Panda)this.npc.getCosmeticEntity();
            panda.setMainGene(this.mainGene);
            lc.setPandaSitting((Entity)panda, this.sitting);
            if (SUPPORT_ROLLING_SNEEZING) {
                try {
                    panda.setRolling(this.rolling);
                    panda.setSneezing(this.sneezing);
                    panda.setEating(this.eating);
                }
                catch (Throwable throwable) {
                    SUPPORT_ROLLING_SNEEZING = false;
                }
            }
            if (this.hiddenGene != null) {
                panda.setHiddenGene(this.hiddenGene);
            }
        }
    }

    public void setEating(boolean bl2) {
        this.eating = bl2;
    }

    public void setHiddenGene(Panda.Gene gene) {
        this.hiddenGene = gene;
    }

    public void setMainGene(Panda.Gene gene) {
        this.mainGene = gene;
    }

    public void setRolling(boolean bl2) {
        this.rolling = bl2;
    }

    public void setSitting(boolean bl2) {
        this.sitting = bl2;
    }

    public void setSneezing(boolean bl2) {
        this.sneezing = bl2;
    }

    public boolean toggleEating() {
        this.eating = !this.eating;
        return this.eating;
    }

    public boolean toggleRolling() {
        this.rolling = !this.rolling;
        return this.rolling;
    }

    public boolean toggleSitting() {
        this.sitting = !this.sitting;
        return this.sitting;
    }

    public boolean toggleSneezing() {
        this.sneezing = !this.sneezing;
        return this.sneezing;
    }

    @Command(km={"npc"}, kv="panda --gene (main gene) --hiddengene (hidden gene) -e(ating) -s(itting) -n (sneezing) -r(olling)", kn="", ks={"panda"}, ko="srne", kr=1, kq=1, fO="nexusnpc.npc.panda")
    @Requirements(kQ=true, kP=true, kM={EntityType.PANDA})
    public static void panda(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"gene"}) Panda.Gene gene, @Flag(kL={"hiddengene"}) Panda.Gene gene2) {
        boolean bl2;
        PandaTrait pandaTrait = nPC.l(PandaTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (gene == null) {
                throw new CommandUsageException($e$2, lp.h(Panda.Gene.values()));
            }
            pandaTrait.setMainGene(gene);
            string = string + ' ' + Messaging.c($e$3, commandContext.bv($e$1));
        }
        if (commandContext.bz($e$4)) {
            if (gene2 == null) {
                throw new CommandUsageException($e$2, lp.h(Panda.Gene.values()));
            }
            pandaTrait.setHiddenGene(gene2);
            string = string + ' ' + Messaging.c($e$5, gene2);
        }
        if (commandContext.a('e')) {
            bl2 = pandaTrait.toggleEating();
            string = string + ' ' + Messaging.c(bl2 ? $e$6 : $e$7, nPC.jx());
        }
        if (commandContext.a('s')) {
            bl2 = pandaTrait.toggleSitting();
            string = string + ' ' + Messaging.c(bl2 ? $e$8 : $e$9, nPC.jx());
        }
        if (commandContext.a('r')) {
            bl2 = pandaTrait.toggleRolling();
            string = string + ' ' + Messaging.c(bl2 ? $e$a : $e$b, nPC.jx());
        }
        if (commandContext.a('n')) {
            bl2 = pandaTrait.toggleSneezing();
            string = string + ' ' + Messaging.c(bl2 ? $e$c : $e$d, nPC.jx());
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("20VLS3H03M2RGg==", -1973900249);
        $e$1 = nL.h("WcUusQ==", 21439242);
        $e$2 = nL.h("2YLFtXUd5IfMcm+3YBpd2OkUBewBUgmOOMEHU3EafisC3FV+9AJSlQ==", -474241191);
        $e$3 = nL.h("Ncu4cDjmIFzQl/NUNyfKHxpq2aATYBqN2a6uBH9KeJ4QSyc5JqxI2/o=", 1502347123);
        $e$4 = nL.h("z/+Y0Q+1JXQH+A==", 1280952093);
        $e$5 = nL.h("KBsS5WQdzFt6jdog/iN9z6m9a30A11A9EcUDH8cWxkXIXvyF1u2qdvknqg==", 911445148);
        $e$6 = nL.h("V2ZePGB3+K1iu3iYv6oZGvSP8wgQ8kHY3ud9PCGeDzLlP8ubKEM=", -1133729931);
        $e$7 = nL.h("YpJ7Y7kLsbWZEykeDGqYbqVmKKfU7Nk9fTVFoaAFXC6DkSPvDWAPOA==", 1768696061);
        $e$8 = nL.h("E98U4ScUbCaWux6y21cOnflCZ/cIow9IgbS05IYgO3lNhL0=", 420054540);
        $e$9 = nL.h("PjaGh1Yw79uZzmm7N13sr84Wx0WfFsH58xjzJvCz7zY7F6bJAPBdPO/6gg==", 1505501488);
        $e$a = nL.h("MQnBXdhoi/bV8av5UYh6ikSwKr61ZuOt7w9cdTEuD9UvDRc=", 830255281);
        $e$b = nL.h("T6Py/5gvwkePEv2LzWY4u6qWaxZPtDRqfelazuR8NklviVQhJSVah6PSzQ==", 56801889);
        $e$c = nL.h("bM704ZsV4pIeeTzNMeBMLTT9h1KRoKh8p2YkQzVRQf3/AX3/", -1868653752);
        $e$d = nL.h("3+Klrr9qtLOZqJLD05nOybNA6QDA5So9hUdSKt4j3BQ4axqlFldoRPtIzH0=", 1676679140);
        SUPPORT_ROLLING_SNEEZING = true;
    }
}

