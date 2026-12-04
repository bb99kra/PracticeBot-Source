/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Llama
 *  org.bukkit.entity.Llama$Color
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
import com.sheldera.nexusnpc.core.trait.HorseModifiers;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Llama;

@TraitName(value="llamatrait")
public class LlamaTrait
extends Trait {
    @Persist
    private Llama.Color color = Llama.Color.BROWN;
    @Persist
    private int strength = 3;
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

    public LlamaTrait() {
        super($e$0);
    }

    public Llama.Color getColor() {
        return this.color;
    }

    public int getStrength() {
        return this.strength;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Llama) {
            Llama llama = (Llama)this.npc.getCosmeticEntity();
            llama.setColor(this.color);
            llama.setStrength(this.strength);
        }
    }

    public void setColor(Llama.Color color) {
        this.color = color;
    }

    public void setStrength(int n2) {
        this.strength = n2;
    }

    @Command(km={"npc"}, kv="llama (--color color) (--strength strength)", kn="", ks={"llama"}, kr=1, kq=1, fO="nexusnpc.npc.llama")
    @Requirements(kQ=true, kP=true)
    public static void llama(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"color", "colour"}) Llama.Color color, @Flag(kL={"strength"}) Integer n2) {
        EntityType entityType = nPC.nq();
        if (!entityType.name().contains($e$1)) {
            throw new CommandException($e$2, lp.a(entityType));
        }
        LlamaTrait llamaTrait = nPC.l(LlamaTrait.class);
        String string = "";
        if (commandContext.c($e$3, $e$4)) {
            if (color == null) {
                String string2 = lp.h(Llama.Color.values());
                throw new CommandException($e$5, string2);
            }
            llamaTrait.setColor(color);
            string = string + Messaging.c($e$6, lp.a(color));
        }
        if (n2 != null) {
            llamaTrait.setStrength(Math.max(1, Math.min(5, n2)));
            string = string + Messaging.c($e$7, llamaTrait.getStrength());
        }
        if (commandContext.a('c')) {
            nPC.l(HorseModifiers.class).setCarryingChest(true);
            string = string + Messaging.c($e$8, new Object[0]) + $e$9;
        } else if (commandContext.a('b')) {
            nPC.l(HorseModifiers.class).setCarryingChest(false);
            string = string + Messaging.c($e$a, new Object[0]) + $e$9;
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("6RFLYTJVXAZbVQ==", 651181096);
        $e$1 = nL.h("j5UNgRk=", -173142898);
        $e$2 = nL.h("8SkJoHKOxoxQIE7ZuOqAcPGbB9NE6MQlbmx06k4Vp2cnoQm2abdgFnMTINO6JIQ2fA==", 138634001);
        $e$3 = nL.h("slit2CA=", -1681121472);
        $e$4 = nL.h("CnjuPcT6", -884971696);
        $e$5 = nL.h("TxkIGTXD/g0SLIa86y75nCUIyvUNlC68hlAxsn1PXkUwi0qrUHeO4qk=", 1355008523);
        $e$6 = nL.h("Cj/Svp5OMXnKsipKb4jiXeDY/63MHGkLO3/sNmQwSmkUVl2/YQ==", 2123635664);
        $e$7 = nL.h("92sRd7NfuBmmzJj9+lF2IJVVGSBkpbdr9105d/EmMvocNpiY/L9SrQ==", -548395494);
        $e$8 = nL.h("IJ0ynAgEpt4NZFGZb+Kf68xqSNWWyW7Bh986ozKIgRZA8QqkJw==", 1550639107);
        $e$9 = nL.h("Qw==", 65586660);
        $e$a = nL.h("gIT2qOpBB43pey8w3ztZokuUOxINE37t1DoYtI9CAhLa7kaXgSqu", -296140343);
    }
}

