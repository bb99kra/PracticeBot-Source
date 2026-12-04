package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;

public class tc {
   private final String dij;
   private int dik;
   private Material aBB;
   private String name;
   private List<String> dil;
   private int dim;
   private boolean din;
   private String dio;
   private String tY;
   private String dip;
   private float diq;
   private float dir;
   private int dis;
   private List<ItemFlag> dit;
   private Map<String, String> diu;
   private Map<String, td> deA;

   public tc(String var1) {
      this.dij = var1;
      this.dik = 0;
      this.aBB = Material.STONE;
      this.name = "&fItem";
      this.dil = new ArrayList<>();
      this.dim = 1;
      this.din = false;
      this.dio = "none";
      this.tY = null;
      this.dip = null;
      this.diq = 0.8F;
      this.dir = 1.1F;
      this.dis = -1;
      this.dit = new ArrayList<>();
      this.diu = new HashMap<>();
      this.deA = new LinkedHashMap<>();
   }

   public tc Mo() {
      tc var1 = new tc(this.dij);
      var1.dik = this.dik;
      var1.aBB = this.aBB;
      var1.name = this.name;
      var1.dil = new ArrayList<>(this.dil);
      var1.dim = this.dim;
      var1.din = this.din;
      var1.dio = this.dio;
      var1.tY = this.tY;
      var1.dip = this.dip;
      var1.diq = this.diq;
      var1.dir = this.dir;
      var1.dis = this.dis;
      var1.dit = new ArrayList<>(this.dit);
      var1.diu = new HashMap<>(this.diu);

      for (Entry var3 : this.deA.entrySet()) {
         var1.deA.put((String)var3.getKey(), ((td)var3.getValue()).ME());
      }

      return var1;
   }

   public tc et(String var1) {
      tc var2 = this.Mo();
      if (var1 == null) {
         return var2;
      } else {
         td var3 = this.deA.get(ev(var1));
         if (var3 == null) {
            return var2;
         } else {
            if (var3.Mq() != null) {
               var2.ad(var3.Mq());
            }

            if (var3.jx() != null) {
               var2.s0(var3.jx());
            }

            if (var3.Mr() != null) {
               var2.n(var3.Mr());
            }

            if (var3.MF() != null) {
               var2.de(var3.MF());
            }

            if (var3.MG() != null) {
               var2.Y(var3.MG());
            }

            if (var3.MH() != null) {
               var2.df(var3.MH());
            }

            if (var3.MA() != null) {
               var2.o(var3.MA());
            }

            return var2;
         }
      }
   }

   public td eu(String var1) {
      return var1 == null ? null : this.deA.get(ev(var1));
   }

   public void b(String var1, td var2) {
      if (var1 != null && !var1.isBlank() && var2 != null) {
         this.deA.put(ev(var1), var2);
      }
   }

   private static String ev(String var0) {
      return var0.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
   }

   public String getKey() {
      return this.dij;
   }

   public int Mp() {
      return this.dik;
   }

   public Material Mq() {
      return this.aBB;
   }

   public String jx() {
      return this.name;
   }

   public List<String> Mr() {
      return this.dil;
   }

   public int Ms() {
      return this.dim;
   }

   public boolean Mt() {
      return this.din;
   }

   public String Mu() {
      return this.dio;
   }

   public String Mv() {
      return this.tY;
   }

   public String Mw() {
      return this.dip;
   }

   public float Mx() {
      return this.diq;
   }

   public float My() {
      return this.dir;
   }

   public int Mz() {
      return this.dis;
   }

   public List<ItemFlag> MA() {
      return this.dit;
   }

   public Map<String, String> MB() {
      return this.diu;
   }

   public Map<String, td> MC() {
      return Collections.unmodifiableMap(this.deA);
   }

   public void dd(int var1) {
      this.dik = var1;
   }

   public void ad(Material var1) {
      this.aBB = var1;
   }

   public void s0(String var1) {
      this.name = var1;
   }

   public void n(List<String> var1) {
      this.dil = (List<String>)(var1 != null ? var1 : new ArrayList<>());
   }

   public void de(int var1) {
      this.dim = Math.max(1, Math.min(64, var1));
   }

   public void Y(boolean var1) {
      this.din = var1;
   }

   public void ew(String var1) {
      this.dio = var1 != null ? var1 : "none";
   }

   public void aO(String var1) {
      this.tY = var1;
   }

   public void ex(String var1) {
      this.dip = var1;
   }

   public void t(float var1) {
      this.diq = Math.max(0.0F, Math.min(4.0F, var1));
   }

   public void u(float var1) {
      this.dir = Math.max(0.5F, Math.min(2.0F, var1));
   }

   public void df(int var1) {
      this.dis = var1;
   }

   public void o(List<ItemFlag> var1) {
      this.dit = (List<ItemFlag>)(var1 != null ? var1 : new ArrayList<>());
   }

   public void g(Map<String, String> var1) {
      this.diu = (Map<String, String>)(var1 != null ? var1 : new HashMap<>());
   }

   public void h(Map<String, td> var1) {
      this.deA = new LinkedHashMap<>();
      if (var1 != null) {
         for (Entry var3 : var1.entrySet()) {
            this.b((String)var3.getKey(), (td)var3.getValue());
         }
      }
   }

   public void ey(String var1) {
      this.dil.add(var1);
   }

   public void dg(int var1) {
      if (var1 >= 0 && var1 < this.dil.size()) {
         this.dil.remove(var1);
      }
   }

   public void MD() {
      this.dil.clear();
   }

   public void a(ItemFlag var1) {
      if (!this.dit.contains(var1)) {
         this.dit.add(var1);
      }
   }

   public void b(ItemFlag var1) {
      this.dit.remove(var1);
   }

   @Override
   public String toString() {
      return "GuiItem{key='" + this.dij + "', slot=" + this.dik + ", material=" + this.aBB + ", name='" + this.name + "', action='" + this.dio + "'}";
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         tc var2 = (tc)var1;
         return Objects.equals(this.dij, var2.dij);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.dij);
   }
}
