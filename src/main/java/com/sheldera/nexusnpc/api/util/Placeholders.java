/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  me.clip.placeholderapi.PlaceholderAPI
 *  org.bukkit.Location
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.server.PluginDisableEvent
 */
package com.sheldera.nexusnpc.api.util;

import com.google.common.collect.ImmutableSet;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Placeholders$PlaceholderFunction;
import com.sheldera.nexusnpc.api.util.Placeholders$PlaceholderProvider;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.PluginDisableEvent;

public class Placeholders
implements Listener {
    private static final Pattern aLL;
    private static Boolean aLM;
    private static final List<Placeholders$PlaceholderProvider> aLN;
    private static final Pattern aLO;
    private static final Collection<String> aLP;
    private static final Collection<String> aLQ;
    private static final /* synthetic */ String aLR;
    private static final /* synthetic */ String aLS;
    private static final /* synthetic */ String aLT;
    private static final /* synthetic */ String aLU;
    private static final /* synthetic */ String aLV;
    private static final /* synthetic */ String aLW;
    private static final /* synthetic */ String aLX;
    private static final /* synthetic */ String aLY;
    private static final /* synthetic */ String aLZ;
    private static final /* synthetic */ String aMa;
    private static final /* synthetic */ String aMb;
    private static final /* synthetic */ String aMc;
    private static final /* synthetic */ String aMd;
    private static final /* synthetic */ String aMe;
    private static final /* synthetic */ String aMf;
    private static final /* synthetic */ String aMg;
    private static final /* synthetic */ String aMh;
    private static final /* synthetic */ String aMi;
    private static final /* synthetic */ String aMj;

    private static boolean oD() {
        if (aLM == null) {
            try {
                Class.forName(aLR);
                aLM = true;
            }
            catch (ClassNotFoundException classNotFoundException) {
                aLM = false;
            }
        }
        return aLM;
    }

    public static boolean T(String string) {
        try {
            if (Placeholders.oD() && PlaceholderAPI.containsPlaceholders((String)string)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return aLO.matcher(string).find();
    }

    /*
     * Exception decompiling
     */
    private static String a(Location var0, String var1_1, Entity var2_2) {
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

    @EventHandler
    private static void onNexusDisable(PluginDisableEvent pluginDisableEvent) {
        if (pluginDisableEvent.getPlugin().getName().equals(aLZ)) {
            aLN.clear();
        }
    }

    public static void a(Pattern pattern, Placeholders$PlaceholderFunction placeholders$PlaceholderFunction) {
        if (pattern.pattern().charAt(0) != '<') {
            pattern = Pattern.compile('<' + pattern.pattern() + '>', pattern.flags());
        }
        aLN.add(new Placeholders$PlaceholderProvider(pattern, placeholders$PlaceholderFunction));
    }

    public static String a(String string, CommandSender commandSender, NPC nPC) {
        return Placeholders.a(string, commandSender, nPC, false);
    }

    /*
     * Exception decompiling
     */
    private static String a(String var0, CommandSender var1_1, NPC var2_2, boolean var3_3) {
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

    public static String a(String string, OfflinePlayer offlinePlayer) {
        if (offlinePlayer == null || !offlinePlayer.isOnline() && !offlinePlayer.hasPlayedBefore()) {
            return Placeholders.b(string, offlinePlayer);
        }
        if (string == null) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Matcher matcher = aLO.matcher(string);
        while (matcher.find()) {
            String string2 = "";
            String string3 = matcher.group(1);
            string2 = aLQ.contains(string3) ? offlinePlayer.getName() : (aLP.contains(string3) ? offlinePlayer.getUniqueId().toString() : (offlinePlayer.getPlayer() != null ? Placeholders.a(offlinePlayer.getPlayer().getLocation(), string3, (Entity)offlinePlayer.getPlayer()) : string3));
            matcher.appendReplacement(stringBuffer, "");
            stringBuffer.append(string2);
        }
        matcher.appendTail(stringBuffer);
        string = stringBuffer.toString();
        return Placeholders.b(string, offlinePlayer);
    }

    public static String b(String string, CommandSender commandSender, NPC nPC) {
        return Placeholders.a(string, commandSender, nPC, true);
    }

    private static String b(String string, OfflinePlayer offlinePlayer) {
        if (!Placeholders.oD()) {
            return string;
        }
        try {
            return PlaceholderAPI.setPlaceholders((OfflinePlayer)offlinePlayer, (String)string);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return string;
        }
    }

    private static /* synthetic */ int a(Location location, NPC nPC, NPC nPC2) {
        return Double.compare(nPC.jw().getLocation().distanceSquared(location), nPC2.jw().getLocation().distanceSquared(location));
    }

    private static /* synthetic */ boolean a(Entity entity, NPC nPC) {
        return nPC != null && nPC.jw() != entity;
    }

    static {
        aLR = nL.h("NaK62SHtGOhtvJa9RXgYozjuJaxqnJZjH54QbzLxX3HD2mjRiw==", 1621375040);
        aLS = nL.h("jc1ngsL5mde9OEI5lkLs", -818092734);
        aLT = nL.h("xkaREnAL+c3BWj9AQ3Yn1qzZAnAH", -1076684843);
        aLU = nL.h("SY+Cern/pMgF9L+n", -2080036969);
        aLV = nL.h("k8ByDIFJBWWSFXA6/yEE", 734446039);
        aLW = nL.h("Nb+O1hza3TTpNYNsqWewTA==", -922529811);
        aLX = nL.h("tMfZd8mVO9r8BrpP/FyNAQ==", -2020528301);
        aLY = nL.h("jo/3fjsxUg==", 2140731372);
        aLZ = nL.h("QtEp4ZMkH+A=", 590237088);
        aMa = nL.h("nDpc7Q==", 95159780);
        aMb = nL.h("Xak=", -242558930);
        aMc = nL.h("Ye/R", -38289361);
        aMd = nL.h("2T4C/2k=", 1893540111);
        aMe = nL.h("PWCB422+IswXQJAamtUecqy7t8bpuMmTUSdVytQU3IW2Ag4bk5ylueaXvW2tVMECXbbUqCqo03ppeLtcmt3lr0gNjkpU8W/WuXR/DZw5h2KA+aYDdHhRKdgzRq1KMS2nnuhsPxe2xU1FijDrGQk+", -1062931739);
        aMf = nL.h("/ZIyd+xjMonVX+hs26Aonw67yHKKvLX+Ly+n5fOXVr8raxS90QnKpDOk/jiyl02mO/w6NoFv4yFJ6lChkmRYcNvIi1fckl9Q5Qwp4ErkxqsbqJCaF786WZUUbXdUgCf574MjSwCSq4pLUFXHPefGJJ37lflTgUCGatMwAkGiBUe1R1QXSDFz6NPwbpxJoC/VRYc=", 494073238);
        aMg = nL.h("Iq/7PNdpKwdMNkXV8w==", -1405021390);
        aMh = nL.h("mtu+M+33ZVw=", -1003677832);
        aMi = nL.h("czmQ", 1921395089);
        aMj = nL.h("KnPUqNs2Vwk=", 1610662665);
        aLL = Pattern.compile(aMe);
        aLM = null;
        aLN = new ArrayList<Placeholders$PlaceholderProvider>();
        aLO = Pattern.compile(aMf);
        aLP = ImmutableSet.of((Object)aMg);
        aLQ = ImmutableSet.of((Object)aMh, (Object)aMi, (Object)aMj);
    }
}

