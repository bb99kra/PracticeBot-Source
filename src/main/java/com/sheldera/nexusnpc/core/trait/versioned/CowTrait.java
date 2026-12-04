/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Cow
 *  org.bukkit.entity.Cow$Variant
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
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Cow;
import org.bukkit.entity.EntityType;

@TraitName(value="cowtrait")
public class CowTrait
extends Trait {
    @Persist
    private Cow.Variant variant;
    private static MethodHandle COW_VARIANT_SETTER;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public CowTrait() {
        super($e$0);
    }

    public Cow.Variant getVariant() {
        return this.variant;
    }

    @Override
    public void run() {
        if (this.variant != null && this.npc.getCosmeticEntity() instanceof Cow) {
            Cow cow = (Cow)this.npc.getCosmeticEntity();
            try {
                COW_VARIANT_SETTER.invoke(cow, this.variant);
            }
            catch (Throwable throwable) {
                Messaging.f($e$1);
                throwable.printStackTrace();
            }
        }
    }

    public void setVariant(Cow.Variant variant) {
        this.variant = variant;
    }

    @Command(km={"npc"}, kv="cow (--variant variant)", kn="", ks={"cow"}, kr=1, kq=1, fO="nexusnpc.npc.cow")
    @Requirements(kQ=true, kP=true, kM={EntityType.COW})
    public static void cow(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"variant"}) Cow.Variant variant) {
        CowTrait cowTrait = nPC.l(CowTrait.class);
        String string = "";
        if (commandContext.bz($e$2)) {
            if (variant == null) {
                throw new CommandException($e$3, lp.af(Cow.Variant.class));
            }
            cowTrait.setVariant(variant);
            string = string + Messaging.c($e$4, variant.getKey().getKey());
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("mgp7xZOcwHs=", 202320582);
        $e$1 = nL.h("O3evnlcO4AcEc+OU3ovO4JfzacGyDDuwVg==", -312830442);
        $e$2 = nL.h("1Pw3w7hHyw==", 1642735344);
        $e$3 = nL.h("5SxuXVkejzsivckXapD5FQmZ55oDSeZrjxNSI77Lgyv7Y6LVSgROJ+U=", 2039882845);
        $e$4 = nL.h("sHOjr5NvkAiKWdXg+m6dny+3vyoVURFtI/4itUHfx5VjrnJyJA==", -1770044879);
        $e$5 = nL.h("kldguOlN3vyCBfXBM0AwIosqF5an", 137456378);
        $e$6 = nL.h("BKlnS5uDRSWa7w==", 53288764);
        try {
            COW_VARIANT_SETTER = lc.a(Class.forName($e$5), $e$6, true, Cow.Variant.class);
        }
        catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
        }
    }
}

