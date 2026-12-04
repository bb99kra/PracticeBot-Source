/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Keyed
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.ob;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qR;
import com.sheldera.practicebot.x.qS;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uI;
import com.sheldera.practicebot.x.uJ;
import com.sheldera.practicebot.x.uK;
import com.sheldera.practicebot.x.uL;
import com.sheldera.practicebot.x.uM;
import com.sheldera.practicebot.x.uN;
import com.sheldera.practicebot.x.uO;
import com.sheldera.practicebot.x.uP;
import com.sheldera.practicebot.x.uQ;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.uS;
import com.sheldera.practicebot.x.uU;
import com.sheldera.practicebot.x.vm;
import com.sheldera.practicebot.x.wc;
import com.sheldera.practicebot.x.wd;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.bukkit.Keyed;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class uT {
    private static final Pattern dtF;
    private static final String dtG;
    private final PracticeBotPlugin dtH;
    private File Nb;
    private FileConfiguration dhy;
    private final Map<String, uH> dtI = new LinkedHashMap<String, uH>();
    private static final /* synthetic */ String dtJ;
    private static final /* synthetic */ String dtK;
    private static final /* synthetic */ String dtL;
    private static final /* synthetic */ String dtM;
    private static final /* synthetic */ String dtN;
    private static final /* synthetic */ String dtO;
    private static final /* synthetic */ String dtP;
    private static final /* synthetic */ String dtQ;
    private static final /* synthetic */ String dtR;
    private static final /* synthetic */ String dtS;
    private static final /* synthetic */ String dtT;
    private static final /* synthetic */ String dtU;
    private static final /* synthetic */ String dtV;
    private static final /* synthetic */ String dtW;
    private static final /* synthetic */ String dtX;
    private static final /* synthetic */ String dtY;
    private static final /* synthetic */ String dtZ;
    private static final /* synthetic */ String dua;
    private static final /* synthetic */ String dub;
    private static final /* synthetic */ String duc;
    private static final /* synthetic */ String dud;
    private static final /* synthetic */ String due;
    private static final /* synthetic */ String duf;
    private static final /* synthetic */ String dug;
    private static final /* synthetic */ String duh;
    private static final /* synthetic */ String dui;
    private static final /* synthetic */ String duj;
    private static final /* synthetic */ String duk;
    private static final /* synthetic */ String dul;
    private static final /* synthetic */ String dum;
    private static final /* synthetic */ String dun;
    private static final /* synthetic */ String duo;
    private static final /* synthetic */ String dup;
    private static final /* synthetic */ String duq;
    private static final /* synthetic */ String dur;
    private static final /* synthetic */ String dus;
    private static final /* synthetic */ String dut;
    private static final /* synthetic */ String duu;
    private static final /* synthetic */ String duv;
    private static final /* synthetic */ String duw;
    private static final /* synthetic */ String dux;
    private static final /* synthetic */ String duy;
    private static final /* synthetic */ String duz;
    private static final /* synthetic */ String duA;
    private static final /* synthetic */ String duB;
    private static final /* synthetic */ String duC;
    private static final /* synthetic */ String duD;
    private static final /* synthetic */ String duE;
    private static final /* synthetic */ String duF;
    private static final /* synthetic */ String duG;
    private static final /* synthetic */ String duH;
    private static final /* synthetic */ String duI;
    private static final /* synthetic */ String duJ;
    private static final /* synthetic */ String duK;
    private static final /* synthetic */ String duL;
    private static final /* synthetic */ String duM;
    private static final /* synthetic */ String duN;
    private static final /* synthetic */ String duO;
    private static final /* synthetic */ String duP;
    private static final /* synthetic */ String duQ;
    private static final /* synthetic */ String duR;
    private static final /* synthetic */ String duS;
    private static final /* synthetic */ String duT;
    private static final /* synthetic */ String duU;
    private static final /* synthetic */ String duV;
    private static final /* synthetic */ String duW;
    private static final /* synthetic */ String duX;
    private static final /* synthetic */ String duY;
    private static final /* synthetic */ String duZ;
    private static final /* synthetic */ String dva;
    private static final /* synthetic */ String dvb;
    private static final /* synthetic */ String dvc;
    private static final /* synthetic */ String dvd;
    private static final /* synthetic */ String dve;
    private static final /* synthetic */ String dvf;
    private static final /* synthetic */ String dvg;
    private static final /* synthetic */ String dvh;
    private static final /* synthetic */ String dvi;
    private static final /* synthetic */ String dvj;
    private static final /* synthetic */ String dvk;
    private static final /* synthetic */ String dvl;
    private static final /* synthetic */ String dvm;
    private static final /* synthetic */ String dvn;
    private static final /* synthetic */ String dvo;
    private static final /* synthetic */ String dvp;
    private static final /* synthetic */ String dvq;
    private static final /* synthetic */ String dvr;
    private static final /* synthetic */ String dvs;
    private static final /* synthetic */ String dvt;
    private static final /* synthetic */ String dvu;
    private static final /* synthetic */ String dvv;
    private static final /* synthetic */ String dvw;
    private static final /* synthetic */ String dvx;
    private static final /* synthetic */ String dvy;
    private static final /* synthetic */ String dvz;
    private static final /* synthetic */ String dvA;
    private static final /* synthetic */ String dvB;
    private static final /* synthetic */ String dvC;
    private static final /* synthetic */ String dvD;
    private static final /* synthetic */ String dvE;
    private static final /* synthetic */ String dvF;
    private static final /* synthetic */ String dvG;
    private static final /* synthetic */ String dvH;
    private static final /* synthetic */ String dvI;
    private static final /* synthetic */ String dvJ;
    private static final /* synthetic */ String dvK;
    private static final /* synthetic */ String dvL;
    private static final /* synthetic */ String dvM;
    private static final /* synthetic */ String dvN;
    private static final /* synthetic */ String dvO;
    private static final /* synthetic */ String dvP;
    private static final /* synthetic */ String dvQ;
    private static final /* synthetic */ String dvR;
    private static final /* synthetic */ String dvS;
    private static final /* synthetic */ String dvT;
    private static final /* synthetic */ String dvU;
    private static final /* synthetic */ String dvV;
    private static final /* synthetic */ String dvW;
    private static final /* synthetic */ String dvX;
    private static final /* synthetic */ String dvY;
    private static final /* synthetic */ String dvZ;
    private static final /* synthetic */ String dwa;
    private static final /* synthetic */ String dwb;
    private static final /* synthetic */ String dwc;
    private static final /* synthetic */ String dwd;
    private static final /* synthetic */ String dwe;
    private static final /* synthetic */ String dwf;
    private static final /* synthetic */ String dwg;
    private static final /* synthetic */ String dwh;
    private static final /* synthetic */ String dwi;
    private static final /* synthetic */ String dwj;
    private static final /* synthetic */ String dwk;
    private static final /* synthetic */ String dwl;
    private static final /* synthetic */ String dwm;
    private static final /* synthetic */ String dwn;
    private static final /* synthetic */ String dwo;
    private static final /* synthetic */ String dwp;
    private static final /* synthetic */ String dwq;
    private static final /* synthetic */ String dwr;
    private static final /* synthetic */ String dws;
    private static final /* synthetic */ String dwt;
    private static final /* synthetic */ String dwu;
    private static final /* synthetic */ String dwv;
    private static final /* synthetic */ String dww;
    private static final /* synthetic */ String dwx;
    private static final /* synthetic */ String dwy;
    private static final /* synthetic */ String dwz;
    private static final /* synthetic */ String dwA;
    private static final /* synthetic */ String dwB;
    private static final /* synthetic */ String dwC;
    private static final /* synthetic */ String dwD;
    private static final /* synthetic */ String dwE;
    private static final /* synthetic */ String dwF;
    private static final /* synthetic */ String dwG;
    private static final /* synthetic */ String dwH;
    private static final /* synthetic */ String dwI;
    private static final /* synthetic */ String dwJ;
    private static final /* synthetic */ String dwK;
    private static final /* synthetic */ String dwL;
    private static final /* synthetic */ String dwM;
    private static final /* synthetic */ String dwN;
    private static final /* synthetic */ String dwO;
    private static final /* synthetic */ String dwP;
    private static final /* synthetic */ String dwQ;
    private static final /* synthetic */ String dwR;
    private static final /* synthetic */ String dwS;
    private static final /* synthetic */ String dwT;
    private static final /* synthetic */ String dwU;
    private static final /* synthetic */ String dwV;
    private static final /* synthetic */ String dwW;
    private static final /* synthetic */ String dwX;
    private static final /* synthetic */ String dwY;
    private static final /* synthetic */ String dwZ;
    private static final /* synthetic */ String dxa;
    private static final /* synthetic */ String dxb;
    private static final /* synthetic */ String dxc;
    private static final /* synthetic */ String dxd;
    private static final /* synthetic */ String dxe;
    private static final /* synthetic */ String dxf;
    private static final /* synthetic */ String dxg;
    private static final /* synthetic */ String dxh;
    private static final /* synthetic */ String dxi;
    private static final /* synthetic */ String dxj;
    private static final /* synthetic */ String dxk;
    private static final /* synthetic */ String dxl;
    private static final /* synthetic */ String dxm;
    private static final /* synthetic */ String dxn;
    private static final /* synthetic */ String dxo;
    private static final /* synthetic */ String dxp;
    private static final /* synthetic */ String dxq;
    private static final /* synthetic */ String dxr;
    private static final /* synthetic */ String dxs;
    private static final /* synthetic */ String dxt;
    private static final /* synthetic */ String dxu;
    private static final /* synthetic */ String dxv;
    private static final /* synthetic */ String dxw;
    private static final /* synthetic */ String dxx;
    private static final /* synthetic */ String dxy;
    private static final /* synthetic */ String dxz;
    private static final /* synthetic */ String dxA;
    private static final /* synthetic */ String dxB;
    private static final /* synthetic */ String dxC;
    private static final /* synthetic */ String dxD;
    private static final /* synthetic */ String dxE;
    private static final /* synthetic */ String dxF;
    private static final /* synthetic */ String dxG;
    private static final /* synthetic */ String dxH;
    private static final /* synthetic */ String dxI;
    private static final /* synthetic */ String dxJ;
    private static final /* synthetic */ String dxK;
    private static final /* synthetic */ String dxL;
    private static final /* synthetic */ String dxM;
    private static final /* synthetic */ String dxN;
    private static final /* synthetic */ String dxO;
    private static final /* synthetic */ String dxP;
    private static final /* synthetic */ String dxQ;
    private static final /* synthetic */ String dxR;
    private static final /* synthetic */ String dxS;
    private static final /* synthetic */ String dxT;
    private static final /* synthetic */ String dxU;
    private static final /* synthetic */ String dxV;
    private static final /* synthetic */ String dxW;
    private static final /* synthetic */ String dxX;
    private static final /* synthetic */ String dxY;
    private static final /* synthetic */ String dxZ;
    private static final /* synthetic */ String dya;
    private static final /* synthetic */ String dyb;
    private static final /* synthetic */ String dyc;
    private static final /* synthetic */ String dyd;
    private static final /* synthetic */ String dye;
    private static final /* synthetic */ String dyf;
    private static final /* synthetic */ String dyg;
    private static final /* synthetic */ String dyh;
    private static final /* synthetic */ String dyi;
    private static final /* synthetic */ String dyj;
    private static final /* synthetic */ String dyk;
    private static final /* synthetic */ String dyl;
    private static final /* synthetic */ String dym;
    private static final /* synthetic */ String dyn;
    private static final /* synthetic */ String dyo;
    private static final /* synthetic */ String dyp;
    private static final /* synthetic */ String dyq;
    private static final /* synthetic */ String dyr;
    private static final /* synthetic */ String dys;
    private static final /* synthetic */ String dyt;
    private static final /* synthetic */ String dyu;
    private static final /* synthetic */ String dyv;
    private static final /* synthetic */ String dyw;
    private static final /* synthetic */ String dyx;
    private static final /* synthetic */ String dyy;
    private static final /* synthetic */ String dyz;
    private static final /* synthetic */ String dyA;
    private static final /* synthetic */ String dyB;
    private static final /* synthetic */ String dyC;
    private static final /* synthetic */ String dyD;
    private static final /* synthetic */ String dyE;
    private static final /* synthetic */ String dyF;
    private static final /* synthetic */ String dyG;
    private static final /* synthetic */ String dyH;
    private static final /* synthetic */ String dyI;
    private static final /* synthetic */ String dyJ;
    private static final /* synthetic */ String dyK;
    private static final /* synthetic */ String dyL;
    private static final /* synthetic */ String dyM;
    private static final /* synthetic */ String dyN;
    private static final /* synthetic */ String dyO;
    private static final /* synthetic */ String dyP;
    private static final /* synthetic */ String dyQ;
    private static final /* synthetic */ String dyR;
    private static final /* synthetic */ String dyS;
    private static final /* synthetic */ String dyT;
    private static final /* synthetic */ String dyU;
    private static final /* synthetic */ String dyV;
    private static final /* synthetic */ String dyW;
    private static final /* synthetic */ String dyX;
    private static final /* synthetic */ String dyY;
    private static final /* synthetic */ String dyZ;
    private static final /* synthetic */ String dza;
    private static final /* synthetic */ String dzb;
    private static final /* synthetic */ String dzc;
    private static final /* synthetic */ String dzd;
    private static final /* synthetic */ String dze;
    private static final /* synthetic */ String dzf;
    private static final /* synthetic */ String dzg;
    private static final /* synthetic */ String dzh;
    private static final /* synthetic */ String dzi;
    private static final /* synthetic */ String dzj;
    private static final /* synthetic */ String dzk;
    private static final /* synthetic */ String dzl;
    private static final /* synthetic */ String dzm;
    private static final /* synthetic */ String dzn;
    private static final /* synthetic */ String dzo;
    private static final /* synthetic */ String dzp;
    private static final /* synthetic */ String dzq;
    private static final /* synthetic */ String dzr;
    private static final /* synthetic */ String dzs;
    private static final /* synthetic */ String dzt;
    private static final /* synthetic */ String dzu;
    private static final /* synthetic */ String dzv;
    private static final /* synthetic */ String dzw;
    private static final /* synthetic */ String dzx;
    private static final /* synthetic */ String dzy;
    private static final /* synthetic */ String dzz;
    private static final /* synthetic */ String dzA;
    private static final /* synthetic */ String dzB;
    private static final /* synthetic */ String dzC;
    private static final /* synthetic */ String dzD;
    private static final /* synthetic */ String dzE;
    private static final /* synthetic */ String dzF;
    private static final /* synthetic */ String dzG;
    private static final /* synthetic */ String dzH;
    private static final /* synthetic */ String dzI;
    private static final /* synthetic */ String dzJ;
    private static final /* synthetic */ String dzK;
    private static final /* synthetic */ String dzL;
    private static final /* synthetic */ String dzM;
    private static final /* synthetic */ String dzN;
    private static final /* synthetic */ String dzO;
    private static final /* synthetic */ String dzP;
    private static final /* synthetic */ String dzQ;
    private static final /* synthetic */ String dzR;
    private static final /* synthetic */ String dzS;
    private static final /* synthetic */ String dzT;
    private static final /* synthetic */ String dzU;
    private static final /* synthetic */ String dzV;
    private static final /* synthetic */ String dzW;
    private static final /* synthetic */ String dzX;
    private static final /* synthetic */ String dzY;
    private static final /* synthetic */ String dzZ;
    private static final /* synthetic */ String dAa;
    private static final /* synthetic */ String dAb;
    private static final /* synthetic */ String dAc;
    private static final /* synthetic */ String dAd;
    private static final /* synthetic */ String dAe;
    private static final /* synthetic */ String dAf;
    private static final /* synthetic */ String dAg;
    private static final /* synthetic */ String dAh;
    private static final /* synthetic */ String dAi;
    private static final /* synthetic */ String dAj;
    private static final /* synthetic */ String dAk;
    private static final /* synthetic */ String dAl;
    private static final /* synthetic */ String dAm;
    private static final /* synthetic */ String dAn;
    private static final /* synthetic */ String dAo;
    private static final /* synthetic */ String dAp;
    private static final /* synthetic */ String dAq;
    private static final /* synthetic */ String dAr;
    private static final /* synthetic */ String dAs;
    private static final /* synthetic */ String dAt;
    private static final /* synthetic */ String dAu;
    private static final /* synthetic */ String dAv;
    private static final /* synthetic */ String dAw;
    private static final /* synthetic */ String dAx;
    private static final /* synthetic */ String dAy;
    private static final /* synthetic */ String dAz;
    private static final /* synthetic */ String dAA;
    private static final /* synthetic */ String dAB;
    private static final /* synthetic */ String dAC;
    private static final /* synthetic */ String dAD;
    private static final /* synthetic */ String dAE;
    private static final /* synthetic */ String dAF;
    private static final /* synthetic */ String dAG;
    private static final /* synthetic */ String dAH;
    private static final /* synthetic */ String dAI;
    private static final /* synthetic */ String dAJ;
    private static final /* synthetic */ String dAK;
    private static final /* synthetic */ String dAL;
    private static final /* synthetic */ String dAM;

    public uT(PracticeBotPlugin practiceBotPlugin) {
        this.dtH = practiceBotPlugin;
    }

    public void rJ() {
        this.Nb = new File(this.dtH.getDataFolder(), dtJ);
        this.dhy = wd.a((JavaPlugin)this.dtH, this.Nb, dtJ);
        if (this.QA()) {
            this.QD();
        }
        this.dtI.clear();
        ConfigurationSection configurationSection = this.dhy.getConfigurationSection(dtK);
        if (configurationSection == null) {
            this.dtH.getLogger().warning(dtL);
            return;
        }
        for (String string : configurationSection.getKeys(false)) {
            uH uH2;
            ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection(string);
            if (configurationSection2 == null || (uH2 = this.b(string, configurationSection2)) == null) continue;
            this.dtI.put(string.toLowerCase(Locale.ROOT), uH2);
        }
        this.dtH.cj("Loaded " + this.dtI.size() + " bot template(s).");
    }

    public uH eS(String string) {
        if (string == null) {
            return null;
        }
        uH uH2 = this.dtI.get(string.toLowerCase(Locale.ROOT));
        return uH2 != null ? uH2.OF() : null;
    }

    public Set<String> Qy() {
        return Collections.unmodifiableSet(this.dtI.keySet());
    }

    public synchronized Set<String> Qz() {
        this.QC();
        ConfigurationSection configurationSection = this.dhy.getConfigurationSection(dtK);
        return configurationSection == null ? Set.of() : Collections.unmodifiableSet(new LinkedHashSet(configurationSection.getKeys(false)));
    }

    public boolean eT(String string) {
        return string != null && this.dtI.containsKey(string.toLowerCase(Locale.ROOT));
    }

    public String normalizeTemplateKey(String string) {
        return string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
    }

    public String eU(String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT).replaceAll(dtM, dtN).replaceAll(dtO, dtN).replaceAll(dtP, dtN).replaceAll(dtQ, "").replaceAll(dtR, "");
        return this.normalizeTemplateKey(string2);
    }

    public boolean eV(String string) {
        String string2 = this.normalizeTemplateKey(string);
        return !string2.isEmpty() && dtF.matcher(string2).matches();
    }

    public uH eW(String string) {
        String string2 = this.normalizeTemplateKey(string);
        nO nO2 = this.dtH.Bs();
        qR qR2 = nO2.xj();
        String string3 = qR2 != null ? qR2.skillLevel : dtS;
        qS qS2 = this.fh(string3);
        return new uH(string2, string2, string2, "", nN.NORMAL, false, nO2.xK(), uR.REQUIRED, uN.REMOVE, uP.DESPAWN, 60L, 0L, new uJ(nO2.xP(), nO2.xQ(), nO2.xR(), nO2.xS(), nO2.xT(), false, false, false, nO2.yB(), nO2.yC(), nO2.yA(), nO2.yD(), nO2.yE(), true), new uL(false, false, false, false, false, false, 1, 1, 2, 0), new uO(this.d(nN.NORMAL, dtT, dtU), this.d(nN.NORMAL, dtV, dtU), this.d(nN.NORMAL, dtW, dtU), this.d(nN.NORMAL, dtX, dtU), this.d(nN.NORMAL, dtY, dtZ), this.d(nN.NORMAL, dua, dtZ), this.d(nN.NORMAL, dub, dtZ), this.d(nN.NORMAL, duc, dtZ), this.d(nN.NORMAL, dud, due), Math.max(0, this.dtH.a(nN.NORMAL, duf, 99)), nO2.b(nN.NORMAL), nO2.c(nN.NORMAL), null, new uI(this.dtH.b(nN.NORMAL, dug), this.dtH.c(nN.NORMAL, dug)), new uI(this.dtH.b(nN.NORMAL, duh), this.dtH.c(nN.NORMAL, duh)), new uI(this.dtH.b(nN.NORMAL, dui), this.dtH.c(nN.NORMAL, dui)), new uI(this.dtH.b(nN.NORMAL, duj), this.dtH.c(nN.NORMAL, duj))), new uM(false, qR2 != null ? qR2.skillLevel : dtS, qR2 != null ? qR2.aggressionWeight : 1.3, qR2 == null || qR2.usePearls, qR2 != null && qR2.useMace, qR2 != null && qR2.useGoldenApples, qR2 == null || qR2.placeObsidian, qR2 != null && qR2.breakBlocks, qR2 != null && qR2.strafingEnabled, qR2 != null && qR2.anchoringMode, qR2 != null ? qR2.healThreshold : 0.4, qR2 != null ? qR2.lowHpCrystalLethalReserve : 0.05, qR2 != null ? qR2.pearlCooldownMs : 1800L, qR2 != null ? qR2.cLn : 100.0, qS2.cLJ, qS2.cLK, qS2.cLL, qS2.cLM, qS2.cLN, qS2.cLO, qS2.cLP, qS2.cLQ, qS2.cLR, qS2.cLS, qS2.cLT, qS2.cLU), nO2.zG(), nO2.zH(), nO2.zI());
    }

    public synchronized boolean a(uH uH2, String string) {
        String string2;
        if (!this.dtH.Bk()) {
            return false;
        }
        if (uH2 == null) {
            return false;
        }
        this.QC();
        String string3 = this.normalizeTemplateKey(uH2.getKey());
        if (!this.eV(string3)) {
            return false;
        }
        ConfigurationSection configurationSection = this.dhy.getConfigurationSection(dtK);
        if (configurationSection == null) {
            configurationSection = this.dhy.createSection(dtK);
        }
        if (!(string2 = this.normalizeTemplateKey(string)).isEmpty() && !string2.equals(string3)) {
            this.dhy.set("templates." + string2, null);
            this.fi(string2);
        }
        this.fj(string3);
        this.dhy.set("templates." + string3, null);
        this.a(configurationSection.createSection(string3), uH2);
        if (!this.QD()) {
            return false;
        }
        this.rJ();
        return true;
    }

    public synchronized boolean eX(String string) {
        if (!this.dtH.Bk()) {
            return false;
        }
        this.QC();
        String string2 = this.normalizeTemplateKey(string);
        if (!this.dtI.containsKey(string2)) {
            return false;
        }
        this.dhy.set("templates." + string2, null);
        this.fi(string2);
        if (!this.QD()) {
            return false;
        }
        this.rJ();
        return true;
    }

    public synchronized boolean al(String string, String string2) {
        String string3 = this.normalizeTemplateKey(string);
        String string4 = this.normalizeTemplateKey(string2);
        if (!this.eV(string4) || this.eT(string4)) {
            return false;
        }
        uH uH2 = this.eS(string3);
        if (uH2 == null) {
            return false;
        }
        uH uH3 = new uH(string4, string4, uH2.iA(), uH2.getSkinName(), uH2.tp(), uH2.OG(), uH2.OH(), uH2.OI(), uH2.OJ(), uH2.OK(), uH2.OL(), uH2.OM(), uH2.ON(), uH2.OO(), uH2.OP(), uH2.OQ(), uH2.OR(), uH2.OS(), uH2.OT());
        return this.a(uH3, null);
    }

    public synchronized uU eY(String string) {
        String string22;
        ConfigurationSection configurationSection;
        this.QC();
        String string3 = this.normalizeTemplateKey(string);
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        if (!this.eV(string3)) {
            arrayList.add(duk);
            return new uU(string3, arrayList, arrayList2);
        }
        ConfigurationSection configurationSection2 = this.dhy.getConfigurationSection(dtK);
        ConfigurationSection configurationSection3 = configurationSection = configurationSection2 == null ? null : configurationSection2.getConfigurationSection(string3);
        if (configurationSection == null && configurationSection2 != null) {
            for (String string22 : configurationSection2.getKeys(false)) {
                if (!string22.equalsIgnoreCase(string3)) continue;
                configurationSection = configurationSection2.getConfigurationSection(string22);
                if (string22.equals(string3)) break;
                arrayList2.add("Configured key should be lowercase: " + string22);
                break;
            }
        }
        if (configurationSection == null) {
            arrayList.add(dul);
            return new uU(string3, arrayList, arrayList2);
        }
        uT.a(configurationSection, dum, nN.class, arrayList);
        uT.a(configurationSection, dun, uR.class, arrayList);
        uT.a(configurationSection, duo, uN.class, arrayList);
        uT.a(configurationSection, dup, uP.class, arrayList);
        uT.a(configurationSection, duq, arrayList);
        uT.a(configurationSection, dur, arrayList);
        uT.a(configurationSection, dus, arrayList);
        uT.a(configurationSection, dut, arrayList);
        String string4 = configurationSection.getString(duu, "").trim();
        string22 = configurationSection.getString(duv, "").trim();
        if (string4.isEmpty()) {
            arrayList2.add(duw);
        }
        if (string22.isEmpty()) {
            arrayList2.add(dux);
        }
        if (this.eS(string3) == null) {
            arrayList.add(duy);
        }
        return new uU(string3, arrayList, arrayList2);
    }

    private static <E extends Enum<E>> void a(ConfigurationSection configurationSection, String string, Class<E> clazz, List<String> list) {
        if (!configurationSection.contains(string)) {
            return;
        }
        String string2 = configurationSection.getString(string, "");
        try {
            Enum.valueOf(clazz, string2.trim().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            list.add(string + " has an unknown value: " + string2);
        }
    }

    private static void a(ConfigurationSection configurationSection, String string, List<String> list) {
        if (configurationSection.contains(string) && configurationSection.getDouble(string, -1.0) < 0.0) {
            list.add(string + " cannot be negative.");
        }
    }

    private uH b(String string, ConfigurationSection configurationSection) {
        try {
            int n2;
            nO nO2 = this.dtH.Bs();
            qR qR2 = nO2.xj();
            nN nN2 = this.dr(configurationSection.getString(dum, duz));
            boolean bl2 = configurationSection.getBoolean(duA, false);
            boolean bl3 = configurationSection.getBoolean(duB, nO2.xK());
            uR uR2 = this.fa(configurationSection.getString(dun, duC));
            uN uN2 = this.fb(configurationSection.getString(duo, duD));
            uP uP2 = this.fc(configurationSection.getString(dup, duE));
            long l2 = configurationSection.contains(duq) ? Math.max(0L, configurationSection.getLong(duq)) : Math.max(0L, Math.round(configurationSection.getDouble(dur, 3.0) * 20.0));
            long l3 = configurationSection.contains(dus) ? Math.max(0L, configurationSection.getLong(dus)) : Math.max(0L, Math.round(configurationSection.getDouble(dut, 0.0) * 20.0));
            ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection(duF);
            boolean bl4 = this.c(configurationSection2, duG, this.c(configurationSection2, duH, nO2.xP()));
            boolean bl5 = this.c(configurationSection2, duI, this.c(configurationSection2, duJ, nO2.xQ()));
            boolean bl6 = this.c(configurationSection2, duK, nO2.xR());
            boolean bl7 = this.c(configurationSection2, duL, nO2.xS());
            boolean bl8 = this.c(configurationSection2, duM, nO2.xT());
            boolean bl9 = this.c(configurationSection2, duN, false);
            boolean bl10 = this.c(configurationSection2, duO, false);
            boolean bl11 = this.c(configurationSection2, duP, false);
            boolean bl12 = this.c(configurationSection2, duQ, nN2 == nN.NORMAL);
            ConfigurationSection configurationSection3 = configurationSection2 != null ? configurationSection2.getConfigurationSection(duR) : null;
            boolean bl13 = this.c(configurationSection3, duS, nO2.yB());
            long l4 = this.az(this.a(configurationSection3, duT, (double)nO2.yC() / 1000.0));
            long l5 = this.az(this.a(configurationSection3, duU, (double)nO2.yA() / 1000.0));
            ConfigurationSection configurationSection4 = configurationSection2 != null ? configurationSection2.getConfigurationSection(duV) : null;
            boolean bl14 = this.c(configurationSection4, duW, nO2.yD());
            boolean bl15 = this.c(configurationSection4, duX, nO2.yE());
            uJ uJ2 = new uJ(bl4, bl5, bl6, bl7, bl8, bl9, bl10, bl11, bl13, l4, l5, bl14, bl15, bl12);
            ConfigurationSection configurationSection5 = configurationSection.getConfigurationSection(duY);
            uL uL2 = new uL(this.c(configurationSection5, duZ, false), this.c(configurationSection5, dva, false), this.c(configurationSection5, dvb, false), this.c(configurationSection5, dvc, false), this.c(configurationSection5, dvd, false), this.c(configurationSection5, dve, false), this.fd(this.a(configurationSection5, dvf, duz)), this.fe(this.a(configurationSection5, dvg, dtS)), this.ff(this.a(configurationSection5, dvh, dvi)), this.fg(this.a(configurationSection5, dvj, dvk)), this.c(configurationSection5, dvl, true), this.a(configurationSection5, dvm, 4.5), this.b(configurationSection5, dvn, 2));
            ConfigurationSection configurationSection6 = configurationSection.getConfigurationSection(dvo);
            boolean bl16 = nN2 == nN.UHC;
            String string2 = this.d(nN2, dtT, bl16 ? dvp : dtU);
            String string3 = this.a(configurationSection6, dvq, string2).toLowerCase(Locale.ROOT);
            if (bl16) {
                string3 = vm.fv(string3);
            }
            String string4 = this.d(nN2, dtV, string3);
            String string5 = this.d(nN2, dtW, string3);
            String string6 = this.d(nN2, dtX, string3);
            String string7 = this.d(nN2, dtY, bl16 ? dvr : dtZ);
            int n3 = n2 = Math.max(0, this.b(configurationSection6, dvs, this.dtH.a(nN2, duf, bl16 ? 0 : 99)));
            String string8 = this.a(configurationSection6, dvt, this.d(nN2, dud, bl16 ? dvu : due)).toLowerCase(Locale.ROOT);
            uO uO2 = new uO(this.a(configurationSection6, dvv, string3).toLowerCase(Locale.ROOT), this.a(configurationSection6, dvw, string4).toLowerCase(Locale.ROOT), this.a(configurationSection6, dvx, string5).toLowerCase(Locale.ROOT), this.a(configurationSection6, dvy, string6).toLowerCase(Locale.ROOT), this.a(configurationSection6, dvz, string7).toLowerCase(Locale.ROOT), this.a(configurationSection6, dvA, this.d(nN2, dua, bl16 ? dvr : dtZ)).toLowerCase(Locale.ROOT), this.a(configurationSection6, dvB, this.d(nN2, dub, bl16 ? dvr : dtZ)).toLowerCase(Locale.ROOT), this.a(configurationSection6, dvC, this.d(nN2, duc, bl16 ? dvr : dtZ)).toLowerCase(Locale.ROOT), string8, n3, this.c(configurationSection6, dvD, nO2.b(nN2)), this.c(configurationSection6, dvE, nO2.c(nN2)), this.f(configurationSection6 != null ? configurationSection6.getConfigurationSection(dvF) : null), this.a(configurationSection6, dug, nN2), this.a(configurationSection6, duh, nN2), this.a(configurationSection6, dui, nN2), this.a(configurationSection6, duj, nN2));
            ConfigurationSection configurationSection7 = configurationSection.getConfigurationSection(dvG);
            String string9 = this.a(configurationSection7, dvH, qR2 != null ? qR2.skillLevel : dtS).toUpperCase(Locale.ROOT);
            qS qS2 = this.fh(string9);
            long l6 = this.a(configurationSection7, dvI, dvJ, qS2.cLJ);
            long l7 = this.a(configurationSection7, dvK, dvJ, qS2.cLK);
            long l8 = this.a(configurationSection7, dvL, dvM, qS2.cLL);
            long l9 = this.a(configurationSection7, dvN, dvM, qS2.cLM);
            uM uM2 = new uM(this.c(configurationSection7, duS, nN2 == nN.CPVP), string9, this.a(configurationSection7, dvO, qR2 != null ? qR2.aggressionWeight : qS2.cLF), this.c(configurationSection7, dvP, qR2 == null || qR2.usePearls), this.c(configurationSection7, dvQ, qR2 != null && qR2.useMace), this.c(configurationSection7, dvR, qR2 != null && qR2.useGoldenApples), this.c(configurationSection7, dvS, qR2 == null || qR2.placeObsidian), this.c(configurationSection7, dvT, qR2 != null && qR2.breakBlocks), this.c(configurationSection7, dvU, qR2 != null && qR2.strafingEnabled), this.c(configurationSection7, dvV, qR2 != null && qR2.anchoringMode), this.a(configurationSection7, dvW, qR2 != null ? qR2.healThreshold : 0.4), this.a(configurationSection7, dvX, qR2 != null ? qR2.lowHpCrystalLethalReserve : 0.05), Math.max(1000L, this.a(configurationSection7, dvY, qR2 != null ? qR2.pearlCooldownMs : 1800L)), this.a(configurationSection7, dvZ, qR2 != null ? qR2.cLn : 100.0), l6, l7, l8, l9, Math.max(100L, this.a(configurationSection7, dwa, qS2.cLN)), this.b(configurationSection7, dwb, qS2.cLO), this.a(configurationSection7, dwc, qS2.cLP), this.a(configurationSection7, dwd, qS2.cLQ), this.b(configurationSection7, dwe, qS2.cLR), this.a(configurationSection7, dwf, qS2.cLS), this.a(configurationSection7, dwg, qS2.cLT), this.b(configurationSection7, dwh, qS2.cLU));
            ConfigurationSection configurationSection8 = configurationSection.getConfigurationSection(dwi);
            uQ uQ2 = nO2.zG();
            int n4 = Math.max(0, Math.min(3, this.b(configurationSection8, dvH, uQ2.Pc())));
            boolean bl17 = configurationSection8 != null && configurationSection8.contains(dvH);
            uQ uQ3 = new uQ(nN2 == nN.MACE, n4, this.b(configurationSection8, dvg, uQ2.Pd()), this.b(configurationSection8, dwj, bl17 ? nM.bY(n4) : uQ2.PX()), this.b(configurationSection8, dwk, bl17 ? nM.bZ(n4) : uQ2.PY()), this.b(configurationSection8, dwl, bl17 ? nM.ca(n4) : uQ2.PZ()), this.b(configurationSection8, dwm, bl17 ? nM.cb(n4) : uQ2.Qa()), this.c(configurationSection8, dwn, uQ2.Qb()), this.c(configurationSection8, dvP, uQ2.Hx()), this.c(configurationSection8, dwo, uQ2.Qc()), this.c(configurationSection8, dwp, uQ2.Qd()), this.c(configurationSection8, dwq, uQ2.Qe()), this.c(configurationSection8, dwr, uQ2.Ph()), this.c(configurationSection8, dws, uQ2.Qf()), this.c(configurationSection8, dwt, uQ2.Qg()), this.c(configurationSection8, dwu, uQ2.Qh()), this.c(configurationSection8, dwv, uQ2.Qi()), this.b(configurationSection8, dww, uQ2.Qj()), this.c(configurationSection8, dwx, uQ2.Qk()));
            ConfigurationSection configurationSection9 = configurationSection.getConfigurationSection(dwy);
            uK uK2 = nO2.zH();
            int n5 = Math.max(0, Math.min(3, this.b(configurationSection9, dvH, uK2.Pc())));
            boolean bl18 = configurationSection9 != null && configurationSection9.contains(dvH);
            boolean bl19 = this.c(configurationSection9, dvP, uK2.Hx());
            boolean bl20 = this.c(configurationSection9, dwz, this.c(configurationSection9, dwA, uK2.Ps()));
            boolean bl21 = this.c(configurationSection9, dwB, this.c(configurationSection9, dwC, uK2.Pk()));
            uK uK3 = new uK(true, n5, this.b(configurationSection9, dvg, uK2.Pd()), this.b(configurationSection9, dwD, bl18 ? nM.bJ(n5) : uK2.Pe()), this.b(configurationSection9, dwE, bl18 ? nM.bK(n5) : uK2.Pf()), bl20, bl19, this.c(configurationSection9, dwr, uK2.Ph()), this.c(configurationSection9, dwF, uK2.Pi()), this.c(configurationSection9, dwG, uK2.Pj()), bl21, this.c(configurationSection9, dwH, uK2.Pl()), this.c(configurationSection9, dwI, uK2.Pm()), this.c(configurationSection9, dwJ, uK2.Pn()), this.c(configurationSection9, dwK, uK2.Po()), bl19 && this.c(configurationSection9, dwL, uK2.Pp()), this.c(configurationSection9, dwM, uK2.Pq()), this.c(configurationSection9, dwN, uK2.Pr()), this.b(configurationSection9, dwO, uK2.Pt()), this.b(configurationSection9, dwP, uK2.Pu()), this.b(configurationSection9, dwQ, uK2.Pv()), this.b(configurationSection9, dwR, uK2.Pw()), this.b(configurationSection9, dwS, uK2.Px()), this.b(configurationSection9, dwT, uK2.Py()), this.b(configurationSection9, dwU, uK2.Pz()), this.b(configurationSection9, dwV, uK2.PA()), this.b(configurationSection9, dwW, uK2.PB()), this.c(configurationSection9, dwX, uK2.PC()), this.c(configurationSection9, dwY, uK2.PD()), this.b(configurationSection9, dwZ, uK2.PE()));
            ConfigurationSection configurationSection10 = configurationSection.getConfigurationSection(dxa);
            uS uS2 = nO2.zI();
            int n6 = Math.max(0, Math.min(3, this.b(configurationSection10, dvH, uS2.Pc())));
            boolean bl22 = configurationSection10 != null && configurationSection10.contains(dvH);
            uS uS3 = new uS(nN2 == nN.UHC, n6, this.b(configurationSection10, dvg, uS2.Pd()), this.b(configurationSection10, dxb, bl22 ? nM.bT(n6) : uS2.Qm()), this.c(configurationSection10, dxc, uS2.Qn()), this.c(configurationSection10, dwK, uS2.Po()), this.c(configurationSection10, dxd, uS2.Qo()), this.c(configurationSection10, dxe, uS2.Qp()), this.c(configurationSection10, dxf, uS2.Qq()), this.c(configurationSection10, dwr, uS2.Ph()), this.c(configurationSection10, dwt, uS2.Qg()), this.c(configurationSection10, dxg, uS2.Qr()), this.b(configurationSection10, dxh, uS2.Qs()), this.b(configurationSection10, dxi, uS2.Qt()), 0, this.b(configurationSection10, dxj, bl22 ? nM.bU(n6) : uS2.Qv()), this.b(configurationSection10, dxk, uS2.Qw()), this.c(configurationSection10, dwY, uS2.PD()), this.c(configurationSection10, dwp, uS2.Qd()), this.c(configurationSection10, dwX, uS2.PC()), this.c(configurationSection10, dxl, uS2.Qx()));
            String string10 = configurationSection.getString(duu, string);
            String string11 = configurationSection.getString(duv, string10);
            String string12 = configurationSection.getString(dxm, "");
            return new uH(string, string10, string11, string12, nN2, bl2, bl3, uR2, uN2, uP2, l2, l3, uJ2, uL2, uO2, uM2, uQ3, uK3, uS3);
        }
        catch (Exception exception) {
            this.dtH.getLogger().warning("Failed to load bot template '" + string + "': " + exception.getMessage());
            return null;
        }
    }

    private uI a(ConfigurationSection configurationSection, String string, nN nN2) {
        ConfigurationSection configurationSection2 = configurationSection != null ? configurationSection.getConfigurationSection(dxn) : null;
        ConfigurationSection configurationSection3 = configurationSection2 != null ? configurationSection2.getConfigurationSection(string) : null;
        String string2 = configurationSection3 != null && configurationSection3.contains(dxo) ? configurationSection3.getString(dxo, "") : this.dtH.b(nN2, string);
        String string3 = configurationSection3 != null && configurationSection3.contains(dxp) ? configurationSection3.getString(dxp, "") : this.dtH.c(nN2, string);
        return new uI(string2, string3);
    }

    private ItemStack f(ConfigurationSection configurationSection) {
        Object object;
        if (configurationSection == null || !configurationSection.contains(dxp)) {
            return null;
        }
        Material material = Material.matchMaterial((String)configurationSection.getString(dxp, ""));
        if (material == null || material.isAir()) {
            this.dtH.getLogger().warning("Ignoring template main-hand item with invalid material: " + configurationSection.getString(dxp, ""));
            return null;
        }
        ItemStack itemStack = new ItemStack(material, Math.max(1, configurationSection.getInt(dxq, 1)));
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            if (configurationSection.contains(duu)) {
                itemMeta.setDisplayName(wc.cO(configurationSection.getString(duu, "")));
            }
            if (configurationSection.isList(dxr)) {
                object = new ArrayList();
                for (String string : configurationSection.getStringList(dxr)) {
                    object.add(wc.cO(string));
                }
                itemMeta.setLore((List)object);
            }
            itemMeta.setUnbreakable(configurationSection.getBoolean(duX, true));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE});
            itemStack.setItemMeta(itemMeta);
        }
        if ((object = configurationSection.getConfigurationSection(dxs)) != null) {
            for (String string : object.getKeys(false)) {
                Enchantment enchantment = this.eZ(string);
                if (enchantment == null) {
                    this.dtH.getLogger().warning("Ignoring unknown main-hand enchantment '" + string + "' in bot template.");
                    continue;
                }
                itemStack.addUnsafeEnchantment(enchantment, Math.max(1, object.getInt(string, 1)));
            }
        }
        return itemStack;
    }

    /*
     * Exception decompiling
     */
    private Enchantment eZ(String var1_1) {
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

    private nN dr(String string) {
        if (string == null) {
            return nN.NORMAL;
        }
        try {
            return nN.valueOf(string.trim().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.dtH.getLogger().warning("Unknown bot type '" + string + "' in bot_templates.yml, using NORMAL.");
            return nN.NORMAL;
        }
    }

    private uR fa(String string) {
        if (string == null) {
            return uR.REQUIRED;
        }
        try {
            return uR.valueOf(string.trim().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.dtH.getLogger().warning("Unknown target-binding mode '" + string + "' in bot_templates.yml, using REQUIRED.");
            return uR.REQUIRED;
        }
    }

    private uN fb(String string) {
        if (string == null) {
            return uN.REMOVE;
        }
        try {
            return uN.valueOf(string.trim().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.dtH.getLogger().warning("Unknown death-mode '" + string + "' in bot_templates.yml, using REMOVE.");
            return uN.REMOVE;
        }
    }

    /*
     * Exception decompiling
     */
    private uP fc(String var1_1) {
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
    private int fd(String var1_1) {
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
    private int fe(String var1_1) {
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
    private int ff(String var1_1) {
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
    private int fg(String var1_1) {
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

    private qS fh(String string) {
        qS qS2 = qQ.dO(string == null ? "" : string.toUpperCase(Locale.ROOT));
        if (qS2 != null) {
            return qS2;
        }
        qS2 = qQ.dO(dtS);
        if (qS2 != null) {
            return qS2;
        }
        return new qS(1.3, 1.0, 120L, 190L, 80L, 135L, 600L, 14, 70L, 160L, 7, 90L, 210L, 18);
    }

    private long a(ConfigurationSection configurationSection, String string, String string2, long l2) {
        if (configurationSection == null) {
            return l2;
        }
        if (configurationSection.contains(string)) {
            return configurationSection.getLong(string, l2);
        }
        if (string2 != null && configurationSection.contains(string2)) {
            return configurationSection.getLong(string2, l2);
        }
        return l2;
    }

    private boolean c(ConfigurationSection configurationSection, String string, boolean bl2) {
        return configurationSection != null ? configurationSection.getBoolean(string, bl2) : bl2;
    }

    private String a(ConfigurationSection configurationSection, String string, String string2) {
        return configurationSection != null ? configurationSection.getString(string, string2) : string2;
    }

    private String d(nN nN2, String string, String string2) {
        String string3 = this.dtH.a(nN2, string, string2);
        return string3 == null ? string2 : string3.toLowerCase(Locale.ROOT);
    }

    private int b(ConfigurationSection configurationSection, String string, int n2) {
        return configurationSection != null ? configurationSection.getInt(string, n2) : n2;
    }

    private long a(ConfigurationSection configurationSection, String string, long l2) {
        return configurationSection != null ? configurationSection.getLong(string, l2) : l2;
    }

    private double a(ConfigurationSection configurationSection, String string, double d2) {
        return configurationSection != null ? configurationSection.getDouble(string, d2) : d2;
    }

    private long az(double d2) {
        return Math.max(0L, Math.round(d2 * 1000.0));
    }

    private boolean QA() {
        Object object;
        if (this.dhy == null) {
            return false;
        }
        List<String> list = this.QB();
        boolean bl2 = false;
        ConfigurationSection configurationSection = this.dhy.getConfigurationSection(dtK);
        if (configurationSection != null) {
            object = list.iterator();
            while (object.hasNext()) {
                String string = (String)object.next();
                if (!configurationSection.contains(string)) continue;
                configurationSection.set(string, null);
                bl2 = true;
            }
        }
        if (!(object = this.dhy.getStringList(dyd)).equals(list)) {
            this.dhy.set(dyd, list);
            bl2 = true;
        }
        return bl2;
    }

    private void fi(String string) {
        String string2 = this.normalizeTemplateKey(string);
        if (!this.eV(string2)) {
            return;
        }
        List<String> list = this.QB();
        if (!list.contains(string2)) {
            list.add(string2);
            this.dhy.set(dyd, list);
        }
    }

    private void fj(String string) {
        String string2 = this.normalizeTemplateKey(string);
        if (!this.eV(string2)) {
            return;
        }
        List<String> list = this.QB();
        if (list.remove(string2)) {
            this.dhy.set(dyd, list);
        }
    }

    private List<String> QB() {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (this.dhy == null) {
            return arrayList;
        }
        for (String string : this.dhy.getStringList(dyd)) {
            String string2 = this.normalizeTemplateKey(string);
            if (!this.eV(string2) || arrayList.contains(string2)) continue;
            arrayList.add(string2);
        }
        return arrayList;
    }

    private void QC() {
        if (this.dhy == null || this.Nb == null) {
            this.rJ();
        }
    }

    private boolean QD() {
        try {
            this.dhy.save(this.Nb);
            return true;
        }
        catch (IOException iOException) {
            this.dtH.getLogger().severe("Failed to save bot_templates.yml: " + iOException.getMessage());
            return false;
        }
    }

    private void a(ConfigurationSection configurationSection, uH uH2) {
        Object object;
        Object object2;
        configurationSection.set(duu, (Object)uH2.jx());
        configurationSection.set(duv, (Object)uH2.iA());
        configurationSection.set(dxm, (Object)uH2.getSkinName());
        configurationSection.set(dum, (Object)uH2.tp().name());
        configurationSection.set(duA, (Object)uH2.OG());
        configurationSection.set(duB, (Object)uH2.OH());
        configurationSection.set(dun, (Object)uH2.OI().name());
        configurationSection.set(duo, (Object)uH2.OJ().name());
        configurationSection.set(dup, (Object)uH2.OK().name());
        configurationSection.set(duq, null);
        configurationSection.set(dur, (Object)((double)uH2.OL() / 20.0));
        configurationSection.set(dus, null);
        configurationSection.set(dut, (Object)((double)uH2.OM() / 20.0));
        nN nN2 = uH2.tp();
        if (nN2 == nN.NORMAL || nN2 == nN.DUMMY) {
            object2 = uH2.ON();
            configurationSection.set(dye, (Object)((uJ)object2).OX());
            configurationSection.set(dyf, (Object)((uJ)object2).OY());
            configurationSection.set(dyg, (Object)((uJ)object2).tY());
            configurationSection.set(dyh, (Object)((uJ)object2).tZ());
            configurationSection.set(dyi, (Object)((uJ)object2).ua());
            configurationSection.set(dyj, (Object)((uJ)object2).ub());
            configurationSection.set(dyk, (Object)(nN2 == nN.DUMMY && ((uJ)object2).uc() ? 1 : 0));
            configurationSection.set(dyl, (Object)((uJ)object2).ue());
            configurationSection.set(dym, (Object)((uJ)object2).OZ());
            configurationSection.set(dyn, (Object)((double)((uJ)object2).Pa() / 1000.0));
            configurationSection.set(dyo, (Object)((double)((uJ)object2).uh() / 1000.0));
            configurationSection.set(dyp, (Object)((uJ)object2).ui());
            configurationSection.set(dyq, (Object)((uJ)object2).uj());
            if (nN2 == nN.NORMAL) {
                configurationSection.set(dyr, (Object)((uJ)object2).tO());
            } else {
                configurationSection.set(dyr, null);
            }
        } else {
            configurationSection.set(duF, null);
        }
        if (nN2 == nN.NORMAL) {
            object2 = uH2.OO();
            configurationSection.set(dys, (Object)((uL)object2).PF());
            configurationSection.set(dyt, (Object)((uL)object2).PG());
            configurationSection.set(dyu, (Object)((uL)object2).PH());
            configurationSection.set(dyv, (Object)((uL)object2).PI());
            configurationSection.set(dyw, (Object)((uL)object2).PJ());
            configurationSection.set(dyx, (Object)((uL)object2).PK());
            configurationSection.set(dyy, (Object)this.dn(((uL)object2).PL()));
            configurationSection.set(dyz, (Object)this.do(((uL)object2).Pd()));
            configurationSection.set(dyA, (Object)this.dp(((uL)object2).PM()));
            configurationSection.set(dyB, (Object)this.dq(((uL)object2).PN()));
            configurationSection.set(dyC, (Object)((uL)object2).PO());
            configurationSection.set(dyD, (Object)((uL)object2).PP());
            configurationSection.set(dyE, (Object)((uL)object2).PQ());
        } else if (nN2 == nN.CPVP) {
            object2 = uH2.OO();
            configurationSection.set(duY, null);
            configurationSection.set(dyw, (Object)((uL)object2).PJ());
        } else {
            configurationSection.set(duY, null);
        }
        object2 = uH2.OP();
        configurationSection.set(dyF, (Object)this.a((uO)object2));
        configurationSection.set(dyG, (Object)((uO)object2).vZ());
        configurationSection.set(dyH, (Object)((uO)object2).wa());
        configurationSection.set(dyI, (Object)((uO)object2).wf());
        configurationSection.set(dyJ, (Object)((uO)object2).wg());
        boolean bl2 = nN2 == nN.MACE || nN2 == nN.CART;
        configurationSection.set(dyK, (Object)(bl2 ? ob.e(nN2, ((uO)object2).wb()) : ((uO)object2).wb()));
        configurationSection.set(dyL, (Object)(bl2 ? ob.e(nN2, ((uO)object2).wc()) : ((uO)object2).wc()));
        configurationSection.set(dyM, (Object)(bl2 ? ob.e(nN2, ((uO)object2).wd()) : ((uO)object2).wd()));
        configurationSection.set(dyN, (Object)(bl2 ? ob.e(nN2, ((uO)object2).we()) : ((uO)object2).we()));
        int n2 = ((uO)object2).wj();
        configurationSection.set(dyO, (Object)(nN2 == nN.CART ? (n2 > 0 ? due : dyP) : ((uO)object2).wi()));
        configurationSection.set(dyQ, (Object)n2);
        configurationSection.set(dyR, (Object)((uO)object2).uk());
        configurationSection.set(dyS, (Object)((uO)object2).ul());
        this.a(configurationSection, ((uO)object2).wl());
        this.a(configurationSection, dug, ((uO)object2).PS());
        this.a(configurationSection, duh, ((uO)object2).PT());
        this.a(configurationSection, dui, ((uO)object2).PU());
        this.a(configurationSection, duj, ((uO)object2).PV());
        if (nN2 == nN.CPVP) {
            object = uH2.OQ();
            configurationSection.set(dyT, (Object)true);
            configurationSection.set(dyU, (Object)((uM)object).PR());
            configurationSection.set(dyV, (Object)((uM)object).Hv());
            configurationSection.set(dyW, (Object)((uM)object).Hx());
            configurationSection.set(dyX, (Object)((uM)object).Hy());
            configurationSection.set(dyY, (Object)((uM)object).Hz());
            configurationSection.set(dyZ, (Object)((uM)object).HA());
            configurationSection.set(dza, (Object)((uM)object).HB());
            configurationSection.set(dzb, (Object)((uM)object).HC());
            configurationSection.set(dzc, (Object)((uM)object).HD());
            configurationSection.set(dzd, (Object)((uM)object).HE());
            configurationSection.set(dze, (Object)((uM)object).HF());
            configurationSection.set(dzf, (Object)((uM)object).HG());
            configurationSection.set(dzg, (Object)((uM)object).HH());
            configurationSection.set(dzh, (Object)((uM)object).HJ());
            configurationSection.set(dzi, (Object)((uM)object).HK());
            configurationSection.set(dzj, (Object)((uM)object).HM());
            configurationSection.set(dzk, (Object)((uM)object).HN());
            configurationSection.set(dzl, (Object)((uM)object).HW());
            configurationSection.set(dzm, (Object)((uM)object).HO());
            configurationSection.set(dzn, (Object)((uM)object).HP());
            configurationSection.set(dzo, (Object)((uM)object).HQ());
            configurationSection.set(dzp, (Object)((uM)object).HR());
            configurationSection.set(dzq, (Object)((uM)object).HS());
            configurationSection.set(dzr, (Object)((uM)object).HT());
            configurationSection.set(dzs, (Object)((uM)object).HU());
        } else {
            configurationSection.set(dvG, null);
        }
        if (nN2 == nN.MACE) {
            object = uH2.OR();
            configurationSection.set(dzt, (Object)true);
            configurationSection.set(dzu, (Object)((uQ)object).Pc());
            configurationSection.set(dzv, (Object)((uQ)object).Pd());
            configurationSection.set(dzw, (Object)((uQ)object).PX());
            configurationSection.set(dzx, (Object)((uQ)object).PY());
            configurationSection.set(dzy, (Object)((uQ)object).PZ());
            configurationSection.set(dzz, (Object)((uQ)object).Qa());
            configurationSection.set(dzA, (Object)((uQ)object).Qb());
            configurationSection.set(dzB, (Object)((uQ)object).Hx());
            configurationSection.set(dzC, (Object)((uQ)object).Qc());
            configurationSection.set(dzD, (Object)((uQ)object).Qd());
            configurationSection.set(dzE, (Object)((uQ)object).Qe());
            configurationSection.set(dzF, (Object)((uQ)object).Ph());
            configurationSection.set(dzG, (Object)((uQ)object).Qf());
            configurationSection.set(dzH, (Object)((uQ)object).Qg());
            configurationSection.set(dzI, (Object)((uQ)object).Qh());
            configurationSection.set(dzJ, (Object)((uQ)object).Qi());
            configurationSection.set(dzK, (Object)((uQ)object).Qj());
            configurationSection.set(dzL, (Object)((uQ)object).Qk());
        } else {
            configurationSection.set(dwi, null);
        }
        if (nN2 == nN.CART) {
            object = uH2.OS();
            configurationSection.set(dzM, (Object)true);
            configurationSection.set(dzN, (Object)((uK)object).Pc());
            configurationSection.set(dzO, (Object)((uK)object).Pd());
            configurationSection.set(dzP, (Object)((uK)object).Pe());
            configurationSection.set(dzQ, (Object)((uK)object).Pf());
            configurationSection.set(dzR, (Object)((uK)object).Ps());
            configurationSection.set(dzS, (Object)((uK)object).Hx());
            configurationSection.set(dzT, (Object)((uK)object).Ph());
            configurationSection.set(dzU, (Object)((uK)object).Pi());
            configurationSection.set(dzV, (Object)((uK)object).Pj());
            configurationSection.set(dzW, (Object)((uK)object).Pk());
            configurationSection.set(dzX, (Object)((uK)object).Pl());
            configurationSection.set(dzY, (Object)((uK)object).Pm());
            configurationSection.set(dzZ, (Object)((uK)object).Pn());
            configurationSection.set(dAa, (Object)((uK)object).Po());
            configurationSection.set(dAb, (Object)((uK)object).Pp());
            configurationSection.set(dAc, (Object)((uK)object).Pq());
            configurationSection.set(dAd, (Object)((uK)object).Pr());
            configurationSection.set(dAe, (Object)((uK)object).Pt());
            configurationSection.set(dAf, (Object)((uK)object).Pu());
            configurationSection.set(dAg, (Object)((uK)object).Pv());
            configurationSection.set(dAh, (Object)((uK)object).Pw());
            configurationSection.set(dAi, (Object)((uK)object).Px());
            configurationSection.set(dAj, (Object)((uK)object).Py());
            configurationSection.set(dAk, (Object)((uK)object).Pz());
            configurationSection.set(dAl, (Object)((uK)object).PA());
            configurationSection.set(dAm, (Object)((uK)object).PB());
            configurationSection.set(dAn, (Object)((uK)object).PC());
            configurationSection.set(dAo, (Object)((uK)object).PD());
            configurationSection.set(dAp, (Object)((uK)object).PE());
        } else {
            configurationSection.set(dwy, null);
        }
        if (nN2 == nN.UHC) {
            object = uH2.OT();
            configurationSection.set(dAq, (Object)true);
            configurationSection.set(dAr, (Object)((uS)object).Pc());
            configurationSection.set(dAs, (Object)((uS)object).Pd());
            configurationSection.set(dAt, (Object)((uS)object).Qm());
            configurationSection.set(dAu, (Object)((uS)object).Qn());
            configurationSection.set(dAv, (Object)((uS)object).Po());
            configurationSection.set(dAw, (Object)((uS)object).Qo());
            configurationSection.set(dAx, (Object)((uS)object).Qp());
            configurationSection.set(dAy, (Object)((uS)object).Qq());
            configurationSection.set(dAz, (Object)((uS)object).Ph());
            configurationSection.set(dAA, (Object)((uS)object).Qg());
            configurationSection.set(dAB, (Object)((uS)object).Qr());
            configurationSection.set(dAC, (Object)((uS)object).Qs());
            configurationSection.set(dAD, (Object)((uS)object).Qt());
            configurationSection.set(dAE, (Object)0);
            configurationSection.set(dAF, (Object)((uS)object).Qv());
            configurationSection.set(dAG, (Object)((uS)object).Qw());
            configurationSection.set(dAH, (Object)((uS)object).PD());
            configurationSection.set(dAI, (Object)((uS)object).Qd());
            configurationSection.set(dAJ, (Object)((uS)object).PC());
            configurationSection.set(dAK, (Object)((uS)object).Qx());
        } else {
            configurationSection.set(dxa, null);
        }
    }

    private String a(uO uO2) {
        if (uO2.vZ().equalsIgnoreCase(uO2.wa()) && uO2.wa().equalsIgnoreCase(uO2.wg())) {
            return uO2.wa();
        }
        return null;
    }

    private void a(ConfigurationSection configurationSection, String string, uI uI2) {
        String string2 = "inventory.trims." + string;
        if (uI2 == null) {
            configurationSection.set(string2, null);
            return;
        }
        configurationSection.set(string2 + ".pattern", (Object)uI2.me());
        configurationSection.set(string2 + ".material", (Object)uI2.OV());
    }

    private void a(ConfigurationSection configurationSection, ItemStack itemStack) {
        String string = dAL;
        if (itemStack == null || itemStack.getType().isAir()) {
            configurationSection.set(string, null);
            return;
        }
        configurationSection.set(string + ".material", (Object)itemStack.getType().name());
        configurationSection.set(string + ".amount", (Object)Math.max(1, itemStack.getAmount()));
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            configurationSection.set(string + ".name", itemMeta.hasDisplayName() ? wc.eg(itemMeta.getDisplayName()) : null);
            configurationSection.set(string + ".lore", this.q(itemMeta.getLore()));
            configurationSection.set(string + ".unbreakable", (Object)itemMeta.isUnbreakable());
            LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<String, Integer>();
            for (Map.Entry entry : itemMeta.getEnchants().entrySet()) {
                String string2 = this.a((Enchantment)entry.getKey());
                if (string2 == null) continue;
                linkedHashMap.put(string2, (Integer)entry.getValue());
            }
            configurationSection.set(string + ".enchantments", linkedHashMap.isEmpty() ? null : linkedHashMap);
        } else {
            configurationSection.set(string + ".name", null);
            configurationSection.set(string + ".lore", null);
            configurationSection.set(string + ".unbreakable", (Object)false);
            configurationSection.set(string + ".enchantments", null);
        }
    }

    private List<String> q(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : list) {
            arrayList.add(wc.eg(string));
        }
        return arrayList;
    }

    private String a(Enchantment enchantment) {
        if (enchantment == null) {
            return null;
        }
        NamespacedKey namespacedKey = Registry.ENCHANTMENT.getKey((Keyed)enchantment);
        if (namespacedKey != null) {
            return namespacedKey.getKey();
        }
        return enchantment.getKey().getKey();
    }

    private String dn(int n2) {
        return switch (n2) {
            case 0 -> dxM;
            case 2 -> dxP;
            case 3 -> dxR;
            default -> duz;
        };
    }

    private String do(int n2) {
        return switch (n2) {
            case 0 -> dxS;
            case 2 -> dxT;
            default -> dtS;
        };
    }

    private String dp(int n2) {
        return switch (n2) {
            case 0 -> dxU;
            case 1 -> dxW;
            case 3 -> dxZ;
            default -> dvi;
        };
    }

    private String dq(int n2) {
        return switch (n2) {
            case 1 -> duz;
            case 2 -> dyc;
            default -> dvk;
        };
    }

    static {
        dtG = nL.h("rBkxJpayOrymOjxFiMJLdno3Q5QwjFUh8A==", -13249484);
        dtJ = nL.h("CMMm3dScBXdErVXfpNvTkJQ=", -1074775749);
        dtK = nL.h("8YI/icQKXOT+", 1606710075);
        dtL = nL.h("AXScvki1yW3ZZAIypsD5vzb3aIDMGZJk5GoHBqoUa1IOBDN7ID/YDsnUwZDPUoshlzIUCAYbBw==", -1860023039);
        dtM = nL.h("iUSP", 950741960);
        dtN = nL.h("0w==", -1644163103);
        dtO = nL.h("PXI14Qz1AZknjB8=", 1558227814);
        dtP = nL.h("zfk=", -2118646020);
        dtQ = nL.h("rG45Rymj", -1212942283);
        dtR = nL.h("I2xCMQCs", -1104523930);
        dtS = nL.h("j2jIr1Xr", 628875065);
        dtT = nL.h("Yq3VE+vkG7gMk/XiWoX1MNxNVbLk", 320771880);
        dtU = nL.h("U/iJMRsH1h7I", -1209571170);
        dtV = nL.h("2XdN+h865hemdfN4lLBm9/q5g/F+sDcKCA==", -1543697445);
        dtW = nL.h("McnJJxp8EpDTn8s4mZAXlIbt7oKRIjc=", 771931736);
        dtX = nL.h("PGZmTAQr9vZGuk46WIFjogyqaNg=", -716078721);
        dtY = nL.h("WFVzS/C4dH5lgB4bguVbVI+/sRg=", 1438521472);
        dtZ = nL.h("ACwr1B1xduuO+A==", 1306669567);
        dua = nL.h("TDSgjGiooHZO6CacUd92AtQqVylTSDC9", -2065645661);
        dub = nL.h("qe627Nctwwn2y3B7XruLS6zOVs7Eqw==", -1380146544);
        duc = nL.h("og4Yhoes74mC6aLNFjDoRrPp9Q==", 381046766);
        dud = nL.h("BaSJpr/h8shaGrSN", 80943148);
        due = nL.h("k+T4RDk=", 87189719);
        duf = nL.h("gqD1ZmIZNTGJd4CZ5iQ=", -715704955);
        dug = nL.h("7r0qGqgt", 1367000300);
        duh = nL.h("/Rn24KE=", 202576616);
        dui = nL.h("gMJQ/g==", -1461262522);
        duj = nL.h("pRS9eBA=", -919122410);
        duk = nL.h("4zQC8Mx0aHgjNucosklz0q+h0Koa8SJLTpjzjz0dkkZhSgvqIPAyq3HEKRd6s+BkmR+zWvIR0z5DZ6HufyPkNDGInJvz6bFkIO/c76l1iQ==", 1950426441);
        dul = nL.h("704R8LYRlAauK2AfSjgVJFOr+bBltJHa", -27646949);
        dum = nL.h("EMvPpz3jMdc=", 1849954413);
        dun = nL.h("tgPLP5POmV5eKaCsu0w=", 896667961);
        duo = nL.h("LYeWAgquvmcyLA==", 284252748);
        dup = nL.h("QIyvagw1fzC6", -1203068684);
        duq = nL.h("UU7wFwSubHboe6E/hxUwnV4KSA==", -452356108);
        dur = nL.h("hfmWYjrPdtXzKtdtu5ciadEOnd+r", -639213736);
        dus = nL.h("yC50rHxud2m/aC0tXg==", -1224805449);
        dut = nL.h("u7Uc78H5gKZqLG6NzMOE", -1333645583);
        duu = nL.h("3oTK6g==", 2125733007);
        duv = nL.h("QkVPpdqKceuPDS0w", 220982718);
        duw = nL.h("HGYNnqMbtJPhl+y+1yL6UYoi2yOBOBTFcfpN9Z+wmY6SqIQInZQBzr2OJzw1t956cl3ee/Q6khL4", -38433793);
        dux = nL.h("9KKUd8taLhlAvedAafWRoastYfO3FKvFl0OHFi+ty8Qhp1LHhZCj5/CbjImLIYH4XtHB8Z8J9g==", -229465073);
        duy = nL.h("IGoRIJiWq0n/pGvy+z9a18fQ3VbRdCbYxqJoGnm5re4SZG/MhmvUrv6aboWBD5pKH38JkKLdCu6p+mQ=", -1294233766);
        duz = nL.h("LScCjT3t", 322906896);
        duA = nL.h("oBOsi5BqSKFw", 1696419097);
        duB = nL.h("3AaPYOn2hoWAd2+DHthLW7Lw5FXzZqAFucIicV8=", -883180169);
        duC = nL.h("zqlvVIzxTrQ=", -1542775496);
        duD = nL.h("vnH5JlxX", 1130564938);
        duE = nL.h("X9CAyiy08A==", -1114581932);
        duF = nL.h("gmnbJRrrL9o=", -198269686);
        duG = nL.h("/55z4BSXXZ69vbP1jnU=", -1540301872);
        duH = nL.h("599Snw0DmYTOz5Nz0w==", 7928078);
        duI = nL.h("JvYwTGDv73/2thPwkQ==", -1249838310);
        duJ = nL.h("8nHt2bYsyBSJogAE", 755769292);
        duK = nL.h("B0PJLn489KyzqQo=", 1060944677);
        duL = nL.h("TxE3BGJkq616BCw=", -195825250);
        duM = nL.h("N/1mz6m5qyB4Fw==", -58164021);
        duN = nL.h("XeMrp/Wq5898xQ==", 2006746447);
        duO = nL.h("f2shf3lQ", -346755541);
        duP = nL.h("fJopxGwGidGpYVx4Qwop8vrPvA==", -48298693);
        duQ = nL.h("cnUcgruFCmKbFbM=", -101948847);
        duR = nL.h("tXS0o+07OMCeeywF", -920408507);
        duS = nL.h("GHfVIPI6Xg==", -1624455623);
        duT = nL.h("GZ4nZsCxQWZGopi3mw==", 1292376290);
        duU = nL.h("IS+aviSRqx7/gYwovOG0KQ==", -324747251);
        duV = nL.h("4bYImtgTJ9egWfTKiGwCs5Q=", 1484019901);
        duW = nL.h("BT648IKvzHQzPK3Z", -961303937);
        duX = nL.h("vU3E7NXVISnxlJY=", 1525111588);
        duY = nL.h("N81UzmJL", -1194912869);
        duZ = nL.h("mNeWTKJ4", 767962964);
        dva = nL.h("yROWqQ==", 845129792);
        dvb = nL.h("1yIqUw==", 230163206);
        dvc = nL.h("GkcsBlM=", 1998210260);
        dvd = nL.h("JciIwErcmFbXIWakOdI=", 1618818157);
        dve = nL.h("DmpYRYP0MA==", 856809938);
        dvf = nL.h("C89oQkLQm5kI/Q==", -1602377870);
        dvg = nL.h("rLh1cE7btbZNsg==", 579865247);
        dvh = nL.h("/0hl3V7WLyjpkTY=", -814273248);
        dvi = nL.h("rd0=", -1341129226);
        dvj = nL.h("pFQRPNKHCxJPEw==", -733168555);
        dvk = nL.h("RYQM6A==", -1702410326);
        dvl = nL.h("S3PiCVHQbXoPczjZ9MI=", -1440249239);
        dvm = nL.h("v0CHBpAcFaDpP3lIG0VVzP0ciLw=", -842684168);
        dvn = nL.h("QXWd2EOWBC8omNU=", -1526880014);
        dvo = nL.h("yqVNf7/z5APZ", -1590113405);
        dvp = nL.h("d0h4r6mMWw==", -779645636);
        dvq = nL.h("rCrGc7QQakeNMg==", 1980319787);
        dvr = nL.h("R9dJHc6Cp/GrA31r", 1026089712);
        dvs = nL.h("itMJcL2NisLJnUM=", -47848273);
        dvt = nL.h("UQKGO+niwImwaAIZ", 1849223834);
        dvu = nL.h("E0JtKR3M", -1126909541);
        dvv = nL.h("G9n5KMuv/yO1gifjfl+K", 1430450763);
        dvw = nL.h("ZVhBAL71TypEafTvjlxT9NmUHw==", -1034359602);
        dvx = nL.h("j4DJfvhB7ZMtakvJevPy7GE=", -1373851330);
        dvy = nL.h("gMZvnNvy+3Ivuc/YYLo=", -547262513);
        dvz = nL.h("L7ryucOVlEfo3J+6sEY=", -619926041);
        dvA = nL.h("QZA/wEaDVI0kDBNvROmukdY3", 963243488);
        dvB = nL.h("njN98DSTEA0w4jpYA/LLrQ==", -411396595);
        dvC = nL.h("EpU1vBNa11Xqz8tKDg==", 997920907);
        dvD = nL.h("39aL1bfZyddXq/y8URYZ164JnPPlWyFm6yw=", -1569604373);
        dvE = nL.h("CcVTDPduQhCOBgrEHwAHqplTA4qvHCZRclNj+Ts=", 489487125);
        dvF = nL.h("Mgd66ds2344A", -1824129011);
        dvG = nL.h("9P6gxA==", 1829542553);
        dvH = nL.h("Qyn5MddEb/07xiI=", 1418581128);
        dvI = nL.h("gBx0bDwPANeJriyen5ae4WRV", 548680539);
        dvJ = nL.h("T/iZsrLfCtSAfkKa7N8=", 1278328570);
        dvK = nL.h("d8wHzCY5v7hV3+8n+VFANswz", 127626814);
        dvL = nL.h("F1WYHyg6PQQLXjVJCg70NOd/", 260850625);
        dvM = nL.h("E7OkQJLbsxK59wB6i8w=", -1074388368);
        dvN = nL.h("Y/qxdEHBU3ji59e4uP5D2gyJ", 2107910248);
        dvO = nL.h("08M0i+iqEXcEA7YXMuiDNH4=", 1719288742);
        dvP = nL.h("l5nNKiYhZegcSg==", -376651877);
        dvQ = nL.h("qnbWUz5g+JA=", -2139966516);
        dvR = nL.h("iQjA5uKgJlddo3vx1BZKih8=", 1409777650);
        dvS = nL.h("Ajy0oiz8NdaMi4GDodI=", -948261292);
        dvT = nL.h("IqMvtiuWaRb1IzvP", 1792100246);
        dvU = nL.h("PysnSJDAEQdx7oHRxbkbDA==", -1312611457);
        dvV = nL.h("0go2eJi186gMWoL2i9I=", -1947794281);
        dvW = nL.h("RIkE62g6XOp9Trm/3pY=", -997075302);
        dvX = nL.h("J0+DJwlxlIwdKE+WMWsmFzCAauXyYOX5wCXORDI=", -615131301);
        dvY = nL.h("c587zLvcdHcOt79FedDHUPA=", -208615451);
        dvZ = nL.h("88qHBiMzsb9kkTU=", -1592013493);
        dwa = nL.h("WKGNYlHLHVfcGYP4KZU=", -101244639);
        dwb = nL.h("F6KSQat6tavIauPkF3CwLN7kxVUBXVMHW93PrN6bBuxVqQ==", -554058050);
        dwc = nL.h("uhlbBElB7dmbYMFvytFTQ/kqZMaKbmXamS4=", 444487716);
        dwd = nL.h("GV6JNYBwAbVLVioO/78Yy8MxEi+UTOx6duY=", -1998668656);
        dwe = nL.h("RGitlRML0GXvXI2akgHCtVG0yRl6oBfW5w9K", -46342473);
        dwf = nL.h("PXLW3xYNDhPGQk+URkVlTz89wQ==", -1492102389);
        dwg = nL.h("nvTu6S3US89bV6G5qgT3S40jqw==", 374446873);
        dwh = nL.h("10ba6jDYAu1OZCA3J4nXI/rgMQ4OzOoow+zpXAOIG0I8f5WVuhdGSUg=", 57899770);
        dwi = nL.h("jHMi3w==", -529628143);
        dwj = nL.h("yNn8emEhlWoKpfkvxDZ3Sh2WU8AOURa8Tz0=", 1483257954);
        dwk = nL.h("HlKm/GFBPTpDV+dfbRmsHjuqUfHNlLUu2Yy2bgrPcvI=", -1666319830);
        dwl = nL.h("8L1JqumW/ViJ4vdo+SK9g4pun7gJyLzMChlzxykFCuk/dg==", -1244605869);
        dwm = nL.h("oOODTht4fWkVzuR/gi/MYt3HHoQTw5hD7EmD4LUGCvEV", -843190169);
        dwn = nL.h("VZ6tEbAzLAeIIEKT/NI=", -1121324418);
        dwo = nL.h("9dcQ7wu2B5TvDw==", -410596392);
        dwp = nL.h("oBv7H4FmoQIaR6uTn73xYsNy", 1752370657);
        dwq = nL.h("TgmIdmWAA2jz4Yx9b6ofAQ==", 773405671);
        dwr = nL.h("N9jUQ8rh8i8HDHY=", 917360769);
        dws = nL.h("CJkEvNYBwNGT/qk=", 40334866);
        dwt = nL.h("IJaIz4jlOcwveSL70dKV", 1086684778);
        dwu = nL.h("oeouKBl5ucEICwF41+Ki", -1425406409);
        dwv = nL.h("B+GLIKLf4CHpFokTWVgKUiQByiY=", 399526494);
        dww = nL.h("o53oLMNdSXiZwdltyl0RpqGYUiqTGx8lSTphXgI=", -911622928);
        dwx = nL.h("mW12E5lU92h3LpFYR/H4hPjHug==", -1987723031);
        dwy = nL.h("pune/g==", -767092424);
        dwz = nL.h("79cyzJ9Qy7fy/FsLNzo=", -408802762);
        dwA = nL.h("JoZnRAqof+KVym/k", -1227527746);
        dwB = nL.h("frFVsg1ePSw2iCEtQBjSssaFlA==", -1382790309);
        dwC = nL.h("VA6lnzz/G9UuleuTfbbg9Ak=", 90959510);
        dwD = nL.h("8atqJJN4mkcVPdzTcdBpIh+ZWAjlMOup/je+wg==", -637253871);
        dwE = nL.h("lla5AAM1BHnuKb1lcfHouU8xDXHx+MAW0VXrR76gPOfJ88NP", 1474449257);
        dwF = nL.h("2uhDGrdau6YsE/cHksCZjlKq", -1373693955);
        dwG = nL.h("H9+iXQNuVs+3ZuKcpfo2/9zB8IVb", 453708754);
        dwH = nL.h("xiXterFz9XpuBlae", 136514355);
        dwI = nL.h("YlKy8MAZ5o/Ivlxq", -479889371);
        dwJ = nL.h("kHE4vuuxbtyhXui/szI=", -467705640);
        dwK = nL.h("OrxP5iVCLs6oXNA5", -1513926894);
        dwL = nL.h("tnO7HRQs5cWbDJueMdU=", 1915944516);
        dwM = nL.h("0idkmHsw2s2+eqsH1ng=", 1622576550);
        dwN = nL.h("lmsapMfUeJ3u9YLpFWg=", -1216953501);
        dwO = nL.h("d2Iv/6imWAsVhoQrI/m73Tfw92sRacCI9ss=", -419862619);
        dwP = nL.h("foW0FwqzBaqdigO3APq+hj4ESA6425biaEU=", -597770600);
        dwQ = nL.h("EEMpapjsFfZ15HinjAuKolvLvQv++QbMzKpgdw==", -835269961);
        dwR = nL.h("elgRNVbKLEu8EWtNVLywhG3eIqQipG3+oJs=", 1642661727);
        dwS = nL.h("qeHKEITwdVksTXXS4awVuwVZ0zEFAmX0VBejig==", 61167030);
        dwT = nL.h("ucpdyzv7li0bwSI1CiY2WewvCjoJBwViRUklmg==", 1263021422);
        dwU = nL.h("MVJXwmhobaGhiN5xHOfhs5ho5Ywbup4FcjeVww==", -446829349);
        dwV = nL.h("G6KLSZvgwNRXYPlRwxM5Pol7V61odtW719koYg==", -760232713);
        dwW = nL.h("Rl4SH0jvGVTsdrmvi/PPXi/NYD8tqphaUd0z", 1455722724);
        dwX = nL.h("GriRkB1pOjVutTiCUgtYhgPg", -1693526058);
        dwY = nL.h("wklexTYvSccCf5qxuge4Aq102g==", 1776647145);
        dwZ = nL.h("tKdgpP/ETQl6Rnc2Bu6UpjBz4bY=", -2002780431);
        dxa = nL.h("GtG8", 1300334145);
        dxb = nL.h("UtREbhh9S31DFzjGN0gfDtKQWFo=", -1718577696);
        dxc = nL.h("POxSLrzCdw==", 1421665485);
        dxd = nL.h("h9ibG9iqEGI=", 659884398);
        dxe = nL.h("HpmJ8a/ZeROk", -11660643);
        dxf = nL.h("IyeFG4ECNEw=", -1722671931);
        dxg = nL.h("6E7sUO7IUYdBvdxHfyXr", -862050141);
        dxh = nL.h("uz9jiAeqxhFUOwuoikcoL/BxhEamnEDeLCY=", 65820156);
        dxi = nL.h("jvaX94wxOX+Y7BkpPWOqKYFGGy9Pl6THZvrnlpkP+J8=", -2141890109);
        dxj = nL.h("ovSQ4qzcCI6CiNPl6ZowXYH87DkQaw==", 1991716856);
        dxk = nL.h("QNMnf9tkzc4pm6iESE0x/TgnnAhy+8t/", -1183188063);
        dxl = nL.h("2S5vAFCCZefgI6s+", -1873812520);
        dxm = nL.h("pic8Em09i+Cf", -104596149);
        dxn = nL.h("6hBI+qM=", -1176285374);
        dxo = nL.h("TiyBmbqybQ==", 2061763175);
        dxp = nL.h("DPd6WV5p8cI=", -502406602);
        dxq = nL.h("33870qA3", 1712652658);
        dxr = nL.h("KLivzQ==", 1295296335);
        dxs = nL.h("gkQsBGxOCV54A2vf", -949532399);
        dxt = nL.h("yYq1FOe/qhCY", 2034504799);
        dxu = nL.h("W2kPMUNsSTXY", 792591972);
        dxv = nL.h("aWewInn89zynOrc=", -228609938);
        dxw = nL.h("KBcbHjgYojUZIA==", -732904751);
        dxx = nL.h("ycBs4knP54tpQQ==", -1424345661);
        dxy = nL.h("5F0/k0w=", -811303899);
        dxz = nL.h("uDRzisU=", 376955369);
        dxA = nL.h("kM7dcWh/Y3w=", -1650259913);
        dxB = nL.h("O12GjP1W5Naklg==", 2012496149);
        dxC = nL.h("ceTBeOGWvOXq", -643423254);
        dxD = nL.h("m0KKhnFi0ouyass=", -307124706);
        dxE = nL.h("9VL4pS5Xtx1bqg==", -32155660);
        dxF = nL.h("pWlCXz+0F510", -1436503581);
        dxG = nL.h("E0oAJzyCVsh2Ombm", 1037248313);
        dxH = nL.h("7wRHYMoJAFIdBg==", -2066256922);
        dxI = nL.h("xuKnYLw0jKw=", -459246656);
        dxJ = nL.h("rf1Mo0Xnzg==", 125840569);
        dxK = nL.h("sYNMGw==", -2095340371);
        dxL = nL.h("xQ==", -1068729238);
        dxM = nL.h("dyBVUR4=", -1566172355);
        dxN = nL.h("kg==", -450296012);
        dxO = nL.h("vw==", -1375091909);
        dxP = nL.h("4R5YuJt/cGg=", 953027905);
        dxQ = nL.h("CQ==", 2087255360);
        dxR = nL.h("Cm8pvFLIMiI=", -1227990419);
        dxS = nL.h("5eGp", 1529368808);
        dxT = nL.h("4HZlRg==", 779508521);
        dxU = nL.h("r1o=", 1574299593);
        dxV = nL.h("HC2C", 1355620085);
        dxW = nL.h("I1o=", -2012500457);
        dxX = nL.h("V7Tc", 1204587638);
        dxY = nL.h("zusl", 358365165);
        dxZ = nL.h("/RA7", -2017542575);
        dya = nL.h("IxHuAg==", 1189885146);
        dyb = nL.h("QcBi", -673004775);
        dyc = nL.h("ThhAlg==", 703299377);
        dyd = nL.h("WPpLNsIJnRET7WxmjNasdMy9SSgR4O0UFg==", -777489122);
        dye = nL.h("Nfg/KH/nA66bsfqEoW4FekSpKrVkAvU=", 829421398);
        dyf = nL.h("Ewcf5cftT2VpLtL+axAyrh67l1NEXA==", 321078382);
        dyg = nL.h("dtNaq7XLfs6uDAv10JgZBhC4rCk=", 1402924599);
        dyh = nL.h("sb1dXe71SloUFCL1kGQJlaoGeOM=", 1994173568);
        dyi = nL.h("iWtXxRtxUKXrRynWNTQVLe1BQw==", 1281114664);
        dyj = nL.h("NAZIZznucgkftooJ/rB/pMqlkA==", 171269706);
        dyk = nL.h("k7/HXORz8g9bpidgh9Dt", -511088384);
        dyl = nL.h("RrOpHwjIoAXkQwGr6IDfZ6TYjNKarO0QiXGm8g==", 1601543160);
        dym = nL.h("ThWOsiNWegCMpz6TNv6e0RxhThdtE2ccD8s7Y7I=", -688049003);
        dyn = nL.h("SwmBwQ9+5TnPXP21kM/i6w/vdhCAEJ/ykqJFTwYgnXCLLZ8=", 1212672860);
        dyo = nL.h("Kl1k01+fogep9rnBTFT7ZPZzRmvpvhqxRDemrX3Wq22KfnPYmXo=", -1734444154);
        dyp = nL.h("lDrk4RGjPZeuYU7dwwvewPutAusBDIJnTHm6MY8B3xq9luY5GUvC", 2077160817);
        dyq = nL.h("Dbn51ISwxJqP0yB3OJJy1kip8K4zsBZRTaLO7vkm803ofqaSA20=", -1321269035);
        dyr = nL.h("xpQayRatHBZ0ZWANyhMKLQVpCtA=", 288175900);
        dys = nL.h("dL5RFzYORc4SktQBZg==", -270672388);
        dyt = nL.h("64SmEf67+Jhms2g=", 185671692);
        dyu = nL.h("fQ0yEuwxDT4v2+A=", -1669742067);
        dyv = nL.h("kbKw9pbjok+F/2RY", -107951007);
        dyw = nL.h("Oj3Mq/pRA8gD9BL3JSzlrUodyhKV", 1572710224);
        dyx = nL.h("e15otcSYv4CNUdBJKp8=", 798128178);
        dyy = nL.h("NpZUEq9xXiKG37ta477mwpY=", -864885240);
        dyz = nL.h("593q2Sko4wW/t9gB8nq8SSo=", -1486705765);
        dyA = nL.h("AtxgZxICHhDx/vvZGP5VZoxn", -1995927780);
        dyB = nL.h("pVVTUJU3Fi35xLpzfaYyevE=", -282496816);
        dyC = nL.h("/mFXSKlNjTOYsckUMVGMeFL9R79o", 1284743171);
        dyD = nL.h("XBsyp8rmKqEdi3k7oWbRbiGln3j6nJhzLPz4", 552020631);
        dyE = nL.h("3cePxxTTy96m2SU8kwCSTuiY", -1253751562);
        dyF = nL.h("LisP7gwRxVYuj7mkl8mOKS4lwVk=", -921146591);
        dyG = nL.h("XEw226N1QuFUhlEbRqid0jhEAZnb5u6nWg==", 1607540522);
        dyH = nL.h("Kymtb5VTVs0V+QsTAuv4z5mkZj/Ly+E5E10OwZI=", -709611486);
        dyI = nL.h("1/4/nVEkw0sITPI8BDpSVRrdk23jRK/JJ3Il", 1140892884);
        dyJ = nL.h("JrIjK32k0GUZKIErGBuvK07IutJ1fSA1", -1578493291);
        dyK = nL.h("Ne1+xhJWd2pZOUU0gNwVYWUJIKP8+7pY", 122440181);
        dyL = nL.h("Xh7VwtehFF9FIHgSvuQ92aPZtzZ1L2bwNTHdmw==", 581815940);
        dyM = nL.h("jO4YuoHf0E0IDB50zbffqllETBbiSWr+2KM=", 53502642);
        dyN = nL.h("Q7PhdtYPtuA32z4ArI6/oKpa3fc9OUk=", -1342740193);
        dyO = nL.h("TiMN4dvDeuJk/DG8yoi11iF8fkPugg==", -630506925);
        dyP = nL.h("CIoung==", -2077513289);
        dyQ = nL.h("1QDIWq8tdnazLcvw+rV4+hiJLkB9", 31640765);
        dyR = nL.h("c7AcABAK7pkWakjBgXjMmYoBPM7/Dd051QnUFOSAj4XYjfcr", -1860479890);
        dyS = nL.h("L0HgGzO0lXlLZZFb5WFuq1Dwtj88q9Ki5jF7vcunFqSPteLpMyLX", 1706402085);
        dyT = nL.h("TsslngcivkCJ7R8v", 1439510375);
        dyU = nL.h("1wDsHfRRACvYz1++5YGR1g==", 1552324825);
        dyV = nL.h("t0bFskQQvQqHk6MQRKtEn0QFrcfjcA==", -1637354164);
        dyW = nL.h("z43UwYYWiN/zY9DQpFR9", 1880013606);
        dyX = nL.h("kzpUgPK8rdy69g0pUA==", 1596876813);
        dyY = nL.h("dYNZS3xq7FwRStCwOg0A2/D0qiwrDA==", 1184756087);
        dyZ = nL.h("T1N86nJN6ZV02pIO4+PAi+X32A==", -1839815795);
        dza = nL.h("WDliuFTRhPvpzLZTbndiVLE=", -1907767141);
        dzb = nL.h("28NSsuxdxRBfM67LL+eCZd0HORCV", 938257589);
        dzc = nL.h("p5bv5IWOIhk1lxwFHttYVLs2RQ==", 460694254);
        dzd = nL.h("FeHdoJynYTdFf3jeTP3UAGiBpQ==", -459743166);
        dze = nL.h("7kFLO24kTT+Fvo7ZJGXAlIy66b41SylE6Uu7Y9WTcp3rwQ==", -1474060058);
        dzf = nL.h("FxJaFPGVxWQlks9Q8ai9jL4fSfgOcQ==", -1396679064);
        dzg = nL.h("it2NQCW53lus6zCLLT9xfQ==", 812762345);
        dzh = nL.h("tXs+p8w3pDHyrEbQFluS6ebflbvurUY=", 258101585);
        dzi = nL.h("aF0BHWa4wT01Y3Z2jVpqgqKv6GC86qk=", 1688334897);
        dzj = nL.h("hAx2D4mPQ84GnuUwHCI2fortW6R16eo=", -1064735334);
        dzk = nL.h("ZvuaRYQ0Px0/B3SGyb3RTjQaj5bb8UY=", 1743264923);
        dzl = nL.h("9/0kAJmAacn5qgRTc6FM6Ml5mQ==", 716454631);
        dzm = nL.h("uGcu3Bs513extAcaxtqCwmLpsYexnZV4rwqk2pSeSCoGVCe9GVJy", -261134333);
        dzn = nL.h("2chCDxgK7aqqE9oXIVU7iGbG4cFbvNDpQaoYzvq1vA==", -1436292367);
        dzo = nL.h("qpssqQy2xPZ2BGvfODrpG06d9FnNN7MMeBgdaaYztQ==", 1951749422);
        dzp = nL.h("Qp7v30zxicdoe+UYErNslhQKV3Qk44iXOjTG+byOfUU=", -544329426);
        dzq = nL.h("R+BaMqd4oaVyeXVMp1gW9BmnorFcJvqE", 198739771);
        dzr = nL.h("j3NFd6W/3MXcRXLfzvkUtMrrOwBSbrQG", 1145620855);
        dzs = nL.h("OBmzO96hsEmAvzZ62tNqoEyLqi7ToyJarjpKhXB1VwT2JcT2j46BXsfhOMKBTw==", -1283283578);
        dzt = nL.h("/IS61Hntf+PRNzL8", 553932805);
        dzu = nL.h("5uZ2IvYNdZULRQtFzCwkeA==", -1967320945);
        dzv = nL.h("OVlTMUSOCAnycac44HYK", 702740172);
        dzw = nL.h("DdqXG9VFhEkKmQZISZEE/ljc6IuW/zVtqEjhSmHbjQ==", 73183662);
        dzx = nL.h("CHuOp9kpHKgsi4gEW5cvlyhwVx9eFpc+eOtWFC14aHoqWjmo1A==", 650917647);
        dzy = nL.h("N+nSzaSsPsqhfCZMcG8E/kbG0nMVd8eq/GNV2OoFjY70jqUdoENd", 1403472497);
        dzz = nL.h("+Oo2b1Y2356roGa1kKGX0K2/VZUFK9Ldm7BtfiUO42W6N6Y3e+g=", 1206577733);
        dzA = nL.h("zd6P7lCCV+mhgGKNJUHMJ8gUSg==", 796376881);
        dzB = nL.h("KQpqHX91SnvZKigy7sRO", 191205862);
        dzC = nL.h("kbq+jOkYNTCSqqqhWoy+", 1703147325);
        dzD = nL.h("Z/tOIBm5lsqEn9wPDIG4xES7yQyB0iM=", -134146864);
        dzE = nL.h("mL5K39dePui+X+wMueNlmUDHeLGH", 2117900007);
        dzF = nL.h("kHCpnUS6702IUXVdfZLctg==", -1018120986);
        dzG = nL.h("VD1m2HrWGoMpKboZ6cuGoA==", -671590719);
        dzH = nL.h("0+ji0+tYm2iVv5p0Yo+MqceuoBc=", -1560952537);
        dzI = nL.h("sJ6cDVk3P9dbcygQJZGXYwlJZFY=", 0x33F8883);
        dzJ = nL.h("jWIGzVRJjVtvwRTNgKHpcMGKDdKSokzSEw==", -865741886);
        dzK = nL.h("XF14wUx+kBv8w/OO7Gk42sRg36JuI7EeLlVYB3mHtGufDA==", -407209625);
        dzL = nL.h("fDejfRRufXx2XNjKJYPy/yq4CLt536z5", -1980303977);
        dzM = nL.h("NaAqzPoOAo4lW+9l", 1759972333);
        dzN = nL.h("rAA5kPDHwHhgQ3xclYDR0w==", 1963981166);
        dzO = nL.h("QmxuyUamZfcbxtX2V0Aj", -1440323811);
        dzP = nL.h("DehQuvcREXRg6OF5su+6LTkj+3TUZGAUHca8+VjMu8xT", 462448657);
        dzQ = nL.h("quZ+Z4l9ezy1+H7RxLRbiTnVyZjs8eO/GbW/vAjKrNNc0AMneKsZJTY=", 1988180270);
        dzR = nL.h("a3r2QUzAt8Tta9CYdnu9YdiBxg==", -1296409374);
        dzS = nL.h("II5znAQ1Ut6agTP5zqsY", -1358670692);
        dzT = nL.h("ClzW9zzQuQN033kwQZMHSg==", -842169514);
        dzU = nL.h("6PgAZsISGDTD2hDD9fZlJ+o+VontQDc=", 100947244);
        dzV = nL.h("AZr/cUFwBNuqRf7b6hy33fuNa5qfBgYQSnw=", 379263428);
        dzW = nL.h("jNykgNuEcf7GNL03nCj2tgZVA5tUry13", -211252224);
        dzX = nL.h("5X8rYdAdvRAxNLfMoBk3RB0=", 676372994);
        dzY = nL.h("Ws3zXCNz317yVGNYPRcWKLc=", 1078686947);
        dzZ = nL.h("mVswjKs6ic7/6iwHTA6fPYV3/A==", 811357728);
        dAa = nL.h("nF/SQg/89FwbCGEjtFNwmWg=", 1161537392);
        dAb = nL.h("PAA6kw2BQA2A3Fs3Va28XvovDQ==", 1137527266);
        dAc = nL.h("bTzy9m9g+5PALUBxltgAgHOfUw==", 824209990);
        dAd = nL.h("cVT87sPB3+feLrGGHl5PLg+RDw==", -664186505);
        dAe = nL.h("QKPCrVyeIpiQAG8YlxOlvwS/qVh7Pntu9K2ZoFsFqQ==", -943371917);
        dAf = nL.h("iQ+jp3p+odQwJlMGr+uxCeOpdeJHccxh5pMGNR3iwQ==", 1043390396);
        dAg = nL.h("u7n3riTvsb07fNv9v5FqBPCe3LSIwcpIr55hCN7GZhiQ", -1955950392);
        dAh = nL.h("AtKaMHDZ/O4xcrV0LYxpA/2g38PGGIA0JqlbQGt1YA==", 2068781087);
        dAi = nL.h("tJT2qm4a7M8qfR7DQCYsKSByKN9PEZiqg62mnhUQoS/K", 1711902751);
        dAj = nL.h("fNhpHQtpE+Rv/xTCN9HBKEJfOyfiBEl2BeVsE5/ADxDj", -298292157);
        dAk = nL.h("gEHeySlJbhmURtZNFIPbi/8es8MirWByq0eLGTG/vkEh", -1025239216);
        dAl = nL.h("ANw0blt5k3PolyueAIh1BR4U1BDPj9LYr+JtSDgs2lPa", -1853900418);
        dAm = nL.h("ph6G6T52Z3OcBRiPA0OvH+KUJMoMyUWljuEs0uKKHTg=", 1914526158);
        dAn = nL.h("e1Glms7Whn+by7+zoR1qumEYalYt/kc=", 632111943);
        dAo = nL.h("w4En+JS9JnQu3KfDI6kM+RBPd+ZAzU9G", -2098201688);
        dAp = nL.h("hznc8Iuefpc6HPWkWBTQfmJSTibarLbpwQ==", -2031263184);
        dAq = nL.h("zmVWJEhE67XhI9A=", -1592815857);
        dAr = nL.h("PvDnartoz7qHEFT0fPPG", 1507453370);
        dAs = nL.h("tfFOc2dXK7qqAWmCrzI=", 20097762);
        dAt = nL.h("Hydj0cZOfO9eJ9SRR+w7LcrMxcY24gSa", -1413864796);
        dAu = nL.h("Kb69JiYmCdNNvYc=", 1908293848);
        dAv = nL.h("VTtn3a3Pis857X5t9TXvcA==", -128668376);
        dAw = nL.h("NXjfKFENur4NQy7a", -44585326);
        dAx = nL.h("PKF18c18t6Xt6bjBxw==", -490035176);
        dAy = nL.h("2ZiX/kQyPZFud3uY", 37621587);
        dAz = nL.h("A8CYtSIBdiz321elq8Kw", -1028622109);
        dAA = nL.h("LklDY+GczmpJPhkt9XMIjG5TGA==", 64950337);
        dAB = nL.h("xiMWkT8MaFBl5LjcRhMXUaZHpw==", -434430665);
        dAC = nL.h("wRFv3ySidyAU//mYtC4xovJ0mG3J5HqXiAi7Ptml", -1589534891);
        dAD = nL.h("LbClPNAF2Y0DbVwLqY8JXJevsVWUJOVx5S9hMrQm/ZETb5wF", 448062801);
        dAE = nL.h("bD7kzkvN0JDidOYk8e/Sb6N5pQc0DsPZXgmcaBEC", -1889920745);
        dAF = nL.h("DA+ERn3QHXwyJK+0Jv1iIJGLvdtokdFALmo=", -234945278);
        dAG = nL.h("9bdP5B+9qwj5YdJzCrTXLYQA5/NSBvVS7N4ZMw==", -355094504);
        dAH = nL.h("w4NcCI9SQOEBb4AmGyOmcrpWhQbZFK4=", -1861325689);
        dAI = nL.h("hBTkf7IMfoqcMppCcsb6ScHwNReDag==", 557124142);
        dAJ = nL.h("IzWXvItnU6beZ0gMpALckYRKFhoXuw==", 1556233301);
        dAK = nL.h("zeoO2astEjr3DDwFPkz1/Q==", 1591885523);
        dAL = nL.h("MULiqMS6W3XYuyEbsTtbbDp05Q==", -1929710399);
        dAM = nL.h("hZZsYKvNogd7iic=", -127686203);
        dtF = Pattern.compile(dAM);
    }
}

