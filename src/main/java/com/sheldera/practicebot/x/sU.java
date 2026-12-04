/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.trim.TrimMaterial
 *  org.bukkit.inventory.meta.trim.TrimPattern
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.ob;
import com.sheldera.practicebot.x.sV;
import com.sheldera.practicebot.x.sW;
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.te;
import com.sheldera.practicebot.x.tg;
import com.sheldera.practicebot.x.tk;
import com.sheldera.practicebot.x.tl;
import com.sheldera.practicebot.x.tm;
import com.sheldera.practicebot.x.tn;
import com.sheldera.practicebot.x.to;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.vm;
import java.util.Locale;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;

public class sU
implements Listener {
    private final PracticeBotPlugin deB;
    private final te deC;
    private final sW deD;
    private static final long deE = 250L;
    private static final /* synthetic */ String deF;
    private static final /* synthetic */ String deG;
    private static final /* synthetic */ String deH;
    private static final /* synthetic */ String deI;
    private static final /* synthetic */ String deJ;
    private static final /* synthetic */ String deK;
    private static final /* synthetic */ String deL;
    private static final /* synthetic */ String deM;
    private static final /* synthetic */ String deN;
    private static final /* synthetic */ String deO;
    private static final /* synthetic */ String deP;
    private static final /* synthetic */ String deQ;
    private static final /* synthetic */ String deR;
    private static final /* synthetic */ String deS;
    private static final /* synthetic */ String deT;
    private static final /* synthetic */ String deU;
    private static final /* synthetic */ String deV;
    private static final /* synthetic */ String deW;
    private static final /* synthetic */ String deX;
    private static final /* synthetic */ String deY;
    private static final /* synthetic */ String deZ;
    private static final /* synthetic */ String dfa;
    private static final /* synthetic */ String dfb;
    private static final /* synthetic */ String dfc;
    private static final /* synthetic */ String dfd;
    private static final /* synthetic */ String dfe;
    private static final /* synthetic */ String dff;
    private static final /* synthetic */ String dfg;
    private static final /* synthetic */ String dfh;
    private static final /* synthetic */ String dfi;
    private static final /* synthetic */ String dfj;
    private static final /* synthetic */ String dfk;
    private static final /* synthetic */ String dfl;
    private static final /* synthetic */ String dfm;
    private static final /* synthetic */ String dfn;
    private static final /* synthetic */ String dfo;
    private static final /* synthetic */ String dfp;
    private static final /* synthetic */ String dfq;
    private static final /* synthetic */ String dfr;
    private static final /* synthetic */ String dfs;
    private static final /* synthetic */ String dft;
    private static final /* synthetic */ String dfu;
    private static final /* synthetic */ String dfv;
    private static final /* synthetic */ String dfw;
    private static final /* synthetic */ String dfx;
    private static final /* synthetic */ String dfy;
    private static final /* synthetic */ String dfz;
    private static final /* synthetic */ String dfA;
    private static final /* synthetic */ String dfB;
    private static final /* synthetic */ String dfC;
    private static final /* synthetic */ String dfD;
    private static final /* synthetic */ String dfE;
    private static final /* synthetic */ String dfF;
    private static final /* synthetic */ String dfG;
    private static final /* synthetic */ String dfH;
    private static final /* synthetic */ String dfI;
    private static final /* synthetic */ String dfJ;
    private static final /* synthetic */ String dfK;
    private static final /* synthetic */ String dfL;
    private static final /* synthetic */ String dfM;
    private static final /* synthetic */ String dfN;
    private static final /* synthetic */ String dfO;
    private static final /* synthetic */ String dfP;
    private static final /* synthetic */ String dfQ;
    private static final /* synthetic */ String dfR;
    private static final /* synthetic */ String dfS;
    private static final /* synthetic */ String dfT;
    private static final /* synthetic */ String dfU;
    private static final /* synthetic */ String dfV;
    private static final /* synthetic */ String dfW;
    private static final /* synthetic */ String dfX;
    private static final /* synthetic */ String dfY;
    private static final /* synthetic */ String dfZ;
    private static final /* synthetic */ String dga;
    private static final /* synthetic */ String dgb;
    private static final /* synthetic */ String dgc;
    private static final /* synthetic */ String dgd;
    private static final /* synthetic */ String dge;
    private static final /* synthetic */ String dgf;
    private static final /* synthetic */ String dgg;
    private static final /* synthetic */ String dgh;
    private static final /* synthetic */ String dgi;
    private static final /* synthetic */ String dgj;
    private static final /* synthetic */ String dgk;
    private static final /* synthetic */ String dgl;
    private static final /* synthetic */ String dgm;
    private static final /* synthetic */ String dgn;
    private static final /* synthetic */ String dgo;
    private static final /* synthetic */ String dgp;
    private static final /* synthetic */ String dgq;
    private static final /* synthetic */ String dgr;
    private static final /* synthetic */ String dgs;
    private static final /* synthetic */ String dgt;
    private static final /* synthetic */ String dgu;
    private static final /* synthetic */ String dgv;
    private static final /* synthetic */ String dgw;
    private static final /* synthetic */ String dgx;
    private static final /* synthetic */ String dgy;
    private static final /* synthetic */ String dgz;
    private static final /* synthetic */ String dgA;
    private static final /* synthetic */ String dgB;
    private static final /* synthetic */ String dgC;
    private static final /* synthetic */ String dgD;
    private static final /* synthetic */ String dgE;
    private static final /* synthetic */ String dgF;
    private static final /* synthetic */ String dgG;
    private static final /* synthetic */ String dgH;
    private static final /* synthetic */ String dgI;
    private static final /* synthetic */ String dgJ;
    private static final /* synthetic */ String dgK;
    private static final /* synthetic */ String dgL;
    private static final /* synthetic */ String dgM;
    private static final /* synthetic */ String dgN;
    private static final /* synthetic */ String dgO;
    private static final /* synthetic */ String dgP;
    private static final /* synthetic */ String dgQ;
    private static final /* synthetic */ String dgR;
    private static final /* synthetic */ String dgS;
    private static final /* synthetic */ String dgT;
    private static final /* synthetic */ String dgU;
    private static final /* synthetic */ String dgV;
    private static final /* synthetic */ String dgW;
    private static final /* synthetic */ String dgX;
    private static final /* synthetic */ String dgY;
    private static final /* synthetic */ String dgZ;
    private static final /* synthetic */ String dha;
    private static final /* synthetic */ String dhb;
    private static final /* synthetic */ String dhc;
    private static final /* synthetic */ String dhd;
    private static final /* synthetic */ String dhe;
    private static final /* synthetic */ String dhf;
    private static final /* synthetic */ String dhg;
    private static final /* synthetic */ String dhh;
    private static final /* synthetic */ String dhi;
    private static final /* synthetic */ String dhj;
    private static final /* synthetic */ String dhk;
    private static final /* synthetic */ String dhl;
    private static final /* synthetic */ String dhm;
    private static final /* synthetic */ String dhn;
    private static final /* synthetic */ String dho;
    private static final /* synthetic */ String dhp;
    private static final /* synthetic */ String dhq;
    private static final /* synthetic */ String dhr;
    private static final /* synthetic */ String dhs;
    private static final /* synthetic */ String dht;
    private static final /* synthetic */ String dhu;

    public sU(PracticeBotPlugin practiceBotPlugin) {
        this.deB = practiceBotPlugin;
        this.deC = practiceBotPlugin.BH();
        this.deD = practiceBotPlugin.Bt();
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        boolean bl2;
        HumanEntity humanEntity = inventoryClickEvent.getWhoClicked();
        if (!(humanEntity instanceof Player)) {
            return;
        }
        Player player = (Player)humanEntity;
        humanEntity = inventoryClickEvent.getInventory();
        InventoryHolder inventoryHolder = humanEntity.getHolder();
        boolean bl3 = bl2 = inventoryHolder instanceof to || inventoryHolder instanceof tm || inventoryHolder instanceof tn || inventoryHolder instanceof tl || inventoryHolder instanceof tk;
        if (bl2 && this.deC.b(player, (Inventory)humanEntity)) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        if (bl2 && !this.deB.Bj()) {
            inventoryClickEvent.setCancelled(true);
            player.closeInventory();
            player.sendMessage(this.deB.Bo());
            return;
        }
        if (!this.deB.Br()) {
            return;
        }
        if (bl2 && this.b(inventoryClickEvent) && this.aA(player)) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        if (inventoryHolder instanceof tm || inventoryHolder instanceof tl || inventoryHolder instanceof tk || inventoryHolder instanceof tn) {
            this.deB.BD().c((Entity)player, () -> {
                try {
                    player.clearActiveItem();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            });
        }
        if (inventoryHolder instanceof to) {
            to to2 = (to)inventoryHolder;
            this.a(inventoryClickEvent, player, to2);
            return;
        }
        if (inventoryHolder instanceof tm) {
            tm tm2 = (tm)inventoryHolder;
            this.a(inventoryClickEvent, player, tm2);
            return;
        }
        if (inventoryHolder instanceof tn) {
            tn tn2 = (tn)inventoryHolder;
            this.a(inventoryClickEvent, player, tn2);
            return;
        }
        if (inventoryHolder instanceof tl) {
            tl tl2 = (tl)inventoryHolder;
            this.a(inventoryClickEvent, player, tl2);
            return;
        }
        if (inventoryHolder instanceof tk) {
            tk tk2 = (tk)inventoryHolder;
            this.a(inventoryClickEvent, player, (Inventory)humanEntity, tk2);
        }
    }

    /*
     * Exception decompiling
     */
    private void a(InventoryClickEvent var1_1, Player var2_2, to var3_3) {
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

    private void a(Player player, to to2, nN nN2, String string) {
        if (to2.Nd()) {
            this.deC.e(player, nN2);
            return;
        }
        this.a(player, nN2, string);
    }

    private String cX(int n2) {
        tc tc2;
        sV sV2 = this.deD.LO();
        if (sV2 != null && (tc2 = sV2.cZ(n2)) != null) {
            String string = tc2.Mu();
            if (string != null && !string.isBlank() && !dfa.equalsIgnoreCase(string)) {
                return string;
            }
            return tc2.getKey();
        }
        return switch (n2) {
            case 10 -> deO;
            case 11 -> deF;
            case 13 -> deL;
            case 15 -> deI;
            case 16 -> deR;
            case 22 -> deU;
            default -> null;
        };
    }

    private void a(Player player, nN nN2, String string) {
        if (player.hasPermission(string) || player.hasPermission(this.deB.Bs().yK())) {
            this.deC.aI(player);
            this.deB.BE().a(player, nN2);
        } else {
            player.sendMessage(nY.cK(dfb));
        }
    }

    /*
     * Exception decompiling
     */
    private void a(InventoryClickEvent var1_1, Player var2_2, tm var3_3) {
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

    /*
     * Exception decompiling
     */
    private void a(InventoryClickEvent var1_1, Player var2_2, tn var3_3) {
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

    /*
     * Unable to fully structure code
     */
    private void a(InventoryClickEvent var1_1, Player var2_2, tl var3_3) {
        block113: {
            block115: {
                block114: {
                    var4_4 = var1_1.getRawSlot();
                    if (var4_4 >= (var5_5 = var1_1.getInventory()).getSize()) {
                        if (var1_1.isShiftClick()) {
                            var1_1.setCancelled(true);
                        }
                        return;
                    }
                    var1_1.setCancelled(true);
                    var6_6 = uk.Oa().getById(var3_3.Fq());
                    if (var6_6 == null) {
                        var2_2.closeInventory();
                        return;
                    }
                    var7_7 = var6_6.ah(nM.class);
                    if (var7_7 == null) {
                        var2_2.closeInventory();
                        return;
                    }
                    if (var4_4 < 0) {
                        return;
                    }
                    var8_8 = this.deD.LR();
                    var9_9 = null;
                    var10_10 = null;
                    if (var8_8 != null && (var9_9 = var8_8.cZ(var4_4)) != null) {
                        var10_10 = this.a(var9_9);
                    }
                    if (var10_10 == null) {
                        switch (var4_4) {
                            case 50: {
                                v0 = sU.deU;
                                break;
                            }
                            case 48: {
                                v0 = sU.dfu;
                                break;
                            }
                            case 24: {
                                v0 = sU.dgg;
                                break;
                            }
                            case 31: {
                                v0 = sU.dgh;
                                break;
                            }
                            case 33: {
                                v0 = sU.dgi;
                                break;
                            }
                            case 35: {
                                v0 = sU.dgj;
                                break;
                            }
                            case 20: {
                                v0 = sU.dgk;
                                break;
                            }
                            case 29: {
                                v0 = sU.dgl;
                                break;
                            }
                            case 13: {
                                v0 = sU.dgm;
                                break;
                            }
                            case 22: {
                                v0 = sU.dgn;
                                break;
                            }
                            case 40: {
                                v0 = sU.dgo;
                                break;
                            }
                            case 44: {
                                v0 = sU.dgp;
                                break;
                            }
                            default: {
                                v0 = var10_10 = null;
                            }
                        }
                    }
                    if (var10_10 == null || !this.deC.b(var2_2, var9_9)) {
                        return;
                    }
                    var11_11 = false;
                    var12_12 = false;
                    var13_13 = null;
                    var14_14 = var10_10;
                    var15_15 = -1;
                    switch (var14_14.hashCode()) {
                        case 94756344: {
                            if (!var14_14.equals(sU.deU)) break;
                            var15_15 = 0;
                            break;
                        }
                        case 3015911: {
                            if (!var14_14.equals(sU.dfu)) break;
                            var15_15 = 1;
                            break;
                        }
                        case 1446686868: {
                            if (!var14_14.equals(sU.dgq)) break;
                            var15_15 = 2;
                            break;
                        }
                        case 890061396: {
                            if (!var14_14.equals(sU.dgg)) break;
                            var15_15 = 3;
                            break;
                        }
                        case -1774953774: {
                            if (!var14_14.equals(sU.dgr)) break;
                            var15_15 = 4;
                            break;
                        }
                        case -1220934547: {
                            if (!var14_14.equals(sU.dgm)) break;
                            var15_15 = 5;
                            break;
                        }
                        case 132685210: {
                            if (!var14_14.equals(sU.dgs)) break;
                            var15_15 = 6;
                            break;
                        }
                        case 1069952181: {
                            if (!var14_14.equals(sU.dgn)) break;
                            var15_15 = 7;
                            break;
                        }
                        case 500069135: {
                            if (!var14_14.equals(sU.dgt)) break;
                            var15_15 = 8;
                            break;
                        }
                        case 1735676010: {
                            if (!var14_14.equals(sU.dgh)) break;
                            var15_15 = 9;
                            break;
                        }
                        case -943460304: {
                            if (!var14_14.equals(sU.dgu)) break;
                            var15_15 = 10;
                            break;
                        }
                        case 93922241: {
                            if (!var14_14.equals(sU.dgo)) break;
                            var15_15 = 11;
                            break;
                        }
                        case 1211634993: {
                            if (!var14_14.equals(sU.dgv)) break;
                            var15_15 = 12;
                            break;
                        }
                        case -335078052: {
                            if (!var14_14.equals(sU.dgi)) break;
                            var15_15 = 13;
                            break;
                        }
                        case -832670033: {
                            if (!var14_14.equals(sU.dgw)) break;
                            var15_15 = 14;
                            break;
                        }
                        case -1686783206: {
                            if (!var14_14.equals(sU.dgj)) break;
                            var15_15 = 15;
                            break;
                        }
                        case -7847512: {
                            if (!var14_14.equals(sU.dgk)) break;
                            var15_15 = 16;
                            break;
                        }
                        case -1548738978: {
                            if (!var14_14.equals(sU.dgl)) break;
                            var15_15 = 17;
                            break;
                        }
                        case 1440210123: {
                            if (!var14_14.equals(sU.dgp)) break;
                            var15_15 = 18;
                            break;
                        }
                        case 156173718: {
                            if (!var14_14.equals(sU.dgx)) break;
                            var15_15 = 19;
                            break;
                        }
                        case -22477802: {
                            if (!var14_14.equals(sU.dgy)) break;
                            var15_15 = 20;
                            break;
                        }
                        case 2066487240: {
                            if (!var14_14.equals(sU.dgz)) break;
                            var15_15 = 21;
                            break;
                        }
                        case -565521658: {
                            if (!var14_14.equals(sU.dgA)) break;
                            var15_15 = 22;
                            break;
                        }
                        case 3237038: {
                            if (!var14_14.equals(sU.dff)) break;
                            var15_15 = 23;
                        }
                    }
                    switch (var15_15) {
                        case 0: {
                            var16_17 = this.deB.Bw();
                            if (var16_17 != null) {
                                var16_17.af(var2_2.getUniqueId());
                            }
                            if (this.deB.By() != null) {
                                this.deB.By().af(var2_2.getUniqueId());
                            }
                            if (this.deB.BA() != null) {
                                this.deB.BA().af(var2_2.getUniqueId());
                            }
                            if (this.deB.BC() != null) {
                                this.deB.BC().af(var2_2.getUniqueId());
                            }
                            var2_2.closeInventory();
                            return;
                        }
                        case 1: {
                            var16_18 = this.deB.Bw();
                            if (var16_18 != null) {
                                var16_18.af(var2_2.getUniqueId());
                            }
                            if (this.deB.By() != null) {
                                this.deB.By().af(var2_2.getUniqueId());
                            }
                            if (this.deB.BA() != null) {
                                this.deB.BA().af(var2_2.getUniqueId());
                            }
                            if (this.deB.BC() != null) {
                                this.deB.BC().af(var2_2.getUniqueId());
                            }
                            if (var7_7.tp() == nN.CPVP) {
                                this.deB.Bw().a(var2_2, var6_6, var7_7);
                            } else if (var7_7.tp() == nN.MACE && this.deB.By() != null) {
                                this.deB.By().a(var2_2, var6_6, var7_7);
                            } else if (var7_7.tp() == nN.CART && this.deB.BA() != null) {
                                this.deB.BA().a(var2_2, var6_6, var7_7);
                            } else if (var7_7.tp() == nN.UHC && this.deB.BC() != null) {
                                this.deB.BC().a(var2_2, var6_6, var7_7);
                            } else {
                                this.deC.a(var2_2, var6_6, var7_7, true);
                            }
                            return;
                        }
                        case 2: 
                        case 3: {
                            if (var7_7.uu()) {
                                if (!var1_1.isLeftClick() && !var1_1.isRightClick()) break;
                                var16_19 = vm.fu(var7_7.wa());
                                var7_7.bP(var16_19);
                                var7_7.bQ(var16_19);
                                var7_7.bW(var16_19);
                                var11_11 = true;
                                var13_13 = tg.MATERIAL;
                                break;
                            }
                            var7_7.bO(var7_7.vY().equals(sU.dgB) != false ? sU.dgC : sU.dgB);
                            var11_11 = true;
                            var13_13 = tg.MATERIAL;
                            break;
                        }
                        case 4: 
                        case 5: {
                            if (var7_7.uu()) {
                                if (var1_1.isRightClick()) {
                                    var7_7.bP(vm.fu(var7_7.vZ()));
                                    var11_11 = true;
                                    var13_13 = tg.MATERIAL;
                                    break;
                                }
                                if (!var1_1.isLeftClick()) break;
                                var7_7.bR(vm.fr(var7_7.wb()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            if (var7_7.us() || var7_7.ut()) {
                                var7_7.bR(ob.d(var7_7.tp(), var7_7.wb()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            var7_7.bR(var7_7.wb().equals(sU.dgD) != false ? sU.dgE : sU.dgD);
                            var11_11 = true;
                            var13_13 = tg.ENCHANTMENT;
                            break;
                        }
                        case 6: 
                        case 7: {
                            if (var7_7.uu()) {
                                if (var1_1.isRightClick()) {
                                    var7_7.bQ(vm.fu(var7_7.wa()));
                                    var11_11 = true;
                                    var13_13 = tg.MATERIAL;
                                    break;
                                }
                                if (!var1_1.isLeftClick()) break;
                                var7_7.bS(vm.fr(var7_7.wc()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            if (var7_7.us() || var7_7.ut()) {
                                var7_7.bS(ob.d(var7_7.tp(), var7_7.wc()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            var7_7.bS(var7_7.wc().equals(sU.dgD) != false ? sU.dgE : sU.dgD);
                            var11_11 = true;
                            var13_13 = tg.ENCHANTMENT;
                            break;
                        }
                        case 8: 
                        case 9: {
                            if (var7_7.uu()) {
                                if (var1_1.isRightClick()) {
                                    var7_7.bV(vm.fu(var7_7.wf()));
                                    var11_11 = true;
                                    var13_13 = tg.MATERIAL;
                                    break;
                                }
                                if (!var1_1.isLeftClick()) break;
                                var7_7.bT(vm.fr(var7_7.wd()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            if (var7_7.us() || var7_7.ut()) {
                                var7_7.bT(ob.d(var7_7.tp(), var7_7.wd()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            var7_7.bT(var7_7.wd().equals(sU.dgD) != false ? sU.dgE : sU.dgD);
                            var11_11 = true;
                            var13_13 = tg.ENCHANTMENT;
                            break;
                        }
                        case 10: 
                        case 11: {
                            if (var7_7.uu()) {
                                if (var1_1.isRightClick()) {
                                    var7_7.bW(vm.fu(var7_7.wg()));
                                    var11_11 = true;
                                    var13_13 = tg.MATERIAL;
                                    break;
                                }
                                if (!var1_1.isLeftClick()) break;
                                var7_7.bU(vm.fr(var7_7.we()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            if (var7_7.us() || var7_7.ut()) {
                                var7_7.bU(ob.d(var7_7.tp(), var7_7.we()));
                                var11_11 = true;
                                var13_13 = tg.ENCHANTMENT;
                                break;
                            }
                            var7_7.bU(var7_7.we().equals(sU.dgD) != false ? sU.dgE : sU.dgD);
                            var11_11 = true;
                            var13_13 = tg.ENCHANTMENT;
                            break;
                        }
                        case 12: 
                        case 13: {
                            if (var7_7.uu()) {
                                if (!var1_1.isLeftClick() && !var1_1.isRightClick()) break;
                                var7_7.bV(vm.fu(var7_7.wf()));
                                var11_11 = true;
                                var13_13 = tg.MATERIAL;
                                break;
                            }
                            var7_7.bV(var7_7.wf().equals(sU.dgB) != false ? sU.dgC : sU.dgB);
                            var11_11 = true;
                            var13_13 = tg.MATERIAL;
                            break;
                        }
                        case 14: 
                        case 15: {
                            if (!var7_7.us()) break;
                            var7_7.br(var7_7.uw() == false);
                            var11_11 = true;
                            var13_13 = tg.ENCHANTMENT;
                            break;
                        }
                        case 16: {
                            var16_20 = this.a(var1_1, var2_2);
                            if (var16_20 != null) {
                                var7_7.r(var16_20);
                                if (var7_7.uu() && var6_6.nv() && (var19_24 = var6_6.jw()) instanceof Player) {
                                    var17_25 = (Player)var19_24;
                                    this.deB.BE().Cn().f(var17_25, var7_7);
                                    if (this.deB.BB() != null) {
                                        this.deB.BB().as(var17_25, var7_7);
                                    }
                                } else if (var6_6.nv() && (var19_24 = var6_6.jw()) instanceof Player) {
                                    var18_28 = (Player)var19_24;
                                    this.deB.BE().Cn().b(var18_28, var7_7);
                                }
                                this.deC.c(var2_2, var6_6, var7_7, false);
                                this.deC.a(var2_2, tg.SWORD);
                            }
                            return;
                        }
                        case 17: {
                            if (var7_7.uu()) break;
                            if (var7_7.tp() == nN.NORMAL && var1_1.isShiftClick() && var1_1.isLeftClick()) {
                                v1 = var16_21 = sU.dgF.equalsIgnoreCase(var7_7.wi()) != false || var7_7.ue() == false && (var7_7.tZ() != false || var7_7.ua() != false);
                                if (var16_21) {
                                    var17_26 = Math.max(1, this.deB.a(nN.NORMAL, sU.dgG, 99));
                                    var7_7.bY(sU.dgH);
                                    var7_7.cc(var17_26);
                                    var7_7.bf(false);
                                    var7_7.bg(false);
                                    var7_7.bk(false);
                                } else {
                                    var7_7.bY(sU.dgF);
                                    var7_7.cc(0);
                                    var7_7.bk(false);
                                }
                                var11_11 = true;
                                break;
                            }
                            if (sU.dgF.equalsIgnoreCase(var7_7.wi())) break;
                            var16_22 = this.deC.dh(var7_7.wj());
                            var7_7.cc(var16_22);
                            var7_7.bY(var16_22 > 0 ? sU.dgH : sU.dfa);
                            var11_11 = true;
                            break;
                        }
                        case 18: 
                        case 19: 
                        case 20: 
                        case 21: 
                        case 22: {
                            if (var7_7.uu()) {
                                this.r(var7_7);
                                var11_11 = true;
                                var12_12 = true;
                                break;
                            }
                            if (!var7_7.ut()) break;
                            this.s(var7_7);
                            var11_11 = true;
                            break;
                        }
                    }
                    if (!var11_11) break block113;
                    if (!var7_7.wP() || !var6_6.nv() || !((var18_29 = var6_6.jw()) instanceof Player)) break block114;
                    var14_14 = (Player)var18_29;
                    this.deB.Bv().r((Player)var14_14, var7_7);
                    break block115;
                }
                if (!var7_7.us() || !var6_6.nv() || !((var18_29 = var6_6.jw()) instanceof Player)) ** GOTO lbl-1000
                var15_16 = (Player)var18_29;
                if (this.deB.Bx() != null) {
                    this.deB.Bx().u(var15_16, var7_7);
                } else if (var7_7.ut() && var6_6.nv() && (var18_29 = var6_6.jw()) instanceof Player) {
                    var16_23 = (Player)var18_29;
                    this.deB.BE().Cn().d(var16_23, var7_7);
                    if (this.deB.Bz() != null) {
                        this.deB.Bz().i(var16_23, var7_7);
                    }
                } else if (var7_7.uu() && var6_6.nv() && (var18_29 = var6_6.jw()) instanceof Player) {
                    var17_27 = (Player)var18_29;
                    if (var12_12) {
                        this.deB.BE().Cn().e(var17_27, var7_7);
                    } else {
                        this.deB.BE().Cn().f(var17_27, var7_7);
                    }
                    if (this.deB.BB() != null) {
                        this.deB.BB().as(var17_27, var7_7);
                    }
                } else {
                    this.deB.BE().Cn().a(var6_6, var7_7);
                }
            }
            this.deC.c(var2_2, var6_6, var7_7, false);
            if (var13_13 != null) {
                this.deC.a(var2_2, var13_13);
            } else {
                this.deC.a(var2_2, var9_9, this.deB.Bs().yQ());
            }
        }
    }

    private String a(tc tc2) {
        if (tc2 == null) {
            return null;
        }
        String string = tc2.Mu();
        if (string == null || string.isBlank() || dfa.equalsIgnoreCase(string)) {
            string = tc2.getKey();
        }
        return string == null ? null : string.toLowerCase(Locale.ROOT);
    }

    private boolean a(Player player, tc tc2) {
        if (tc2 == null || tc2.Mw() == null || tc2.Mw().isBlank()) {
            return false;
        }
        this.deC.a(player, tc2, null);
        return true;
    }

    private boolean b(InventoryClickEvent inventoryClickEvent) {
        int n2 = inventoryClickEvent.getRawSlot();
        return n2 >= 0 && n2 < inventoryClickEvent.getView().getTopInventory().getSize();
    }

    private boolean aA(Player player) {
        long l2 = System.currentTimeMillis();
        Long l3 = this.deB.BS().get(player.getUniqueId());
        if (l3 != null && l2 - l3 < 250L) {
            return true;
        }
        this.deB.BS().put(player.getUniqueId(), l2);
        return false;
    }

    private boolean r(nM nM2) {
        boolean bl2 = false;
        String string = vm.fv(this.deB.a(nN.UHC, dgI, dgC));
        String string2 = vm.fv(this.deB.a(nN.UHC, dgJ, dgC));
        String string3 = vm.fv(this.deB.a(nN.UHC, dgK, dgC));
        String string4 = vm.fv(this.deB.a(nN.UHC, dgL, dgC));
        String string5 = vm.ft(this.deB.a(nN.UHC, dgM, dgN));
        String string6 = vm.ft(this.deB.a(nN.UHC, dgO, dgN));
        String string7 = vm.ft(this.deB.a(nN.UHC, dgP, dgN));
        String string8 = vm.ft(this.deB.a(nN.UHC, dgQ, dgN));
        String string9 = this.deB.a(nN.UHC, dgR, dgF);
        int n2 = Math.max(0, this.deB.a(nN.UHC, dgG, 0));
        if (!string.equalsIgnoreCase(nM2.vZ())) {
            nM2.bP(string);
            bl2 = true;
        }
        if (!string2.equalsIgnoreCase(nM2.wa())) {
            nM2.bQ(string2);
            bl2 = true;
        }
        if (!string3.equalsIgnoreCase(nM2.wf())) {
            nM2.bV(string3);
            bl2 = true;
        }
        if (!string4.equalsIgnoreCase(nM2.wg())) {
            nM2.bW(string4);
            bl2 = true;
        }
        if (!string5.equalsIgnoreCase(nM2.wb())) {
            nM2.bR(string5);
            bl2 = true;
        }
        if (!string6.equalsIgnoreCase(nM2.wc())) {
            nM2.bS(string6);
            bl2 = true;
        }
        if (!string7.equalsIgnoreCase(nM2.wd())) {
            nM2.bT(string7);
            bl2 = true;
        }
        if (!string8.equalsIgnoreCase(nM2.we())) {
            nM2.bU(string8);
            bl2 = true;
        }
        if (!string9.equalsIgnoreCase(nM2.wi())) {
            nM2.bY(string9);
            bl2 = true;
        }
        if (nM2.wj() != n2) {
            nM2.cc(n2);
            bl2 = true;
        }
        if (nM2.wl() != null) {
            nM2.r(null);
            bl2 = true;
        }
        return bl2;
    }

    private boolean s(nM nM2) {
        boolean bl2 = false;
        String string = this.deB.a(nN.CART, dgI, dgB);
        String string2 = this.deB.a(nN.CART, dgJ, dgB);
        String string3 = this.deB.a(nN.CART, dgK, dgB);
        String string4 = this.deB.a(nN.CART, dgL, dgB);
        String string5 = ob.e(nN.CART, this.deB.a(nN.CART, dgM, dgD));
        String string6 = ob.e(nN.CART, this.deB.a(nN.CART, dgO, dgD));
        String string7 = ob.e(nN.CART, this.deB.a(nN.CART, dgP, dgE));
        String string8 = ob.e(nN.CART, this.deB.a(nN.CART, dgQ, dgD));
        String string9 = this.deB.a(nN.CART, dgR, dgH);
        int n2 = Math.max(0, this.deB.a(nN.CART, dgG, 2));
        if (!string.equalsIgnoreCase(nM2.vZ())) {
            nM2.bP(string);
            bl2 = true;
        }
        if (!string2.equalsIgnoreCase(nM2.wa())) {
            nM2.bQ(string2);
            bl2 = true;
        }
        if (!string3.equalsIgnoreCase(nM2.wf())) {
            nM2.bV(string3);
            bl2 = true;
        }
        if (!string4.equalsIgnoreCase(nM2.wg())) {
            nM2.bW(string4);
            bl2 = true;
        }
        if (!string5.equalsIgnoreCase(nM2.wb())) {
            nM2.bR(string5);
            bl2 = true;
        }
        if (!string6.equalsIgnoreCase(nM2.wc())) {
            nM2.bS(string6);
            bl2 = true;
        }
        if (!string7.equalsIgnoreCase(nM2.wd())) {
            nM2.bT(string7);
            bl2 = true;
        }
        if (!string8.equalsIgnoreCase(nM2.we())) {
            nM2.bU(string8);
            bl2 = true;
        }
        if (!string9.equalsIgnoreCase(nM2.wi())) {
            nM2.bY(string9);
            bl2 = true;
        }
        if (nM2.wj() != n2) {
            nM2.cc(n2);
            bl2 = true;
        }
        if (nM2.wl() != null) {
            nM2.r(null);
            bl2 = true;
        }
        return bl2;
    }

    private ItemStack a(InventoryClickEvent inventoryClickEvent, Player player) {
        ItemStack itemStack;
        ItemStack itemStack2;
        ItemStack itemStack3 = inventoryClickEvent.getCursor();
        if (itemStack3 != null && !itemStack3.getType().isAir()) {
            return this.z(itemStack3);
        }
        int n2 = inventoryClickEvent.getHotbarButton();
        if (n2 >= 0 && n2 < 9 && (itemStack2 = this.z(itemStack = player.getInventory().getItem(n2))) != null) {
            return itemStack2;
        }
        return this.z(player.getInventory().getItemInMainHand());
    }

    private ItemStack z(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir() || !this.deB.BE().Cn().k(itemStack.getType())) {
            return null;
        }
        ItemStack itemStack2 = itemStack.clone();
        itemStack2.setAmount(1);
        return itemStack2;
    }

    private void a(InventoryClickEvent inventoryClickEvent, Player player, Inventory inventory, tk tk2) {
        tc tc2;
        int n2 = inventoryClickEvent.getRawSlot();
        if (n2 >= inventory.getSize() || n2 < 0) {
            return;
        }
        ItemStack itemStack = inventoryClickEvent.getCursor();
        nN nN2 = tk2.tp();
        sV sV2 = this.deD.LS();
        tc tc3 = tc2 = sV2 == null ? null : sV2.cZ(n2);
        if (!this.deC.b(player, tc2)) {
            return;
        }
        String string = this.cY(n2);
        if (string != null && string.startsWith(dgS)) {
            inventoryClickEvent.setCancelled(true);
            String string2 = this.ea(string);
            if (inventoryClickEvent.isRightClick()) {
                if (string2 != null) {
                    this.deB.a(nN2, string2, dgT, "");
                    this.deB.Bd();
                    this.deC.a(inventory, nN2);
                    this.deC.a(player, tc2, Sound.BLOCK_NOTE_BLOCK_BASS.name());
                    player.sendMessage(nY.cK(dgU));
                }
            } else if (itemStack != null && !itemStack.getType().isAir()) {
                TrimPattern trimPattern = this.deC.ab(itemStack);
                if (trimPattern != null && string2 != null) {
                    String string3 = this.deB.BE().Cn().a(trimPattern);
                    if (string3 != null) {
                        this.deB.a(nN2, string2, dgT, string3);
                        this.deB.Bd();
                        this.deC.a(inventory, nN2);
                        this.deC.a(player, tc2, Sound.BLOCK_NOTE_BLOCK_PLING.name());
                        player.sendMessage(nY.d(dgV, dgW, this.deC.eE(string3)));
                    }
                } else {
                    player.sendMessage(nY.cK(dgX));
                }
            }
            return;
        }
        if (string != null && string.startsWith(dgY)) {
            inventoryClickEvent.setCancelled(true);
            String string4 = this.eb(string);
            if (inventoryClickEvent.isRightClick()) {
                if (string4 != null) {
                    this.deB.a(nN2, string4, dgZ, "");
                    this.deB.Bd();
                    this.deC.a(inventory, nN2);
                    this.deC.a(player, tc2, Sound.BLOCK_NOTE_BLOCK_BASS.name());
                    player.sendMessage(nY.cK(dha));
                }
            } else if (itemStack != null && !itemStack.getType().isAir()) {
                TrimMaterial trimMaterial = this.deC.ac(itemStack);
                if (trimMaterial != null && string4 != null) {
                    String string5 = this.deB.BE().Cn().a(trimMaterial);
                    if (string5 != null) {
                        this.deB.a(nN2, string4, dgZ, string5);
                        this.deB.Bd();
                        this.deC.a(inventory, nN2);
                        this.deC.a(player, tc2, Sound.BLOCK_NOTE_BLOCK_PLING.name());
                        player.sendMessage(nY.d(dhb, dgW, this.deC.eE(string5)));
                    }
                } else {
                    player.sendMessage(nY.cK(dhc));
                }
            }
            return;
        }
        if (string != null && string.startsWith(dhd) && string.endsWith(dhe) && inventoryClickEvent.isShiftClick() && inventoryClickEvent.isRightClick()) {
            inventoryClickEvent.setCancelled(true);
            String string6 = this.ec(string);
            String string7 = this.ed(string);
            if (string6 != null && string7 != null) {
                this.deB.a(nN2, string6, dgT, "");
                this.deB.a(nN2, string7, dgZ, "");
                this.deB.Bd();
                this.deC.a(inventory, nN2);
                this.deC.a(player, tc2, Sound.ENTITY_ITEM_BREAK.name());
                player.sendMessage(nY.cK(dhf));
            }
            return;
        }
        if (dfu.equalsIgnoreCase(string)) {
            inventoryClickEvent.setCancelled(true);
            this.deB.Bd();
            this.deC.aL(player);
            return;
        }
        if (deU.equalsIgnoreCase(string)) {
            inventoryClickEvent.setCancelled(true);
            this.deB.Bd();
            player.closeInventory();
            player.sendMessage(nY.cK(dhg));
            return;
        }
        inventoryClickEvent.setCancelled(true);
    }

    private String cY(int n2) {
        tc tc2;
        sV sV2 = this.deD.LS();
        tc tc3 = tc2 = sV2 == null ? null : sV2.cZ(n2);
        if (tc2 != null && tc2.Mu() != null && !tc2.Mu().isBlank()) {
            return tc2.Mu().toLowerCase(Locale.ROOT);
        }
        if (n2 == this.deC.MI()) {
            return dhh;
        }
        if (n2 == this.deC.MJ()) {
            return dhi;
        }
        if (n2 == this.deC.MK()) {
            return dhj;
        }
        if (n2 == this.deC.ML()) {
            return dhk;
        }
        if (n2 == this.deC.MM()) {
            return dhl;
        }
        if (n2 == this.deC.MN()) {
            return dhm;
        }
        if (n2 == this.deC.MO()) {
            return dhn;
        }
        if (n2 == this.deC.MP()) {
            return dho;
        }
        if (n2 == this.deC.MQ()) {
            return dhp;
        }
        if (n2 == this.deC.MR()) {
            return dhq;
        }
        if (n2 == this.deC.MS()) {
            return dhr;
        }
        if (n2 == this.deC.MT()) {
            return dhs;
        }
        if (n2 == this.deC.MU()) {
            return dfu;
        }
        if (n2 == this.deC.MV()) {
            return deU;
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    private String ea(String var1_1) {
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

    /*
     * Exception decompiling
     */
    private String eb(String var1_1) {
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

    /*
     * Exception decompiling
     */
    private String ec(String var1_1) {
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

    /*
     * Exception decompiling
     */
    private String ed(String var1_1) {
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

    static {
        deF = nL.h("KwjDlA/TRdIVPR9K", -268937904);
        deG = nL.h("DULuK2YB", -476013272);
        deH = nL.h("6R8LmBqsFswSMA==", -1375886808);
        deI = nL.h("vilNPg+NRCgaDw==", -1275394988);
        deJ = nL.h("z2lGsA==", -1203845460);
        deK = nL.h("DMLuqaeJcK0=", -915809248);
        deL = nL.h("OgP67LGCsx7nuQ==", -1044167137);
        deM = nL.h("ttC7qQ==", 1533737493);
        deN = nL.h("oG96XY96XvI=", -1409082330);
        deO = nL.h("iCecPSszoqnLEw==", -1210073701);
        deP = nL.h("qN0S9Q==", -1723129338);
        deQ = nL.h("aQ7NLlj+Ewg=", -471213580);
        deR = nL.h("dsSp4fMhOAHi", 17886760);
        deS = nL.h("/eew", -1906540584);
        deT = nL.h("EU+yqQyrtg==", 68993301);
        deU = nL.h("D41LiA0=", 1536436074);
        deV = nL.h("NjV29sEDaqVLwl53iyETUF2t0qrFIuQV", -599873234);
        deW = nL.h("GyzoLJQpoLtO+8wx3/oNTUv9W4NVbg==", 405122423);
        deX = nL.h("dlB9W+wMZ7ZVlK60coZeuEffEGmNJg==", 1561126916);
        deY = nL.h("KiQVlYrmsAhW6EXseYVFiTjOzUO96Q==", -330773936);
        deZ = nL.h("Tt6OE4fiUwRi73aWxUYKq54O79m5", -1714743731);
        dfa = nL.h("XGeQDA==", 1366131248);
        dfb = nL.h("3HO+ATsXW27WzjybiQ==", 2123530290);
        dfc = nL.h("ddD8zCJfpA==", 211950452);
        dfd = nL.h("PuG9IjoGefhx0CVrsbs=", 1217538822);
        dfe = nL.h("J2QRKUvGh1Mep0xONA==", -706954656);
        dff = nL.h("j1/YgQ==", 650515748);
        dfg = nL.h("V27St1cdzwA=", 766922423);
        dfh = nL.h("oxIqMPB9K95LR6ZO", -1757000279);
        dfi = nL.h("DBcGKFLRDuHeMMw=", 1593504666);
        dfj = nL.h("zMVlLQ==", -572875802);
        dfk = nL.h("1AJZOhn6Krd+YqNZfg==", -1892798556);
        dfl = nL.h("Xlljfd6Q", 1306707415);
        dfm = nL.h("31W/+rfOtWl7wG1UpQ==", 185040321);
        dfn = nL.h("su4Xdr6C", -1098613080);
        dfo = nL.h("p5jkkGCNQnyUOBCqhj1kx/oH", 799682258);
        dfp = nL.h("qE8n+nWddukUouk=", 1962928760);
        dfq = nL.h("6ProlMCX83w87YVWgPwYFU0=", 1839244361);
        dfr = nL.h("42Vy0IDiAeYOeQ==", -758461198);
        dfs = nL.h("AJq0neT4PKV9KZV+U7Tyf70=", -937955021);
        dft = nL.h("h6fXX2ZvpMzNkA==", -462472244);
        dfu = nL.h("Q1gbAA==", -491221716);
        dfv = nL.h("vdihuPt7C5Bt4g==", 1319316073);
        dfw = nL.h("e6NDDDYw/IAsP/E=", 873809859);
        dfx = nL.h("+qryov8Totd69/HnQQ==", 1967768775);
        dfy = nL.h("cjlx/BYe", -1561620462);
        dfz = nL.h("Ot6kEbFZFGfSjrc=", -1423594304);
        dfA = nL.h("L0t1Bw==", 1160501709);
        dfB = nL.h("U1h/CGKmpvTearE=", -775869622);
        dfC = nL.h("6J1QnQ==", 1642482573);
        dfD = nL.h("Xr0/BYux8WXF6Y7k", 1509574554);
        dfE = nL.h("CX2wGeQ=", 926703336);
        dfF = nL.h("UbRb3zuSM3ahlXD9NnBFmXEH6ygc", 1968457368);
        dfG = nL.h("1J0ybNdB7VLdnGv26NU=", 1681094991);
        dfH = nL.h("dK/C/ncYG456Yzq7jD8=", 1736167130);
        dfI = nL.h("D/9ZccYHuA==", -1666821499);
        dfJ = nL.h("qKv0pJjUIFmp", 245614844);
        dfK = nL.h("Y534GhzAHGenKUY=", -45627063);
        dfL = nL.h("yBd+IIVbWkW14YY=", 1811798285);
        dfM = nL.h("HjKkKao=", 1260670925);
        dfN = nL.h("jDxiqmeLNMLNC1imcClUYrY=", -85374471);
        dfO = nL.h("6A4LUIC9+/uhYaU=", 563455529);
        dfP = nL.h("rko6kr5ZoX8r8EOaQLf8/A==", 786320707);
        dfQ = nL.h("Qscgrs2zKaYH8A==", -1570069219);
        dfR = nL.h("uVm8ve0qWb8Uz2Q=", 109658022);
        dfS = nL.h("Zp1U7Q0=", 779605459);
        dfT = nL.h("pVxMyBNhh9FJnRSV0g==", 2043012135);
        dfU = nL.h("5nyBpRjblwlTF4ThDxM=", 235316713);
        dfV = nL.h("DCfAIUmmj5zT0kFLXp2SgcdpUtU=", 971462804);
        dfW = nL.h("mfmo0zjD2D7+L59N+A==", 1148161688);
        dfX = nL.h("zob33wFpQThWaxHn54sYKtVI0hE=", -1231261619);
        dfY = nL.h("TQNANjIjSdlkfLXq0Vw=", 1097594908);
        dfZ = nL.h("wtDsOgMVReSDKLu+G8jiNeAAm4frAg==", 1864579781);
        dga = nL.h("/XT61AoshlMZ0mzoVSP4", 242888222);
        dgb = nL.h("ijVohsKpDDMLQDAu6dUH64Xttg==", 915304906);
        dgc = nL.h("pOvJmMSNP+SU0Kpv", 686777817);
        dgd = nL.h("x8ccGT6R+EqozI+Cr3lG91UEXLiCxcZxr550EuI=", -1172230677);
        dge = nL.h("ZkuJbM03yZu0QLumCnLaAjKd07zKqw==", -1515392251);
        dgf = nL.h("tm4O8LpGuA==", -648900658);
        dgg = nL.h("K8HFaadMdsbyLAvb", -2057014788);
        dgh = nL.h("qbUf4f9sdew=", 1815084460);
        dgi = nL.h("fJ13S2U+6GTuvjVPUsbLIZ0=", -794961644);
        dgj = nL.h("3cQ4NaDFwzfHvCQ=", -148243643);
        dgk = nL.h("rua3uF6EqDo=", -1457170335);
        dgl = nL.h("Tv+o2/fEKw==", 1237137878);
        dgm = nL.h("EDjQQ1ZR", 1044568301);
        dgn = nL.h("ckXKoWhNaptXUQ==", 416978644);
        dgo = nL.h("ssxhgfw=", 437447388);
        dgp = nL.h("Z/sHLQkQ5p539E40zQTyLQ==", 243561724);
        dgq = nL.h("7SOrdrBPPGDs5u3w", 70932323);
        dgr = nL.h("+1CnnixJbXIzJuKGnMAABI4j0Jxc", 230939595);
        dgs = nL.h("mIsLLaKeD+vutozqW8k/b2LLDlU9ZV86Og==", -97351369);
        dgt = nL.h("QJ6DOL4RZSuZ/iLhtowPEwHX3RwYTy4=", -624586565);
        dgu = nL.h("XmAjIlPJZoZ7D/mkDjHtVUqyZG0=", 316846927);
        dgv = nL.h("KvDTsjYdJzfgHhGXQuJAXy7CQbQNZ3Bj", 490760563);
        dgw = nL.h("kFh8x8gAMbiYFBBKXhYfa2rR", -124981943);
        dgx = nL.h("K4WAdy3G62SiT6LUWhwC", 234375973);
        dgy = nL.h("Ie2NelYESDnvRcaF5WWa", 1965563769);
        dgz = nL.h("Zmz6eusiDAkkHo98ux3c9g==", -637885541);
        dgA = nL.h("COMHPPtsvgbgIjVzqIHKJQ==", 1405438651);
        dgB = nL.h("73T9XnZkvJyH", -1178861613);
        dgC = nL.h("kqdRV4Kpgw==", -1403051100);
        dgD = nL.h("QKggARewNxITKQ==", -1500940871);
        dgE = nL.h("w6rhpNe15sQVXpzL/FXcQA==", -242031553);
        dgF = nL.h("NF6RylBW", 1762260235);
        dgG = nL.h("LFU+ou/pO907XLv7Ej8=", -1017748711);
        dgH = nL.h("Xn8k+7A=", -2067163675);
        dgI = nL.h("HDcBwAIrotg27wuIyl1eJTx3129T", -210811524);
        dgJ = nL.h("CEXtEp6r3nceT9IV/yip6sMWuJdTqcjw5Q==", -962291647);
        dgK = nL.h("Wft8Ps/UW4IK3qFno7MoFsr5/RvlwWM=", -821877446);
        dgL = nL.h("mq/tQS9pwSsyIr6F9mIMaVGIuB8=", 1826381859);
        dgM = nL.h("6ApEaYNPEywC1yVjpawXXxyXDBE=", 1445484041);
        dgN = nL.h("p4Nq0OSAHH5xYgK+", -1378003187);
        dgO = nL.h("53hKxVvghhlEMr6ky+Y3B1+szH4SEjxW", -928334745);
        dgP = nL.h("hPUUJTDnPlT1G/sjGG8QTGrq5Y/kng==", -401620297);
        dgQ = nL.h("a5cZZ+yeaRjJM+g71Ok38XV1NA==", 867481549);
        dgR = nL.h("mrGxS+dmTaNrW1B1", -636335631);
        dgS = nL.h("xvsy4PRRt6WKiJl3pQ==", 375278479);
        dgT = nL.h("QcQ9i+/prQ==", 661808396);
        dgU = nL.h("ispBkYnKkvhvigB5FHsbE+oMpa4+WWOtGrzHFg9gCrSEtJ81", -1429537234);
        dgV = nL.h("MSZPB2UII7KdD1HrE1mLeQdiHomEmJX1DtWeRCeJ2TM=", -1752401304);
        dgW = nL.h("TpYVhWRp", 1675830657);
        dgX = nL.h("s6zOLMjB6nGj8wrSuyw6cR6mwR1whtJ5sSgv/WpxO/RfcHDC", 1610902981);
        dgY = nL.h("1AytQBqhX+AKTRE79a4=", -287429446);
        dgZ = nL.h("WJB7in6bhXw=", 1870169592);
        dha = nL.h("HbZuedJlRrmKAVhdVPrXV04thbgokYWRPTATkgY98tQSO+g5uA==", -1163564529);
        dhb = nL.h("mx+5mL9/IGwRuhB1yKKpnE53czuQjVGKzSzBCZq90utu", -570847039);
        dhc = nL.h("1fzxdQlXyYLwfsjzU+c8f07nqup4jv8d6TD1tYQ3lSNT6YnK/A==", 607679742);
        dhd = nL.h("lMPMfRFa", -1334667532);
        dhe = nL.h("SFHyDpM=", 160269452);
        dhf = nL.h("lXpyTBuu79XPBC86wtRwHfxnGNq4SWH/4tB64wOR/CY=", -1703111115);
        dhg = nL.h("Z+fM9kRfF0nE32PoRjQuvws/0PuJGA==", -1686066207);
        dhh = nL.h("eWLMUitg695o778YmnTjtuZjJg==", -615627390);
        dhi = nL.h("A+OFclhFwf58NawXqg5mX/gd", -1179582858);
        dhj = nL.h("+cziq2UFND8fn3PJvWZoOdw=", 25971410);
        dhk = nL.h("wDiMbJfPwe8IBkAd0tqpM26y", 452905603);
        dhl = nL.h("UNnb2DkNjJBHyUsiRXm7PbtxOwk=", -2089143110);
        dhm = nL.h("USQKNnQpbd4GhXIV/We/DeV7fw==", -1951162355);
        dhn = nL.h("GkMHj+6ubBeNVvwA5X8bwVZS", -255102235);
        dho = nL.h("KoIYtjLQNBXSBDuN8a/UmVIQdw==", -524657087);
        dhp = nL.h("dgWAq6g7vpBT/FqHcrZae18=", 1235163178);
        dhq = nL.h("Hitwygyqm+p4cit2Q99ydg==", -1170111684);
        dhr = nL.h("uW69bLeh7PbLa7GdYfSg", -24029782);
        dhs = nL.h("e6uP7L423db9WhiGij7ZSg==", -150930624);
        dht = nL.h("MuIAk/I=", -1775451242);
        dhu = nL.h("LriSJA==", -1087041723);
    }
}

