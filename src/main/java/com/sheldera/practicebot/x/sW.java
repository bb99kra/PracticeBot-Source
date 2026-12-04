package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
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
   private final Map<String, sV> dhW = new HashMap<>();
   private static final String[] dhX = new String[]{"editor_item.yml"};
   private static final String[] dhY = new String[]{
      "spawn_selection",
      "settings_menu",
      "pvp_settings",
      "bot_inventory",
      "admin_inventory",
      "editor_menu",
      "cpvp_settings",
      "mace_settings",
      "cart_settings",
      "uhc_settings",
      "template_editor_main",
      "template_editor_behavior",
      "template_editor_combat",
      "template_editor_inventory",
      "template_editor_cpvp",
      "template_editor_mace",
      "template_editor_cart",
      "template_editor_uhc"
   };

   public sW(JavaPlugin var1) {
      this.dhV = var1;
   }

   private void cj(String var1) {
      if (this.dhV instanceof PracticeBotPlugin var2) {
         var2.cj(var1);
      }
   }

   public void LM() {
      File var1 = new File(this.dhV.getDataFolder(), "gui");
      if (!var1.exists()) {
         var1.mkdirs();
      }

      this.h(var1);

      for (String var5 : dhY) {
         this.eh(var5);
      }

      this.cj("Loaded " + this.dhW.size() + " GUI configurations.");
   }

   private void h(File var1) {
      for (String var5 : dhX) {
         File var6 = new File(var1, var5);
         if (var6.isFile() && !var6.delete()) {
            this.dhV.getLogger().warning("Could not delete obsolete GUI config: " + var6.getName());
         }
      }
   }

   public void eh(String var1) {
      sV var2 = new sV(this.dhV, var1);
      var2.rJ();
      this.dhW.put(var1, var2);
   }

   public void LN() {
      for (sV var2 : this.dhW.values()) {
         var2.hs();
      }

      this.cj("Reloaded all GUI configurations.");
   }

   public void ei(String var1) {
      sV var2 = this.dhW.get(var1);
      if (var2 != null) {
         var2.hs();
      } else {
         this.eh(var1);
      }
   }

   public sV ej(String var1) {
      return this.dhW.get(var1);
   }

   public sV LO() {
      return this.ej("spawn_selection");
   }

   public sV LP() {
      return this.ej("settings_menu");
   }

   public sV LQ() {
      return this.ej("pvp_settings");
   }

   public sV LR() {
      return this.ej("bot_inventory");
   }

   public sV LS() {
      return this.ej("admin_inventory");
   }

   public sV LT() {
      return this.ej("editor_menu");
   }

   public sV LU() {
      return this.ej("cpvp_settings");
   }

   public sV LV() {
      return this.ej("mace_settings");
   }

   public sV LW() {
      return this.ej("cart_settings");
   }

   public sV LX() {
      return this.ej("uhc_settings");
   }

   public sV LY() {
      return this.ej("template_editor_main");
   }

   public sV LZ() {
      return this.ej("template_editor_behavior");
   }

   public sV Ma() {
      return this.ej("template_editor_combat");
   }

   public sV Mb() {
      return this.ej("template_editor_inventory");
   }

   public sV Mc() {
      return this.ej("template_editor_cpvp");
   }

   public sV Md() {
      return this.ej("template_editor_mace");
   }

   public sV Me() {
      return this.ej("template_editor_cart");
   }

   public sV Mf() {
      return this.ej("template_editor_uhc");
   }

   public void ek(String var1) {
      sV var2 = this.dhW.get(var1);
      if (var2 != null) {
         var2.save();
      }
   }

   public void Mg() {
      for (sV var2 : this.dhW.values()) {
         var2.save();
      }
   }

   public void el(String var1) {
      sV var2 = this.dhW.get(var1);
      if (var2 != null) {
         var2.LE();
         this.dhW.put(var1, var2);
      }
   }

   public Set<String> Mh() {
      return this.dhW.keySet();
   }

   public String[] Mi() {
      return dhY;
   }

   public String em(String var1) {
      return switch (var1) {
         case "spawn_selection" -> "Select Bot Type";
         case "settings_menu" -> "Settings Menu";
         case "pvp_settings" -> "PvP Settings";
         case "bot_inventory" -> "Bot Equipment";
         case "admin_inventory" -> "Bot Armor Trims";
         case "editor_menu" -> "GUI Editor Menu";
         case "cpvp_settings" -> "Crystal PvP Settings";
         case "mace_settings" -> "Mace PvP Settings";
         case "cart_settings" -> "Cart PvP Settings";
         case "uhc_settings" -> "UHC Settings";
         case "template_editor_main" -> "Template Editor";
         case "template_editor_behavior" -> "Template Behavior";
         case "template_editor_combat" -> "Template Combat";
         case "template_editor_inventory" -> "Template Inventory";
         case "template_editor_cpvp" -> "Template CPvP";
         case "template_editor_mace" -> "Template Mace";
         case "template_editor_cart" -> "Template Cart";
         case "template_editor_uhc" -> "Template UHC";
         default -> var1;
      };
   }

   public String en(String var1) {
      return switch (var1) {
         case "spawn_selection" -> "Bot type selection menu used before spawning";
         case "settings_menu" -> "Main settings menu for bot configuration";
         case "pvp_settings" -> "PvP combat behavior settings";
         case "bot_inventory" -> "Bot equipment and armor settings";
         case "admin_inventory" -> "Per-mode armor trim settings for new bots";
         case "editor_menu" -> "GUI Editor selection menu";
         case "cpvp_settings" -> "Crystal PvP combat settings";
         case "mace_settings" -> "Mace PvP combat settings";
         case "cart_settings" -> "Cart PvP combat settings";
         case "uhc_settings" -> "UHC combat settings";
         case "template_editor_main" -> "Main template editor menu";
         case "template_editor_behavior" -> "Template behavior settings";
         case "template_editor_combat" -> "Template combat settings";
         case "template_editor_inventory" -> "Template inventory settings";
         case "template_editor_cpvp" -> "Template Crystal PvP settings";
         case "template_editor_mace" -> "Template Mace PvP settings";
         case "template_editor_cart" -> "Template Cart PvP settings";
         case "template_editor_uhc" -> "Template UHC combat settings";
         default -> "No description available";
      };
   }

   public boolean eo(String var1) {
      return this.dhW.containsKey(var1);
   }
}
