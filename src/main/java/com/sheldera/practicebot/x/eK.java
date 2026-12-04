/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eE;
import com.sheldera.practicebot.x.eG;
import com.sheldera.practicebot.x.eH;
import com.sheldera.practicebot.x.eL;
import com.sheldera.practicebot.x.eM;
import com.sheldera.practicebot.x.eN;
import com.sheldera.practicebot.x.eO;
import com.sheldera.practicebot.x.eP;
import com.sheldera.practicebot.x.eQ;
import com.sheldera.practicebot.x.fA;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

final class eK
implements Listener {
    private static final String NI = nL.h("zZtDEXGz5DBXIXJO/O4TR0WncOTUp4Mq", -617130959);
    private static final int NJ = 256;
    private static final int NK = 45;
    private static final Base64.Decoder NL;
    private static final Base64.Encoder NM;
    private final eD NN;
    private final eH NO;
    private final fu NP;
    private final Map<String, Long> NQ = new ConcurrentHashMap<String, Long>();
    private final fw NR;
    private final fA NS;
    private final Random NT = new Random();
    private static final /* synthetic */ String NU;
    private static final /* synthetic */ String NV;
    private static final /* synthetic */ String NW;
    private static final /* synthetic */ String NX;
    private static final /* synthetic */ String NY;
    private static final /* synthetic */ String NZ;
    private static final /* synthetic */ String Oa;
    private static final /* synthetic */ String Ob;
    private static final /* synthetic */ String Oc;
    private static final /* synthetic */ String Od;
    private static final /* synthetic */ String Oe;
    private static final /* synthetic */ String Of;
    private static final /* synthetic */ String Og;
    private static final /* synthetic */ String Oh;
    private static final /* synthetic */ String Oi;
    private static final /* synthetic */ String Oj;
    private static final /* synthetic */ String Ok;
    private static final /* synthetic */ String Ol;
    private static final /* synthetic */ String Om;
    private static final /* synthetic */ String On;
    private static final /* synthetic */ String Oo;
    private static final /* synthetic */ String Op;
    private static final /* synthetic */ String Oq;
    private static final /* synthetic */ String Or;
    private static final /* synthetic */ String Os;
    private static final /* synthetic */ String Ot;
    private static final /* synthetic */ String Ou;
    private static final /* synthetic */ String Ov;
    private static final /* synthetic */ String Ow;
    private static final /* synthetic */ String Ox;
    private static final /* synthetic */ String Oy;
    private static final /* synthetic */ String Oz;
    private static final /* synthetic */ String OA;
    private static final /* synthetic */ String OB;
    private static final /* synthetic */ String OC;
    private static final /* synthetic */ String OD;
    private static final /* synthetic */ String OE;
    private static final /* synthetic */ String OF;
    private static final /* synthetic */ String OG;
    private static final /* synthetic */ String OH;
    private static final /* synthetic */ String OI;

    eK(fw fw2, eD eD2, fA fA2, eH eH2, fu fu2) {
        this.NR = fw2;
        this.NN = eD2;
        this.NS = fA2;
        this.NO = eH2;
        this.NP = fu2;
    }

    eN a(NPC nPC, eG eG2, eO eO2, String string) {
        eM eM2 = this.d(nPC, eG2);
        if (eM2.OP.size() >= 45) {
            throw new IllegalStateException(NU);
        }
        String string2 = this.c(eM2);
        eN eN2 = new eN(string2, eO2, string == null ? "" : string, "", "", eM2.OP.size() % 9, eM2.OP.size() / 9, eO2 == eO.LOOP ? 3 : 0);
        eM2.OP.put(string2, eN2);
        if (eM2.OO.isEmpty()) {
            eM2.OO = string2;
        }
        this.a(nPC, eG2, eM2);
        return eN2;
    }

    void a(NPC nPC, eG eG2) {
        nPC.mU().n0(this.a(eG2));
    }

    void a(NPC nPC, eG eG2, String string, String string2, boolean bl2) {
        eM eM2 = this.d(nPC, eG2);
        eN eN2 = eM2.OP.get(string);
        if (eN2 == null || !string2.isEmpty() && !eM2.OP.containsKey(string2)) {
            throw new IllegalArgumentException(NV);
        }
        if (bl2) {
            eN2.OR = string2;
        } else {
            eN2.OV = string2;
        }
        eQ eQ2 = this.a(eM2);
        if (!eQ2.Pa.isEmpty()) {
            if (bl2) {
                eN2.OR = "";
            } else {
                eN2.OV = "";
            }
            throw new IllegalArgumentException(eQ2.Pa.get(0));
        }
        this.a(nPC, eG2, eM2);
    }

    void fQ() {
        this.NQ.clear();
    }

    eM c(NPC nPC, eG eG2) {
        return this.ah(nPC.mU().b(this.a(eG2), ""));
    }

    eM d(NPC nPC, eG eG2) {
        eM eM2 = this.c(nPC, eG2);
        if (!eM2.OP.isEmpty()) {
            return eM2;
        }
        List<eE> list = this.NN.b(nPC, eG2);
        String string = "";
        for (eE eE2 : list) {
            eO eO2 = eO.fromLegacy(eE2.fX());
            eN eN2 = new eN(Integer.toString(eM2.OP.size() + 1), eO2, eE2.value(), "", "", eM2.OP.size() % 9, eM2.OP.size() / 9, eO2 == eO.LOOP ? 3 : 0);
            eM2.OP.put(eN2.OS, eN2);
            if (eM2.OO.isEmpty()) {
                eM2.OO = eN2.OS;
            }
            if (!string.isEmpty()) {
                eM2.OP.get((Object)string).OV = eN2.OS;
            }
            string = eN2.OS;
        }
        return eM2;
    }

    boolean e(NPC nPC, eG eG2) {
        return !this.c((NPC)nPC, (eG)eG.ANY_CLICK).OP.isEmpty() || !this.c((NPC)nPC, (eG)eG2).OP.isEmpty();
    }

    void a(NPC nPC, eG eG2, String string, int n2, int n3) {
        eM eM2 = this.d(nPC, eG2);
        eN eN2 = eM2.OP.get(string);
        if (eN2 == null) {
            throw new IllegalArgumentException(NV);
        }
        int n4 = Math.max(0, Math.min(8, n2));
        int n5 = Math.max(0, Math.min(4, n3));
        for (eN eN3 : eM2.OP.values()) {
            if (eN3 == eN2 || eN3.OQ != n4 || eN3.OW != n5) continue;
            eN3.OQ = eN2.OQ;
            eN3.OW = eN2.OW;
            break;
        }
        eN2.OQ = n4;
        eN2.OW = n5;
        this.a(nPC, eG2, eM2);
    }

    void a(NPC nPC, eG eG2, String string, String string2) {
        eM eM2 = this.d(nPC, eG2);
        eN eN2 = eM2.OP.get(string);
        if (eN2 == null) {
            throw new IllegalArgumentException(NV);
        }
        eN2.value = string2 == null ? "" : string2;
        this.a(nPC, eG2, eM2);
    }

    @EventHandler(priority=EventPriority.NORMAL, ignoreCancelled=true)
    public void onLeftClick(NPCLeftClickEvent nPCLeftClickEvent) {
        this.b(nPCLeftClickEvent.getNPC(), nPCLeftClickEvent.kY(), eG.LEFT_CLICK);
    }

    @EventHandler(priority=EventPriority.NORMAL, ignoreCancelled=true)
    public void onRightClick(NPCRightClickEvent nPCRightClickEvent) {
        this.b(nPCRightClickEvent.getNPC(), nPCRightClickEvent.kY(), eG.RIGHT_CLICK);
    }

    void a(NPC nPC, eG eG2, String string) {
        eM eM2 = this.d(nPC, eG2);
        if (eM2.OP.remove(string) == null) {
            throw new IllegalArgumentException(NV);
        }
        for (eN eN2 : eM2.OP.values()) {
            if (eN2.OV.equals(string)) {
                eN2.OV = "";
            }
            if (!eN2.OR.equals(string)) continue;
            eN2.OR = "";
        }
        if (eM2.OO.equals(string)) {
            eM2.OO = eM2.OP.isEmpty() ? "" : eM2.OP.keySet().iterator().next();
        }
        this.a(nPC, eG2, eM2);
    }

    void a(NPC nPC, eG eG2, eM eM2) {
        eQ eQ2 = this.a(eM2);
        if (!eQ2.Pa.isEmpty()) {
            throw new IllegalArgumentException(eQ2.Pa.get(0));
        }
        nPC.mU().f(this.a(eG2), this.b(eM2));
        this.NN.a(nPC, eG2);
    }

    void b(NPC nPC, eG eG2, String string) {
        eM eM2 = this.d(nPC, eG2);
        if (!eM2.OP.containsKey(string)) {
            throw new IllegalArgumentException(NV);
        }
        eM2.OO = string;
        this.a(nPC, eG2, eM2);
    }

    eQ a(eM eM2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        if (eM2.OP.size() > 45) {
            arrayList.add(NW);
        }
        if (!eM2.OP.isEmpty() && !eM2.OP.containsKey(eM2.OO)) {
            arrayList.add(NX);
        }
        for (eN object : eM2.OP.values()) {
            if (!object.OV.isEmpty() && !eM2.OP.containsKey(object.OV)) {
                arrayList.add(NY + object.OS + NZ + object.OV + Oa);
            }
            if (!object.OR.isEmpty() && !eM2.OP.containsKey(object.OR)) {
                arrayList.add(NY + object.OS + Ob);
            }
            if (object.OX.isCondition() && object.OR.isEmpty()) {
                arrayList2.add(Oc + object.OS + Od);
            }
            if (object.OX != eO.LOOP || object.OU >= 1 && object.OU <= 64) continue;
            arrayList.add(Oe + object.OS + Of);
        }
        if (arrayList.isEmpty() && !eM2.OP.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this.a(eM2, eM2.OO, linkedHashSet);
            for (String string : eM2.OP.keySet()) {
                if (linkedHashSet.contains(string)) continue;
                arrayList2.add(NY + string + Og);
            }
            this.a(eM2, eM2.OO, new HashMap<String, Integer>(), new ArrayDeque<String>(), arrayList);
        }
        return new eQ(arrayList, arrayList2);
    }

    private String a(String string, NPC nPC, Player player) {
        return this.NS.a(string, player, nPC).replace(Oh, player.getName()).replace(Oi, fI.s(nPC)).replace(Oj, Integer.toString(nPC.mY()));
    }

    private void a(eM eM2, String string, Set<String> set) {
        if (string.isEmpty() || !set.add(string)) {
            return;
        }
        eN eN2 = eM2.OP.get(string);
        if (eN2 == null) {
            return;
        }
        this.a(eM2, eN2.OV, set);
        this.a(eM2, eN2.OR, set);
    }

    private void a(eM eM2, String string, Map<String, Integer> map, Deque<String> deque, List<String> list) {
        if (string.isEmpty() || !eM2.OP.containsKey(string) || map.getOrDefault(string, 0) == 2) {
            return;
        }
        if (map.getOrDefault(string, 0) == 1) {
            boolean bl2 = false;
            ArrayList<String> arrayList = new ArrayList<String>();
            for (String string2 : deque) {
                arrayList.add(string2);
                eN eN2 = eM2.OP.get(string2);
                if (eN2 != null && eN2.OX == eO.LOOP) {
                    bl2 = true;
                }
                if (!string2.equals(string)) continue;
                break;
            }
            if (!bl2) {
                Collections.reverse(arrayList);
                String string3 = Ok + String.join((CharSequence)Ol, arrayList) + Om;
                if (!list.contains(string3)) {
                    list.add(string3);
                }
            }
            return;
        }
        map.put(string, 1);
        deque.push(string);
        eN eN3 = eM2.OP.get(string);
        this.a(eM2, eN3.OV, map, deque, list);
        this.a(eM2, eN3.OR, map, deque, list);
        deque.pop();
        map.put(string, 2);
    }

    private void a(Player player, String string) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(On);
            dataOutputStream.writeUTF(string);
            player.sendPluginMessage((Plugin)this.NR, Oo, byteArrayOutputStream.toByteArray());
        }
        catch (Exception exception) {
            this.NR.getLogger().warning(Op + player.getName() + Oq + string + Or);
        }
    }

    private eM ah(String string) {
        eM eM2 = new eM();
        if (string == null || string.isEmpty()) {
            return eM2;
        }
        String[] stringArray = string.split(Os, -1);
        if (stringArray.length == 0 || !stringArray[0].startsWith(Ot)) {
            return eM2;
        }
        eM2.OO = stringArray[0].substring(3);
        for (int i2 = 1; i2 < stringArray.length; ++i2) {
            String[] stringArray2 = stringArray[i2].split(Ou, -1);
            if (stringArray2.length != 9) continue;
            try {
                String string2 = stringArray2[0];
                eO eO2 = eO.valueOf(stringArray2[1]);
                String string3 = new String(NL.decode(stringArray2[2]), StandardCharsets.UTF_8);
                eN eN2 = new eN(string2, eO2, string3, stringArray2[3], stringArray2[4], Integer.parseInt(stringArray2[5]), Integer.parseInt(stringArray2[6]), Integer.parseInt(stringArray2[7]));
                eN2.OT = new String(NL.decode(stringArray2[8]), StandardCharsets.UTF_8);
                if (!string2.matches(Ov) || eM2.OP.size() >= 45) continue;
                eM2.OP.put(string2, eN2);
                continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        return eM2;
    }

    private String b(eM eM2) {
        StringBuilder stringBuilder = new StringBuilder(Ot).append(eM2.OO);
        for (eN eN2 : eM2.OP.values()) {
            stringBuilder.append('\n').append(eN2.OS).append(';').append(eN2.OX.name()).append(';').append(NM.encodeToString(eN2.value.getBytes(StandardCharsets.UTF_8))).append(';').append(eN2.OV).append(';').append(eN2.OR).append(';').append(eN2.OQ).append(';').append(eN2.OW).append(';').append(eN2.OU).append(';').append(NM.encodeToString(eN2.OT.getBytes(StandardCharsets.UTF_8)));
        }
        return stringBuilder.toString();
    }

    private void b(NPC nPC, Player player, eG eG2) {
        eM eM2 = this.c(nPC, eG.ANY_CLICK);
        eM eM3 = this.c(nPC, eG2);
        if (eM2.OP.isEmpty() && eM3.OP.isEmpty()) {
            return;
        }
        long l2 = System.currentTimeMillis();
        long l3 = this.NN.b(nPC);
        String string = nPC.iE() + Ow + player.getUniqueId();
        Long l4 = this.NQ.get(string);
        if (l4 != null && l4 > l2) {
            return;
        }
        if (l3 > 0L) {
            this.NQ.put(string, l2 + l3);
        } else {
            this.NQ.remove(string);
        }
        if (!eM2.OP.isEmpty()) {
            this.a(new eL(nPC, player, eM2), eM2.OO);
        }
        if (!eM3.OP.isEmpty()) {
            this.a(new eL(nPC, player, eM3), eM3.OO);
        }
    }

    private void a(eL eL2, String string) {
        if (string.isEmpty() || !eL2.OM.isOnline() || ++eL2.OK > 256) {
            if (eL2.OK > 256) {
                this.NR.getLogger().warning(Ox + eL2.npc.mY() + Oy);
            }
            return;
        }
        eN eN2 = eL2.OJ.OP.get(string);
        if (eN2 == null) {
            return;
        }
        int n4 = eL2.ON.merge(eN2.OS, 1, (n2, n3) -> n2 + n3);
        if (n4 > 64) {
            this.NR.getLogger().warning(Oz + eL2.npc.mY() + Oa);
            return;
        }
        String string2 = this.a(eN2.value, eL2.npc, eL2.OM);
        this.NO.a(eL2.npc, eN2.OX.name().toLowerCase(Locale.ROOT));
        if (eN2.OX == eO.END) {
            return;
        }
        if (eN2.OX == eO.WAIT) {
            long l2 = this.ai(string2);
            NexusCoreAPI.in().a((Entity)eL2.OM, () -> this.a(eL2, eN2.OV), l2);
            return;
        }
        if (eN2.OX == eO.LOOP) {
            int n5 = eL2.OL.merge(eN2.OS, 1, (n2, n3) -> n2 + n3);
            this.a(eL2, n5 <= eN2.OU ? eN2.OV : eN2.OR);
            return;
        }
        if (eN2.OX.isCondition()) {
            this.a(eL2, this.a(eN2.OX, string2, eL2) ? eN2.OV : eN2.OR);
            return;
        }
        if (!this.b(eN2.OX, string2, eL2)) {
            return;
        }
        this.a(eL2, eN2.OV);
    }

    private boolean a(eO eO2, String string, eL eL2) {
        if (eO2 == eO.CONDITION_PERMISSION) {
            boolean bl2 = string.startsWith(OA);
            String string2 = bl2 ? string.substring(1) : string;
            return eL2.OM.hasPermission(string2) != bl2;
        }
        if (eO2 == eO.CONDITION_ITEM) {
            boolean bl3;
            Material material;
            String[] stringArray = string.trim().split(OB);
            Material material2 = material = stringArray.length == 0 ? null : Material.matchMaterial((String)stringArray[0].replace(OA, ""));
            if (material == null) {
                return false;
            }
            int n2 = 1;
            if (stringArray.length > 1) {
                try {
                    n2 = Math.max(1, Integer.parseInt(stringArray[1]));
                }
                catch (NumberFormatException numberFormatException) {
                    return false;
                }
            }
            int n3 = 0;
            for (ItemStack itemStack : eL2.OM.getInventory().getContents()) {
                if (itemStack == null || itemStack.getType() != material) continue;
                n3 += itemStack.getAmount();
            }
            boolean bl4 = bl3 = n3 >= n2;
            return string.trim().startsWith(OA) ? !bl3 : bl3;
        }
        if (eO2 == eO.CONDITION_CHANCE) {
            try {
                double d2 = Double.parseDouble(string);
                return this.NT.nextDouble() * 100.0 < Math.max(0.0, Math.min(100.0, d2));
            }
            catch (NumberFormatException numberFormatException) {
                return false;
            }
        }
        eP eP2 = eP.ak(string);
        if (eP2 == null || !this.NS.bc(eP2.OY)) {
            return false;
        }
        String string3 = this.NS.a(eL2.OM.getUniqueId(), eL2.npc, eP2.OY, "");
        if (eO2 == eO.CONDITION_STATE_EQUALS) {
            return string3.equalsIgnoreCase(eP2.OZ);
        }
        try {
            return Double.parseDouble(string3) >= Double.parseDouble(eP2.OZ);
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }

    private String a(eG eG2) {
        return OC + eG2.name().toLowerCase(Locale.ROOT);
    }

    private String c(eM eM2) {
        int n2 = 1;
        while (eM2.OP.containsKey(Integer.toString(n2))) {
            ++n2;
        }
        return Integer.toString(n2);
    }

    private long ai(String string) {
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        try {
            long l2;
            if (string2.endsWith(OD)) {
                l2 = Long.parseLong(string2.substring(0, string2.length() - 2)) / 50L;
            } else if (string2.endsWith(OE)) {
                l2 = Long.parseLong(string2.substring(0, string2.length() - 1));
            } else {
                String string3 = string2.endsWith(OF) ? string2.substring(0, string2.length() - 1) : string2;
                l2 = Math.multiplyExact(Long.parseLong(string3), 20L);
            }
            return Math.max(1L, Math.min(1728000L, l2));
        }
        catch (ArithmeticException | NumberFormatException runtimeException) {
            return 1L;
        }
    }

    private Location a(NPC nPC, Player player, String string) {
        if (string.equalsIgnoreCase(OG)) {
            Location location = nPC.nr();
            return location == null || location.getWorld() == null ? null : location.clone();
        }
        String[] stringArray = string.trim().replace(',', ' ').split(OB);
        if (stringArray.length < 3 || stringArray.length > 4) {
            return null;
        }
        try {
            World world = stringArray.length == 4 ? Bukkit.getWorld((String)stringArray[3]) : player.getWorld();
            double d2 = Double.parseDouble(stringArray[0]);
            double d3 = Double.parseDouble(stringArray[1]);
            double d4 = Double.parseDouble(stringArray[2]);
            if (!(world != null && Double.isFinite(d2) && Double.isFinite(d3) && Double.isFinite(d4))) {
                return null;
            }
            return new Location(world, d2, d3, d4);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private boolean b(eO eO2, String string, eL eL2) {
        Player player = eL2.OM;
        NPC nPC = eL2.npc;
        if (eO2 == eO.MESSAGE) {
            Messaging.a((CommandSender)player, string);
        } else if (eO2 == eO.PLAYER_COMMAND) {
            player.performCommand(this.ac(string));
        } else if (eO2 == eO.CONSOLE_COMMAND) {
            String string2 = this.ac(string);
            NexusCoreAPI.in().i(() -> {
                ConsoleCommandSender consoleCommandSender = Bukkit.getConsoleSender();
                Bukkit.dispatchCommand((CommandSender)consoleCommandSender, (String)string2);
            });
        } else if (eO2 == eO.TELEPORT) {
            Location location = this.a(nPC, player, string);
            if (location == null) {
                this.NP.a((CommandSender)player, OH);
                return false;
            }
            SpigotUtil.b((Entity)player, location, PlayerTeleportEvent.TeleportCause.PLUGIN);
        } else if (eO2 == eO.SEND_TO_SERVER) {
            this.a(player, string.trim());
        } else if (eO2 == eO.PLAY_SOUND) {
            try {
                player.playSound(player.getLocation(), string, 1.0f, 1.0f);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return false;
            }
        } else if (eO2 == eO.SET_STATE || eO2 == eO.ADD_STATE) {
            eP eP2 = eP.ak(string);
            if (eP2 == null || !this.NS.bc(eP2.OY)) {
                return false;
            }
            if (eO2 == eO.SET_STATE) {
                this.NS.b(player.getUniqueId(), nPC, eP2.OY, eP2.OZ);
            } else {
                try {
                    this.NS.a(player.getUniqueId(), nPC, eP2.OY, Long.parseLong(eP2.OZ));
                }
                catch (NumberFormatException numberFormatException) {
                    return false;
                }
            }
        } else if (eO2 == eO.CLEAR_STATE) {
            if (!this.NS.bc(string.trim())) {
                return false;
            }
            this.NS.a(player.getUniqueId(), nPC, string.trim());
        } else if (eO2 == eO.OPEN_SHOP) {
            nPC.l(ShopTrait.class).getDefaultShop().display(player);
        }
        return true;
    }

    private String ac(String string) {
        return string.startsWith(OI) ? string.substring(1) : string;
    }

    static {
        NU = nL.h("Vv1ZG6PGD/rgl13pYZySB+/FzEUOj0TNe+OObo7KrZKZmgak", 1339760069);
        NV = nL.h("3GUBql2i/8uR9rsTTD8Sf5uY", -652033086);
        NW = nL.h("8Ha+kv9IVdRa9mWIcwH203Cx4nVExKn9lmmZMAPJrDs=", 450535363);
        NX = nL.h("0HrHnQhRbhAgCezQLmC/MY6EXwjc1qKHAmI=", 120229059);
        NY = nL.h("Q5rg8/Q=", -1749233611);
        NZ = nL.h("y/8l81aZ/rxhaIlxuQgA9Ris707Mx3Qk", 464765035);
        Oa = nL.h("PA==", -1888809964);
        Ob = nL.h("ncQJycGNmSh0D0NN5CU3T9K0JJYA2S4EIun6fg==", -1971691243);
        Oc = nL.h("hH02qW8gU/3tcA==", 774276867);
        Od = nL.h("IXh/5oahhXUtAnKKhEWKi3LK32EQH67kbKI+QbjrUK+p+jwioUm5y57AIrxD0w==", -264241200);
        Oe = nL.h("7+nBpZE=", -842160750);
        Of = nL.h("dWar+M85KuvYLAELstsnQ7CYeFA7VMS8WPMO0hJniI+ryzs=", 2079904952);
        Og = nL.h("Hl2OVeXgfK2zq7aPgz6Vqu8jcvg5hhfGN7N0CzCpRDLJWIREHz4=", -1330964767);
        Oh = nL.h("lsmPdsI7EMg=", -825440346);
        Oi = nL.h("nLWRGCY=", 774652975);
        Oj = nL.h("rcC83UhWnHI=", 1993101394);
        Ok = nL.h("svIClx3N", 2015083476);
        Ol = nL.h("MTCnPQ==", 185302476);
        Om = nL.h("ghou4M3gZXHxxHW3ebor0L8k0c/a8d2kNjXHcmi7HjzbyiPh9/Dpr6gwp64=", -699397519);
        On = nL.h("sQxs1+4URA==", -1863204611);
        Oo = nL.h("+DRSnoGRruUoSw==", -1169246872);
        Op = nL.h("SWVx1yILoB6iMFe5BXjE6XqW", -479482775);
        Oq = nL.h("7f1vHsCJrrnmoG7O", -302000828);
        Or = nL.h("J3Q=", 820900920);
        Os = nL.h("Mow=", -2094465901);
        Ot = nL.h("DLzQ", 83052572);
        Ou = nL.h("Zw==", -1164576839);
        Ov = nL.h("NLFjg7rvBXcz3btQN+JtH9NULA==", 121399466);
        Ow = nL.h("CA==", -459495020);
        Ox = nL.h("fgewrFxJcX13JBJLEKEnfC5OzkbVglMPlbFn1U27gw==", -668905720);
        Oy = nL.h("jZjeOAEG7s8HRVstn7svZ/7AyY7x9LWbTT21homE6yXYGhG9eOs=", 967041601);
        Oz = nL.h("AbQbv0U8ZrYuFOv6vPeumHdRN8c1o4hSlEGkLgr1Mvcn9X2wagI=", -1795993809);
        OA = nL.h("jA==", -1653437537);
        OB = nL.h("GGqJ", -1872054929);
        OC = nL.h("BoOEauv+hGEKuU8afiQXxvUyOpUCeGiL", 1212471459);
        OD = nL.h("jDU=", -309841921);
        OE = nL.h("jQ==", 2105653865);
        OF = nL.h("dw==", -1427906653);
        OG = nL.h("aotk", 956552822);
        OH = nL.h("piuCG3vT/6Eg76jaf8p1dUAISj9NK664xFXraJEilQWhmwFMrRFCWR8xOpA6NDnVJygY7A==", -163674824);
        OI = nL.h("Dg==", -2134356065);
        NL = Base64.getUrlDecoder();
        NM = Base64.getUrlEncoder().withoutPadding();
    }
}

