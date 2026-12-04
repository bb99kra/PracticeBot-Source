/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.DyeColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.TropicalFish
 *  org.bukkit.entity.TropicalFish$Pattern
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
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.DyeColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TropicalFish;

@TraitName(value="tropicalfishtrait")
public class TropicalFishTrait
extends Trait {
    @Persist
    private DyeColor bodyColor = DyeColor.BLUE;
    @Persist
    private TropicalFish.Pattern pattern = TropicalFish.Pattern.BRINELY;
    @Persist
    private DyeColor patternColor = DyeColor.BLUE;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;

    public TropicalFishTrait() {
        super($e$0);
    }

    public DyeColor getBodyColor() {
        return this.bodyColor;
    }

    public TropicalFish.Pattern getPattern() {
        return this.pattern;
    }

    public DyeColor getPatternColor() {
        return this.patternColor;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof TropicalFish) {
            TropicalFish tropicalFish = (TropicalFish)this.npc.getCosmeticEntity();
            tropicalFish.setBodyColor(this.bodyColor);
            tropicalFish.setPatternColor(this.patternColor);
            tropicalFish.setPattern(this.pattern);
        }
    }

    public void setBodyColor(DyeColor dyeColor) {
        this.bodyColor = dyeColor;
    }

    public void setPattern(TropicalFish.Pattern pattern) {
        this.pattern = pattern;
    }

    public void setPatternColor(DyeColor dyeColor) {
        this.patternColor = dyeColor;
    }

    @Command(km={"npc"}, kv="tropicalfish (--body color) (--pattern pattern) (--patterncolor color)", kn="", ks={"tropicalfish"}, kr=1, kq=1, fO="nexusnpc.npc.tropicalfish")
    @Requirements(kQ=true, kP=true, kM={EntityType.TROPICAL_FISH})
    public static void tropicalfish(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"body"}) DyeColor dyeColor, @Flag(kL={"patterncolor"}) DyeColor dyeColor2, @Flag(kL={"pattern"}) TropicalFish.Pattern pattern) {
        TropicalFishTrait tropicalFishTrait = nPC.l(TropicalFishTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (dyeColor == null) {
                throw new CommandException($e$2, lp.h(DyeColor.values()));
            }
            tropicalFishTrait.setBodyColor(dyeColor);
            string = string + Messaging.c($e$3, lp.a(dyeColor));
        }
        if (commandContext.bz($e$4)) {
            if (dyeColor2 == null) {
                throw new CommandException($e$2, lp.h(DyeColor.values()));
            }
            tropicalFishTrait.setPatternColor(dyeColor2);
            string = string + Messaging.c($e$5, lp.a(dyeColor2));
        }
        if (commandContext.bz($e$6)) {
            if (pattern == null) {
                throw new CommandException($e$7, lp.h(TropicalFish.Pattern.values()));
            }
            tropicalFishTrait.setPattern(pattern);
            string = string + Messaging.c($e$8, lp.a(pattern));
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string);
    }

    static {
        $e$0 = nL.h("PgM4S3gNXwznMqK3vEYf69Q=", 1125851878);
        $e$1 = nL.h("zKpMuw==", 946542407);
        $e$2 = nL.h("Pzhpy8mCFyIisRsMcfoj3CO3oDFLzhiwey9qu42HqSi8w7w8sTk4FpwFUqmHli1m", -1625242269);
        $e$3 = nL.h("gHWVVHkeEL6h8tjbQkRWHPt+RgYcWlVEL7ihm4p81hwplkjZQsTLW5Cja5JAS/Xdfg==", 15895062);
        $e$4 = nL.h("hqBq3mEa7JDDTsRp", 1992760760);
        $e$5 = nL.h("g/hW5TzL0OoQ+GAn8hoxCDagm+EdObNlFtDXXv6+wA0VkJdfIJwDxyNqnS4fBnhNCh4Ztg==", 2126914192);
        $e$6 = nL.h("sjRksfIixg==", 1289133774);
        $e$7 = nL.h("O55ptuPH+2X+Ct8pZIs8Ki2dq3XEoGKk1xhPqA2RlKOCyqrt+l1vF4xmdDZYxV/Vd6c=", 75356706);
        $e$8 = nL.h("cEf/9fFcHN2j5E/j0erZiD4wzWdnUrL0z/NKhyDEoHkPf9bu4yxSArtorwTUzg==", -2130813360);
    }
}

