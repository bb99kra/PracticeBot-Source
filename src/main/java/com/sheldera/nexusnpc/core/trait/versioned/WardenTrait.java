/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Pose
 *  org.bukkit.entity.Warden
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Pose;
import org.bukkit.entity.Warden;

@TraitName(value="wardentrait")
public class WardenTrait
extends Trait {
    private final Map<UUID, Integer> anger = new HashMap<UUID, Integer>();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public WardenTrait() {
        super($e$0);
    }

    private void addAnger(Entity entity, int n2) {
        this.anger.put(entity.getUniqueId(), n2);
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Warden) {
            Warden warden = (Warden)this.npc.getCosmeticEntity();
            for (Map.Entry<UUID, Integer> entry : this.anger.entrySet()) {
                warden.setAnger(Bukkit.getEntity((UUID)entry.getKey()), entry.getValue().intValue());
            }
        }
    }

    @Command(km={"npc"}, kv="warden dig|emerge|roar|anger [entity uuid/player name] [anger]", kn="", ks={"warden"}, kr=1, kq=4, fO="nexusnpc.npc.warden")
    @Requirements(kQ=true, kP=true, kM={EntityType.WARDEN})
    public static void warden(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"anger", "dig", "emerge", "roar"}) String string, @Arg(value=2) String string2, @Arg(value=3) Integer n2) {
        WardenTrait wardenTrait = nPC.l(WardenTrait.class);
        String string3 = "";
        if (string.equalsIgnoreCase($e$1)) {
            if (n2 == null) {
                throw new CommandUsageException();
            }
            Entity entity = null;
            try {
                UUID uUID = UUID.fromString(string2);
                entity = Bukkit.getEntity((UUID)uUID);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                entity = Bukkit.getOfflinePlayer((String)string2).getPlayer();
            }
            if (entity != null) {
                wardenTrait.addAnger(entity, n2);
                string3 = Messaging.c($e$2, entity, n2);
            }
        } else if (string.equalsIgnoreCase($e$3)) {
            lc.setWardenPose(nPC.jw(), Pose.DIGGING);
            string3 = Messaging.c($e$4, nPC.jx(), $e$3);
        } else if (string.equalsIgnoreCase($e$5)) {
            lc.setWardenPose(nPC.jw(), Pose.EMERGING);
            string3 = Messaging.c($e$4, nPC.jx(), $e$5);
        } else if (string.equalsIgnoreCase($e$6)) {
            lc.setWardenPose(nPC.jw(), Pose.ROARING);
            string3 = Messaging.c($e$4, nPC.jx(), $e$6);
        }
        if (string3.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string3.trim());
    }

    static {
        $e$0 = nL.h("p5x7Y3PlmL7JRPw=", 6947865);
        $e$1 = nL.h("MIjb0JM=", -1845368799);
        $e$2 = nL.h("vsoKihOuiG+E+7ZIIwEm82BJFuaVkUTOpFGsvdsfsCPKGOdUkx9bmw==", -1748227557);
        $e$3 = nL.h("tF2s", 25682284);
        $e$4 = nL.h("0QAPV9h/jHuUWaKOWxneVg1a1RVUklEwfnltblEsoGu/os50bg==", 1554163139);
        $e$5 = nL.h("fBGYMtSZ", 1148118505);
        $e$6 = nL.h("UCL6JA==", 480341272);
    }
}

