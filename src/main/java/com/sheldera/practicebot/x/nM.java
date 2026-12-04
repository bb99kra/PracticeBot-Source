/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.pZ;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qR;
import com.sheldera.practicebot.x.qo;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.ue;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.uq;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class nM {
    private transient ud cat;
    public long cau = 0L;
    private UUID cav;
    private UUID caw;
    private transient long cax = Long.MIN_VALUE;
    private transient UUID cay = null;
    private transient Player caz = null;
    private boolean caA = false;
    private boolean caB = false;
    private boolean caC = false;
    private UUID caD;
    private boolean caE = true;
    private boolean caF = false;
    private boolean caG = false;
    private boolean caH = false;
    private boolean caI = false;
    private boolean caJ = false;
    private boolean caK = false;
    private boolean caL = false;
    private transient boolean caM = false;
    private boolean caN = false;
    private boolean caO = true;
    private long caP = 5000L;
    private long caQ = 5000L;
    private boolean caR = false;
    private boolean caS = false;
    private boolean caT = true;
    private boolean caU = true;
    private boolean caV = false;
    private boolean caW = false;
    private int caX = 2;
    private int caY = 2;
    private int caZ = 94;
    private int cba = 88;
    private int cbb = 94;
    private int cbc = 95;
    private boolean cbd = true;
    private boolean cbe = true;
    private boolean cbf = true;
    private boolean cbg = true;
    private boolean cbh = true;
    private boolean cbi = true;
    private boolean cbj = true;
    private boolean cbk = true;
    private boolean cbl = true;
    private boolean cbm = false;
    private int cbn = 15;
    private boolean cbo = false;
    private int cbp = 3;
    private int cbq = 2;
    private int cbr = 98;
    private int cbs = 97;
    private boolean cbt = true;
    private boolean cbu = true;
    private boolean cbv = true;
    private boolean cbw = true;
    private boolean cbx = true;
    private boolean cby = true;
    private boolean cbz = true;
    private boolean cbA = true;
    private boolean cbB = true;
    private boolean cbC = true;
    private boolean cbD = true;
    private boolean cbE = true;
    private boolean cbF = true;
    private int cbG = 55;
    private int cbH = 62;
    private int cbI = 82;
    private int cbJ = 45;
    private int cbK = 30;
    private int cbL = 45;
    private int cbM = 35;
    private int cbN = 40;
    private int cbO = 94;
    private boolean cbP = true;
    private boolean cbQ = true;
    private int cbR = 80;
    private boolean cbS = false;
    private int cbT = 3;
    private int cbU = 2;
    private int cbV = 95;
    private boolean cbW = true;
    private boolean cbX = true;
    private boolean cbY = true;
    private boolean cbZ = true;
    private boolean cca = true;
    private boolean ccb = true;
    private boolean ccc = true;
    private boolean ccd = true;
    private int cce = 85;
    private int ccf = 90;
    private int ccg = 0;
    private int cch = 94;
    private int cci = 60;
    private boolean ccj = true;
    private boolean cck = true;
    private boolean ccl = true;
    private boolean ccm = true;
    private boolean ccn = true;
    private nN cco = nN.NORMAL;
    private String ccp = null;
    private double ccq = 0.0;
    private double ccr = 0.0;
    private double ccs = 0.0;
    private float cct = 0.0f;
    private float ccu = 0.0f;
    private ItemStack[] ccv = null;
    private ItemStack[] ccw = null;
    private ItemStack ccx = null;
    private volatile transient boolean ccy = false;
    private String ccz = "netherite";
    private String ccA = "netherite";
    private String ccB = "netherite";
    private String ccC = "netherite";
    private String ccD = "protection";
    private String ccE = "protection";
    private String ccF = "protection";
    private String ccG = "protection";
    private String ccH = "netherite";
    private String ccI = "sharp_kb";
    private String ccJ = "totem";
    private int ccK = 64;
    private ItemStack ccL = null;
    private long ccM = 0L;
    private long ccN = 0L;
    private transient boolean ccO = false;
    private transient long ccP = 0L;
    private transient long ccQ = 0L;
    private transient ItemStack ccR = null;
    private transient boolean ccS = false;
    private transient float ccT = 0.0f;
    private transient float ccU = 0.0f;
    private transient qo ccV = null;
    private transient boolean ccW = false;
    private transient Boolean ccX = null;
    private transient boolean ccY = false;
    private transient boolean ccZ = false;
    private transient boolean cda = false;
    private transient boolean cdb = false;
    private String cdc = "";
    private String cdd = "";
    private String cde = "";
    private String cdf = "";
    private String cdg = "";
    private String cdh = "";
    private String cdi = "";
    private String cdj = "";
    private boolean cdk = false;
    private boolean cdl = false;
    private boolean cdm = false;
    private boolean cdn = false;
    private boolean cdo = false;
    private boolean cdp = false;
    private boolean cdq = true;
    private double cdr = 4.5;
    private int cds = 2;
    private int cdt = 1;
    private int cdu = 1;
    private int cdv = 2;
    private int cdw = 0;
    private boolean cdx = false;
    private qQ cdy = null;
    public long cdz = 0L;
    public long cdA = 0L;
    public boolean cdB = false;
    public long cdC = 0L;
    public long cdD = 0L;
    public long cdE = 0L;
    public long cdF = 0L;
    public boolean cdG = false;
    public boolean cdH = false;
    public long cdI = 0L;
    public long cdJ = 0L;
    public boolean cdK = false;
    public long cdL = 0L;
    public long cdM = 0L;
    public long cdN = 0L;
    public boolean cdO = false;
    public boolean cdP = true;
    public long cdQ = 0L;
    public double cdR = 0.0;
    public double cdS = 0.0;
    public boolean cdT = false;
    public long cdU = 0L;
    public boolean cdV = false;
    public long cdW = 0L;
    public long cdX = 0L;
    public Vector cdY = null;
    public boolean cdZ = false;
    public long cea = 0L;
    public int ceb = 0;
    public double cec = 0.0;
    public long ced = 0L;
    public boolean cee = false;
    public long cef = 0L;
    public boolean ceg = false;
    public long ceh = 0L;
    public long cei = 0L;
    public boolean cej = false;
    public int cek = 0;
    public double cel = 0.0;
    public double cem = 0.0;
    public double cen = 0.0;
    public double ceo = 0.0;
    public int cep = 0;
    public int ceq = 0;
    public boolean cer = false;
    public boolean ces = false;
    public boolean cet = false;
    public boolean ceu = false;
    public long cev = 0L;
    public boolean cew = false;
    public long cex = 0L;
    public boolean cey = false;
    public long cez = 0L;
    public long ceA = 0L;
    public int ceB = 0;
    public long ceC = 0L;
    public long ceD = 0L;
    private final long[] ceE = new long[6];
    private final double[] ceF = new double[6];
    private int ceG = 0;
    public int ceH = 0;
    public long ceI = 0L;
    public long ceJ = 0L;
    public long ceK = 0L;
    public long ceL = 0L;
    public long ceM = 0L;
    public boolean ceN = false;
    public int ceO = 0;
    public long ceP = 0L;
    public long ceQ = 0L;
    public int ceR = 0;
    public double ceS = 0.0;
    public int ceT = 0;
    public int ceU = 0;
    public int ceV = 0;
    public int ceW = -1;
    public ItemStack ceX = null;
    public boolean ceY = false;
    public long ceZ = 0L;
    public long cfa = 0L;
    public boolean cfb = false;
    public boolean cfc = false;
    public boolean cfd = false;
    public ItemStack cfe = null;
    public int cff = -1;
    public long cfg = 0L;
    public boolean cfh = false;
    public long cfi = 0L;
    public double cfj = 0.0;
    public double cfk = 0.0;
    public double cfl = 0.0;
    public double cfm = 0.0;
    public int cfn = 0;
    public long cfo = 0L;
    public long cfp = 0L;
    public boolean cfq = false;
    public long cfr = 0L;
    public boolean cfs = true;
    public long cft = 0L;
    public boolean cfu = false;
    public long cfv = 0L;
    public long cfw = 0L;
    public long cfx = 0L;
    public long cfy = 0L;
    public long cfz = 0L;
    public long cfA = 0L;
    public long cfB = 0L;
    public long cfC = 0L;
    public long cfD = 0L;
    public long cfE = 0L;
    public int cfF = 0;
    public int cfG = 0;
    public boolean cfH = false;
    public double cfI = 0.0;
    public double cfJ = 0.0;
    public long cfK = 0L;
    public long cfL = 0L;
    public ItemStack cfM = null;
    public long cfN = 0L;
    public float cfO = 0.0f;
    public float cfP = 0.0f;
    public transient Vector cfQ = null;
    public transient UUID cfR = null;
    public transient UUID cfS = null;
    public transient Location cfT = null;
    public transient Vector cfU = new Vector();
    public transient int cfV = Integer.MIN_VALUE;
    public boolean cfW = false;
    public long cfX = 0L;
    public boolean cfY = false;
    public long cfZ = 0L;
    public long cga = 0L;
    public long cgb = 0L;
    public long cgc = 0L;
    public long cgd = 0L;
    public boolean cge = false;
    public boolean cgf = false;
    public transient int cgg = -1;
    public boolean cgh = false;
    public long cgi = 0L;
    public long cgj = 0L;
    public long cgk = 0L;
    public long cgl = 0L;
    public long cgm = 0L;
    public long cgn = 0L;
    public double cgo = 0.0;
    public double cgp = 0.0;
    public transient Location cgq = null;
    public transient long cgr = 0L;
    public transient Location cgs = null;
    public transient Location cgt = null;
    public transient long cgu = 0L;
    public transient long cgv = 0L;
    public transient long cgw = 0L;
    public transient long cgx = 0L;
    public transient boolean cgy = false;
    public boolean cgz = false;
    public long cgA = 0L;
    public long cgB = 0L;
    public long cgC = 0L;
    public int cgD = 0;
    public float cgE = 0.0f;
    public float cgF = 0.0f;
    public long cgG = 0L;
    public long cgH = 0L;
    public long cgI = 0L;
    public int cgJ = 0;
    public int cgK = 0;
    public long cgL = 0L;
    public boolean cgM = false;
    public UUID cgN = null;
    public int cgO = 0;
    public int cgP = 0;
    public long cgQ = 0L;
    public long cgR = 0L;
    public long cgS = 0L;
    public Vector cgT = null;
    public boolean cgU = false;
    public boolean cgV = false;
    public int cgW = 0;
    public int cgX = 0;
    public Location cgY = null;
    public Location cgZ = null;
    public int cha = 0;
    public long chb = 0L;
    public long chc = 0L;
    public long chd = 0L;

    public nN tp() {
        return this.cco;
    }

    public void a(nN nN2) {
        this.cco = nN2 == null ? nN.NORMAL : nN2;
        this.tr();
        this.wB();
    }

    private boolean tq() {
        return this.cco == nN.CPVP || this.cdx;
    }

    private void tr() {
        if (this.tq()) {
            this.caE = false;
        }
    }

    public void a(ud ud2) {
        this.cat = ud2;
        this.ccX = null;
    }

    public void onAttach() {
    }

    public void onSpawn() {
        this.ts();
        this.tv();
        this.wB();
        if (this.caL && this.cat != null && this.cat.jw() != null) {
            this.y(this.cat.jw().getLocation());
        }
    }

    public void ts() {
        long l2 = System.currentTimeMillis();
        this.cdA = 0L;
        this.cdB = false;
        this.cdC = 0L;
        this.cau = 0L;
        this.cdD = 0L;
        this.cdE = 0L;
        this.cdz = 0L;
        this.cfu = false;
        this.cev = 0L;
        this.cew = false;
        this.cfr = 0L;
        this.cfs = true;
        this.cft = 0L;
        this.cdV = false;
        this.cdW = 0L;
        this.cdX = 0L;
        this.cdY = null;
        this.ceg = false;
        this.ceh = 0L;
        this.cek = 0;
        this.cel = 0.0;
        this.cem = 0.0;
        this.cen = 0.0;
        this.ceo = 0.0;
        this.cep = 0;
        this.ceq = 0;
        this.cer = false;
        this.ces = false;
        this.cet = false;
        this.ceu = false;
        this.cei = l2;
        this.cej = false;
        this.cdP = true;
        this.cdQ = 0L;
        this.cdR = 0.0;
        this.cdS = 0.0;
        this.cdT = false;
        this.cdU = 0L;
        this.cdF = 0L;
        this.cdG = false;
        this.cdH = false;
        this.cdI = 0L;
        this.cdJ = 0L;
        this.cdK = false;
        this.cdL = 0L;
        this.cdM = 0L;
        this.cdN = 0L;
        this.cdO = false;
        this.cfd = false;
        this.cfe = null;
        this.cff = -1;
        this.cfg = 0L;
        this.cfh = false;
        this.cfi = 0L;
        this.cex = 0L;
        this.cey = false;
        this.cez = 0L;
        this.ceA = 0L;
        this.ceB = 0;
        this.ceC = 0L;
        this.ceD = 0L;
        Arrays.fill(this.ceE, 0L);
        Arrays.fill(this.ceF, 0.0);
        this.ceG = 0;
        this.wK();
        this.cfj = 0.0;
        this.cfk = 0.0;
        this.cdZ = false;
        this.cea = 0L;
        this.ceb = 0;
        this.cec = 0.0;
        this.ced = l2;
        this.cee = false;
        this.cef = 0L;
        this.cfl = 0.0;
        this.cfm = 0.0;
        this.cfn = 0;
        this.cfo = 0L;
        this.cfp = 0L;
        this.cfq = false;
        this.ceY = false;
        this.ceZ = 0L;
        this.cfa = 0L;
        this.cfb = false;
        this.cfc = false;
        this.cfv = 0L;
        this.ccN = 0L;
        this.ccP = 0L;
        ++this.ccQ;
        this.ccR = null;
        this.tB();
        if (this.ccV != null) {
            this.ccV.reset();
        }
        this.ccW = false;
        this.cfw = 0L;
        this.cfx = 0L;
        this.cfy = 0L;
        this.cfz = 0L;
        this.cfA = 0L;
        this.cfB = 0L;
        this.cfC = 0L;
        this.cfD = 0L;
        this.cfE = 0L;
        this.cfF = 0;
        this.cfG = 0;
        this.cfH = false;
        this.cfI = 0.0;
        this.cfJ = 0.0;
        this.cfK = 0L;
        this.cfL = 0L;
        this.cfM = null;
        this.cfN = 0L;
        this.cfO = 0.0f;
        this.cfP = 0.0f;
        this.cfQ = null;
        this.cfR = null;
        this.cfS = null;
        this.cfT = null;
        this.cfU = new Vector();
        this.cfV = Integer.MIN_VALUE;
        this.cfW = false;
        this.cfX = 0L;
        this.cfY = false;
        this.cfZ = 0L;
        this.cga = 0L;
        this.cgb = 0L;
        this.cgc = 0L;
        this.cgd = 0L;
        this.cge = false;
        this.cgf = false;
        this.cgg = -1;
        this.cgh = false;
        this.cgi = 0L;
        this.cgj = 0L;
        this.cgk = 0L;
        this.cgl = 0L;
        this.cgm = 0L;
        this.cgn = 0L;
        this.cgo = 0.0;
        this.cgp = 0.0;
        this.cgq = null;
        this.cgr = 0L;
        this.cgs = null;
        this.cgt = null;
        this.cgu = 0L;
        this.cgv = 0L;
        this.cgw = 0L;
        this.cgx = 0L;
        this.cgy = false;
        this.cgz = false;
        this.cgA = 0L;
        this.cgB = 0L;
        this.cgC = 0L;
        this.cgD = 0;
        this.cgE = 0.0f;
        this.cgF = 0.0f;
        this.cgG = 0L;
        this.cgH = 0L;
        this.cgI = 0L;
        this.cgJ = 0;
        this.cgK = 0;
        this.cgL = 0L;
        this.cgM = false;
        this.cgN = null;
        this.cgO = 0;
        this.cgP = 0;
        this.cgQ = 0L;
        this.cgR = 0L;
        this.cgS = 0L;
        this.cgT = null;
        this.cgU = false;
        this.cgV = false;
        this.cgW = 0;
        this.cgX = 0;
        this.cgY = null;
        this.cgZ = null;
        this.cha = 0;
        this.chb = 0L;
        this.chc = 0L;
        this.chd = 0L;
    }

    public long tt() {
        return this.ccM;
    }

    public void ad(long l2) {
        this.ccM = Math.max(0L, l2);
    }

    public boolean tu() {
        return this.ccO;
    }

    public void ax(boolean bl2) {
        this.ccO = bl2;
    }

    public void tv() {
        this.ae(0L);
    }

    public void ae(long l2) {
        long l3 = Math.max(0L, this.ccM) + Math.max(0L, l2);
        this.ccN = l3 <= 0L ? 0L : System.currentTimeMillis() + l3 * 50L;
    }

    public boolean af(long l2) {
        return this.ccN > l2;
    }

    public long ag(long l2) {
        if (!this.af(l2)) {
            return 0L;
        }
        return Math.max(0L, (this.ccN - l2 + 49L) / 50L);
    }

    public void tw() {
        this.ccN = 0L;
    }

    public void j(long l2, long l3) {
        if (l3 <= 0L) {
            return;
        }
        long l4 = l2 + l3;
        this.ccP = Math.max(this.ccP, l4);
    }

    public long k(long l2, long l3) {
        ++this.ccQ;
        this.j(l2, l3);
        return this.ccQ;
    }

    public boolean ah(long l2) {
        return l2 == this.ccQ;
    }

    public boolean ai(long l2) {
        if (this.ccP <= l2) {
            this.ccP = 0L;
            this.tB();
            return false;
        }
        return true;
    }

    public void tx() {
        this.ccP = 0L;
        ++this.ccQ;
        this.ccR = null;
        this.tB();
    }

    public void b(float f2, float f3) {
        this.ccT = f2;
        this.ccU = Math.max(-90.0f, Math.min(90.0f, f3));
        this.ccS = true;
    }

    public boolean ty() {
        return this.ccS;
    }

    public float tz() {
        return this.ccT;
    }

    public float tA() {
        return this.ccU;
    }

    private void tB() {
        this.ccS = false;
        this.ccT = 0.0f;
        this.ccU = 0.0f;
    }

    public void p(ItemStack itemStack) {
        if (this.ccR == null && itemStack != null) {
            this.ccR = itemStack.clone();
        }
    }

    public ItemStack tC() {
        return this.ccR == null ? null : this.ccR.clone();
    }

    public void tD() {
        this.ccR = null;
    }

    public void setOwner(UUID uUID) {
        this.cav = uUID;
    }

    public UUID tE() {
        return this.cav;
    }

    public Player tF() {
        if (this.cav == null) {
            return null;
        }
        Player player = Bukkit.getPlayer((UUID)this.cav);
        return player != null && Bukkit.isOwnedByCurrentRegion((Entity)player) && player.isOnline() ? player : null;
    }

    public boolean ai(Player player) {
        return player != null && this.cav != null && player.getUniqueId().equals(this.cav);
    }

    public void u(UUID uUID) {
        this.caw = uUID;
        this.cax = Long.MIN_VALUE;
        this.cay = null;
        this.caz = null;
    }

    public UUID tG() {
        return this.caw;
    }

    public boolean tH() {
        return this.caA;
    }

    public void ay(boolean bl2) {
        this.caA = bl2;
    }

    public boolean tI() {
        return this.caB;
    }

    public void az(boolean bl2) {
        this.caB = bl2;
    }

    public Player tJ() {
        Entity entity;
        Player player;
        Entity entity2;
        if (this.caw == null) {
            return null;
        }
        if (this.cat != null && (entity2 = this.cat.jw()) instanceof Player && this.caw.equals((player = (Player)entity2).getUniqueId())) {
            this.u(null);
            return null;
        }
        long l2 = System.nanoTime() / 50000000L;
        if (l2 == this.cax && this.caw.equals(this.cay)) {
            if (this.caz != null && Bukkit.isOwnedByCurrentRegion((Entity)this.caz) && this.caz.isValid() && !this.caz.isDead()) {
                return this.caz;
            }
            return null;
        }
        Player player2 = Bukkit.getPlayer((UUID)this.caw);
        if (player2 == null && (entity = Bukkit.getEntity((UUID)this.caw)) instanceof Player) {
            Player player3;
            player2 = player3 = (Player)entity;
        }
        if (player2 != null && !Bukkit.isOwnedByCurrentRegion((Entity)player2)) {
            player2 = null;
        }
        this.cax = l2;
        this.cay = this.caw;
        this.caz = player2;
        return player2;
    }

    public boolean aj(Player player) {
        return player != null && this.caw != null && player.getUniqueId().equals(this.caw);
    }

    public Player tK() {
        Player player = this.tJ();
        return player != null ? player : this.tF();
    }

    public static boolean ak(Player player) {
        return player != null && uk.ir() && uk.Oa().f((Entity)player);
    }

    public static boolean al(Player player) {
        return player != null && Bukkit.isOwnedByCurrentRegion((Entity)player) && player.isValid() && !player.isDead() && player.getGameMode() != GameMode.SPECTATOR && player.getGameMode() != GameMode.CREATIVE;
    }

    public static boolean am(Player player) {
        return nM.al(player) && (nM.ak(player) || player.isOnline());
    }

    public static boolean an(Player player) {
        return nM.am(player) && !nM.ak(player);
    }

    public static boolean ao(Player player) {
        return nM.al(player) && nM.ak(player);
    }

    public boolean tL() {
        return this.caC;
    }

    public void ba(boolean bl2) {
        this.caC = bl2;
    }

    public UUID tM() {
        return this.caD;
    }

    public void v(UUID uUID) {
        this.caD = uUID;
    }

    public boolean ap(Player player) {
        return player != null && this.caD != null && this.caD.equals(player.getUniqueId());
    }

    public boolean tN() {
        return this.tq() ? false : this.caE;
    }

    public void bb(boolean bl2) {
        this.caE = this.tq() ? false : bl2;
    }

    public boolean tO() {
        return this.caF;
    }

    public void bc(boolean bl2) {
        this.caF = bl2;
        if (bl2) {
            this.cdx = false;
        }
        this.wB();
    }

    public ItemStack[] tP() {
        return this.ccv;
    }

    public void b(ItemStack[] itemStackArray) {
        this.ccv = itemStackArray;
    }

    public ItemStack[] tQ() {
        return this.ccw;
    }

    public void c(ItemStack[] itemStackArray) {
        this.ccw = itemStackArray;
    }

    public ItemStack tR() {
        return this.ccx;
    }

    public void q(ItemStack itemStack) {
        this.ccx = itemStack;
    }

    public boolean tS() {
        return this.ccv != null;
    }

    public void tT() {
        this.ccv = null;
        this.ccw = null;
        this.ccx = null;
    }

    public boolean tU() {
        return this.ccy;
    }

    public void tV() {
        this.ccy = true;
    }

    public void tW() {
        this.ccy = false;
    }

    public boolean tX() {
        return this.caG;
    }

    public void bd(boolean bl2) {
        this.caG = bl2;
    }

    public boolean tY() {
        return this.caH;
    }

    public void be(boolean bl2) {
        this.caH = bl2;
    }

    public boolean tZ() {
        return this.caI;
    }

    public void bf(boolean bl2) {
        this.caI = bl2;
    }

    public boolean ua() {
        return this.caJ;
    }

    public void bg(boolean bl2) {
        this.caJ = bl2;
    }

    public boolean ub() {
        return this.caK;
    }

    public void bh(boolean bl2) {
        this.caK = bl2;
    }

    public boolean uc() {
        return this.caL;
    }

    public void bi(boolean bl2) {
        this.caL = bl2;
        if (!bl2) {
            this.wW();
        }
    }

    public boolean ud() {
        return this.caM;
    }

    public void bj(boolean bl2) {
        this.caM = bl2;
    }

    public boolean ue() {
        return this.caN;
    }

    public void bk(boolean bl2) {
        this.caN = bl2;
    }

    public boolean uf() {
        return this.caO;
    }

    public void bl(boolean bl2) {
        this.caO = bl2;
    }

    public long ug() {
        return this.caP;
    }

    public void aj(long l2) {
        this.caP = Math.max(0L, l2);
    }

    public long uh() {
        return this.caQ;
    }

    public void ak(long l2) {
        this.caQ = Math.max(0L, l2);
    }

    public boolean ui() {
        return this.caR;
    }

    public void bm(boolean bl2) {
        this.caR = bl2;
    }

    public boolean uj() {
        return this.caS;
    }

    public void bn(boolean bl2) {
        this.caS = bl2;
    }

    public boolean uk() {
        return this.caT;
    }

    public void bo(boolean bl2) {
        this.caT = bl2;
    }

    public boolean ul() {
        return this.caU;
    }

    public void bp(boolean bl2) {
        this.caU = bl2;
    }

    public void j(Material material) {
        if (material == null) {
            return;
        }
        String string = material.name();
        if (string.endsWith("_HELMET")) {
            this.ccY = true;
        } else if (string.endsWith("_CHESTPLATE")) {
            this.ccZ = true;
        } else if (string.endsWith("_LEGGINGS")) {
            this.cda = true;
        } else if (string.endsWith("_BOOTS")) {
            this.cdb = true;
        }
    }

    public boolean um() {
        return this.ccY;
    }

    public boolean un() {
        return this.ccZ;
    }

    public boolean uo() {
        return this.cda;
    }

    public boolean uq() {
        return this.cdb;
    }

    public void ur() {
        this.ccY = false;
        this.ccZ = false;
        this.cda = false;
        this.cdb = false;
    }

    public boolean us() {
        return this.cco == nN.MACE;
    }

    public boolean ut() {
        return this.cco == nN.CART;
    }

    public boolean uu() {
        return this.cco == nN.UHC;
    }

    public boolean uv() {
        return this.caV;
    }

    public void bq(boolean bl2) {
        this.caV = bl2;
        this.wB();
    }

    public boolean uw() {
        return this.caW;
    }

    public void br(boolean bl2) {
        this.caW = bl2;
    }

    public int ux() {
        return this.caX;
    }

    public void aO(int n2) {
        this.caX = nM.bW(n2);
        this.uD();
    }

    public int uy() {
        return this.caY;
    }

    public void aP(int n2) {
        this.caY = Math.max(0, Math.min(3, n2));
    }

    public int uz() {
        return this.caZ;
    }

    public void aQ(int n2) {
        this.caZ = nM.bX(n2);
    }

    public int uA() {
        return this.cba;
    }

    public void aR(int n2) {
        this.cba = nM.bX(n2);
    }

    public int uB() {
        return this.cbb;
    }

    public void aS(int n2) {
        this.cbb = nM.bX(n2);
    }

    public int uC() {
        return this.cbc;
    }

    public void aT(int n2) {
        this.cbc = nM.bX(n2);
    }

    public void uD() {
        this.caZ = nM.bY(this.caX);
        this.cba = nM.bZ(this.caX);
        this.cbb = nM.ca(this.caX);
        this.cbc = nM.cb(this.caX);
    }

    public boolean uE() {
        return this.cbd;
    }

    public void bs(boolean bl2) {
        this.cbd = bl2;
    }

    public boolean uF() {
        return this.cbe;
    }

    public void bt(boolean bl2) {
        this.cbe = bl2;
    }

    public boolean uG() {
        return this.cbf;
    }

    public void bu(boolean bl2) {
        this.cbf = bl2;
    }

    public boolean uH() {
        return this.cbg;
    }

    public void bv(boolean bl2) {
        this.cbg = bl2;
    }

    public boolean uI() {
        return this.cbh;
    }

    public void bw(boolean bl2) {
        this.cbh = bl2;
    }

    public boolean uJ() {
        return this.cbi;
    }

    public void bx(boolean bl2) {
        this.cbi = bl2;
        this.wB();
    }

    public boolean uK() {
        return this.cbj;
    }

    public void by(boolean bl2) {
        this.cbj = bl2;
    }

    public boolean uL() {
        return this.cbk;
    }

    public void bz(boolean bl2) {
        this.cbk = bl2;
    }

    public boolean uM() {
        return this.cbl;
    }

    public void c0(boolean bl2) {
        this.cbl = bl2;
    }

    public boolean uN() {
        return this.cbm;
    }

    public void c1(boolean bl2) {
        this.cbm = bl2;
    }

    public int uO() {
        return this.cbn;
    }

    public void aU(int n2) {
        this.cbn = Math.max(0, Math.min(100, n2));
    }

    public void uP() {
        this.d0(false);
    }

    public void d0(boolean bl2) {
        int[] nArray = new int[]{0, 5, 10, 15, 25, 40, 60, 100};
        if (bl2) {
            for (int i2 = nArray.length - 1; i2 >= 0; --i2) {
                if (this.cbn <= nArray[i2]) continue;
                this.cbn = nArray[i2];
                return;
            }
            this.cbn = nArray[nArray.length - 1];
            return;
        }
        for (int n2 : nArray) {
            if (this.cbn >= n2) continue;
            this.cbn = n2;
            return;
        }
        this.cbn = nArray[0];
    }

    public boolean uQ() {
        return this.cbo;
    }

    public void d1(boolean bl2) {
        this.cbo = bl2;
        this.wB();
    }

    public int uR() {
        return this.cbp;
    }

    public void aV(int n2) {
        this.cbp = nM.bV(n2);
        this.uV();
    }

    public int uS() {
        return this.cbq;
    }

    public void aW(int n2) {
        this.cbq = Math.max(0, Math.min(3, n2));
    }

    public int uT() {
        return this.cbr;
    }

    public void aX(int n2) {
        this.cbr = nM.bX(n2);
    }

    public int uU() {
        return this.cbs;
    }

    public void aY(int n2) {
        this.cbs = nM.bX(n2);
    }

    public void uV() {
        this.cbr = nM.bJ(this.cbp);
        this.cbs = nM.bK(this.cbp);
    }

    public boolean uW() {
        return this.cbt;
    }

    public void e0(boolean bl2) {
        this.cbt = bl2;
    }

    public boolean uX() {
        return this.cbu;
    }

    public void e1(boolean bl2) {
        this.cbu = bl2;
        if (!bl2) {
            this.cbD = false;
        }
    }

    public boolean uY() {
        return this.cbv;
    }

    public void f0(boolean bl2) {
        this.cbv = bl2;
        this.wB();
    }

    public boolean uZ() {
        return this.cbw;
    }

    public void f1(boolean bl2) {
        this.cbw = bl2;
    }

    public boolean va() {
        return this.cbx;
    }

    public void g0(boolean bl2) {
        this.cbx = bl2;
    }

    public boolean vb() {
        return this.cby;
    }

    public void g1(boolean bl2) {
        this.cby = bl2;
    }

    public boolean vc() {
        return this.cbz;
    }

    public void h0(boolean bl2) {
        this.cbz = bl2;
    }

    public boolean vd() {
        return this.cbA;
    }

    public void h1(boolean bl2) {
        this.cbA = bl2;
    }

    public boolean ve() {
        return this.cbB;
    }

    public void i0(boolean bl2) {
        this.cbB = bl2;
    }

    public boolean vf() {
        return this.cbC;
    }

    public void i1(boolean bl2) {
        this.cbC = bl2;
    }

    public boolean vg() {
        return this.cbD;
    }

    public void j0(boolean bl2) {
        this.cbD = bl2;
        if (bl2) {
            this.cbu = true;
        }
    }

    public boolean vh() {
        return this.cbE;
    }

    public void j1(boolean bl2) {
        this.cbE = bl2;
    }

    public boolean vi() {
        return this.cbF;
    }

    public void k0(boolean bl2) {
        this.cbF = bl2;
    }

    public boolean vj() {
        return this.cbt;
    }

    public void k1(boolean bl2) {
        this.cbt = bl2;
    }

    public int vk() {
        return this.cbG;
    }

    public void aZ(int n2) {
        this.cbG = nM.bX(n2);
    }

    public int vl() {
        return this.cbH;
    }

    public void bA(int n2) {
        this.cbH = nM.bX(n2);
    }

    public int vm() {
        return this.cbI;
    }

    public void bB(int n2) {
        this.cbI = nM.bX(n2);
    }

    public int vn() {
        return this.cbJ;
    }

    public void bC(int n2) {
        this.cbJ = nM.bX(n2);
    }

    public int vo() {
        return this.cbK;
    }

    public void bD(int n2) {
        this.cbK = nM.bX(n2);
    }

    public int vp() {
        return this.cbL;
    }

    public void bE(int n2) {
        this.cbL = nM.bX(n2);
    }

    public int vq() {
        return this.cbM;
    }

    public void bF(int n2) {
        this.cbM = nM.bX(n2);
    }

    public int vr() {
        return this.cbN;
    }

    public void bG(int n2) {
        this.cbN = nM.bX(n2);
    }

    public int vs() {
        return this.cbO;
    }

    public void bH(int n2) {
        this.cbO = nM.bX(n2);
    }

    public boolean vt() {
        return this.cbP;
    }

    public boolean vu() {
        return this.cbP && !this.ccy;
    }

    public void l0(boolean bl2) {
        this.cbP = bl2;
    }

    public boolean vv() {
        return this.cbQ;
    }

    public void l1(boolean bl2) {
        this.cbQ = bl2;
    }

    public int vw() {
        return this.cbR;
    }

    public void bI(int n2) {
        this.cbR = nM.bX(n2);
    }

    public void vx() {
        this.cbp = 3;
        this.cbq = 2;
        this.uV();
        this.cbt = true;
        this.cbu = true;
        this.cbv = true;
        this.cbw = true;
        this.cbx = true;
        this.cby = true;
        this.cbz = true;
        this.cbA = true;
        this.cbB = true;
        this.cbC = true;
        this.cbD = true;
        this.cbE = true;
        this.cbF = true;
        this.cbG = 55;
        this.cbH = 62;
        this.cbI = 82;
        this.cbJ = 45;
        this.cbK = 30;
        this.cbL = 45;
        this.cbM = 35;
        this.cbN = 40;
        this.cbO = 94;
        this.cbP = true;
        this.cbQ = true;
        this.cbR = 80;
    }

    public static int bJ(int n2) {
        return switch (nM.bV(n2)) {
            case 0 -> 72;
            case 1 -> 84;
            case 2 -> 92;
            default -> 98;
        };
    }

    public static int bK(int n2) {
        return switch (nM.bV(n2)) {
            case 0 -> 65;
            case 1 -> 80;
            case 2 -> 90;
            default -> 97;
        };
    }

    public boolean vy() {
        return this.cbS;
    }

    public void m0(boolean bl2) {
        this.cbS = bl2;
    }

    public int vz() {
        return this.cbT;
    }

    public void bL(int n2) {
        this.cbT = nM.bV(n2);
        this.vC();
    }

    public int vA() {
        return this.cbU;
    }

    public void bM(int n2) {
        this.cbU = Math.max(0, Math.min(3, n2));
    }

    public int vB() {
        return this.cbV;
    }

    public void bN(int n2) {
        this.cbV = nM.bX(n2);
    }

    public void vC() {
        this.cbV = nM.bT(this.cbT);
        this.cch = nM.bU(this.cbT);
    }

    public boolean vD() {
        return this.cbW;
    }

    public void m1(boolean bl2) {
        this.cbW = bl2;
    }

    public boolean vE() {
        return this.cbX;
    }

    public void n0(boolean bl2) {
        this.cbX = bl2;
    }

    public boolean vF() {
        return this.cbY;
    }

    public void n1(boolean bl2) {
        this.cbY = bl2;
    }

    public boolean vG() {
        return this.cbZ;
    }

    public void o0(boolean bl2) {
        this.cbZ = bl2;
    }

    public boolean vH() {
        return this.cca;
    }

    public void o1(boolean bl2) {
        this.cca = bl2;
    }

    public boolean vI() {
        return this.ccb;
    }

    public void p0(boolean bl2) {
        this.ccb = bl2;
    }

    public boolean vJ() {
        return this.ccc;
    }

    public void p1(boolean bl2) {
        this.ccc = bl2;
        if (!bl2) {
            this.ccd = false;
        }
    }

    public boolean vK() {
        return this.ccd;
    }

    public void q0(boolean bl2) {
        this.ccd = bl2;
        if (bl2) {
            this.ccc = true;
        }
    }

    public int vL() {
        return this.cce;
    }

    public void bO(int n2) {
        this.cce = nM.bX(n2);
    }

    public int vM() {
        return this.ccf;
    }

    public void bP(int n2) {
        this.ccf = nM.bX(n2);
    }

    public int vN() {
        return this.ccg;
    }

    public void bQ(int n2) {
        this.ccg = 0;
    }

    public int vO() {
        return this.cch;
    }

    public void bR(int n2) {
        this.cch = nM.bX(n2);
    }

    public int vP() {
        return this.cci;
    }

    public void bS(int n2) {
        this.cci = nM.bX(n2);
    }

    public boolean vQ() {
        return this.ccj;
    }

    public void q1(boolean bl2) {
        this.ccj = bl2;
    }

    public boolean vR() {
        return this.cck;
    }

    public void r0(boolean bl2) {
        this.cck = bl2;
        if (this.uu()) {
            this.bg(bl2);
        }
    }

    public boolean vS() {
        return this.ccl;
    }

    public void r1(boolean bl2) {
        this.ccl = bl2;
    }

    public boolean vT() {
        return this.ccm;
    }

    public void s0(boolean bl2) {
        this.ccm = bl2;
    }

    public void vU() {
        this.cbT = 3;
        this.cbU = 2;
        this.vC();
        this.cbW = true;
        this.cbX = true;
        this.cbY = true;
        this.cbZ = true;
        this.cca = true;
        this.ccb = true;
        this.ccc = true;
        this.ccd = true;
        this.cce = 85;
        this.ccf = 90;
        this.ccg = 0;
        this.cci = 60;
        this.ccj = true;
        this.cck = true;
        this.ccl = true;
        this.ccm = true;
        if (this.uu()) {
            this.bg(true);
        }
    }

    public static int bT(int n2) {
        return switch (nM.bV(n2)) {
            case 0 -> 55;
            case 1 -> 70;
            case 2 -> 85;
            default -> 95;
        };
    }

    public static int bU(int n2) {
        return switch (nM.bV(n2)) {
            case 0 -> 60;
            case 1 -> 75;
            case 2 -> 87;
            default -> 94;
        };
    }

    private static int bV(int n2) {
        return Math.max(0, Math.min(3, n2));
    }

    public void vV() {
        this.caX = 2;
        this.caY = 2;
        this.uD();
        this.cbd = true;
        this.cbe = true;
        this.cbf = true;
        this.cbg = true;
        this.cbh = true;
        this.cbi = true;
        this.cbj = true;
        this.cbk = true;
        this.cbl = true;
        this.cbm = false;
        this.cbn = 15;
        this.caW = false;
    }

    private static int bW(int n2) {
        return Math.max(0, Math.min(3, n2));
    }

    private static int bX(int n2) {
        return Math.max(0, Math.min(100, n2));
    }

    public static int bY(int n2) {
        return switch (nM.bW(n2)) {
            case 0 -> 70;
            case 1 -> 82;
            case 2 -> 94;
            default -> 99;
        };
    }

    public static int bZ(int n2) {
        return switch (nM.bW(n2)) {
            case 0 -> 35;
            case 1 -> 65;
            case 2 -> 88;
            default -> 98;
        };
    }

    public static int ca(int n2) {
        return switch (nM.bW(n2)) {
            case 0 -> 65;
            case 1 -> 80;
            case 2 -> 94;
            default -> 99;
        };
    }

    public static int cb(int n2) {
        return switch (nM.bW(n2)) {
            case 0 -> 60;
            case 1 -> 78;
            case 2 -> 95;
            default -> 99;
        };
    }

    public void a(long l2, boolean bl2) {
        this.cdO = bl2;
        this.cdN = this.caO ? l2 + this.caP : 0L;
    }

    public boolean al(long l2) {
        return this.cdN > 0L && l2 >= this.cdN;
    }

    public void vW() {
        this.cdN = 0L;
        this.cdO = false;
    }

    public boolean vX() {
        return this.ccn;
    }

    public void s1(boolean bl2) {
        this.ccn = bl2;
    }

    public String vY() {
        return this.ccz;
    }

    public void bO(String string) {
        String string2;
        this.ccz = string2 = this.t(string, "netherite");
        this.ccA = string2;
        this.ccB = string2;
        this.ccC = string2;
    }

    public String vZ() {
        return this.ccA;
    }

    public void bP(String string) {
        this.ccA = this.t(string, this.ccA);
        this.xb();
    }

    public String wa() {
        return this.ccB;
    }

    public void bQ(String string) {
        this.ccB = this.t(string, this.ccB);
        this.xb();
    }

    public String wb() {
        return this.ccD;
    }

    public void bR(String string) {
        this.ccD = string;
    }

    public String wc() {
        return this.ccE;
    }

    public void bS(String string) {
        this.ccE = string;
    }

    public String wd() {
        return this.ccF;
    }

    public void bT(String string) {
        this.ccF = string;
    }

    public String we() {
        return this.ccG;
    }

    public void bU(String string) {
        this.ccG = string;
    }

    public String wf() {
        return this.ccH;
    }

    public void bV(String string) {
        this.ccH = this.t(string, this.ccH);
    }

    public String wg() {
        return this.ccC;
    }

    public void bW(String string) {
        this.ccC = this.t(string, this.ccC);
        this.xb();
    }

    public String wh() {
        return this.ccI;
    }

    public void bX(String string) {
        this.ccI = string;
    }

    public String wi() {
        return this.ccJ;
    }

    public void bY(String string) {
        this.ccJ = string;
    }

    public int wj() {
        return this.ccK;
    }

    public void cc(int n2) {
        this.ccK = Math.max(0, n2);
    }

    public void wk() {
        if (this.ccK > 0) {
            --this.ccK;
        }
    }

    public ItemStack wl() {
        return this.ccL;
    }

    public void r(ItemStack itemStack) {
        this.ccL = itemStack != null ? itemStack.clone() : null;
    }

    public String wm() {
        return this.cdc;
    }

    public void bZ(String string) {
        this.cdc = this.ci(string);
    }

    public String wn() {
        return this.cdd;
    }

    public void ca(String string) {
        this.cdd = this.ci(string);
    }

    public String wo() {
        return this.cde;
    }

    public void cb(String string) {
        this.cde = this.ci(string);
    }

    public String wp() {
        return this.cdf;
    }

    public void cc(String string) {
        this.cdf = this.ci(string);
    }

    public String wq() {
        return this.cdg;
    }

    public void cd(String string) {
        this.cdg = this.ci(string);
    }

    public String wr() {
        return this.cdh;
    }

    public void ce(String string) {
        this.cdh = this.ci(string);
    }

    public String ws() {
        return this.cdi;
    }

    public void cf(String string) {
        this.cdi = this.ci(string);
    }

    public String wt() {
        return this.cdj;
    }

    public void cg(String string) {
        this.cdj = this.ci(string);
    }

    public boolean wu() {
        return this.cdk;
    }

    public void t0(boolean bl2) {
        this.cdk = bl2;
    }

    public boolean wv() {
        return this.cdl;
    }

    public void t1(boolean bl2) {
        this.cdl = bl2;
    }

    public boolean ww() {
        return this.cdm;
    }

    public void u0(boolean bl2) {
        this.cdm = bl2;
    }

    public boolean wx() {
        return this.cdn;
    }

    public void u1(boolean bl2) {
        this.cdn = bl2;
    }

    public boolean wy() {
        return this.cdo;
    }

    public void v0(boolean bl2) {
        this.cdo = bl2;
    }

    public boolean wz() {
        return this.cdp;
    }

    public void v1(boolean bl2) {
        this.cdp = bl2;
    }

    public boolean wA() {
        return this.cdq;
    }

    public void w0(boolean bl2) {
        this.cdq = bl2;
        this.wB();
    }

    public void wB() {
        Entity entity;
        boolean bl2;
        boolean bl3;
        if (this.cat == null) {
            return;
        }
        boolean bl4 = nM.a(this.cco, bl3, switch (this.cco.ordinal()) {
            case 0 -> {
                bl3 = this.caF;
                yield this.cdq;
            }
            case 1 -> {
                bl3 = this.cdx;
                yield this.cdy != null && this.cdy.Hz();
            }
            case 2 -> {
                bl3 = this.caV;
                yield this.cbi;
            }
            case 3 -> {
                bl3 = this.cbo;
                yield this.cbv;
            }
            default -> {
                bl3 = false;
                yield false;
            }
        });
        boolean bl5 = bl2 = this.ccX == null || this.ccX != bl4;
        if (bl2) {
            this.cat.NW().set((Object)ue.PLAYER_FOOD_TICK, bl4);
            this.ccX = bl4;
        }
        if ((entity = this.cat.jw()) instanceof Player) {
            Player player = (Player)entity;
            if (!bl4) {
                pZ.by(player);
            } else if (bl2) {
                pZ.bx(player);
            }
        }
    }

    static boolean a(nN nN2, boolean bl2, boolean bl3) {
        return switch (nN2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0, 1, 2, 3 -> {
                if (bl2 && bl3) {
                    yield true;
                }
                yield false;
            }
            case 4, 5 -> false;
        };
    }

    public double wC() {
        return this.cdr;
    }

    public void t(double d2) {
        this.cdr = Math.max(1.0, Math.min(10.0, (double)Math.round(d2 * 2.0) / 2.0));
    }

    public int wD() {
        return this.cds;
    }

    public void cd(int n2) {
        this.cds = Math.max(0, Math.min(3, n2));
    }

    public boolean wE() {
        return this.cds >= 1;
    }

    public boolean wF() {
        return this.cds >= 2;
    }

    public boolean wG() {
        return this.cds >= 3;
    }

    public void w1(boolean bl2) {
        this.cd(bl2 ? Math.max(1, this.cds) : 0);
    }

    public void x0(boolean bl2) {
        this.cd(bl2 ? Math.max(2, this.cds) : Math.min(1, this.cds));
    }

    public void x1(boolean bl2) {
        this.cd(bl2 ? 3 : Math.min(2, this.cds));
    }

    public boolean wH() {
        return this.ceH != 0;
    }

    public qo wI() {
        if (this.ccV == null) {
            this.ccV = new qo();
        }
        return this.ccV;
    }

    public boolean wJ() {
        return this.ccW;
    }

    public void y0(boolean bl2) {
        this.ccW = bl2;
    }

    public void wK() {
        this.ceH = 0;
        this.ceI = 0L;
        this.ceJ = 0L;
        this.ceK = 0L;
        this.ceL = 0L;
        this.ceM = 0L;
        this.ceN = false;
        this.ceO = 0;
        this.ceP = 0L;
        this.ceQ = 0L;
        this.ceR = 0;
        this.ceS = 0.0;
        this.ceT = 0;
        this.ceU = 0;
        this.ceV = 0;
        this.ceW = -1;
        this.ceX = null;
    }

    public int wL() {
        return this.cdt;
    }

    public void ce(int n2) {
        this.cdt = n2;
    }

    public int wM() {
        return this.cdu;
    }

    public void cf(int n2) {
        this.cdu = n2;
    }

    public int wN() {
        return this.cdv;
    }

    public void cg(int n2) {
        this.cdv = n2;
    }

    public int wO() {
        return this.cdw;
    }

    public void ch(int n2) {
        this.cdw = n2;
    }

    public boolean wP() {
        return this.cdx;
    }

    public void y1(boolean bl2) {
        this.cdx = bl2;
        this.tr();
        if (bl2) {
            this.caF = false;
            this.caE = false;
            this.caG = false;
            this.caH = false;
            if (this.cdy == null) {
                this.wR();
            }
        }
        this.wB();
    }

    public qQ wQ() {
        if (this.cdy == null) {
            this.wR();
        }
        return this.cdy;
    }

    private void wR() {
        qR qR2;
        this.cdy = new qQ();
        PracticeBotPlugin practiceBotPlugin = PracticeBotPlugin.Ay();
        if (practiceBotPlugin != null && practiceBotPlugin.Bs() != null && (qR2 = practiceBotPlugin.Bs().xj()) != null) {
            this.cdy.a(qR2);
        }
    }

    public void a(PracticeBotPlugin practiceBotPlugin) {
        this.wR();
    }

    public void a(qQ qQ2) {
        this.cdy = qQ2;
    }

    public boolean am(long l2) {
        return l2 < this.cdz;
    }

    public boolean an(long l2) {
        if (l2 >= this.cev) {
            this.cew = false;
        }
        return this.cew;
    }

    public void ao(long l2) {
        this.cev = Math.max(this.cev, System.currentTimeMillis() + Math.max(0L, l2));
        this.cew = true;
    }

    public void ap(long l2) {
        this.l(l2, 500L);
    }

    public void l(long l2, long l3) {
        this.cee = true;
        this.cef = l2;
        this.cew = true;
        this.cev = l2 + Math.max(0L, l3);
    }

    public boolean aq(long l2) {
        return this.cee && l2 - this.cef < 600L;
    }

    public long wS() {
        ++this.cdC;
        this.cdB = true;
        return this.cdC;
    }

    public boolean ar(long l2) {
        return this.cdB && this.cdC == l2;
    }

    public void as(long l2) {
        if (this.cdC == l2) {
            this.cdB = false;
        }
    }

    public void wT() {
        this.cdB = false;
        ++this.cdC;
    }

    public void m(long l2, long l3) {
        this.cdM = Math.max(this.cdM, l2 + Math.max(0L, l3));
    }

    public boolean at(long l2) {
        return l2 < this.cdM;
    }

    public void a(long l2, double d2) {
        this.ceg = true;
        this.ceh = l2;
        this.cek = 0;
        this.cel = d2;
        this.cem = d2;
        this.cen = 0.0;
        this.ceo = d2;
        this.cep = 0;
        this.ceq = 0;
        this.cer = false;
        this.ces = false;
        this.cet = false;
        this.ceu = false;
    }

    public void z0(boolean bl2) {
        this.ceg = false;
        this.ceh = 0L;
        this.cek = 0;
        this.cel = 0.0;
        this.cem = 0.0;
        this.cen = 0.0;
        this.ceo = 0.0;
        this.cep = 0;
        this.ceq = 0;
        this.cer = false;
        this.ces = false;
        this.cet = bl2;
        this.ceu = false;
    }

    public void wU() {
        this.cet = false;
        this.ceu = false;
    }

    public void y(Location location) {
        if (location == null || location.getWorld() == null) {
            return;
        }
        this.ccp = location.getWorld().getName();
        this.ccq = location.getX();
        this.ccr = location.getY();
        this.ccs = location.getZ();
        this.cct = location.getYaw();
        this.ccu = location.getPitch();
    }

    public void z(Location location) {
        if (!this.caL) {
            return;
        }
        if (this.wV() == null) {
            this.y(location);
        }
    }

    public Location wV() {
        if (this.ccp == null || this.ccp.isBlank()) {
            return null;
        }
        World world = Bukkit.getWorld((String)this.ccp);
        if (world == null) {
            return null;
        }
        return new Location(world, this.ccq, this.ccr, this.ccs, this.cct, this.ccu);
    }

    public void wW() {
        this.ccp = null;
        this.ccq = 0.0;
        this.ccr = 0.0;
        this.ccs = 0.0;
        this.cct = 0.0f;
        this.ccu = 0.0f;
    }

    public void wX() {
        this.cee = false;
        this.cdZ = false;
        this.cew = false;
        this.cev = 0L;
    }

    public boolean au(long l2) {
        return this.cey && l2 < this.cez;
    }

    public void av(long l2) {
        long l3 = System.currentTimeMillis();
        if (l3 - this.ceA < 1500L) {
            return;
        }
        this.cey = true;
        this.cez = l3 + l2;
        this.ceA = l3;
    }

    public void wY() {
        this.cey = false;
    }

    public void aw(long l2) {
        this.b(l2, 0.0);
    }

    public void b(long l2, double d2) {
        this.ceB = l2 - this.ceC < 800L ? ++this.ceB : 1;
        this.ceC = l2;
        this.ceE[this.ceG] = l2;
        this.ceF[this.ceG] = Math.max(0.0, d2);
        this.ceG = (this.ceG + 1) % this.ceE.length;
    }

    public void ax(long l2) {
        this.ceD = l2;
    }

    public int n(long l2, long l3) {
        int n2 = 0;
        for (long l4 : this.ceE) {
            if (l4 <= 0L || l2 - l4 > l3) continue;
            ++n2;
        }
        return n2;
    }

    public double o(long l2, long l3) {
        double d2 = 0.0;
        for (int i2 = 0; i2 < this.ceE.length; ++i2) {
            long l4 = this.ceE[i2];
            if (l4 <= 0L || l2 - l4 > l3) continue;
            d2 += this.ceF[i2];
        }
        return d2;
    }

    public double wZ() {
        return switch (this.cdv) {
            case 0 -> 0.25;
            case 1 -> 0.5;
            case 2 -> 0.75;
            default -> 1.0;
        };
    }

    public long xa() {
        return switch (this.cdw) {
            case 0 -> 350L;
            case 1 -> 120L;
            default -> 0L;
        };
    }

    public String ch(String string) {
        if (string == null) {
            return "Protection IV";
        }
        return switch (string) {
            case "blast_protection" -> "Blast Protection IV";
            case "fire_protection" -> "Fire Protection IV";
            case "projectile_protection" -> "Projectile Protection IV";
            case "none" -> "No Enchant";
            default -> "Protection IV";
        };
    }

    private String ci(String string) {
        return string == null ? "" : string.trim().toLowerCase();
    }

    private String t(String string, String string2) {
        if (string == null || string.isBlank()) {
            return string2 == null || string2.isBlank() ? "netherite" : string2.trim().toLowerCase(Locale.ROOT);
        }
        return string.trim().toLowerCase(Locale.ROOT);
    }

    private void xb() {
        this.ccz = this.t(this.ccB, this.ccz);
    }

    public void a(uq uq2) {
        Object object;
        String string;
        String string2 = uq2.getString("owner");
        if (string2 != null && !string2.isEmpty()) {
            try {
                this.cav = UUID.fromString(string2);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.cav = null;
            }
        }
        if ((string = uq2.getString("boundTarget")) != null && !string.isEmpty()) {
            try {
                this.caw = UUID.fromString(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.caw = null;
            }
        } else {
            this.caw = null;
        }
        this.caA = uq2.getBoolean("autoTargetingEnabled", this.caA);
        this.caB = uq2.getBoolean("autoTargetBotsOnly", this.caB);
        String string3 = uq2.getString("botType", "NORMAL");
        try {
            this.cco = nN.valueOf(string3);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.cco = nN.NORMAL;
        }
        this.caE = uq2.getBoolean("lookAtOwner", this.caE);
        this.caF = uq2.getBoolean("pvpEnabled", this.caF);
        this.caG = uq2.getBoolean("followOwner", this.caG);
        this.caH = uq2.getBoolean("randomWalk", this.caH);
        this.caI = uq2.getBoolean("holdShield", this.caI);
        this.caJ = uq2.getBoolean("useShield", this.caJ);
        this.caK = uq2.getBoolean("resistance", this.caK);
        this.caL = uq2.getBoolean("frozen", this.caL);
        this.caN = uq2.getBoolean("shieldInMainHand", this.caN);
        this.caO = uq2.getBoolean("shieldDurabilityAutoResetEnabled", this.caO);
        this.caP = Math.max(0L, uq2.getLong("shieldDurabilityAutoResetDelayMillis", this.caP));
        this.caQ = Math.max(0L, uq2.getLong("shieldAxeStunMillis", this.caQ));
        this.caR = uq2.getBoolean("shieldUnbreakingThree", this.caR);
        this.caS = uq2.getBoolean("shieldUnbreakable", this.caS);
        this.caT = uq2.getBoolean("armorBreakable", this.caT);
        this.caU = uq2.getBoolean("armorUnbreakingThree", this.cco != nN.MACE);
        this.caV = uq2.getBoolean("maceEnabled", this.caV);
        this.caW = uq2.getBoolean("maceElytraUnbreakingThree", this.caW);
        this.caX = nM.bW(uq2.getInt("maceSkillLevel", this.caX));
        this.caY = Math.max(0, Math.min(3, uq2.getInt("maceAggression", this.caY)));
        this.caZ = nM.bX(uq2.getInt("maceAimSuccessChancePercent", nM.bY(this.caX)));
        this.cba = nM.bX(uq2.getInt("maceStunSlamSuccessChancePercent", nM.bZ(this.caX)));
        this.cbb = nM.bX(uq2.getInt("maceBreachSwapSuccessChancePercent", nM.ca(this.caX)));
        this.cbc = nM.bX(uq2.getInt("macePearlWindSuccessChancePercent", nM.cb(this.caX)));
        this.cbd = uq2.getBoolean("maceUseGroundPop", this.cbd);
        this.cbe = uq2.getBoolean("maceUsePearls", this.cbe);
        this.cbf = uq2.getBoolean("maceUseElytra", this.cbf);
        this.cbg = uq2.getBoolean("maceUseShieldDefense", this.cbg);
        this.cbh = uq2.getBoolean("maceUseCounterSlam", this.cbh);
        this.cbi = uq2.getBoolean("maceUseGapples", this.cbi);
        this.cbj = uq2.getBoolean("maceUsePotions", this.cbj);
        this.cbk = uq2.getBoolean("maceUseAxeDisable", this.cbk);
        this.cbl = uq2.getBoolean("maceUseBreachSwap", this.cbl);
        this.cbm = uq2.getBoolean("maceUseWindBurstChain", this.cbm);
        this.cbn = Math.max(0, Math.min(100, uq2.getInt("maceAerialLandingChancePercent", this.cbn)));
        this.cbo = uq2.getBoolean("cartEnabled", this.cbo);
        this.cbp = nM.bV(uq2.getInt("cartSkillLevel", this.cbp));
        this.cbq = Math.max(0, Math.min(3, uq2.getInt("cartAggression", this.cbq)));
        this.cbr = nM.bX(uq2.getInt("cartPlaceSuccessChancePercent", nM.bJ(this.cbp)));
        this.cbs = nM.bX(uq2.getInt("cartIgniteTimingSuccessChancePercent", nM.bK(this.cbp)));
        this.cbt = uq2.getBoolean("cartUseStacking", this.cbt);
        this.cbu = uq2.getBoolean("cartUsePearls", this.cbu);
        this.cbv = uq2.getBoolean("cartUseGapples", this.cbv);
        this.cbw = uq2.getBoolean("cartUseMeleePressure", this.cbw);
        this.cbx = uq2.getBoolean("cartUseObsidianPlatform", this.cbx);
        this.cby = uq2.getBoolean("cartAvoidEnemyCarts", this.cby);
        this.cbz = uq2.getBoolean("cartUsePreCart", this.cbz);
        this.cbA = uq2.getBoolean("cartUsePreRail", this.cbA);
        this.cbB = uq2.getBoolean("cartUseInstaCart", this.cbB);
        this.cbC = uq2.getBoolean("cartUseCrossbow", this.cbC);
        this.cbD = this.cbu && uq2.getBoolean("cartUsePearlCart", this.cbu);
        this.cbE = uq2.getBoolean("cartUseBlockCart", this.cbE);
        this.cbF = uq2.getBoolean("cartUseLedgeCart", this.cbF);
        this.cbG = nM.bX(uq2.getInt("cartPreCartFrequencyPercent", this.cbG));
        this.cbH = nM.bX(uq2.getInt("cartPreRailFrequencyPercent", this.cbH));
        this.cbI = nM.bX(uq2.getInt("cartInstaCartFrequencyPercent", this.cbI));
        this.cbJ = nM.bX(uq2.getInt("cartCrossbowFrequencyPercent", this.cbJ));
        this.cbK = nM.bX(uq2.getInt("cartPearlCartFrequencyPercent", this.cbK));
        this.cbL = nM.bX(uq2.getInt("cartBlockCartFrequencyPercent", this.cbL));
        this.cbM = nM.bX(uq2.getInt("cartLedgeCartFrequencyPercent", this.cbM));
        this.cbN = nM.bX(uq2.getInt("cartChainCartFrequencyPercent", this.cbN));
        this.cbO = nM.bX(uq2.getInt("cartDefensiveAwarenessPercent", this.cbO));
        this.cbP = uq2.getBoolean("cartInfiniteInventory", this.cbP);
        this.cbQ = uq2.getBoolean("cartAdaptiveMindGames", this.cbQ);
        this.cbR = nM.bX(uq2.getInt("cartHumanizationPercent", this.cbR));
        this.cbS = uq2.getBoolean("uhcEnabled", this.cbS);
        this.cbT = nM.bV(uq2.getInt("uhcSkillLevel", this.cbT));
        this.cbU = Math.max(0, Math.min(3, uq2.getInt("uhcAggression", this.cbU)));
        this.cbV = nM.bX(uq2.getInt("uhcBowAccuracyPercent", nM.bT(this.cbT)));
        this.cbW = uq2.getBoolean("uhcUseBow", this.cbW);
        this.cbX = uq2.getBoolean("uhcUseCrossbow", this.cbX);
        this.cbY = uq2.getBoolean("uhcUseLava", this.cbY);
        this.cbZ = uq2.getBoolean("uhcUseWater", this.cbZ);
        this.cca = uq2.getBoolean("uhcUseWebs", this.cca);
        this.ccb = uq2.getBoolean("uhcUseGapples", this.ccb);
        this.ccc = uq2.getBoolean("uhcUseAxeDisable", this.ccc);
        this.ccd = uq2.getBoolean("uhcUseShieldStun", this.ccd);
        this.cce = nM.bX(uq2.getInt("uhcWebTrapFrequencyPercent", this.cce));
        this.ccf = nM.bX(uq2.getInt("uhcWebLavaComboFrequencyPercent", this.ccf));
        this.ccg = 0;
        this.cch = nM.bX(uq2.getInt("uhcMeleeAccuracyPercent", nM.bU(this.cbT)));
        this.cci = nM.bX(uq2.getInt("uhcRangedFrequencyPercent", this.cci));
        this.ccj = uq2.getBoolean("uhcAdaptiveMindGames", this.ccj);
        this.cck = uq2.getBoolean("uhcUseShieldDefense", this.cck);
        this.ccl = uq2.getBoolean("uhcInfiniteInventory", this.ccl);
        this.ccm = uq2.getBoolean("uhcRageEnabled", this.ccm);
        if (!this.ccc) {
            this.ccd = false;
        }
        this.ccn = uq2.getBoolean("guiEnabled", this.ccn);
        this.ccp = uq2.getString("frozenAnchorWorld", this.ccp);
        this.ccq = uq2.getDouble("frozenAnchorX", this.ccq);
        this.ccr = uq2.getDouble("frozenAnchorY", this.ccr);
        this.ccs = uq2.getDouble("frozenAnchorZ", this.ccs);
        this.cct = (float)uq2.getDouble("frozenAnchorYaw", this.cct);
        this.ccu = (float)uq2.getDouble("frozenAnchorPitch", this.ccu);
        this.ccz = uq2.getString("armorType", this.ccz);
        this.ccA = uq2.getString("helmetMaterial", this.ccz);
        this.ccB = uq2.getString("chestplateMaterial", this.ccz);
        this.ccC = uq2.getString("bootsMaterial", this.ccz);
        this.ccD = uq2.getString("helmetEnchant", "protection");
        this.ccE = uq2.getString("chestplateEnchant", "protection");
        this.ccF = uq2.getString("leggingsEnchant", "protection");
        this.ccG = uq2.getString("bootsEnchant", "protection");
        this.ccH = uq2.getString("leggingsMaterial", this.ccH);
        this.xb();
        this.ccI = uq2.getString("swordType", this.ccI);
        this.ccJ = uq2.getString("offhandType", this.ccJ);
        this.ccK = uq2.getInt("totemCount", this.ccK);
        this.ccM = Math.max(0L, uq2.getLong("attackWarmupTicks", this.ccM));
        this.bZ(uq2.getString("helmetTrimPattern", this.cdc));
        this.ca(uq2.getString("helmetTrimMaterial", this.cdd));
        this.cb(uq2.getString("chestTrimPattern", this.cde));
        this.cc(uq2.getString("chestTrimMaterial", this.cdf));
        this.cd(uq2.getString("legsTrimPattern", this.cdg));
        this.ce(uq2.getString("legsTrimMaterial", this.cdh));
        this.cf(uq2.getString("bootsTrimPattern", this.cdi));
        this.cg(uq2.getString("bootsTrimMaterial", this.cdj));
        this.cdk = uq2.getBoolean("pvpStrafe", this.cdk);
        this.cdl = uq2.getBoolean("pvpWTap", this.cdl);
        this.cdm = uq2.getBoolean("pvpSTap", this.cdm);
        this.cdn = uq2.getBoolean("pvpCrits", this.cdn);
        this.cdo = uq2.getBoolean("pvpShieldBreaker", this.cdo);
        this.cdp = uq2.getBoolean("pvpRetreat", this.cdp);
        this.cdq = uq2.getBoolean("pvpGappleEnabled", this.cdq);
        this.t(uq2.getDouble("pvpGappleHealthHearts", this.cdr));
        boolean bl2 = uq2.getBoolean("pvpPotionStrength", true);
        boolean bl3 = uq2.getBoolean("pvpPotionSpeed", true);
        boolean bl4 = uq2.getBoolean("pvpPotionFireResistance", false);
        int n2 = bl4 ? 3 : (bl3 ? 2 : (bl2 ? 1 : 0));
        this.cd(uq2.getInt("pvpPotionMode", n2));
        this.cdt = uq2.getInt("pvpReachMode", this.cdt);
        this.cdu = uq2.getInt("pvpAggression", this.cdu);
        this.cdv = uq2.getInt("pvpCritChance", this.cdv);
        this.cdw = uq2.getInt("pvpCritSpeed", this.cdw);
        this.cdx = uq2.getBoolean("cpvpEnabled", this.cdx);
        this.cdy = new qQ();
        PracticeBotPlugin practiceBotPlugin = PracticeBotPlugin.Ay();
        if (practiceBotPlugin != null && practiceBotPlugin.Bs() != null && (object = practiceBotPlugin.Bs().xj()) != null) {
            this.cdy.a((qR)object);
        }
        object = uq2.getString("cpvp.skillLevel", "EASY");
        this.cdy.dP((String)object);
        if (uq2.getBoolean("cpvp.hasCustomSettings", false)) {
            this.cdy.ai(uq2.getDouble("cpvp.aggressionWeight", this.cdy.Hv()));
            this.cdy.G(uq2.getBoolean("cpvp.usePearls", this.cdy.Hx()));
            this.cdy.H(uq2.getBoolean("cpvp.useMace", this.cdy.Hy()));
            this.cdy.I(uq2.getBoolean("cpvp.useGoldenApples", this.cdy.Hz()));
            this.cdy.J(uq2.getBoolean("cpvp.placeObsidian", this.cdy.HA()));
            this.cdy.K(uq2.getBoolean("cpvp.breakBlocks", this.cdy.HB()));
            this.cdy.L(uq2.getBoolean("cpvp.strafingEnabled", this.cdy.HC()));
            this.cdy.M(uq2.getBoolean("cpvp.anchoringMode", this.cdy.HD()));
            this.cdy.aj(uq2.getDouble("cpvp.healThreshold", this.cdy.HE()));
            this.cdy.ak(uq2.getDouble("cpvp.lowHpCrystalLethalReserve", this.cdy.HF()));
            this.cdy.bn(uq2.getLong("cpvp.pearlCooldownMs", this.cdy.HG()));
            this.cdy.al(uq2.getDouble("cpvp.fovDegrees", this.cdy.HH()));
            this.cdy.w(uq2.getLong("cpvp.placeDelayMinMs", uq2.getLong("cpvp.placeDelayMs", this.cdy.HJ())), uq2.getLong("cpvp.placeDelayMaxMs", uq2.getLong("cpvp.placeDelayMs", this.cdy.HK())));
            this.cdy.x(uq2.getLong("cpvp.breakDelayMinMs", uq2.getLong("cpvp.breakDelayMs", this.cdy.HM())), uq2.getLong("cpvp.breakDelayMaxMs", uq2.getLong("cpvp.breakDelayMs", this.cdy.HN())));
            this.cdy.bq(uq2.getLong("cpvp.swordDelayMs", this.cdy.HW()));
            this.cdy.cH(uq2.getInt("cpvp.reactionHesitationChancePercent", this.cdy.HO()));
            this.cdy.y(uq2.getLong("cpvp.reactionHesitationMinMs", this.cdy.HP()), uq2.getLong("cpvp.reactionHesitationMaxMs", this.cdy.HQ()));
            this.cdy.cI(uq2.getInt("cpvp.crystalMissChancePercent", this.cdy.HR()));
            this.cdy.z(uq2.getLong("cpvp.crystalMissMinMs", this.cdy.HS()), uq2.getLong("cpvp.crystalMissMaxMs", this.cdy.HT()));
            this.cdy.cJ(uq2.getInt("cpvp.nonUrgentPearlRestraintChancePercent", this.cdy.HU()));
        }
        this.tr();
    }

    public void onRemove() {
        this.xc();
        this.xd();
        this.xe();
        this.tT();
        this.tW();
    }

    public void onDespawn() {
        this.xc();
        this.xd();
        this.xe();
        this.tW();
    }

    private void xc() {
        Object object;
        if (this.cat != null && (object = this.cat.jw()) instanceof Player) {
            Player player = (Player)object;
            object = (PracticeBotPlugin)Bukkit.getPluginManager().getPlugin("PracticeBot");
            if (object != null && ((PracticeBotPlugin)object).Bv() != null) {
                ((PracticeBotPlugin)object).Bv().am(player.getUniqueId());
            }
        }
    }

    private void xd() {
        if (this.cat == null) {
            return;
        }
        PracticeBotPlugin practiceBotPlugin = (PracticeBotPlugin)Bukkit.getPluginManager().getPlugin("PracticeBot");
        if (practiceBotPlugin != null && practiceBotPlugin.BB() != null) {
            practiceBotPlugin.BB().cw(this.cat.mY());
        }
    }

    private void xe() {
        this.cdY = null;
        this.cfe = null;
        this.wT();
    }

    public void b(uq uq2) {
        if (this.cav != null) {
            uq2.setString("owner", this.cav.toString());
        }
        if (this.caw != null) {
            uq2.setString("boundTarget", this.caw.toString());
        }
        uq2.setBoolean("autoTargetingEnabled", this.caA);
        uq2.setBoolean("autoTargetBotsOnly", this.caB);
        uq2.setString("botType", this.cco.name());
        uq2.setBoolean("lookAtOwner", this.tN());
        uq2.setBoolean("pvpEnabled", this.caF);
        uq2.setBoolean("followOwner", this.caG);
        uq2.setBoolean("randomWalk", this.caH);
        uq2.setBoolean("holdShield", this.caI);
        uq2.setBoolean("useShield", this.caJ);
        uq2.setBoolean("resistance", this.caK);
        uq2.setBoolean("frozen", this.caL);
        uq2.setBoolean("shieldInMainHand", this.caN);
        uq2.setBoolean("shieldDurabilityAutoResetEnabled", this.caO);
        uq2.setLong("shieldDurabilityAutoResetDelayMillis", this.caP);
        uq2.setLong("shieldAxeStunMillis", this.caQ);
        uq2.setBoolean("shieldUnbreakingThree", this.caR);
        uq2.setBoolean("shieldUnbreakable", this.caS);
        uq2.setBoolean("armorBreakable", this.caT);
        uq2.setBoolean("armorUnbreakingThree", this.caU);
        uq2.setBoolean("maceEnabled", this.caV);
        uq2.setBoolean("maceElytraUnbreakingThree", this.caW);
        uq2.setInt("maceSkillLevel", this.caX);
        uq2.setInt("maceAggression", this.caY);
        uq2.setInt("maceAimSuccessChancePercent", this.caZ);
        uq2.setInt("maceStunSlamSuccessChancePercent", this.cba);
        uq2.setInt("maceBreachSwapSuccessChancePercent", this.cbb);
        uq2.setInt("macePearlWindSuccessChancePercent", this.cbc);
        uq2.setBoolean("maceUseGroundPop", this.cbd);
        uq2.setBoolean("maceUsePearls", this.cbe);
        uq2.setBoolean("maceUseElytra", this.cbf);
        uq2.setBoolean("maceUseShieldDefense", this.cbg);
        uq2.setBoolean("maceUseCounterSlam", this.cbh);
        uq2.setBoolean("maceUseGapples", this.cbi);
        uq2.setBoolean("maceUsePotions", this.cbj);
        uq2.setBoolean("maceUseAxeDisable", this.cbk);
        uq2.setBoolean("maceUseBreachSwap", this.cbl);
        uq2.setBoolean("maceUseWindBurstChain", this.cbm);
        uq2.setInt("maceAerialLandingChancePercent", this.cbn);
        uq2.setBoolean("cartEnabled", this.cbo);
        uq2.setInt("cartSkillLevel", this.cbp);
        uq2.setInt("cartAggression", this.cbq);
        uq2.setInt("cartPlaceSuccessChancePercent", this.cbr);
        uq2.setInt("cartIgniteTimingSuccessChancePercent", this.cbs);
        uq2.setBoolean("cartUseStacking", this.cbt);
        uq2.setBoolean("cartUsePearls", this.cbu);
        uq2.setBoolean("cartUseGapples", this.cbv);
        uq2.setBoolean("cartUseMeleePressure", this.cbw);
        uq2.setBoolean("cartUseObsidianPlatform", this.cbx);
        uq2.setBoolean("cartAvoidEnemyCarts", this.cby);
        uq2.setBoolean("cartUsePreCart", this.cbz);
        uq2.setBoolean("cartUsePreRail", this.cbA);
        uq2.setBoolean("cartUseInstaCart", this.cbB);
        uq2.setBoolean("cartUseCrossbow", this.cbC);
        uq2.setBoolean("cartUsePearlCart", this.cbD);
        uq2.setBoolean("cartUseBlockCart", this.cbE);
        uq2.setBoolean("cartUseLedgeCart", this.cbF);
        uq2.setInt("cartPreCartFrequencyPercent", this.cbG);
        uq2.setInt("cartPreRailFrequencyPercent", this.cbH);
        uq2.setInt("cartInstaCartFrequencyPercent", this.cbI);
        uq2.setInt("cartCrossbowFrequencyPercent", this.cbJ);
        uq2.setInt("cartPearlCartFrequencyPercent", this.cbK);
        uq2.setInt("cartBlockCartFrequencyPercent", this.cbL);
        uq2.setInt("cartLedgeCartFrequencyPercent", this.cbM);
        uq2.setInt("cartChainCartFrequencyPercent", this.cbN);
        uq2.setInt("cartDefensiveAwarenessPercent", this.cbO);
        uq2.setBoolean("cartInfiniteInventory", this.cbP);
        uq2.setBoolean("cartAdaptiveMindGames", this.cbQ);
        uq2.setInt("cartHumanizationPercent", this.cbR);
        uq2.setBoolean("uhcEnabled", this.cbS);
        uq2.setInt("uhcSkillLevel", this.cbT);
        uq2.setInt("uhcAggression", this.cbU);
        uq2.setInt("uhcBowAccuracyPercent", this.cbV);
        uq2.setBoolean("uhcUseBow", this.cbW);
        uq2.setBoolean("uhcUseCrossbow", this.cbX);
        uq2.setBoolean("uhcUseLava", this.cbY);
        uq2.setBoolean("uhcUseWater", this.cbZ);
        uq2.setBoolean("uhcUseWebs", this.cca);
        uq2.setBoolean("uhcUseGapples", this.ccb);
        uq2.setBoolean("uhcUseAxeDisable", this.ccc);
        uq2.setBoolean("uhcUseShieldStun", this.ccd);
        uq2.setInt("uhcWebTrapFrequencyPercent", this.cce);
        uq2.setInt("uhcWebLavaComboFrequencyPercent", this.ccf);
        uq2.setInt("uhcFullBoxFrequencyPercent", 0);
        uq2.setInt("uhcMeleeAccuracyPercent", this.cch);
        uq2.setInt("uhcRangedFrequencyPercent", this.cci);
        uq2.setBoolean("uhcAdaptiveMindGames", this.ccj);
        uq2.setBoolean("uhcUseShieldDefense", this.cck);
        uq2.setBoolean("uhcInfiniteInventory", this.ccl);
        uq2.setBoolean("uhcRageEnabled", this.ccm);
        uq2.setBoolean("guiEnabled", this.ccn);
        uq2.setString("frozenAnchorWorld", this.ccp);
        uq2.setDouble("frozenAnchorX", this.ccq);
        uq2.setDouble("frozenAnchorY", this.ccr);
        uq2.setDouble("frozenAnchorZ", this.ccs);
        uq2.setDouble("frozenAnchorYaw", this.cct);
        uq2.setDouble("frozenAnchorPitch", this.ccu);
        this.xb();
        uq2.setString("armorType", this.ccz);
        uq2.setString("helmetMaterial", this.ccA);
        uq2.setString("chestplateMaterial", this.ccB);
        uq2.setString("bootsMaterial", this.ccC);
        uq2.setString("helmetEnchant", this.ccD);
        uq2.setString("chestplateEnchant", this.ccE);
        uq2.setString("leggingsEnchant", this.ccF);
        uq2.setString("bootsEnchant", this.ccG);
        uq2.setString("leggingsMaterial", this.ccH);
        uq2.setString("swordType", this.ccI);
        uq2.setString("offhandType", this.ccJ);
        uq2.setInt("totemCount", this.ccK);
        uq2.setLong("attackWarmupTicks", this.ccM);
        uq2.setString("helmetTrimPattern", this.cdc);
        uq2.setString("helmetTrimMaterial", this.cdd);
        uq2.setString("chestTrimPattern", this.cde);
        uq2.setString("chestTrimMaterial", this.cdf);
        uq2.setString("legsTrimPattern", this.cdg);
        uq2.setString("legsTrimMaterial", this.cdh);
        uq2.setString("bootsTrimPattern", this.cdi);
        uq2.setString("bootsTrimMaterial", this.cdj);
        uq2.setBoolean("pvpStrafe", this.cdk);
        uq2.setBoolean("pvpWTap", this.cdl);
        uq2.setBoolean("pvpSTap", this.cdm);
        uq2.setBoolean("pvpCrits", this.cdn);
        uq2.setBoolean("pvpShieldBreaker", this.cdo);
        uq2.setBoolean("pvpRetreat", this.cdp);
        uq2.setBoolean("pvpGappleEnabled", this.cdq);
        uq2.setDouble("pvpGappleHealthHearts", this.cdr);
        uq2.setInt("pvpPotionMode", this.cds);
        uq2.setBoolean("pvpPotionStrength", this.wE());
        uq2.setBoolean("pvpPotionSpeed", this.wF());
        uq2.setBoolean("pvpPotionFireResistance", this.wG());
        uq2.setInt("pvpReachMode", this.cdt);
        uq2.setInt("pvpAggression", this.cdu);
        uq2.setInt("pvpCritChance", this.cdv);
        uq2.setInt("pvpCritSpeed", this.cdw);
        uq2.setBoolean("cpvpEnabled", this.cdx);
        if (this.cdy != null) {
            uq2.setBoolean("cpvp.hasCustomSettings", true);
            uq2.setString("cpvp.skillLevel", this.cdy.Ht());
            uq2.setDouble("cpvp.aggressionWeight", this.cdy.Hv());
            uq2.setBoolean("cpvp.usePearls", this.cdy.Hx());
            uq2.setBoolean("cpvp.useMace", this.cdy.Hy());
            uq2.setBoolean("cpvp.useGoldenApples", this.cdy.Hz());
            uq2.setBoolean("cpvp.placeObsidian", this.cdy.HA());
            uq2.setBoolean("cpvp.breakBlocks", this.cdy.HB());
            uq2.setBoolean("cpvp.strafingEnabled", this.cdy.HC());
            uq2.setBoolean("cpvp.anchoringMode", this.cdy.HD());
            uq2.setDouble("cpvp.healThreshold", this.cdy.HE());
            uq2.setDouble("cpvp.lowHpCrystalLethalReserve", this.cdy.HF());
            uq2.setLong("cpvp.pearlCooldownMs", this.cdy.HG());
            uq2.setDouble("cpvp.fovDegrees", this.cdy.HH());
            uq2.setLong("cpvp.placeDelayMinMs", this.cdy.HJ());
            uq2.setLong("cpvp.placeDelayMaxMs", this.cdy.HK());
            uq2.setLong("cpvp.breakDelayMinMs", this.cdy.HM());
            uq2.setLong("cpvp.breakDelayMaxMs", this.cdy.HN());
            uq2.setLong("cpvp.swordDelayMs", this.cdy.HW());
            uq2.setInt("cpvp.reactionHesitationChancePercent", this.cdy.HO());
            uq2.setLong("cpvp.reactionHesitationMinMs", this.cdy.HP());
            uq2.setLong("cpvp.reactionHesitationMaxMs", this.cdy.HQ());
            uq2.setInt("cpvp.crystalMissChancePercent", this.cdy.HR());
            uq2.setLong("cpvp.crystalMissMinMs", this.cdy.HS());
            uq2.setLong("cpvp.crystalMissMaxMs", this.cdy.HT());
            uq2.setInt("cpvp.nonUrgentPearlRestraintChancePercent", this.cdy.HU());
        }
    }
}

