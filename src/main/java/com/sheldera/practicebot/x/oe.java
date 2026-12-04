/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.profile.PlayerProfile
 *  com.destroystokyo.paper.profile.ProfileProperty
 *  org.bukkit.Bukkit
 *  org.bukkit.Chunk
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import com.sheldera.practicebot.api.event.PracticeBotTemplateApplyCause;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.ob;
import com.sheldera.practicebot.x.oc;
import com.sheldera.practicebot.x.oh;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.oj;
import com.sheldera.practicebot.x.ok;
import com.sheldera.practicebot.x.ol;
import com.sheldera.practicebot.x.om;
import com.sheldera.practicebot.x.on;
import com.sheldera.practicebot.x.op;
import com.sheldera.practicebot.x.oq;
import com.sheldera.practicebot.x.os;
import com.sheldera.practicebot.x.qP;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uJ;
import com.sheldera.practicebot.x.uK;
import com.sheldera.practicebot.x.uL;
import com.sheldera.practicebot.x.uM;
import com.sheldera.practicebot.x.uN;
import com.sheldera.practicebot.x.uO;
import com.sheldera.practicebot.x.uP;
import com.sheldera.practicebot.x.uQ;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.uS;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.uc;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.ue;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.uo;
import com.sheldera.practicebot.x.up;
import com.sheldera.practicebot.x.vm;
import com.sheldera.practicebot.x.wc;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class oe {
    public static final String ctd = nL.h("GPjeWd4o0FU=", -1603347137);
    private static final long cte = 10L;
    private static final int ctf = 24;
    private static final float ctg = 64.0f;
    private static final float cth = 128.0f;
    private static final float cti = 512.0f;
    private static final long ctj = 10000L;
    private static final int ctk = 12;
    private static final long ctl = 2L;
    private static final long ctm = 200L;
    private static final int ctn = 8;
    private static final String cto = nL.h("eEpq+GmNuv0+V30=", 399797789);
    private static final String ctp = nL.h("ZZbJIfpUU2IlBOWl168tttVCPtjmjQBExmLyxOQEew==", 566839338);
    private static final String ctq = nL.h("rypQViu8N7QSx0409RopH7YQEEYZpvkE8Xs=", 2108074952);
    private static final String ctr = nL.h("dJ7EDYQZe1/G++nj4lvwGrfe8VQCbyVL", 378187175);
    static final String cts = nL.h("d0b9Md/EiGhRKF46Pc3hq/j68Ro0211Vr6I/VwME", 1858418838);
    private static final String ctt = nL.h("vW3CcOfqyPGH/4s=", 1117765312);
    private static final String ctu = nL.h("S9HLK+TvtgT2UjkeQldD", -1239855831);
    public static final String ctv = nL.h("mIp6slLLij44Yerbmt+3lBDOgI3BxY6d", -655483476);
    private final PracticeBotPlugin ctw;
    private final nO ctx;
    private final oc cty;
    private final qP ctz;
    private final oq ctA;
    private final Map<UUID, on> ctB = new ConcurrentHashMap<UUID, on>();
    private final Map<Integer, UUID> ctC = new ConcurrentHashMap<Integer, UUID>();
    private final Map<Integer, ud> ctD = new ConcurrentHashMap<Integer, ud>();
    private final Map<UUID, Integer> ctE = new ConcurrentHashMap<UUID, Integer>();
    private final Map<Integer, UUID> ctF = new ConcurrentHashMap<Integer, UUID>();
    private final Map<Integer, UUID> ctG = new ConcurrentHashMap<Integer, UUID>();
    private final Map<Integer, String> ctH = new ConcurrentHashMap<Integer, String>();
    private final Map<Integer, String> ctI = new ConcurrentHashMap<Integer, String>();
    private final Map<Integer, oh> ctJ = new ConcurrentHashMap<Integer, oh>();
    private final Map<String, ok> ctK = new ConcurrentHashMap<String, ok>();
    private final Map<String, CompletableFuture<ok>> ctL = new ConcurrentHashMap<String, CompletableFuture<ok>>();
    private final Set<Integer> ctM = ConcurrentHashMap.newKeySet();
    private static final /* synthetic */ String ctN;
    private static final /* synthetic */ String ctO;
    private static final /* synthetic */ String ctP;
    private static final /* synthetic */ String ctQ;
    private static final /* synthetic */ String ctR;
    private static final /* synthetic */ String ctS;
    private static final /* synthetic */ String ctT;
    private static final /* synthetic */ String ctU;
    private static final /* synthetic */ String ctV;
    private static final /* synthetic */ String ctW;
    private static final /* synthetic */ String ctX;
    private static final /* synthetic */ String ctY;
    private static final /* synthetic */ String ctZ;
    private static final /* synthetic */ String cua;
    private static final /* synthetic */ String cub;
    private static final /* synthetic */ String cuc;
    private static final /* synthetic */ String cud;
    private static final /* synthetic */ String cue;
    private static final /* synthetic */ String cuf;
    private static final /* synthetic */ String cug;
    private static final /* synthetic */ String cuh;
    private static final /* synthetic */ String cui;
    private static final /* synthetic */ String cuj;
    private static final /* synthetic */ String cuk;
    private static final /* synthetic */ String cul;
    private static final /* synthetic */ String cum;
    private static final /* synthetic */ String cun;
    private static final /* synthetic */ String cuo;
    private static final /* synthetic */ String cup;
    private static final /* synthetic */ String cuq;
    private static final /* synthetic */ String cur;
    private static final /* synthetic */ String cus;
    private static final /* synthetic */ String cut;
    private static final /* synthetic */ String cuu;
    private static final /* synthetic */ String cuv;
    private static final /* synthetic */ String cuw;
    private static final /* synthetic */ String cux;
    private static final /* synthetic */ String cuy;
    private static final /* synthetic */ String cuz;
    private static final /* synthetic */ String cuA;
    private static final /* synthetic */ String cuB;
    private static final /* synthetic */ String cuC;
    private static final /* synthetic */ String cuD;
    private static final /* synthetic */ String cuE;
    private static final /* synthetic */ String cuF;
    private static final /* synthetic */ String cuG;
    private static final /* synthetic */ String cuH;
    private static final /* synthetic */ String cuI;
    private static final /* synthetic */ String cuJ;
    private static final /* synthetic */ String cuK;
    private static final /* synthetic */ String cuL;
    private static final /* synthetic */ String cuM;
    private static final /* synthetic */ String cuN;
    private static final /* synthetic */ String cuO;
    private static final /* synthetic */ String cuP;
    private static final /* synthetic */ String cuQ;
    private static final /* synthetic */ String cuR;
    private static final /* synthetic */ String cuS;
    private static final /* synthetic */ String cuT;
    private static final /* synthetic */ String cuU;
    private static final /* synthetic */ String cuV;
    private static final /* synthetic */ String cuW;
    private static final /* synthetic */ String cuX;
    private static final /* synthetic */ String cuY;
    private static final /* synthetic */ String cuZ;
    private static final /* synthetic */ String cva;
    private static final /* synthetic */ String cvb;
    private static final /* synthetic */ String cvc;
    private static final /* synthetic */ String cvd;
    private static final /* synthetic */ String cve;
    private static final /* synthetic */ String cvf;
    private static final /* synthetic */ String cvg;
    private static final /* synthetic */ String cvh;
    private static final /* synthetic */ String cvi;
    private static final /* synthetic */ String cvj;
    private static final /* synthetic */ String cvk;
    private static final /* synthetic */ String cvl;

    public oe(PracticeBotPlugin practiceBotPlugin) {
        this.ctw = practiceBotPlugin;
        this.ctx = practiceBotPlugin.Bs();
        this.cty = new oc(practiceBotPlugin);
        this.ctz = new qP(practiceBotPlugin, this.ctx);
        this.ctA = new oq(practiceBotPlugin);
    }

    public oc Cn() {
        return this.cty;
    }

    public boolean a(Player player, nN nN2) {
        long l2;
        if (!this.ctw.Bh()) {
            player.sendMessage(this.ctw.Bo());
            return true;
        }
        long l3 = System.currentTimeMillis();
        if (l3 - (l2 = this.ctw.BQ().getOrDefault(player.getUniqueId(), 0L).longValue()) < 5000L) {
            String string = String.format(Locale.US, ctN, (double)(5000L - (l3 - l2)) / 1000.0);
            player.sendMessage(nY.d(ctO, ctP, string));
            return true;
        }
        this.ctw.BQ().put(player.getUniqueId(), l3);
        this.b(player, nN2);
        return true;
    }

    public void b(Player player, nN nN2) {
        if (!this.ctw.Bh()) {
            if (player != null) {
                player.sendMessage(this.ctw.Bo());
            }
            return;
        }
        if (player != null && !Bukkit.isOwnedByCurrentRegion((Entity)player)) {
            this.ctw.BD().c((Entity)player, () -> this.c(player, nN2));
            return;
        }
        this.c(player, nN2);
    }

    public ud a(uH uH2, Location location, Player player) {
        return this.a(uH2, location, player, null);
    }

    public ud a(uH uH2, Location location, Player player, UUID uUID) {
        if (!this.ctw.Bh()) {
            return null;
        }
        this.a(location, ctQ);
        return this.b(uH2, location, player, uUID);
    }

    public int w(UUID uUID) {
        if (uUID == null) {
            return 0;
        }
        int n2 = 0;
        ArrayList<ud> arrayList = new ArrayList<ud>();
        for (on object : this.ctB.values()) {
            ud ud2;
            if (!uUID.equals(object.cvR)) continue;
            object.cvR = null;
            ++n2;
            Integer n3 = object.cvU;
            ud ud3 = ud2 = n3 == null ? null : uk.Oa().getById(n3);
            if (ud2 == null) continue;
            arrayList.add(ud2);
        }
        arrayList.sort(Comparator.comparingInt(ud::mY));
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            ud ud4 = (ud)arrayList.get(i2);
            long l2 = oe.ah(arrayList.size(), i2);
            Runnable runnable = () -> {
                nM nM2 = ud4.ah(nM.class);
                if (nM2 == null) {
                    return;
                }
                nM2.ax(false);
                nM2.ae(l2);
                if (ud4.nv()) {
                    this.b(ud4, nM2);
                }
            };
            Entity entity = ud4.jw();
            if (entity instanceof Player) {
                Player player = (Player)entity;
                this.ctw.BD().c((Entity)player, runnable);
                continue;
            }
            runnable.run();
        }
        return n2;
    }

    static long ah(int n2, int n3) {
        if (n2 <= 32 || n3 <= 0) {
            return 0L;
        }
        return Math.max(0L, (long)n3) / 8L;
    }

    public ud a(uH uH2, Location location, UUID uUID) {
        if (!this.ctw.Bh()) {
            return null;
        }
        this.a(location, ctR);
        return this.b(uH2, location, uUID);
    }

    public ud au(Player player) {
        if (!this.ctw.Bg()) {
            return null;
        }
        if (!this.ctw.Br()) {
            return null;
        }
        Integer n2 = this.ctE.get(player.getUniqueId());
        return n2 == null ? null : this.ctD.get(n2);
    }

    public void b(ud ud2, nM nM2) {
        if (!this.ctw.Bg()) {
            if (ud2 != null && ud2.nv()) {
                ud2.NX().cancelNavigation();
            }
            return;
        }
        if (ud2 == null || nM2 == null || !ud2.nv()) {
            return;
        }
        this.d(ud2, nM2);
        this.p(ud2);
        if (nM2.tL()) {
            ub ub2 = ud2.ag(ub.class);
            ub2.follow(null);
            ud2.NX().cancelNavigation();
            uc uc2 = ud2.ag(uc.class);
            uc2.lookClose(false);
            uc2.setRandomLook(false);
            ud2.NZ();
            return;
        }
        if (nM2.tu()) {
            ub ub3 = ud2.ag(ub.class);
            ub3.follow(null);
            ud2.NX().cancelNavigation();
            uc uc3 = ud2.ag(uc.class);
            uc3.lookClose(false);
            uc3.setRandomLook(false);
            ud2.NZ();
            return;
        }
        if (nM2.uc()) {
            nM2.bd(false);
            nM2.be(false);
            ub ub4 = ud2.ag(ub.class);
            ub4.follow(null);
            ud2.NX().cancelNavigation();
            uc uc4 = ud2.ag(uc.class);
            uc4.lookClose(false);
            uc4.setRandomLook(false);
            ud2.NZ();
            return;
        }
        if (nM2.tO()) {
            nM2.bd(false);
            nM2.be(false);
        }
        Player player = nM2.tK();
        ub ub5 = ud2.ag(ub.class);
        if (nM2.uu() || nM2.ut()) {
            ub5.follow(null);
            ud2.NX().cancelNavigation();
            uc uc5 = ud2.ag(uc.class);
            uc5.lookClose(false);
            uc5.setRandomLook(false);
            ud2.NZ();
            return;
        }
        if (nM2.tX() && nM.am(player)) {
            ub5.follow((Entity)player);
            try {
                ub5.getClass().getMethod(ctS, Double.TYPE).invoke((Object)ub5, 2.0);
            }
            catch (Exception exception) {
                ud2.NX().getDefaultParameters().distanceMargin(2.0);
            }
        } else {
            ub5.follow(null);
            if (!nM2.tO() && !nM2.tY()) {
                ud2.NX().cancelNavigation();
            }
        }
        uc uc6 = ud2.ag(uc.class);
        if (!(!nM2.tN() || player == null || nM2.tO() || nM2.wP() || nM2.us() || nM2.ut() || nM2.uu())) {
            uc6.setRandomLook(false);
            uc6.lookClose(true);
            uc6.setRange((float)this.q(ud2));
            uc6.setRealisticLooking(true);
        } else {
            uc6.lookClose(false);
            uc6.setRandomLook(false);
            if (nM2.tO() || nM2.wP() || nM2.us() || nM2.ut() || nM2.uu()) {
                ud2.NZ();
            }
        }
    }

    public boolean a(ud ud2, oi oi2) {
        Player player;
        if (ud2 == null) {
            return false;
        }
        Entity entity = ud2.jw();
        if (entity instanceof Player && !Bukkit.isOwnedByCurrentRegion((Entity)(player = (Player)entity))) {
            this.ctw.BD().b((Entity)player, () -> this.b(ud2, oi2), () -> this.a(ud2.mY(), ud2));
            return this.ctD.get(ud2.mY()) == ud2 || this.e(ud2);
        }
        player = ud2.nr();
        if (this.ctw.BD().Og() && player != null && player.getWorld() != null && !Bukkit.isOwnedByCurrentRegion((Location)player)) {
            this.ctw.BD().c((Location)player, () -> this.b(ud2, oi2));
            return this.ctD.get(ud2.mY()) == ud2 || this.e(ud2);
        }
        return this.b(ud2, oi2);
    }

    public String j(nM nM2) {
        if (nM2 == null) {
            return nY.cK(ctT);
        }
        return switch (nM2.tp()) {
            case nN.CPVP -> nY.cK(ctU);
            case nN.MACE -> nY.cK(ctV);
            case nN.CART -> nY.cK(ctW);
            case nN.UHC -> nY.cK(ctX);
            default -> nY.cK(ctT);
        };
    }

    public void c(ud ud2) {
        Player player;
        if (ud2 == null) {
            return;
        }
        UUID uUID = null;
        Entity entity = ud2.jw();
        if (entity instanceof Player && (entity = (player = (Player)entity).getKiller()) != null) {
            uUID = entity.getUniqueId();
        }
        this.a(ud2, uUID);
    }

    public void a(ud ud2, UUID uUID) {
        if (ud2 == null) {
            return;
        }
        this.b(ud2, uUID);
        this.d(ud2);
    }

    public void b(ud ud2, UUID uUID) {
        if (ud2 == null) {
            return;
        }
        this.c(ud2, uUID);
        this.ctw.BN().h(ud2, uUID);
    }

    public void d(ud ud2) {
        if (ud2 == null) {
            return;
        }
        this.b(ud2, oi.BOT_DEATH);
    }

    private void c(ud ud2, UUID uUID) {
        Object object;
        if (!this.l(ud2) || this.ctw.BK() == null) {
            return;
        }
        UUID uUID2 = null;
        if (uUID != null && (object = Bukkit.getPlayer((UUID)uUID)) != null && object.isOnline() && !uk.Oa().f((Entity)object)) {
            uUID2 = uUID;
        }
        if (uUID2 == null && (object = this.ctJ.get(ud2.mY())) != null && System.currentTimeMillis() - object.cvp <= 10000L) {
            uUID2 = object.cvo;
        }
        if (uUID2 == null) {
            return;
        }
        object = this.y(ud2);
        if (object != null) {
            this.ctw.BK().h(uUID2, (String)object);
        }
    }

    public void a(ud ud2, Player player) {
        if (ud2 == null || player == null || !this.l(ud2) || uk.Oa().f((Entity)player)) {
            return;
        }
        this.ctJ.put(ud2.mY(), new oh(player.getUniqueId(), System.currentTimeMillis()));
    }

    public void b(ud ud2, Player player) {
        Player player2;
        if (ud2 == null || player == null) {
            return;
        }
        UUID uUID = player.getUniqueId();
        Entity entity = ud2.jw();
        if (entity instanceof Player && !Bukkit.isOwnedByCurrentRegion((Entity)(player2 = (Player)entity))) {
            this.ctw.BD().c((Entity)player2, () -> this.d(ud2, uUID));
            return;
        }
        this.d(ud2, uUID);
    }

    public op a(World world, oi oi2) {
        return this.b(world, oi2);
    }

    public om a(String string, oi oi2) {
        return this.b(string, oi2);
    }

    public om a(UUID uUID, oi oi2) {
        return this.b(uUID, oi2);
    }

    public boolean a(World world, String string, oi oi2) {
        return this.b(world, string, oi2);
    }

    public List<String> c(World world) {
        return this.f(world);
    }

    public void a(oi oi2) {
        this.b(oi2);
    }

    public int Co() {
        return this.Cw();
    }

    public boolean e(ud ud2) {
        if (ud2 == null) {
            return false;
        }
        if (ud2.o(nM.class)) {
            return true;
        }
        try {
            Object t2 = ud2.NW().get(ctY);
            return t2 != null && Boolean.parseBoolean(String.valueOf(t2));
        }
        catch (Exception exception) {
            return false;
        }
    }

    public boolean f(ud ud2) {
        if (!this.e(ud2)) {
            return false;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 != null && nM2.tL()) {
            return true;
        }
        try {
            Object t2 = ud2.NW().get(ctZ);
            return t2 != null && Boolean.parseBoolean(String.valueOf(t2));
        }
        catch (Exception exception) {
            return false;
        }
    }

    public boolean g(ud ud2) {
        return this.e(ud2) && !this.f(ud2);
    }

    public boolean h(ud ud2) {
        return ud2 != null && this.ctD.get(ud2.mY()) == ud2;
    }

    public List<ud> Cp() {
        return List.copyOf(this.ctD.values());
    }

    public int x(UUID uUID) {
        if (uUID == null || !this.ctw.Br()) {
            return 0;
        }
        List<ud> list = this.ctF.entrySet().stream().filter(entry -> uUID.equals(entry.getValue())).map(entry -> this.ctD.get(entry.getKey())).filter(Objects::nonNull).toList();
        int n2 = 0;
        for (ud ud2 : list) {
            on on2 = this.t(ud2);
            boolean bl2 = on2 == null ? this.ctx.xK() : on2.cvL.OH();
            if (!bl2 || !this.a(ud2, oi.OWNER_WORLD_CHANGE)) continue;
            ++n2;
        }
        return n2;
    }

    /*
     * WARNING - void declaration
     */
    public oj Cq() {
        void var4_12;
        void var3_6;
        EnumMap<nN, Integer> enumMap = new EnumMap<nN, Integer>(nN.class);
        for (ud object2 : this.ctD.values()) {
            nM nM2 = object2.ah(nM.class);
            nN nN2 = nM2 == null ? nN.NORMAL : nM2.tp();
            enumMap.merge(nN2, 1, Integer::sum);
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (UUID uUID : this.ctG.values()) {
            World world = Bukkit.getWorld((UUID)uUID);
            treeMap.merge(world == null ? uUID.toString() : world.getName(), 1, Integer::sum);
        }
        boolean bl2 = false;
        for (on on2 : this.ctB.values()) {
            if (on2.cvV == null) continue;
            ++var3_6;
        }
        boolean bl3 = false;
        for (ud ud2 : uk.Oa()) {
            if (!this.f(ud2)) continue;
            ++var4_12;
        }
        return new oj(this.ctD.size(), this.ctB.size(), (int)var3_6, (int)var4_12, enumMap, treeMap);
    }

    public UUID i(ud ud2) {
        return ud2 == null ? null : this.ctG.get(ud2.mY());
    }

    public boolean j(ud ud2) {
        Player player;
        if (ud2 == null || !this.h(ud2)) {
            return false;
        }
        Entity entity = ud2.jw();
        if (entity instanceof Player && !Bukkit.isOwnedByCurrentRegion((Entity)(player = (Player)entity))) {
            this.ctw.BD().c((Entity)player, () -> this.c(ud2, player));
            return true;
        }
        entity = ud2.jw();
        return entity instanceof Player && this.c(ud2, player = (Player)entity);
    }

    private boolean c(ud ud2, Player player) {
        if (!(this.h(ud2) && ud2.nv() && ud2.jw() == player && player.isValid())) {
            return false;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            return false;
        }
        ud2.NX().cancelNavigation();
        this.u(ud2);
        nM2.ts();
        nM2.tv();
        player.setVelocity(new Vector(0.0, 0.0, 0.0));
        player.setFallDistance(0.0f);
        player.setFireTicks(0);
        player.setGliding(false);
        player.setSneaking(false);
        this.ax(player);
        this.c(ud2, nM2);
        if (nM2.uc()) {
            nM2.y(player.getLocation());
        }
        this.p(ud2);
        this.b(ud2, nM2);
        this.s(ud2);
        return true;
    }

    public List<ud> d(World world) {
        ArrayList<ud> arrayList = new ArrayList<ud>();
        UUID uUID = world == null ? null : world.getUID();
        for (ud ud2 : uk.Oa()) {
            if (!this.e(ud2) || this.h(ud2) || this.f(ud2) || !ud2.nv()) continue;
            Location location = ud2.nr();
            if (uUID != null && (location == null || location.getWorld() == null || !uUID.equals(location.getWorld().getUID()))) continue;
            arrayList.add(ud2);
        }
        return List.copyOf(arrayList);
    }

    public int e(World world) {
        int n2 = 0;
        for (ud ud2 : this.d(world)) {
            if (!this.a(ud2, oi.STARTUP_CLEANUP)) continue;
            ++n2;
        }
        return n2;
    }

    public Set<UUID> Cr() {
        return this.ctA.CU();
    }

    public boolean aa(Entity entity) {
        return oq.ad(entity);
    }

    public boolean ab(Entity entity) {
        return this.ctA.ac(entity);
    }

    public ud cm(int n2) {
        return this.ctD.get(n2);
    }

    public ud y(UUID uUID) {
        if (uUID == null) {
            return null;
        }
        for (ud ud2 : this.ctD.values()) {
            if (ud2 == null || !uUID.equals(ud2.iE())) continue;
            return ud2;
        }
        return null;
    }

    public String k(ud ud2) {
        if (ud2 == null) {
            return cua;
        }
        return this.ctH.getOrDefault(ud2.mY(), ud2.jx());
    }

    public List<ud> Cs() {
        return List.copyOf(this.ctD.values());
    }

    public void Ct() {
        for (ud ud2 : uk.Oa()) {
            if (!this.e(ud2)) continue;
            Entity entity = ud2.jw();
            if (entity instanceof Player) {
                Player player = (Player)entity;
                this.ctw.BD().c((Entity)player, () -> this.s(ud2));
                continue;
            }
            this.s(ud2);
        }
    }

    public int Cu() {
        return this.ctM.size();
    }

    public boolean l(ud ud2) {
        return ud2 != null && this.ctC.containsKey(ud2.mY());
    }

    private void c(Player player, nN nN2) {
        ud ud3;
        if (!this.ctw.Br()) {
            player.sendMessage(nY.cK(cub));
            return;
        }
        String string = player.getWorld().getName();
        if (this.ctx.cs(string)) {
            player.sendMessage(nY.d(cuc, cud, string));
            return;
        }
        if (!this.ctx.xq() && (ud3 = this.au(player)) != null) {
            this.b(ud3, oi.REPLACED);
        }
        ud3 = this.aa(player.getLocation());
        String string2 = switch (nN2) {
            case nN.CPVP -> nY.cK(cue);
            case nN.MACE -> nY.cK(cuf);
            case nN.CART -> nY.cK(cug);
            case nN.UHC -> nY.cK(cuh);
            default -> nY.cK(cui);
        };
        os os2 = this.ctA.ac(this.ctx.xr(), player.getName());
        ol ol2 = new ol(os2.CX(), (Location)ud3, this.ba(player), nM2 -> {
            nM2.setOwner(player.getUniqueId());
            nM2.u(player.getUniqueId());
            nM2.a(nN2);
            nM2.bb(this.ctx.xP());
            nM2.bd(this.ctx.xQ());
            nM2.be(this.ctx.xR());
            nM2.bf(nN2 == nN.MACE ? false : this.ctx.xS());
            nM2.bg(nN2 == nN.MACE ? false : this.ctx.xT());
            nM2.bh(false);
            nM2.bc(nN2 == nN.NORMAL && this.ctx.xU());
            nM2.bk(false);
            nM2.bl(this.ctx.yB());
            nM2.aj(this.ctx.yC());
            nM2.ak(this.ctx.yA());
            nM2.bm(nN2 == nN.MACE || this.ctx.yD());
            nM2.bn(this.ctx.yE());
            nM2.s1(true);
            nM2.t0(false);
            nM2.t1(false);
            nM2.u0(false);
            nM2.u1(false);
            nM2.v0(false);
            nM2.v1(false);
            nM2.ce(1);
            nM2.cf(1);
            nM2.cg(2);
            nM2.ch(0);
            this.a(nM2, nN2);
            if (nN2 == nN.CPVP) {
                nM2.bc(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.a(this.ctw);
                nM2.y1(false);
            } else if (nN2 == nN.MACE) {
                nM2.bq(false);
                this.ctw.Bs().a(nM2);
                nM2.bb(false);
                nM2.bc(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.y1(false);
            } else if (nN2 == nN.CART) {
                nM2.d1(false);
                this.ctw.Bs().b(nM2);
                nM2.bb(false);
                nM2.bc(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.y1(false);
                nM2.bf(false);
                nM2.bg(false);
                nM2.t0(true);
                nM2.t1(true);
                nM2.u1(true);
                nM2.v0(false);
                nM2.v1(true);
                nM2.cf(Math.min(2, nM2.uS()));
            } else if (nN2 == nN.UHC) {
                nM2.m0(false);
                this.ctw.Bs().c(nM2);
                nM2.bb(false);
                nM2.bc(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.y1(false);
                nM2.bf(false);
                nM2.bg(true);
                nM2.bl(false);
                nM2.t0(true);
                nM2.t1(true);
                nM2.u1(true);
                nM2.v0(false);
                nM2.v1(true);
                nM2.cf(Math.min(2, nM2.vA()));
            } else {
                nM2.y1(false);
            }
        }, (ud2, nM2) -> {
            ud2.NW().bb(cvf);
            this.ctw.BN().ap(ud2);
            Runnable runnable = () -> {
                if (player.isOnline()) {
                    player.sendMessage(string2);
                    player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.2f);
                }
            };
            if (Bukkit.isOwnedByCurrentRegion((Entity)player)) {
                runnable.run();
            } else {
                this.ctw.BD().c((Entity)player, runnable);
            }
        }, false, os2, () -> true);
        ud ud4 = this.a(ol2);
        if (ud4 == null) {
            player.sendMessage(nY.cK(cuj));
            return;
        }
    }

    public void a(nM nM2, nN nN2) {
        if (nM2 == null) {
            return;
        }
        boolean bl2 = nN2 == nN.UHC;
        nM2.bo(this.ctx.b(nN2));
        nM2.bp(this.ctx.c(nN2));
        String string = bl2 ? cuk : cul;
        String string2 = bl2 ? cum : cun;
        String string3 = this.ctw.a(nN2, cuo, string);
        nM2.bO(string3);
        nM2.bP(string3);
        nM2.bQ(this.ctw.a(nN2, cup, string));
        nM2.bV(this.ctw.a(nN2, cuq, string));
        nM2.bW(this.ctw.a(nN2, cur, string));
        nM2.bR(this.ctw.a(nN2, cus, string2));
        nM2.bS(this.ctw.a(nN2, cut, string2));
        String string4 = nN2 == nN.CPVP || nN2 == nN.CART ? cuu : string2;
        nM2.bT(this.ctw.a(nN2, cuv, string4));
        nM2.bU(this.ctw.a(nN2, cuw, string2));
        nM2.bY(this.ctw.a(nN2, cux, bl2 ? cuy : cuz));
        int n2 = nN2 == nN.CART ? 2 : (bl2 ? 0 : 99);
        nM2.cc(Math.max(0, this.ctw.a(nN2, cuA, n2)));
        nM2.r(null);
        nM2.bZ(this.ctw.b(nN2, cuB));
        nM2.ca(this.ctw.c(nN2, cuB));
        nM2.cb(this.ctw.b(nN2, cuC));
        nM2.cc(this.ctw.c(nN2, cuC));
        nM2.cd(this.ctw.b(nN2, cuD));
        nM2.ce(this.ctw.c(nN2, cuD));
        nM2.cf(this.ctw.b(nN2, cuE));
        nM2.cg(this.ctw.c(nN2, cuE));
    }

    public void c(ud ud2, nM nM2) {
        Entity entity;
        if (ud2 == null || nM2 == null || !ud2.nv() || !((entity = ud2.jw()) instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        if (nM2.tU()) {
            return;
        }
        if (nM2.wP()) {
            this.ctw.Bv().r(player, nM2);
        } else if (nM2.us() && this.ctw.Bx() != null) {
            this.ctw.Bx().u(player, nM2);
        } else if (nM2.ut() && this.ctw.Bz() != null) {
            this.ctw.Bz().h(player, nM2);
        } else if (nM2.uu() && this.ctw.BB() != null) {
            this.ctw.BB().ar(player, nM2);
        } else {
            this.cty.a(ud2, nM2);
        }
        player.updateInventory();
    }

    public void b(ud ud2, Player player, nM nM2) {
        this.d(ud2, player, nM2);
        this.ctw.Bv().am(player.getUniqueId());
        if (this.ctw.BF() != null) {
            this.ctw.BF().Db().j(player, nM2);
            this.ctw.BF().Dc().i1(player);
        }
        try {
            player.clearActiveItem();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        nM2.tT();
        nM2.tx();
        nM2.vW();
        nM2.cfd = false;
        nM2.cfe = null;
        nM2.cff = -1;
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.tV();
    }

    public void c(ud ud2, Player player, nM nM2) {
        this.d(ud2, player, nM2);
        if (!nM2.tU()) {
            return;
        }
        if (this.ctw.BF() != null) {
            this.ctw.BF().Db().j(player, nM2);
            this.ctw.BF().Dc().i1(player);
        }
        nM2.tT();
        nM2.tx();
        nM2.vW();
        this.cty.a(player, nM2);
        this.c(ud2, nM2);
    }

    private void d(ud ud2, Player player, nM nM2) {
        if (ud2 == null || player == null || nM2 == null || !ud2.nv() || ud2.jw() != player || !player.isValid() || this.ctD.get(ud2.mY()) != ud2) {
            throw new IllegalStateException(cuF);
        }
    }

    private ud b(uH uH2, Location location, Player player, UUID uUID) {
        if (!this.ctw.Br() || uH2 == null || location == null || location.getWorld() == null) {
            return null;
        }
        uH uH3 = uH2.OF();
        UUID uUID2 = player != null ? player.getUniqueId() : null;
        String string = this.a(uH3, player);
        String string2 = this.ab(string, uH3.getKey());
        ok ok2 = this.a(uH3, player, string2);
        os os2 = this.ctA.xs() ? this.ctA.db(string) : null;
        on on2 = new on(UUID.randomUUID(), uH3, location.clone(), uUID2, string2, ok2, os2, uUID);
        this.ctB.put(on2.cvK, on2);
        ud ud2 = this.a(on2, false);
        if (ud2 == null) {
            this.b(on2, true);
            return null;
        }
        return ud2;
    }

    private ud b(uH uH2, Location location, UUID uUID) {
        if (!this.ctw.Br() || uH2 == null || location == null || location.getWorld() == null) {
            return null;
        }
        uH uH3 = uH2.OF();
        String string = this.a(uH3);
        String string2 = this.ab(string, cuG);
        String string3 = uH3.getSkinName() == null ? "" : uH3.getSkinName().trim();
        ok ok2 = new ok(string3.isEmpty() ? cuH : string3, null, null, true);
        return this.a(new ol(string2, location.clone(), ok2, nM2 -> {
            this.a(nM2, uH3, null);
            nM2.setOwner(null);
            nM2.u(null);
            nM2.ba(true);
            nM2.v(uUID);
        }, (ud2, nM2) -> this.e(ud2, uUID), true, this.ctA.xs() ? this.ctA.db(string) : null, () -> true));
    }

    public boolean a(ud ud2, String string) {
        return ud2 != null && this.ctA.b(ud2, "Editor:" + (string == null || string.isBlank() ? cua : string));
    }

    public void m(ud ud2) {
        this.ctA.ae(ud2);
    }

    public void n(ud ud2) {
        this.ctA.af(ud2);
    }

    public void o(ud ud2) {
        Entity entity;
        if (!(ud2 != null && ud2.nv() && this.e(ud2) && (entity = ud2.jw()) instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        this.d(ud2, player);
        this.ctw.BD().b((Entity)player, () -> {
            Player player;
            Entity entity;
            if (ud2.nv() && (entity = ud2.jw()) instanceof Player && (player = (Player)entity).isValid()) {
                this.d(ud2, player);
            }
        }, 1L);
    }

    public void av(Player player) {
        if (player == null) {
            return;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 != null) {
            this.o(ud2);
        }
    }

    private void d(ud ud2, Player player) {
        if (!ud2.nv() || ud2.jw() != player || !player.isValid()) {
            return;
        }
        this.s(ud2);
        this.ctA.ae(ud2);
        if (this.ctD.get(ud2.mY()) == ud2 && this.ctw.BF() != null) {
            this.ctw.BF().ag(ud2);
        }
    }

    private ud a(on on2, boolean bl2) {
        uH uH2 = on2.cvL;
        ol ol2 = new ol(on2.cvO, on2.cvM.clone(), on2.cvP, nM2 -> {
            this.a(nM2, uH2, on2.cvN);
            nM2.ax(on2.cvR != null);
        }, (ud2, nM2) -> {
            this.a(on2, ud2);
            ud2.NW().set(cvf, uH2.getKey());
            this.ctw.BN().a(ud2, null, uH2.getKey(), PracticeBotTemplateApplyCause.SPAWN);
            this.ctw.BN().ap(ud2);
            this.d(on2);
            if (bl2) {
                this.ctw.n(() -> "Respawned bot template '" + uH2.getKey() + "' as NPC " + ud2.mY() + ".");
            } else {
                this.ctw.n(() -> "Spawned bot template '" + uH2.getKey() + "' as NPC " + ud2.mY() + " in world '" + on2.cvM.getWorld().getName() + "'.");
            }
        }, false, on2.cvQ, () -> this.ctB.get(on2.cvK) == on2);
        return this.a(ol2, bl2 ? on2.cvS : null, bl2 ? on2.cvT : null);
    }

    private ud a(ol ol2) {
        return this.a(ol2, null, null);
    }

    private ud a(ol ol2, Integer n2, UUID uUID) {
        ud ud2;
        String string;
        String string2 = string = ol2.cvG == null ? this.ab(ol2.cvA, cuI) : ol2.cvG.CX();
        if (n2 != null && uUID != null) {
            if (uk.Oa().getById(n2) != null || uk.Oa().getByUniqueId(uUID) != null) {
                this.ctw.getLogger().warning("Cannot restore stable identity for PracticeBot NPC '" + ol2.cvA + "' because ID " + n2 + " or UUID " + String.valueOf(uUID) + " is still registered.");
                return null;
            }
            ud2 = uk.Oa().b(EntityType.PLAYER, uUID, n2, string);
        } else {
            ud2 = uk.Oa().b(EntityType.PLAYER, string);
        }
        this.r(ud2);
        this.s(ud2);
        nM nM2 = ud2.ag(nM.class);
        if (nM2 == null) {
            this.w(ud2);
            return null;
        }
        try {
            ol2.cvD.apply(nM2);
            if (ol2.cvF) {
                this.e(ud2, nM2.tM());
            }
            if (ol2.cvC.CK() && !ol2.cvC.CI()) {
                this.cZ(ol2.cvC.CJ()).whenComplete((ok2, throwable) -> this.ctw.BD().c(ol2.cvB, () -> this.a(ud2, nM2, ol2, (ok)ok2, (Throwable)throwable)));
            } else if (!this.a(ud2, nM2, ol2, ol2.cvC)) {
                return null;
            }
            return ud2;
        }
        catch (Exception exception) {
            this.ctw.getLogger().warning("Failed to spawn PracticeBot NPC '" + ol2.cvA + "': " + exception.getMessage());
            this.w(ud2);
            return null;
        }
    }

    private void a(ud ud2, nM nM2, ol ol2, ok ok2, Throwable throwable) {
        ok ok3;
        if (uk.Oa().getById(ud2.mY()) != ud2) {
            this.a(ud2.mY(), ud2);
            return;
        }
        if (!(this.ctw.isEnabled() && this.ctw.Bh() && this.ctw.Br() && ol2.cvH.getAsBoolean())) {
            this.w(ud2);
            return;
        }
        ok ok4 = ok3 = ok2 != null && ok2.CI() ? ok2 : ok.da(ud2.jx());
        if (throwable != null) {
            this.ctw.n(() -> "Could not resolve skin '" + ol2.cvC.CJ() + "' before spawn: " + throwable.getMessage());
        }
        this.a(ud2, nM2, ol2, ok3);
    }

    private boolean a(ud ud2, nM nM2, ol ol2, ok ok2) {
        try {
            if (!ol2.cvH.getAsBoolean()) {
                this.w(ud2);
                return false;
            }
            this.a(ud2, ok2);
            this.ab(ol2.cvB);
            boolean bl2 = ud2.a(ol2.cvB, up.PLUGIN, (Entity entity) -> this.a(ud2, nM2, ol2, (Entity)entity));
            if (!bl2) {
                this.w(ud2);
            }
            return bl2;
        }
        catch (Exception exception) {
            this.ctw.getLogger().warning("Failed to spawn PracticeBot NPC '" + ol2.cvA + "': " + exception.getMessage());
            this.w(ud2);
            return false;
        }
    }

    private CompletableFuture<ok> cZ(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim();
        if (string2.length() < 3 || string2.length() > 16) {
            return CompletableFuture.completedFuture(null);
        }
        String string4 = string2.toLowerCase(Locale.ROOT);
        ok ok3 = this.ctK.get(string4);
        if (ok3 != null) {
            return CompletableFuture.completedFuture(ok3);
        }
        CompletableFuture<ok> completableFuture = new CompletableFuture<ok>();
        CompletableFuture<ok> completableFuture2 = this.ctL.putIfAbsent(string4, completableFuture);
        if (completableFuture2 != null) {
            return completableFuture2;
        }
        completableFuture.whenComplete((ok2, throwable) -> this.ctL.remove(string4, completableFuture));
        uk.NU().fetchSkin(string2).whenComplete((un2, throwable) -> {
            if (throwable != null) {
                completableFuture.completeExceptionally((Throwable)throwable);
                return;
            }
            if (un2 == null || !un2.CI()) {
                completableFuture.complete(null);
                return;
            }
            ok ok2 = new ok(string2, un2.texture(), un2.signature() == null ? "" : un2.signature(), false);
            this.ctK.put(string4, ok2);
            completableFuture.complete(ok2);
        });
        return completableFuture;
    }

    public void Cv() {
        this.cZ(cuH);
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.aw(player);
        }
    }

    public void aw(Player player) {
        if (player == null) {
            return;
        }
        ok ok2 = this.ba(player);
        String string = player.getName().toLowerCase(Locale.ROOT);
        if (ok2.CI()) {
            this.ctK.put(string, ok2);
        } else {
            this.cZ(player.getName());
        }
    }

    private void a(ud ud2, nM nM2, ol ol2, Entity entity) {
        try {
            Player player;
            block10: {
                block9: {
                    if (!this.ctw.isEnabled() || !ud2.nv() || ud2.jw() != entity || !(entity instanceof Player)) break block9;
                    player = (Player)entity;
                    if (ol2.cvH.getAsBoolean()) break block10;
                }
                this.w(ud2);
                return;
            }
            ud2.ac(ol2.cvF || this.ctx.xp());
            ud2.NW().b((Object)ue.COLLIDABLE, ol2.cvF ? false : this.ctx.xo());
            ud2.NW().b((Object)ue.FLUID_PUSHABLE, true);
            ud2.NW().b((Object)ue.KNOCKBACK, true);
            this.s(ud2);
            this.a(ud2.NX());
            this.a(ud2.ag(ub.class));
            this.p(ud2);
            if (ol2.cvF) {
                this.az(player);
            } else {
                this.ax(player);
            }
            if (ol2.cvG != null && ol2.cvG.CW()) {
                ud2.NY();
            }
            this.ctA.a(ud2, ol2.cvG, this.ctx.xo());
            this.a(ud2, ol2.cvB);
            this.ctw.BD().b((Entity)player, () -> this.a(ud2, ol2.cvB), 1L);
            if (ol2.cvE != null) {
                ol2.cvE.apply(ud2, nM2);
            }
            this.x(ud2);
            this.a(ud2, nM2, 5L);
            this.a(ud2, nM2, 20L);
        }
        catch (Exception exception) {
            this.ctw.getLogger().warning("Failed to finish spawning PracticeBot NPC '" + ol2.cvA + "': " + exception.getMessage());
            this.w(ud2);
        }
    }

    private void a(ud ud2, nM nM2, long l2) {
        Entity entity = ud2.jw();
        if (!(entity instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        this.ctw.BD().b((Entity)player, () -> {
            Entity entity;
            if (!ud2.nv() || !((entity = ud2.jw()) instanceof Player)) {
                return;
            }
            Player player = (Player)entity;
            this.s(ud2);
            this.ctA.ae(ud2);
            this.cty.at(player);
            if (nM2.uc()) {
                nM2.y(player.getLocation());
            }
            if (this.g(player, nM2)) {
                this.c(ud2, nM2);
            }
            this.b(ud2, nM2);
        }, l2);
    }

    /*
     * Exception decompiling
     */
    static String a(String var0, int var1_1, boolean var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter$TooOptimisticMatchException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.getString(SwitchStringRewriter.java:404)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.access$600(SwitchStringRewriter.java:53)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter$SwitchStringMatchResultCollector.collectMatches(SwitchStringRewriter.java:368)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.ResetAfterTest.match(ResetAfterTest.java:24)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.KleeneN.match(KleeneN.java:24)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.MatchSequence.match(MatchSequence.java:26)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.matchutil.ResetAfterTest.match(ResetAfterTest.java:23)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.rewriteComplex(SwitchStringRewriter.java:201)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.SwitchStringRewriter.rewrite(SwitchStringRewriter.java:73)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:881)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    static boolean a(uR uR2) {
        return uR2 == uR.NONE || uR2 == uR.BOT;
    }

    static boolean b(uR uR2) {
        return uR2 == uR.BOT;
    }

    private void a(nM nM2, uH uH2, UUID uUID) {
        uJ uJ2 = uH2.ON();
        uL uL2 = uH2.OO();
        uO uO2 = uH2.OP();
        uM uM2 = uH2.OQ();
        uQ uQ2 = uH2.OR();
        uK uK2 = uH2.OS();
        uS uS2 = uH2.OT();
        boolean bl2 = uH2.tp() == nN.CPVP;
        boolean bl3 = uH2.tp() == nN.MACE;
        boolean bl4 = uH2.tp() == nN.CART;
        boolean bl5 = uH2.tp() == nN.UHC;
        boolean bl6 = uH2.tp() == nN.DUMMY;
        nM2.setOwner(null);
        uR uR2 = uH2.OI();
        nM2.ay(oe.a(uR2));
        nM2.az(oe.b(uR2));
        nM2.u(uUID);
        nM2.a(uH2.tp());
        nM2.ad(uH2.OM());
        nM2.bb(bl2 || bl3 || bl4 || bl5 ? false : uJ2.OX());
        nM2.bd(bl3 || bl4 || bl5 ? false : uJ2.OY());
        nM2.be(bl3 || bl4 || bl5 ? false : uJ2.tY());
        nM2.bf(bl3 || bl4 || bl5 ? false : uJ2.tZ());
        nM2.bg(bl4 || bl3 ? false : (bl5 ? uS2.Qd() : uJ2.ua()));
        nM2.bh(bl3 || bl4 || bl5 ? false : uJ2.ub());
        nM2.bi(bl6 && uJ2.uc());
        nM2.bk(bl3 || !bl5 && uJ2.ue());
        nM2.bl(!bl5 && uJ2.OZ());
        nM2.aj(uJ2.Pa());
        nM2.ak(uJ2.uh());
        nM2.bm(bl3 || uJ2.ui());
        nM2.bn(uJ2.uj());
        nM2.bo(uO2.uk());
        nM2.bp(uO2.ul());
        nM2.s1(false);
        nM2.bP(bl5 ? vm.fv(uO2.vZ()) : uO2.vZ());
        nM2.bQ(bl5 ? vm.fv(uO2.wa()) : uO2.wa());
        nM2.bV(bl5 ? vm.fv(uO2.wf()) : uO2.wf());
        nM2.bW(bl5 ? vm.fv(uO2.wg()) : uO2.wg());
        nM2.bR(bl3 || bl4 ? ob.e(uH2.tp(), uO2.wb()) : (bl5 ? vm.ft(uO2.wb()) : uO2.wb()));
        nM2.bS(bl3 || bl4 ? ob.e(uH2.tp(), uO2.wc()) : (bl5 ? vm.ft(uO2.wc()) : uO2.wc()));
        nM2.bT(bl3 || bl4 ? ob.e(uH2.tp(), uO2.wd()) : (bl2 ? cuu : (bl5 ? vm.ft(uO2.wd()) : uO2.wd())));
        nM2.bU(bl3 || bl4 ? ob.e(uH2.tp(), uO2.we()) : (bl5 ? vm.ft(uO2.we()) : uO2.we()));
        String string = oe.a(uO2.wi(), uO2.wj(), bl5);
        nM2.bY(string);
        nM2.cc(cuz.equals(string) ? Math.max(0, uO2.wj()) : 0);
        nM2.r(uO2.wl());
        nM2.bZ(uO2.PS().me());
        nM2.ca(uO2.PS().OV());
        nM2.cb(uO2.PT().me());
        nM2.cc(uO2.PT().OV());
        nM2.cd(uO2.PU().me());
        nM2.ce(uO2.PU().OV());
        nM2.cf(uO2.PV().me());
        nM2.cg(uO2.PV().OV());
        nM2.t0(uL2.PF());
        nM2.t1(uL2.PG());
        nM2.u0(uL2.PH());
        nM2.u1(uL2.PI());
        nM2.v0(uL2.PJ());
        nM2.v1(uL2.PK());
        nM2.ce(uL2.PL());
        nM2.cf(uL2.Pd());
        nM2.cg(uL2.PM());
        nM2.ch(uL2.PN());
        nM2.w0(uL2.PO());
        nM2.t(uL2.PP());
        nM2.cd(uL2.PQ());
        nM2.a(this.ctw);
        qQ qQ2 = nM2.wQ();
        qQ2.dP(uM2.PR());
        qQ2.w(uM2.HJ(), uM2.HK());
        qQ2.x(uM2.HM(), uM2.HN());
        qQ2.bq(uM2.HW());
        qQ2.cH(uM2.HO());
        qQ2.y(uM2.HP(), uM2.HQ());
        qQ2.cI(uM2.HR());
        qQ2.z(uM2.HS(), uM2.HT());
        qQ2.cJ(uM2.HU());
        qQ2.ai(uM2.Hv());
        qQ2.G(uM2.Hx());
        qQ2.H(uM2.Hy());
        qQ2.I(uM2.Hz());
        qQ2.J(uM2.HA());
        qQ2.K(uM2.HB());
        qQ2.L(uM2.HC());
        qQ2.M(uM2.HD());
        qQ2.aj(uM2.HE());
        qQ2.bn(uM2.HG());
        qQ2.al(uM2.HH());
        nM2.y1(bl2);
        nM2.bq(bl3 && uQ2.isEnabled());
        nM2.aO(uQ2.Pc());
        nM2.aP(uQ2.Pd());
        nM2.aQ(uQ2.PX());
        nM2.aR(uQ2.PY());
        nM2.aS(uQ2.PZ());
        nM2.aT(uQ2.Qa());
        nM2.bs(uQ2.Qb());
        nM2.bt(uQ2.Hx());
        nM2.bu(uQ2.Qc());
        nM2.bv(uQ2.Qd());
        nM2.bw(uQ2.Qe());
        nM2.bx(uQ2.Ph());
        nM2.by(uQ2.Qf());
        nM2.bz(uQ2.Qg());
        nM2.c0(uQ2.Qh());
        nM2.c1(uQ2.Qi());
        nM2.aU(uQ2.Qj());
        nM2.br(uQ2.Qk());
        nM2.d1(bl4);
        nM2.aV(uK2.Pc());
        nM2.aW(uK2.Pd());
        nM2.aX(uK2.Pe());
        nM2.aY(uK2.Pf());
        nM2.e0(uK2.Pg());
        nM2.e1(uK2.Hx());
        nM2.f0(uK2.Ph());
        nM2.f1(uK2.Pi());
        nM2.g0(uK2.Pj());
        nM2.g1(uK2.Pk());
        nM2.h0(uK2.Pl());
        nM2.h1(uK2.Pm());
        nM2.i0(uK2.Pn());
        nM2.i1(uK2.Po());
        nM2.j0(uK2.Pp());
        nM2.j1(uK2.Pq());
        nM2.k0(uK2.Pr());
        nM2.aZ(uK2.Pt());
        nM2.bA(uK2.Pu());
        nM2.bB(uK2.Pv());
        nM2.bC(uK2.Pw());
        nM2.bD(uK2.Px());
        nM2.bE(uK2.Py());
        nM2.bF(uK2.Pz());
        nM2.bG(uK2.PA());
        nM2.bH(uK2.PB());
        nM2.l0(uK2.PC());
        nM2.l1(uK2.PD());
        nM2.bI(uK2.PE());
        nM2.m0(bl5);
        nM2.bL(uS2.Pc());
        nM2.bM(uS2.Pd());
        nM2.bN(uS2.Qm());
        nM2.m1(uS2.Qn());
        nM2.n0(uS2.Po());
        nM2.n1(uS2.Qo());
        nM2.o0(uS2.Qp());
        nM2.o1(uS2.Qq());
        nM2.p0(uS2.Ph());
        nM2.p1(uS2.Qg());
        nM2.q0(uS2.Qr());
        nM2.bO(uS2.Qs());
        nM2.bP(uS2.Qt());
        nM2.bQ(0);
        nM2.bR(uS2.Qv());
        nM2.bS(uS2.Qw());
        nM2.q1(uS2.PD());
        nM2.r0(uS2.Qd());
        nM2.r1(uS2.PC());
        nM2.s0(uS2.Qx());
        if (bl4 || bl5) {
            nM2.t0(true);
            nM2.t1(true);
            nM2.u1(true);
            nM2.v0(false);
            nM2.v1(true);
            nM2.cf(bl5 ? Math.min(2, uS2.Pd()) : Math.min(2, uK2.Pd()));
            if (bl5) {
                nM2.bY(cuy);
                nM2.cc(0);
            }
        }
        if (!nM2.wP()) {
            nM2.bc(!bl3 && !bl4 && !bl5 && !bl6 && uJ2.tO());
        }
        if (nM2.uc()) {
            nM2.bd(false);
            nM2.be(false);
        }
    }

    private boolean b(ud ud2, oi oi2) {
        UUID uUID;
        Object object;
        if (ud2 == null || !this.e(ud2)) {
            return false;
        }
        Entity entity = ud2.jw();
        if (entity instanceof Player) {
            object = (Player)entity;
            uUID = object.getUniqueId();
        } else {
            uUID = null;
        }
        UUID uUID2 = uUID;
        this.a(ud2.mY(), ud2);
        this.a(ud2.mY(), uUID2);
        if (this.ctw.BG() != null) {
            this.ctw.BG().ct(ud2.mY());
        }
        if ((object = this.t(ud2)) != null) {
            this.ctC.remove(ud2.mY());
            object.cvU = null;
        }
        this.ctw.BN().e(ud2, oi2);
        this.u(ud2);
        this.v(ud2);
        this.ctw.BN().ar(ud2);
        if (object != null) {
            if (this.a((on)object, oi2)) {
                this.a((on)object);
            } else {
                this.b((on)object, true);
            }
        }
        return true;
    }

    private void d(ud ud2, UUID uUID) {
        if (!this.e(ud2)) {
            return;
        }
        on on2 = this.t(ud2);
        if (on2 == null) {
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null || !uUID.equals(nM2.tG())) {
            return;
        }
        switch (on2.cvL.OK()) {
            case DESPAWN: 
            case RESPAWN: {
                this.b(ud2, oi.TARGET_KILLED);
                break;
            }
            case NONE: {
                if (!nM2.tH()) break;
                this.a(ud2, nM2, null, PracticeBotTargetChangeCause.TEMPLATE_CLEAR, true);
            }
        }
    }

    private boolean a(on on2, oi oi2) {
        if (on2 == null) {
            return false;
        }
        return switch (oi2.ordinal()) {
            case 1 -> {
                if (on2.cvL.OJ() == uN.RESPAWN) {
                    yield true;
                }
                yield false;
            }
            case 6 -> {
                if (on2.cvL.OK() == uP.RESPAWN) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    private void a(on on2) {
        this.c(on2);
        long l2 = Math.max(0L, on2.cvL.OL());
        on2.cvW = 0;
        this.a(on2, l2);
        this.ctw.n(() -> "Scheduled respawn for bot template '" + on2.cvL.getKey() + "' in " + l2 + " tick(s) with stable NPC ID " + on2.cvS + ".");
    }

    private void a(on on2, long l2) {
        on2.cvV = this.ctw.BD().b(on2.cvM, () -> {
            on2.cvV = null;
            if (!this.ctw.isEnabled() || !this.ctw.Br()) {
                this.b(on2, false);
                return;
            }
            if (on2.cvM.getWorld() == null) {
                this.ctw.getLogger().warning("Skipping respawn for template '" + on2.cvL.getKey() + "' because its world is no longer available.");
                this.b(on2, false);
                return;
            }
            ++on2.cvW;
            this.b(on2);
            ud ud2 = this.a(on2, true);
            if (ud2 == null) {
                this.a(on2, cvk);
                return;
            }
            if (on2.cvU != null) {
                on2.cvW = 0;
                return;
            }
            on2.cvV = this.ctw.BD().b(on2.cvM, () -> {
                on2.cvV = null;
                if (on2.cvU != null) {
                    on2.cvW = 0;
                    return;
                }
                ud ud3 = uk.Oa().getById(ud2.mY());
                if (ud3 == ud2 && !ud2.nv()) {
                    this.w(ud2);
                }
                this.a(on2, cvl);
            }, 200L);
        }, l2);
    }

    private void a(on on2, String string) {
        if (this.ctB.get(on2.cvK) != on2) {
            return;
        }
        if (on2.cvW >= 12) {
            this.ctw.getLogger().warning("Template respawn failed for '" + on2.cvL.getKey() + "' after " + on2.cvW + " stable-identity attempt(s): " + string + ".");
            this.b(on2, false);
            return;
        }
        this.ctw.n(() -> "Retrying template respawn for '" + on2.cvL.getKey() + "' with NPC ID " + on2.cvS + ": " + string + ".");
        this.a(on2, 2L);
    }

    private void b(on on2) {
        ud ud2;
        if (on2.cvS == null || on2.cvT == null) {
            return;
        }
        ud ud3 = uk.Oa().getById(on2.cvS);
        ud ud4 = uk.Oa().getByUniqueId(on2.cvT);
        ud ud5 = ud2 = ud3 != null ? ud3 : ud4;
        if (ud2 == null || ud2.nv() || !this.e(ud2) || ud2.mY() != on2.cvS.intValue() || !on2.cvT.equals(ud2.iE())) {
            return;
        }
        this.w(ud2);
    }

    private op b(World world, oi oi2) {
        Object object;
        Map.Entry<Integer, UUID> entry2;
        if (world == null) {
            return new op(0, 0);
        }
        int n2 = 0;
        int n3 = 0;
        UUID uUID = world.getUID();
        for (Map.Entry<Integer, UUID> entry2 : this.ctG.entrySet()) {
            if (!uUID.equals(entry2.getValue()) || (object = this.ctD.get(entry2.getKey())) == null || !this.a((ud)object, oi2)) continue;
            ++n2;
        }
        ArrayList<on> arrayList = new ArrayList<on>(this.ctB.values());
        entry2 = arrayList.iterator();
        while (entry2.hasNext()) {
            object = (on)entry2.next();
            if (((on)object).cvU != null || !this.a(((on)object).cvM, world)) continue;
            if (this.c((on)object)) {
                ++n3;
            }
            this.b((on)object, false);
        }
        return new op(n2, n3);
    }

    private om b(String string, oi oi2) {
        if (string == null || string.isBlank()) {
            return new om(0, 0);
        }
        int n2 = 0;
        int n3 = 0;
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        ArrayList<on> arrayList = new ArrayList<on>();
        for (on on2 : new ArrayList<on>(this.ctB.values())) {
            if (!on2.cvL.getKey().equalsIgnoreCase(string2)) continue;
            arrayList.add(on2);
        }
        for (on on2 : arrayList) {
            ud ud2;
            if (on2.cvU != null && (ud2 = this.ctD.get(on2.cvU)) != null && this.a(ud2, oi2)) {
                ++n2;
                continue;
            }
            if (this.c(on2)) {
                ++n3;
            }
            this.b(on2, false);
        }
        return new om(n2, n3);
    }

    private boolean b(World world, String string, oi oi2) {
        if (world == null || string == null || string.isBlank()) {
            return false;
        }
        String string2 = string.trim();
        UUID uUID = world.getUID();
        for (Map.Entry<Integer, String> entry : this.ctH.entrySet()) {
            int n2 = entry.getKey();
            if (!uUID.equals(this.ctG.get(n2)) || !entry.getValue().equalsIgnoreCase(string2)) continue;
            return this.a(this.ctD.get(n2), oi2);
        }
        return false;
    }

    private om b(UUID uUID, oi oi2) {
        if (uUID == null) {
            return new om(0, 0);
        }
        int n2 = 0;
        int n3 = 0;
        ArrayList<on> arrayList = new ArrayList<on>();
        for (on on2 : new ArrayList<on>(this.ctB.values())) {
            if (!uUID.equals(on2.cvN)) continue;
            arrayList.add(on2);
        }
        for (on on2 : arrayList) {
            ud ud2;
            if (on2.cvU != null && (ud2 = this.ctD.get(on2.cvU)) != null && this.a(ud2, oi2)) {
                ++n2;
                continue;
            }
            if (this.c(on2)) {
                ++n3;
            }
            this.b(on2, false);
        }
        return new om(n2, n3);
    }

    private List<String> f(World world) {
        if (world == null) {
            return List.of();
        }
        TreeSet<String> treeSet = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        UUID uUID = world.getUID();
        for (Map.Entry<Integer, String> entry : this.ctH.entrySet()) {
            if (!uUID.equals(this.ctG.get(entry.getKey()))) continue;
            treeSet.add(entry.getValue());
        }
        return new ArrayList<String>(treeSet);
    }

    private void b(oi oi2) {
        ArrayList<ud> arrayList = new ArrayList<ud>();
        for (ud object2 : uk.Oa()) {
            if (!this.e(object2)) continue;
            arrayList.add(object2);
        }
        for (ud ud2 : arrayList) {
            this.a(ud2, oi2);
        }
        ArrayList<on> arrayList2 = new ArrayList<on>(this.ctB.values());
        Iterator iterator = arrayList2.iterator();
        while (iterator.hasNext()) {
            on on2 = (on)iterator.next();
            this.b(on2, true);
        }
    }

    private int Cw() {
        ArrayList<ud> arrayList = new ArrayList<ud>();
        for (ud ud2 : uk.Oa()) {
            if (!this.e(ud2)) continue;
            arrayList.add(ud2);
        }
        for (ud ud2 : arrayList) {
            this.a(ud2, oi.STARTUP_CLEANUP);
        }
        this.ctB.clear();
        this.ctC.clear();
        return arrayList.size();
    }

    private void a(uf uf2) {
        uf2.getDefaultParameters().useNewPathfinder(false);
        uf2.getDefaultParameters().avoidWater(false);
        uf2.getDefaultParameters().baseSpeed(1.0f);
        uf2.getDefaultParameters().range(128.0f);
        uf2.getDefaultParameters().stationaryTicks(-1);
        uf2.getDefaultParameters().distanceMargin(0.5);
        uf2.getDefaultParameters().pathDistanceMargin(0.5);
        uf2.getDefaultParameters().stuckAction(null);
    }

    private void p(ud ud2) {
        if (ud2 == null || !ud2.nv() || ud2.jw() == null) {
            return;
        }
        double d2 = this.q(ud2);
        float f2 = (float)Math.max(64.0, Math.min(512.0, d2));
        nM nM2 = ud2.ah(nM.class);
        float f3 = nM2 != null && nM2.wP() ? Math.min(128.0f, f2) : f2;
        ud2.NX().getDefaultParameters().range(f3);
        try {
            ud2.NX().getLocalParameters().range(f3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        uc uc2 = ud2.ah(uc.class);
        if (uc2 != null) {
            uc2.setRange(f2);
        }
    }

    private double q(ud ud2) {
        if (ud2 == null || !ud2.nv() || ud2.jw() == null) {
            return 128.0;
        }
        return this.g(ud2.jw().getWorld());
    }

    private double g(World world) {
        Integer n2;
        Integer n3;
        int n4 = 8;
        Integer n5 = this.d(world, cuK);
        if (n5 != null && n5 > 0) {
            n4 = Math.max(n4, n5);
        }
        if ((n3 = this.d(world, cuL)) != null && n3 > 0) {
            n4 = Math.max(n4, n3);
        }
        if ((n2 = this.d(Bukkit.getServer(), cuK)) != null && n2 > 0) {
            n4 = Math.max(n4, n2);
        }
        return Math.max(128.0, (double)n4 * 16.0);
    }

    private Integer d(Object object, String string) {
        if (object == null) {
            return null;
        }
        try {
            Method method = object.getClass().getMethod(string, new Class[0]);
            Object object2 = method.invoke(object, new Object[0]);
            if (object2 instanceof Number) {
                Number number = (Number)object2;
                return number.intValue();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private void a(ub ub2) {
        try {
            ub2.getClass().getMethod(ctS, Double.TYPE).invoke((Object)ub2, 2.0);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void ax(Player player) {
        AttributeInstance attributeInstance;
        this.ay(player);
        player.setInvulnerable(this.ctx.xp());
        player.setCollidable(this.ctx.xo());
        AttributeInstance attributeInstance2 = player.getAttribute(Attribute.MAX_HEALTH);
        if (attributeInstance2 != null) {
            double d2 = this.ctx.xn();
            attributeInstance2.setBaseValue(d2);
            player.setHealth(d2);
        }
        try {
            attributeInstance = player.getAttribute(Attribute.STEP_HEIGHT);
            if (attributeInstance != null) {
                attributeInstance.setBaseValue(0.6);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            attributeInstance = player.getAttribute(Attribute.JUMP_STRENGTH);
            if (attributeInstance != null) {
                attributeInstance.setBaseValue(0.42);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void ay(Player player) {
        player.setMetadata(cuM, (MetadataValue)new FixedMetadataValue((Plugin)this.ctw, (Object)true));
        player.setMetadata(ctY, (MetadataValue)new FixedMetadataValue((Plugin)this.ctw, (Object)true));
        player.addScoreboardTag(cuN);
        this.ctz.m0(player);
    }

    private void az(Player player) {
        this.ax(player);
        player.setInvulnerable(true);
        player.setCollidable(false);
        player.setGravity(false);
        player.setVelocity(new Vector(0, 0, 0));
    }

    private void a(ud ud2, ok ok2) {
        uo uo2 = ud2.ag(uo.class);
        uo2.setFetchDefaultSkin(false);
        uo2.setShouldUpdateSkins(false);
        if (ok2.CI()) {
            uo2.setSkinPersistent(ok2.cvw, ok2.cvy, ok2.cvx);
        } else {
            uo2.setSkinName(ok2.cvw);
        }
    }

    private ok ba(Player player) {
        if (player == null) {
            return new ok(cuI, null, null, false);
        }
        if (!Bukkit.isOwnedByCurrentRegion((Entity)player)) {
            return new ok(player.getName(), null, null, true);
        }
        String string = null;
        String string2 = null;
        try {
            PlayerProfile playerProfile = player.getPlayerProfile();
            for (ProfileProperty profileProperty : playerProfile.getProperties()) {
                if (!cuO.equals(profileProperty.getName())) continue;
                string = profileProperty.getValue();
                string2 = profileProperty.getSignature();
                break;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return new ok(player.getName(), string, string == null ? null : (string2 == null ? "" : string2), string == null);
    }

    private ok a(uH uH2, Player player, String string) {
        if (uH2.getSkinName() != null && !uH2.getSkinName().isBlank()) {
            return new ok(uH2.getSkinName().trim(), null, null, true);
        }
        return new ok(cuH, null, null, true);
    }

    private Location aa(Location location) {
        Location location2 = location.clone();
        Vector vector = location2.getDirection();
        vector.setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            double d2 = Math.toRadians(location2.getYaw());
            vector = new Vector(-Math.sin(d2), 0.0, Math.cos(d2));
        }
        vector.normalize().multiply(2.0);
        Location location3 = location2.clone().add(vector.getX(), 0.0, vector.getZ());
        this.c(location3, location2);
        return location3;
    }

    private void c(Location location, Location location2) {
        if (location == null || location2 == null || location.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            location.setYaw(this.p(location2.getYaw() + 180.0f));
            location.setPitch(0.0f);
            return;
        }
        location.setDirection(vector);
        location.setPitch(0.0f);
    }

    private float p(float f2) {
        if ((f2 %= 360.0f) <= -180.0f) {
            f2 += 360.0f;
        } else if (f2 > 180.0f) {
            f2 -= 360.0f;
        }
        return f2;
    }

    private void a(ud ud2, Location location) {
        if (ud2 == null || location == null || !ud2.nv() || ud2.jw() == null) {
            return;
        }
        ud2.jw().setRotation(location.getYaw(), location.getPitch());
    }

    private void ab(Location location) {
        if (location == null || location.getWorld() == null) {
            return;
        }
        try {
            Chunk chunk = location.getChunk();
            if (!chunk.isLoaded()) {
                chunk.load();
            }
        }
        catch (Exception exception) {
            this.ctw.getLogger().warning("Failed to load chunk for PracticeBot spawn at " + location.getWorld().getName() + " " + location.getBlockX() + "," + location.getBlockY() + "," + location.getBlockZ() + ": " + exception.getMessage());
        }
    }

    private void r(ud ud2) {
        try {
            ud2.NW().b((Object)ue.SHOULD_SAVE, false);
        }
        catch (Exception exception) {
            try {
                ud2.NW().set((Object)ue.SHOULD_SAVE, false);
            }
            catch (Exception exception2) {
                // empty catch block
            }
        }
        ud2.NW().set(ctY, cuP);
        this.s(ud2);
    }

    private void s(ud ud2) {
        if (ud2 == null) {
            return;
        }
        try {
            ud2.NW().b((Object)ue.REMOVE_FROM_TABLIST, true);
            ud2.NW().b((Object)ue.REMOVE_FROM_PLAYERLIST, true);
        }
        catch (Exception exception) {
            try {
                ud2.NW().set((Object)ue.REMOVE_FROM_TABLIST, true);
                ud2.NW().set((Object)ue.REMOVE_FROM_PLAYERLIST, true);
            }
            catch (Exception exception2) {
                // empty catch block
            }
        }
        try {
            ud2.NW().set((Object)ue.FORCE_PACKET_UPDATE, true);
        }
        catch (Exception exception) {
            // empty catch block
        }
        Entity entity = ud2.jw();
        if (entity instanceof Player) {
            Player player = (Player)entity;
            try {
                entity = player.getAttribute(Attribute.WAYPOINT_TRANSMIT_RANGE);
                if (entity != null) {
                    entity.setBaseValue(0.0);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.bb(player);
        }
    }

    private void bb(Player player) {
        try {
            Object object = oe.b(player, cuQ);
            Object object2 = oe.b(object, cuR, cuS);
            Object object3 = oe.b(object2, cuT, cuU);
            Method method = oe.a(object3.getClass(), object);
            if (method != null) {
                method.invoke(object3, object);
            }
        }
        catch (LinkageError | ReflectiveOperationException | SecurityException throwable) {
            // empty catch block
        }
    }

    private static Object b(Object object, String ... stringArray) {
        for (String string : stringArray) {
            Method method = oe.a(object.getClass(), string, 0);
            if (method == null) continue;
            return method.invoke(object, new Object[0]);
        }
        throw new NoSuchMethodException(String.join((CharSequence)cuV, stringArray));
    }

    private static Method a(Class<?> clazz, Object object) {
        String[] stringArray = new String[]{cuW, cuX};
        Object object2 = stringArray;
        int n2 = ((String[])object2).length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string = object2[i2];
            Method method = oe.a(clazz, string, object);
            if (method == null) continue;
            return method;
        }
        for (object2 = clazz; object2 != null; object2 = ((Class)object2).getSuperclass()) {
            for (Method method : ((Class)object2).getDeclaredMethods()) {
                String string = method.getName().toLowerCase(Locale.ROOT);
                if (method.getParameterCount() != 1 || !string.contains(cuY) || !string.contains(cuZ) && !string.contains(cva) || !method.getParameterTypes()[0].isInstance(object)) continue;
                method.trySetAccessible();
                return method;
            }
        }
        return null;
    }

    private static Method a(Class<?> clazz, String string, Object object) {
        for (Class<?> clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            for (Method method : clazz2.getDeclaredMethods()) {
                if (!method.getName().equals(string) || method.getParameterCount() != 1 || !method.getParameterTypes()[0].isInstance(object)) continue;
                method.trySetAccessible();
                return method;
            }
        }
        return null;
    }

    private static Method a(Class<?> clazz, String string, int n2) {
        for (Class<?> clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            for (Method method : clazz2.getDeclaredMethods()) {
                if (!method.getName().equals(string) || method.getParameterCount() != n2) continue;
                method.trySetAccessible();
                return method;
            }
        }
        return null;
    }

    private void e(ud ud2, UUID uUID) {
        ud2.NW().set(ctZ, cuP);
        ud2.NW().set(cvb, uUID != null ? uUID.toString() : "");
        ud2.NW().set(cvc, false);
    }

    private void a(on on2, ud ud2) {
        if (on2.cvS == null) {
            on2.cvS = ud2.mY();
            on2.cvT = ud2.iE();
        } else if (on2.cvS.intValue() != ud2.mY() || !on2.cvT.equals(ud2.iE())) {
            throw new IllegalStateException(cvd);
        }
        on2.cvU = ud2.mY();
        on2.cvW = 0;
        this.c(on2);
        this.ctC.put(ud2.mY(), on2.cvK);
        ud2.NW().set(cve, on2.cvK.toString());
    }

    private on t(ud ud2) {
        if (ud2 == null) {
            return null;
        }
        UUID uUID = this.ctC.get(ud2.mY());
        if (uUID == null) {
            try {
                String string;
                Object t2 = ud2.NW().get(cve);
                if (t2 instanceof String && !(string = (String)t2).isBlank()) {
                    uUID = UUID.fromString(string);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return uUID != null ? this.ctB.get(uUID) : null;
    }

    private boolean c(on on2) {
        if (on2.cvV == null) {
            return false;
        }
        on2.cvV.cancel();
        on2.cvV = null;
        return true;
    }

    private void b(on on2, boolean bl2) {
        if (on2 == null) {
            return;
        }
        this.e(on2);
        if (bl2) {
            this.c(on2);
        }
        if (on2.cvU != null) {
            int n2 = on2.cvU;
            if (on2.cvK.equals(this.ctC.get(n2))) {
                this.a(n2, this.ctD.get(n2));
                this.ctC.remove(n2, on2.cvK);
            }
            on2.cvU = null;
        }
        this.ctB.remove(on2.cvK);
    }

    private void u(ud ud2) {
        if (ud2 == null) {
            return;
        }
        Object object = ud2.jw();
        if (object instanceof Player) {
            Player player = (Player)object;
            this.ctw.Bv().am(player.getUniqueId());
            object = ud2.ah(nM.class);
            if (object != null && this.ctw.Bx() != null) {
                this.ctw.Bx().v(player, (nM)object);
            }
        }
        if (this.ctw.Bz() != null) {
            this.ctw.Bz().cw(ud2.mY());
        }
        if (this.ctw.BB() != null) {
            this.ctw.BB().cw(ud2.mY());
        }
    }

    private void d(on on2) {
        Entity entity;
        if (on2 == null) {
            return;
        }
        this.e(on2);
        on2.cvZ = 24;
        on2.cvY = null;
        if (on2.cvU == null) {
            return;
        }
        ud ud2 = uk.Oa().getById(on2.cvU);
        if (ud2 == null || !((entity = ud2.jw()) instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        on2.cvX = this.ctw.BD().b((Entity)player, () -> {
            Object object;
            if (!this.ctw.isEnabled() || !this.ctw.Br()) {
                this.e(on2);
                return;
            }
            if (on2.cvU == null) {
                this.e(on2);
                return;
            }
            ud ud2 = uk.Oa().getById(on2.cvU);
            if (ud2 == null || !ud2.nv() || !((object = ud2.jw()) instanceof Player)) {
                if (--on2.cvZ <= 0) {
                    this.e(on2);
                }
                return;
            }
            Player player = (Player)object;
            object = ud2.ah(nM.class);
            if (object == null) {
                this.e(on2);
                return;
            }
            int n2 = player.getEntityId();
            this.s(ud2);
            this.cty.at(player);
            boolean bl2 = on2.cvY == null || on2.cvY != n2;
            boolean bl3 = this.g(player, (nM)object);
            if (bl2 || bl3) {
                this.c(ud2, (nM)object);
                this.b(ud2, (nM)object);
            }
            if (bl2) {
                this.ctA.ae(ud2);
            }
            on2.cvY = n2;
            if (--on2.cvZ <= 0) {
                this.e(on2);
            }
        }, () -> this.e(on2), 1L, 10L);
    }

    private void e(on on2) {
        if (on2 == null || on2.cvX == null) {
            return;
        }
        on2.cvX.cancel();
        on2.cvX = null;
        on2.cvZ = 0;
        on2.cvY = null;
    }

    private boolean g(Player player, nM nM2) {
        if (!nM2.um() && (player.getInventory().getHelmet() == null || player.getInventory().getHelmet().getType().isAir())) {
            return true;
        }
        if (!nM2.un() && (player.getInventory().getChestplate() == null || player.getInventory().getChestplate().getType().isAir())) {
            return true;
        }
        if (!nM2.uo() && (player.getInventory().getLeggings() == null || player.getInventory().getLeggings().getType().isAir())) {
            return true;
        }
        if (!nM2.uq() && (player.getInventory().getBoots() == null || player.getInventory().getBoots().getType().isAir())) {
            return true;
        }
        if (nM2.wP()) {
            if (player.getInventory().getItem(0) == null || player.getInventory().getItem(0).getType().isAir()) {
                return true;
            }
            return nM2.wj() > 0 && (player.getInventory().getItemInOffHand() == null || player.getInventory().getItemInOffHand().getType().isAir());
        }
        return player.getInventory().getItemInMainHand() == null || player.getInventory().getItemInMainHand().getType().isAir();
    }

    private void v(ud ud2) {
        try {
            if (ud2.nv()) {
                ud2.despawn();
            }
        }
        catch (Exception exception) {
            this.ctw.getLogger().warning("Failed to despawn NPC " + ud2.mY() + ": " + exception.getMessage());
        }
        this.w(ud2);
    }

    private void w(ud ud2) {
        if (ud2 != null) {
            this.a(ud2.mY(), ud2);
            this.ctA.remove(ud2.mY());
        }
        try {
            uk.Oa().deregister(ud2);
        }
        catch (Exception exception) {
            this.ctw.getLogger().warning("Failed to deregister NPC " + ud2.mY() + ": " + exception.getMessage());
        }
    }

    private void x(ud ud2) {
        if (ud2 == null) {
            return;
        }
        if (this.g(ud2) && ud2.nv() && ud2.jw() instanceof Player) {
            nM nM2;
            UUID uUID;
            Object object;
            int n2 = ud2.mY();
            this.ctD.put(n2, ud2);
            Player player = (Player)ud2.jw();
            this.ctG.put(n2, player.getWorld().getUID());
            this.ctH.put(n2, this.ctA.b(n2, ud2.jx()));
            if (ud2.NW().ba(cvf)) {
                object = (String)ud2.NW().get(cvf);
                if (object != null) {
                    this.ctI.put(n2, (String)object);
                }
            } else {
                this.ctI.remove(n2);
            }
            object = this.ctF.remove(n2);
            if (object != null) {
                this.ctE.remove(object, n2);
            }
            UUID uUID2 = uUID = (nM2 = ud2.ah(nM.class)) == null ? null : nM2.tE();
            if (uUID != null) {
                this.ctF.put(n2, uUID);
                this.ctE.put(uUID, n2);
            }
            this.d(ud2, nM2);
            if (this.ctw.BF() != null) {
                this.ctw.BF().ag(ud2);
            }
        } else {
            this.a(ud2.mY(), ud2);
        }
    }

    private void d(ud ud2, nM nM2) {
        if (ud2 == null) {
            return;
        }
        int n2 = ud2.mY();
        if (nM2 != null && nM2.wP() && this.g(ud2) && ud2.nv() && ud2.jw() instanceof Player) {
            this.ctM.add(n2);
        } else {
            this.ctM.remove(n2);
        }
    }

    private boolean a(int n2, ud ud2) {
        if (ud2 == null || !this.ctD.remove(n2, ud2)) {
            return false;
        }
        this.co(n2);
        return true;
    }

    private void cn(int n2) {
        this.ctD.remove(n2);
        this.co(n2);
    }

    private void co(int n2) {
        if (this.ctw.BF() != null) {
            this.ctw.BF().cr(n2);
        }
        this.ctA.remove(n2);
        this.ctG.remove(n2);
        this.ctH.remove(n2);
        this.ctI.remove(n2);
        this.ctJ.remove(n2);
        this.ctM.remove(n2);
        UUID uUID = this.ctF.remove(n2);
        if (uUID != null) {
            this.ctE.remove(uUID, n2);
        }
    }

    private String a(uH uH2, Player player) {
        String string = uH2.iA();
        if (string == null || string.isBlank()) {
            string = uH2.jx();
        }
        if (string == null || string.isBlank()) {
            string = uH2.getKey();
        }
        String string2 = player != null ? player.getName() : cua;
        string = string.replace(cvg, uH2.getKey()).replace(cvh, string2);
        return string;
    }

    private String a(uH uH2) {
        String string = uH2.iA();
        if (string == null || string.isBlank()) {
            string = uH2.jx();
        }
        if (string == null || string.isBlank()) {
            string = uH2.getKey();
        }
        return "Editor:" + string;
    }

    private String ab(String string, String string2) {
        String string3 = wc.K(string == null ? "" : string).trim();
        if (string3.isEmpty()) {
            string3 = wc.K(string2 == null ? "" : string2).trim();
        }
        if (string3.isEmpty()) {
            string3 = cuI;
        }
        return string3.length() > 16 ? string3.substring(0, 16) : string3;
    }

    public void Cx() {
        this.ctA.shutdown();
    }

    private boolean a(Location location, World world) {
        return location != null && location.getWorld() != null && world != null && location.getWorld().getUID().equals(world.getUID());
    }

    public String y(ud ud2) {
        if (!this.ctw.Bk()) {
            return null;
        }
        return ud2 == null ? null : this.ctI.get(ud2.mY());
    }

    public boolean a(ud ud2, uH uH2, UUID uUID) {
        if (!this.ctw.Bk()) {
            return false;
        }
        return this.a(() -> this.b(ud2, uH2, uUID));
    }

    public boolean z(ud ud2) {
        if (!this.ctw.Bk()) {
            return false;
        }
        return ud2 != null && this.ctC.containsKey(ud2.mY());
    }

    public boolean a(ud ud2, UUID uUID, PracticeBotTargetChangeCause practiceBotTargetChangeCause) {
        Object object;
        if (!this.ctw.Bl()) {
            return false;
        }
        if (ud2 == null) {
            return false;
        }
        Entity entity = ud2.jw();
        if (entity instanceof Player && !Bukkit.isOwnedByCurrentRegion((Entity)(object = (Player)entity))) {
            this.ctw.BD().c((Entity)object, () -> {
                nM nM2 = ud2.ah(nM.class);
                this.a(ud2, nM2, uUID, practiceBotTargetChangeCause, true);
            });
            return this.h(ud2);
        }
        object = ud2.ah(nM.class);
        return this.a(ud2, (nM)object, uUID, practiceBotTargetChangeCause, true);
    }

    public void a(UUID uUID, Location location, long l2) {
        if (uUID == null || location == null || location.getWorld() == null) {
            return;
        }
        Location location2 = location.clone();
        for (ud ud2 : this.Cs()) {
            Entity entity;
            if (ud2 == null || !((entity = ud2.jw()) instanceof Player)) continue;
            Player player = (Player)entity;
            this.ctw.BD().c((Entity)player, () -> {
                if (!ud2.nv() || ud2.jw() != player) {
                    return;
                }
                nM nM2 = ud2.ah(nM.class);
                if (nM2 == null || !uUID.equals(nM2.tG())) {
                    return;
                }
                ud2.NX().cancelNavigation();
                if (nM2.uu() && this.ctw.BB() != null) {
                    this.ctw.BB().a(ud2, player, uUID, nM2, location2, l2);
                } else if (nM2.ut() && this.ctw.Bz() != null) {
                    this.ctw.Bz().b(ud2, player, uUID, location2, l2);
                }
            });
        }
    }

    public boolean c(UUID uUID, oi oi2) {
        return this.a(() -> {
            if (uUID == null) {
                return false;
            }
            ud ud2 = uk.Oa().getByUniqueId(uUID);
            if (ud2 != null && this.g(ud2)) {
                this.b(ud2, oi2 == null ? oi.MANUAL : oi2);
                return true;
            }
            return false;
        });
    }

    private String aa(ud ud2) {
        if (ud2 == null || !this.g(ud2)) {
            return null;
        }
        return ud2.NW().ba(cvf) ? (String)ud2.NW().get(cvf) : null;
    }

    private boolean b(ud ud2, uH uH2, UUID uUID) {
        Object object;
        Entity entity;
        if (ud2 == null || uH2 == null || !this.g(ud2)) {
            return false;
        }
        if (this.t(ud2) != null) {
            throw new IllegalStateException(cvi);
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            return false;
        }
        nM2.tW();
        String string = this.aa(ud2);
        UUID uUID2 = nM2.tG();
        this.u(ud2);
        if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
            object = (Player)entity;
            this.cty.a((Player)object, nM2);
        }
        this.a(nM2, uH2, this.f(ud2, uUID));
        this.x(ud2);
        this.c(ud2, nM2);
        this.p(ud2);
        this.b(ud2, nM2);
        ud2.NW().set(cvf, uH2.getKey());
        this.ctI.put(ud2.mY(), uH2.getKey());
        object = nM2.tG();
        if (!Objects.equals(uUID2, object)) {
            this.ctw.BN().a(ud2, uUID2, (UUID)object, object == null ? PracticeBotTargetChangeCause.TEMPLATE_CLEAR : PracticeBotTargetChangeCause.TEMPLATE_BIND);
        }
        this.ctw.BN().a(ud2, string, uH2.getKey(), PracticeBotTemplateApplyCause.API);
        this.ctw.BN().aq(ud2);
        return true;
    }

    /*
     * Unable to fully structure code
     */
    private boolean a(ud var1_1, nM var2_2, UUID var3_3, PracticeBotTargetChangeCause var4_4, boolean var5_5) {
        if (var1_1 == null || var2_2 == null || !this.g(var1_1)) {
            return false;
        }
        var3_3 = this.f(var1_1, var3_3);
        var6_6 = var4_4 == PracticeBotTargetChangeCause.API;
        var7_7 = false;
        if (var6_6 && var2_2.tH()) {
            var2_2.ay(false);
            var2_2.az(false);
            var7_7 = true;
        }
        v0 = var9_9 = Objects.equals(var8_8 = var2_2.tG(), var3_3) == false;
        if (var3_3 != null || !var2_2.us() || !((var12_10 = var1_1.jw()) instanceof Player)) ** GOTO lbl-1000
        var11_12 = (Player)var12_10;
        if (this.ctw.Bx() != null) {
            v1 = true;
        } else lbl-1000:
        // 2 sources

        {
            v1 = var10_14 = false;
        }
        if (var3_3 != null || !var2_2.ut() || !((var13_15 = var1_1.jw()) instanceof Player)) ** GOTO lbl-1000
        var12_10 = (Player)var13_15;
        if (this.ctw.Bz() != null) {
            v2 = true;
        } else lbl-1000:
        // 2 sources

        {
            v2 = var11_13 = false;
        }
        if (var3_3 != null || !var2_2.uu() || !((var14_16 = var1_1.jw()) instanceof Player)) ** GOTO lbl-1000
        var13_15 = (Player)var14_16;
        if (this.ctw.BB() != null) {
            v3 = true;
        } else lbl-1000:
        // 2 sources

        {
            v3 = var12_11 = false;
        }
        if (!var9_9 && !var7_7) {
            if (var10_14 && (var14_16 = var1_1.jw()) instanceof Player) {
                var13_15 = (Player)var14_16;
                this.ctw.Bx().p(var1_1, (Player)var13_15, var2_2);
                this.ctw.BN().aq(var1_1);
                return true;
            }
            if (var11_13 && (var14_16 = var1_1.jw()) instanceof Player) {
                var13_15 = (Player)var14_16;
                this.ctw.Bz().i(var1_1, (Player)var13_15, var2_2);
                this.ctw.BN().aq(var1_1);
                return true;
            }
            if (var12_11 && (var14_16 = var1_1.jw()) instanceof Player) {
                var13_15 = (Player)var14_16;
                this.ctw.BB().s(var1_1, (Player)var13_15, var2_2);
                this.ctw.BN().aq(var1_1);
                return true;
            }
            return false;
        }
        if (var9_9) {
            var2_2.u(var3_3);
        }
        if (var5_5) {
            this.b(var1_1, var2_2);
        }
        if (var9_9 && var10_14 && (var14_16 = var1_1.jw()) instanceof Player) {
            var13_15 = (Player)var14_16;
            this.ctw.Bx().p(var1_1, (Player)var13_15, var2_2);
        }
        if (var9_9 && var11_13 && (var14_16 = var1_1.jw()) instanceof Player) {
            var13_15 = (Player)var14_16;
            this.ctw.Bz().i(var1_1, (Player)var13_15, var2_2);
        }
        if (var9_9 && var12_11 && (var14_16 = var1_1.jw()) instanceof Player) {
            var13_15 = (Player)var14_16;
            this.ctw.BB().s(var1_1, (Player)var13_15, var2_2);
        }
        if (var9_9) {
            this.ctw.BN().a(var1_1, var8_8, var3_3, var4_4);
        }
        this.ctw.BN().aq(var1_1);
        return true;
    }

    private UUID f(ud ud2, UUID uUID) {
        Entity entity;
        if (uUID == null || ud2 == null || !((entity = ud2.jw()) instanceof Player)) {
            return uUID;
        }
        Player player = (Player)entity;
        return oe.a(player.getUniqueId(), uUID);
    }

    static UUID a(UUID uUID, UUID uUID2) {
        return uUID != null && uUID.equals(uUID2) ? null : uUID2;
    }

    private void a(int n2, UUID uUID) {
        if (uUID == null) {
            return;
        }
        for (ud ud2 : this.Cs()) {
            Entity entity;
            if (ud2 == null || ud2.mY() == n2 || !((entity = ud2.jw()) instanceof Player)) continue;
            Player player = (Player)entity;
            this.ctw.BD().c((Entity)player, () -> {
                if (!ud2.nv() || ud2.jw() != player) {
                    return;
                }
                nM nM2 = ud2.ah(nM.class);
                if (nM2 != null && uUID.equals(nM2.tG())) {
                    this.a(ud2, nM2, null, PracticeBotTargetChangeCause.AUTO_CLEAR, true);
                }
            });
        }
    }

    private <T> T a(Callable<T> callable) {
        if (Bukkit.isPrimaryThread()) {
            try {
                return callable.call();
            }
            catch (Exception exception) {
                throw new RuntimeException(exception);
            }
        }
        throw new IllegalStateException(cvj);
    }

    private void a(Location location, String string) {
        if (location == null || location.getWorld() == null || !Bukkit.isOwnedByCurrentRegion((Location)location)) {
            throw new IllegalStateException("PracticeBot must " + string + " on the location's owning region.");
        }
    }

    static {
        ctN = nL.h("ZeXi8A==", 662374582);
        ctO = nL.h("Se7QC4Y+TYCL3R2bKozsOxGZAUWO", 815633657);
        ctP = nL.h("Pg2E8X4s", -1880822234);
        ctQ = nL.h("wN7yPtmTb66ABv3l0Ug6AFsdmV0=", -1823779937);
        ctR = nL.h("sxst4OjWQncIKSDvoCNqEOfcjAiprQo=", 1244621832);
        ctS = nL.h("BceYTpMUzdhLft1HToRx0IDT", -1374827469);
        ctT = nL.h("XjSemhbbzzosVsUqqg==", 1138121648);
        ctU = nL.h("KDJj//olrcIIs/a6177qApHE", 847129229);
        ctV = nL.h("nvHdLH7UlmV6q3bj/SoRv5Dk", -106105542);
        ctW = nL.h("FJyCOHU/GiRbjZDsvbHL/J9x", -244027368);
        ctX = nL.h("RUdoYl0iLaI3xyi3E0g7PFQ=", 307312625);
        ctY = nL.h("Yyy89qTKbesWnA4=", -1065801951);
        ctZ = nL.h("9LEuC8rPaIq91qxG1a6Ant0vULqTh17jX34=", 1418289526);
        cua = nL.h("mwKU", -1797746716);
        cub = nL.h("zp+jVpgLbSojn2msDAQ4KHY1SA4=", 2117482655);
        cuc = nL.h("AF0/ZznsfHUVGqeMm4Whz0fIiDIk", 589007579);
        cud = nL.h("Mt8xGjiGtA==", -1812397190);
        cue = nL.h("thgEkUoc1Mbzwlri78wI2w==", -1602908405);
        cuf = nL.h("wcCaU+57z+u0N0MzdWM49Q==", 1798223379);
        cug = nL.h("ZV3yJIGEzQFmpQn4RDzcHQ==", -992545008);
        cuh = nL.h("+dxAg/cjIZxxFdrOaeQ3", 972893177);
        cui = nL.h("xr76U/Z2X0gH6HE=", 1270773070);
        cuj = nL.h("tM47cXnqOVfMLOu2rttkwJ1BFQ==", -737979018);
        cuk = nL.h("VWKmUlr1wQ==", -1810380480);
        cul = nL.h("xDTQoaBPoUId", 1040656457);
        cum = nL.h("HQY8AEXSirOGGuiy", 167180425);
        cun = nL.h("yosyT8ThTg3xZQ==", -118008762);
        cuo = nL.h("76z9U/DQSPNWw/Go7bMfjObTHVue", 1113585667);
        cup = nL.h("118SUe+2O7CFZzl331iMppDu6BC5R6SOOg==", 534955323);
        cuq = nL.h("ZGZg/fztDJIjV+Ktx48de+9SkUweK4I=", 1494044661);
        cur = nL.h("5EPk6SrEmLhEs4ms54sz/0BC1QQ=", 2129248574);
        cus = nL.h("6lETBF7NwoXGiul7LGSHD/RJTZ0=", 247980598);
        cut = nL.h("oWmBjFIx4CrrmYzNEA2zSElVqZ9bSfO5", -1552777628);
        cuu = nL.h("V6y0KnTBW9YCK8htIqQ9lA==", 576763955);
        cuv = nL.h("0O7uU1DjVP2qdOV1l+bM2IllGuIZlg==", -1030166533);
        cuw = nL.h("KfYlnB2/OcVD2fiwOXI14h8YCQ==", 1321648376);
        cux = nL.h("jkeMtEfFBam5fa4s", -947520955);
        cuy = nL.h("i+P2ZPmY", -2115863565);
        cuz = nL.h("HLKVyJI=", -367535744);
        cuA = nL.h("LeoeqetdWi81AjoV2XM=", 545010651);
        cuB = nL.h("8cbOEybj", 1449576378);
        cuC = nL.h("NeHG+GY=", -1640379580);
        cuD = nL.h("ejDR4g==", 525887525);
        cuE = nL.h("eTjT5G8=", -678401646);
        cuF = nL.h("mUcPFPJOCpvswfLMrLqtJQqvJSxzZ7f45fYos+eGWwl7kdQZ", -76048853);
        cuG = nL.h("op7MIuML81DI", 837238973);
        cuH = nL.h("lkZL31/KqAo=", 878395228);
        cuI = nL.h("XjCwYST54NaKPQc=", 600288086);
        cuJ = nL.h("lh+/rA==", 26574769);
        cuK = nL.h("E052G2rujoRJ8m7QoWyg", -621923295);
        cuL = nL.h("C8GTBboQj0cXWEpylsc14OudKw==", -1579715947);
        cuM = nL.h("/iTF", -695573872);
        cuN = nL.h("Lw9YgpQsSOER3W7SoR5z", 908761860);
        cuO = nL.h("JbOuBETOyQ0=", 67349684);
        cuP = nL.h("BRm3gQ==", -28899426);
        cuQ = nL.h("gVhBFhLjyFn9", -1121434034);
        cuR = nL.h("DltLmrw=", 1518945638);
        cuS = nL.h("h3xicYYD3w1FF/k=", -734851721);
        cuT = nL.h("c0gDxDQ68fGUHkE53f1DAOX8", 205657307);
        cuU = nL.h("I/SNQT5pbnASM8/OQrRS", 114515641);
        cuV = nL.h("dQ==", -1066643754);
        cuW = nL.h("W8i+PxaMlLe6WNvpLUS+", 213803778);
        cuX = nL.h("NGzAk3S4f/5cH0VM2wc=", -1051926924);
        cuY = nL.h("b5t84xHPJ50=", 366895815);
        cuZ = nL.h("/iH/OCxsbg==", 425350624);
        cva = nL.h("eCp0Fi+K", -1946727160);
        cvb = nL.h("RxPWsuePBL6H+BzZ0yzrJb45m23IzVd+", 428191398);
        cvc = nL.h("xII08L9ALtJDMO47jshRFmozbueNyD7zAPRMcuIZ", -1753824486);
        cvd = nL.h("xJ9owqsrBi5mt/qN4Nampb9uK6miYQMR5nFoTAaGzLFYOUGckotKqwqC98Q=", -947240140);
        cve = nL.h("CFGM/c009oQPv7XlWatwzXBZ+Z1auG4t7Tsh92eUsw==", -360175802);
        cvf = nL.h("gtOaNNqIWf1jbO0hbIyO4I1rdEvq984s", -802510075);
        cvg = nL.h("HOyP+S1FZjwddQ==", -406697249);
        cvh = nL.h("MGzXkZqgTyA=", -321139712);
        cvi = nL.h("zKb8yxhxZeYTfH85q2QEl8rKDyOItoGbYekPiaTBJ7iQxvy9YAnN4+X8Ft+4+aejsuM/mxDY/UChtdYGXtazoC/H", -1577338461);
        cvj = nL.h("9e9P9EDujY4YhDFIUQbzOz+A9r/hHdDXIaxcRGuzk9gYRKr2k6o76xOFkHJ0jauIG/WjXcYFsdGLuKppuC0=", -716579166);
        cvk = nL.h("Z7+LbKt8hkHJs2xJ8pWvWkGJEom9CpArbrpKkax3rsY1QSa10aaP", -344830413);
        cvl = nL.h("/CnFhVwjt+FIk/JdA0SU0eUdueLpuJWdTYd6/qC3Dn7WxQ==", 996523893);
    }
}

