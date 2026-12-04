/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.SulfurCube
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.SulfurCube;

@TraitName(value="sulfurcubetrait")
public class SulfurCubeTrait
extends Trait {
    private static final /* synthetic */ String $e$0;

    public SulfurCubeTrait() {
        super($e$0);
    }

    @Override
    public void run() {
        if (this.npc.getCosmeticEntity() instanceof SulfurCube) {
            SulfurCube sulfurCube = (SulfurCube)this.npc.getCosmeticEntity();
        }
    }

    @Command(km={"npc"}, kv="sulfurcube", kn="", ks={"sulfurcube"}, kr=1, kq=1, fO="nexusnpc.npc.sulfurcube")
    @Requirements(kQ=true, kP=true, kM={EntityType.SULFUR_CUBE})
    public static void sulfurcube(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        SulfurCubeTrait sulfurCubeTrait = nPC.l(SulfurCubeTrait.class);
        String string = "";
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("KOoxrg8qh5HpAFIB7C/M", -1954106781);
    }
}

