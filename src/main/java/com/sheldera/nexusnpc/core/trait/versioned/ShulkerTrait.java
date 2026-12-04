/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.DyeColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Shulker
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
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.DyeColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Shulker;

@TraitName(value="shulkertrait")
public class ShulkerTrait
extends Trait {
    @Persist(value="color")
    private DyeColor color = DyeColor.PURPLE;
    private int lastPeekSet = 0;
    @Persist(value="peek")
    private int peek = 0;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;

    public ShulkerTrait() {
        super($e$0);
    }

    public DyeColor getColor() {
        return this.color;
    }

    public int getPeek() {
        return this.peek;
    }

    @Override
    public void onSpawn() {
        this.setPeek(this.peek);
    }

    @Override
    public void run() {
        if (this.color == null) {
            this.color = DyeColor.PURPLE;
        }
        if (this.npc.getCosmeticEntity() instanceof Shulker) {
            if (this.peek != this.lastPeekSet) {
                lc.setPeekShulker(this.npc.getCosmeticEntity(), this.peek);
                this.lastPeekSet = this.peek;
            }
            ((Shulker)this.npc.getCosmeticEntity()).setColor(this.color);
        }
    }

    public void setColor(DyeColor dyeColor) {
        this.color = dyeColor;
    }

    public void setPeek(int n2) {
        this.peek = n2;
        this.lastPeekSet = -1;
    }

    @Command(km={"npc"}, kv="shulker (--peek [peek] --color [color])", kn="", ks={"shulker"}, kr=1, kq=1, fO="nexusnpc.npc.shulker")
    @Requirements(kQ=true, kP=true, kM={EntityType.SHULKER})
    public static void shulker(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"peek"}) Integer n2, @Flag(kL={"color"}) DyeColor dyeColor) {
        ShulkerTrait shulkerTrait = nPC.l(ShulkerTrait.class);
        boolean bl2 = false;
        if (n2 != null) {
            shulkerTrait.setPeek((byte)n2.intValue());
            Messaging.b(commandSender, $e$1, nPC.jx(), n2);
            bl2 = true;
        }
        if (commandContext.bz($e$2)) {
            if (dyeColor == null) {
                Messaging.a(commandSender, $e$3, lp.h(DyeColor.values()));
                return;
            }
            shulkerTrait.setColor(dyeColor);
            Messaging.b(commandSender, $e$4, nPC.jx(), lp.a(dyeColor));
            bl2 = true;
        }
        if (!bl2) {
            throw new CommandUsageException();
        }
    }

    static {
        $e$0 = nL.h("aS5L1MZOaX2GTr2W", 767301834);
        $e$1 = nL.h("p2/xml+iv/E0dQp0ywV9icLPQTRPNc5qV+70frFJR042KztIJ1o=", -167908231);
        $e$2 = nL.h("c3eojsI=", 2062155919);
        $e$3 = nL.h("C4Vz5GhmMKMS9umb8QAwaYjsVlZWo08fJ5Ky/MKcOFbxq0Gq7KCR2Dv5dw==", -781055095);
        $e$4 = nL.h("i6OKuSKx20/k6HTPMf4dZvbrNTH5VZI6u+CL8+8ZSm3mA7s0NqEG", -492660254);
    }
}

