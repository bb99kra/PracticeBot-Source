/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.clip.placeholderapi.expansion.PlaceholderExpansion
 *  org.bukkit.Location
 *  org.bukkit.OfflinePlayer
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.hd;
import com.sheldera.practicebot.x.nL;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;

public class gm
extends PlaceholderExpansion {
    private final hd aTq;
    private static final /* synthetic */ String aTr;
    private static final /* synthetic */ String aTs;
    private static final /* synthetic */ String aTt;
    private static final /* synthetic */ String aTu;
    private static final /* synthetic */ String aTv;
    private static final /* synthetic */ String aTw;
    private static final /* synthetic */ String aTx;

    public gm(hd hd2) {
        this.aTq = hd2;
    }

    public String getAuthor() {
        return aTr;
    }

    public String getIdentifier() {
        return aTs;
    }

    public String getVersion() {
        return aTt;
    }

    /*
     * Exception decompiling
     */
    public String onRequest(OfflinePlayer var1_1, String var2_2) {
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

    public boolean persist() {
        return true;
    }

    private static /* synthetic */ int b(Location location, NPC nPC, NPC nPC2) {
        return Double.compare(nPC.jw().getLocation().distanceSquared(location), nPC2.jw().getLocation().distanceSquared(location));
    }

    private static /* synthetic */ boolean a(OfflinePlayer offlinePlayer, NPC nPC) {
        return nPC != null && nPC.jw() != offlinePlayer;
    }

    static {
        aTr = nL.h("+r2SJQZyDtE=", 1002913548);
        aTs = nL.h("Snrp1CW69+I=", -126501499);
        aTt = nL.h("TweYx5w=", 124833971);
        aTu = nL.h("EAB85gz3oCdzrhgHwb0=", 1246208668);
        aTv = nL.h("6CZtTUxEX4X29cRsz6x+3Ok=", -486862485);
        aTw = nL.h("HW8Mm1tVuBXJCD5VnFCE", -1349753414);
        aTx = nL.h("j5WrNSN29ToNqW9rPe6mhPY=", -1129873309);
    }
}

