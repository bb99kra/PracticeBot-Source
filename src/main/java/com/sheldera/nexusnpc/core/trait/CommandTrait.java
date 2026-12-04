/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCCommandDispatchEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.DelegatePersistence;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.Translator;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.ij;
import com.sheldera.practicebot.x.ik;
import com.sheldera.practicebot.x.il;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.io;
import com.sheldera.practicebot.x.ip;
import com.sheldera.practicebot.x.iq;
import com.sheldera.practicebot.x.ir;
import com.sheldera.practicebot.x.jH;
import com.sheldera.practicebot.x.jJ;
import com.sheldera.practicebot.x.jM;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.lo;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;

@TraitName(value="commandtrait")
public class CommandTrait
extends Trait {
    @Persist(nF=Integer.class)
    @DelegatePersistence(mC=iq.class)
    public final Map<Integer, io> commands = new HashMap<Integer, io>();
    @Persist
    private double cost = -1.0;
    @Persist(nF=ik.class)
    private final Map<ik, String> customErrorMessages = Maps.newEnumMap(ik.class);
    public final Map<String, Set<ik>> executionErrors = new HashMap<String, Set<ik>>();
    @Persist
    public il executionMode = il.LINEAR;
    @Persist
    private int experienceCost = -1;
    @Persist(nH=Long.class)
    public final Map<String, Long> globalCooldowns = new HashMap<String, Long>();
    @Persist(nH=Integer.class)
    public final Map<String, Integer> globalUses = new HashMap<String, Integer>();
    @Persist
    private boolean hideErrorMessages;
    @Persist
    public final List<ItemStack> itemRequirements = new ArrayList<ItemStack>();
    public int lastUsedId = -1;
    @Persist(nF=UUID.class, nG=true, value="cooldowns")
    public final Map<UUID, ir> playerTracking = new HashMap<UUID, ir>();
    @Persist(value="persistSequence")
    private boolean rememberLastUsed = false;
    @Persist
    public final List<String> temporaryPermissions = new ArrayList<String>();
    @Persist
    public int temporaryPermissionsDuration;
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
    private static final /* synthetic */ String $e$b;
    private static final /* synthetic */ String $e$c;
    private static final /* synthetic */ String $e$d;
    private static final /* synthetic */ String $e$e;
    private static final /* synthetic */ String $e$f;
    private static final /* synthetic */ String $e$10;
    private static final /* synthetic */ String $e$11;
    private static final /* synthetic */ String $e$12;
    private static final /* synthetic */ String $e$13;
    private static final /* synthetic */ String $e$14;
    private static final /* synthetic */ String $e$15;

    public CommandTrait() {
        super($e$0);
    }

    public int addCommand(ip ip2) {
        int n2 = this.getNewId();
        this.commands.put(n2, ip2.X(n2));
        return n2;
    }

    public jQ chargeCommandCosts(Player player, im im2, io io2) {
        jQ jQ2;
        if (player.hasPermission($e$1)) {
            return jQ.rA();
        }
        ArrayList<jQ> arrayList = new ArrayList<jQ>();
        if (this.nonZeroOrNegativeOne(io2.cost) && !player.hasPermission($e$2)) {
            jQ2 = new jM(io2.cost).j(player, 1);
            if (!jQ2.rx()) {
                this.sendErrorMessage(player, ik.MISSING_MONEY, null, io2.cost);
            }
            arrayList.add(jQ2);
        }
        if (io2.experienceCost != -1 && !player.hasPermission($e$3)) {
            jQ2 = new jH(io2.experienceCost).j(player, 1);
            if (!jQ2.rx()) {
                this.sendErrorMessage(player, ik.MISSING_EXPERIENCE, null, io2.experienceCost);
            }
            arrayList.add(jQ2);
        }
        if (io2.bnw != null && io2.bnw.size() > 0 && !player.hasPermission($e$4)) {
            jQ2 = new jJ(io2.bnw).j(player, 1);
            if (!jQ2.rx()) {
                ItemStack itemStack = io2.bnw.get(0);
                this.sendErrorMessage(player, ik.MISSING_ITEM, null, itemStack.hasItemMeta() && itemStack.getItemMeta().hasDisplayName() ? itemStack.getItemMeta().getDisplayName() : lp.a(itemStack.getType()), itemStack.getAmount());
            }
            arrayList.add(jQ2);
        }
        return jQ.g(arrayList);
    }

    private jQ chargeGlobalCommandCosts(Player player, im im2) {
        jQ jQ2;
        if (player.hasPermission($e$1)) {
            return jQ.rA();
        }
        ArrayList<jQ> arrayList = new ArrayList<jQ>();
        if (this.nonZeroOrNegativeOne(this.cost) && !player.hasPermission($e$2)) {
            jQ2 = new jM(this.cost).j(player, 1);
            if (!jQ2.rx()) {
                this.sendErrorMessage(player, ik.MISSING_MONEY, null, this.cost);
            }
            arrayList.add(jQ2);
        }
        if (this.experienceCost > 0 && !player.hasPermission($e$3)) {
            jQ2 = new jH(this.experienceCost).j(player, 1);
            if (!jQ2.rx()) {
                this.sendErrorMessage(player, ik.MISSING_EXPERIENCE, null, this.experienceCost);
            }
            arrayList.add(jQ2);
        }
        if (this.itemRequirements.size() > 0 && !player.hasPermission($e$4)) {
            jQ2 = new jJ(this.itemRequirements).j(player, 1);
            if (!jQ2.rx()) {
                ItemStack itemStack = this.itemRequirements.get(0);
                this.sendErrorMessage(player, ik.MISSING_ITEM, null, itemStack.hasItemMeta() && itemStack.getItemMeta().hasDisplayName() ? itemStack.getItemMeta().getDisplayName() : lp.a(itemStack.getType()), itemStack.getAmount());
            }
            arrayList.add(jQ2);
        }
        return jQ.g(arrayList);
    }

    public void clear() {
        this.commands.clear();
    }

    public void clearHistory(ik ik2, UUID uUID) {
        ArrayList<ir> arrayList = new ArrayList<ir>();
        if (uUID != null) {
            arrayList.add(this.playerTracking.get(uUID));
        } else {
            arrayList.addAll(this.playerTracking.values());
        }
        switch (ik2.ordinal()) {
            case 1: {
                for (ir ir2 : arrayList) {
                    ir2.nUsed.clear();
                }
                break;
            }
            case 6: {
                for (ir ir3 : arrayList) {
                    ir3.lastUsed.clear();
                }
                break;
            }
            case 7: {
                this.globalCooldowns.clear();
                break;
            }
            default: {
                return;
            }
        }
    }

    public void clearPlayerHistory(UUID uUID) {
        if (uUID == null) {
            this.playerTracking.clear();
        } else {
            this.playerTracking.remove(uUID);
        }
    }

    public void describe(CommandSender commandSender) {
        ArrayList<io> arrayList = new ArrayList<io>();
        ArrayList<io> arrayList2 = new ArrayList<io>();
        for (io object22 : this.commands.values()) {
            if (object22.bnv == im.LEFT || object22.bnv == im.SHIFT_LEFT || object22.bnv == im.BOTH) {
                arrayList.add(object22);
            }
            if (object22.bnv != im.RIGHT && object22.bnv != im.SHIFT_RIGHT && object22.bnv != im.BOTH) continue;
            arrayList2.add(object22);
        }
        ArrayList arrayList3 = new ArrayList();
        if (this.cost > 0.0) {
            arrayList3.add($e$5 + lo.ax(this.cost));
        }
        if (this.experienceCost > 0) {
            arrayList3.add($e$6 + lo.ax(this.experienceCost));
        }
        if (arrayList.size() > 0) {
            arrayList3.add(Messaging.c($e$7, new Object[0]));
            for (io io2 : arrayList) {
                arrayList3.add(this.describe(io2));
            }
        }
        if (arrayList2.size() > 0) {
            arrayList3.add(Messaging.c($e$8, new Object[0]));
            for (io io3 : arrayList2) {
                arrayList3.add(this.describe(io3));
            }
        }
        if (arrayList3.isEmpty()) {
            arrayList3.add(Messaging.c($e$9, new Object[0]));
        } else {
            arrayList3.add(0, this.executionMode.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        Iterator iterator = arrayList3.iterator();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            stringBuilder.append(string);
            stringBuilder.append($e$a);
        }
        Messaging.a(commandSender, stringBuilder.toString().trim());
    }

    private String describe(io io2) {
        String string = Messaging.c($e$b, io2.bnr, lo.ax(io2.bns != 0 ? io2.bns : gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds()), lo.ax(io2.cost > 0.0 ? Double.valueOf(io2.cost) : $e$c), lo.ax(io2.experienceCost > 0 ? Integer.valueOf(io2.experienceCost) : $e$c), io2.aEs);
        if (io2.bnt > 0) {
            string = string + $e$d + lo.ax(io2.bnt) + $e$e;
        }
        if (io2.delay > 0) {
            string = string + $e$f + lo.ax(io2.delay) + $e$10;
        }
        if (io2.aPp > 0) {
            string = string + $e$11 + lo.ax(io2.aPp) + $e$12;
        }
        if (io2.bnu > 0) {
            string = string + $e$11 + lo.ax(io2.bnu) + $e$13;
        }
        if (io2.op) {
            string = string + $e$14;
        }
        if (io2.bnz) {
            string = string + $e$15;
        }
        return string;
    }

    public void dispatch(Player player, im im2) {
        im im3 = player.isSneaking() ? (im2 == im.LEFT ? im.SHIFT_LEFT : im.SHIFT_RIGHT) : im2;
        NPCCommandDispatchEvent nPCCommandDispatchEvent = new NPCCommandDispatchEvent(this.npc, player);
        Bukkit.getServer().getPluginManager().callEvent((Event)nPCCommandDispatchEvent);
        if (nPCCommandDispatchEvent.isCancelled()) {
            return;
        }
        jQ jQ2 = this.chargeGlobalCommandCosts(player, im3);
        if (!jQ2.rx()) {
            return;
        }
        jQ2.run();
        ij ij2 = new ij(this, im3, player);
        NexusCoreAPI.in().a((Entity)player, (Runnable)ij2);
    }

    public double getCost() {
        return this.cost;
    }

    public il getExecutionMode() {
        return this.executionMode;
    }

    public int getExperienceCost() {
        return this.experienceCost;
    }

    private int getNewId() {
        int n2 = 0;
        while (this.commands.containsKey(n2)) {
            ++n2;
        }
        return n2;
    }

    public boolean hasCommandId(int n2) {
        return this.commands.containsKey(n2);
    }

    public boolean isHideErrorMessages() {
        return this.hideErrorMessages;
    }

    private boolean nonZeroOrNegativeOne(double d2) {
        return Math.abs(d2) > 1.0E-4 && Math.abs(-1.0 - d2) > 1.0E-4;
    }

    public boolean rememberLastUsed() {
        return this.rememberLastUsed;
    }

    public void removeCommandById(int n2) {
        this.commands.remove(n2);
    }

    @Override
    public void save(DataKey dataKey) {
        Collection<io> collection = this.commands.values();
        Iterator<ir> iterator = this.playerTracking.values().iterator();
        while (iterator.hasNext()) {
            ir ir2 = iterator.next();
            ir2.a(this.globalCooldowns, collection);
            if (!ir2.lastUsed.isEmpty() || !ir2.nUsed.isEmpty() || this.rememberLastUsed && ir2.lastUsedId != -1) continue;
            iterator.remove();
        }
    }

    public void sendErrorMessage(Player player, ik ik2, Function<String, String> function, Object ... objectArray) {
        if (this.hideErrorMessages) {
            return;
        }
        Set<ik> set = this.executionErrors.get(player.getUniqueId().toString());
        if (set != null) {
            if (set.contains((Object)ik2)) {
                return;
            }
            set.add(ik2);
        }
        String string = Placeholders.a(this.customErrorMessages.getOrDefault((Object)ik2, ik2.setting.asString()), (CommandSender)player, this.npc);
        if (function != null) {
            string = function.apply(string);
        }
        if (string != null && string.trim().length() > 0) {
            Messaging.a((CommandSender)player, Translator.d(string, objectArray));
        }
    }

    public void setCost(double d2) {
        this.cost = d2;
    }

    public void setCustomErrorMessage(ik ik2, String string) {
        this.customErrorMessages.put(ik2, string);
    }

    public void setExecutionMode(il il2) {
        this.executionMode = il2;
    }

    public void setExperienceCost(int n2) {
        this.experienceCost = n2;
    }

    public void setHideErrorMessages(boolean bl2) {
        this.hideErrorMessages = bl2;
    }

    public void setRememberLastUsed(boolean bl2) {
        this.rememberLastUsed = bl2;
    }

    public void setTemporaryPermissions(List<String> list) {
        this.setTemporaryPermissions(list, -1);
    }

    public void setTemporaryPermissions(List<String> list, int n2) {
        this.temporaryPermissions.clear();
        this.temporaryPermissions.addAll(list);
        this.temporaryPermissionsDuration = n2;
    }

    public static /* synthetic */ NPC access$000(CommandTrait commandTrait) {
        return commandTrait.npc;
    }

    public static /* synthetic */ NPC access$100(CommandTrait commandTrait) {
        return commandTrait.npc;
    }

    static {
        $e$0 = nL.h("UZzip3I9sdTam1n2", -514025822);
        $e$1 = nL.h("u0nI4rKpJ0R0W1o0z/ka7ZhcRf00mifrMs3LysfM40FXYeo=", -1806478921);
        $e$2 = nL.h("rZRdOy2ui5gHI1luqFR1OtwANW10stZw5bHGMsh3NH/5iZV0XLU=", 1628298401);
        $e$3 = nL.h("kpKipGxNfZDK9Z7JHI9XUQw04Ul9t2W5tmeTqfuBWP9ntLBbCEPArn0=", 209550161);
        $e$4 = nL.h("n0udfimUmNYxRH8ve6RlUS3JrzpE8Tby2MQSYjKJqNCz+lbhPF79pX6E", -728586378);
        $e$5 = nL.h("DCm0cHl/", 608860501);
        $e$6 = nL.h("3hfvfT8vBGZq", 182133911);
        $e$7 = nL.h("7Cg73bo4sAjKdnaT50kG8/Hq4sRi2x6F6pJTriKXSffG7+Xzu8YtqEUuvnpRUQ==", -1471553759);
        $e$8 = nL.h("MA1fExXEC/2iScS5R98vLaE6lh98q/IHLqClmBQ33s15MsGHfp04TpsvashUWtI=", -1714014389);
        $e$9 = nL.h("5Mq1Gq7gE17IkbV4mbi6D3mTKodzluJOTus5VCMmG6Fs1lvatJHXMw==", 83875996);
        $e$a = nL.h("tA==", -721967452);
        $e$b = nL.h("JXWtEgy2ZM+RQJCaikryyBzOVCiwnF4qgbdq12LoZ+Tc3SHlVxjSg3wfaJn8", -2113993707);
        $e$c = nL.h("vl96dT2dwA==", 1729092582);
        $e$d = nL.h("ArkkfPNxReI=", 1859500133);
        $e$e = nL.h("iss=", 396962292);
        $e$f = nL.h("qezovp988w==", 141523732);
        $e$10 = nL.h("yXc=", 1257399885);
        $e$11 = nL.h("sg==", 612128920);
        $e$12 = nL.h("JFao/jhI", 1521862053);
        $e$13 = nL.h("2zapXpNSYprbU9/4Ag==", 1972903894);
        $e$14 = nL.h("U2jm", -1748174092);
        $e$15 = nL.h("dpi5", 1429413983);
    }
}

