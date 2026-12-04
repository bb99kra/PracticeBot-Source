/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.eV;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

final class fA {
    private static final Base64.Decoder akn;
    private static final Base64.Encoder ako;
    private static final Pattern akp;
    private static final Pattern akq;
    private final eV akr;
    private final File aks;
    private final ConcurrentMap<UUID, ConcurrentMap<String, String>> akt = new ConcurrentHashMap<UUID, ConcurrentMap<String, String>>();
    private static final /* synthetic */ String aku;
    private static final /* synthetic */ String akv;
    private static final /* synthetic */ String akw;
    private static final /* synthetic */ String akx;
    private static final /* synthetic */ String aky;
    private static final /* synthetic */ String akz;
    private static final /* synthetic */ String akA;
    private static final /* synthetic */ String akB;
    private static final /* synthetic */ String akC;
    private static final /* synthetic */ String akD;
    private static final /* synthetic */ String akE;
    private static final /* synthetic */ String akF;

    fA(fw fw2, eV eV2) {
        this.akr = eV2;
        this.aks = new File(fw2.getDataFolder(), aku);
        this.a(eV2.a(this.aks));
    }

    void a(UUID uUID, NPC nPC, String string) {
        ConcurrentMap concurrentMap = (ConcurrentMap)this.akt.get(uUID);
        if (concurrentMap == null) {
            return;
        }
        if (string == null || string.isEmpty()) {
            String string3 = this.c(nPC, "");
            concurrentMap.keySet().removeIf(string2 -> string2.startsWith(string3));
        } else {
            concurrentMap.remove(this.c(nPC, this.bd(string)));
        }
        if (concurrentMap.isEmpty()) {
            this.akt.remove(uUID, concurrentMap);
        }
        this.fY();
    }

    String a(String string, Player player, NPC nPC) {
        if (string == null || string.isEmpty()) {
            return string == null ? "" : string;
        }
        Matcher matcher = akp.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String string2 = this.a(player.getUniqueId(), nPC, matcher.group(1), "");
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(string2));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    String a(UUID uUID, NPC nPC, String string, String string2) {
        ConcurrentMap concurrentMap = (ConcurrentMap)this.akt.get(uUID);
        if (concurrentMap == null) {
            return string2;
        }
        return concurrentMap.getOrDefault(this.c(nPC, this.bd(string)), string2);
    }

    int a(UUID uUID, NPC nPC, String string, int n2) {
        try {
            return Integer.parseInt(this.a(uUID, nPC, string, Integer.toString(n2)));
        }
        catch (NumberFormatException numberFormatException) {
            return n2;
        }
    }

    long a(UUID uUID2, NPC nPC, String string3, long l2) {
        String string4 = this.c(nPC, this.bd(string3));
        ConcurrentMap concurrentMap = this.akt.computeIfAbsent(uUID2, uUID -> new ConcurrentHashMap());
        long[] lArray = new long[1];
        concurrentMap.compute(string4, (string, string2) -> {
            long l3;
            try {
                l3 = Long.parseLong(string2 == null ? akD : string2);
            }
            catch (NumberFormatException numberFormatException) {
                l3 = 0L;
            }
            lArray[0] = l3 + l2;
            return Long.toString(lArray[0]);
        });
        this.fY();
        return lArray[0];
    }

    boolean bc(String string) {
        return string != null && akq.matcher(string).matches();
    }

    void b(UUID uUID2, NPC nPC, String string, String string2) {
        String string3 = this.bd(string);
        if (!this.bc(string3)) {
            throw new IllegalArgumentException(akv);
        }
        if (string2 == null) {
            this.a(uUID2, nPC, string3);
            return;
        }
        this.akt.computeIfAbsent(uUID2, uUID -> new ConcurrentHashMap()).put(this.c(nPC, string3), string2);
        this.fY();
    }

    private void fY() {
        this.akr.a(akw, this.aks, this::fZ);
    }

    private void a(YamlConfiguration yamlConfiguration) {
        ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection(akx);
        if (configurationSection == null) {
            return;
        }
        for (String string : configurationSection.getKeys(false)) {
            UUID uUID;
            try {
                uUID = UUID.fromString(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                continue;
            }
            ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection(string + aky);
            if (configurationSection2 == null) continue;
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<String, String>();
            for (String string2 : configurationSection2.getKeys(false)) {
                try {
                    String string3 = new String(akn.decode(string2), StandardCharsets.UTF_8);
                    Object object = configurationSection2.get(string2);
                    if (object == null || !this.be(string3)) continue;
                    concurrentHashMap.put(string3, object.toString());
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
            if (concurrentHashMap.isEmpty()) continue;
            this.akt.put(uUID, concurrentHashMap);
        }
    }

    private String bd(String string) {
        return string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
    }

    private String c(NPC nPC, String string) {
        return akz + nPC.iE() + akA + string;
    }

    private boolean be(String string) {
        return string != null && string.length() <= 160 && string.startsWith(akz);
    }

    private Map<String, Object> fZ() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        linkedHashMap.put(akB, 1);
        LinkedHashMap<String, Object> linkedHashMap2 = new LinkedHashMap<String, Object>();
        for (Map.Entry entry : this.akt.entrySet()) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry2 : ((ConcurrentMap)entry.getValue()).entrySet()) {
                linkedHashMap3.put(ako.encodeToString(((String)entry2.getKey()).getBytes(StandardCharsets.UTF_8)), entry2.getValue());
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put(akC, linkedHashMap3);
            linkedHashMap2.put(((UUID)entry.getKey()).toString(), linkedHashMap4);
        }
        linkedHashMap.put(akx, linkedHashMap2);
        return linkedHashMap;
    }

    static {
        aku = nL.h("bpYh3epel23m0nLelQ+0rPKUZRkL4YPn", 2030943704);
        akv = nL.h("J2aALOex1xYkH1zzN9dTgHGB8EGIUn/Z", 1326439720);
        akw = nL.h("Rjpu8johQlCOrwlH", 237874277);
        akx = nL.h("XYS8/xTsBg==", 2046601956);
        aky = nL.h("aL8If+5W4Q==", -1860578735);
        akz = nL.h("MPfCLg==", -1791748713);
        akA = nL.h("CA==", -753358068);
        akB = nL.h("dIlmZsfZTHeje9j17b4=", -582863837);
        akC = nL.h("UB/CS8dW", 1874249138);
        akD = nL.h("2g==", -337295942);
        akE = nL.h("ohvZj72xLefmBnCZ5oYm16Ce/zdv1j1Xrk1fKHP6aPCb0xkY2IYJ", 506126128);
        akF = nL.h("aV92Us2QAUfc5JB46AcWibEib66nBg==", -167056316);
        akn = Base64.getUrlDecoder();
        ako = Base64.getUrlEncoder().withoutPadding();
        akp = Pattern.compile(akE, 2);
        akq = Pattern.compile(akF);
    }
}

