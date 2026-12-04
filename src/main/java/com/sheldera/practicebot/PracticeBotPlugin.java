/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.PluginCommand
 *  org.bukkit.command.TabCompleter
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Listener
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot;

import com.sheldera.nexusnpc.api.LocationLookup;
import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.NexusPlugin;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.practicebot.libs.bstats.bukkit.Metrics;
import com.sheldera.practicebot.libs.bstats.charts.SimplePie;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.nQ;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.nZ;
import com.sheldera.practicebot.x.oa;
import com.sheldera.practicebot.x.oe;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.ov;
import com.sheldera.practicebot.x.ox;
import com.sheldera.practicebot.x.pB;
import com.sheldera.practicebot.x.pz;
import com.sheldera.practicebot.x.qH;
import com.sheldera.practicebot.x.qK;
import com.sheldera.practicebot.x.qM;
import com.sheldera.practicebot.x.qU;
import com.sheldera.practicebot.x.qW;
import com.sheldera.practicebot.x.sU;
import com.sheldera.practicebot.x.sW;
import com.sheldera.practicebot.x.sX;
import com.sheldera.practicebot.x.tA;
import com.sheldera.practicebot.x.tB;
import com.sheldera.practicebot.x.tC;
import com.sheldera.practicebot.x.tH;
import com.sheldera.practicebot.x.tI;
import com.sheldera.practicebot.x.tJ;
import com.sheldera.practicebot.x.tL;
import com.sheldera.practicebot.x.te;
import com.sheldera.practicebot.x.tt;
import com.sheldera.practicebot.x.tw;
import com.sheldera.practicebot.x.tx;
import com.sheldera.practicebot.x.uD;
import com.sheldera.practicebot.x.uE;
import com.sheldera.practicebot.x.uT;
import com.sheldera.practicebot.x.uV;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.us;
import com.sheldera.practicebot.x.uv;
import com.sheldera.practicebot.x.vu;
import com.sheldera.practicebot.x.vw;
import com.sheldera.practicebot.x.wd;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class PracticeBotPlugin
extends JavaPlugin
implements NexusPlugin {
    private static final int cqp = 32912;
    private static PracticeBotPlugin cqq;
    private boolean cqr;
    private uv cqs;
    private us cqt;
    private final CommandManager cqu = new CommandManager();
    private final NMSHelper cqv = new oa(this);
    private boolean cqw = false;
    private int cqx = 0;
    private static final int cqy = 15;
    private nO cmO;
    private sW cqz;
    private sX cqA;
    private qW cqB;
    private qU cqC;
    private tL cqD;
    private tJ cqE;
    private pB cqF;
    private pz cqG;
    private vw cqH;
    private vu cqI;
    private oe cqJ;
    private ov cqK;
    private ox cqL;
    private te cqM;
    private sU cqN;
    private uT cqO;
    private uD cqP;
    private uV cqQ;
    private uE cqR;
    private tt cqS;
    private nQ cqT;
    private Metrics cqU;
    private Object cqV;
    private volatile boolean cqW = false;
    private volatile boolean cqX = false;
    private volatile boolean cqY = false;
    private boolean cqZ = false;
    private File cra;
    private FileConfiguration crb;
    private File crc;
    private FileConfiguration crd;
    private final Map<UUID, Long> cre = new ConcurrentHashMap<UUID, Long>();
    private final Map<UUID, Long> crf = new ConcurrentHashMap<UUID, Long>();
    private final Map<UUID, Long> crg = new ConcurrentHashMap<UUID, Long>();
    private Method crh = null;
    private boolean cri = true;
    private static final /* synthetic */ String crj;
    private static final /* synthetic */ String crk;
    private static final /* synthetic */ String crl;
    private static final /* synthetic */ String crm;
    private static final /* synthetic */ String crn;
    private static final /* synthetic */ String cro;
    private static final /* synthetic */ String crp;
    private static final /* synthetic */ String crq;
    private static final /* synthetic */ String crr;
    private static final /* synthetic */ String crs;
    private static final /* synthetic */ String crt;
    private static final /* synthetic */ String cru;
    private static final /* synthetic */ String crv;
    private static final /* synthetic */ String crw;
    private static final /* synthetic */ String crx;
    private static final /* synthetic */ String cry;
    private static final /* synthetic */ String crz;
    private static final /* synthetic */ String crA;
    private static final /* synthetic */ String crB;
    private static final /* synthetic */ String crC;
    private static final /* synthetic */ String crD;
    private static final /* synthetic */ String crE;
    private static final /* synthetic */ String crF;
    private static final /* synthetic */ String crG;
    private static final /* synthetic */ String crH;
    private static final /* synthetic */ String crI;
    private static final /* synthetic */ String crJ;
    private static final /* synthetic */ String crK;
    private static final /* synthetic */ String crL;
    private static final /* synthetic */ String crM;
    private static final /* synthetic */ String crN;
    private static final /* synthetic */ String crO;
    private static final /* synthetic */ String crP;
    private static final /* synthetic */ String crQ;
    private static final /* synthetic */ String crR;
    private static final /* synthetic */ String crS;
    private static final /* synthetic */ String crT;
    private static final /* synthetic */ String crU;
    private static final /* synthetic */ String crV;
    private static final /* synthetic */ String crW;
    private static final /* synthetic */ String crX;
    private static final /* synthetic */ String crY;
    private static final /* synthetic */ String crZ;
    private static final /* synthetic */ String csa;
    private static final /* synthetic */ String csb;
    private static final /* synthetic */ String csc;
    private static final /* synthetic */ String csd;
    private static final /* synthetic */ String cse;
    private static final /* synthetic */ String csf;
    private static final /* synthetic */ String csg;
    private static final /* synthetic */ String csh;
    private static final /* synthetic */ String csi;
    private static final /* synthetic */ String csj;
    private static final /* synthetic */ String csk;
    private static final /* synthetic */ String csl;
    private static final /* synthetic */ String csm;
    private static final /* synthetic */ String csn;
    private static final /* synthetic */ String cso;
    private static final /* synthetic */ String csp;
    private static final /* synthetic */ String csq;
    private static final /* synthetic */ String csr;
    private static final /* synthetic */ String css;
    private static final /* synthetic */ String cst;
    private static final /* synthetic */ String csu;
    private static final /* synthetic */ String csv;
    private static final /* synthetic */ String csw;
    private static final /* synthetic */ String csx;
    private static final /* synthetic */ String csy;
    private static final /* synthetic */ String csz;
    private static final /* synthetic */ String csA;
    private static final /* synthetic */ String csB;
    private static final /* synthetic */ String csC;
    private static final /* synthetic */ String csD;
    private static final /* synthetic */ String csE;
    private static final /* synthetic */ String csF;
    private static final /* synthetic */ String csG;
    private static final /* synthetic */ String csH;
    private static final /* synthetic */ String csI;
    private static final /* synthetic */ String csJ;
    private static final /* synthetic */ String csK;
    private static final /* synthetic */ String csL;
    private static final /* synthetic */ String csM;
    private static final /* synthetic */ String csN;
    private static final /* synthetic */ String csO;
    private static final /* synthetic */ String csP;
    private static final /* synthetic */ String csQ;
    private static final /* synthetic */ String csR;
    private static final /* synthetic */ String csS;
    private static final /* synthetic */ String csT;
    private static final /* synthetic */ String csU;
    private static final /* synthetic */ String csV;

    public static PracticeBotPlugin Ay() {
        return cqq;
    }

    public void onEnable() {
        cqq = this;
        this.cqs = new uv(this);
        try {
            this.AC();
            this.cqT = new nQ(this, this.cmO);
            this.AL();
            this.cqT.zS();
            this.cj(crj);
        }
        catch (Exception exception) {
            this.getLogger().severe("Failed to enable PracticeBot: " + exception.getMessage());
            exception.printStackTrace();
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
        }
    }

    public void onDisable() {
        boolean bl2;
        if (this.cqU != null) {
            try {
                this.cqU.shutdown();
            }
            catch (RuntimeException runtimeException) {
                this.getLogger().warning("Could not stop bStats metrics cleanly: " + runtimeException.getMessage());
            }
            finally {
                this.cqU = null;
            }
        }
        this.AV();
        this.AK();
        if (this.cqP != null) {
            this.cqP.shutdown();
            this.cqP = null;
        }
        if (this.cqR != null) {
            this.cqR.shutdown();
            this.cqR = null;
        }
        if (this.cqT != null) {
            this.cqT.shutdown();
            this.cqT = null;
        }
        boolean bl3 = bl2 = !Bukkit.isStopping();
        if (bl2) {
            this.AX();
            this.AW();
            if (this.cqJ != null) {
                this.cqJ.Cx();
            }
        }
        if (bl2 && this.cqF != null) {
            try {
                this.cqF.shutdown();
            }
            catch (RuntimeException runtimeException) {
                this.getLogger().warning("Error restoring temporary Cart PvP world actions on disable: " + runtimeException.getMessage());
            }
        }
        if (bl2 && this.cqH != null) {
            try {
                this.cqH.Dh();
            }
            catch (RuntimeException runtimeException) {
                this.getLogger().warning("Error restoring temporary UHC world actions on disable: " + runtimeException.getMessage());
            }
        }
        if (this.cqS != null) {
            this.cqS.Nh();
            this.cqS = null;
        }
        if (this.cqL != null) {
            this.cqL.clear();
        }
        if (this.cqt != null) {
            this.cqt.fQ();
            this.cqt = null;
        }
        if (this.cqs != null) {
            this.cqs.Oh();
            this.cqs = null;
        }
        this.cqw = false;
        this.cqX = false;
        this.cqW = false;
        uk.reset();
        cqq = null;
        this.cj(crk);
    }

    private void Az() {
        if (this.cqX || this.cqY || !this.isEnabled()) {
            return;
        }
        this.cl(610839777);
        this.AD();
        this.AE();
        this.AF();
        this.AG();
        this.AH();
        this.AI();
        this.AZ();
        this.AO();
        this.AP();
        this.cl(1359893119);
        this.AR();
        this.cl(-1694144372);
        this.AN();
        this.pi();
        this.AM();
        this.Be();
        this.AJ();
        this.AQ();
        this.cl(1779033703);
        this.AA();
        this.cqX = true;
        this.getLogger().info(crl);
    }

    private void AA() {
        try {
            this.cqU = new Metrics(this, 32912);
            this.cqU.addCustomChart(new SimplePie(crm, this::AB));
        }
        catch (RuntimeException runtimeException) {
            this.cqU = null;
            this.getLogger().warning("Could not initialize anonymous bStats metrics: " + runtimeException.getMessage());
        }
    }

    private String AB() {
        String string = (Bukkit.getName() + " " + Bukkit.getVersion() + " " + Bukkit.getServer().getClass().getName()).toLowerCase(Locale.ROOT);
        if (string.contains(crn)) {
            return cro;
        }
        if (this.cqs != null && this.cqs.Og()) {
            return crp;
        }
        return crq;
    }

    private void AC() {
        this.cmO = new nO(this);
        this.cmO.rJ();
        nY.b(this);
        if (this.cmO.xk() != null) {
            this.cj("Loaded " + this.cmO.xk().size() + " CPVP difficulty levels");
        }
        this.cj(crr);
    }

    private void AD() {
        this.cqz = new sW(this);
        this.cqz.LM();
        this.cqA = new sX(this, this.cqz);
        Bukkit.getPluginManager().registerEvents((Listener)this.cqA, (Plugin)this);
        this.cj(crs);
    }

    private void AE() {
        this.cqJ = new oe(this);
        this.cqR = new uE(this);
        this.cqL = new ox(this);
        this.cqK = new ov(this);
        this.cqM = new te(this);
        this.cqN = new sU(this);
        this.cj(crt);
    }

    private void AF() {
        this.cqB = new qW(this);
        this.cqC = new qU(this);
        Bukkit.getPluginManager().registerEvents((Listener)this.cqC, (Plugin)this);
        this.cj(cru);
    }

    private void AG() {
        this.cqD = new tL(this);
        this.cqE = new tJ(this);
        Bukkit.getPluginManager().registerEvents((Listener)this.cqE, (Plugin)this);
        this.cj(crv);
    }

    private void AH() {
        this.cqF = new pB(this);
        this.cqG = new pz(this);
        Bukkit.getPluginManager().registerEvents((Listener)this.cqG, (Plugin)this);
        this.cj(crw);
    }

    private void AI() {
        this.cqH = new vw(this);
        this.cqI = new vu(this);
        Bukkit.getPluginManager().registerEvents((Listener)this.cqI, (Plugin)this);
        this.cj(crx);
    }

    private void AJ() {
        if (!Bukkit.getPluginManager().isPluginEnabled(cry)) {
            return;
        }
        try {
            ClassLoader classLoader = this.getClass().getClassLoader();
            Class.forName(crz, false, classLoader);
            Class<?> clazz = Class.forName(crA, true, classLoader);
            Object obj = clazz.getConstructor(PracticeBotPlugin.class).newInstance(this);
            Method method = clazz.getMethod(crB, new Class[0]);
            Object object = method.invoke(obj, new Object[0]);
            if (Boolean.TRUE.equals(object)) {
                this.cqV = obj;
                this.cj(crC);
            }
        }
        catch (ClassNotFoundException classNotFoundException) {
            this.cqV = null;
        }
        catch (Throwable throwable) {
            this.cqV = null;
            Throwable throwable2 = throwable.getCause() != null ? throwable.getCause() : throwable;
            this.getLogger().warning("Could not register PlaceholderAPI expansion: " + throwable2.getMessage());
        }
    }

    private void AK() {
        Object object = this.cqV;
        this.cqV = null;
        if (object == null) {
            return;
        }
        try {
            Method method = object.getClass().getMethod(crD, new Class[0]);
            method.invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private void pi() {
        qM qM2;
        PluginCommand pluginCommand = this.getCommand(crE);
        if (pluginCommand != null) {
            qM2 = new qM(this);
            pluginCommand.setExecutor((CommandExecutor)qM2);
            pluginCommand.setTabCompleter((TabCompleter)qM2);
        } else {
            this.getLogger().warning(crF);
        }
        qM2 = this.getCommand(crG);
        if (qM2 != null) {
            qK qK2 = new qK(this);
            qM2.setExecutor(qK2);
            qM2.setTabCompleter(qK2);
        } else {
            this.getLogger().warning(crH);
        }
        this.AL();
        this.cj(crI);
    }

    private void AL() {
        if (this.cqZ) {
            return;
        }
        PluginCommand pluginCommand = this.getCommand(crJ);
        if (pluginCommand == null) {
            this.getLogger().warning(crK);
            return;
        }
        qH qH2 = new qH(this);
        pluginCommand.setExecutor((CommandExecutor)qH2);
        pluginCommand.setTabCompleter((TabCompleter)qH2);
        Bukkit.getPluginManager().registerEvents((Listener)qH2, (Plugin)this);
        this.cqZ = true;
        this.cj(crL);
    }

    private void AM() {
        Bukkit.getPluginManager().registerEvents((Listener)new tI(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new tx(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new tA(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new tB(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new tC(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new tH(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new tw(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)this.cqN, (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)this.cqQ, (Plugin)this);
        this.cj(crM);
    }

    private void AN() {
        try {
            this.crh = LivingEntity.class.getMethod(crN, EquipmentSlot.class);
            this.cj(crO);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            this.cri = false;
            this.cj(crP);
        }
    }

    private void AO() {
        this.cqO = new uT(this);
        this.cqO.rJ();
        this.cqP = new uD(this);
        this.cqP.rJ();
        this.cj(crQ);
    }

    private void AP() {
        this.cqQ = new uV(this);
        this.cqQ.De();
        this.cj(crR);
    }

    private void AQ() {
        this.cqt = new us(this);
        this.cqt.fR();
        this.cj(crS);
        this.AS();
    }

    private void AR() {
        this.cqS = new tt(this);
        this.cj(crT);
    }

    private void AS() {
        if (!this.isEnabled()) {
            return;
        }
        try {
            if (!uk.b(this)) {
                this.cP(crU);
                return;
            }
            this.cqw = true;
            this.getLogger().info("NPC provider initialized: " + uk.Ob() + ".");
            this.cqJ.Cv();
            this.AY();
            this.cqs.c(this::AY, 80L);
            this.AU();
        }
        catch (Exception exception) {
            this.getLogger().warning("NPC provider init error: " + exception.getMessage());
            this.cP(crV);
        }
    }

    @Override
    public NPCRegistry a(NPCDataStore nPCDataStore) {
        return this.AT().c(nPCDataStore);
    }

    @Override
    public NPCRegistry a(String string, NPCDataStore nPCDataStore) {
        return this.AT().b(string, nPCDataStore);
    }

    @Override
    public AsyncChunkCache ia() {
        return this.AT().ia();
    }

    @Override
    public BehaviorRegistry ib() {
        return null;
    }

    @Override
    public CommandManager ic() {
        return this.cqu;
    }

    @Override
    public NPCSelector if() {
        return null;
    }

    @Override
    public ExpressionRegistry ig() {
        return null;
    }

    @Override
    public LocationLookup ii() {
        return this.AT().ii();
    }

    @Override
    public NPCRegistry bo(String string) {
        return this.AT().eI(string);
    }

    @Override
    public NMSHelper ij() {
        return this.cqv;
    }

    @Override
    public Iterable<NPCRegistry> ik() {
        return this.AT().Oc();
    }

    @Override
    public NPCRegistry il() {
        return this.AT().Od();
    }

    @Override
    public ClassLoader iF() {
        return this.getClassLoader();
    }

    @Override
    public TemplateRegistry io() {
        return null;
    }

    @Override
    public NPCRegistry ip() {
        return this.AT().Oe();
    }

    @Override
    public TraitFactory iq() {
        return this.AT().iq();
    }

    @Override
    public void iG() {
        this.getLogger().warning(crW);
    }

    @Override
    public void bp(String string) {
        this.AT().eJ(string);
    }

    @Override
    public void b(NPCDataStore nPCDataStore) {
        this.AT().d(nPCDataStore);
    }

    private us AT() {
        us us2 = this.cqt;
        if (us2 == null) {
            throw new IllegalStateException(crX);
        }
        return us2;
    }

    private void cP(String string) {
        if (!this.isEnabled()) {
            return;
        }
        ++this.cqx;
        if (this.cqx <= 15) {
            this.getLogger().warning(string + " - retrying... (" + this.cqx + "/15)");
            this.cqs.c(this::AS, 40L);
        } else {
            this.getLogger().severe(crY);
        }
    }

    private void AU() {
        if (!this.Bf()) {
            this.getLogger().warning(crZ);
            return;
        }
        if (this.cqr) {
            return;
        }
        this.cqr = true;
        this.cqK.De();
    }

    private void AV() {
        this.cqr = false;
        if (this.cqK != null) {
            this.cqK.shutdown();
        }
    }

    private void AW() {
        if (!this.cqw) {
            return;
        }
        try {
            int n2 = 0;
            for (ud ud2 : uk.Oa()) {
                if (!this.cqJ.e(ud2)) continue;
                ++n2;
            }
            this.cqJ.a(oi.PLUGIN_DISABLE);
            if (n2 > 0) {
                this.cj("Removed " + n2 + " PracticeBot NPC(s) on shutdown.");
            }
        }
        catch (Exception exception) {
            this.getLogger().warning("Error removing NPCs on disable: " + exception.getMessage());
        }
    }

    private void AX() {
        if (this.cqQ != null) {
            this.cqQ.shutdown();
        }
    }

    private void AY() {
        if (!this.cqw) {
            return;
        }
        try {
            int n2 = this.cqJ.Co();
            if (n2 > 0) {
                this.cj("Cleaned up " + n2 + " leftover PracticeBot NPC(s).");
            }
        }
        catch (Exception exception) {
            this.getLogger().warning("Error cleaning up leftover NPCs: " + exception.getMessage());
        }
    }

    private void AZ() {
        this.crc = new File(this.getDataFolder(), csa);
        this.crd = wd.a((JavaPlugin)this, this.crc, csa);
        this.cra = new File(this.getDataFolder(), csb);
        this.crb = wd.a((JavaPlugin)this, this.cra, csb);
        boolean bl2 = PracticeBotPlugin.b(this.crd, this.crd);
        boolean bl3 = PracticeBotPlugin.a(this.crb);
        if (PracticeBotPlugin.b(this.crb, this.crd)) {
            bl2 = true;
            bl3 = true;
        }
        if (PracticeBotPlugin.a(this.crd, this.crb)) {
            bl2 = true;
            bl3 = true;
        }
        if (bl2) {
            this.Ba();
        }
        if (bl3) {
            this.Bd();
        }
        try {
            PracticeBotPlugin.g(this.crc);
        }
        catch (IOException iOException) {
            this.getLogger().warning("Could not clean legacy default_inv.yml comments: " + iOException.getMessage());
        }
    }

    static boolean g(File file) {
        Object object;
        String string4;
        if (file == null || !file.isFile()) {
            return false;
        }
        String string2 = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        boolean bl2 = string2.contains(csc);
        boolean bl3 = string2.contains(csd);
        if (!bl2 && !bl3) {
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(string2.split(cse, -1)));
        if (bl2) {
            String string3;
            int n2;
            for (n2 = 0; n2 < arrayList.size() && ((string3 = ((String)arrayList.get(n2)).trim()).isEmpty() || string3.startsWith(csf)); ++n2) {
            }
            arrayList = new ArrayList(arrayList.subList(n2, arrayList.size()));
        }
        ArrayList<String> arrayList2 = new ArrayList<String>();
        boolean bl4 = false;
        for (String string4 : arrayList) {
            if (!bl4 && string4.contains(csd)) {
                while (!arrayList2.isEmpty() && (((String)(object = ((String)arrayList2.get(arrayList2.size() - 1)).trim())).isEmpty() || ((String)object).matches(csg))) {
                    arrayList2.remove(arrayList2.size() - 1);
                }
                bl4 = true;
                continue;
            }
            if (bl4) {
                object = string4.trim();
                if (((String)object).isEmpty() || ((String)object).startsWith(csf)) continue;
                bl4 = false;
            }
            arrayList2.add(string4);
        }
        while (!arrayList2.isEmpty() && ((String)arrayList2.get(arrayList2.size() - 1)).isBlank()) {
            arrayList2.remove(arrayList2.size() - 1);
        }
        String string5 = String.join((CharSequence)csh, arrayList2);
        string4 = csi;
        object = (bl2 ? string4 : "") + (String)string5 + "\n";
        if (((String)object).equals(string2.replace(csj, csh))) {
            return false;
        }
        Files.writeString(file.toPath(), (CharSequence)object, StandardCharsets.UTF_8, new OpenOption[0]);
        return true;
    }

    static boolean a(FileConfiguration fileConfiguration) {
        return PracticeBotPlugin.a(fileConfiguration, fileConfiguration);
    }

    private static boolean a(FileConfiguration fileConfiguration, FileConfiguration fileConfiguration2) {
        nN[] nNArray;
        String[] stringArray;
        boolean bl2 = false;
        if (fileConfiguration.contains(csk)) {
            stringArray = fileConfiguration.getString(csk, "");
            nNArray = fileConfiguration.getString(csl, "");
            if (!stringArray.isEmpty() && fileConfiguration.getString(csm, "").isEmpty()) {
                fileConfiguration.set(csm, (Object)stringArray);
                fileConfiguration.set(csn, (Object)nNArray);
            }
            fileConfiguration.set(csk, null);
            fileConfiguration.set(csl, null);
            bl2 = true;
        }
        if (fileConfiguration.contains(cso)) {
            stringArray = fileConfiguration.getString(cso, "");
            nNArray = fileConfiguration.getString(csp, "");
            if (!stringArray.isEmpty() && fileConfiguration.getString(csq, "").isEmpty()) {
                fileConfiguration.set(csq, (Object)stringArray);
                fileConfiguration.set(csr, (Object)nNArray);
            }
            fileConfiguration.set(cso, null);
            fileConfiguration.set(csp, null);
            bl2 = true;
        }
        stringArray = new String[]{css, cst, csu, csv};
        nNArray = new nN[]{nN.NORMAL, nN.CPVP, nN.MACE, nN.CART, nN.UHC};
        for (String string : stringArray) {
            String string2 = string + "-trim-pattern";
            String string3 = string + "-trim-material";
            boolean bl3 = fileConfiguration.contains(string2);
            boolean bl4 = fileConfiguration.contains(string3);
            String string4 = fileConfiguration.getString(string2, "");
            String string5 = fileConfiguration.getString(string3, "");
            for (nN nN2 : nNArray) {
                String string6 = PracticeBotPlugin.c(nN2, string, csw);
                String string7 = PracticeBotPlugin.c(nN2, string, csx);
                if (!fileConfiguration2.contains(string6) || bl3 && fileConfiguration2.getString(string6, "").isBlank()) {
                    fileConfiguration2.set(string6, (Object)string4);
                    bl2 = true;
                }
                if (fileConfiguration2.contains(string7) && (!bl4 || !fileConfiguration2.getString(string7, "").isBlank())) continue;
                fileConfiguration2.set(string7, (Object)string5);
                bl2 = true;
            }
            if (!bl3 && !bl4) continue;
            fileConfiguration.set(string2, null);
            fileConfiguration.set(string3, null);
            bl2 = true;
        }
        return bl2;
    }

    static boolean b(FileConfiguration fileConfiguration, FileConfiguration fileConfiguration2) {
        String[] stringArray = new String[]{csy, csz, csA, csB, csC, csD, csE, csF};
        boolean bl2 = Arrays.stream(stringArray).anyMatch(arg_0 -> ((FileConfiguration)fileConfiguration).contains(arg_0));
        if (!bl2) {
            return false;
        }
        String string = fileConfiguration.getString(csy, csG);
        String string2 = fileConfiguration.getString(csD, string);
        String string3 = fileConfiguration.getString(csz, csH);
        String string4 = fileConfiguration.getString(csA, csH);
        String string5 = fileConfiguration.getString(csB, csH);
        String string6 = fileConfiguration.getString(csC, csH);
        String string7 = fileConfiguration.getString(csE, csI);
        int n2 = Math.max(0, fileConfiguration.getInt(csF, 99));
        for (String string8 : List.of(csJ, csK)) {
            String string9 = "bots." + string8;
            fileConfiguration2.set(string9 + ".armor.helmet.material", (Object)string);
            fileConfiguration2.set(string9 + ".armor.chestplate.material", (Object)string);
            fileConfiguration2.set(string9 + ".armor.leggings.material", (Object)string2);
            fileConfiguration2.set(string9 + ".armor.boots.material", (Object)string);
            fileConfiguration2.set(string9 + ".armor.helmet.enchant", (Object)string3);
            fileConfiguration2.set(string9 + ".armor.chestplate.enchant", (Object)string4);
            fileConfiguration2.set(string9 + ".armor.leggings.enchant", (Object)(csK.equals(string8) ? csL : string5));
            fileConfiguration2.set(string9 + ".armor.boots.enchant", (Object)string6);
            fileConfiguration2.set(string9 + ".offhand.type", (Object)string7);
            fileConfiguration2.set(string9 + ".offhand.amount", (Object)n2);
        }
        for (String string10 : stringArray) {
            fileConfiguration.set(string10, null);
        }
        return true;
    }

    private static String a(nN nN2, String string) {
        nN nN3;
        nN nN4 = nN3 = nN2 == null || nN2 == nN.DUMMY ? nN.NORMAL : nN2;
        if (string == null || string.isBlank()) {
            throw new IllegalArgumentException(csM);
        }
        return "bots." + nN3.name().toLowerCase(Locale.ROOT) + "." + string;
    }

    public String a(nN nN2, String string, String string2) {
        return this.crd.getString(PracticeBotPlugin.a(nN2, string), string2);
    }

    public int a(nN nN2, String string, int n2) {
        return this.crd.getInt(PracticeBotPlugin.a(nN2, string), n2);
    }

    public void Ba() {
        try {
            this.crd.save(this.crc);
        }
        catch (IOException iOException) {
            this.getLogger().severe("Error saving default_inv.yml: " + iOException.getMessage());
        }
    }

    public void Bb() {
        this.AZ();
    }

    public void Bc() {
        this.AZ();
    }

    public void Bd() {
        try {
            this.crb.save(this.cra);
        }
        catch (IOException iOException) {
            this.getLogger().severe("Error saving bot_trim.yml: " + iOException.getMessage());
        }
    }

    public String b(nN nN2, String string) {
        return this.crb.getString(this.b(nN2, string, csw), "");
    }

    public String c(nN nN2, String string) {
        return this.crb.getString(this.b(nN2, string, csx), "");
    }

    public void a(nN nN2, String string, String string2, String string3) {
        this.crb.set(this.b(nN2, string, string2), (Object)(string3 == null ? "" : string3));
    }

    public String b(nN nN2, String string, String string2) {
        return PracticeBotPlugin.c(nN2, string, string2);
    }

    /*
     * Exception decompiling
     */
    private static String c(nN var0, String var1_1, String var2_2) {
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

    private void Be() {
        try {
            Class.forName(csN);
            Bukkit.getPluginManager().registerEvents((Listener)new nZ(this), (Plugin)this);
            this.cj(csO);
        }
        catch (ClassNotFoundException classNotFoundException) {
            this.cj(csP);
        }
    }

    public boolean Bf() {
        return this.ck(324508639);
    }

    public boolean Bg() {
        return this.ck(1779033703);
    }

    public boolean Bh() {
        return this.ck(-1150833019);
    }

    public boolean Bi() {
        return this.ck(1013904242);
    }

    public boolean Bj() {
        return this.ck(-1521486534);
    }

    public boolean Bk() {
        return this.ck(1359893119);
    }

    public boolean Bl() {
        return this.ck(-1694144372);
    }

    private boolean ck(int n2) {
        nQ nQ2 = this.cqT;
        return this.cqW && nQ2 != null && nQ2.cj(n2);
    }

    private void cl(int n2) {
        nQ nQ2 = this.cqT;
        if (nQ2 == null || !nQ2.cj(n2)) {
            throw new IllegalStateException(csQ);
        }
    }

    public nQ Bm() {
        return this.cqT;
    }

    public void a(boolean bl2, String string) {
        if (bl2) {
            if (this.cqY || !this.isEnabled()) {
                return;
            }
            boolean bl3 = !this.cqW;
            this.cqW = true;
            try {
                this.Az();
                if (this.cqS != null) {
                    this.cqS.Ng();
                }
                if (bl3) {
                    this.cj(csR);
                }
                if (this.cqw && !this.cqr && this.cqK != null) {
                    this.AU();
                }
            }
            catch (RuntimeException runtimeException) {
                this.cqW = false;
                this.cqY = true;
                this.getLogger().severe("Licensed startup failed: " + runtimeException.getMessage());
                runtimeException.printStackTrace();
                Bukkit.getPluginManager().disablePlugin((Plugin)this);
            }
            return;
        }
        this.cqW = false;
        if (!this.cqX) {
            this.getLogger().warning(csS);
            return;
        }
        if (this.cqY) {
            return;
        }
        this.cqY = true;
        this.AV();
        if (this.cqS != null) {
            this.cqS.Nh();
        }
        if (this.cqQ != null) {
            this.cqQ.shutdown();
        }
        if (this.cqw && this.cqJ != null) {
            this.cqJ.a(oi.PLUGIN_DISABLE);
        }
        this.getLogger().severe("PracticeBot disabled because its license is not valid: " + (string == null || string.isBlank() ? csT : string));
        Bukkit.getPluginManager().disablePlugin((Plugin)this);
    }

    public void Bn() {
        if (!this.Bf()) {
            throw new IllegalStateException(csU);
        }
    }

    public String Bo() {
        return nY.cK(csV);
    }

    public File Bp() {
        File file;
        File file2;
        File file3 = this.getFile();
        File file4 = file2 = this.getDataFolder() == null ? null : this.getDataFolder().getParentFile();
        if (file3 != null && file2 != null && (file = new File(file2, file3.getName())).isFile()) {
            return file;
        }
        return file3;
    }

    public boolean Bq() {
        nO nO2 = this.cmO;
        return nO2 != null && (nO2.zJ() || nO2.zK());
    }

    public void cj(String string) {
        if (this.Bq()) {
            this.getLogger().info(string);
        }
    }

    public void n(Supplier<String> supplier) {
        if (this.Bq()) {
            this.getLogger().info(supplier.get());
        }
    }

    public boolean Br() {
        return this.cqw;
    }

    public nO Bs() {
        return this.cmO;
    }

    public sW Bt() {
        return this.cqz;
    }

    public sX Bu() {
        return this.cqA;
    }

    public qW Bv() {
        return this.cqB;
    }

    public qU Bw() {
        return this.cqC;
    }

    public tL Bx() {
        return this.cqD;
    }

    public tJ By() {
        return this.cqE;
    }

    public pB Bz() {
        return this.cqF;
    }

    public pz BA() {
        return this.cqG;
    }

    public vw BB() {
        return this.cqH;
    }

    public vu BC() {
        return this.cqI;
    }

    public uv BD() {
        return this.cqs;
    }

    public oe BE() {
        return this.cqJ;
    }

    public ov BF() {
        return this.cqK;
    }

    public ox BG() {
        return this.cqL;
    }

    public te BH() {
        return this.cqM;
    }

    public sU BI() {
        return this.cqN;
    }

    public uT BJ() {
        return this.cqO;
    }

    public uD BK() {
        return this.cqP;
    }

    public uV BL() {
        return this.cqQ;
    }

    public uE BM() {
        return this.cqR;
    }

    public tt BN() {
        return this.cqS;
    }

    public FileConfiguration BO() {
        return this.crb;
    }

    public FileConfiguration BP() {
        return this.crd;
    }

    public Map<UUID, Long> BQ() {
        return this.cre;
    }

    public Map<UUID, Long> BR() {
        return this.crf;
    }

    public Map<UUID, Long> BS() {
        return this.crg;
    }

    public Method BT() {
        return this.crh;
    }

    public boolean BU() {
        return this.cri;
    }

    public void ar(Player player) {
        this.crf.put(player.getUniqueId(), System.currentTimeMillis());
    }

    public boolean as(Player player) {
        Long l2 = this.crf.get(player.getUniqueId());
        if (l2 == null) {
            return false;
        }
        if (System.currentTimeMillis() - l2 > 10000L) {
            this.crf.remove(player.getUniqueId());
            return false;
        }
        return true;
    }

    static {
        crj = nL.h("6XxlktKoIjniNZ4a2MYtaCCuhTqxsKrxjKQgo631Ukauo36sxT7jr10eJgukEw==", -670523013);
        crk = nL.h("2F1YIkx8Ea6lw6ypTb/rwM8bL26R", 2026990534);
        crl = nL.h("1n6wPdYtfC2jCzk7x0kVy7BXHrhQyvObQ1srIY68ukge9dp/x84JUKL667nfDpujmT6AjJw+XA==", -236700479);
        crm = nL.h("1O6dYN5O3P3MZjQkcblj", -1778388489);
        crn = nL.h("ipk/VlrV", 1850703506);
        cro = nL.h("WFlpqArN", 1906587286);
        crp = nL.h("aIpXbl4=", 20778530);
        crq = nL.h("e/phLAA=", -1042406409);
        crr = nL.h("lXGQukt5ROw9afbmcSKgUhtF4833", -65999591);
        crs = nL.h("uHl5M+QGSiMzZCxxvHdEf8KDSWYtbRDWqqAjw/KwEJA=", 852145562);
        crt = nL.h("rys2IafMztSc0UZwpgZTrv6oCGJGJWsvdQ==", 2073428413);
        cru = nL.h("6vBUhZziIaDbqFr3AmbKLNfwc/3rdoQxaY4=", 1175485069);
        crv = nL.h("7F4z5wMkntp8t2T4H/0zNVE1LFY3Txg=", 1984209351);
        crw = nL.h("wOJNi8IPm852qJj16to56Un975CI13o=", 248898137);
        crx = nL.h("/M8b1B69JDtUf6S11BvvzEn5zqA/Wg==", -20418184);
        cry = nL.h("mvnx8ULo0CLIw+abrhc=", -1492166711);
        crz = nL.h("wFF/nvz8Oij7LBz9A57D6tVUbXwPyo7X2co3EJGCAUhMVnv70P+f/PPhkG1wlNc6L7Ea6cU=", -1976203867);
        crA = nL.h("puZWaLmDL1sz9PSrAkNGwjt212gVd8MjhggZrh09VUY32wwD2mDvkB2mkb/w/o8Hq3+FbtAyKYj9P+eqvBIC4eEXDHs=", 1441240872);
        crB = nL.h("vMIe07mkPjU=", -1680896323);
        crC = nL.h("xOm2LI76M8QCaX1fLKCqkSekpll2woJ/qt/KYibatctCXyXU7DPGv1VbrRcCNArqUAVzZaiEwcmZ", -900847644);
        crD = nL.h("69qGwTmPQ162Sg==", 665495104);
        crE = nL.h("WgBlbn4RZ2g=", -1259853397);
        crF = nL.h("S6KQGqEpI5pislW+StxiB7nBO2JrHa8KLbalHVOo5eoKbrvdIlcOGu57zg==", -310110404);
        crG = nL.h("RzfL4sVjbvDYlTE=", -194287257);
        crH = nL.h("WzgMAooEb4RxRiMdOn14VSWzzVRbBkO88rurIKk7ck5iT34hmAAVzJbE6xA0ug==", 1046319828);
        crI = nL.h("3D6sD5w4AhFX19EcyCon1XH2r3M=", -1465339335);
        crJ = nL.h("XasNwGvINMJ4mtjR5f2S3vE=", 1491025637);
        crK = nL.h("4ODl6erqvtJwcgWNVBTSrZTa2eZQGaexLXzo8IurQQTxuIeP7ZraGkeZziYUziL3v+Yb8g==", -1237996015);
        crL = nL.h("BGgfeNCFzzbIWQROUE94ZXd207JKBpir3Mzk6gAKdxHI1XVCrg==", 165145127);
        crM = nL.h("Y7GZT+6Gd6lgEh91DOjIhiQLoowyh3kn3/b0", 1042044833);
        crN = nL.h("222gnJyFmqd67wiijmU=", -1013537580);
        crO = nL.h("l0C/udlZ6lpQ2c21hwA5nVSp5mbSdaxLqQWbtKgeVgjQp6hohuTGuNXoRyoKDqZHy4mm", -2121098113);
        crP = nL.h("V+5/PgT9rx22+7oSERpdQzU5L0wlvTuYvv4lskYvyKuNj49iqTt+BEDwQnk6EbDcD6y5", -989008680);
        crQ = nL.h("3XW5bJPC3BXhSO85dsdLsjrpxCokC2ErrNKr", 684456356);
        crR = nL.h("MDtwgIkfGZEdZXZnnhTD8gs8pwSX1vqiEIS2AEYQ", 504385827);
        crS = nL.h("8bhaPYzi3Vu6yi8aXUkNBfHSZqHn0mNXEQJSl3097OScxE8=", -398172875);
        crT = nL.h("dDtUGx6xRaqv4djrWgIq1SgkmYtxGCoud6qjqh08lM0=", 533361184);
        crU = nL.h("25FEX5j64o/FtqPOfS7PB2xq/CNfUA==", -494852943);
        crV = nL.h("oQzfqtlpS/YU", -128463660);
        crW = nL.h("6enay8ocB3nt1kcxVeqpjrnZfxwuvgrBaJRL8G1YOAEle3L0+LnvghtMjS1/QtJgzS4Y0ROxQmzDMzvAWB17HCD4oOK0UxjWf3rBT+w=", -971711563);
        crX = nL.h("e1wmqwgBK/2VCOcnIN1Y0L3KyfWV68JAjwjeBTvgMoVv7/Gyt9Q=", 95541028);
        crY = nL.h("7yc6uBs1UnlK3G0DX78FabIuSCCS09MV5Fh8sWQKVP0aNyo7ftMTeynSUDHFSUtfFk+b76OafA==", 758655547);
        crZ = nL.h("HNam7JqN1jzjIsy1IoYU4uXUhQEwPpBpkG90gJHJZHtZQTu0BFJJT1sEInKbFMAH5URA/zl/CRdPE94s946R7EZQNATexhb7", -1982583802);
        csa = nL.h("qCCQNSlDBGh5WX6XuQry", 90567122);
        csb = nL.h("pOQtjNxunYMvc9HA", -681829194);
        csc = nL.h("NxRa9fwX9r94GaPegbZr7LiIs4SVFLIXPdrZKk2T2nFfRQRXq2IUbP7CH6KrTho80w==", 566203402);
        csd = nL.h("CLeUS7YzhQgO1EvJxGE=", 1638506218);
        cse = nL.h("pOk=", 765378385);
        csf = nL.h("aw==", -2058111757);
        csg = nL.h("eyFgrw==", -1657109032);
        csh = nL.h("Vw==", 129389682);
        csi = nL.h("guVaOhQ08Cbp1nvUxFodadXlOFuBp6phdcVbqykKH7NTy9xQtzpn8PFiXM+o/EQw4WQJdl+RcPCuFRkVW4HmRacFPnS20xWy+W5BQq3izDk7BbQUeZl5VuPDwwy6aCPXUtAIMhOr1Pz2OkwDZgworhArVsi9daG3Y22cVeNd48h6cajY2zm2YfSEYuGPMy+QIqjbN65mxhO6tIYPxNA2qRxGbGe/Hc3mvuihIYWLQj0UgOAn7BY4FtO8kN1fvDgRwkL5FEFf1EY0XrJQe1EhCgKG8pCjks5g+65JeMB3hDOFfnMo3Y70zHwaYTdx4Ma7r7jH3EC9qdzWfQibmgrejGT5XnBRDUFJeJPBPiV8i8jEgFyMtJqa6ayHrOxiP+dDoVWpjsQHE+bol98vxGd3Hom5cAmfi3h0OD8gAHkqHxz5+3gW54Hi106/edJFBN9kAco299vhtvSw8h1iA3cK3Qlwr9Kb90yB9s05rlkPZ6jUhJr0tn82+WsisDsKEZZjRnFOWgwyd9VPC5LMixkeOmSWGw3qzZNH1HqvMNqLPiqE9/xNG++qIJp0HZkT/AA=", -1785494658);
        csj = nL.h("BNg=", 143368188);
        csk = nL.h("HaX2oLPb+A71QjmlENQnncMMkF37H1c=", 799099513);
        csl = nL.h("lqpapHCnpa2Ug/vWxWKTMUfoq8bCTD95", -162322177);
        csm = nL.h("Brbc2Jlg+JJtfrbh2OvccEs5", 692676088);
        csn = nL.h("R8foA+HP3xBfQQbqfePHTRpnsQ==", -768286261);
        cso = nL.h("Df/P7jcKORC+yx3qohaBhkq24Ddd", 2012174330);
        csp = nL.h("7DkNW2A8Fhtf5Thjg0N2DwGLyHR2cQ==", 959978396);
        csq = nL.h("/Gvgkxw8zExaUCL4yxW5nBE=", 809128543);
        csr = nL.h("sX38bioI3CYPgGrYepICSqfn", 818908388);
        css = nL.h("mSQBEyfS", 1667514237);
        cst = nL.h("0TviAnI=", -419601865);
        csu = nL.h("STvdOw==", -860013500);
        csv = nL.h("QB61NOI=", 156558329);
        csw = nL.h("8iDYt+SzkA==", -1664345441);
        csx = nL.h("e7drSqDcpsc=", -783794968);
        csy = nL.h("8SrtoVOFnuuIQA==", 1114869946);
        csz = nL.h("pVGgBWPk1FpFpp2dA1Q=", 785936989);
        csA = nL.h("XbkmyN39/tbOl4UFmSA3KIUM", 1468439685);
        csB = nL.h("gBeuZSCisCP7W9uETrhVjQ==", 508911263);
        csC = nL.h("t6FlL/Lww+4kKaYYzA==", -1866230913);
        csD = nL.h("Ui4Qw/ZPpL1KgSPPF4D+EYA=", -1030231442);
        csE = nL.h("MNINKlVU+YJ4IwJp", -1439788949);
        csF = nL.h("5BPYnOpIMekvVrly", -22170013);
        csG = nL.h("E2SRzmcOIoD0", 1814083427);
        csH = nL.h("HIQZf1wbJs9XjQ==", 684587143);
        csI = nL.h("ecgrui4=", 1249608832);
        csJ = nL.h("9BzWuNX5", 582509536);
        csK = nL.h("JaPPWQ==", 768275227);
        csL = nL.h("CekAS6d4rkcioEGdGxvT6w==", 1438964996);
        csM = nL.h("5UNHo0PctSKYCMBPI6y9829930jLQtqqEokLrVE6vXZ/mRjpLm5cYwbP", 210636452);
        csN = nL.h("L1bSp/DsYdSwMIn3FB0BfMETdNmeqsx+nJmQLoRykp66iGnAs3nLKuRtYmMEnmDlfmcS5/JRo/jRE1xNwZKjiug=", -1460086040);
        csO = nL.h("EHiii3hB7fhsBeT6GMkTthAsKE1x6tMPM6EGUe5lZ/bSkCzVo/JrBpg=", -681129954);
        csP = nL.h("EGKnbjwtb7oJsfmp4tXAkwIKWoKBo//FpPASuXNLM4Q1yaWq", -1155783635);
        csQ = nL.h("H09+x1NCeTWvVc7+9J816Qw200f9wEUwQV1BZ5H2mqwhkE/3GiNquYeoxzTQiVNv", -1644688147);
        csR = nL.h("w9+aFbS/5sTsYFKzPbXLGlX+YsCUURfWS0CwQ4e5FKgPU/GwBJRf", -179742067);
        csS = nL.h("HdSGk3EtL187q0LlaSI7lb8N14mq6V89dLMc8AIIM38j0lS/f0jzfDpJevI/juQuJWfLXPcepkpBLwcBobEYT1BHx2GycHDdCINIRDUt7aCnX/4ZvoizagWj07Gg9LBiRYHt", 1472481950);
        csT = nL.h("1gUdx0WKa2cjzUvZb4g=", 744417467);
        csU = nL.h("jHj1ZngvzE+eUl/+y08oKoO1Yk8U7q+ABRR0S+svseQq", -107147486);
        csV = nL.h("idimEr1LU17y1OI9EwSPUA==", 1000632299);
    }
}

