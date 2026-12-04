package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

public class hM {
   public static ExpressionScope av(NPC var0) {
      ExpressionScope var1 = new ExpressionScope();
      var1.a(bkI, var0::mY);
      var1.a(bkJ, var0::mX);
      var1.a(bkK, () -> var0.iE().toString());
      var1.a(bkL, var0::nv);
      var1.a(bkM, var0::nt);
      var1.a(bkN, var0::ns);
      var1.a(bkO, () -> {
         Location var1x = var0.nr();
         return var1x != null ? var1x.getX() : 0.0;
      });
      var1.a(bkP, () -> {
         Location var1x = var0.nr();
         return var1x != null ? var1x.getY() : 0.0;
      });
      var1.a(bkQ, () -> {
         Location var1x = var0.nr();
         return var1x != null ? var1x.getZ() : 0.0;
      });
      var1.a(bkR, () -> {
         Location var1x = var0.nr();
         return var1x != null ? var1x.getYaw() : 0.0F;
      });
      var1.a(bkS, () -> {
         Location var1x = var0.nr();
         return var1x != null ? var1x.getPitch() : 0.0F;
      });
      var1.a(bkT, () -> {
         Entity var1x = var0.jw();
         return var1x instanceof LivingEntity ? ((LivingEntity)var1x).getHealth() : 0;
      });
      var1.a(bkU, () -> {
         Entity var1x = var0.jw();
         return var1x instanceof LivingEntity ? ((LivingEntity)var1x).getMaxHealth() : 0;
      });
      var1.a(bkV, () -> {
         Entity var1x = var0.jw();
         return var1x != null ? var1x.getVelocity().getX() : 0.0;
      });
      var1.a(bkW, () -> {
         Entity var1x = var0.jw();
         return var1x != null ? var1x.getVelocity().getY() : 0.0;
      });
      var1.a(bkX, () -> {
         Entity var1x = var0.jw();
         return var1x != null ? var1x.getVelocity().getZ() : 0.0;
      });
      var1.a(bkY, () -> {
         EntityTarget var1x = var0.jn().iJ();
         return var1x != null && var1x.getTarget() != null && var1x.getTarget().isValid();
      });
      var1.a(bkZ, () -> {
         EntityTarget var1x = var0.jn().iJ();
         return var1x != null && var1x.getTarget() != null ? var1x.getTarget().getLocation().getX() : 0;
      });
      var1.a(bla, () -> {
         EntityTarget var1x = var0.jn().iJ();
         return var1x != null && var1x.getTarget() != null ? var1x.getTarget().getLocation().getY() : 0;
      });
      var1.a(blb, () -> {
         EntityTarget var1x = var0.jn().iJ();
         return var1x != null && var1x.getTarget() != null ? var1x.getTarget().getLocation().getZ() : 0;
      });
      var1.a(blc, () -> {
         EntityTarget var1x = var0.jn().iJ();
         if (var1x != null && var1x.getTarget() != null) {
            Location var2 = var0.nr();
            if (var2 != null) {
               return var2.distance(var1x.getTarget().getLocation());
            }
         }

         return Double.MAX_VALUE;
      });
      var1.a(bld, () -> {
         EntityTarget var1x = var0.jn().iJ();
         return var1x != null && var1x.getTarget() instanceof LivingEntity ? ((LivingEntity)var1x.getTarget()).getHealth() : 0;
      });
      var1.a(ble, var0.jn()::isNavigating);
      var1.a(blf, var0.jn()::iH);
      var1.a(blg, () -> var0.nv() ? var0.jw().getNearbyEntities(10.0, 10.0, 10.0).size() : 0);
      var1.a(blh, () -> NexusCoreAPI.ii().b(var0.nr(), 20.0).iterator().hasNext());
      var1.a(bli, () -> {
         Location var1x = var0.nr();
         double var2 = Double.MAX_VALUE;

         for (Entity var5 : NexusCoreAPI.ii().b(var1x, 20.0)) {
            double var6 = var1x.distance(var5.getLocation());
            if (var6 < var2) {
               var2 = var6;
            }
         }

         return var2 < Double.MAX_VALUE ? var2 : 0.0;
      });
      return var1;
   }
}
