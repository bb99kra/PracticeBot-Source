/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Phantom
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
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Phantom;

@TraitName(value="phantomtrait")
public class PhantomTrait
extends Trait {
    @Persist
    private int size = 1;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public PhantomTrait() {
        super($e$0);
    }

    public int getSize() {
        return this.size;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Phantom) {
            Phantom phantom = (Phantom)this.npc.getCosmeticEntity();
            phantom.setSize(this.size);
        }
    }

    public void setSize(int n2) {
        this.size = n2;
    }

    @Command(km={"npc"}, kv="phantom (--size size)", kn="", ks={"phantom"}, kr=1, kq=1, fO="nexusnpc.npc.phantom")
    @Requirements(kQ=true, kP=true, kM={EntityType.PHANTOM})
    public static void phantom(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"size"}) Integer n2) {
        PhantomTrait phantomTrait = nPC.l(PhantomTrait.class);
        String string = "";
        if (n2 != null) {
            if (n2 <= 0) {
                throw new CommandUsageException();
            }
            phantomTrait.setSize(n2);
            string = string + Messaging.c($e$1, n2);
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string);
    }

    static {
        $e$0 = nL.h("s4B6HUp3Ds8EKXFN", 1748335965);
        $e$1 = nL.h("S4XCTFrG/4w2ydlpEmQglRnx2PSEPzTm7UXWojqMdPrFzN9auWPCL4Y=", -766176612);
    }
}

