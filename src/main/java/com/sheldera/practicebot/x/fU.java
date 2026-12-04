/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.fX;
import com.sheldera.practicebot.x.fZ;
import com.sheldera.practicebot.x.gb;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.UUID;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class fU {
    private final gb aPs;
    private final Plugin aPt;
    private static final /* synthetic */ String aPu;
    private static final /* synthetic */ String aPv;
    private static final /* synthetic */ String aPw;
    private static final /* synthetic */ String aPx;
    private static final /* synthetic */ String aPy;
    private static final /* synthetic */ String aPz;
    private static final /* synthetic */ String aPA;
    private static final /* synthetic */ String aPB;
    private static final /* synthetic */ String aPC;
    private static final /* synthetic */ String aPD;
    private static final /* synthetic */ String aPE;
    private static final /* synthetic */ String aPF;
    private static final /* synthetic */ String aPG;
    private static final /* synthetic */ String aPH;
    private static final /* synthetic */ String aPI;
    private static final /* synthetic */ String aPJ;
    private static final /* synthetic */ String aPK;
    private static final /* synthetic */ String aPL;
    private static final /* synthetic */ String aPM;
    private static final /* synthetic */ String aPN;
    private static final /* synthetic */ String aPO;
    private static final /* synthetic */ String aPP;
    private static final /* synthetic */ String aPQ;
    private static final /* synthetic */ String aPR;
    private static final /* synthetic */ String aPS;

    public fU(JavaPlugin javaPlugin, int n2) {
        this.aPt = javaPlugin;
        File file = new File(javaPlugin.getDataFolder().getParentFile(), aPu);
        File file2 = new File(file, aPv);
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file2);
        if (!yamlConfiguration.isSet(aPw)) {
            yamlConfiguration.addDefault(aPx, (Object)true);
            yamlConfiguration.addDefault(aPw, (Object)UUID.randomUUID().toString());
            yamlConfiguration.addDefault(aPy, (Object)false);
            yamlConfiguration.addDefault(aPz, (Object)false);
            yamlConfiguration.addDefault(aPA, (Object)false);
            yamlConfiguration.options().header(aPB).copyDefaults(true);
            try {
                yamlConfiguration.save(file2);
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        boolean bl2 = yamlConfiguration.getBoolean(aPx, true);
        String string2 = yamlConfiguration.getString(aPw);
        boolean bl3 = yamlConfiguration.getBoolean(aPy, false);
        boolean bl4 = yamlConfiguration.getBoolean(aPz, false);
        boolean bl5 = yamlConfiguration.getBoolean(aPA, false);
        this.aPs = new gb(aPC, string2, n2, bl2, this::a, this::b, NexusCoreAPI.in()::i, () -> ((JavaPlugin)javaPlugin).isEnabled(), (string, throwable) -> this.aPt.getLogger().log(Level.WARNING, (String)string, (Throwable)throwable), string -> this.aPt.getLogger().log(Level.INFO, (String)string), bl3, bl4, bl5);
    }

    public void a(fX fX2) {
        this.aPs.a(fX2);
    }

    private void a(fZ fZ2) {
        fZ2.g(aPD, this.getPlayerAmount());
        fZ2.g(aPE, Bukkit.getOnlineMode() ? 1 : 0);
        fZ2.s(aPF, Bukkit.getVersion());
        fZ2.s(aPG, Bukkit.getName());
        fZ2.s(aPH, System.getProperty(aPI));
        fZ2.s(aPJ, System.getProperty(aPK));
        fZ2.s(aPL, System.getProperty(aPM));
        fZ2.s(aPN, System.getProperty(aPO));
        fZ2.g(aPP, Runtime.getRuntime().availableProcessors());
    }

    private void b(fZ fZ2) {
        fZ2.s(aPQ, this.aPt.getDescription().getVersion());
    }

    private int getPlayerAmount() {
        try {
            Method method = Class.forName(aPR).getMethod(aPS, new Class[0]);
            return method.getReturnType().equals(Collection.class) ? ((Collection)method.invoke((Object)Bukkit.getServer(), new Object[0])).size() : ((Player[])method.invoke((Object)Bukkit.getServer(), new Object[0])).length;
        }
        catch (Exception exception) {
            return Bukkit.getOnlinePlayers().size();
        }
    }

    static {
        aPu = nL.h("1LCfaqDO", 1032424900);
        aPv = nL.h("CMzaqxC4IT2diw==", 109847743);
        aPw = nL.h("MxvHFBPVwry23A==", -1339796557);
        aPx = nL.h("Ell50jJdrw==", -1537760849);
        aPy = nL.h("IwRQb/5NNYcd8CYDIDcWJuQ=", -1109078079);
        aPz = nL.h("lZow/3Q497Cb/nk=", 238157563);
        aPA = nL.h("QYaD2+8pTjMshYoY+aXMSWgi/jjM", -309402222);
        aPB = nL.h("rfvREiE/m2/pjCRR8B0cLmcrCivBGny0R8P9XTbSEIRLYhMdRx5pXsN07a9Iohj9DNouKw1EBN/xG5DTxHCqEURWd5pNUdzzFu6NgN0t/l4vlc7Z6cHjaH/yHeKhyDfrFPUScnYHOw2h2O3e5QENvD0a1uwli+RHnkrsUSOHMkKxy8c+b66Af20yF1C6n2fIN5wM/LIsD4Kg6NFOvLKpxRAw79rIgGm2UZHNechQ4/ySKeT3a3/fR2OyNfCI5VlSvLMIwzPDfCJLKqcLR1N5306cbYrxwSZFO3L3OPNqhlBiMjgMvSEt3I9aNbqs8x8oeeN3mmqi8JWR7bbwTaXYLpx8gS4al/NOeVQj2viBXVu/8vSPwyyDuT2G9msBuY7EN6QiTwZ+SvBr5zF3oG6a8Qs2nEWcvG8BuZL0kEyF0mxffigwVM5NYq47iPmYEOSm0QFvvfWfdlWHdV0qIUOtE/FKexkpa/Wfcf+sExGJ6ZRQazbqJlzuNg==", 297064624);
        aPC = nL.h("DSpoKQM8", -1458388916);
        aPD = nL.h("6L0W+V5/LVcBcr1/", 2076301797);
        aPE = nL.h("AJG2caTXAWGmwA==", 1847377963);
        aPF = nL.h("Rk5/L9JrDTTiMdel/w==", 880526336);
        aPG = nL.h("GHVKjnXOAgZ2ow==", -1139333983);
        aPH = nL.h("iglze4JA+X2DFQI=", -1420712346);
        aPI = nL.h("0sOHSBS/GZz4nMNG", 143127406);
        aPJ = nL.h("LtSN7IzV", -423913896);
        aPK = nL.h("JxNDp23+Dw==", -635945232);
        aPL = nL.h("Mq2RZT4x", -223460182);
        aPM = nL.h("4fBXSu9ALw==", 899127577);
        aPN = nL.h("Dia+LiTE/+yD", 1832923119);
        aPO = nL.h("R/A5AJJBzWW1Ag==", -307791760);
        aPP = nL.h("IrPwWUGnHJuZ", 577559241);
        aPQ = nL.h("gjBGESh/P060r4H0Aw==", 1944741225);
        aPR = nL.h("3IEVrROHN05PT7MNQERIpiI=", 1623136448);
        aPS = nL.h("zAxMbUqZF6f4kNjZKWojAQ==", 390658992);
    }
}

