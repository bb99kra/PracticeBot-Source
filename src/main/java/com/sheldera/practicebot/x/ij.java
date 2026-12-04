package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachment;

public class ij implements Runnable {
   boolean bnm;

   public ij(CommandTrait var1, im var2, Player var3) {
      this.bnn = var2;
      this.bno = var3;
      this.bnp = var1;
   }

   @Override
   public void run() {
      ArrayList var1 = Lists.newArrayList(Iterables.filter(this.bnp.commands.values(), var1x -> var1x.bnv == var0 || var1x.bnv == im.BOTH));
      if (this.bnp.executionMode == il.RANDOM) {
         if (var1.size() > 0) {
            this.a(this.bno, this.bnn, (io)var1.get(lp.sW().nextInt(var1.size())));
         }
      } else {
         int var2 = -1;
         if (this.bnp.executionMode == il.SEQUENTIAL || this.bnp.executionMode == il.CYCLE) {
            var1.sort(Comparator.comparing(var0 -> var0.aEs));
            var2 = var1.size() > 0 ? ((io)var1.get(var1.size() - 1)).aEs : -1;
         }

         if (this.bnp.executionMode == il.LINEAR) {
            this.bnp.executionErrors.put(this.bno.getUniqueId().toString(), EnumSet.noneOf(ik.class));
         }

         for (io var4 : var1) {
            ir var5 = null;
            if (this.bnp.executionMode == il.CYCLE && var4.aEs <= this.bnp.lastUsedId) {
               if (this.bnp.lastUsedId != var2) {
                  continue;
               }

               this.bnp.lastUsedId = -1;
            }

            if (this.bnp.executionMode == il.SEQUENTIAL && (var5 = this.bnp.playerTracking.get(this.bno.getUniqueId())) != null) {
               if (var5.lastUsedHand != this.bnn) {
                  var5.lastUsedHand = this.bnn;
                  var5.lastUsedId = -1;
               }

               if (var4.aEs <= var5.lastUsedId) {
                  if (var5.lastUsedId != var2) {
                     continue;
                  }

                  var5.lastUsedId = -1;
               }
            }

            this.a(this.bno, this.bnn, var4);
            if (this.bnp.executionMode == il.SEQUENTIAL || this.bnp.executionMode == il.CYCLE || this.bnm) {
               break;
            }
         }
      }
   }

   private void a(Player var1, im var2, io var3) {
      Runnable var4 = () -> {
         ir var4x = this.bnp.playerTracking.get(var1.getUniqueId());
         if (var4x == null && (this.bnp.executionMode == il.SEQUENTIAL || ir.b(var3))) {
            this.bnp.playerTracking.put(var1.getUniqueId(), var4x = new ir());
         }

         jQ var5 = null;
         if (!this.bnm) {
            var5 = this.bnp.chargeCommandCosts(var1, var2, var3);
            if (!var5.rx()) {
               this.bnm = true;
               return;
            }
         }

         if (var4x == null || var4x.a(this.bnp, var1, var2, var3)) {
            if (!this.bnm) {
               var5.run();
            }

            if (this.bnp.temporaryPermissions.size() > 0) {
               PermissionAttachment var6 = var1.addAttachment(NexusCoreAPI.im());
               if (var6 != null) {
                  for (String var8 : this.bnp.temporaryPermissions) {
                     var6.setPermission(var8, true);
                  }

                  var3.b(CommandTrait.access$000(this.bnp), var1);
                  if (this.bnp.temporaryPermissionsDuration <= 0) {
                     var6.remove();
                  } else {
                     NexusCoreAPI.in().a(var1, var6::remove, (long)this.bnp.temporaryPermissionsDuration);
                  }

                  return;
               }
            }

            var3.b(CommandTrait.access$100(this.bnp), var1);
         }
      };
      if (var3.delay <= 0) {
         var4.run();
      } else {
         NexusCoreAPI.in().a(var1, var4, (long)var3.delay);
      }
   }
}
