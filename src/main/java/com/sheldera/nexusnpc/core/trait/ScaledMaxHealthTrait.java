package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCDamageEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.bukkit.Registry;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;

@TraitName("scaledhealthtrait")
public class ScaledMaxHealthTrait extends Trait {
   @Persist
   private Double maxHealth;
   private static int MAX_VALUE = 2048;
   private static boolean SUPPORTS_ATTRIBUTES = true;

   public ScaledMaxHealthTrait() {
      super($e$0);
   }

   public Double getMaxHealth() {
      return this.maxHealth;
   }

   @TraitEventHandler(
      nO = @EventHandler(
         priority = EventPriority.LOWEST,
         ignoreCancelled = true
      )
   )
   public void onDamage(NPCDamageEvent var1) {
      if (this.maxHealth != null && !(this.npc.jw() instanceof LivingEntity)) {
         var1.setCancelled(true);
         LivingEntity var2 = (LivingEntity)this.npc.jw();
         var2.setHealth(
            new BigDecimal(var2.getHealth() - Math.min(this.maxHealth, (double)MAX_VALUE) / var1.lj()).setScale(0, RoundingMode.HALF_DOWN).doubleValue()
         );
      }
   }

   @Override
   public void onSpawn() {
      if (this.maxHealth != null && this.npc.jw() instanceof LivingEntity) {
         if (SUPPORTS_ATTRIBUTES) {
            ((LivingEntity)this.npc.jw()).getAttribute(SpigotUtil.a(Registry.ATTRIBUTE, $e$1, $e$2)).setBaseValue(Math.min((double)MAX_VALUE, this.maxHealth));
         } else {
            ((LivingEntity)this.npc.jw()).setMaxHealth(this.maxHealth);
         }
      }
   }

   public void setMaxHealth(Double var1) {
      this.maxHealth = var1;
   }

   static {
      try {
         Class.forName($e$3);
      } catch (ClassNotFoundException var1) {
         SUPPORTS_ATTRIBUTES = false;
      }
   }
}
