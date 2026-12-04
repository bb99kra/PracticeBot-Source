/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Camel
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
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Camel;
import org.bukkit.entity.EntityType;

@TraitName(value="cameltrait")
public class CamelTrait
extends Trait {
    @Persist
    private kb pose;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public CamelTrait() {
        super($e$0);
    }

    public kb getPose() {
        return this.pose;
    }

    @Override
    public void run() {
        if (this.pose != null && this.npc.nv() && this.npc.getCosmeticEntity() instanceof Camel) {
            lc.setCamelPose(this.npc.getCosmeticEntity(), this.pose);
        }
    }

    public void setPose(kb kb2) {
        this.pose = kb2;
    }

    @Command(km={"npc"}, kv="camel (--pose pose)", kn="", ks={"camel"}, kr=1, kq=1, fO="nexusnpc.npc.camel")
    @Requirements(kQ=true, kP=true, kM={EntityType.CAMEL})
    public static void camel(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"pose"}) kb kb2) {
        CamelTrait camelTrait = nPC.l(CamelTrait.class);
        String string = "";
        if (kb2 != null) {
            camelTrait.setPose(kb2);
            string = string + Messaging.c($e$1, new Object[]{kb2});
        }
        if (!string.isEmpty()) {
            Messaging.a(commandSender, string);
        }
    }

    static {
        $e$0 = nL.h("gxpslGFv/N5pYA==", 1541167774);
        $e$1 = nL.h("hyXbvyWIHcgkYexlWKR3iacctw00onxegHaWK9ifOkMSQqR0", 873079327);
    }
}

