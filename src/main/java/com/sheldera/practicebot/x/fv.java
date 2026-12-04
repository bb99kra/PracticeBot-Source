/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

final class fv {
    final String ajr;
    final String ajs;
    final String ajt;
    final String aju;
    final String prefix;
    final Map<String, String> ajv;
    final String ajw;
    final Map<String, String> ajx;
    final String ajy;
    final String ajz;
    final String ajA;
    private static final /* synthetic */ String ajB;
    private static final /* synthetic */ String ajC;
    private static final /* synthetic */ String ajD;
    private static final /* synthetic */ String ajE;
    private static final /* synthetic */ String ajF;
    private static final /* synthetic */ String ajG;
    private static final /* synthetic */ String ajH;
    private static final /* synthetic */ String ajI;
    private static final /* synthetic */ String ajJ;
    private static final /* synthetic */ String ajK;
    private static final /* synthetic */ String ajL;
    private static final /* synthetic */ String ajM;
    private static final /* synthetic */ String ajN;
    private static final /* synthetic */ String ajO;
    private static final /* synthetic */ String ajP;
    private static final /* synthetic */ String ajQ;
    private static final /* synthetic */ String ajR;
    private static final /* synthetic */ String ajS;
    private static final /* synthetic */ String ajT;
    private static final /* synthetic */ String ajU;

    private fv(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Map<String, String> map, Map<String, String> map2) {
        this.prefix = string;
        this.ajt = string2;
        this.ajs = string3;
        this.ajr = string4;
        this.ajw = string5;
        this.aju = string6;
        this.ajz = string7;
        this.ajA = string8;
        this.ajy = string9;
        this.ajv = Collections.unmodifiableMap(map);
        this.ajx = Collections.unmodifiableMap(map2);
    }

    static fv hv() {
        return new fv(ajB, ajC, ajD, ajE, ajF, ajG, ajH, ajI, ajJ, new LinkedHashMap<String, String>(), new LinkedHashMap<String, String>());
    }

    static fv c(YamlConfiguration yamlConfiguration) {
        fv fv2 = fv.hv();
        return new fv(yamlConfiguration.getString(ajK, fv2.prefix), yamlConfiguration.getString(ajL, fv2.ajt), yamlConfiguration.getString(ajM, fv2.ajs), yamlConfiguration.getString(ajN, fv2.ajr), yamlConfiguration.getString(ajO, fv2.ajw), yamlConfiguration.getString(ajP, fv2.aju), yamlConfiguration.getString(ajQ, fv2.ajz), yamlConfiguration.getString(ajR, fv2.ajA), yamlConfiguration.getString(ajS, fv2.ajy), fv.a(yamlConfiguration.getConfigurationSection(ajT)), fv.a(yamlConfiguration.getConfigurationSection(ajU)));
    }

    private static Map<String, String> a(ConfigurationSection configurationSection) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        if (configurationSection == null) {
            return linkedHashMap;
        }
        for (Map.Entry entry : configurationSection.getValues(true).entrySet()) {
            if (entry.getValue() instanceof ConfigurationSection || entry.getValue() == null) continue;
            linkedHashMap.put((String)entry.getKey(), String.valueOf(entry.getValue()));
        }
        return linkedHashMap;
    }

    static {
        ajB = nL.h("0EM+yuNVxUIXq7+fICxa/v1CubxMWFn0s1lrAsnQTd4E6m7YAkI92YbZiXFvDzKzBNX9prnQd5a9W1c=", -1555331072);
        ajC = nL.h("q/IrW73Nw8A+aOwU5Tt+qBeCiesuC0IsFJrS8Xgt85J1TAOxgDsGS3DQIcUWfhNf2apnvM2IbyyI", 1780212322);
        ajD = nL.h("MOdl4svnsRj7AIf3/SdFeRSNhJE2Fspbdw==", 1161604008);
        ajE = nL.h("EDLu8vUSoD7IVzAg4uPx9M5z7X9qRxQ7sygS5Uy8+WdokYdiKVPyF0wf9Q1L7VUNQjXSvLd1kYVFqdc=", -1308224471);
        ajF = nL.h("oES3omdn68RxACQeQiFJKrvDXaiKQJqOL/y/ne5UDfrlqvKmRih0loN+K/brSXpy", 1470217860);
        ajG = nL.h("EUHBAMibtH9pD0PA9OQvq8eFLHD4w3LJ8mJur/3tLxy8f6Zcq/14LrE=", -1347820974);
        ajH = nL.h("GfGCK9C06cmdfLLz/94FYjE3fFeS6KOav83HqCYkX4jSSOsFHCbiMyYLt08AJ4wAOQNgp3Mu9lqGiPP27HyQ2FLjmiA=", -996594986);
        ajI = nL.h("gHKDvAzQEvvY5zzk9ppl92kPfueM1cBZ9Q==", -386486652);
        ajJ = nL.h("mGoEeZcPiXrA34QrElXpEatAk4iiXjWD", 734941180);
        ajK = nL.h("dNvFZ/QU8Yt7fHlEsGha", 499157878);
        ajL = nL.h("V3qve4LmWIyp1KHEvmNG", 2048117860);
        ajM = nL.h("TTuhYua4WO11j9gWIof7lg==", -130166721);
        ajN = nL.h("MiFxSTeWnYVNM36itA==", 2000464409);
        ajO = nL.h("0rdYb48kHyNrYanvT3fC", -44624508);
        ajP = nL.h("x1N8UHtbgdfrbVzX", 605565856);
        ajQ = nL.h("v0Xdujw8ZDzoT+mDr3Nes5TZHQ==", -1506149609);
        ajR = nL.h("TqCP780P7DFNMZMUz1mW3PQ1Meo=", 1902031837);
        ajS = nL.h("5r3f+rOUnA2nzFBP418KUL5vm98Lf+y/ZQ==", -4268955);
        ajT = nL.h("uyZLuQqFOVUniP+kpcm+1Mo=", -1403275249);
        ajU = nL.h("Mua6Sg==", -782025875);
    }
}

