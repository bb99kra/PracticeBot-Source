package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;

public final class td {
   private Material aBB;
   private String name;
   private List<String> dil;
   private Integer div;
   private Boolean diw;
   private Integer dix;
   private List<ItemFlag> dit;

   public td ME() {
      td var1 = new td();
      var1.aBB = this.aBB;
      var1.name = this.name;
      var1.dil = this.dil == null ? null : new ArrayList<>(this.dil);
      var1.div = this.div;
      var1.diw = this.diw;
      var1.dix = this.dix;
      var1.dit = this.dit == null ? null : new ArrayList<>(this.dit);
      return var1;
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

   public Integer MF() {
      return this.div;
   }

   public Boolean MG() {
      return this.diw;
   }

   public Integer MH() {
      return this.dix;
   }

   public List<ItemFlag> MA() {
      return this.dit;
   }

   public void ad(Material var1) {
      this.aBB = var1;
   }

   public void s0(String var1) {
      this.name = var1;
   }

   public void n(List<String> var1) {
      this.dil = var1 == null ? null : new ArrayList<>(var1);
   }

   public void c(Integer var1) {
      this.div = var1 == null ? null : Math.max(1, Math.min(64, var1));
   }

   public void e(Boolean var1) {
      this.diw = var1;
   }

   public void d(Integer var1) {
      this.dix = var1;
   }

   public void o(List<ItemFlag> var1) {
      this.dit = var1 == null ? null : new ArrayList<>(var1);
   }
}
