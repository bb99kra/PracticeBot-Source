/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.economy.Economy
 *  org.bukkit.Bukkit
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.RegisteredServiceProvider
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.practicebot.x.eS;
import com.sheldera.practicebot.x.eT;
import com.sheldera.practicebot.x.eU;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;

final class eR {
    private final fw Pc;
    private SchedulerTask Pd;
    private static final /* synthetic */ String Pe;
    private static final /* synthetic */ String Pf;
    private static final /* synthetic */ String Pg;
    private static final /* synthetic */ String Ph;
    private static final /* synthetic */ String Pi;
    private static final /* synthetic */ String Pj;
    private static final /* synthetic */ String Pk;
    private static final /* synthetic */ String Pl;
    private static final /* synthetic */ String Pm;
    private static final /* synthetic */ String Pn;
    private static final /* synthetic */ String Po;
    private static final /* synthetic */ String Pp;
    private static final /* synthetic */ String Pq;
    private static final /* synthetic */ String Pr;
    private static final /* synthetic */ String Ps;
    private static final /* synthetic */ String Pt;
    private static final /* synthetic */ String Pu;
    private static final /* synthetic */ String Pv;
    private static final /* synthetic */ String Pw;
    private static final /* synthetic */ String Px;
    private static final /* synthetic */ String Py;
    private static final /* synthetic */ String Pz;
    private static final /* synthetic */ String PA;
    private static final /* synthetic */ String PB;
    private static final /* synthetic */ String PC;
    private static final /* synthetic */ String PD;
    private static final /* synthetic */ String PE;
    private static final /* synthetic */ String PF;
    private static final /* synthetic */ String PG;
    private static final /* synthetic */ String PH;
    private static final /* synthetic */ String PI;
    private static final /* synthetic */ String PJ;
    private static final /* synthetic */ String PK;
    private static final /* synthetic */ String PL;
    private static final /* synthetic */ String PM;
    private static final /* synthetic */ String PN;
    private static final /* synthetic */ String PO;
    private static final /* synthetic */ String PP;

    eR(fw fw2) {
        this.Pc = fw2;
    }

    void fQ() {
        if (this.Pd != null) {
            this.Pd.cancel();
            this.Pd = null;
        }
    }

    void fR() {
        this.Pd = NexusCoreAPI.in().a(() -> {
            eU eU2 = this.gs();
            if (eU2.gx() > 0) {
                this.Pc.getLogger().warning(PL + eU2.gx() + PM);
            } else if (eU2.gz() > 0) {
                this.Pc.getLogger().info(PN + eU2.gz() + PO);
            } else {
                this.Pc.getLogger().info(PP);
            }
        }, 40L);
    }

    eU gs() {
        File file;
        ArrayList<eS> arrayList = new ArrayList<eS>();
        String string = this.gt();
        arrayList.add(new eS(eT.PASS, Pe, string + Pf + Bukkit.getVersion()));
        arrayList.add(new eS(eT.PASS, Pg, SpigotUtil.oF() ? Ph : Pi));
        arrayList.add(new eS(eT.PASS, Pj, Pk));
        File file2 = this.Pc.getDataFolder();
        File file3 = file = file2.exists() ? file2 : file2.getParentFile();
        if (file == null || !file.canWrite()) {
            arrayList.add(new eS(eT.FAIL, Pl, Pm));
        } else {
            arrayList.add(new eS(eT.PASS, Pl, Pn));
        }
        this.a(arrayList, Po, false, Pp);
        this.a(arrayList, Pq, false, Pr);
        this.a(arrayList, Ps, false, Pt);
        this.a(arrayList, new String[]{Pu}, Pu, false);
        this.a(arrayList, new String[]{Pv}, Pv, false);
        this.a(arrayList, new String[]{Pw}, Pw, false);
        Plugin plugin = Bukkit.getPluginManager().getPlugin(Px);
        RegisteredServiceProvider registeredServiceProvider = null;
        try {
            registeredServiceProvider = Bukkit.getServicesManager().getRegistration(Economy.class);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (plugin == null) {
            arrayList.add(new eS(eT.WARN, Py, Pz));
        } else if (registeredServiceProvider == null || registeredServiceProvider.getProvider() == null) {
            arrayList.add(new eS(eT.WARN, Py, PA));
        } else {
            arrayList.add(new eS(eT.PASS, Py, PB + ((Economy)registeredServiceProvider.getProvider()).getName()));
        }
        if (Bukkit.getWorlds().isEmpty()) {
            arrayList.add(new eS(eT.FAIL, PC, PD));
        } else {
            arrayList.add(new eS(eT.PASS, PC, Bukkit.getWorlds().size() + PE));
        }
        return new eU(arrayList);
    }

    private void a(List<eS> list, String[] stringArray, String string, boolean bl2) {
        for (String string2 : stringArray) {
            Plugin plugin = Bukkit.getPluginManager().getPlugin(string2);
            if (plugin == null || !plugin.isEnabled()) continue;
            list.add(new eS(eT.PASS, string, plugin.getDescription().getVersion() + PF));
            return;
        }
        list.add(new eS(bl2 ? eT.FAIL : eT.INFO, string, PG));
    }

    private void a(List<eS> list, String string, boolean bl2, String string2) {
        Plugin plugin = Bukkit.getPluginManager().getPlugin(string);
        if (plugin == null || !plugin.isEnabled()) {
            list.add(new eS(bl2 ? eT.FAIL : eT.INFO, string, string2));
        } else {
            list.add(new eS(eT.PASS, string, plugin.getDescription().getVersion() + PF));
        }
    }

    private String gt() {
        String string = Bukkit.getName();
        if (PH.equalsIgnoreCase(string) || string.toLowerCase(Locale.ROOT).contains(PI)) {
            return PH;
        }
        return SpigotUtil.oF() ? PJ : PK;
    }

    static {
        Pe = nL.h("xnATfyOGJ2E=", -1838515083);
        Pf = nL.h("Ndz3", 790040186);
        Pg = nL.h("HQMkcdSGhTEwAzeyzZO3Lw==", -1227386511);
        Ph = nL.h("aA2q8jEYt0xm2/ZdwBC3PAU9UicsLJRLBhyYLY2M3Kk=", -1201493216);
        Pi = nL.h("MIjOGnLHeRMryLDFMGmcl0y0gamGlIYFbPQ=", 1102764203);
        Pj = nL.h("kbZdmKHQaesOYg==", 951647748);
        Pk = nL.h("Cb9iIb4G+42C4kFEMzxSEiI4NLnrB0/uIyc+9dI3bXIzeQ==", 297317788);
        Pl = nL.h("AdWkjkLO8g==", 1345401483);
        Pm = nL.h("ke7sHp7ONq7WOZ8W+qE0douZW+1y3cdx5axZmuxfQEAbj7LNQ/aem3yS", 2141671313);
        Pn = nL.h("nd9XSzbxeWduAF8lZoNd05HfWRuxqytM9dwXnUQtTrO0vVRBOgIM", -479422202);
        Po = nL.h("gQn3lmIkl2A/SdA=", -1002507701);
        Pp = nL.h("fwY8A5MDVjJCy+AZtBZObR3667asHjVWPTkbF9tCjFiNDa7hZQ9O8ioVIddljIISmWVedAmLyEpg9pPTFQ==", 1693115927);
        Pq = nL.h("fKaCz0lN3N1gG8DbjJU=", 834992834);
        Pr = nL.h("fs8aafoG8rM4uqUr2w7ajq97CdIrOrjAeIOi1NY=", 218019910);
        Ps = nL.h("3Xh4DZPOYecx5CU=", -1272828834);
        Pt = nL.h("jflqHF5Luul2U7WbTdE4B3443Ksv98XYFC1ac72rAL/KgdxD5zmepw==", 2025418371);
        Pu = nL.h("DQScu0VGnSf2Qw==", -247126040);
        Pv = nL.h("pcoimrWQ", 350753407);
        Pw = nL.h("GKU6hw==", -436651203);
        Px = nL.h("BdA2vgY=", -2089393736);
        Py = nL.h("Dw9X933XqQ==", 1892207853);
        Pz = nL.h("+/phxC7Gu4YJ76cjwb0KYSpxcev+moDg6Gum3MtpG7II3p0/u48dF8ZaQF8zQBTeVGL4x+MhM9E=", 1033543120);
        PA = nL.h("Ce+x6aEa9aRS0NLhO8Ttx3ffsfl/jxIXRlS60U7DSDYnoMq+Vg66kP46F19urfcIo40YKPYoRQ==", -359052880);
        PB = nL.h("BKzJVeQUMvWZx6HdGedFvA==", 1098337790);
        PC = nL.h("ZpnkfIw6", -1660686825);
        PD = nL.h("/pgdHKDqtby82/MBn6Efj9WGmrh4tTedKrLjo+A=", 328837368);
        PE = nL.h("RYH+noydFiGJOOLsUsLYDXAti/DIt6ma", 19082529);
        PF = nL.h("ckZ9PeoBSIFEVg==", -104517333);
        PG = nL.h("qZhEJ8tcOB3fneoOkgLID8Z8pNHN6TM5elYZKrpo2D2s6O3J+9ad0bAq4g==", 1115715737);
        PH = nL.h("9Qwh05bI", -1806223430);
        PI = nL.h("HbC+ZD9D", 1224022430);
        PJ = nL.h("cdvN5AU=", -599436090);
        PK = nL.h("PEIIUFE=", 155501578);
        PL = nL.h("uleWvJ7BCa8sJhZcaq04U+Co398vo5PU4CGi", 887571567);
        PM = nL.h("SNH4C2FoAkeeTRpLF4Rh4YQDYCNYKrfksjgj5wgRGYDyNqezJ9IqtHQ=", 1656418381);
        PN = nL.h("WFjtY1PPvrhr8qN9mOqsa5dIr+yUiTsYEgmz5XbxUlr7", -1496348560);
        PO = nL.h("KUr1unMJ5OTZlddhr/eh6CTQH1ol", -857318458);
        PP = nL.h("iVXk3IpmbVHZU9Zhzfcfx67iHpSkzIklOC+tdJXEZnlRriM0cXXOeg==", 1058135943);
    }
}

