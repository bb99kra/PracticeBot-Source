package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.SitTrait;
import com.sheldera.nexusnpc.core.trait.SleepTrait;
import com.sheldera.nexusnpc.core.trait.SneakTrait;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Supplier;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;

public enum lh {
   ARM_SWING,
   ARM_SWING_OFFHAND,
   CRIT,
   EAT_FOOD,
   HURT,
   LEAVE_BED,
   MAGIC_CRIT,
   SIT,
   SLEEP,
   SNEAK,
   START_ELYTRA,
   START_USE_MAINHAND_ITEM,
   START_USE_OFFHAND_ITEM,
   STOP_ELYTRA,
   STOP_SITTING,
   STOP_SLEEPING,
   STOP_SNEAKING,
   STOP_USE_ITEM;

   private static final Set<Material> BAD_ITEMS_TO_USE = EnumSet.noneOf(Material.class);

   public void play(Player var1) {
      this.play(var1, 64);
   }

   public void play(Player var1, int var2) {
      this.play(var1, () -> Lists.newArrayList(NexusCoreAPI.ii().b(var1.getLocation(), var2)));
   }

   public void play(Player var1, Iterable<Player> var2) {
      this.play(var1, () -> var2);
   }

   public void play(Player var1, Player var2) {
      this.play(var1, () -> ImmutableList.of(var2));
   }

   public void play(Player var1, Supplier<Iterable<Player>> var2) {
      if (this == SNEAK) {
         if (var1 instanceof hz) {
            ((hz)var1).getNPC().l(SneakTrait.class).setSneaking(true);
            return;
         }
      } else if (this == STOP_SNEAKING) {
         if (var1 instanceof hz) {
            ((hz)var1).getNPC().l(SneakTrait.class).setSneaking(false);
            return;
         }
      } else {
         if (this == SIT) {
            if (var1 instanceof hz) {
               ((hz)var1).getNPC().l(SitTrait.class).setSitting(var1.getLocation());
               return;
            }

            var1.setMetadata($e$0, new FixedMetadataValue(NexusCoreAPI.im(), true));
            NPC var6 = NexusCoreAPI.ip().a(EntityType.ARMOR_STAND, "");
            var6.l(ArmorStandTrait.class).setAsPointEntity();
            var6.i(var1.getLocation());
            new li(this, var6, var1).a(NexusCoreAPI.im(), var6.jw(), null, 0L, 1L);
            return;
         }

         if (this == STOP_SITTING) {
            if (var1 instanceof hz) {
               ((hz)var1).getNPC().l(SitTrait.class).setSitting(null);
               return;
            }

            var1.setMetadata($e$0, new FixedMetadataValue(NexusCoreAPI.im(), false));
            lc.mount(var1, null);
            return;
         }

         if (this == SLEEP) {
            if (var1 instanceof hz) {
               ((hz)var1).getNPC().l(SleepTrait.class).setSleeping(var1.getLocation());
            } else {
               lc.sleep(var1, true);
            }

            return;
         }

         if (this == STOP_SLEEPING) {
            if (var1 instanceof hz) {
               ((hz)var1).getNPC().l(SleepTrait.class).setSleeping(null);
            } else {
               lc.sleep(var1, false);
            }

            return;
         }

         if (this == STOP_USE_ITEM || this == START_USE_MAINHAND_ITEM || this == START_USE_OFFHAND_ITEM) {
            lc.playAnimation(this, var1, (Iterable<Player>)var2.get());
            if (var1.hasMetadata($e$1)) {
               SchedulerTask var3 = (SchedulerTask)var1.getMetadata($e$1).get(0).value();
               var3.cancel();
               var1.removeMetadata($e$1, NexusCoreAPI.im());
            }

            if (this == STOP_USE_ITEM) {
               return;
            }

            ItemStack var5 = this == START_USE_MAINHAND_ITEM ? var1.getItemInHand() : var1.getInventory().getItemInOffHand();
            if (var5 != null && BAD_ITEMS_TO_USE.contains(var5.getType()) && var1.hasMetadata($e$2)) {
               int var4 = var1.getMetadata($e$2).get(0).asInt();
               new lj(this, var1, var2).a(NexusCoreAPI.im(), var1, null, Math.max(0, var4 + 1), Math.max(1, var4 + 1));
            }

            return;
         }
      }

      lc.playAnimation(this, var1, (Iterable<Player>)var2.get());
   }

   static {
      try {
         BAD_ITEMS_TO_USE.add(Material.valueOf($e$15));
      } catch (IllegalArgumentException var1) {
      }
   }
}
