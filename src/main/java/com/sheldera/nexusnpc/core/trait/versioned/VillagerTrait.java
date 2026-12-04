/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Villager
 *  org.bukkit.entity.Villager$Profession
 *  org.bukkit.entity.Villager$Type
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$VillagerProfessionEnum;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$VillagerTypeEnum;
import com.sheldera.nexusnpc.core.trait.VillagerProfession;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Villager;

@TraitName(value="villagertrait")
public class VillagerTrait
extends Trait {
    @Persist
    private int level = 1;
    @Persist
    private Villager.Type type;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;

    public VillagerTrait() {
        super($e$0);
    }

    public int getLevel() {
        return this.level;
    }

    public Villager.Type getType() {
        return this.type;
    }

    @Override
    public void run() {
        if (!(this.npc.getCosmeticEntity() instanceof Villager)) {
            return;
        }
        if (this.type != null) {
            ((Villager)this.npc.getCosmeticEntity()).setVillagerType(this.type);
        }
        this.level = Math.min(5, Math.max(1, this.level));
        ((Villager)this.npc.getCosmeticEntity()).setVillagerLevel(this.level);
    }

    public void setLevel(int n2) {
        this.level = n2;
    }

    public void setType(Villager.Type type) {
        this.type = type;
    }

    @Command(km={"npc"}, kv="villager (--level level) (--type type) (--profession profession) -s(hake head)", kn="", ks={"villager"}, kr=1, kq=1, ko="s", fO="nexusnpc.npc.villager")
    @Requirements(kQ=true, kP=true, kM={EntityType.VILLAGER})
    public static void villager(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"profession"}) Villager.Profession profession, @Flag(kL={"type"}) Villager.Type type, @Flag(kL={"level"}) Integer n2) {
        VillagerTrait villagerTrait = nPC.l(VillagerTrait.class);
        String string = "";
        if (n2 != null) {
            if (n2 < 0) {
                throw new CommandUsageException();
            }
            villagerTrait.setLevel(n2);
            string = string + $e$1 + Messaging.c($e$2, n2);
        }
        if (commandContext.bz($e$3)) {
            if (type == null) {
                throw new CommandException($e$4, lp.h(OldEnumCompat$VillagerTypeEnum.oB()));
            }
            villagerTrait.setType(type);
            string = string + $e$1 + Messaging.c($e$5, commandContext.bv($e$3));
        }
        if (commandContext.bz($e$6)) {
            if (profession == null) {
                throw new CommandException($e$7, commandContext.bv($e$6), lp.h(OldEnumCompat$VillagerProfessionEnum.oA()));
            }
            nPC.l(VillagerProfession.class).setProfession(profession);
            string = string + $e$1 + Messaging.c($e$8, nPC.jx(), commandContext.bv($e$6));
        }
        if (commandContext.a('s')) {
            ((Villager)nPC.jw()).shakeHead();
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("RHJdZ8+zgRAn8zN6zw==", -28960250);
        $e$1 = nL.h("Cg==", 799769374);
        $e$2 = nL.h("jSankzopzMDC5yNM5Ci5McwkC3Q5gpTw+OEdAVyFMa2hRUvxzoJpVQ==", -2042845594);
        $e$3 = nL.h("Q7dpew==", 533515997);
        $e$4 = nL.h("A4kmv94Cz43oD694p0/uoKUG6zOI9un3P5Lj3BtobVdJzGPMmBulz7WOPw==", 397265816);
        $e$5 = nL.h("ThKw22LoC3c3T7zurd6LM6oswpYgU/LUyyGhyhr92r7Kvg1h6jOc", 740197738);
        $e$6 = nL.h("zz8GC4XfNQ5zfQ==", 2118113313);
        $e$7 = nL.h("lpjSZG+kOqML67zL4NxZlLeX1shWocOZUqY0yMxXIDPQumC8OU4YSXVCCLk35q/xoQCR", -460036506);
        $e$8 = nL.h("/41hpBtsqAt4dCsXOFch3KORq/+Khrp5DWXvA3PNvIwzHjB/", -136081767);
    }
}

