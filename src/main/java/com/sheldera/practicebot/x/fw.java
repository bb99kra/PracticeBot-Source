package com.sheldera.practicebot.x;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public final class fw extends gh {
   private fD ajV;

   @Override
   public void onEnable() {
      super.onEnable();
      if (this.isEnabled()) {
         this.ajV = new fD(this);
         this.ajV.fR();
      }
   }

   @Override
   public void onDisable() {
      if (this.ajV != null) {
         this.ajV.fQ();
         this.ajV = null;
      }

      super.onDisable();
   }

   @Override
   protected int hw() {
      return this.ajV == null ? 0 : this.ajV.hz();
   }

   void hx() {
      if (this.ajV != null) {
         this.ajV.hx();
      }
   }

   @Override
   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      if (this.ajV != null) {
         Boolean var5 = this.ajV.b(var1, var2, var3, var4);
         if (var5 != null) {
            return var5;
         }
      }

      return super.onCommand(var1, var2, var3, var4);
   }
}
