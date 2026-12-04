package com.sheldera.practicebot.x;

import org.bukkit.event.inventory.InventoryAction;

// $VF: synthetic class
class uW {
   static {
      try {
         dBg[InventoryAction.MOVE_TO_OTHER_INVENTORY.ordinal()] = 1;
      } catch (NoSuchFieldError var15) {
      }

      try {
         dBg[InventoryAction.HOTBAR_SWAP.ordinal()] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         dBg[InventoryAction.COLLECT_TO_CURSOR.ordinal()] = 3;
      } catch (NoSuchFieldError var13) {
      }

      dBf = new int[uP.values().length];

      try {
         dBf[uP.DESPAWN.ordinal()] = 1;
      } catch (NoSuchFieldError var12) {
      }

      try {
         dBf[uP.RESPAWN.ordinal()] = 2;
      } catch (NoSuchFieldError var11) {
      }

      try {
         dBf[uP.NONE.ordinal()] = 3;
      } catch (NoSuchFieldError var10) {
      }

      dBe = new int[uR.values().length];

      try {
         dBe[uR.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError var9) {
      }

      try {
         dBe[uR.BOT.ordinal()] = 2;
      } catch (NoSuchFieldError var8) {
      }

      try {
         dBe[uR.REQUIRED.ordinal()] = 3;
      } catch (NoSuchFieldError var7) {
      }

      dBd = new int[nN.values().length];

      try {
         dBd[nN.CPVP.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         dBd[nN.MACE.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         dBd[nN.CART.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         dBd[nN.UHC.ordinal()] = 4;
      } catch (NoSuchFieldError var3) {
      }

      try {
         dBd[nN.DUMMY.ordinal()] = 5;
      } catch (NoSuchFieldError var2) {
      }

      try {
         dBd[nN.NORMAL.ordinal()] = 6;
      } catch (NoSuchFieldError var1) {
      }
   }
}
