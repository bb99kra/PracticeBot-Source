package com.sheldera.nexusnpc.api.gui;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

public class InventoryMenu implements Runnable, Listener {
   private final List<Runnable> aBN = new ArrayList<>();
   private boolean aBO;
   private boolean aBP;
   private HumanEntity aBQ;
   private InventoryMenu$PageContext aBR;
   private final Deque<InventoryMenu$PageContext> aBS = Queues.newArrayDeque();
   private boolean aBT;
   private Collection<SpigotUtil$InventoryViewAPI> aBU = new ArrayList<>();
   private static final Map<Class<? extends InventoryMenuPage>, InventoryMenu$InventoryMenuInfo> aBV = new WeakHashMap<>();

   public InventoryMenu(InventoryMenu$InventoryMenuInfo var1, InventoryMenuPage var2) {
      this.a(var1, var2, new HashMap<>());
   }

   private InventoryMenu(InventoryMenu$InventoryMenuInfo var1, Map<String, Object> var2) {
      this.a(var1, var1.md(), var2);
   }

   private boolean a(InventoryAction var1, InventoryAction[] var2) {
      for (InventoryAction var6 : var2) {
         if (var1 == var6) {
            return true;
         }
      }

      return var2.length == 0;
   }

   private void e(Runnable var1) {
      this.aBN.add(var1);
   }

   public void close() {
      HandlerList.unregisterAll(this);
      this.aBO = true;
      this.f(() -> {
         for (SpigotUtil$InventoryViewAPI var2 : this.aBU) {
            if (this.aBR != null) {
               this.aBR.aCp.a(var2.le());
            }

            var2.close();
         }

         this.aBU.clear();
         this.aBO = false;
      });
   }

   public void b(HumanEntity var1) {
      this.aBO = true;
      this.f(() -> {
         Iterator var2 = this.aBU.iterator();

         while (var2.hasNext()) {
            SpigotUtil$InventoryViewAPI var3 = (SpigotUtil$InventoryViewAPI)var2.next();
            if (var3.le() == var1) {
               var3.close();
               var2.remove();
            }
         }

         this.aBO = false;
      });
   }

   private InventoryMenuSlot a(int var1, MenuSlot var2) {
      InventoryMenuSlot var3 = this.aBR.aBH.K(var1);
      var3.a(var2);
      return var3;
   }

   private InventoryMenuTransition a(int var1, MenuTransition var2) {
      return new InventoryMenuTransition(this.aBR.aBH.K(var1), var2.mC());
   }

   private int a(InventoryType var1, int[] var2) {
      switch (var1) {
         case CHEST:
            int var3 = var2[0] * var2[1];
            if (var3 % 9 != 0) {
               var3 += 9 - var3 % 9;
            }

            var2[0] = Math.min(54, var3) / 9;
            var2[1] = 9;
            return Math.max(9, Math.min(54, var3));
         case ANVIL:
         case BLAST_FURNACE:
         case CARTOGRAPHY:
         case FURNACE:
         case GRINDSTONE:
         case SMITHING:
         case SMOKER:
            var2[0] = 0;
            var2[1] = 3;
            return 3;
         case BARREL:
         case ENDER_CHEST:
         case SHULKER_BOX:
            var2[0] = 3;
            var2[1] = 9;
            return 27;
         case BEACON:
         case LECTERN:
            var2[0] = 0;
            var2[1] = 1;
            return 1;
         case BREWING:
         case HOPPER:
            var2[0] = 0;
            var2[1] = 5;
            return 5;
         case DISPENSER:
         case DROPPER:
            var2[0] = 0;
            var2[1] = 9;
            return 9;
         case ENCHANTING:
         case STONECUTTER:
            var2[0] = 0;
            var2[1] = 2;
            return 2;
         case LOOM:
            var2[0] = 0;
            var2[1] = 4;
            return 4;
         case PLAYER:
            var2[0] = 4;
            var2[1] = 9;
            return 41;
         case WORKBENCH:
            var2[0] = 0;
            var2[1] = 10;
            return 10;
         default:
            throw new UnsupportedOperationException();
      }
   }

   private void a(InventoryClickEvent var1) {
      Inventory var2 = var1.getClickedInventory() != null ? var1.getClickedInventory() : var1.getInventory();
      if (var1.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
         if (this.aBU.stream().anyMatch(var1x -> var1.getWhoClicked().equals(var1x.le()))) {
            var1.setCancelled(true);
            Object var3 = var1.getInventory() == var1.getClickedInventory() ? var1.getWhoClicked().getInventory() : this.aBR.aBH.getInventory();
            boolean var4 = var3 == this.aBR.aBH.getInventory();
            this.a(var1, (Inventory)var3, var4);
         }
      } else if (this.c(var2)) {
         switch (var1.getAction()) {
            case COLLECT_TO_CURSOR:
            case DROP_ONE_SLOT:
            case DROP_ALL_SLOT:
               var1.setCancelled(true);
            case DROP_ONE_CURSOR:
            case DROP_ALL_CURSOR:
            case UNKNOWN:
               return;
            default:
               if (var1.getSlot() >= 0) {
                  this.b(new NexusInventoryClickEvent(var1, -1));
               }
         }
      }
   }

   private void b(NexusInventoryClickEvent var1) {
      InventoryMenuSlot var2 = this.aBR.aBH.K(var1.getSlot());
      InventoryMenu$PageContext var3 = this.aBR;
      var2.c(var1);
      var3.aCp.a(var2, var1);
      if (var3 != this.aBR) {
         var1.setCancelled(true);
      }

      if (!var1.isCancelled()) {
         for (InventoryMenuTransition var7 : this.aBR.aCr) {
            Class var8 = var7.a(var2);
            if (var8 != null) {
               var1.setCancelled(true);
               this.e(var8);
               break;
            }
         }
      }
   }

   private void a(InventoryClickEvent var1, Inventory var2, boolean var3) {
      if (var1.getCurrentItem() != null) {
         int var4 = var1.getCurrentItem().getAmount();
         ItemStack var5 = new ItemStack(var1.getCurrentItem().clone());
         ItemStack[] var6 = var2.getContents();
         InventoryMenu$PageContext var7 = this.aBR;

         for (int var8 = 0; var8 < var6.length && var7 == this.aBR; var8++) {
            if (var6[var8] == null || var6[var8].getType() == Material.AIR) {
               var5.setAmount(var4);
               if (var3) {
                  var1.getView().setCursor(var5);
               }

               NexusInventoryClickEvent var12 = new NexusInventoryClickEvent(
                  new InventoryClickEvent(
                     var1.getView(),
                     var1.getSlotType(),
                     var3 ? var8 : var1.getRawSlot(),
                     var1.getClick(),
                     var3 ? InventoryAction.PLACE_ALL : InventoryAction.PICKUP_ALL
                  ),
                  -1
               );
               this.b(var12);
               if (var3) {
                  var1.getView().setCursor(null);
               }

               if (!var12.isCancelled()) {
                  var2.setItem(var8, var5);
                  var1.setCurrentItem(null);
                  break;
               }

               if (!var3) {
                  break;
               }
            } else if (var6[var8].isSimilar(var1.getCurrentItem())) {
               ItemStack var9 = var6[var8].clone();
               var5.setAmount(Math.min(var4, var9.getType().getMaxStackSize() - var9.getAmount()));
               InventoryAction var10;
               if (var3) {
                  var1.getView().setCursor(var5);
                  var10 = var4 - var5.getAmount() <= 0 ? InventoryAction.PLACE_ALL : InventoryAction.PLACE_SOME;
               } else {
                  var10 = var4 - var5.getAmount() <= 0 ? InventoryAction.PICKUP_ALL : InventoryAction.PICKUP_SOME;
               }

               NexusInventoryClickEvent var11 = new NexusInventoryClickEvent(
                  new InventoryClickEvent(var1.getView(), var1.getSlotType(), var3 ? var8 : var1.getRawSlot(), var1.getClick(), var10),
                  var3 ? -1 : var5.getAmount()
               );
               this.b(var11);
               if (var3) {
                  var1.getView().setCursor(null);
               }

               if (!var11.isCancelled()) {
                  var9.setAmount(var9.getAmount() + var5.getAmount());
                  var2.setItem(var8, var9);
                  var4 -= var5.getAmount();
                  var1.getCurrentItem().setAmount(var4);
                  if (var4 <= 0) {
                     break;
                  }
               } else if (!var3) {
                  break;
               }
            }
         }
      }
   }

   private boolean c(Inventory var1) {
      return var1 instanceof ForwardingInventory && ((ForwardingInventory)var1).getWrapped().equals(this.aBR.aBH.getInventory())
         ? true
         : var1.equals(this.aBR.aBH.getInventory());
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onInventoryClick(InventoryClickEvent var1) {
      if (this.aBR != null && !this.aBT && !this.aBO) {
         this.aBP = true;
         this.aBQ = var1.getWhoClicked();

         try {
            this.a(var1);
         } catch (Exception var6) {
            var6.printStackTrace();
            var1.getWhoClicked().closeInventory();
         } finally {
            this.aBP = false;
            this.aBQ = null;
         }
      } else {
         if (this.aBT && this.c(var1.getClickedInventory() != null ? var1.getClickedInventory() : var1.getInventory())) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (this.aBR != null && this.c(var1.getInventory()) && !this.aBO) {
         this.aBP = true;
         this.aBQ = var1.getPlayer();

         try {
            this.mb();
         } finally {
            this.aBP = false;
            this.aBQ = null;
         }
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onInventoryDrag(InventoryDragEvent var1) {
      if (this.aBR != null && this.c(var1.getInventory())) {
         var1.setCancelled(true);
      }
   }

   private SpigotUtil$InventoryViewAPI a(HumanEntity var1, Inventory var2, String var3) {
      InventoryView var4;
      if (var2.getType() == InventoryType.ANVIL) {
         var4 = NexusCoreAPI.ij().a((Player)var1, var2, var3).oI();
      } else {
         var4 = var1.openInventory(var2);
      }

      if (var4 == null) {
         throw new RuntimeException(aBW + var1 + aBX + var2 + aBX + var3);
      } else {
         return new SpigotUtil$InventoryViewAPI(var4);
      }
   }

   private InventoryMenuPattern a(int[] var1, List<InventoryMenuTransition> var2, InventoryMenu$Bindable<MenuPattern> var3) {
      String var4 = ((MenuPattern)var3.aCd).value();
      HashMap var5 = new HashMap();

      for (MenuSlot var9 : ((MenuPattern)var3.aCd).ms()) {
         var5.put(var9.mz(), var9);
      }

      HashMap var17 = new HashMap();

      for (MenuTransition var10 : ((MenuPattern)var3.aCd).mt()) {
         var17.put(var10.mz(), var10);
      }

      ArrayList var19 = new ArrayList();
      ArrayList var21 = new ArrayList();
      int var23 = 0;
      int var24 = 0;

      for (int var11 = 0; var11 < var4.length(); var11++) {
         char var12 = var4.charAt(var11);
         if (var12 == '\n' || var12 == '\\' && var11 + 1 < var4.length() && var4.charAt(var11 + 1) == 'n') {
            if (var12 != '\n') {
               var11++;
            }

            var23++;
            var24 = 0;
         } else {
            int[] var13 = ((MenuPattern)var3.aCd).mr();
            var13[0] += var23;
            var13[1] += var24;
            MenuSlot var14 = (MenuSlot)var5.get(var12);
            if (var14 != null) {
               var19.add(this.a(this.a(var1, var13), var14));
            }

            MenuTransition var15 = (MenuTransition)var17.get(var12);
            if (var15 != null) {
               InventoryMenuTransition var16 = this.a(this.a(var1, var13), var15);
               var21.add(var16);
               var2.add(var16);
            }

            var24++;
         }
      }

      return new InventoryMenuPattern((MenuPattern)var3.aCd, var19, var21);
   }

   private int a(int[] var1, int[] var2) {
      return var2[0] * var1[1] + var2[1];
   }

   public void c(HumanEntity var1) {
      this.aBU.add(this.a(var1, this.aBR.aBH.getInventory(), this.aBR.aBH.getTitle()));
   }

   @Override
   public void run() {
      if (this.aBR != null && !this.aBT) {
         this.aBR.aCp.run();
      }
   }

   private void f(Runnable var1) {
      if (this.aBP) {
         HumanEntity var2 = this.aBQ;
         if (var2 != null) {
            NexusCoreAPI.in().a(var2, var1, 1L);
         } else {
            NexusCoreAPI.in().i(var1);
         }
      } else {
         var1.run();
      }
   }

   public void e(Class<? extends InventoryMenuPage> var1) {
      this.a(var1, new HashMap<>());
   }

   public void a(Class<? extends InventoryMenuPage> var1, Map<String, Object> var2) {
      if (!aBV.containsKey(var1)) {
         f(var1);
      }

      InventoryMenu$InventoryMenuInfo var3 = aBV.get(var1);
      this.a(var3, var3.md(), var2);
   }

   private void a(InventoryMenu$InventoryMenuInfo var1, InventoryMenuPage var2, Map<String, Object> var3) {
      if (this.aBR != null) {
         for (Entry var5 : this.aBR.aBH.mp().entrySet()) {
            var3.putIfAbsent((String)var5.getKey(), var5.getValue());
         }

         this.aBR.aBH.mp().clear();
         this.aBS.addLast(this.aBR);
      }

      this.aBR = new InventoryMenu$PageContext();
      this.aBR.aCp = var2;
      int[] var17 = var1.aCh.mk();
      String var7 = Messaging.H(Messaging.ab(var3.containsKey(aBY) ? (String)var3.get(aBY) : var1.aCh.mm()));
      Inventory var8 = var2.q1(var7);
      if (var8 == null) {
         InventoryType var6 = var1.aCh.mn();
         int var18 = this.a(var6, var17);
         if (var6 != InventoryType.CHEST && var6 != null) {
            var8 = Bukkit.createInventory(null, var6, var7);
         } else {
            var8 = Bukkit.createInventory(null, var18, var7);
         }
      } else {
         InventoryType var20 = var8.getType();
         int var19 = this.a(var20, var17);
      }

      ArrayList var9 = new ArrayList();
      InventoryMenuSlot[] var10 = new InventoryMenuSlot[var8.getSize()];
      this.aBR.aCq = new InventoryMenuPattern[var1.aCi.length];
      this.aBR.aBH = new MenuContext(this, var10, var8, var7, var3);

      for (int var11 = 0; var11 < var1.aCj.length; var11++) {
         InventoryMenu$Bindable var12 = var1.aCj[var11];
         int var13 = this.a(var17, ((MenuSlot)var12.aCd).lX());
         InventoryMenuSlot var14 = this.a(var13, (MenuSlot)var12.aCd);
         var12.a(this.aBR.aCp, var14);
      }

      for (int var21 = 0; var21 < var1.aCk.length; var21++) {
         InventoryMenu$Bindable var24 = var1.aCk[var21];
         int var27 = this.a(var17, ((MenuTransition)var24.aCd).mB());
         InventoryMenuTransition var30 = this.a(var27, (MenuTransition)var24.aCd);
         var24.a(this.aBR.aCp, var30);
         var9.add(var30);
      }

      for (int var22 = 0; var22 < var1.aCi.length; var22++) {
         InventoryMenu$Bindable var25 = var1.aCi[var22];
         InventoryMenuPattern var28 = this.a(var17, var9, var25);
         var25.a(this.aBR.aCp, var28);
         this.aBR.aCq[var22] = var28;
      }

      this.aBR.aCr = var9.toArray(new InventoryMenuTransition[0]);
      var1.a(this.aBR.aCp, this.aBR.aBH.mp());
      this.aBR.aCp.a(this.aBR.aBH);

      for (InventoryMenu$Invokable var31 : var1.aCe) {
         int var15 = this.a(var17, ((ClickHandler)var31.aCn).lX());
         InventoryMenuSlot var16 = this.aBR.aBH.K(var15);
         var16.a(var4 -> {
            if (var4.getSlot() == var15) {
               if (this.a(var4.getAction(), ((ClickHandler)var31.aCn).lW())) {
                  try {
                     var31.aCo.invoke((InventoryMenuPage)this.aBR.aCp, (InventoryMenuSlot)var16, (NexusInventoryClickEvent)var4);
                  } catch (Throwable var6x) {
                     var6x.printStackTrace();
                  }
               } else {
                  var4.setCancelled(true);
               }
            }
         });
      }

      this.d(var8);
   }

   public void a(InventoryMenuPage var1) {
      this.a(var1, new HashMap<>());
   }

   public void a(InventoryMenuPage var1, Map<String, Object> var2) {
      Class var3 = var1.getClass();
      if (!aBV.containsKey(var3)) {
         f(var3);
      }

      InventoryMenu$InventoryMenuInfo var4 = aBV.get(var3);
      this.a(var4, var1, var2);
   }

   public void mb() {
      if (this.aBR != null) {
         for (SpigotUtil$InventoryViewAPI var2 : this.aBU) {
            this.aBR.aCp.a(var2.le());
         }

         Map var4 = this.aBR.aBH.mp();
         this.aBR = this.aBS.pollLast();
         if (this.aBR != null) {
            this.aBR.aBH.mp().putAll(var4);
            this.aBR.aCp.a(this.aBR.aBH);
         }

         var4.clear();
         this.d(this.aBR == null ? null : this.aBR.aBH.getInventory());
         if (this.aBR == null) {
            for (Runnable var3 : this.aBN) {
               var3.run();
            }
         }
      }
   }

   private void d(Inventory var1) {
      if (this.aBU.size() != 0) {
         this.aBT = true;
         this.f(() -> {
            Collection var2 = this.aBU;
            this.aBU = Lists.newArrayListWithExpectedSize(var2.size());

            for (SpigotUtil$InventoryViewAPI var4 : var2) {
               var4.close();
               if (var4.le().isValid() && var1 != null) {
                  this.aBU.add(this.a(var4.le(), var1, this.aBR.aBH.getTitle()));
               }
            }

            this.aBT = false;
         });
      }
   }

   void r0(String var1) {
      for (SpigotUtil$InventoryViewAPI var3 : this.aBU) {
         NexusCoreAPI.ij().updateInventoryTitle(var3.le(), var3, var1);
      }
   }

   private static void f(Class<? extends InventoryMenuPage> var0) {
      InventoryMenu$InventoryMenuInfo var1 = new InventoryMenu$InventoryMenuInfo(var0);
      var1.aCh = var0.getAnnotation(Menu.class);
      if (var1.aCh == null) {
         throw new IllegalArgumentException(aBZ);
      } else {
         try {
            Constructor var2 = var0.getDeclaredConstructor();
            var2.setAccessible(true);
            var1.aCf = var2;
         } catch (NoSuchMethodException var3) {
         } catch (Exception var4) {
            throw new RuntimeException(var4);
         }

         aBV.put(var0, var1);
      }
   }

   public static InventoryMenu g(Class<? extends InventoryMenuPage> var0) {
      return b(var0, new HashMap<>());
   }

   public static InventoryMenu b(InventoryMenuPage var0) {
      Class var1 = var0.getClass();
      if (!aBV.containsKey(var1)) {
         f(var1);
      }

      return new InventoryMenu(aBV.get(var1), var0);
   }

   public static InventoryMenu h(Class<? extends InventoryMenuPage> var0) {
      InventoryMenu var1 = g(var0);
      Bukkit.getPluginManager().registerEvents(var1, NexusCoreAPI.im());
      var1.e(() -> HandlerList.unregisterAll(var1));
      return var1;
   }

   public static InventoryMenu c(InventoryMenuPage var0) {
      InventoryMenu var1 = b(var0);
      Bukkit.getPluginManager().registerEvents(var1, NexusCoreAPI.im());
      var1.e(() -> HandlerList.unregisterAll(var1));
      return var1;
   }

   public static InventoryMenu b(Class<? extends InventoryMenuPage> var0, Map<String, Object> var1) {
      if (!aBV.containsKey(var0)) {
         f(var0);
      }

      return new InventoryMenu(aBV.get(var0), var1);
   }
}
