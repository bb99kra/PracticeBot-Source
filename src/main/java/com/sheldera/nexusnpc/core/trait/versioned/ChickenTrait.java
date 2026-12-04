/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Chicken
 *  org.bukkit.entity.Chicken$Variant
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.EntityType;

@TraitName(value="chickentrait")
public class ChickenTrait
extends Trait {
    @Persist
    private Chicken.Variant variant;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public ChickenTrait() {
        super($e$0);
    }

    public Chicken.Variant getVariant() {
        return this.variant;
    }

    @Override
    public void run() {
        if (this.variant != null && this.npc.getCosmeticEntity() instanceof Chicken) {
            Chicken chicken = (Chicken)this.npc.getCosmeticEntity();
            chicken.setVariant(this.variant);
        }
    }

    public void setVariant(Chicken.Variant variant) {
        this.variant = variant;
    }

    @Command(km={"npc"}, kv="chicken (--variant variant)", kn="", ks={"chicken"}, kr=1, kq=1, fO="nexusnpc.npc.chicken")
    @Requirements(kQ=true, kP=true, kM={EntityType.CHICKEN})
    public static void chicken(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"variant"}) Chicken.Variant variant) {
        ChickenTrait chickenTrait = nPC.l(ChickenTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (variant == null) {
                throw new CommandException($e$2, lp.af(Chicken.Variant.class));
            }
            chickenTrait.setVariant(variant);
            string = string + Messaging.c($e$3, variant.getKey().getKey());
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("7/RwMVGmrpqL6LiJ", 1860462844);
        $e$1 = nL.h("5QtMntCAGQ==", 1412929261);
        $e$2 = nL.h("x75wnPPN/kVCu/+TJq9CIJD8sRJrrVrVI4CZ+g2WkXIX+6JP7v5ZOTY=", -810196567);
        $e$3 = nL.h("YGgoXOq2KYTdf1szY8oqO4jcVdihRJm3XYloywEDQ9PthbAyIQ==", 1366321513);
    }
}

