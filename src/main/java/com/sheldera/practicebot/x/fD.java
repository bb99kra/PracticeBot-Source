/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 *  org.bukkit.configuration.Configuration
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.ServicePriority
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusNpcAPI;
import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eH;
import com.sheldera.practicebot.x.eK;
import com.sheldera.practicebot.x.eR;
import com.sheldera.practicebot.x.eV;
import com.sheldera.practicebot.x.eY;
import com.sheldera.practicebot.x.ex;
import com.sheldera.practicebot.x.fA;
import com.sheldera.practicebot.x.fC;
import com.sheldera.practicebot.x.fF;
import com.sheldera.practicebot.x.fH;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fd;
import com.sheldera.practicebot.x.fk;
import com.sheldera.practicebot.x.fl;
import com.sheldera.practicebot.x.fn;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.fx;
import com.sheldera.practicebot.x.fy;
import com.sheldera.practicebot.x.lt;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.Configuration;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;

final class fD {
    private eD ua;
    private eH uB;
    private eK uF;
    private eV Na;
    private eY uD;
    private eR uE;
    private fd uM;
    private fk alx;
    private fl uG;
    private fn uH;
    private fu uf;
    private fI ue;
    private fx uK;
    private ex aly;
    private fy alz;
    private fA uN;
    private fC alA;
    private fF alB;
    private fH uO;
    private final fw alC;
    private YamlConfiguration adK;
    private static final /* synthetic */ String alD;
    private static final /* synthetic */ String alE;
    private static final /* synthetic */ String alF;
    private static final /* synthetic */ String alG;
    private static final /* synthetic */ String alH;
    private static final /* synthetic */ String alI;
    private static final /* synthetic */ String alJ;
    private static final /* synthetic */ String alK;
    private static final /* synthetic */ String alL;
    private static final /* synthetic */ String alM;
    private static final /* synthetic */ String alN;
    private static final /* synthetic */ String alO;
    private static final /* synthetic */ String alP;
    private static final /* synthetic */ String alQ;
    private static final /* synthetic */ String alR;
    private static final /* synthetic */ String alS;
    private static final /* synthetic */ String alT;
    private static final /* synthetic */ String alU;
    private static final /* synthetic */ String alV;
    private static final /* synthetic */ String alW;
    private static final /* synthetic */ String alX;
    private static final /* synthetic */ String alY;
    private static final /* synthetic */ String alZ;
    private static final /* synthetic */ String ama;
    private static final /* synthetic */ String amb;

    fD(fw fw2) {
        this.alC = fw2;
    }

    void fR() {
        File file = this.hB();
        this.b(file);
        if (!file.exists()) {
            this.alC.saveResource(alD, false);
        }
        this.adK = this.c(file);
        this.uf = new fu(this.alC);
        lt.setEnabled(this.adK.getBoolean(alE, true));
        this.ue = new fI(this.adK);
        Bukkit.getPluginManager().registerEvents((Listener)this.ue, (Plugin)this.alC);
        this.ue.hF();
        this.Na = new eV(this.alC);
        this.uN = new fA(this.alC, this.Na);
        this.uB = new eH(this.alC, this.Na);
        Bukkit.getPluginManager().registerEvents((Listener)this.uB, (Plugin)this.alC);
        this.ua = new eD(this.alC, this.uN, this.uB, this.uf);
        Bukkit.getPluginManager().registerEvents((Listener)this.ua, (Plugin)this.alC);
        Bukkit.getMessenger().registerOutgoingPluginChannel((Plugin)this.alC, alF);
        this.uF = new eK(this.alC, this.ua, this.uN, this.uB, this.uf);
        this.ua.a(this.uF);
        Bukkit.getPluginManager().registerEvents((Listener)this.uF, (Plugin)this.alC);
        this.uD = new eY(this.uN);
        Bukkit.getPluginManager().registerEvents((Listener)this.uD, (Plugin)this.alC);
        this.uG = new fl(this.alC, this.Na, this.ue);
        this.uO = new fH(this.alC, this.adK);
        Bukkit.getPluginManager().registerEvents((Listener)this.uO, (Plugin)this.alC);
        this.alx = new fk(this.adK);
        this.uM = new fd(this.alC, this.ue, this.ua, this.uD, this.alx, this.uF, this.uG, this.uO, this.uf);
        Bukkit.getPluginManager().registerEvents((Listener)this.uM, (Plugin)this.alC);
        this.alB = new fF(this.uM.gF(), this.uf);
        Bukkit.getPluginManager().registerEvents((Listener)this.alB, (Plugin)this.alC);
        this.alB.fR();
        this.uK = new fx();
        Bukkit.getPluginManager().registerEvents((Listener)this.uK, (Plugin)this.alC);
        this.alz = new fy(this.alC, this.adK);
        this.alz.fR();
        this.uE = new eR(this.alC);
        this.uE.fR();
        this.uH = new fn(this.alC, this.ue, this.ua, this.uf);
        this.aly = new ex(this.alC, this.ue, this.ua, this.uK, this.uM, this.uD, this.uF, this.uN, this.uG, this.uB, this.uE, this.uO, this.uH, this.uf);
        this.aly.fR();
        this.alA = new fC(this.ue, this.ua, this.uN, this.uB, this.uO, this.uM);
        Bukkit.getServicesManager().register(NexusNpcAPI.class, (Object)this.alA, (Plugin)this.alC, ServicePriority.Normal);
        this.alC.getLogger().info(alG);
        this.alC.getLogger().info(alH);
    }

    void fQ() {
        if (this.alA != null) {
            Bukkit.getServicesManager().unregister(NexusNpcAPI.class, (Object)this.alA);
            this.alA = null;
        }
        if (this.aly != null) {
            this.aly.fQ();
            this.aly = null;
        }
        if (this.uE != null) {
            this.uE.fQ();
            this.uE = null;
        }
        if (this.uO != null) {
            HandlerList.unregisterAll((Listener)this.uO);
            this.uO.fQ();
            this.uO = null;
        }
        if (this.uH != null) {
            this.uH.fQ();
            this.uH = null;
        }
        if (this.alz != null) {
            this.alz.fQ();
            this.alz = null;
        }
        if (this.ua != null) {
            HandlerList.unregisterAll((Listener)this.ua);
            this.ua.fQ();
            this.ua = null;
        }
        if (this.uF != null) {
            HandlerList.unregisterAll((Listener)this.uF);
            this.uF.fQ();
            this.uF = null;
        }
        if (this.uD != null) {
            HandlerList.unregisterAll((Listener)this.uD);
            this.uD.fQ();
            this.uD = null;
        }
        this.uG = null;
        if (this.alB != null) {
            HandlerList.unregisterAll((Listener)this.alB);
            this.alB.fQ();
            this.alB = null;
        }
        if (this.uM != null) {
            HandlerList.unregisterAll((Listener)this.uM);
            this.uM.fQ();
            this.uM = null;
        }
        this.alx = null;
        if (this.uK != null) {
            HandlerList.unregisterAll((Listener)this.uK);
            this.uK.fQ();
            this.uK = null;
        }
        if (this.ue != null) {
            HandlerList.unregisterAll((Listener)this.ue);
            this.ue.clear();
            this.ue = null;
        }
        if (this.uB != null) {
            HandlerList.unregisterAll((Listener)this.uB);
            this.uB.fQ();
            this.uB = null;
        }
        this.uN = null;
        if (this.Na != null) {
            this.Na.close();
            this.Na = null;
        }
        this.adK = null;
        this.uf = null;
        lt.setEnabled(false);
    }

    Boolean b(CommandSender commandSender, Command command, String string, String[] stringArray) {
        return this.aly == null ? null : this.aly.a(commandSender, command, string, stringArray);
    }

    int hz() {
        if (this.adK == null || !this.adK.getBoolean(alI, false)) {
            return 0;
        }
        return Math.max(0, this.adK.getInt(alJ, 0));
    }

    String hA() {
        return alK;
    }

    void hx() {
        File file = this.hB();
        this.adK = this.c(file);
        lt.setEnabled(this.adK.getBoolean(alE, true));
        if (this.uf != null) {
            this.uf.hs();
        }
        if (this.ue != null) {
            this.ue.b(this.adK);
        }
        if (this.alx != null) {
            this.alx.b(this.adK);
        }
        if (this.alz != null) {
            this.alz.b(this.adK);
        }
        if (this.uO != null) {
            this.uO.b(this.adK);
        }
    }

    private void b(File file) {
        File file2;
        if (file.exists()) {
            return;
        }
        File file3 = new File(this.alC.getDataFolder(), alL);
        File file4 = new File(this.alC.getDataFolder(), alM);
        File file5 = file2 = file3.exists() ? file3 : file4;
        if (!file2.exists()) {
            return;
        }
        try {
            File file6 = new File(this.alC.getDataFolder(), alN);
            if (!file6.exists() && !file6.mkdirs()) {
                throw new IOException(alO);
            }
            File file7 = new File(file6, file2 == file3 ? alP : alQ);
            Files.move(file2.toPath(), file7.toPath(), StandardCopyOption.REPLACE_EXISTING);
            this.alC.saveResource(alD, false);
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file7);
            YamlConfiguration yamlConfiguration2 = YamlConfiguration.loadConfiguration((File)file);
            for (Map.Entry entry : yamlConfiguration.getValues(true).entrySet()) {
                String string;
                if (entry.getValue() instanceof ConfigurationSection) continue;
                String string2 = string = (String)entry.getKey();
                if (file2 == file4) {
                    string2 = null;
                    if (string.startsWith(alR)) {
                        string2 = alS + string.substring(alR.length());
                    } else if (string.startsWith(alT)) {
                        string2 = alU + string.substring(alT.length());
                    } else if (string.startsWith(alV)) {
                        string2 = alW + string.substring(alV.length());
                    } else if (string.equals(alX)) {
                        string2 = alI;
                    } else if (string.equals(alY)) {
                        string2 = alJ;
                    }
                }
                if (string2 == null) continue;
                yamlConfiguration2.set(string2, entry.getValue());
            }
            yamlConfiguration2.set(alZ, (Object)2);
            yamlConfiguration2.save(file);
        }
        catch (IOException iOException) {
            this.alC.getLogger().warning(ama + iOException.getMessage());
        }
    }

    private File hB() {
        return new File(this.alC.getDataFolder(), alD);
    }

    private YamlConfiguration c(File file) {
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file);
        try (InputStream inputStream = this.alC.getResource(alD);){
            if (inputStream != null) {
                YamlConfiguration yamlConfiguration2 = YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                yamlConfiguration.setDefaults((Configuration)yamlConfiguration2);
                yamlConfiguration.options().copyDefaults(true);
                yamlConfiguration.save(file);
            }
        }
        catch (IOException iOException) {
            this.alC.getLogger().warning(amb + iOException.getMessage());
        }
        return yamlConfiguration;
    }

    static {
        alD = nL.h("vamzwg0LpkeO7w==", 1413250429);
        alE = nL.h("R8yiEI83Mh9YFxFdTtLWCnoaDdy28JWLO24zIAod", 130271694);
        alF = nL.h("j6SMRTxEjuiPAw==", -1651455238);
        alG = nL.h("7xt1FuR0ioGAREQfD76s7phieI/2lMlymqZ3vTKxlFXxpjgyzlCCdnKav49//cJvaLMs5UaRrj5DiZE=", 724802019);
        alH = nL.h("MWtnqjY0KovDW5Oggt5adJZ6phZE4+L1oZpesCtznb5eWTI=", -2125185438);
        alI = nL.h("rgkgz1ZDNmrQK8Zyi0giMbs=", -2224425);
        alJ = nL.h("acSUv1/fmee++ePtWgcVGi1G+gZsSGDKAdwT", -641754574);
        alK = nL.h("DJ1d9PHD", 974082898);
        alL = nL.h("Fe8WH+AtbrUnAm+3", -62145805);
        alM = nL.h("no66Ew4NDO0g", -445704015);
        alN = nL.h("HrMwKZkoqsCs/btY7H4ni43H", 388157249);
        alO = nL.h("QgrgxJYbt+kDjRALrJS7/N9ufCeM/LHTbsKuYjcGa7JmJV2oAgsW0w==", -792437586);
        alP = nL.h("gLZu/v7g86A6BjW/UknpxiThGw==", -252117382);
        alQ = nL.h("52LPykn3wTXO3g+tk/yjVg==", -1730855931);
        alR = nL.h("0XD+iVX9s6tjyeL0B3U=", -944060557);
        alS = nL.h("2YgMKmpAXyB1INiRa18bb4dmy/2YQDqA", -1390040663);
        alT = nL.h("Dhg9FcX3/+MXaCzksyqL+gge9Fw=", 113975556);
        alU = nL.h("GfGEZdZQdTDRzBuT411XuFejxtPqX2kg", -1138126019);
        alV = nL.h("DhlSYoucYYO5oXI=", -173229187);
        alW = nL.h("ilKQ4pifI46AXjKrLQ==", 846483737);
        alX = nL.h("FHUkafB6ecwArYRSvUZE", 2146958861);
        alY = nL.h("e/pS0+FJhF61e5/s8NvtXfkE", -1632463973);
        alZ = nL.h("1uUGZ0GXMrzxhSaRXF0=", -921825);
        ama = nL.h("HXTOluHicf6bYPWDU1YG1jjI/JeAtJ7iopmQCKigrwMPYNlPoMKukxZf9BjR0rf2Iw==", 1202570774);
        amb = nL.h("JbZxNqR8jRaEYm2UrZ3dau3iLFduT+gag81btHyP0NGIis5Wqw==", -342623298);
    }
}

