/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.DyeColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Cat
 *  org.bukkit.entity.Cat$Type
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Ocelot$Type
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
import com.sheldera.nexusnpc.api.util.OldEnumCompat$CatTypeEnum;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.DyeColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Ocelot;

@TraitName(value="cattrait")
public class CatTrait
extends Trait {
    @Persist
    private DyeColor collarColor = null;
    @Persist
    private boolean lying = false;
    @Persist
    private boolean sitting = false;
    @Persist
    private Cat.Type type = Cat.Type.BLACK;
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

    public CatTrait() {
        super($e$0);
    }

    public boolean isLyingDown() {
        return this.lying;
    }

    @Override
    public void run() {
        if (!(this.npc.getCosmeticEntity() instanceof Cat)) {
            return;
        }
        Cat cat = (Cat)this.npc.getCosmeticEntity();
        cat.setSitting(this.sitting);
        cat.setCatType(this.type);
        if (this.collarColor != null) {
            cat.setCollarColor(this.collarColor);
        }
        lc.setLyingDown((Entity)cat, this.lying);
    }

    public void setCollarColor(DyeColor dyeColor) {
        this.collarColor = dyeColor;
    }

    public void setLyingDown(boolean bl2) {
        this.lying = bl2;
    }

    public void setSitting(boolean bl2) {
        this.sitting = bl2;
    }

    public void setType(Cat.Type type) {
        if (type == null) {
            type = Cat.Type.BLACK;
        }
        this.type = type;
    }

    public void setType(Ocelot.Type type) {
        if (type == null) {
            this.type = Cat.Type.BLACK;
            return;
        }
        switch (type) {
            case WILD_OCELOT: {
                this.type = Cat.Type.CALICO;
                break;
            }
            case BLACK_CAT: {
                this.type = Cat.Type.BLACK;
                break;
            }
            case RED_CAT: {
                this.type = Cat.Type.RED;
                break;
            }
            case SIAMESE_CAT: {
                this.type = Cat.Type.SIAMESE;
            }
        }
    }

    @Command(km={"npc"}, kv="cat (-s/-n/-l) --type type --ccolor collar color", kn="", ks={"cat"}, kr=1, kq=1, ko="snl", fO="nexusnpc.npc.cat")
    @Requirements(kQ=true, kP=true, kM={EntityType.CAT})
    public static void cat(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"ccolor"}) DyeColor dyeColor, @Flag(kL={"type"}) Cat.Type type) {
        CatTrait catTrait = nPC.l(CatTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (type == null) {
                throw new CommandUsageException($e$2, lp.h(OldEnumCompat$CatTypeEnum.ox()));
            }
            catTrait.setType(type);
            string = string + ' ' + Messaging.c($e$3, commandContext.bv($e$1));
        }
        if (commandContext.bz($e$4)) {
            if (dyeColor == null) {
                throw new CommandUsageException($e$5, lp.h(DyeColor.values()));
            }
            catTrait.setCollarColor(dyeColor);
            string = string + ' ' + Messaging.c($e$6, commandContext.bv($e$4));
        }
        if (commandContext.a('s')) {
            catTrait.setSitting(true);
            string = string + ' ' + Messaging.c($e$7, nPC.jx());
        } else if (commandContext.a('n')) {
            catTrait.setSitting(false);
            string = string + ' ' + Messaging.c($e$8, nPC.jx());
        }
        if (commandContext.a('l')) {
            catTrait.setLyingDown(!catTrait.isLyingDown());
            string = string + ' ' + Messaging.c(catTrait.isLyingDown() ? $e$9 : $e$a, nPC.jx());
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("/2dYQFWyn00=", -498680251);
        $e$1 = nL.h("CqFq/g==", -1572420560);
        $e$2 = nL.h("qmscZVYa9fPgie0t0AWsAcgAr48X36jd508Y9XeTipT9nwaw+ew=", -2083595607);
        $e$3 = nL.h("B0lEaqH+34w9E9vQ9/iEFzSBDZVY5o0aRtTIkY1FLsuQrA==", -223987344);
        $e$4 = nL.h("UR2bQm62", -2124116788);
        $e$5 = nL.h("99EFuUhLgXWL0VXj+Uq1qEF7s2QXAgExD4PdTa37j79tuCwcRyyBqU/e8qeuMQ==", 1927522887);
        $e$6 = nL.h("uvIB/TixAVHC6057f1ZXl805V68Rj3yhdHo1Bq2yY0PogJZc/vLF3AzU", -111634938);
        $e$7 = nL.h("KEO0u7oIJYxStEhkFKN+eO76iBlF7A+kTX9+J7A5j1sQRadSwY5O", 1334681153);
        $e$8 = nL.h("QMC3ldXQrbL3UGAiGCw94jVNoobSJSBVdKBYq2tOW6aRVTSwQ0c=", -2104461446);
        $e$9 = nL.h("TcEZrR0T5ov+RrhSN1oAohv9HVVbwqVCr/eQLQLk4RUaBUCfqw==", -1018868513);
        $e$a = nL.h("0X7hLiD2urOsb+swrai7ywcwnkc04RNwM/CXJ5UH4moxz423", 1494845810);
    }
}

