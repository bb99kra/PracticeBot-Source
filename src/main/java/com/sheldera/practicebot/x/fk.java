/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.Locale;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.file.YamlConfiguration;

final class fk {
    private volatile YamlConfiguration adK;
    private static final /* synthetic */ String adL;
    private static final /* synthetic */ String adM;
    private static final /* synthetic */ String adN;
    private static final /* synthetic */ String adO;
    private static final /* synthetic */ String adP;
    private static final /* synthetic */ String adQ;
    private static final /* synthetic */ String adR;
    private static final /* synthetic */ String adS;
    private static final /* synthetic */ String adT;
    private static final /* synthetic */ String adU;
    private static final /* synthetic */ String adV;
    private static final /* synthetic */ String adW;
    private static final /* synthetic */ String adX;
    private static final /* synthetic */ String adY;
    private static final /* synthetic */ String adZ;
    private static final /* synthetic */ String aea;
    private static final /* synthetic */ String aeb;
    private static final /* synthetic */ String aec;
    private static final /* synthetic */ String aed;
    private static final /* synthetic */ String aee;
    private static final /* synthetic */ String aef;
    private static final /* synthetic */ String aeg;
    private static final /* synthetic */ String aeh;
    private static final /* synthetic */ String aei;
    private static final /* synthetic */ String aej;
    private static final /* synthetic */ String aek;
    private static final /* synthetic */ String ael;
    private static final /* synthetic */ String aem;
    private static final /* synthetic */ String aen;
    private static final /* synthetic */ String aeo;
    private static final /* synthetic */ String aep;
    private static final /* synthetic */ String aeq;
    private static final /* synthetic */ String aer;
    private static final /* synthetic */ String aes;

    fk(YamlConfiguration yamlConfiguration) {
        this.adK = yamlConfiguration;
    }

    boolean gI() {
        return this.adK.getBoolean(adL, true);
    }

    String gJ() {
        return this.adK.getString(adM, adN);
    }

    long gK() {
        return this.a(adO, 1L, 1L, 10L);
    }

    Material gL() {
        return this.a(adP, Material.LIGHT_GRAY_STAINED_GLASS_PANE);
    }

    Sound gM() {
        return this.f(adQ, adR);
    }

    float gN() {
        return this.b(adS, 0.3, 0.0, 4.0);
    }

    float gO() {
        return this.b(adT, 1.16, 0.5, 2.0);
    }

    Sound gP() {
        return this.f(adU, adV);
    }

    float gQ() {
        return this.b(adW, 0.2, 0.0, 4.0);
    }

    float gR() {
        return this.b(adX, 1.55, 0.5, 2.0);
    }

    boolean gS() {
        return this.adK.getBoolean(adY, true);
    }

    String gT() {
        return this.adK.getString(adZ, aea);
    }

    long gU() {
        return this.a(aeb, 1L, 1L, 10L);
    }

    int gV() {
        return (int)this.a(aec, 3L, 2L, 9L);
    }

    Material gW() {
        return this.a(aed, Material.BLACK_STAINED_GLASS_PANE);
    }

    Material gX() {
        return this.a(aee, Material.LIGHT_GRAY_STAINED_GLASS_PANE);
    }

    Sound gY() {
        return this.f(aef, aeg);
    }

    float gZ() {
        return this.b(aeh, 0.32, 0.0, 4.0);
    }

    float ha() {
        return this.b(aei, 1.24, 0.5, 2.0);
    }

    Sound hb() {
        return this.f(aej, aek);
    }

    float hc() {
        return this.b(ael, 0.18, 0.0, 4.0);
    }

    float hd() {
        return this.b(aem, 1.38, 0.5, 2.0);
    }

    double he() {
        return this.a(aen, 0.5, 0.0, 1.0);
    }

    Sound hf() {
        return this.f(aeo, aep);
    }

    Material b(Material material) {
        return this.a(aeq + material.name(), material);
    }

    float hg() {
        return this.b(aer, 0.25, 0.0, 4.0);
    }

    float hh() {
        return this.b(aes, 1.35, 0.5, 2.0);
    }

    void b(YamlConfiguration yamlConfiguration) {
        this.adK = yamlConfiguration;
    }

    private double a(String string, double d2, double d3, double d4) {
        double d5 = this.adK.getDouble(string, d2);
        if (!Double.isFinite(d5)) {
            return d2;
        }
        return Math.max(d3, Math.min(d4, d5));
    }

    private float b(String string, double d2, double d3, double d4) {
        return (float)this.a(string, d2, d3, d4);
    }

    private long a(String string, long l2, long l3, long l4) {
        return Math.max(l3, Math.min(l4, this.adK.getLong(string, l2)));
    }

    private Material a(String string, Material material) {
        String string2 = this.adK.getString(string, material.name());
        try {
            Material material2 = Material.valueOf((String)string2.trim().toUpperCase(Locale.ROOT));
            return material2.isItem() && !material2.isAir() ? material2 : material;
        }
        catch (RuntimeException runtimeException) {
            return material;
        }
    }

    private Sound f(String string, String string2) {
        String string3 = this.adK.getString(string, string2);
        try {
            return Sound.valueOf((String)string3.trim().toUpperCase(Locale.ROOT));
        }
        catch (RuntimeException runtimeException) {
            try {
                return Sound.valueOf((String)string2);
            }
            catch (RuntimeException runtimeException2) {
                return null;
            }
        }
    }

    static {
        adL = nL.h("Ueg1BscHwKCWryPFRjE73MY2V6rA9H57o1hMMW/Y9w==", -2114630779);
        adM = nL.h("l9BaiaWxQOS7J8w4cdtqo/Pn01h71Tvev5wD+IRljw==", -760599021);
        adN = nL.h("kZzl74/f", -1121340150);
        adO = nL.h("5QqJ6UetCxjH6csj8cGQ/Y0fOlm107LRPL73Q6R8JsxAP5mDZ84=", 111011470);
        adP = nL.h("TcCbo0YmBfeFZaTiSbVaX73MlZeGwuMLjErWv40vFDTLrIib216cklCQ", -1322971824);
        adQ = nL.h("paqO2T7rVgkEZKO+5AZdFkrrxo/THBU3oeJyYJsUrULD78pR", 1890443694);
        adR = nL.h("/vNYyHcVzh1/WyvFSzeifXwjOs0SCWw=", 1282300541);
        adS = nL.h("ptsUfPGaje35JXj0KjQ0om1fe9vWa9ZrZIyj/dcROC+oc9ZTVg==", -998877771);
        adT = nL.h("epKU1+CngKB92XSoKJXENkx9tkWJ3gT9Aly9QTosk2Z8vask", -685303023);
        adU = nL.h("OdbBdFwoTmRehZgk1Yka2cgm6351jMV9wyqx7EPK2+tLtFYZcNI=", -1365316718);
        adV = nL.h("qtdve/7bc6L8K5ZeNDjQ7lGRPrC4dcuxWN0=", -777768721);
        adW = nL.h("0PeBLOUjPcz39JMnNIqOhA1psXnAdGw+/eI9PQ2sZZU2EpZEY2V/", -1569084393);
        adX = nL.h("Av8V0okxXTWAt9Fln+7F4DhVSEyVDwuGZfzw42Sgso02c/zm0Y8=", -399737063);
        adY = nL.h("sVl60c0zpOoNHl8ovraZKcbXRt8T5dKK4Q63OMXJLA==", -1483821156);
        adZ = nL.h("j0WGqO9z9L5ee5udhQWBRiRNXyJfXMtuAJR9OtLGSb+L", 953184392);
        aea = nL.h("y1CEQY0NlAyokg==", 763667852);
        aeb = nL.h("8nlgdV5jI83via2SOjICM6M6I/ylY6VbkeJziQp3KMx2E30AnXs=", 784941178);
        aec = nL.h("mEBJkKqjotZk4IKwAd3xXdqSF4TS+HF4B7p2xBTk", 1794004310);
        aed = nL.h("ZCnMOU+1FGyzDjT9Km9RYthTnML/n4f8/cwHEHIvH/8cTeVe+FSE9Xw=", -2017610954);
        aee = nL.h("jdM6OxNLZNRsRxctqFEecnlrn0lay2jxzQ+DVvmcBJKLSxGQZ5+11h5F", 1274067503);
        aef = nL.h("sI1l7yLJj6jgp7tSC2Vaoag4xgN14K41loCH9K0=", -1633009810);
        aeg = nL.h("wcInzz66ilJx2md1CSHZRlnGOc12Wdf9rQ==", -305965681);
        aeh = nL.h("QTgdvXUX70fFWRnTh1GTORzzUWyIXUqgA7nNFOi0", -538901184);
        aei = nL.h("Nv3mrII0SbuAN1w5rEuKUmFh4TVEGzd4hb3Cufo=", 1263760640);
        aej = nL.h("k1eyTRpJcZjCx6tqRCoJXKijI5S21OmY2BP0XRhFqxg6ja3vIWw=", 1548846710);
        aek = nL.h("8nDqsbiAVx2N8R3p+8efRHPWBKFznWMQQ8yveChnW8A=", 580445354);
        ael = nL.h("LGZjKzzBZJ9OqJlqlD3T527qWRqxDrgygtVLmcgveIn+iddgcGZr", -1513884342);
        aem = nL.h("UgPJjfYZ4bxEBeOw/BnfkttWpRhF28Xfwfo0cMDFi1qy0RGpJRg=", -570939917);
        aen = nL.h("7My0C8m+zWlpUyWqI4vDcHv4/Vh7qCBC2s5d6pYyupYx6Dt/cuo=", -1328361559);
        aeo = nL.h("Z6wvTKkC4tZuGcZtvLrHg5N2", 1671682602);
        aep = nL.h("yuG6BAMfH5HKRyItqvV9Y2g=", 1989716548);
        aeq = nL.h("nX2mLjk3JGptcfRgjsQoxp2e6NmgMTFBjB7JLz9As/B6HeY=", 2145141538);
        aer = nL.h("cnGMSANjxodgrB6b2X9/gracsUqdR2v2ZQ==", 714602769);
        aes = nL.h("cJie6Hc01N0zoj7GqMBna1yPWz6WS25W", 995657493);
    }
}

