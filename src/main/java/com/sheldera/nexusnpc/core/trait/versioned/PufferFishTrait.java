/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;

@TraitName(value="pufferfishtrait")
public class PufferFishTrait
extends Trait {
    @Persist
    private int puffState = 0;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public PufferFishTrait() {
        super($e$0);
    }

    public int getPuffState() {
        return this.puffState;
    }

    public void setPuffState(int n2) {
        this.puffState = n2;
    }

    @Command(km={"npc"}, kv="pufferfish (--state state)", kn="", ks={"pufferfish"}, kr=1, kq=1, fO="nexusnpc.npc.pufferfish")
    @Requirements(kQ=true, kP=true, kS={EntityType.PUFFERFISH})
    public static void pufferfish(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"state"}) Integer n2) {
        PufferFishTrait pufferFishTrait = nPC.l(PufferFishTrait.class);
        String string = "";
        if (n2 != null) {
            n2 = Math.min(Math.max(n2, 0), 3);
            pufferFishTrait.setPuffState(n2);
            string = string + Messaging.c($e$1, n2);
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("XhrD57z08HFARCSPiA09", -1074094135);
        $e$1 = nL.h("uY93yUznN+G4psLUDWWYOlSJK3ZU3gQDPY3vnVCK7fvwPxcE46owtfup", 111125942);
    }
}

