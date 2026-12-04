package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.entity.Player;

final class oz {
   private final PracticeBotPlugin cxg;
   private final AtomicBoolean cxh = new AtomicBoolean();
   private volatile oA cxi;
   private volatile boolean cxj;

   oz(PracticeBotPlugin var1) {
      this.cxg = var1;
   }

   void a(Player var1, String var2, os var3, boolean var4) {
      this.a(var1, var2, var3, var4, false);
   }

   void i(Player var1, String var2) {
      this.a(var1, var2, null, true, true);
   }

   void b(Player var1, String var2, os var3, boolean var4) {
      this.i(var1, var2);
      this.a(var1, var2, var3, var4);
   }

   private void a(Player var1, String var2, os var3, boolean var4, boolean var5) {
      if (!this.cxj && var1 != null) {
         try {
            oA var6 = this.cxi;
            if (var6 == null) {
               synchronized (this) {
                  var6 = this.cxi;
                  if (var6 == null) {
                     var6 = oA.be(var1);
                     this.cxi = var6;
                  }
               }
            }

            Object var7 = var5 ? var6.dj(var2) : var6.a(var2, var3, var4);
            var6.sendPacket(var1, var7);
         } catch (RuntimeException | ReflectiveOperationException var10) {
            this.cxj = true;
            if (this.cxh.compareAndSet(false, true)) {
               this.cxg.getLogger().warning("Folia nameplate packet support is unavailable: " + var10.getClass().getSimpleName() + ": " + var10.getMessage());
            }
         }
      }
   }
}
