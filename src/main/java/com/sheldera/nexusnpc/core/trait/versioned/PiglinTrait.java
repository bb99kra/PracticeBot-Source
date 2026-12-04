/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Piglin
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
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Piglin;

@TraitName(value="piglintrait")
public class PiglinTrait
extends Trait {
    @Persist
    private boolean dancing;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public PiglinTrait() {
        super($e$0);
    }

    public boolean isDancing() {
        return this.dancing;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Piglin) {
            lc.setPiglinDancing(this.npc.getCosmeticEntity(), this.dancing);
        }
    }

    public void setDancing(boolean bl2) {
        this.dancing = bl2;
    }

    @Command(km={"npc"}, kv="piglin (--dancing [true|false])", kn="", ks={"piglin"}, kr=1, kq=1, fO="nexusnpc.npc.piglin")
    @Requirements(kQ=true, kP=true, kM={EntityType.PIGLIN})
    public static void piglin(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"dancing"}) Boolean bl2) {
        PiglinTrait piglinTrait = nPC.l(PiglinTrait.class);
        boolean bl3 = false;
        if (bl2 != null) {
            piglinTrait.setDancing(bl2);
            Messaging.b(commandSender, bl2 != false ? $e$1 : $e$2, nPC.jx());
            bl3 = true;
        }
        if (!bl3) {
            throw new CommandUsageException();
        }
    }

    static {
        $e$0 = nL.h("32slV77Bm1o9CLY=", 1837319280);
        $e$1 = nL.h("l3Vieq41jti0neq+nRdKczRsa/OJUbZQ9OPNlqfeu6v4wtHYGfGQjg==", 597204249);
        $e$2 = nL.h("JaMcwwEgoe2C9B8VqnJp9kHb/GU86yM8DEUZyaApYRoTv5AROjqwUQDJ", 1162577174);
    }
}

