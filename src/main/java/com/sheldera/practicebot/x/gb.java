/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fX;
import com.sheldera.practicebot.x.fZ;
import com.sheldera.practicebot.x.ga;
import com.sheldera.practicebot.x.nL;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;

public class gb {
    private final Consumer<fZ> aQw;
    private final Consumer<fZ> aQx;
    private final Supplier<Boolean> aQy;
    private final Set<fX> aQz = new HashSet<fX>();
    private final boolean aQA;
    private final BiConsumer<String, Throwable> aQB;
    private final Consumer<String> aQC;
    private final boolean logErrors;
    private final boolean logResponseStatusText;
    private final boolean logSentData;
    private final String aQD;
    private final String aQE;
    private final int aQF;
    private final Consumer<Runnable> aQG;
    public static String aQH;
    private static String aQI;
    private static ScheduledExecutorService aQJ;
    private static final /* synthetic */ String aQK;
    private static final /* synthetic */ String aQL;
    private static final /* synthetic */ String aQM;
    private static final /* synthetic */ String aQN;
    private static final /* synthetic */ String aQO;
    private static final /* synthetic */ String aQP;
    private static final /* synthetic */ String aQQ;
    private static final /* synthetic */ String aQR;
    private static final /* synthetic */ String aQS;
    private static final /* synthetic */ String aQT;
    private static final /* synthetic */ String aQU;
    private static final /* synthetic */ String aQV;
    private static final /* synthetic */ String aQW;
    private static final /* synthetic */ String aQX;
    private static final /* synthetic */ String aQY;
    private static final /* synthetic */ String aQZ;
    private static final /* synthetic */ String aRa;
    private static final /* synthetic */ String aRb;
    private static final /* synthetic */ String aRc;
    private static final /* synthetic */ String aRd;
    private static final /* synthetic */ String aRe;
    private static final /* synthetic */ String aRf;
    private static final /* synthetic */ String aRg;
    private static final /* synthetic */ String aRh;
    private static final /* synthetic */ String aRi;

    public gb(String string, String string2, int n2, boolean bl2, Consumer<fZ> consumer, Consumer<fZ> consumer2, Consumer<Runnable> consumer3, Supplier<Boolean> supplier, BiConsumer<String, Throwable> biConsumer, Consumer<String> consumer4, boolean bl3, boolean bl4, boolean bl5) {
        this.aQD = string;
        this.aQE = string2;
        this.aQF = n2;
        this.aQA = bl2;
        this.aQw = consumer;
        this.aQx = consumer2;
        this.aQG = consumer3;
        this.aQy = supplier;
        this.aQB = biConsumer;
        this.aQC = consumer4;
        this.logErrors = bl3;
        this.logSentData = bl4;
        this.logResponseStatusText = bl5;
        this.checkRelocation();
        if (bl2) {
            this.startSubmitting();
        }
    }

    public void a(fX fX2) {
        this.aQz.add(fX2);
    }

    private void checkRelocation() {
        if (System.getProperty(aQK) == null || !System.getProperty(aQK).equals(aQL)) {
            String string = new String(new byte[]{111, 114, 103, 46, 98, 115, 116, 97, 116, 115});
            String string2 = new String(new byte[]{121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101});
            if (gb.class.getPackage().getName().startsWith(string) || gb.class.getPackage().getName().startsWith(string2)) {
                throw new IllegalStateException(aQM);
            }
        }
    }

    private void a(ga ga2) {
        if (this.logSentData) {
            this.aQC.accept(aQN + ga2.toString());
        }
        String string = String.format(aQI, this.aQD);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(string).openConnection();
        byte[] byArray = gb.compress(ga2.toString());
        httpsURLConnection.setRequestMethod(aQO);
        httpsURLConnection.addRequestProperty(aQP, aQQ);
        httpsURLConnection.addRequestProperty(aQR, aQS);
        httpsURLConnection.addRequestProperty(aQT, aQU);
        httpsURLConnection.addRequestProperty(aQV, String.valueOf(byArray.length));
        httpsURLConnection.setRequestProperty(aQW, aQQ);
        httpsURLConnection.setRequestProperty(aQX, aQY);
        httpsURLConnection.setDoOutput(true);
        try (Object object = new DataOutputStream(httpsURLConnection.getOutputStream());){
            ((FilterOutputStream)object).write(byArray);
        }
        object = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));){
            String string2;
            while ((string2 = bufferedReader.readLine()) != null) {
                ((StringBuilder)object).append(string2);
            }
        }
        if (this.logResponseStatusText) {
            this.aQC.accept(aQZ + object);
        }
    }

    private void startSubmitting() {
        Runnable runnable = () -> {
            if (!this.aQA || !this.aQy.get().booleanValue()) {
                aQJ.shutdown();
                return;
            }
            if (this.aQG != null) {
                this.aQG.accept(this::submitData);
            } else {
                this.submitData();
            }
        };
        long l2 = (long)(60000.0 * (3.0 + Math.random() * 3.0));
        long l3 = (long)(60000.0 * (Math.random() * 30.0));
        aQJ.schedule(runnable, l2, TimeUnit.MILLISECONDS);
        aQJ.scheduleAtFixedRate(runnable, l2 + l3, 1800000L, TimeUnit.MILLISECONDS);
    }

    private void submitData() {
        fZ fZ2 = new fZ();
        this.aQw.accept(fZ2);
        fZ fZ3 = new fZ();
        this.aQx.accept(fZ3);
        ga[] gaArray = (ga[])this.aQz.stream().map(fX2 -> fX2.a(this.aQB, this.logErrors)).filter(Objects::nonNull).toArray(ga[]::new);
        fZ3.g(aRa, this.aQF);
        fZ3.a(aRb, gaArray);
        fZ2.a(aRc, fZ3.oV());
        fZ2.s(aRd, this.aQE);
        fZ2.s(aRe, aQH);
        ga ga2 = fZ2.oV();
        aQJ.execute(() -> {
            block2: {
                try {
                    this.a(ga2);
                }
                catch (Exception exception) {
                    if (!this.logErrors) break block2;
                    this.aQB.accept(aRg, exception);
                }
            }
        });
    }

    private static byte[] compress(String string) {
        if (string == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);){
            gZIPOutputStream.write(string.getBytes(StandardCharsets.UTF_8));
        }
        return byteArrayOutputStream.toByteArray();
    }

    static {
        aQK = nL.h("hbGKEViPwy0jbZPVInN+ow45gGI=", -1055913869);
        aQL = nL.h("S4HOJiA=", -1318554397);
        aQM = nL.h("Zm9TlKfgG+Dhxy5mY+5u0o9b7mniEMTMj8O3tQ/h/3caJ72LmaX3W4bFJvLnl62qH9KLX/en", 114196739);
        aQN = nL.h("OXJDMS55POkUCRM5GDr3sMoTKcNwAdFb10Q=", 662831592);
        aQO = nL.h("l0gsrQ==", 1192491850);
        aQP = nL.h("NEarBvwz", 300798619);
        aQQ = nL.h("kMjxCKtHDG/QxuN11X0zQg==", -166779760);
        aQR = nL.h("7I+nAb+auUo4Ag==", 1411865524);
        aQS = nL.h("yWz1Kzw=", -758401523);
        aQT = nL.h("czhiwq2j3RQbxVkeF1a/tA==", -4687729);
        aQU = nL.h("4IWBHg==", 1123740558);
        aQV = nL.h("PS7iCyA22W1jwRixMoo=", -2085917649);
        aQW = nL.h("nsrxoPOErMn+FX6b", 1735921241);
        aQX = nL.h("yhBckI68F9utlA==", 872088785);
        aQY = nL.h("20jrva2bvv9wlpUVb1qKgFs=", -1854645627);
        aQZ = nL.h("roQuLFrD/HzHP00kIolLhvLRlzTP1kGZwKEYcpufJ332AGBPerC2dlENvw==", -1073505831);
        aRa = nL.h("TwM=", 1985781250);
        aRb = nL.h("+DGTHcMs1U597iN0", -705066986);
        aRc = nL.h("zDD3KprVaQ==", -1029507399);
        aRd = nL.h("ZUx5M/Gy5y2efQ==", 930034291);
        aRe = nL.h("ZozJk2VS1zmjwfyZGmQ=", -1101457729);
        aRf = nL.h("aR2GJiTZkhOotfpCH5Q=", -380845606);
        aRg = nL.h("NCv0wKRz2cSMUkxWLuH6khwYCjkWjkxAwwFW24AZU8dAzfes", -602547356);
        aRh = nL.h("eGtAjXo=", -1189518915);
        aRi = nL.h("31LJy9awNZBxD4d9/jkt9xnYsFKn+xA9zhTqtqxR2UVP", -707553151);
        aQH = aRh;
        aQI = aRi;
        aQJ = Executors.newScheduledThreadPool(1, runnable -> new Thread(runnable, aRf));
    }
}

