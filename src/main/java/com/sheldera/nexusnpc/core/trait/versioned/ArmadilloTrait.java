/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Armadillo
 *  org.bukkit.entity.EntityType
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
import com.sheldera.practicebot.x.jZ;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Armadillo;
import org.bukkit.entity.EntityType;

@TraitName(value="armadillotrait")
public class ArmadilloTrait
extends Trait {
    @Persist
    private jZ state = jZ.IDLE;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public ArmadilloTrait() {
        super($e$0);
    }

    public jZ getState() {
        return this.state;
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !(this.npc.getCosmeticEntity() instanceof Armadillo)) {
            return;
        }
        lc.setArmadilloState(this.npc.getCosmeticEntity(), this.state);
    }

    public void setState(jZ jZ2) {
        this.state = jZ2;
    }

    @Command(km={"npc"}, kv="armadillo --state [state]", kn="", ks={"armadillo"}, kr=1, kq=1, ko="", fO="nexusnpc.npc.armadillo")
    @Requirements(kQ=true, kP=true, kM={EntityType.ARMADILLO})
    public static void allay(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"state"}) jZ jZ2) {
        ArmadilloTrait armadilloTrait = nPC.l(ArmadilloTrait.class);
        String string = "";
        if (jZ2 != null) {
            armadilloTrait.setState(jZ2);
            string = string + Messaging.c($e$1, new Object[]{jZ2});
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("G3h4zntliHA9H+/Dm/0=", -883940764);
        $e$1 = nL.h("uAxMWUr13VFFnWTI/8FVb2tsAKXkP8DQVVhZCwhd9Hupu4G1X0UtZVY=", -1546009888);
    }
}

