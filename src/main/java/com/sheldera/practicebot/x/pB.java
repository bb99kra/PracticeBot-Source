package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public final class pB {
   private final PracticeBotPlugin cEF;
   private final oE cEG;

   public pB(PracticeBotPlugin var1) {
      this.cEF = var1;
      pR var2 = new pR(var1);
      this.cEG = new oE(var1, var2);
   }

   public void h(Player var1, nM var2) {
      if (var1 != null && var2 != null) {
         this.cEF.BE().Cn().d(var1, var2);
      }
   }

   public void i(Player var1, nM var2) {
      if (var1 != null) {
         ud var3 = uk.Oa().at(var1);
         if (var3 != null) {
            this.cEG.c(var3.mY(), var1);
         }
      }
   }

   public void i(ud var1, Player var2, nM var3) {
      if (var1 != null && var2 != null) {
         this.cEG.g(var1, var2);
      }
   }

   public void cw(int var1) {
      this.cEG.cw(var1);
   }

   public void b(ud var1, Player var2, UUID var3, Location var4, long var5) {
      this.cEG.b(var1, var2, var3, var4, var5);
   }

   public void shutdown() {
      this.cEG.Dh();
   }

   public void c(ud var1, Player var2, Player var3, nM var4, long var5) {
      this.cEG.b(var1, var2, var3, var4, var5);
   }
}
