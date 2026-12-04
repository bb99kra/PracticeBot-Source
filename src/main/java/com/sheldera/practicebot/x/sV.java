package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public class sV {
   private final JavaPlugin dhv;
   private final String dhw;
   private File dhx;
   private FileConfiguration dhy;
   private String title;
   private int size;
   private Material dhz;
   private String dhA;
   private boolean dhB;
   private final Map<String, tc> dhC = new LinkedHashMap<>();

   public sV(JavaPlugin var1, String var2) {
      this.dhv = var1;
      this.dhw = var2;
      File var3 = new File(var1.getDataFolder(), "gui");
      if (!var3.exists()) {
         var3.mkdirs();
      }

      this.dhx = new File(var3, var2 + ".yml");
   }

   private void cj(String var1) {
      if (this.dhv instanceof PracticeBotPlugin var2) {
         var2.cj(var1);
      }
   }

   public void rJ() {
      this.dhy = wd.a(this.dhv, this.dhx, "gui/" + this.dhw + ".yml");
      this.LC();
      this.cj("Loaded GUI: " + this.dhw + " with " + this.dhC.size() + " items");
   }

   private void LC() {
      this.title = this.cO(this.dhy.getString("title", "&8GUI"));
      this.size = this.dhy.getInt("size", 27);
      if (this.size < 9 || this.size > 54 || this.size % 9 != 0) {
         this.size = 27;
      }

      ConfigurationSection var1 = this.dhy.getConfigurationSection("filler");
      if (var1 != null) {
         this.dhB = var1.getBoolean("enabled", true);
         String var2 = var1.getString("material", "GRAY_STAINED_GLASS_PANE");

         try {
            this.dhz = Material.valueOf(var2.toUpperCase());
         } catch (IllegalArgumentException var7) {
            this.dhz = Material.GRAY_STAINED_GLASS_PANE;
         }

         this.dhA = this.cO(var1.getString("name", " "));
      } else {
         this.dhB = true;
         this.dhz = Material.GRAY_STAINED_GLASS_PANE;
         this.dhA = " ";
      }

      this.dhC.clear();
      ConfigurationSection var8 = this.dhy.getConfigurationSection("items");
      if (var8 != null) {
         for (String var4 : var8.getKeys(false)) {
            ConfigurationSection var5 = var8.getConfigurationSection(var4);
            if (var5 != null) {
               tc var6 = this.a(var4, var5);
               this.dhC.put(var4, var6);
            }
         }
      }
   }

   private tc a(String var1, ConfigurationSection var2) {
      tc var3 = new tc(var1);
      var3.dd(var2.getInt("slot", 0));
      String var4 = var2.getString("material", "STONE");

      try {
         var3.ad(Material.valueOf(var4.toUpperCase()));
      } catch (IllegalArgumentException var14) {
         var3.ad(Material.STONE);
      }

      var3.s0(this.cO(var2.getString("name", "&fItem")));
      var3.de(var2.getInt("amount", 1));
      var3.Y(var2.getBoolean("glow", false));
      var3.ew(var2.getString("action", "none"));
      var3.aO(var2.getString("permission", null));
      var3.ex(var2.getString("sound", null));
      var3.t((float)var2.getDouble("sound-volume", 0.8));
      var3.u((float)var2.getDouble("sound-pitch", 1.1));
      var3.df(var2.getInt("custom-model-data", -1));
      List var5 = var2.getStringList("lore");
      ArrayList var6 = new ArrayList();

      for (String var8 : var5) {
         var6.add(this.cO(var8));
      }

      var3.n(var6);
      List var15 = var2.getStringList("item-flags");
      ArrayList var16 = new ArrayList();

      for (String var10 : var15) {
         try {
            var16.add(ItemFlag.valueOf(var10.toUpperCase()));
         } catch (IllegalArgumentException var13) {
         }
      }

      var3.o(var16);
      ConfigurationSection var17 = var2.getConfigurationSection("states");
      if (var17 != null) {
         for (String var11 : var17.getKeys(false)) {
            ConfigurationSection var12 = var17.getConfigurationSection(var11);
            if (var12 != null) {
               var3.b(var11, this.a(var1, var11, var12));
            }
         }
      }

      return var3;
   }

   private td a(String var1, String var2, ConfigurationSection var3) {
      td var4 = new td();
      if (var3.contains("material")) {
         String var5 = var3.getString("material", "");
         Material var6 = Material.matchMaterial(var5 == null ? "" : var5);
         if (var6 != null && var6.isItem()) {
            var4.ad(var6);
         } else {
            this.dhv
               .getLogger()
               .warning("Invalid material in " + this.dhw + ".yml at items." + var1 + ".states." + var2 + ".material; using the base material.");
         }
      }

      if (var3.contains("name")) {
         var4.s0(this.cO(var3.getString("name", "")));
      }

      if (var3.contains("lore")) {
         ArrayList var10 = new ArrayList();

         for (String var7 : var3.getStringList("lore")) {
            var10.add(this.cO(var7));
         }

         var4.n(var10);
      }

      if (var3.contains("amount")) {
         var4.c(var3.getInt("amount", 1));
      }

      if (var3.contains("glow")) {
         var4.e(var3.getBoolean("glow"));
      }

      if (var3.contains("custom-model-data")) {
         var4.d(var3.getInt("custom-model-data", -1));
      }

      if (var3.contains("item-flags")) {
         ArrayList var11 = new ArrayList();

         for (String var14 : var3.getStringList("item-flags")) {
            try {
               var11.add(ItemFlag.valueOf(var14.toUpperCase(Locale.ROOT)));
            } catch (IllegalArgumentException var9) {
               this.dhv.getLogger().warning("Invalid item flag in " + this.dhw + ".yml at items." + var1 + ".states." + var2 + ": " + var14);
            }
         }

         var4.o(var11);
      }

      return var4;
   }

   public void save() {
      this.dhy.set("title", this.eg(this.title));
      this.dhy.set("size", this.size);
      this.dhy.set("filler.enabled", this.dhB);
      this.dhy.set("filler.material", this.dhz.name());
      this.dhy.set("filler.name", this.eg(this.dhA));
      this.dhy.set("items", null);

      for (Entry var2 : this.dhC.entrySet()) {
         String var3 = (String)var2.getKey();
         tc var4 = (tc)var2.getValue();
         String var5 = "items." + var3;
         this.dhy.set(var5 + ".slot", var4.Mp());
         this.dhy.set(var5 + ".material", var4.Mq().name());
         this.dhy.set(var5 + ".name", this.eg(var4.jx()));
         this.dhy.set(var5 + ".amount", var4.Ms());
         this.dhy.set(var5 + ".glow", var4.Mt());
         this.dhy.set(var5 + ".action", var4.Mu());
         if (var4.Mv() != null) {
            this.dhy.set(var5 + ".permission", var4.Mv());
         }

         if (var4.Mw() != null) {
            this.dhy.set(var5 + ".sound", var4.Mw());
            this.dhy.set(var5 + ".sound-volume", var4.Mx());
            this.dhy.set(var5 + ".sound-pitch", var4.My());
         }

         if (var4.Mz() > 0) {
            this.dhy.set(var5 + ".custom-model-data", var4.Mz());
         }

         ArrayList var6 = new ArrayList();

         for (String var8 : var4.Mr()) {
            var6.add(this.eg(var8));
         }

         this.dhy.set(var5 + ".lore", var6);
         ArrayList var11 = new ArrayList();

         for (ItemFlag var9 : var4.MA()) {
            var11.add(var9.name());
         }

         if (!var11.isEmpty()) {
            this.dhy.set(var5 + ".item-flags", var11);
         }

         for (Entry var14 : var4.MC().entrySet()) {
            this.a(var5 + ".states." + (String)var14.getKey(), (td)var14.getValue());
         }
      }

      try {
         this.dhy.save(this.dhx);
      } catch (IOException var10) {
         this.dhv.getLogger().severe("Failed to save GUI config: " + this.dhw);
         var10.printStackTrace();
      }
   }

   private void a(String var1, td var2) {
      if (this.dhy.getConfigurationSection(var1) == null) {
         this.dhy.createSection(var1);
      }

      if (var2.Mq() != null) {
         this.dhy.set(var1 + ".material", var2.Mq().name());
      }

      if (var2.jx() != null) {
         this.dhy.set(var1 + ".name", this.eg(var2.jx()));
      }

      if (var2.Mr() != null) {
         ArrayList var3 = new ArrayList();

         for (String var5 : var2.Mr()) {
            var3.add(this.eg(var5));
         }

         this.dhy.set(var1 + ".lore", var3);
      }

      if (var2.MF() != null) {
         this.dhy.set(var1 + ".amount", var2.MF());
      }

      if (var2.MG() != null) {
         this.dhy.set(var1 + ".glow", var2.MG());
      }

      if (var2.MH() != null) {
         this.dhy.set(var1 + ".custom-model-data", var2.MH());
      }

      if (var2.MA() != null) {
         ArrayList var6 = new ArrayList();

         for (ItemFlag var8 : var2.MA()) {
            var6.add(var8.name());
         }

         this.dhy.set(var1 + ".item-flags", var6);
      }
   }

   public ItemStack b(tc var1) {
      return this.a(var1, null);
   }

   public ItemStack a(tc var1, Map<String, String> var2) {
      return this.a(var1, null, var2);
   }

   public ItemStack a(tc var1, String var2, Map<String, String> var3) {
      var1 = var1.et(var2);
      ItemStack var4 = new ItemStack(var1.Mq(), var1.Ms());
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         String var6 = var1.jx();
         Object var7 = new ArrayList<>(var1.Mr());
         if (var3 != null) {
            for (Entry var9 : var3.entrySet()) {
               var6 = var6.replace((CharSequence)var9.getKey(), (CharSequence)var9.getValue());
            }

            var7 = a((List<String>)var7, var3);
         }

         var5.setDisplayName(var6);
         var5.setLore((List<String>)var7);
         ti.b(var5);
         if (var1.Mt()) {
            var5.addEnchant(Enchantment.UNBREAKING, 1, true);
            var5.addItemFlags(ItemFlag.HIDE_ENCHANTS);
         }

         for (ItemFlag var12 : var1.MA()) {
            var5.addItemFlags(var12);
         }

         if (var1.Mz() > 0) {
            var5.setCustomModelData(var1.Mz());
         }

         var4.setItemMeta(var5);
      }

      return var4;
   }

   static List<String> a(List<String> var0, Map<String, String> var1) {
      if (var0 != null && !var0.isEmpty() && var1 != null && !var1.isEmpty()) {
         ArrayList var2 = new ArrayList(var0.size());

         for (String var4 : var0) {
            String var5 = var4 == null ? "" : var4;
            boolean var6 = false;

            for (Entry var8 : var1.entrySet()) {
               if (var5.contains((CharSequence)var8.getKey())) {
                  var6 = true;
                  var5 = var5.replace((CharSequence)var8.getKey(), Objects.toString(var8.getValue(), ""));
               }
            }

            if (!var6 || !wc.K(var5).isBlank()) {
               var2.add(var5);
            }
         }

         return var2;
      } else {
         return var0 == null ? new ArrayList<>() : new ArrayList<>(var0);
      }
   }

   public ItemStack LD() {
      ItemStack var1 = new ItemStack(this.dhz);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setDisplayName(this.dhA);
         ti.c(var2);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   public void LE() {
      if (this.dhx.exists()) {
         boolean var1 = this.dhx.delete();
         if (!var1) {
            this.dhv.getLogger().warning("Could not delete config file: " + this.dhx.getName());
         }
      }

      this.rJ();
   }

   public String LF() {
      return this.dhw;
   }

   public String getTitle() {
      return this.title;
   }

   public int getSize() {
      return this.size;
   }

   public Material LG() {
      return this.dhz;
   }

   public String LH() {
      return this.dhA;
   }

   public boolean LI() {
      return this.dhB;
   }

   public Map<String, tc> LJ() {
      return this.dhC;
   }

   public FileConfiguration LK() {
      return this.dhy;
   }

   public File LL() {
      return this.dhx;
   }

   public tc ee(String var1) {
      return this.dhC.get(var1);
   }

   public tc cZ(int var1) {
      for (tc var3 : this.dhC.values()) {
         if (var3.Mp() == var1) {
            return var3;
         }
      }

      return null;
   }

   public void j(String var1, int var2) {
      tc var3 = this.dhC.get(var1);
      if (var3 != null) {
         var3.dd(var2);
      }
   }

   public boolean da(int var1) {
      return this.cZ(var1) != null;
   }

   public void setTitle(String var1) {
      this.title = this.cO(var1);
   }

   public void setSize(int var1) {
      this.size = var1;
   }

   public void ac(Material var1) {
      this.dhz = var1;
   }

   public void ef(String var1) {
      this.dhA = this.cO(var1);
   }

   public void X(boolean var1) {
      this.dhB = var1;
   }

   private String cO(String var1) {
      return wc.cO(var1);
   }

   private String eg(String var1) {
      return wc.eg(var1);
   }

   public void hs() {
      this.rJ();
   }
}
