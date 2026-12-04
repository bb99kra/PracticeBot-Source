/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.configuration.Configuration
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fv;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.Configuration;
import org.bukkit.configuration.file.YamlConfiguration;

final class fu {
    private static final String aiV = nL.h("mI1pJA0zOqidjYn/UAbCy78mialjjj6rtSq+EchOCh+ANCHzTn6SWOK9l2F91rr9HsX3aqsFL1ytDjA=", -633268642);
    private static final String aiW = nL.h("j7EY0ZowE3xPc8lKFF29ZYjSxU/xD35RfLAJE398p4c=", 1217072352);
    private static final String aiX = nL.h("W2BQBpdjenNPSz9J", 636708750);
    private final File aiY;
    private final fw aiZ;
    private volatile fv aja = fv.hv();
    private static final /* synthetic */ String ajb;
    private static final /* synthetic */ String ajc;
    private static final /* synthetic */ String ajd;
    private static final /* synthetic */ String aje;
    private static final /* synthetic */ String ajf;
    private static final /* synthetic */ String ajg;
    private static final /* synthetic */ String ajh;
    private static final /* synthetic */ String aji;
    private static final /* synthetic */ String ajj;
    private static final /* synthetic */ String ajk;
    private static final /* synthetic */ String ajl;
    private static final /* synthetic */ String ajm;
    private static final /* synthetic */ String ajn;
    private static final /* synthetic */ String ajo;
    private static final /* synthetic */ String ajp;
    private static final /* synthetic */ String ajq;

    fu(fw fw2) {
        this.aiZ = fw2;
        this.aiY = new File(fw2.getDataFolder(), ajb);
        this.hs();
    }

    String az(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string;
        if (string2.length() > 45) {
            string2 = string2.substring(0, 45);
        }
        String string4 = this.a(this.aja.ajs, Collections.singletonMap(ajc, fu.bb(string2)));
        return ChatColor.translateAlternateColorCodes((char)'&', (String)this.ba(string4));
    }

    String p(String string) {
        return this.a(this.aja.ajt, Collections.singletonMap(ajc, fu.bb(string)));
    }

    String prefix() {
        return this.aja.prefix;
    }

    void hs() {
        try {
            if (!this.aiY.exists()) {
                this.ht();
            }
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)this.aiY);
            try (InputStream inputStream = this.hu();){
                if (inputStream != null) {
                    YamlConfiguration yamlConfiguration2 = YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                    yamlConfiguration.setDefaults((Configuration)yamlConfiguration2);
                    yamlConfiguration.options().copyDefaults(true);
                    yamlConfiguration.save(this.aiY);
                }
            }
            this.aja = fv.c(yamlConfiguration);
        }
        catch (IOException | RuntimeException exception) {
            this.aiZ.getLogger().warning(ajd + exception.getMessage());
        }
    }

    private void ht() {
        try (InputStream inputStream = this.hu();){
            if (inputStream == null) {
                throw new IOException(aje);
            }
            Files.createDirectories(this.aiY.toPath().getParent(), new FileAttribute[0]);
            Files.copy(inputStream, this.aiY.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private InputStream hu() {
        InputStream inputStream = this.aiZ.getResource(ajf);
        return inputStream != null ? inputStream : this.aiZ.getResource(ajb);
    }

    String ba(String string) {
        String string2 = string == null ? "" : string;
        for (Map.Entry<String, String> entry : this.aja.ajv.entrySet()) {
            string2 = string2.replace(entry.getKey(), entry.getValue());
        }
        return string2;
    }

    void g(CommandSender commandSender, String string) {
        Messaging.a(commandSender, this.ba(string));
    }

    void a(CommandSender commandSender, String string) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put(ajg, this.aja.prefix);
        linkedHashMap.put(ajh, string == null ? "" : string);
        this.g(commandSender, this.a(this.aja.ajr, linkedHashMap));
    }

    void c(CommandSender commandSender, String string, String string2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put(aji, fu.bb(string));
        linkedHashMap.put(ajj, fu.bb(string2));
        this.g(commandSender, this.a(this.aja.aju, linkedHashMap));
    }

    void a(CommandSender commandSender, NPC nPC, String string) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put(ajg, this.aja.prefix);
        linkedHashMap.put(ajk, fu.bb(fI.s(nPC)));
        linkedHashMap.put(ajh, string == null ? "" : string);
        this.g(commandSender, this.a(this.aja.ajw, linkedHashMap));
    }

    void d(CommandSender commandSender, String string, String string2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put(ajg, this.aja.prefix);
        linkedHashMap.put(ajl, string == null ? "" : string);
        linkedHashMap.put(ajm, string2 == null ? "" : string2);
        this.g(commandSender, this.a(this.aja.ajz, linkedHashMap));
        this.g(commandSender, this.a(this.aja.ajA, linkedHashMap));
        this.g(commandSender, this.a(this.aja.ajy, linkedHashMap));
    }

    String a(String string, String string2, Map<String, String> map) {
        String string3 = this.aja.ajx.get(string);
        return this.a(string3 == null ? string2 : string3, map == null ? Collections.emptyMap() : map);
    }

    private String a(String string, Map<String, String> map) {
        String string2 = string == null ? "" : string;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            string2 = string2.replace(ajn + entry.getKey() + ajo, entry.getValue());
        }
        return this.ba(string2);
    }

    private static String bb(String string) {
        String string2 = ChatColor.stripColor((String)(string == null ? "" : string));
        return string2 == null ? "" : string2.replace(ajp, "").replace(ajq, "");
    }

    static {
        ajb = nL.h("Q82o9BuMAlpyuYZU", -2089794940);
        ajc = nL.h("Kz/nDS0=", 1551403142);
        ajd = nL.h("liPKeJUEGfinqG0Pu3QBHVEkXvlIzGXTpvfwK6A=", 1656122080);
        aje = nL.h("ujwXTJCZo/FlISELlUoJ6MImljOFNvXug0eEJvCUP6yxRzId", -398512259);
        ajf = nL.h("qrJiodbFl08e2hluwGPjj8YOeINgdREJcwCFptn0c8Y=", 783028808);
        ajg = nL.h("Af1JUOOj", -1621253394);
        ajh = nL.h("hJ8LWTXNqA==", 193745685);
        aji = nL.h("EymF", -171136057);
        ajj = nL.h("ItSDppk=", -357124881);
        ajk = nL.h("BQq2", 1110918446);
        ajl = nL.h("ughbfNLg", 62540389);
        ajm = nL.h("NGAYyWABl0prAbk=", 909229534);
        ajn = nL.h("Ag==", 865400471);
        ajo = nL.h("kA==", -1059782250);
        ajp = nL.h("xA==", 1212185405);
        ajq = nL.h("EQ==", 1086258878);
    }
}

