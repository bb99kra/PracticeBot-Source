/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.potion.PotionEffectType
 *  org.joml.Vector3d
 */
package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iE;
import com.sheldera.practicebot.x.iH;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iJ;
import com.sheldera.practicebot.x.iK;
import com.sheldera.practicebot.x.iP;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.potion.PotionEffectType;
import org.joml.Vector3d;

@TraitName(value="hologramtrait")
public class HologramTrait
extends Trait {
    private double baseHeight;
    private boolean customisedDefaultRenderer;
    private iI defaultRenderer;
    private double lastEntityBbHeight = 0.0;
    private Location lastLoc;
    private boolean lastNameplateVisible;
    @Persist
    private double lineHeight = -1.0;
    private final List<iH> lines = new ArrayList<iH>();
    private iH nameLine;
    public final NPCRegistry registry = NexusCoreAPI.ip();
    private int t;
    @Persist
    public int viewRange = -1;
    public static final Pattern ITEM_MATCHER;
    private static boolean SUPPORTS_DISPLAY;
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
    private static final /* synthetic */ String $e$16;

    public HologramTrait() {
        super($e$0);
        if (gw.DEFAULT_HOLOGRAM_RENDERER_SETTINGS.asSection() != null) {
            this.defaultRenderer = this.createHologramRenderer();
            MemoryDataKey memoryDataKey = new MemoryDataKey();
            ((DataKey)memoryDataKey).b($e$1, gw.DEFAULT_HOLOGRAM_RENDERER_SETTINGS.asSection().getValues(true));
            PersistenceLoader.b(this.defaultRenderer, ((DataKey)memoryDataKey).z1($e$1));
        }
    }

    public void addLine(String string) {
        this.lines.add(new iH(this, string, true, -1, this.createHologramRenderer()));
        this.onDespawn();
    }

    public void addLine(String string, iI iI2) {
        this.lines.add(new iH(this, string, iI2));
        this.onDespawn();
    }

    public void addTemporaryLine(String string, int n2) {
        this.lines.add(new iH(this, string, false, n2, this.createHologramRenderer()));
        this.onDespawn();
    }

    public void addTemporaryLine(String string, int n2, iI iI2) {
        this.lines.add(new iH(this, string, false, n2, iI2));
        this.onDespawn();
    }

    public void clear() {
        for (iH iH2 : this.lines) {
            iH2.qs();
        }
        this.lines.clear();
    }

    private iI createHologramRenderer() {
        iI iI2 = this.createRenderer(gw.DEFAULT_HOLOGRAM_RENDERER.asString());
        if (iJ.boK.getRegisteredListeners().length > 0) {
            iJ iJ2 = new iJ(this.npc, iI2, false);
            Bukkit.getPluginManager().callEvent((Event)iJ2);
            iI2 = iJ2.qv();
        }
        return iI2;
    }

    private iI createNameRenderer() {
        String string = SpigotUtil.oE()[1] >= 20 ? $e$2 : $e$3;
        iI iI2 = this.createRenderer(string);
        if (iJ.boK.getRegisteredListeners().length > 0) {
            iJ iJ2 = new iJ(this.npc, iI2, true);
            Bukkit.getPluginManager().callEvent((Event)iJ2);
            iI2 = iJ2.qv();
        }
        return iI2;
    }

    /*
     * Exception decompiling
     */
    private iI createRenderer(String var1_1) {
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

    private double getHeight(int n2) {
        double d2 = this.lastNameplateVisible ? 0.0 : -this.getLineHeight();
        for (int i2 = 0; i2 <= n2; ++i2) {
            iH iH2 = this.lines.get(i2);
            d2 += iH2.boE + this.getLineHeight();
            if (i2 == n2) continue;
            d2 += iH2.boF;
        }
        return d2;
    }

    @Deprecated
    public Collection<Entity> getHologramEntities() {
        return this.lines.stream().flatMap(iH2 -> iH2.boH.qt().stream()).collect(Collectors.toList());
    }

    public Collection<iI> getHologramRenderers() {
        return this.lines.stream().map(iH2 -> iH2.boH).collect(Collectors.toList());
    }

    public double getLineHeight() {
        return this.lineHeight == -1.0 ? gw.DEFAULT_NPC_HOLOGRAM_LINE_HEIGHT.asDouble() : this.lineHeight;
    }

    public List<String> getLines() {
        return Lists.transform(this.lines, iH2 -> iH2.text);
    }

    @Deprecated
    public Entity getNameEntity() {
        return this.nameLine == null || this.nameLine.boH.qt().size() == 0 ? null : this.nameLine.boH.qt().iterator().next();
    }

    public iI getNameRenderer() {
        return this.nameLine == null ? null : this.nameLine.boH;
    }

    public iI getTemplateRenderer() {
        this.customisedDefaultRenderer = true;
        return this.defaultRenderer == null ? (this.defaultRenderer = new iP()) : this.defaultRenderer;
    }

    public int getViewRange() {
        return this.viewRange;
    }

    public void insertLine(int n2, String string) {
        this.lines.add(n2, new iH(this, string, true, -1, this.createHologramRenderer()));
        this.onDespawn();
    }

    private boolean isVisible(Entity entity) {
        LivingEntity livingEntity;
        return !(entity instanceof LivingEntity) || (livingEntity = (LivingEntity)entity).isVisibleByDefault() && livingEntity.getPotionEffect(PotionEffectType.INVISIBILITY) == null;
    }

    @Override
    public void load(DataKey dataKey) {
        this.clear();
        if (!dataKey.getString($e$8, "").isEmpty()) {
            this.customisedDefaultRenderer = true;
            this.defaultRenderer = null;
            this.defaultRenderer = PersistenceLoader.b(this.createRenderer(dataKey.getString($e$8)), dataKey.z1($e$9));
        }
        for (DataKey dataKey2 : dataKey.z1($e$a).ok()) {
            iH iH2 = new iH(this, dataKey2.A($e$b) ? dataKey2.getString($e$b) : dataKey2.getString(""), true, -1, this.createHologramRenderer());
            iH2.boF = dataKey2.A($e$c) ? dataKey2.getDouble($e$c) : 0.0;
            double d2 = iH2.boE = dataKey2.A($e$d) ? dataKey2.getDouble($e$d) : 0.0;
            if (dataKey2.A($e$1)) {
                PersistenceLoader.b(iH2.boH, dataKey2.z1($e$1));
            }
            this.lines.add(iH2);
        }
    }

    @Override
    public void onDespawn() {
        for (iH iH2 : this.lines) {
            iH2.qs();
        }
        if (this.nameLine != null) {
            this.nameLine.qs();
            this.nameLine = null;
        }
    }

    @Override
    public void onRemove() {
        this.onDespawn();
    }

    public boolean onSeenByPlayer(Player player) {
        if (!this.npc.nv()) {
            return false;
        }
        return this.isVisible(this.npc.jw()) && player.canSee(this.npc.jw());
    }

    @Override
    public void onSpawn() {
        if (!this.npc.nv()) {
            return;
        }
        this.baseHeight = lc.p(this.npc.jw());
        this.lastNameplateVisible = Boolean.parseBoolean(((Object)this.npc.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true)).toString());
    }

    public void removeLine(int n2) {
        if (n2 < 0 || n2 >= this.lines.size()) {
            return;
        }
        this.lines.remove(n2).qs();
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !this.isVisible(this.npc.jw())) {
            this.onDespawn();
            return;
        }
        boolean bl2 = Boolean.parseBoolean(((Object)this.npc.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true)).toString());
        if (this.npc.ne()) {
            if (this.nameLine != null && !bl2) {
                this.nameLine.qs();
                this.nameLine = null;
            } else if (this.nameLine == null && bl2) {
                this.nameLine = new iH(this, this.npc.nc(), this.createNameRenderer());
            }
        }
        Location location = this.npc.jw().getLocation();
        boolean bl3 = gw.HOLOGRAM_ALWAYS_UPDATE_POSITION.asBoolean() || this.lastLoc == null || this.lastLoc.getWorld() != location.getWorld() || this.lastNameplateVisible != bl2 || Math.abs(this.lastEntityBbHeight - lc.p(this.npc.jw())) >= 0.05 || this.lastLoc.distance(location) >= 0.001;
        boolean bl4 = false;
        Vector3d vector3d = new Vector3d(0.0, 0.0, 0.0);
        if (this.t++ >= gw.HOLOGRAM_UPDATE_RATE.asTicks() + lp.sW().nextInt(3)) {
            this.t = 0;
            bl4 = true;
        }
        this.lastNameplateVisible = bl2;
        if (bl3) {
            this.lastLoc = location.clone();
            this.lastEntityBbHeight = lc.p(this.npc.jw());
        }
        if (this.nameLine != null) {
            if (bl4) {
                this.nameLine.setText(this.npc.nc());
            }
            if (bl3 || this.nameLine.boH.qt().size() == 0) {
                this.nameLine.a(vector3d);
                this.nameLine.boH.qt().forEach(entity -> lc.setSneaking(entity, lc.isSneaking(this.npc.jw())));
            }
        }
        for (int i2 = 0; i2 < this.lines.size(); ++i2) {
            iH iH2 = this.lines.get(i2);
            if (iH2.ticks > 0 && --iH2.ticks == 0) {
                this.lines.remove(i2--).qs();
                continue;
            }
            if (bl3 || iH2.boH.qt().size() == 0) {
                vector3d.y = this.getHeight(i2);
                iH2.a(vector3d);
            }
            if (!bl4) continue;
            iH2.setText(iH2.text);
        }
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.B($e$9);
        if (this.defaultRenderer != null && this.customisedDefaultRenderer) {
            dataKey.setString($e$8, this.defaultRenderer instanceof iP ? $e$5 : (this.defaultRenderer instanceof iE ? $e$4 : (this.defaultRenderer instanceof iK ? $e$7 : "")));
            PersistenceLoader.a(this.defaultRenderer, dataKey.z1($e$9));
        }
        dataKey.B($e$a);
        int n2 = 0;
        for (iH iH2 : this.lines) {
            if (!iH2.boG) continue;
            PersistenceLoader.a(iH2.boH, dataKey.z1($e$e + n2 + $e$f));
            dataKey.setString($e$e + n2 + $e$10, iH2.text);
            dataKey.setDouble($e$e + n2 + $e$11, iH2.boF);
            dataKey.setDouble($e$e + n2 + $e$12, iH2.boE);
            ++n2;
        }
    }

    public void setLine(int n2, String string) {
        if (n2 == this.lines.size()) {
            this.addLine(string);
            return;
        }
        this.lines.get(n2).setText(string);
    }

    public void setLineHeight(double d2) {
        this.lineHeight = d2;
        this.onDespawn();
    }

    public void setMargin(int n2, String string, double d2) {
        if (string.equalsIgnoreCase($e$13)) {
            this.lines.get((int)n2).boF = d2;
        } else if (string.equalsIgnoreCase($e$14)) {
            this.lines.get((int)n2).boE = d2;
        }
        this.onDespawn();
    }

    public void setViewRange(int n2) {
        this.viewRange = n2;
        this.onDespawn();
    }

    public static /* synthetic */ NPC access$000(HologramTrait hologramTrait) {
        return hologramTrait.npc;
    }

    public static /* synthetic */ NPC access$100(HologramTrait hologramTrait) {
        return hologramTrait.npc;
    }

    static {
        $e$0 = nL.h("V5RxULpYt4HQLFisQQ==", 2038686680);
        $e$1 = nL.h("6+zmkM+pkvw=", 1832125721);
        $e$2 = nL.h("TkBqiuk2ndAVjamElO/Mdg19", 1160221178);
        $e$3 = nL.h("br7PVkrzGamgRg==", -1692363598);
        $e$4 = nL.h("JcOJrtY4KGvXWiFX17EP", 775570177);
        $e$5 = nL.h("Non4ul2TBA==", -257100859);
        $e$6 = nL.h("30iK+wGlX5xzEk2wG6f/", 494177133);
        $e$7 = nL.h("QUZM3+YoBetko6w=", 1319644862);
        $e$8 = nL.h("VHkYUAK9TL2Wc2+08o5wArWiRGzw", -535452361);
        $e$9 = nL.h("bmwIsksJLqN78YJR+1qagg==", -870467520);
        $e$a = nL.h("gM2DvHA=", 23056226);
        $e$b = nL.h("jech3g==", 1416394769);
        $e$c = nL.h("FiieQpyBKeUPEw==", -1698668750);
        $e$d = nL.h("7Uu/n2gJn8A5ZAuKeg==", 47536153);
        $e$e = nL.h("vskGhf1i", -195150632);
        $e$f = nL.h("aN6ouxLxffMC", 1178521857);
        $e$10 = nL.h("a1GvdjY=", -263340249);
        $e$11 = nL.h("w5XIkuo4BXOWCVI=", 1955438709);
        $e$12 = nL.h("Jm3K6H3f7uZA/3gpsvA=", 1432244506);
        $e$13 = nL.h("D0W/", 882685063);
        $e$14 = nL.h("NWf4D+AA", 1145384672);
        $e$15 = nL.h("rNpVRKkGGvhUxjZwxs1J17UZFasSiDb1Umzr9HW7QZuNeEFL37YVeShC+3D9xA==", -1509647064);
        $e$16 = nL.h("Sj00Z1us4R2YMNOsp7YY6QLvAqRhXv01hg==", -194804177);
        ITEM_MATCHER = Pattern.compile($e$15);
        SUPPORTS_DISPLAY = true;
        try {
            Class.forName($e$16);
        }
        catch (ClassNotFoundException classNotFoundException) {
            SUPPORTS_DISPLAY = false;
        }
    }
}

