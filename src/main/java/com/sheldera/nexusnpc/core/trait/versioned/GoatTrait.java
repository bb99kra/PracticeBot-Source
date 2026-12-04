/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Goat
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Goat;

@TraitName(value="goattrait")
public class GoatTrait
extends Trait {
    @Persist
    private boolean leftHorn = true;
    @Persist
    private boolean rightHorn = true;
    private static boolean SUPPORTS_HORNS;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public GoatTrait() {
        super($e$0);
    }

    public boolean isLeftHorn() {
        return this.leftHorn;
    }

    public boolean isRightHorn() {
        return this.rightHorn;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Goat) {
            Goat goat = (Goat)this.npc.getCosmeticEntity();
            if (SUPPORTS_HORNS) {
                try {
                    goat.setRightHorn(this.rightHorn);
                    goat.setLeftHorn(this.leftHorn);
                }
                catch (Throwable throwable) {
                    SUPPORTS_HORNS = false;
                }
            }
        }
    }

    public void setLeftHorn(boolean bl2) {
        this.leftHorn = bl2;
    }

    public void setRightHorn(boolean bl2) {
        this.rightHorn = bl2;
    }

    @Command(km={"npc"}, kv="goat -l(eft) -r(ight) -n(either) -b(oth) horn", kn="", ks={"goat"}, ko="lrnb", kr=1, kq=1, fO="nexusnpc.npc.goat")
    @Requirements(kQ=true, kP=true, kM={EntityType.GOAT})
    public static void goat(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        GoatTrait goatTrait = nPC.l(GoatTrait.class);
        boolean bl2 = goatTrait.isLeftHorn();
        boolean bl3 = goatTrait.isRightHorn();
        if (commandContext.a('l')) {
            boolean bl4 = bl2 = !bl2;
        }
        if (commandContext.a('r')) {
            boolean bl5 = bl3 = !bl3;
        }
        if (commandContext.a('b')) {
            bl3 = true;
            bl2 = true;
        }
        if (commandContext.a('n')) {
            bl3 = false;
            bl2 = false;
        }
        goatTrait.setLeftHorn(bl2);
        goatTrait.setRightHorn(bl3);
        String string = Messaging.c($e$1, nPC.jx(), bl2, bl3);
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("Fp3/6PBy4Ayc", 1199403858);
        $e$1 = nL.h("xpiE59GvMyrtwmFBd9MZmZ38N1g6mOqVOiU9JBr6mVKhyfoV", -221752935);
        SUPPORTS_HORNS = true;
    }
}

