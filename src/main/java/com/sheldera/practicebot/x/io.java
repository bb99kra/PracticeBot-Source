package com.sheldera.practicebot.x;

import com.google.common.io.BaseEncoding;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class io {
   public String bnr;
   public int bns;
   public double cost = -1.0;
   public int delay;
   public int experienceCost = -1;
   public int bnt;
   public int bnu;
   public im bnv;
   public int aEs;
   public List<ItemStack> bnw;
   String key;
   public int aPp;
   boolean bnx;
   public boolean op;
   List<String> bny;
   public boolean bnz;

   public io(
      int var1,
      String var2,
      im var3,
      boolean var4,
      boolean var5,
      int var6,
      List<String> var7,
      int var8,
      int var9,
      int var10,
      int var11,
      double var12,
      int var14,
      List<ItemStack> var15,
      boolean var16
   ) {
      this.aEs = var1;
      this.bnr = var2;
      this.bnv = var3;
      this.bnz = var4;
      this.op = var5;
      this.bns = var6;
      this.bny = var7;
      this.bnu = var9;
      this.aPp = var8;
      this.delay = var10;
      this.bnt = var11;
      this.cost = var12;
      this.experienceCost = var14;
      this.bnw = var15;
      this.bnx = var16;
   }

   public String qq() {
      return this.key != null ? this.key : (this.key = BaseEncoding.base64().encode(this.bnr.getBytes()));
   }

   public void b(NPC var1, Player var2) {
      if (this.bnx && var1.jw() instanceof Player) {
         var2 = (Player)var1.jw();
      }

      lp.a(var1, var2, this.bnr, this.op, this.bnz);
   }
}
