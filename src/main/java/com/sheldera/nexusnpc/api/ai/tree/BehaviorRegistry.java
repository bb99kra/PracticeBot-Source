/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$1;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$2;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$3;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$4;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$6;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$7;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorFactory;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorSignals;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class BehaviorRegistry {
    private final Map<String, BehaviorRegistry$BehaviorFactory> aqr = new HashMap<String, BehaviorRegistry$BehaviorFactory>();
    private final ExpressionRegistry aqs;
    final BehaviorSignals aqt;
    private static final /* synthetic */ String aqu;
    private static final /* synthetic */ String aqv;
    private static final /* synthetic */ String aqw;
    private static final /* synthetic */ String aqx;
    private static final /* synthetic */ String aqy;
    private static final /* synthetic */ String aqz;
    private static final /* synthetic */ String aqA;
    private static final /* synthetic */ String aqB;
    private static final /* synthetic */ String aqC;
    private static final /* synthetic */ String aqD;
    private static final /* synthetic */ String aqE;
    private static final /* synthetic */ String aqF;
    private static final /* synthetic */ String aqG;
    private static final /* synthetic */ String aqH;
    private static final /* synthetic */ String aqI;
    private static final /* synthetic */ String aqJ;
    private static final /* synthetic */ String aqK;
    private static final /* synthetic */ String aqL;
    private static final /* synthetic */ String aqM;
    private static final /* synthetic */ String aqN;
    private static final /* synthetic */ String aqO;
    private static final /* synthetic */ String aqP;
    private static final /* synthetic */ String aqQ;
    private static final /* synthetic */ String aqR;
    private static final /* synthetic */ String aqS;
    private static final /* synthetic */ String aqT;
    private static final /* synthetic */ String aqU;
    private static final /* synthetic */ String aqV;
    private static final /* synthetic */ String aqW;
    private static final /* synthetic */ String aqX;
    private static final /* synthetic */ String aqY;
    private static final /* synthetic */ String aqZ;
    private static final /* synthetic */ String ara;
    private static final /* synthetic */ String arb;
    private static final /* synthetic */ String arc;
    private static final /* synthetic */ String ard;
    private static final /* synthetic */ String are;
    private static final /* synthetic */ String arf;
    private static final /* synthetic */ String arg;
    private static final /* synthetic */ String arh;
    private static final /* synthetic */ String ari;

    public BehaviorRegistry(ExpressionRegistry expressionRegistry) {
        this.aqs = expressionRegistry;
        this.aqt = new BehaviorSignals();
        this.jA();
    }

    public BehaviorRegistry(ExpressionRegistry expressionRegistry, BehaviorSignals behaviorSignals) {
        this.aqs = expressionRegistry;
        this.aqt = behaviorSignals;
        this.jA();
    }

    public Behavior a(String string, DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        BehaviorRegistry$BehaviorFactory behaviorRegistry$BehaviorFactory = this.aqr.get(string.toLowerCase(Locale.ROOT));
        if (behaviorRegistry$BehaviorFactory == null) {
            return null;
        }
        return behaviorRegistry$BehaviorFactory.create(dataKey, behaviorRegistry$BehaviorContext);
    }

    public ExpressionRegistry ig() {
        return this.aqs;
    }

    public BehaviorSignals jz() {
        return this.aqt;
    }

    public boolean bs(String string) {
        return this.aqr.containsKey(string.toLowerCase(Locale.ROOT));
    }

    protected int a(String string, ExpressionScope expressionScope) {
        if (string == null || string.isEmpty()) {
            return 20;
        }
        int n2 = SpigotUtil.d1(string);
        if (n2 >= 0) {
            return n2;
        }
        ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
        return (int)expressionRegistry$ExpressionValue.c(expressionScope);
    }

    public void a(String string, BehaviorRegistry$BehaviorFactory behaviorRegistry$BehaviorFactory) {
        this.aqr.put(string.toLowerCase(), behaviorRegistry$BehaviorFactory);
    }

    public void jA() {
        this.a(aqu, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = dataKey != null ? dataKey.getString("") : ari;
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            return new BehaviorRegistry$1(this, expressionRegistry$ExpressionValue, behaviorRegistry$BehaviorContext, string);
        });
        this.a(aqv, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, "", dataKey, "");
            if (string.isEmpty() && dataKey != null) {
                string = dataKey.getString("");
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            return () -> {
                String string = expressionRegistry$ExpressionValue.d(behaviorRegistry$BehaviorContext.jF());
                this.aqt.j(behaviorRegistry$BehaviorContext.getNPC(), string);
                return BehaviorStatus.SUCCESS;
            };
        });
        this.a(aqw, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, arg, dataKey, null);
            String string2 = behaviorRegistry$BehaviorContext.a(1, arh, dataKey, null);
            if (string == null || string2 == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue2 = this.aqs.k1(string2);
            return () -> {
                Object object = expressionRegistry$ExpressionValue.a(behaviorRegistry$BehaviorContext.jF());
                NPC nPC = null;
                if (object instanceof String) {
                    String string = (String)object;
                    try {
                        UUID uUID = UUID.fromString(string);
                        nPC = NexusCoreAPI.il().o(uUID);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            int n2 = Integer.parseInt(string);
                            nPC = NexusCoreAPI.il().N(n2);
                        }
                        catch (NumberFormatException numberFormatException) {}
                    }
                } else if (object instanceof Number) {
                    int n3 = ((Number)object).intValue();
                    nPC = NexusCoreAPI.il().N(n3);
                }
                if (nPC == null) {
                    return BehaviorStatus.FAILURE;
                }
                this.aqt.d(nPC.iE(), expressionRegistry$ExpressionValue2.d(behaviorRegistry$BehaviorContext.jF()));
                return BehaviorStatus.SUCCESS;
            };
        });
        this.a(aqx, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, "", dataKey, "");
            if (string.isEmpty() && dataKey != null) {
                string = dataKey.getString("");
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            return () -> {
                String string = expressionRegistry$ExpressionValue.d(behaviorRegistry$BehaviorContext.jF());
                this.aqt.bt(string);
                return BehaviorStatus.SUCCESS;
            };
        });
        this.a(aqy, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, "", dataKey, "");
            if (string.isEmpty() && dataKey != null) {
                string = dataKey.getString("");
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            return new BehaviorRegistry$2(this, behaviorRegistry$BehaviorContext, expressionRegistry$ExpressionValue);
        });
        this.a(aqz, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> () -> BehaviorStatus.SUCCESS);
        this.a(aqA, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, arf, dataKey, aqM);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = NexusCoreAPI.ig().k1(string);
            if (dataKey == null || !dataKey.oo()) {
                return null;
            }
            return new BehaviorRegistry$3(this, expressionRegistry$ExpressionValue, behaviorRegistry$BehaviorContext);
        });
        this.a(aqB, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> () -> BehaviorStatus.FAILURE);
        this.a(aqC, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, aqZ, dataKey, null);
            String string2 = behaviorRegistry$BehaviorContext.a(1, are, dataKey, null);
            if (string == null || string2 == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string2);
            return () -> {
                Object object = expressionRegistry$ExpressionValue.a(behaviorRegistry$BehaviorContext.jF());
                behaviorRegistry$BehaviorContext.getMemory().a(string, object);
                return BehaviorStatus.SUCCESS;
            };
        });
        this.a(aqD, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, ard, dataKey, null);
            if (string == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            return new BehaviorRegistry$4(this, expressionRegistry$ExpressionValue, behaviorRegistry$BehaviorContext);
        });
        this.a(aqE, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, aqZ, dataKey, null);
            String string2 = behaviorRegistry$BehaviorContext.a(1, ara, dataKey, arb);
            if (string == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string2);
            String string3 = arc + string;
            return () -> {
                long l2 = (long)behaviorRegistry$BehaviorContext.getMemory().c(string3, 0.0);
                Duration duration = SpigotUtil.a(expressionRegistry$ExpressionValue.d(behaviorRegistry$BehaviorContext.jF()), TimeUnit.MILLISECONDS);
                if (System.currentTimeMillis() - l2 >= duration.toMillis()) {
                    behaviorRegistry$BehaviorContext.getMemory().a(string3, System.currentTimeMillis());
                    return BehaviorStatus.SUCCESS;
                }
                return BehaviorStatus.FAILURE;
            };
        });
        this.a(aqF, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, aqZ, dataKey, null);
            if (string == null) {
                return null;
            }
            return () -> {
                behaviorRegistry$BehaviorContext.getMemory().n0(string);
                return BehaviorStatus.SUCCESS;
            };
        });
        this.a(aqG, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> () -> {
            behaviorRegistry$BehaviorContext.getMemory().clear();
            return BehaviorStatus.SUCCESS;
        });
        this.a(aqH, (DataKey var1_1, BehaviorRegistry$BehaviorContext var2_2) -> {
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
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        this.a(aqI, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            Map<String, String> map = behaviorRegistry$BehaviorContext.a(1, dataKey);
            String string = behaviorRegistry$BehaviorContext.a(map, aqK, aqR);
            String string2 = behaviorRegistry$BehaviorContext.a(map, aqM, aqS);
            if (string == null) {
                string = aqT;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue2 = this.aqs.k1(string2);
            return new BehaviorRegistry$6(this, behaviorRegistry$BehaviorContext, expressionRegistry$ExpressionValue, expressionRegistry$ExpressionValue2);
        });
        this.a(aqJ, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            Map<String, String> map = behaviorRegistry$BehaviorContext.a(3, dataKey);
            String string = behaviorRegistry$BehaviorContext.a(map, aqK, aqL);
            String string2 = behaviorRegistry$BehaviorContext.a(map, aqM, aqN);
            String string3 = behaviorRegistry$BehaviorContext.a(map, aqO, aqP);
            String string4 = behaviorRegistry$BehaviorContext.a(map, aqQ, aqR);
            if (string == null || string2 == null || string3 == null) {
                return null;
            }
            if (string4 == null) {
                string4 = aqQ;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.aqs.k1(string);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue2 = this.aqs.k1(string2);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue3 = this.aqs.k1(string3);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue4 = this.aqs.k1(string4);
            return new BehaviorRegistry$7(this, behaviorRegistry$BehaviorContext, expressionRegistry$ExpressionValue, expressionRegistry$ExpressionValue2, expressionRegistry$ExpressionValue3, expressionRegistry$ExpressionValue4);
        });
    }

    static {
        aqu = nL.h("qnJVDQ==", -435130442);
        aqv = nL.h("zzALt2nY5TMqQCU=", 539012453);
        aqw = nL.h("THz/lCx1rxOo9gnl0D0=", -585644096);
        aqx = nL.h("iQ39CXE3j3e7XxErAl90Oa+Q", -1331294119);
        aqy = nL.h("whg1ie0NdqfzNFHs5n14", 1516643132);
        aqz = nL.h("yU0OWKqM6w==", 661332110);
        aqA = nL.h("1aqbVcrY", -1123892086);
        aqB = nL.h("3VnQHA==", 134359721);
        aqC = nL.h("YuFv", -1807630623);
        aqD = nL.h("Mmolg7qf0ZQNTA==", 1154160372);
        aqE = nL.h("hL2YUIPSYnQ=", 1548644814);
        aqF = nL.h("jTz7pMNg", -544242842);
        aqG = nL.h("68LmSBAIv+fIgw6q", -601916663);
        aqH = nL.h("iikkEBPC", -424720138);
        aqI = nL.h("iHoNzti7", -1771685954);
        aqJ = nL.h("dhtNlXLQXa4y3xc=", -1151166560);
        aqK = nL.h("Gg==", -1454738777);
        aqL = nL.h("Uw==", 1068389855);
        aqM = nL.h("Qw==", 1096478472);
        aqN = nL.h("Pg==", -1661437941);
        aqO = nL.h("5Q==", -1225545806);
        aqP = nL.h("hA==", -911255073);
        aqQ = nL.h("kA==", -1257439950);
        aqR = nL.h("M8LJJ+HN", 1970551740);
        aqS = nL.h("ClXZNTKZUR8=", 1443035293);
        aqT = nL.h("6rA=", -1093285909);
        aqU = nL.h("9Q==", -333902310);
        aqV = nL.h("0bFPcTA=", -794735205);
        aqW = nL.h("cDiSQX0=", 788523710);
        aqX = nL.h("0nO2v5sLorLpLR+k+GwT", 46177905);
        aqY = nL.h("7FFR9sFa", 1579918032);
        aqZ = nL.h("IRQO", -769778639);
        ara = nL.h("JjaIwW86X9U=", -1149954164);
        arb = nL.h("4xg=", -285809144);
        arc = nL.h("RSl+HDQhnz6H", 1784153190);
        ard = nL.h("82LR+SwlGIZv", 591538008);
        are = nL.h("IxAz1+E=", 678109251);
        arf = nL.h("1ML2Axo=", 1978891345);
        arg = nL.h("welC", -1817495710);
        arh = nL.h("J6g3FOJY", -1598120376);
        ari = nL.h("cwU=", 1801922098);
    }
}

