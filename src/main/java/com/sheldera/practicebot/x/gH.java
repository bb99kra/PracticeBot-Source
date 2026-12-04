/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.base.Splitter
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.Event
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.event.NPCTraitCommandAttachEvent;
import com.sheldera.nexusnpc.api.event.NPCTraitCommandDetachEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.lo;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;

@Requirements(kQ=true, kP=true)
public class gH {
    private final gh beq;
    private static final /* synthetic */ String ber;
    private static final /* synthetic */ String bes;
    private static final /* synthetic */ String bet;
    private static final /* synthetic */ String beu;
    private static final /* synthetic */ String bev;
    private static final /* synthetic */ String bew;
    private static final /* synthetic */ String bex;
    private static final /* synthetic */ String bey;
    private static final /* synthetic */ String bez;
    private static final /* synthetic */ String beA;
    private static final /* synthetic */ String beB;
    private static final /* synthetic */ String beC;
    private static final /* synthetic */ String beD;

    public gH(gh gh2) {
        this.beq = gh2;
    }

    @Command(km={"trait"}, kv="add [trait name]...", kn="", ks={"add", "a"}, kr=2, fO="nexusnpc.npc.trait")
    public void ai(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        for (String string : Splitter.on((char)',').split((CharSequence)commandContext.E(1))) {
            if (!commandSender.hasPermission(ber + string) && !commandSender.hasPermission(bes)) {
                arrayList2.add(String.format(bet, string));
                continue;
            }
            Class<? extends Trait> clazz = NexusCoreAPI.iq().w1(string);
            if (clazz == null) {
                arrayList2.add(String.format(beu, string));
                continue;
            }
            if (nPC.o(clazz)) {
                arrayList2.add(String.format(bev, string));
                continue;
            }
            this.a(nPC, clazz, commandSender);
            arrayList.add(lo.ax(string));
        }
        if (arrayList.size() > 0) {
            Messaging.b(commandSender, bew, Joiner.on((String)bex).join(arrayList));
        }
        if (arrayList2.size() > 0) {
            Messaging.b(commandSender, bey, Joiner.on((String)bex).join(arrayList2));
        }
    }

    private void a(NPC nPC, Class<? extends Trait> clazz, CommandSender commandSender) {
        nPC.k(clazz);
        Bukkit.getPluginManager().callEvent((Event)new NPCTraitCommandAttachEvent(nPC, clazz, commandSender));
    }

    @Command(km={"trait"}, kv="clearsaves [trait name]", kn="", ks={"clearsaves"}, kr=2, fO="nexusnpc.npc.trait.clearsaves")
    public void aj(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        List<String> list = Splitter.on((char)',').splitToStream((CharSequence)commandContext.E(1)).map(string -> string.toLowerCase(Locale.ROOT)).collect(Collectors.toList());
        this.beq.oY().c(list);
        Messaging.b(commandSender, bez, Joiner.on((String)bex).join(list));
    }

    @Command(km={"trait"}, kv="remove [trait names]...", kn="", ks={"remove", "rem", "r"}, kr=2, fO="nexusnpc.npc.trait")
    public void ak(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        for (String string : Splitter.on((char)',').split((CharSequence)commandContext.E(1))) {
            if (!commandSender.hasPermission(ber + string) && !commandSender.hasPermission(bes)) {
                arrayList2.add(String.format(bet, string));
                continue;
            }
            Class<? extends Trait> clazz = NexusCoreAPI.iq().w1(string);
            if (clazz == null) {
                arrayList2.add(String.format(beu, string));
                continue;
            }
            boolean bl2 = nPC.o(clazz);
            if (!bl2) {
                arrayList2.add(String.format(beA, string));
                continue;
            }
            this.b(nPC, clazz, commandSender);
            arrayList.add(lo.ax(string));
        }
        if (arrayList.size() > 0) {
            Messaging.b(commandSender, beB, Joiner.on((String)bex).join(arrayList));
        }
        if (arrayList2.size() > 0) {
            Messaging.b(commandSender, beC, Joiner.on((String)bex).join(arrayList2));
        }
    }

    private void b(NPC nPC, Class<? extends Trait> clazz, CommandSender commandSender) {
        Bukkit.getPluginManager().callEvent((Event)new NPCTraitCommandDetachEvent(nPC, clazz, commandSender));
        nPC.p(clazz);
    }

    @Command(km={"trait"}, kv="[trait name], [trait name]...", kn="", ks={"*"}, kr=1, fO="nexusnpc.npc.trait")
    public void al(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        ArrayList<String> arrayList3 = new ArrayList<String>();
        for (String string : Splitter.on((char)',').split((CharSequence)commandContext.E(0))) {
            if (!commandSender.hasPermission(ber + string) && !commandSender.hasPermission(bes)) {
                arrayList3.add(String.format(bet, string));
                continue;
            }
            Class<? extends Trait> clazz = NexusCoreAPI.iq().w1(string);
            if (clazz == null) {
                arrayList3.add(String.format(beu, string));
                continue;
            }
            boolean bl2 = nPC.o(clazz);
            if (bl2) {
                this.b(nPC, clazz, commandSender);
                arrayList2.add(lo.ax(string));
                continue;
            }
            this.a(nPC, clazz, commandSender);
            arrayList.add(lo.ax(string));
        }
        if (arrayList.size() > 0) {
            Messaging.b(commandSender, bew, Joiner.on((String)bex).join(arrayList));
        }
        if (arrayList2.size() > 0) {
            Messaging.b(commandSender, beB, Joiner.on((String)bex).join(arrayList2));
        }
        if (arrayList3.size() > 0) {
            Messaging.a(commandSender, new Object[]{beD, Joiner.on((String)bex).join(arrayList3)});
        }
    }

    static {
        ber = nL.h("dTH39HIY4qbTUR2K6yL1yyAT4g==", -1206744371);
        bes = nL.h("o17TN+jA0T8gk1OYcgU8wm71xOk=", -1880424727);
        bet = nL.h("mGuKDEDzEnWUHHMYptHHRa4=", 1442849862);
        beu = nL.h("RrD/iS9T4uAkt9+7T+xPkunYaw==", 918651792);
        bev = nL.h("h0MCOBGKScZP8PM3QbbWvws=", -1664657722);
        bew = nL.h("YDL/7pv7v4AKhB7Yt6l2jELAxdomaKUcmGsVmHI=", -2106417617);
        bex = nL.h("9/8=", -1827884688);
        bey = nL.h("NLkJ0dC0mVEk1eFQgOXCapOQPUq85Z0PDmsvzPbK34ZWatidmg==", -1170253532);
        bez = nL.h("dgNlwoPxUyPAH5wXuRK7Bp0OipojiwjO6DSd90JydmsD4L0Vp0gJvOWn", -175331442);
        beA = nL.h("u76/8CZkVAWO6D0yQ69s47qTutrmAA==", 80818558);
        beB = nL.h("Sk4zaP7bIdDdMUm5F3SON9Ddxn98fzMPkmAgIAqKbw==", 777919936);
        beC = nL.h("2oHz2bXgAMhIFtYfqHL4mIJzJ48eDD6ctPS1+17va5JdKF5HdeSbNA==", -1755786262);
        beD = nL.h("d7fSNMAYmxvSPZXW7xW4GyXfJ9bPxeU=", 953037153);
    }
}

