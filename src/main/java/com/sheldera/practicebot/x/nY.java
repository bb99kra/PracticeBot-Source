/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.wc;
import com.sheldera.practicebot.x.wd;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class nY {
    private static JavaPlugin cql;
    private static FileConfiguration cqm;
    private static String prefix;
    private static final String cqn = "&cMessage not found: ";

    private static void a(JavaPlugin javaPlugin, String string) {
        if (javaPlugin instanceof PracticeBotPlugin) {
            PracticeBotPlugin practiceBotPlugin = (PracticeBotPlugin)javaPlugin;
            practiceBotPlugin.cj(string);
        }
    }

    public static void b(JavaPlugin javaPlugin) {
        cql = javaPlugin;
        File file = new File(javaPlugin.getDataFolder(), "messages.yml");
        cqm = wd.a(javaPlugin, file, "messages.yml");
        prefix = nY.cO(cqm.getString("prefix", "&7[&bPracticeBot&7] "));
        nY.a(javaPlugin, "Messages loaded successfully.");
    }

    public static void hs() {
        if (cql == null) {
            throw new IllegalStateException("MessageManager not initialized. Call load() first.");
        }
        nY.b(cql);
    }

    public static String cK(String string) {
        String string2 = cqm.getString(string);
        if (string2 == null) {
            return prefix + nY.cO(cqn + string);
        }
        return prefix + nY.cO(string2);
    }

    public static String d(String string, String ... stringArray) {
        String string2 = cqm.getString(string);
        if (string2 == null) {
            return prefix + nY.cO(cqn + string);
        }
        string2 = nY.g(string2, stringArray);
        return prefix + nY.cO(string2);
    }

    public static String cL(String string) {
        String string2 = cqm.getString(string);
        if (string2 == null) {
            return nY.cO(cqn + string);
        }
        return nY.cO(string2);
    }

    public static String e(String string, String ... stringArray) {
        String string2 = cqm.getString(string);
        if (string2 == null) {
            return nY.cO(cqn + string);
        }
        string2 = nY.g(string2, stringArray);
        return nY.cO(string2);
    }

    public static List<String> cM(String string) {
        if (!cqm.isList(string)) {
            return Collections.emptyList();
        }
        return cqm.getStringList(string).stream().map(nY::cO).collect(Collectors.toList());
    }

    public static List<String> f(String string2, String ... stringArray) {
        if (!cqm.isList(string2)) {
            return Collections.emptyList();
        }
        return cqm.getStringList(string2).stream().map(string -> nY.cO(nY.g(string, stringArray))).collect(Collectors.toList());
    }

    public static String Ax() {
        return prefix;
    }

    public static boolean cN(String string) {
        return cqm.contains(string);
    }

    public static String y(String string, String string2) {
        return cqm.getString(string, string2);
    }

    public static String z(String string, String string2) {
        if (string == null || string.isBlank()) {
            return nY.cO(string2 == null ? "" : string2);
        }
        String string3 = cqm == null ? null : cqm.getString("placeholder-labels." + string);
        return nY.cO(string3 == null ? string2 : string3);
    }

    private static String g(String string, String ... stringArray) {
        if (stringArray == null || stringArray.length < 2) {
            return string;
        }
        for (int i2 = 0; i2 < stringArray.length - 1; i2 += 2) {
            String string2 = stringArray[i2];
            String string3 = stringArray[i2 + 1];
            if (string2 == null || string3 == null) continue;
            string = string.replace(string2, string3);
        }
        return string;
    }

    private static String cO(String string) {
        return wc.cO(string);
    }

    static {
        prefix = "";
    }
}

