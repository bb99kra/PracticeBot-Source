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
import com.sheldera.practicebot.x.eE;
import com.sheldera.practicebot.x.eF;
import com.sheldera.practicebot.x.eG;
import com.sheldera.practicebot.x.eH;
import com.sheldera.practicebot.x.eK;
import com.sheldera.practicebot.x.fA;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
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

final class eD
implements Listener {
    static final String LU = nL.h("AJTv5GO2Dqe69U24s9X4dE+5UVxqbiBLfacz4cbITso=", -322938359);
    private static final String LV = nL.h("BZPzDMzNSDuh23WlRRiAfCg=", -1973435163);
    private static final List<String> LW;
    private static final Base64.Decoder LX;
    private static final Base64.Encoder LY;
    private final eH LZ;
    private final fu Ma;
    private final Map<String, Long> Mb = new ConcurrentHashMap<String, Long>();
    private final fw Mc;
    private final fA Md;
    private final Random Me = new Random();
    private eK uF;
    private static final /* synthetic */ String Mf;
    private static final /* synthetic */ String Mg;
    private static final /* synthetic */ String Mh;
    private static final /* synthetic */ String Mi;
    private static final /* synthetic */ String Mj;
    private static final /* synthetic */ String Mk;
    private static final /* synthetic */ String Ml;
    private static final /* synthetic */ String Mm;
    private static final /* synthetic */ String Mn;
    private static final /* synthetic */ String Mo;
    private static final /* synthetic */ String Mp;
    private static final /* synthetic */ String Mq;
    private static final /* synthetic */ String Mr;
    private static final /* synthetic */ String Ms;
    private static final /* synthetic */ String Mt;
    private static final /* synthetic */ String Mu;
    private static final /* synthetic */ String Mv;
    private static final /* synthetic */ String Mw;
    private static final /* synthetic */ String Mx;
    private static final /* synthetic */ String My;
    private static final /* synthetic */ String Mz;
    private static final /* synthetic */ String MA;
    private static final /* synthetic */ String MB;
    private static final /* synthetic */ String MC;
    private static final /* synthetic */ String MD;
    private static final /* synthetic */ String ME;
    private static final /* synthetic */ String MF;
    private static final /* synthetic */ String MG;
    private static final /* synthetic */ String MH;
    private static final /* synthetic */ String MI;
    private static final /* synthetic */ String MJ;
    private static final /* synthetic */ String MK;
    private static final /* synthetic */ String ML;
    private static final /* synthetic */ String MM;
    private static final /* synthetic */ String MN;
    private static final /* synthetic */ String MO;
    private static final /* synthetic */ String MP;
    private static final /* synthetic */ String MQ;
    private static final /* synthetic */ String MR;
    private static final /* synthetic */ String MS;
    private static final /* synthetic */ String MT;
    private static final /* synthetic */ String MU;
    private static final /* synthetic */ String MV;

    eD(fw fw2, fA fA2, eH eH2, fu fu2) {
        this.Mc = fw2;
        this.Md = fA2;
        this.LZ = eH2;
        this.Ma = fu2;
    }

    void a(eK eK2) {
        this.uF = eK2;
    }

    void fQ() {
        this.Mb.clear();
    }

    List<String> fW() {
        return LW;
    }

    void a(NPC nPC, eG eG2) {
        nPC.mU().n0(eD.a(eG2));
    }

    List<eE> b(NPC nPC, eG eG2) {
        String string = nPC.mU().b(eD.a(eG2), "");
        if (string.isEmpty()) {
            return new ArrayList<eE>();
        }
        ArrayList<eE> arrayList = new ArrayList<eE>();
        for (String string2 : string.split(Mf, -1)) {
            if (string2.isEmpty()) continue;
            int n2 = string2.indexOf(59);
            String string3 = n2 < 0 ? string2 : string2.substring(0, n2);
            String string4 = "";
            if (n2 >= 0 && n2 + 1 < string2.length()) {
                try {
                    string4 = new String(LX.decode(string2.substring(n2 + 1)), StandardCharsets.UTF_8);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    this.Mc.getLogger().warning(Mg + nPC.mY() + Mh);
                    continue;
                }
            }
            if (!this.z(string3)) continue;
            arrayList.add(new eE(string3, string4));
        }
        return arrayList;
    }

    boolean z(String string) {
        return string != null && LW.contains(eD.normalize(string));
    }

    boolean aa(String string) {
        String string2 = eD.normalize(string);
        return !string2.equals(Mi) && !string2.equals(Mj);
    }

    void a(NPC nPC, eG eG2, List<eE> list) {
        if (list.isEmpty()) {
            this.a(nPC, eG2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (eE eE2 : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append('\n');
            }
            stringBuilder.append(eD.normalize(eE2.fX())).append(';').append(LY.encodeToString(eE2.value().getBytes(StandardCharsets.UTF_8)));
        }
        nPC.mU().f(eD.a(eG2), stringBuilder.toString());
    }

    void a(NPC nPC, long l2) {
        if (l2 <= 0L) {
            nPC.mU().n0(Mk);
        } else {
            nPC.mU().f(Mk, l2);
        }
    }

    long b(NPC nPC) {
        Number number = nPC.mU().b(Mk, 0L);
        return Math.max(0L, number.longValue());
    }

    void a(NPC nPC, Player player, eG eG2) {
        this.b(nPC, player, eG2);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onLeftClick(NPCLeftClickEvent nPCLeftClickEvent) {
        this.b(nPCLeftClickEvent.getNPC(), nPCLeftClickEvent.kY(), eG.LEFT_CLICK);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onRightClick(NPCRightClickEvent nPCRightClickEvent) {
        this.b(nPCRightClickEvent.getNPC(), nPCRightClickEvent.kY(), eG.RIGHT_CLICK);
    }

    private String a(String string, NPC nPC, Player player) {
        return this.Md.a(string, player, nPC).replace(Ml, player.getName()).replace(Mm, fI.s(nPC)).replace(Mn, String.valueOf(nPC.mY()));
    }

    private void a(Player player, String string) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(Mo);
            dataOutputStream.writeUTF(string);
            player.sendPluginMessage((Plugin)this.Mc, Mp, byteArrayOutputStream.toByteArray());
        }
        catch (Exception exception) {
            this.Mc.getLogger().warning(Mq + player.getName() + Mr + string + Ms);
        }
    }

    private void b(NPC nPC, Player player, eG eG2) {
        if (this.uF != null && this.uF.e(nPC, eG2)) {
            return;
        }
        ArrayList<eE> arrayList = new ArrayList<eE>(this.b(nPC, eG.ANY_CLICK));
        arrayList.addAll(this.b(nPC, eG2));
        if (arrayList.isEmpty()) {
            return;
        }
        long l2 = System.currentTimeMillis();
        long l3 = this.b(nPC);
        String string = nPC.iE() + Mt + player.getUniqueId();
        Long l4 = this.Mb.get(string);
        if (l4 != null && l4 > l2) {
            return;
        }
        if (l3 > 0L) {
            this.Mb.put(string, l2 + l3);
        } else {
            this.Mb.remove(string);
        }
        this.a(nPC, player, arrayList, 0);
    }

    private void a(NPC nPC, Player player, List<eE> list, int n2) {
        if (n2 >= list.size() || !player.isOnline()) {
            return;
        }
        eE eE2 = list.get(n2);
        String string = eE2.fX();
        String string2 = this.a(eE2.value(), nPC, player);
        this.LZ.a(nPC, string);
        if (string.equals(Mu)) {
            long l2;
            try {
                l2 = Long.parseLong(string2);
            }
            catch (NumberFormatException numberFormatException) {
                this.Mc.getLogger().warning(Mv + nPC.mY() + Mw + string2);
                this.a(nPC, player, list, n2 + 1);
                return;
            }
            long l3 = Math.max(0L, Math.min(l2, 86400L)) * 20L;
            NexusCoreAPI.in().a((Entity)player, () -> this.a(nPC, player, list, n2 + 1), l3);
            return;
        }
        if (string.equals(Mi)) {
            if (n2 + 1 < list.size()) {
                int n3 = n2 + 1 + this.Me.nextInt(list.size() - n2 - 1);
                this.a(nPC, player, Collections.singletonList(list.get(n3)), 0);
            }
            return;
        }
        if (string.equals(Mx)) {
            String string3;
            boolean bl2 = string2.startsWith(My);
            String string4 = string3 = bl2 ? string2.substring(1) : string2;
            if (player.hasPermission(string3) == bl2) {
                this.Ma.a((CommandSender)player, Mz);
                return;
            }
        } else if (string.equals(MA)) {
            if (!this.b(player, string2)) {
                this.Ma.a((CommandSender)player, MB);
                return;
            }
        } else if (string.equals(MC)) {
            Messaging.a((CommandSender)player, string2);
        } else if (string.equals(MD)) {
            String string5 = eD.ac(string2);
            if (string5.toLowerCase(Locale.ROOT).startsWith(ME)) {
                this.a(player, string5.substring(ME.length()).trim());
            } else {
                player.performCommand(string5);
            }
        } else if (string.equals(MF)) {
            String string6 = eD.ac(string2);
            NexusCoreAPI.in().i(() -> {
                ConsoleCommandSender consoleCommandSender = Bukkit.getConsoleSender();
                Bukkit.dispatchCommand((CommandSender)consoleCommandSender, (String)string6);
            });
        } else if (string.equals(MG)) {
            Location location = this.a(nPC, player, string2);
            if (location == null) {
                this.Ma.a((CommandSender)player, MH);
                return;
            }
            SpigotUtil.b((Entity)player, location, PlayerTeleportEvent.TeleportCause.PLUGIN);
        } else if (string.equals(MI)) {
            this.a(player, string2.trim());
        } else if (string.equals(MJ)) {
            try {
                player.playSound(player.getLocation(), string2, 1.0f, 1.0f);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.Mc.getLogger().warning(MK + nPC.mY() + Mw + string2);
            }
        } else if (string.equals(ML)) {
            eF eF2 = this.ab(string2);
            if (eF2 == null || !this.Md.bc(eF2.key)) {
                this.Mc.getLogger().warning(MM + nPC.mY() + Mw + string2);
                return;
            }
            this.Md.b(player.getUniqueId(), nPC, eF2.key, eF2.MX);
        } else if (string.equals(MN)) {
            eF eF3 = this.ab(string2);
            if (eF3 == null || !this.Md.bc(eF3.key)) {
                this.Mc.getLogger().warning(MO + nPC.mY() + Mw + string2);
                return;
            }
            try {
                this.Md.a(player.getUniqueId(), nPC, eF3.key, Long.parseLong(eF3.MX));
            }
            catch (NumberFormatException numberFormatException) {
                this.Mc.getLogger().warning(MP + nPC.mY() + Mw + string2);
                return;
            }
        } else if (string.equals(MQ)) {
            if (!this.Md.bc(string2.trim())) {
                this.Mc.getLogger().warning(MR + nPC.mY() + Mw + string2);
                return;
            }
            this.Md.a(player.getUniqueId(), nPC, string2.trim());
        }
        this.a(nPC, player, list, n2 + 1);
    }

    private eF ab(String string) {
        int n2 = string.indexOf(61);
        if (n2 < 0) {
            n2 = string.indexOf(32);
        }
        if (n2 <= 0 || n2 + 1 >= string.length()) {
            return null;
        }
        return new eF(string.substring(0, n2).trim(), string.substring(n2 + 1).trim());
    }

    private Location a(NPC nPC, Player player, String string) {
        if (string.equalsIgnoreCase(MS)) {
            Location location = nPC.nr();
            return location == null || location.getWorld() == null ? null : location.clone();
        }
        String[] stringArray = string.trim().replace(',', ' ').split(MT);
        if (stringArray.length < 3 || stringArray.length > 4) {
            return null;
        }
        try {
            double d2 = Double.parseDouble(stringArray[0]);
            double d3 = Double.parseDouble(stringArray[1]);
            double d4 = Double.parseDouble(stringArray[2]);
            if (!(Double.isFinite(d2) && Double.isFinite(d3) && Double.isFinite(d4))) {
                return null;
            }
            World world = stringArray.length == 4 ? Bukkit.getWorld((String)stringArray[3]) : player.getWorld();
            return world == null ? null : new Location(world, d2, d3, d4);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private boolean b(Player player, String string) {
        String[] stringArray = string.trim().split(MT);
        if (stringArray.length == 0 || stringArray[0].isEmpty()) {
            return false;
        }
        boolean bl2 = stringArray[0].startsWith(My);
        String string2 = bl2 ? stringArray[0].substring(1) : stringArray[0];
        Material material = Material.matchMaterial((String)string2);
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
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack == null || itemStack.getType() != material) continue;
            n3 += itemStack.getAmount();
        }
        return n3 >= n2 != bl2;
    }

    private static String a(eG eG2) {
        return MU + eG2.name().toLowerCase(Locale.ROOT);
    }

    static String normalize(String string) {
        return string.toLowerCase(Locale.ROOT).replace('-', '_');
    }

    private static String ac(String string) {
        return string.startsWith(MV) ? string.substring(1) : string;
    }

    static {
        Mf = nL.h("uEo=", 16862371);
        Mg = nL.h("CqAIe1T/+2Q8Se8+XU1d1NFJzUW2ok1VussU2G54td2/69UC12w=", 672691622);
        Mh = nL.h("UA==", 1828844216);
        Mi = nL.h("sLCD1O2rMLknM3YN95wHsjZCxncu", 789700068);
        Mj = nL.h("/wxEf6QPs3LaHLhCvw8VnA==", 1871345423);
        Mk = nL.h("/lFhynKvEMgBGEpdK0KtbwL/XPFIQYj4AVCJ4rqgYT0=", 145748789);
        Ml = nL.h("2ynDDEG4qtQ=", -1854771153);
        Mm = nL.h("G4Iv+cc=", -1696048726);
        Mn = nL.h("KSGFQvOwEQs=", -937467356);
        Mo = nL.h("7kIQZ+HPsg==", -1466758776);
        Mp = nL.h("7mAEapUdDkIJLg==", 190028279);
        Mq = nL.h("XC1iItUv98ka5n/aRxyYxE3s", -1668697564);
        Mr = nL.h("7eWlQfwYNLpYlKB/", 1975726236);
        Ms = nL.h("rkM=", -771648786);
        Mt = nL.h("GQ==", 1820784556);
        Mu = nL.h("9+G7PQ==", -246800909);
        Mv = nL.h("kMdDnbEqGWSeF5ERRihHPkXiCXPHe4VLykm3fA==", 1891115530);
        Mw = nL.h("pxk=", 237951800);
        Mx = nL.h("aukDkniUXuh/+ehyTOoW", -1359848229);
        My = nL.h("Mg==", 1537388869);
        Mz = nL.h("k9W458dSYGeoI20yDqWwMAkqbG3zCDzBhVE6JhCyOua2AmYKcz+SQgW5/CytnxTOhjY=", 1973447480);
        MA = nL.h("1bSxECGWWxmL", 509008758);
        MB = nL.h("HmhxP75WsWdcEIEgohu6FrURkFaTMQ9LoJaDqBLyhrh5Pg==", -714658269);
        MC = nL.h("Ey7Ik0Xlzg==", -1812876912);
        MD = nL.h("zuokxLpkWVXhttC7RiM=", -2147042307);
        ME = nL.h("bf0RDac+PQ==", -619742843);
        MF = nL.h("blfKY6jh32bdRlRQrllT", -484050335);
        MG = nL.h("hwRaQbqnM5Y=", -1162168431);
        MH = nL.h("K9HC3K1vcO8SZfqDIdu5wZJtQTE+9wl+QHBYRkWTP7HsM10oLk0KMw==", 2010755176);
        MI = nL.h("h0reU7YgFhgORzSdjj0=", -1640852427);
        MJ = nL.h("pjWExWzH+vYR7w==", -1086205620);
        MK = nL.h("A9dx1FwtYVXmoW4r6KJYw5Qwyvw8MxIsueKIB40=", 619686427);
        ML = nL.h("9sW/ZdAxPuOq", -1844734276);
        MM = nL.h("jiCG7dBwaj2aYejOBEtZC80yERlVbBb/TNeDr0Y0FSKV", -1016565314);
        MN = nL.h("AnDEAtAhLUZ9", -1731604016);
        MO = nL.h("PP8f4TxLrwTmf23VbNIBGawxi4KuOw84NXVpBl1I7qwZ", -1265456020);
        MP = nL.h("Hshq5vukzvhAHRktyZUeAqqOMmzT8qNVg4M5voMTcnxp", -1962917782);
        MQ = nL.h("geG9YtM1ft3L/7U=", -360129058);
        MR = nL.h("Mn7TE0cOJsfY9KV3K4u+uQ0CFbyOTZndqhrnmg5+CdK5djU=", -1965793698);
        MS = nL.h("J6H4", -197857621);
        MT = nL.h("hmQM", -86208312);
        MU = nL.h("D9TOSxzyPSdrsCr4AuyevbU=", 1012680796);
        MV = nL.h("bA==", 1470903684);
        LW = Collections.unmodifiableList(Arrays.asList(MC, MD, MF, MG, MI, Mu, Mi, Mj, Mx, MA, MJ, ML, MN, MQ));
        LX = Base64.getUrlDecoder();
        LY = Base64.getUrlEncoder().withoutPadding();
    }
}

