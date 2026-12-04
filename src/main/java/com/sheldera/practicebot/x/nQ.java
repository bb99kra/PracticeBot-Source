/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.nP;
import com.sheldera.practicebot.x.nR;
import com.sheldera.practicebot.x.nS;
import com.sheldera.practicebot.x.nT;
import com.sheldera.practicebot.x.nU;
import com.sheldera.practicebot.x.nV;
import com.sheldera.practicebot.x.nW;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.uw;
import com.sheldera.practicebot.x.ux;
import com.sheldera.practicebot.x.uz;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class nQ {
    private static final int cmA = 4;
    private static final long cmB = 300L;
    private static final long cmC = 604800L;
    private static final int cmD = 3;
    private static final int cmE = 256;
    private static final int cmF = 120000;
    private static final int cmG = 128;
    private static final SecureRandom cmH;
    private static final byte[] cmI;
    private static final String cmJ;
    private static final String cmK;
    private static final String cmL;
    private static final String cmM;
    private final PracticeBotPlugin cmN;
    private final nO cmO;
    private final uw cmP = new uw();
    private ScheduledTask cmQ;
    private volatile boolean cmR;
    private volatile long cmS;
    private volatile String cmT = cmV;
    private volatile uz cmU;
    private static final /* synthetic */ String cmV;
    private static final /* synthetic */ String cmW;
    private static final /* synthetic */ String cmX;
    private static final /* synthetic */ String cmY;
    private static final /* synthetic */ String cmZ;
    private static final /* synthetic */ String cna;
    private static final /* synthetic */ String cnb;
    private static final /* synthetic */ String cnc;
    private static final /* synthetic */ String cnd;
    private static final /* synthetic */ String cne;
    private static final /* synthetic */ String cnf;
    private static final /* synthetic */ String cng;
    private static final /* synthetic */ String cnh;
    private static final /* synthetic */ String cni;
    private static final /* synthetic */ String cnj;
    private static final /* synthetic */ String cnk;
    private static final /* synthetic */ String cnl;
    private static final /* synthetic */ String cnm;
    private static final /* synthetic */ String cnn;
    private static final /* synthetic */ String cno;
    private static final /* synthetic */ String cnp;
    private static final /* synthetic */ String cnq;
    private static final /* synthetic */ String cnr;
    private static final /* synthetic */ String cns;
    private static final /* synthetic */ String cnt;
    private static final /* synthetic */ String cnu;
    private static final /* synthetic */ String cnv;
    private static final /* synthetic */ String cnw;
    private static final /* synthetic */ String cnx;
    private static final /* synthetic */ String cny;
    private static final /* synthetic */ String cnz;
    private static final /* synthetic */ String cnA;
    private static final /* synthetic */ String cnB;
    private static final /* synthetic */ String cnC;
    private static final /* synthetic */ String cnD;
    private static final /* synthetic */ String cnE;
    private static final /* synthetic */ String cnF;
    private static final /* synthetic */ String cnG;
    private static final /* synthetic */ String cnH;
    private static final /* synthetic */ String cnI;
    private static final /* synthetic */ String cnJ;
    private static final /* synthetic */ String cnK;
    private static final /* synthetic */ String cnL;
    private static final /* synthetic */ String cnM;
    private static final /* synthetic */ String cnN;
    private static final /* synthetic */ String cnO;
    private static final /* synthetic */ String cnP;
    private static final /* synthetic */ String cnQ;
    private static final /* synthetic */ String cnR;
    private static final /* synthetic */ String cnS;
    private static final /* synthetic */ String cnT;
    private static final /* synthetic */ String cnU;
    private static final /* synthetic */ String cnV;
    private static final /* synthetic */ String cnW;
    private static final /* synthetic */ String cnX;
    private static final /* synthetic */ String cnY;
    private static final /* synthetic */ String cnZ;
    private static final /* synthetic */ String coa;
    private static final /* synthetic */ String cob;
    private static final /* synthetic */ String coc;
    private static final /* synthetic */ String cod;
    private static final /* synthetic */ String coe;
    private static final /* synthetic */ String cof;
    private static final /* synthetic */ String cog;
    private static final /* synthetic */ String coh;
    private static final /* synthetic */ String coi;
    private static final /* synthetic */ String coj;
    private static final /* synthetic */ String cok;
    private static final /* synthetic */ String col;
    private static final /* synthetic */ String com;
    private static final /* synthetic */ String conn;
    private static final /* synthetic */ String coo;
    private static final /* synthetic */ String cop;
    private static final /* synthetic */ String coq;
    private static final /* synthetic */ String cor;
    private static final /* synthetic */ String cos;
    private static final /* synthetic */ String cot;
    private static final /* synthetic */ String cou;
    private static final /* synthetic */ String cov;
    private static final /* synthetic */ String cow;
    private static final /* synthetic */ String cox;
    private static final /* synthetic */ String coy;
    private static final /* synthetic */ String coz;
    private static final /* synthetic */ String coA;
    private static final /* synthetic */ String coB;
    private static final /* synthetic */ String coC;
    private static final /* synthetic */ String coD;
    private static final /* synthetic */ String coE;
    private static final /* synthetic */ String coF;
    private static final /* synthetic */ String coG;
    private static final /* synthetic */ String coH;
    private static final /* synthetic */ String coI;
    private static final /* synthetic */ String coJ;
    private static final /* synthetic */ String coK;
    private static final /* synthetic */ String coL;
    private static final /* synthetic */ String coM;
    private static final /* synthetic */ String coNN;

    public nQ(PracticeBotPlugin practiceBotPlugin, nO nO2) {
        this.cmN = practiceBotPlugin;
        this.cmO = nO2;
    }

    public void zS() {
        uz uz2 = ux.j(this.Ai());
        if (!uz2.Ao()) {
            this.d("Release integrity verification failed: " + uz2.hk(), false);
            return;
        }
        this.cmU = uz2;
        String string = this.Ag();
        if (string.isEmpty()) {
            this.d(cmW, false);
            return;
        }
        if (this.cA(string)) {
            nR nR2 = this.a(string, cmX, 0L);
            if (nR2.Ao()) {
                this.a(null, nR2.Aq(), cmY);
                return;
            }
            this.a(false, null, cmZ);
            return;
        }
        nR nR3 = this.a(string, cna, 604800L);
        if (nR3.Ao()) {
            if (!this.cC(nR3.Aq())) {
                this.d(cnb, false);
                return;
            }
            this.cmR = true;
            this.cmS = nR3.Ap();
            this.cmT = cnc;
            this.cmN.a(true, cnd);
            this.cmN.cj(cne);
            this.zW();
            return;
        }
        this.b(false, null, cmZ);
    }

    public boolean zT() {
        return this.cj(324508639);
    }

    public boolean cj(int n2) {
        return this.cmR && this.cmP.cj(n2);
    }

    public String zU() {
        return this.cmT;
    }

    public long zV() {
        return this.cmS;
    }

    public void r(CommandSender commandSender) {
        if (!this.t(commandSender)) {
            this.l(commandSender, nY.cK(cnf));
            return;
        }
        if (this.cmN.Bf() || this.zT()) {
            this.l(commandSender, nY.cK(cng));
            return;
        }
        String string = this.Ag();
        if (string.isEmpty()) {
            this.l(commandSender, nY.cK(cnh));
            this.d(cmW, false);
            return;
        }
        this.l(commandSender, nY.cK(cni));
        if (this.cA(string)) {
            this.a(true, commandSender, cnj);
            return;
        }
        this.b(true, commandSender, cnj);
    }

    public void j(CommandSender commandSender, String string) {
        if (!this.t(commandSender)) {
            this.l(commandSender, nY.cK(cnf));
            return;
        }
        String string2 = nP.normalize(string);
        if (string2.isEmpty()) {
            this.l(commandSender, nY.cK(cnk));
            return;
        }
        this.cmO.ct(string2);
        this.l(commandSender, nY.cK(cnl));
        if (this.cA(string2)) {
            this.a(true, commandSender, cnm);
            return;
        }
        this.b(true, commandSender, cnm);
    }

    public void s(CommandSender commandSender) {
        if (!this.t(commandSender)) {
            this.l(commandSender, nY.cK(cnf));
            return;
        }
        String string = this.Ag();
        if (!this.cA(string)) {
            this.l(commandSender, nY.cK(cnn));
            return;
        }
        try {
            String string2 = nW.c(string, this.Af(), this.cmN.getDescription().getVersion());
            this.l(commandSender, nY.cK(cno));
            this.l(commandSender, string2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.l(commandSender, nY.cK(cnp));
        }
    }

    public void k(CommandSender commandSender, String string) {
        if (!this.t(commandSender)) {
            this.l(commandSender, nY.cK(cnf));
            return;
        }
        String string2 = this.Ag();
        if (!this.cA(string2)) {
            this.l(commandSender, nY.cK(cnn));
            return;
        }
        if (!this.Ah()) {
            this.l(commandSender, nY.cK(cnq));
            return;
        }
        try {
            String string3 = nW.cJ(string);
            nT nT2 = this.a(string3, cmX, string2, null, 0L);
            if (!nT2.Ao()) {
                this.cmN.getLogger().warning("Rejected manual offline lease: " + nT2.hk());
                this.l(commandSender, nY.cK(cnr));
                return;
            }
            if (this.a(string3, nT2.Aq(), cns)) {
                this.l(commandSender, nY.cK(cnt));
            } else {
                this.l(commandSender, nY.cK(cnr));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.l(commandSender, nY.cK(cnr));
        }
    }

    public void shutdown() {
        if (this.cmQ != null) {
            this.cmQ.cancel();
            this.cmQ = null;
        }
        this.cmP.clear();
    }

    private void a(boolean bl2, CommandSender commandSender, String string) {
        String string2 = this.Ag();
        if (!this.cA(string2)) {
            this.cmN.BD().n(() -> {
                this.a(coM, true, commandSender);
                this.l(commandSender, nY.cK(cnq));
            });
            return;
        }
        if (!this.Ah()) {
            this.cmN.BD().n(() -> {
                this.a(coM, true, commandSender);
                this.l(commandSender, nY.cK(cnq));
            });
            return;
        }
        this.cmN.BD().o(() -> {
            nS nS2 = this.cw(string2);
            this.cmN.BD().n(() -> {
                if (nS2.Ar()) {
                    if (this.a(nS2.At(), nS2.Aq(), string)) {
                        this.l(commandSender, nY.cK(coI));
                    } else {
                        this.l(commandSender, nY.cK(cnq));
                    }
                    return;
                }
                this.a("Offline license activation failed: " + nS2.As(), true, commandSender);
                this.l(commandSender, nY.cK(cnq));
            });
        });
    }

    private boolean a(String string, String string2, String string3) {
        if (!this.cC(string2)) {
            this.d(cnu, true);
            return false;
        }
        if (this.cmQ != null) {
            this.cmQ.cancel();
            this.cmQ = null;
        }
        this.cmR = true;
        this.cmS = System.currentTimeMillis();
        Object object = this.cmT = string3 == null ? cnv : "valid:" + string3;
        if (string != null && !string.isBlank()) {
            this.cx(string);
        }
        this.cmN.a(true, cnw);
        this.cmN.cj(cnw);
        return this.cmN.Bf();
    }

    private void b(boolean bl2, CommandSender commandSender, String string) {
        if (!bl2 && !this.zX()) {
            this.zW();
            return;
        }
        if (!this.Ah()) {
            this.cmN.BD().n(() -> {
                this.d(coL, true);
                if (commandSender != null) {
                    this.l(commandSender, nY.cK(cnq));
                }
            });
            return;
        }
        String string2 = this.Ag();
        if (string2.isEmpty()) {
            this.cmN.BD().n(() -> {
                this.d(cmW, false);
                if (commandSender != null) {
                    this.l(commandSender, nY.cK(cnh));
                }
            });
            return;
        }
        this.cmN.BD().o(() -> {
            nS nS2 = this.cv(string2);
            this.cmN.BD().n(() -> {
                if (nS2.Ar()) {
                    boolean bl3 = this.a(nS2.At(), nS2.Aq(), System.currentTimeMillis(), string);
                    if (bl3 && commandSender != null) {
                        this.l(commandSender, nY.cK(coI));
                    } else if (!bl3 && commandSender != null) {
                        this.l(commandSender, nY.cK(cnq));
                    }
                    return;
                }
                if (!bl2 && this.cmR && !this.cu(nS2.As()) && System.currentTimeMillis() - this.cmS <= 604800000L) {
                    this.cmT = coJ;
                    this.cmN.getLogger().warning(coK);
                    this.A(true);
                    return;
                }
                this.zY();
                this.a("License validation failed: " + nS2.As(), true, commandSender);
                if (commandSender != null) {
                    this.l(commandSender, nY.cK(cnq));
                }
            });
        });
    }

    private boolean a(String string, String string2, long l2, String string3) {
        if (!this.cC(string2)) {
            this.d(cnx, true);
            return false;
        }
        this.cmR = true;
        this.cmS = l2;
        this.cmT = string3 == null ? cnv : "valid:" + string3;
        this.cx(string);
        this.cmN.a(true, cnw);
        this.cmN.cj(cnw);
        this.zW();
        return this.cmN.Bf();
    }

    private void d(String string, boolean bl2) {
        this.a(string, bl2, null);
    }

    private void a(String string, boolean bl2, CommandSender commandSender) {
        this.cmR = false;
        this.cmP.clear();
        this.cmT = string == null ? cny : string;
        this.cmN.getLogger().severe("LICENSE ERROR: " + this.cmT);
        this.cmN.a(false, this.cmT);
        if (bl2) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (commandSender != null && player.equals((Object)commandSender)) continue;
                this.cmN.BD().c((Entity)player, () -> {
                    if (this.t((CommandSender)player)) {
                        player.sendMessage(nY.cK(cnq));
                    }
                });
            }
        }
    }

    private void zW() {
        this.A(false);
    }

    private void A(boolean bl2) {
        if (this.cmQ != null) {
            this.cmQ.cancel();
            this.cmQ = null;
        }
        if (!this.cmN.isEnabled()) {
            return;
        }
        long l2 = nQ.a(this.cmR, this.cmS, System.currentTimeMillis(), this.Ae(), bl2);
        long l3 = this.cmR ? ThreadLocalRandom.current().nextLong(0L, Math.max(1L, this.cmO.zR())) : 0L;
        long l4 = Math.max(20L, (l2 + l3) / 50L);
        this.cmQ = this.cmN.BD().d(() -> {
            if (!this.cmN.isEnabled()) {
                return;
            }
            this.cmN.BD().n(() -> this.b(false, null, coH));
        }, l4);
    }

    static long a(boolean bl2, long l2, long l3, long l4, boolean bl3) {
        if (!bl2 || l2 <= 0L) {
            return 20000L;
        }
        if (bl3) {
            return l4;
        }
        long l5 = l3 - l2;
        return Math.max(20000L, l4 - l5);
    }

    private boolean zX() {
        if (!this.cmR || this.cmS <= 0L) {
            return true;
        }
        return System.currentTimeMillis() - this.cmS >= this.Ae();
    }

    private boolean cu(String string) {
        if (string == null) {
            return false;
        }
        return string.contains(cnz) || string.contains(cnA) || string.contains(cnB) || string.contains(cnC) || string.contains(cnD) || string.contains(cnE) || string.contains(cnF) || string.contains(cnG) || string.contains(cnH) || string.contains(cnI);
    }

    private nS cv(String string) {
        if (string == null || string.isBlank()) {
            return nS.cE(cnJ);
        }
        List<String> list = this.Ac();
        if (list.isEmpty()) {
            return nS.cE(cnK);
        }
        long l2 = Instant.now().getEpochSecond();
        String string2 = this.Ak();
        String string3 = cnL;
        for (String string4 : list) {
            nS nS2 = this.b(string4, string.trim(), l2, string2);
            if (nS2.Ar()) {
                return nS2;
            }
            string3 = nS2.As();
        }
        return nS.cE(string3);
    }

    private nS b(String string, String string2, long l2, String string3) {
        try {
            String string4 = "{\"code\":\"" + this.cD(string2) + "\",\"ts\":\"" + l2 + "\",\"nonce\":\"" + this.cD(string3) + "\",\"plugin\":\"practicebot\",\"version\":\"" + this.cD(this.cmN.getDescription().getVersion()) + "\",\"protocol\":\"2\",\"installation\":\"" + this.Af() + "\",\"artifact\":\"" + this.Aj() + "\"}";
            HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(this.cmO.zP())).build();
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(string)).timeout(Duration.ofMillis(this.cmO.zP())).header(cnM, "PracticeBot/" + this.cmN.getDescription().getVersion()).header(cnN, cnO).POST(HttpRequest.BodyPublishers.ofString(string4, StandardCharsets.UTF_8)).build();
            HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            if (httpResponse.statusCode() != 200) {
                return nS.cE("HTTP " + httpResponse.statusCode() + " from " + this.cz(string));
            }
            nT nT2 = this.a(httpResponse.body(), cna, string2, string3, 300L);
            if (!nT2.Ao()) {
                return nS.cE(nT2.hk() + " from " + this.cz(string));
            }
            return nS.v(httpResponse.body(), nT2.Aq());
        }
        catch (Exception exception) {
            return nS.cE(exception.getClass().getSimpleName() + ": " + exception.getMessage());
        }
    }

    private nS cw(String string) {
        List<String> list = this.Ac();
        if (list.isEmpty()) {
            return nS.cE(cnK);
        }
        long l2 = Instant.now().getEpochSecond();
        String string2 = this.Ak();
        Object object = cnL;
        for (String string3 : list) {
            try {
                String string4 = string3.replaceFirst(cnP, cnQ).replaceFirst(cnR, cnQ);
                String string5 = "{\"code\":\"" + this.cD(string) + "\",\"installation\":\"" + this.Af() + "\",\"version\":\"" + this.cD(this.cmN.getDescription().getVersion()) + "\",\"artifact\":\"" + this.Aj() + "\",\"ts\":\"" + l2 + "\",\"nonce\":\"" + this.cD(string2) + "\"}";
                HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(this.cmO.zP())).build();
                HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(string4)).timeout(Duration.ofMillis(this.cmO.zP())).header(cnM, "PracticeBot/" + this.cmN.getDescription().getVersion()).header(cnN, cnO).POST(HttpRequest.BodyPublishers.ofString(string5, StandardCharsets.UTF_8)).build();
                HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
                if (httpResponse.statusCode() != 200) {
                    object = "HTTP " + httpResponse.statusCode() + " from " + this.cz(string4);
                    continue;
                }
                nT nT2 = this.a(httpResponse.body(), cmX, string, string2, 300L);
                if (!nT2.Ao()) {
                    object = nT2.hk() + " from " + this.cz(string4);
                    continue;
                }
                return nS.v(httpResponse.body(), nT2.Aq());
            }
            catch (Exception exception) {
                object = exception.getClass().getSimpleName() + ": " + exception.getMessage();
            }
        }
        return nS.cE((String)object);
    }

    nT a(String string, String string2, String string3, String string4, long l2) {
        nV nV2 = nU.a(string, string2, string3, string4, l2, this.cmN.getDescription().getVersion(), this.Af(), cnS, cnT, Instant.now().getEpochSecond());
        return new nT(nV2.Ao(), nV2.hk(), nV2.Ap(), nV2.Aq());
    }

    private nR a(String string, String string2, long l2) {
        File file = this.zZ();
        if (!file.isFile()) {
            return nR.An();
        }
        try {
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file);
            String string3 = this.b(yamlConfiguration, string);
            if (string3 == null || string3.isBlank()) {
                return nR.An();
            }
            nT nT2 = this.a(string3, string2, string, null, l2);
            if (!nT2.Ao()) {
                this.cmN.getLogger().warning("Ignoring stale/invalid license cache: " + nT2.hk());
                return nR.An();
            }
            if (yamlConfiguration.getInt(cnU, 1) != 3 || file.equals(this.Ab())) {
                this.cx(string3);
                if (file.equals(this.Ab()) && file.isFile() && !file.delete()) {
                    this.cmN.getLogger().warning("Could not delete legacy license cache: " + file.getName());
                }
            }
            return new nR(true, nT2.Ap(), nT2.Aq());
        }
        catch (Exception exception) {
            this.cmN.getLogger().warning("Failed to read license cache: " + exception.getMessage());
            return nR.An();
        }
    }

    private String b(YamlConfiguration yamlConfiguration, String string) {
        if (yamlConfiguration.getInt(cnU, 1) >= 3) {
            return this.c(yamlConfiguration, string);
        }
        return yamlConfiguration.getString(cnV, "");
    }

    private void cx(String string) {
        try {
            File file = this.Aa();
            File file2 = file.getParentFile();
            if (file2 != null && !file2.exists()) {
                file2.mkdirs();
            }
            byte[] byArray = new byte[16];
            byte[] byArray2 = new byte[12];
            SecureRandom secureRandom = new SecureRandom();
            secureRandom.nextBytes(byArray);
            secureRandom.nextBytes(byArray2);
            SecretKeySpec secretKeySpec = this.a(this.Ag(), byArray);
            Cipher cipher = Cipher.getInstance(cnW);
            cipher.init(1, (Key)secretKeySpec, new GCMParameterSpec(128, byArray2));
            cipher.updateAAD(cmI);
            byte[] byArray3 = cipher.doFinal(string.getBytes(StandardCharsets.UTF_8));
            YamlConfiguration yamlConfiguration = new YamlConfiguration();
            yamlConfiguration.set(cnU, (Object)3);
            yamlConfiguration.set(cnX, (Object)cnY);
            yamlConfiguration.set(cnZ, (Object)coa);
            yamlConfiguration.set(cob, (Object)120000);
            yamlConfiguration.set(coc, (Object)Base64.getEncoder().encodeToString(byArray));
            yamlConfiguration.set(cod, (Object)Base64.getEncoder().encodeToString(byArray2));
            yamlConfiguration.set(coe, (Object)Base64.getEncoder().encodeToString(byArray3));
            yamlConfiguration.save(file);
        }
        catch (Exception exception) {
            this.cmN.getLogger().warning("Failed to save encrypted license cache: " + exception.getMessage());
        }
    }

    private String c(YamlConfiguration yamlConfiguration, String string) {
        try {
            String string2 = yamlConfiguration.getString(coc, "");
            String string3 = yamlConfiguration.getString(cod, "");
            String string4 = yamlConfiguration.getString(coe, "");
            if (string2.isBlank() || string3.isBlank() || string4.isBlank()) {
                return "";
            }
            byte[] byArray = Base64.getDecoder().decode(string2);
            byte[] byArray2 = Base64.getDecoder().decode(string3);
            byte[] byArray3 = Base64.getDecoder().decode(string4);
            SecretKeySpec secretKeySpec = this.a(string, byArray);
            Cipher cipher = Cipher.getInstance(cnW);
            cipher.init(2, (Key)secretKeySpec, new GCMParameterSpec(128, byArray2));
            cipher.updateAAD(cmI);
            return new String(cipher.doFinal(byArray3), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            this.cmN.getLogger().warning("Failed to decrypt license cache: " + exception.getMessage());
            return "";
        }
    }

    private SecretKeySpec a(String string, byte[] byArray) {
        String string2 = String.join((CharSequence)cof, string == null ? "" : string.trim(), this.cmN.getName(), this.cmN.getDataFolder().getAbsolutePath(), this.e(MessageDigest.getInstance(cog).digest(cnT.getBytes(StandardCharsets.UTF_8))));
        PBEKeySpec pBEKeySpec = new PBEKeySpec(string2.toCharArray(), byArray, 120000, 256);
        byte[] byArray2 = SecretKeyFactory.getInstance(coa).generateSecret(pBEKeySpec).getEncoded();
        return new SecretKeySpec(byArray2, coh);
    }

    private void zY() {
        this.f(this.Aa());
        this.f(this.Ab());
    }

    private void f(File file) {
        if (file.isFile() && !file.delete()) {
            this.cmN.getLogger().warning("Could not delete stale license cache: " + file.getName());
        }
    }

    private File zZ() {
        File file = this.Aa();
        if (file.isFile()) {
            return file;
        }
        File file2 = this.Ab();
        return file2.isFile() ? file2 : file;
    }

    private File Aa() {
        return new File(this.cmN.getDataFolder(), coi);
    }

    private File Ab() {
        return new File(this.cmN.getDataFolder(), coj);
    }

    private List<String> Ac() {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        this.a(linkedHashSet, this.cmO.zM());
        for (String string : this.cmO.zN()) {
            this.a(linkedHashSet, string);
        }
        ArrayList<String> arrayList = new ArrayList<String>(linkedHashSet);
        if (arrayList.size() > 4) {
            return arrayList.subList(0, 4);
        }
        return arrayList;
    }

    private void a(Set<String> set, String string) {
        String string2 = this.cy(string);
        if (string2 != null) {
            set.add(string2);
        }
    }

    private String cy(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return null;
        }
        if (!string2.startsWith(cok) && !string2.startsWith(col)) {
            this.cmN.getLogger().warning("Ignoring invalid license endpoint without http/https scheme: " + string2);
            return null;
        }
        while (string2.endsWith(com)) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        if (!string2.endsWith(conn) && !string2.endsWith(coo)) {
            string2 = String.join((CharSequence)"", string2, this.Ad());
        }
        return string2;
    }

    private String Ad() {
        return String.join((CharSequence)"", cop, coq);
    }

    private String cz(String string) {
        try {
            URI uRI = URI.create(string);
            String string2 = uRI.getHost() != null ? uRI.getHost() : string;
            int n2 = uRI.getPort();
            return uRI.getScheme() + "://" + string2 + (String)(n2 > 0 ? ":" + n2 : "") + uRI.getPath();
        }
        catch (Exception exception) {
            return cor;
        }
    }

    private long Ae() {
        return this.cmO.zQ();
    }

    private boolean cA(String string) {
        return string != null && string.trim().toUpperCase(Locale.ROOT).startsWith(cos);
    }

    String Af() {
        String string = String.join((CharSequence)cof, this.cmN.getName(), this.cmN.getDataFolder().getAbsolutePath(), Bukkit.getIp() == null ? "" : Bukkit.getIp(), String.valueOf(Bukkit.getPort()), System.getProperty(cot, ""), System.getProperty(cou, ""));
        return this.cB(string);
    }

    private String cB(String string) {
        try {
            return this.e(MessageDigest.getInstance(cog).digest(string.getBytes(StandardCharsets.UTF_8)));
        }
        catch (Exception exception) {
            return "";
        }
    }

    private String Ag() {
        String string = nP.normalize(this.cmO.zL());
        if (string.equalsIgnoreCase(cov)) {
            return "";
        }
        return string;
    }

    private boolean t(CommandSender commandSender) {
        return !(commandSender instanceof Player) || commandSender.hasPermission(cow) || commandSender.hasPermission(cox) || commandSender.hasPermission(this.cmO.yJ());
    }

    private boolean Ah() {
        if (this.cmU == null || !this.cmU.Ao()) {
            return false;
        }
        try {
            File file = this.Ai();
            if (file == null || !file.isFile()) {
                return false;
            }
            uz uz2 = ux.j(file);
            return uz2.Ao() && MessageDigest.isEqual(uz2.Or().getBytes(StandardCharsets.US_ASCII), this.cmU.Or().getBytes(StandardCharsets.US_ASCII)) && MessageDigest.isEqual(uz2.Oo().getBytes(StandardCharsets.UTF_8), this.cmU.Oo().getBytes(StandardCharsets.UTF_8));
        }
        catch (Exception exception) {
            return false;
        }
    }

    private File Ai() {
        return this.cmN.Bp();
    }

    private boolean cC(String string) {
        uz uz2 = this.cmU;
        if (uz2 == null || !uz2.Ao() || string == null || string.isBlank()) {
            return false;
        }
        this.cmP.a(string, this.Af(), uz2.Or(), uz2.Oq());
        return this.cmP.Ol();
    }

    private String Aj() {
        uz uz2 = this.cmU;
        return uz2 == null || !uz2.Ao() ? "" : uz2.Oq();
    }

    private String Ak() {
        byte[] byArray = new byte[16];
        cmH.nextBytes(byArray);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(byArray);
    }

    private String cD(String string) {
        StringBuilder stringBuilder = new StringBuilder(string.length() + 16);
        block9: for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            switch (c2) {
                case '\"': {
                    stringBuilder.append(coy);
                    continue block9;
                }
                case '\\': {
                    stringBuilder.append(coz);
                    continue block9;
                }
                case '\b': {
                    stringBuilder.append(coA);
                    continue block9;
                }
                case '\f': {
                    stringBuilder.append(coB);
                    continue block9;
                }
                case '\n': {
                    stringBuilder.append(coC);
                    continue block9;
                }
                case '\r': {
                    stringBuilder.append(coD);
                    continue block9;
                }
                case '\t': {
                    stringBuilder.append(coE);
                    continue block9;
                }
                default: {
                    if (c2 < ' ') {
                        stringBuilder.append(String.format(Locale.ROOT, coF, (int)c2));
                        continue block9;
                    }
                    stringBuilder.append(c2);
                }
            }
        }
        return stringBuilder.toString();
    }

    private String e(byte[] byArray) {
        StringBuilder stringBuilder = new StringBuilder(byArray.length * 2);
        for (byte by2 : byArray) {
            stringBuilder.append(String.format(coG, by2));
        }
        return stringBuilder.toString();
    }

    private void l(CommandSender commandSender, String string) {
        Player player;
        if (commandSender == null) {
            return;
        }
        if (commandSender instanceof Player && !Bukkit.isOwnedByCurrentRegion((Entity)(player = (Player)commandSender))) {
            this.cmN.BD().c((Entity)player, () -> player.sendMessage(string));
            return;
        }
        commandSender.sendMessage(string);
    }

    static {
        cmJ = nL.h("vYUqiow=", 1385358750);
        cmK = nL.h("mg==", -487529285);
        cmL = nL.h("l+yO11CMtMELaA==", 742031842);
        cmM = nL.h("eWySGjAwI59H6RA3KIx9AOs+WDpSvpCAFGDU6vFZ3Xhjat1PMvhSa6kMJaURJ56H3Sgze0l/ykZ1a5s1ry34DX6wks/T9VFH/zyCduWAmkE05TNK7ZlTfsRlHG3KAv10KR/sc+1aMUlqrih/pzMljNbCNPXMQbxdQHLIpY9KrX/anCz/kALAquJWlm5yk40hRBj7zkFVdl5E3EMefDZcq+C7KldjhUPDvKB1u1v8bVAM6O1ifoBPp4su47V/+j1m3WP0NPGUinZnh4nlHhkcN+0q7XYlfplqzvU4ipqOxPU0Q0gyAMYTEOeos0KKvd7MZXVvQhjKtA0tgV27WC5/wnJrjm6UXZGzr8cKcCbY303BCBkY795rw0qpMTtTnRtfyV4caLhcp6KnuZ5gjlnACKIraqx7k9RcnTyZS5HdgwlzTYmse/C/3RtUgVzv/vx8EqeEM/o3wNv2I9Vq+v9xNarn4DYnuh9ZhxktNQlMWsJyAOygRrN842dXFX1VgbZh1LvtyxiCnubsoOL3P51zGMMd/7hRfSHIFxstshggdiDBUgpCz1v0V+wGLV3XODZ7GQH0V35LWYV2FNTQWoekabzYTKbuYKgDtEm3AUYwkn5sdOlj9ciGdnbF08gtsZA4N0wWg0/eJYmEyMWfD44BNbaOkA0OavlySS5p0EA3OFHO3re5Xp+kylatwotuPFofET9Y0mxvf3QScy1xYLtCdCg38gkGheX+vxHgBat3YRUr9Ydd", 1290589305);
        cmV = nL.h("vqe9Qs87dS3SHuk=", 1223604877);
        cmW = nL.h("2104UpL9uBFDmMxsPF93KPCorJbTerEtbe8u", -1947646881);
        cmX = nL.h("VkaQXaRHpQ==", -2072382616);
        cmY = nL.h("DOIapCP1XX88+hh903k=", -1087218942);
        cmZ = nL.h("c+we7IIwYA==", -298688456);
        cna = nL.h("63D2ukwJ", -1587384416);
        cnb = nL.h("1TXdSGIRX4N3Ys6nfXFaKsCONqmA2b0oXyPYeijxhwvLyg9SBIqEjAyRyOoqhQ3sr57zxMgfHrYzXh0x8Q==", -643969898);
        cnc = nL.h("fgtIm78AIF0+g5A6", 530336490);
        cnd = nL.h("Xlg7ERHjBnLh4r/UEEEZz8ZC5BRkc5Y6an45p3EuaNzKnRLq8boLj5tFH/bhzUg=", -362354696);
        cne = nL.h("wT6oCT4APfgdZHBhuVEHTLHj+QzN+FBkaY3ouTtaJIqztPuz3MgleVuYTW5i/W87VUXGikTxBp7TMeyw7nc=", 624840613);
        cnf = nL.h("WOWwczjmucsJ3ThKow==", 1867590789);
        cng = nL.h("ZUFAz+5qQiIeAssX2nw4Q9RQYlwqAlYeKPs=", -1028151045);
        cnh = nL.h("Cp+Vcbv381kJfUhAgv2K", 759179314);
        cni = nL.h("5WYpREE3CXbXq28wezOP5w==", 1284013693);
        cnj = nL.h("EKbvXDAYsi8nnrWALUo=", -696128112);
        cnk = nL.h("F3WnhvH0PtqeeFEDrqUg5IHD7YRtmjzQIA==", 1341383513);
        cnl = nL.h("gPI4snC1cs68B0NLTBRs5vSqxXmDJw==", 1471058534);
        cnm = nL.h("9LoKAtAgiXbXKA==", 448030706);
        cnn = nL.h("YyHwdB4NWQVZA7lQ9TAgVUFCpEoolCoo", 1483236029);
        cno = nL.h("on70liWH3h5VeXXx+iFdKKKFGMsEwGbYpqaQ+JaTrQ==", 130969454);
        cnp = nL.h("vBn5Q76lbJjOb3vVJCs7Pz7znYB27EqBga0fekyu", -30197132);
        cnq = nL.h("IBSugGkHt9zAgDMkf1G5", 943068830);
        cnr = nL.h("EJe3F+trqJkPg+ZLqRGJR82XEcqsxn97avL7m2KP", -714842656);
        cns = nL.h("yeqPz+GKsLuqrsgfWg==", 597460471);
        cnt = nL.h("/dA86Zg+7JdUcvPwgplaVawim0SkAZv8", -806995244);
        cnu = nL.h("LLQ1fyH0KOL8UeZBCCcL/wKRayibUcKfxebvtDhzfmC3J4G+8+XMO6CQO4HvfvpUUqTgODkaACjlNA2b6w==", -1270061417);
        cnv = nL.h("KtgMYhw=", -193288207);
        cnw = nL.h("OzURBtB2PUmdxKBxMrtZVCbrbVyjXpmKuEhR2lJQ+g==", -1139264417);
        cnx = nL.h("NjVrw+vLtFgHy9yeirlzpWtEaiKwWev0l/B1eisUWfMuFzi5n8OOH4Y7PC8B+y1lZ37jvo9x4RnjA/8L", 1066238208);
        cny = nL.h("xbNFcAWH3w==", 1457915107);
        cnz = nL.h("vj69I1VqdhfWaIjVywyn", 1537215327);
        cnA = nL.h("ERp2tLN1oSpVz3axRSw/4Q==", -1030743462);
        cnB = nL.h("VlHNXMuSERXkTDqnO2rH", -951902525);
        cnC = nL.h("7SE+c1eaH7oj0MjNcLJB", -1819639091);
        cnD = nL.h("0EUm/x5elq9acX0DENBxjM/kFA==", -1073276604);
        cnE = nL.h("06jVmJ6WJfNhFBKLeOg=", 1336968733);
        cnF = nL.h("gy56V6wXPD0BpLBTLgp0pJ4=", 976288870);
        cnG = nL.h("thfvSARh2YQ8AxZpyw0DK54=", -187520620);
        cnH = nL.h("4VaUedieh3/4MRBo/p1HmKy5fiyh", 2044528359);
        cnI = nL.h("BQXsidaLddfftAwmi7+eTw==", 1803314501);
        cnJ = nL.h("kZqi8NLpkw7AZKvx", -32800095);
        cnK = nL.h("Q7veK8KXJwAJRL0PowuRFW+YrMkOaWy8lAx88TPEp9dO", 1944802732);
        cnL = nL.h("/avegZ4WG3I69pDWuw==", -752601893);
        cnM = nL.h("EN0/y/4zruJw5w==", 14719626);
        cnN = nL.h("8Rpk0OE0uGiOBEXU", -482832047);
        cnO = nL.h("730BqN/jgJlvOSA0VVjLGw==", -1844721466);
        cnP = nL.h("2z8LeYRDMST+YqV4FS/u4xU=", 1000519014);
        cnQ = nL.h("5H6SaJG16i/tsP5lpWnJ9bCFL0Wi", 1631202042);
        cnR = nL.h("Uaw+zZ+dCikuznAPeG8=", 448574363);
        cnS = nL.h("SqQ0ElBfg4yQnw==", 238630309);
        cnT = nL.h("Srp3z46G8K3hDpifMnTdRE2OPYr6ZuIxIWqIm08hxj6VMyM0Df4MAT2+bi4R3o1YuyfLQVTQ9ce9DdKIdaY7hdc+LDUjFbmiCoacc6HJryKav34U1B6fxeAGF/++NaJLc8bBje7WJao+IDAIZMC+dzIFymS7w+JlxHCaz4WelcsnZQNidTafNmi/RVapaIVj6sBgGZaOU3fgkECWQWRFv3mEFh/dZsOqQuDdOLLXMkrQPgCNOMPiWklriw/SqCNVEPEFeVq9VP4oPP3Eq+TXqFh3voluqQHrcGMZb/s0apmlr0VEaKEWEq5RWUp6EW5AhARk6mMVfmeRM0NIsbhY1FXP/tNo4cXjp9oat8vOWaFA5SdzfJWM30CP9o2x8L7Hrb2H34tJa3bnO0zusLZ19TYn5gWhRyUwxrVYcJ4nUPk2G37vyyP6cPlMUd+5ul0wXCGz1G46qWGZApTO48T5nZDuE69D5Mgod+C8/KjbBmINaCbpM1G+Ibie/WnFvSlNQFvu4A2L9yWx4ViJscFEb9C6F6BnJliUSkKKKe6y3kEHS878trNtNwUpridSusvsEYjTvNBYeUayYtriEAHIlV7sL4YYFdMeTE0Lmgskp7dWlSv+f3VVSfaC3R9lXwNm35GLktg3zIJ8lKWl8i7AkvrzvbtHM7dIPp87BtGcZ5wDRgtKeZJ/6WnX4AMPWAVfzZSgjSP0i3CPX5aG5kGML4O19QsatTJxmLTuvKNyflcR70p+", 1108105073);
        cnU = nL.h("0FTQaQkY", -710962959);
        cnV = nL.h("xz5kYk5U0JR+gV4dbw==", -670244972);
        cnW = nL.h("DpYPVF1zSi0ykKgYvt9isq0=", -977249532);
        cnX = nL.h("n99J8sKF3ct0", 94590262);
        cnY = nL.h("uMtkBIfsOXwvZe4=", 1326234789);
        cnZ = nL.h("2RYl", 694654379);
        coa = nL.h("aT1LSj58kL5aXj97oVadqsUnzdY=", -189862195);
        cob = nL.h("RvWBMOa0WMS05w==", 357715382);
        coc = nL.h("qNuEtg==", -1816122345);
        cod = nL.h("pkg=", 1744604036);
        coe = nL.h("xbUDOumHTA==", 578060754);
        cof = nL.h("Yg==", -1742712334);
        cog = nL.h("z+lji1AmzA==", 157991380);
        coh = nL.h("Jj+c", 547812295);
        coi = nL.h("6tuA0PX5qi8Jya+JV1L1lBU=", -1745745238);
        coj = nL.h("RbzcGiksNqBncWGLOngarwM1", 667810466);
        cok = nL.h("LsuWuyP2ZTI=", 1821581334);
        col = nL.h("WEwIYjVX2Q==", -1968162271);
        com = nL.h("RQ==", 2127857021);
        conn = nL.h("TXxzUXuiaRb6Zuh4EQ==", 626916603);
        coo = nL.h("Knsqd5KMRIkKnxiU/1xb9Q==", -2057166375);
        cop = nL.h("12/DzFU=", 696193197);
        coq = nL.h("YqlisEMmLOs=", -16731108);
        cor = nL.h("c7jJI6aoExNRcpps8ofLg6d8jQ==", -911647660);
        cos = nL.h("VYfj3wc=", 15221498);
        cot = nL.h("bvmqxPvmg+E6", -944980808);
        cou = nL.h("sRbJ5TpyRw==", 475579664);
        cov = nL.h("Lc4MaAZ/237jIZoxTI0+SlM=", 78575561);
        cow = nL.h("mnQgaquHzBTxl6vkq74k/L9OKkv4XXQKrw==", -1770619444);
        cox = nL.h("iKjGsNIGJ6fEJ6bK4uNQmX0=", 1092145889);
        coy = nL.h("0eA=", -1283622818);
        coz = nL.h("x6o=", 2077787761);
        coA = nL.h("7Go=", -1146047699);
        coB = nL.h("okM=", -201776179);
        coC = nL.h("UnA=", 1327619773);
        coD = nL.h("OpY=", 1847487446);
        coE = nL.h("SC4=", 692983545);
        coF = nL.h("gdBMCTGe", 197487689);
        coG = nL.h("7iULlw==", -96897612);
        coH = nL.h("nVAcbAo=", -995849567);
        coI = nL.h("YZ1zQXzBlC7a24d2QA==", 251474668);
        coJ = nL.h("vm7swKYTEWPqmmpiHoJ3syQZEw==", 1704812928);
        coK = nL.h("Bzi86hG9WixGucesTwEj7CsOk7jpbcaFaMFIH9SpX4vCST0XFup0uuYnMt4wsy+TGRI9ZrNjhh+FD9lAktqYxMVnB5WBZDUX92XoWaNfSvyq5zjaj5UxuhYAYqicfIMFQjOSJuS0cCTHwS4LZZ0sjuLL", -482920892);
        coL = nL.h("AwaRb5lXNt8vw+TzkyI7h7CdDLc4nuafRoMNVRpadC3RjHEC7oqr0hffCiozdKHWfXVq", -1930223726);
        coM = nL.h("9ZkSemLYqOb/XVN02S8xLSyamFW1IPmS9g==", -1069877179);
        coNN = nL.h("NcnsXROCNuA+AorBMcFlk+afI+bNx80u3buE9w==", -842338541);
        cmH = new SecureRandom();
        cmI = coNN.getBytes(StandardCharsets.UTF_8);
    }
}

