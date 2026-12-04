package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class qW {
   private final PracticeBotPlugin cMb;
   private final rl cMc;

   public qW(PracticeBotPlugin var1) {
      this.cMb = var1;
      this.cMc = new rl(var1);
   }

   public void b(ud var1, Player var2, Player var3, nM var4) {
      if (this.cMb.Bf()) {
         this.cMc.b(var1, var2, var3, var4);
      }
   }

   public void a(ud var1, Player var2, Player var3) {
      if (this.cMb.Bf()) {
         nM var4 = var1 == null ? null : var1.ah(nM.class);
         this.cMc.a(var1, var2, var3, var4 == null ? null : var4.wQ());
      }
   }

   public void b(ud var1, Player var2, Player var3) {
      if (this.cMb.Bf()) {
         nM var4 = var1 == null ? null : var1.ah(nM.class);
         this.cMc.b(var1, var2, var3, var4 == null ? null : var4.wQ());
      }
   }

   public void n0(Player var1) {
      if (this.cMb.Bf()) {
         this.cMc.n0(var1);
      }
   }

   public void r(Player var1, Player var2) {
      if (this.cMb.Bf()) {
         this.cMc.r(var1, var2);
      }
   }

   public float[] n1(Player var1) {
      return this.cMc.n1(var1);
   }

   public void o0(Player var1) {
      this.cMc.o0(var1);
   }

   public void o1(Player var1) {
      this.cMc.o1(var1);
   }

   public void ai(Location var1) {
      if (this.cMb.Bf()) {
         this.cMc.ai(var1);
      }
   }

   public Location p0(Player var1) {
      return !this.cMb.Bf() ? null : this.cMc.p0(var1);
   }

   public Location c(Player var1, UUID var2) {
      return !this.cMb.Bf() ? null : this.cMc.c(var1, var2);
   }

   public boolean a(Location var1, UUID var2) {
      return this.cMb.Bf() && this.cMc.a(var1, var2);
   }

   public void HY() {
      this.cMc.HY();
   }

   public void r(Player var1, nM var2) {
      if (this.cMb.Bf()) {
         this.cMc.r(var1, var2);
      }
   }

   public void s(Player var1, nM var2) {
      this.cMc.s(var1, var2);
   }

   public void al(UUID var1) {
      this.cMc.al(var1);
   }

   public void am(UUID var1) {
      this.cMc.am(var1);
   }
}
