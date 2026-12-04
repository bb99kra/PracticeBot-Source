package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InjectContext;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.MenuSlots;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import java.util.function.Function;
import org.bukkit.Material;
import org.bukkit.event.Event.Result;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "NPC Equipment",
   mn = InventoryType.CHEST,
   mk = {3, 9}
)
@MenuSlots(
   mA = {@MenuSlot(
      lX = {0, 0},
      my = Material.DIAMOND_SWORD,
      mx = "Place in hand item below",
      mv = 1
   ), @MenuSlot(
      lX = {0, 1},
      mw = {"SHIELD", "BARRIER", "FIRE"},
      mx = "Place offhand item below",
      mv = 1
   ), @MenuSlot(
      lX = {0, 2},
      my = Material.DIAMOND_HELMET,
      mx = "Place helmet below",
      mv = 1
   ), @MenuSlot(
      lX = {0, 3},
      my = Material.DIAMOND_CHESTPLATE,
      mx = "Place chestplate below",
      mv = 1
   ), @MenuSlot(
      lX = {0, 4},
      my = Material.DIAMOND_LEGGINGS,
      mx = "Place leggings below",
      mv = 1
   ), @MenuSlot(
      lX = {0, 5},
      my = Material.DIAMOND_BOOTS,
      mx = "Place boots below",
      mv = 1
   ), @MenuSlot(
      lX = {0, 6},
      my = Material.ELYTRA,
      mx = "Place body item below",
      mv = 1
   ), @MenuSlot(
      lX = {0, 7},
      my = Material.SADDLE,
      mx = "Place saddle item below",
      mv = 1
   )}
)
@MenuPattern(
   mr = {0, 8},
   ms = {@MenuSlot(
      mz = 'x',
      mw = {"BARRIER", "FIRE"},
      mm = "<4>Unused"
   )},
   value = "x\nx\nx"
)
public class gV extends InventoryMenuPage {
   @InjectContext
   private NPC npc;

   @Override
   public void a(MenuContext var1) {
      Equipment var2 = this.npc.l(Equipment.class);
      Equipment$EquipmentSlot[] var3 = new Equipment$EquipmentSlot[]{
         Equipment$EquipmentSlot.HAND,
         Equipment$EquipmentSlot.OFF_HAND,
         Equipment$EquipmentSlot.HELMET,
         Equipment$EquipmentSlot.CHESTPLATE,
         Equipment$EquipmentSlot.LEGGINGS,
         Equipment$EquipmentSlot.BOOTS,
         Equipment$EquipmentSlot.BODY,
         Equipment$EquipmentSlot.SADDLE
      };

      for (int var4 = 0; var4 < var3.length; var4++) {
         Equipment$EquipmentSlot var5 = var3[var4];
         var1.K(9 + var4).c(var2.get(var5));
         if (var2.getCosmetic(var5) != null) {
            var1.K(18 + var4).c(var2.getCosmetic(var5));
         } else {
            var1.K(18 + var4).c(lp.c(lp.c(bfB, bfC), bfD, bfE));
         }

         Function var6 = var0 -> true;
         switch (var5) {
            case BOOTS:
            case LEGGINGS:
               var6 = var1x -> lp.a(var1x, var5) || var1x.getType().name().endsWith(var5.name());
               break;
            case CHESTPLATE:
               var6 = var1x -> lp.a(var1x, var5) || var1x.getType() == Material.ELYTRA || var1x.getType().name().endsWith(var5.name());
         }

         Function var7 = var6;
         var1.K(9 + var4).a(var3x -> this.a(var5, var3x, var7));
         var1.K(18 + var4).a(var3x -> this.b(var5, var3x, var7));
      }
   }

   private void a(Equipment$EquipmentSlot var1, NexusInventoryClickEvent var2, Function<ItemStack, Boolean> var3) {
      ItemStack var4 = var2.mH();
      if (!var2.isCancelled() && (var4.getType() == Material.AIR || (Boolean)var3.apply(var4))) {
         this.npc.l(Equipment.class).set(var1, var4);
      } else {
         var2.setResult(Result.DENY);
      }
   }

   private void b(Equipment$EquipmentSlot var1, NexusInventoryClickEvent var2, Function<ItemStack, Boolean> var3) {
      if (var2.mF().getType() == Material.AIR) {
         if (var2.mE().getType() == lp.c(bfB, bfC)) {
            var2.setCurrentItem(null);
            this.npc.l(Equipment.class).setCosmetic(var1, new ItemStack(Material.AIR, 1));
         } else if (var2.getCurrentItem() == null) {
            var2.setCurrentItem(lp.c(lp.c(bfB, bfC), bfD, bfE));
            this.npc.l(Equipment.class).setCosmetic(var1, null);
         } else if (var2.getCurrentItem() != null) {
            this.npc.l(Equipment.class).setCosmetic(var1, new ItemStack(Material.AIR, 1));
            return;
         }

         var2.setResult(Result.DENY);
      } else {
         ItemStack var4 = var2.mH();
         if (!var2.isCancelled() && (var4.getType() == Material.AIR || (Boolean)var3.apply(var4))) {
            this.npc.l(Equipment.class).setCosmetic(var1, var4);
         } else {
            var2.setResult(Result.DENY);
         }
      }
   }
}
