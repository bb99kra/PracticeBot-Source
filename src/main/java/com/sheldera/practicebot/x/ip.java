package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.bukkit.inventory.ItemStack;

public class ip {
   String bnr;
   int bns;
   double cost = -1.0;
   int delay;
   int experienceCost = -1;
   int bnt;
   int bnu = -1;
   im bnv;
   List<ItemStack> bnw = new ArrayList<>();
   int aPp = -1;
   boolean bnx;
   boolean op;
   List<String> bny = new ArrayList<>();
   boolean bnz;

   public ip(String var1, im var2) {
      this.bnr = var1;
      this.bnv = var2;
   }

   public ip aL(String var1) {
      this.bny.add(var1);
      return this;
   }

   public ip j(List<String> var1) {
      this.bny.addAll(var1);
      return this;
   }

   public io X(int var1) {
      return new io(
         var1,
         this.bnr,
         this.bnv,
         this.bnz,
         this.op,
         this.bns,
         this.bny,
         this.aPp,
         this.bnu,
         this.delay,
         this.bnt,
         this.cost,
         this.experienceCost,
         this.bnw,
         this.bnx
      );
   }

   public ip aM(String var1) {
      this.bnr = var1;
      return this;
   }

   public ip a(Duration var1) {
      return this.Y(lp.a(TimeUnit.SECONDS, var1));
   }

   public ip Y(int var1) {
      this.bns = var1;
      return this;
   }

   public ip r(double var1) {
      this.cost = var1;
      return this;
   }

   public ip b(Duration var1) {
      this.delay = SpigotUtil.toTicks(var1);
      return this;
   }

   public ip Z(int var1) {
      this.experienceCost = var1;
      return this;
   }

   public ip c(Duration var1) {
      return this.aA(lp.a(TimeUnit.SECONDS, var1));
   }

   public ip aA(int var1) {
      this.bnt = var1;
      return this;
   }

   public ip aB(int var1) {
      this.bnu = var1;
      return this;
   }

   public ip k(List<ItemStack> var1) {
      this.bnw = var1;
      return this;
   }

   public ip aC(int var1) {
      this.aPp = var1;
      return this;
   }

   public ip ai(boolean var1) {
      this.bnx = var1;
      return this;
   }

   public ip aj(boolean var1) {
      this.op = var1;
      return this;
   }

   public ip ak(boolean var1) {
      this.bnz = var1;
      return this;
   }
}
