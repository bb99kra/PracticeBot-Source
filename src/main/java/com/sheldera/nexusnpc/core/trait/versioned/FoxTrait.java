/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Fox
 *  org.bukkit.entity.Fox$Type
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
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Fox;

@TraitName(value="foxtrait")
public class FoxTrait
extends Trait {
    @Persist
    private boolean crouching = false;
    @Persist
    private boolean faceplanted;
    @Persist
    private boolean interested;
    @Persist
    private boolean pouncing;
    @Persist
    private boolean sitting = false;
    @Persist
    private boolean sleeping = false;
    @Persist
    private Fox.Type type = Fox.Type.RED;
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
    private static final /* synthetic */ String $e$e;
    private static final /* synthetic */ String $e$f;

    public FoxTrait() {
        super($e$0);
    }

    public Fox.Type getType() {
        return this.type;
    }

    public boolean isCrouching() {
        return this.crouching;
    }

    public boolean isFaceplanted() {
        return this.faceplanted;
    }

    public boolean isInterested() {
        return this.interested;
    }

    public boolean isPouncing() {
        return this.pouncing;
    }

    public boolean isSitting() {
        return this.sitting;
    }

    public boolean isSleeping() {
        return this.sleeping;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Fox) {
            Fox fox = (Fox)this.npc.getCosmeticEntity();
            fox.setSitting(this.sitting);
            fox.setCrouching(this.crouching);
            fox.setSleeping(this.sleeping);
            fox.setFoxType(this.type);
        }
    }

    public void setCrouching(boolean bl2) {
        this.crouching = bl2;
    }

    public void setFaceplanted(boolean bl2) {
        this.faceplanted = bl2;
    }

    public void setInterested(boolean bl2) {
        this.interested = bl2;
    }

    public void setPouncing(boolean bl2) {
        this.pouncing = bl2;
    }

    public void setSitting(boolean bl2) {
        this.sitting = bl2;
    }

    public void setSleeping(boolean bl2) {
        this.sleeping = bl2;
    }

    public void setType(Fox.Type type) {
        this.type = type;
    }

    @Command(km={"npc"}, kv="fox --type type --sleeping [true|false] --sitting [true|false] --crouching [true|false] --interested [true|false] --pouncing [true|false] --faceplanted [true|false]", kn="", ks={"fox"}, kr=1, kq=1, fO="nexusnpc.npc.fox")
    @Requirements(kQ=true, kP=true, kM={EntityType.FOX})
    public static void fox(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"sleeping"}) Boolean bl2, @Flag(kL={"sitting"}) Boolean bl3, @Flag(kL={"crouching"}) Boolean bl4, @Flag(kL={"type"}, ki={"RED", "SNOW"}) String string, @Flag(kL={"pouncing"}) Boolean bl5, @Flag(kL={"interested"}) Boolean bl6, @Flag(kL={"faceplanted"}) Boolean bl7) {
        FoxTrait foxTrait = nPC.l(FoxTrait.class);
        String string2 = "";
        if (string != null) {
            Fox.Type type = (Fox.Type)lp.a((Enum[])Fox.Type.values(), (String)commandContext.bv($e$1));
            if (type == null) {
                throw new CommandUsageException(Messaging.c($e$2, lp.h(Fox.Type.values())), null);
            }
            foxTrait.setType(type);
            string2 = string2 + ' ' + Messaging.c($e$3, commandContext.bv($e$1), nPC.jx());
        }
        if (bl2 != null) {
            foxTrait.setSleeping(bl2);
            string2 = string2 + ' ' + Messaging.c(bl2 != false ? $e$4 : $e$5, nPC.jx());
        }
        if (bl3 != null) {
            foxTrait.setSitting(bl3);
            string2 = string2 + ' ' + Messaging.c(bl3 != false ? $e$6 : $e$7, nPC.jx());
        }
        if (bl4 != null) {
            foxTrait.setCrouching(bl4);
            string2 = string2 + ' ' + Messaging.c(bl4 != false ? $e$8 : $e$9, nPC.jx());
        }
        if (bl6 != null) {
            foxTrait.setInterested(bl6);
            string2 = string2 + ' ' + Messaging.c(bl6 != false ? $e$a : $e$b, nPC.jx());
        }
        if (bl5 != null) {
            foxTrait.setPouncing(bl5);
            string2 = string2 + ' ' + Messaging.c(bl5 != false ? $e$c : $e$d, nPC.jx());
        }
        if (bl7 != null) {
            foxTrait.setFaceplanted(bl7);
            string2 = string2 + ' ' + Messaging.c(bl7 != false ? $e$e : $e$f, nPC.jx());
        }
        if (string2.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string2.trim());
    }

    static {
        $e$0 = nL.h("NGtTwo03u6A=", -105806005);
        $e$1 = nL.h("GtoXeg==", 1207740737);
        $e$2 = nL.h("9hqHi13CebRWcj3jniAvM2P72uoxAWy6heg8PWTcHMV0yZJNoDdM9Sxm", -1368508359);
        $e$3 = nL.h("RAGSdOrnig0yHRo3k6s0t8PJBQ6h/2Y+Wdjcc43GQKi2f+odAX0=", -1520717798);
        $e$4 = nL.h("hoFpKyTj2vINDBfp/qUUSe9IVz+a1Y1Uua/TNCoaoAAGRPydk4E=", -245787600);
        $e$5 = nL.h("6+LUB8/IyhioIjWy9jTGSI5mWWcpgUrWv64gO0Ttui0Z+QoVgH53Rg==", -691963608);
        $e$6 = nL.h("NymI/i91F6GGLAjzfzjmQVOanDF0DxmlC6z33tKEDa+KO+MFwA==", 205653978);
        $e$7 = nL.h("YE4vxxOCYlykZK0DQtp6UTZIv8JN70CCqLTNSyEBJ/S3IXO3SVCo", -734755496);
        $e$8 = nL.h("SH8yu2mAcT3lJm5Ffl7eb4CgM5oBao8wG7fPr/w+XnGvq8mV6Huf", -2064713850);
        $e$9 = nL.h("5yHFb5We8cwcaV2OTq1NxXiAIsbwGvGeysEVKLSRjcUa19mPmDZXBFE=", -766646213);
        $e$a = nL.h("Vhynlw4S1DLoOQhDveUdAEeLKw+ro+BKisZGqsjM58h4klr4vXPk0w==", -442444272);
        $e$b = nL.h("B6ayWRTKBHez8gL1GpidcoBcRO/pzXaG71BwcH3qgqC05yTxmKYVeX/W", 1159391742);
        $e$c = nL.h("iAz6K1JXLNGUogH+w8WWiTRec4Dzpy92ap327nW3tLKExQh0GzE=", 759923113);
        $e$d = nL.h("5XGlnlXJQgg8YgIWOElReCuJRc9yxFTj9KWnXOSzXhY9bJyPylCKxQ==", 1395860707);
        $e$e = nL.h("RMr7AO2tV3X8jRDUwgMzw8oJ+m+PA9G/3Tzy0en4lsoVS7vhkb3eK5o=", -1697858405);
        $e$f = nL.h("EMxbNQVkKi8QKWQGfUbWINQqW2sn3sV+c+HIPYSo08ttWrxDlnPoIFQ/dQ==", 776814489);
    }
}

