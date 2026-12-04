/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Snowman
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
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Snowman;

@TraitName(value="snowmantrait")
public class SnowmanTrait
extends Trait {
    @Persist(value="derp")
    private boolean derp;
    @Persist
    private boolean formSnow;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public SnowmanTrait() {
        super($e$0);
    }

    public boolean isDerp() {
        return this.derp;
    }

    @Override
    public void run() {
        if (this.npc.getCosmeticEntity() instanceof Snowman) {
            ((Snowman)this.npc.getCosmeticEntity()).setDerp(this.derp);
        }
    }

    public void setDerp(boolean bl2) {
        this.derp = bl2;
    }

    public void setFormSnow(boolean bl2) {
        this.formSnow = bl2;
    }

    public boolean shouldFormSnow() {
        return this.formSnow;
    }

    public boolean toggleDerp() {
        this.derp = !this.derp;
        return this.derp;
    }

    @Command(km={"npc"}, kv="snowman (-d[erp]) (-f[orm snow])", kn="", ks={"snowman", "snowgolem"}, kr=1, kq=1, ko="df", fO="nexusnpc.npc.snowman")
    @Requirements(kQ=true, kP=true)
    public static void snowman(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (!nPC.nq().name().equals($e$1) && !nPC.nq().name().equals($e$2)) {
            throw new CommandUsageException();
        }
        SnowmanTrait snowmanTrait = nPC.l(SnowmanTrait.class);
        boolean bl2 = false;
        if (commandContext.a('d')) {
            boolean bl3 = snowmanTrait.toggleDerp();
            Messaging.b(commandSender, bl3 ? $e$3 : $e$4, nPC.jx());
            bl2 = true;
        }
        if (commandContext.a('f')) {
            snowmanTrait.setFormSnow(!snowmanTrait.shouldFormSnow());
            Messaging.b(commandSender, snowmanTrait.shouldFormSnow() ? $e$5 : $e$6, nPC.jx());
            bl2 = true;
        }
        if (!bl2) {
            throw new CommandUsageException();
        }
    }

    static {
        $e$0 = nL.h("NhkyyxtL3sYlipOQ", 2060062318);
        $e$1 = nL.h("PquJnx89ww==", 1113641223);
        $e$2 = nL.h("9CI/RZWn1dXEJw==", 661802796);
        $e$3 = nL.h("5aNpFTnFYxTT7PsO4YCt5CTQSgc3Y2FdPwC3j2Shg7aS2kSiQoA=", 1614736571);
        $e$4 = nL.h("lzJNfPo69oW1/x0IX+w/wR4sg1XGlXRNkd93RENaScSxqpb/A+c1jkcm", -1023296049);
        $e$5 = nL.h("sX90GTbqOqPugI59zn4DLSEgee6ZDA4mPXu2WL3EfAx/Yd75FUL7kDIDfg==", -349677343);
        $e$6 = nL.h("Dg6C93amxhiFo8J6YC1MUGz3C6dcawLn8wUCje7AG0ZjQvieawNm3ERgMrdaXLE=", 1266736762);
    }
}

