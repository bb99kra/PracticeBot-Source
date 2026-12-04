/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EnderDragon
 *  org.bukkit.entity.EnderDragon$Phase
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
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.EntityType;

@TraitName(value="enderdragontrait")
public class EnderDragonTrait
extends Trait {
    @Persist
    private boolean destroyWalls;
    @Persist
    private EnderDragon.Phase phase;
    private static final /* synthetic */ String $e$0;

    public EnderDragonTrait() {
        super($e$0);
    }

    public EnderDragon.Phase getPhase() {
        return this.phase;
    }

    public boolean isDestroyWalls() {
        return this.destroyWalls;
    }

    @Override
    public void onSpawn() {
        this.updateModifiers();
    }

    public void setDestroyWalls(boolean bl2) {
        this.destroyWalls = bl2;
    }

    public void setPhase(EnderDragon.Phase phase) {
        this.phase = phase;
        this.updateModifiers();
    }

    private void updateModifiers() {
        if (!(this.npc.getCosmeticEntity() instanceof EnderDragon)) {
            return;
        }
        EnderDragon enderDragon = (EnderDragon)this.npc.jw();
        if (this.phase != null) {
            enderDragon.setPhase(this.phase);
        }
    }

    @Command(km={"npc"}, kv="enderdragon --phase [phase] --destroywalls [true|false]", kn="", ks={"enderdragon"}, kr=1, kq=1, fO="nexusnpc.npc.enderdragon")
    @Requirements(kP=true, kQ=true, kM={EntityType.ENDER_DRAGON})
    public static void enderdragon(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"phase"}) EnderDragon.Phase phase, @Flag(kL={"destroywalls"}) Boolean bl2) {
        EnderDragonTrait enderDragonTrait = nPC.l(EnderDragonTrait.class);
        if (phase != null) {
            enderDragonTrait.setPhase(phase);
        }
        if (bl2 != null) {
            enderDragonTrait.setDestroyWalls(bl2);
        }
    }

    static {
        $e$0 = nL.h("kpY+uCRkHZtCPmvCRn96wA==", -793758514);
    }
}

