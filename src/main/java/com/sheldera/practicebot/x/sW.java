/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.sV;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.bukkit.plugin.java.JavaPlugin;

public class sW {
    public static final String dhD = "spawn_selection";
    public static final String dhE = "settings_menu";
    public static final String dhF = "pvp_settings";
    public static final String dhG = "bot_inventory";
    public static final String dhH = "admin_inventory";
    public static final String dhI = "editor_menu";
    public static final String dhJ = "cpvp_settings";
    public static final String dhK = "mace_settings";
    public static final String dhL = "cart_settings";
    public static final String dhM = "uhc_settings";
    public static final String dhN = "template_editor_main";
    public static final String dhO = "template_editor_behavior";
    public static final String dhP = "template_editor_combat";
    public static final String dhQ = "template_editor_inventory";
    public static final String dhR = "template_editor_cpvp";
    public static final String dhS = "template_editor_mace";
    public static final String dhT = "template_editor_cart";
    public static final String dhU = "template_editor_uhc";
    private final JavaPlugin dhV;
    private final Map<String, sV> dhW = new HashMap<String, sV>();
    private static final String[] dhX = new String[]{"editor_item.yml"};
    private static final String[] dhY = new String[]{"spawn_selection", "settings_menu", "pvp_settings", "bot_inventory", "admin_inventory", "editor_menu", "cpvp_settings", "mace_settings", "cart_settings", "uhc_settings", "template_editor_main", "template_editor_behavior", "template_editor_combat", "template_editor_inventory", "template_editor_cpvp", "template_editor_mace", "template_editor_cart", "template_editor_uhc"};

    public sW(JavaPlugin javaPlugin) {
        this.dhV = javaPlugin;
    }

    private void cj(String string) {
        JavaPlugin javaPlugin = this.dhV;
        if (javaPlugin instanceof PracticeBotPlugin) {
            PracticeBotPlugin practiceBotPlugin = (PracticeBotPlugin)javaPlugin;
            practiceBotPlugin.cj(string);
        }
    }

    public void LM() {
        File file = new File(this.dhV.getDataFolder(), "gui");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.h(file);
        for (String string : dhY) {
            this.eh(string);
        }
        this.cj("Loaded " + this.dhW.size() + " GUI configurations.");
    }

    private void h(File file) {
        for (String string : dhX) {
            File file2 = new File(file, string);
            if (!file2.isFile() || file2.delete()) continue;
            this.dhV.getLogger().warning("Could not delete obsolete GUI config: " + file2.getName());
        }
    }

    public void eh(String string) {
        sV sV2 = new sV(this.dhV, string);
        sV2.rJ();
        this.dhW.put(string, sV2);
    }

    public void LN() {
        for (sV sV2 : this.dhW.values()) {
            sV2.hs();
        }
        this.cj("Reloaded all GUI configurations.");
    }

    public void ei(String string) {
        sV sV2 = this.dhW.get(string);
        if (sV2 != null) {
            sV2.hs();
        } else {
            this.eh(string);
        }
    }

    public sV ej(String string) {
        return this.dhW.get(string);
    }

    public sV LO() {
        return this.ej(dhD);
    }

    public sV LP() {
        return this.ej(dhE);
    }

    public sV LQ() {
        return this.ej(dhF);
    }

    public sV LR() {
        return this.ej(dhG);
    }

    public sV LS() {
        return this.ej(dhH);
    }

    public sV LT() {
        return this.ej(dhI);
    }

    public sV LU() {
        return this.ej(dhJ);
    }

    public sV LV() {
        return this.ej(dhK);
    }

    public sV LW() {
        return this.ej(dhL);
    }

    public sV LX() {
        return this.ej(dhM);
    }

    public sV LY() {
        return this.ej(dhN);
    }

    public sV LZ() {
        return this.ej(dhO);
    }

    public sV Ma() {
        return this.ej(dhP);
    }

    public sV Mb() {
        return this.ej(dhQ);
    }

    public sV Mc() {
        return this.ej(dhR);
    }

    public sV Md() {
        return this.ej(dhS);
    }

    public sV Me() {
        return this.ej(dhT);
    }

    public sV Mf() {
        return this.ej(dhU);
    }

    public void ek(String string) {
        sV sV2 = this.dhW.get(string);
        if (sV2 != null) {
            sV2.save();
        }
    }

    public void Mg() {
        for (sV sV2 : this.dhW.values()) {
            sV2.save();
        }
    }

    public void el(String string) {
        sV sV2 = this.dhW.get(string);
        if (sV2 != null) {
            sV2.LE();
            this.dhW.put(string, sV2);
        }
    }

    public Set<String> Mh() {
        return this.dhW.keySet();
    }

    public String[] Mi() {
        return dhY;
    }

    public String em(String string) {
        return switch (string) {
            case dhD -> "Select Bot Type";
            case dhE -> "Settings Menu";
            case dhF -> "PvP Settings";
            case dhG -> "Bot Equipment";
            case dhH -> "Bot Armor Trims";
            case dhI -> "GUI Editor Menu";
            case dhJ -> "Crystal PvP Settings";
            case dhK -> "Mace PvP Settings";
            case dhL -> "Cart PvP Settings";
            case dhM -> "UHC Settings";
            case dhN -> "Template Editor";
            case dhO -> "Template Behavior";
            case dhP -> "Template Combat";
            case dhQ -> "Template Inventory";
            case dhR -> "Template CPvP";
            case dhS -> "Template Mace";
            case dhT -> "Template Cart";
            case dhU -> "Template UHC";
            default -> string;
        };
    }

    public String en(String string) {
        return switch (string) {
            case dhD -> "Bot type selection menu used before spawning";
            case dhE -> "Main settings menu for bot configuration";
            case dhF -> "PvP combat behavior settings";
            case dhG -> "Bot equipment and armor settings";
            case dhH -> "Per-mode armor trim settings for new bots";
            case dhI -> "GUI Editor selection menu";
            case dhJ -> "Crystal PvP combat settings";
            case dhK -> "Mace PvP combat settings";
            case dhL -> "Cart PvP combat settings";
            case dhM -> "UHC combat settings";
            case dhN -> "Main template editor menu";
            case dhO -> "Template behavior settings";
            case dhP -> "Template combat settings";
            case dhQ -> "Template inventory settings";
            case dhR -> "Template Crystal PvP settings";
            case dhS -> "Template Mace PvP settings";
            case dhT -> "Template Cart PvP settings";
            case dhU -> "Template UHC combat settings";
            default -> "No description available";
        };
    }

    public boolean eo(String string) {
        return this.dhW.containsKey(string);
    }
}

