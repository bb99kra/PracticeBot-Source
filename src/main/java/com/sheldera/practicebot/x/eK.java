package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;

final class eK implements Listener {
   private static final String NI = nL.h("zZtDEXGz5DBXIXJO/O4TR0WncOTUp4Mq", -617130959);
   private static final int NJ = 256;
   private static final int NK = 45;
   private static final Decoder NL = Base64.getUrlDecoder();
   private static final Encoder NM = Base64.getUrlEncoder().withoutPadding();
   private final eD NN;
   private final eH NO;
   private final fu NP;
   private final Map<String, Long> NQ = new ConcurrentHashMap<>();
   private final fw NR;
   private final fA NS;
   private final Random NT = new Random();

   eK(fw var1, eD var2, fA var3, eH var4, fu var5) {
      this.NR = var1;
      this.NN = var2;
      this.NS = var3;
      this.NO = var4;
      this.NP = var5;
   }

   eN a(NPC var1, eG var2, eO var3, String var4) {
      eM var5 = this.d(var1, var2);
      if (var5.OP.size() >= 45) {
         throw new IllegalStateException(NU);
      } else {
         String var6 = this.c(var5);
         eN var7 = new eN(var6, var3, var4 == null ? "" : var4, "", "", var5.OP.size() % 9, var5.OP.size() / 9, var3 == eO.LOOP ? 3 : 0);
         var5.OP.put(var6, var7);
         if (var5.OO.isEmpty()) {
            var5.OO = var6;
         }

         this.a(var1, var2, var5);
         return var7;
      }
   }

   void a(NPC var1, eG var2) {
      var1.mU().n0(this.a(var2));
   }

   void a(NPC var1, eG var2, String var3, String var4, boolean var5) {
      eM var6 = this.d(var1, var2);
      eN var7 = var6.OP.get(var3);
      if (var7 != null && (var4.isEmpty() || var6.OP.containsKey(var4))) {
         if (var5) {
            var7.OR = var4;
         } else {
            var7.OV = var4;
         }

         eQ var8 = this.a(var6);
         if (!var8.Pa.isEmpty()) {
            if (var5) {
               var7.OR = "";
            } else {
               var7.OV = "";
            }

            throw new IllegalArgumentException(var8.Pa.get(0));
         } else {
            this.a(var1, var2, var6);
         }
      } else {
         throw new IllegalArgumentException(NV);
      }
   }

   void fQ() {
      this.NQ.clear();
   }

   eM c(NPC var1, eG var2) {
      return this.ah(var1.mU().b(this.a(var2), ""));
   }

   eM d(NPC var1, eG var2) {
      eM var3 = this.c(var1, var2);
      if (!var3.OP.isEmpty()) {
         return var3;
      } else {
         List var4 = this.NN.b(var1, var2);
         String var5 = "";

         for (eE var7 : var4) {
            eO var8 = eO.fromLegacy(var7.fX());
            eN var9 = new eN(Integer.toString(var3.OP.size() + 1), var8, var7.value(), "", "", var3.OP.size() % 9, var3.OP.size() / 9, var8 == eO.LOOP ? 3 : 0);
            var3.OP.put(var9.OS, var9);
            if (var3.OO.isEmpty()) {
               var3.OO = var9.OS;
            }

            if (!var5.isEmpty()) {
               var3.OP.get(var5).OV = var9.OS;
            }

            var5 = var9.OS;
         }

         return var3;
      }
   }

   boolean e(NPC var1, eG var2) {
      return !this.c(var1, eG.ANY_CLICK).OP.isEmpty() || !this.c(var1, var2).OP.isEmpty();
   }

   void a(NPC var1, eG var2, String var3, int var4, int var5) {
      eM var6 = this.d(var1, var2);
      eN var7 = var6.OP.get(var3);
      if (var7 == null) {
         throw new IllegalArgumentException(NV);
      } else {
         int var8 = Math.max(0, Math.min(8, var4));
         int var9 = Math.max(0, Math.min(4, var5));

         for (eN var11 : var6.OP.values()) {
            if (var11 != var7 && var11.OQ == var8 && var11.OW == var9) {
               var11.OQ = var7.OQ;
               var11.OW = var7.OW;
               break;
            }
         }

         var7.OQ = var8;
         var7.OW = var9;
         this.a(var1, var2, var6);
      }
   }

   void a(NPC var1, eG var2, String var3, String var4) {
      eM var5 = this.d(var1, var2);
      eN var6 = var5.OP.get(var3);
      if (var6 == null) {
         throw new IllegalArgumentException(NV);
      } else {
         var6.value = var4 == null ? "" : var4;
         this.a(var1, var2, var5);
      }
   }

   @EventHandler(
      priority = EventPriority.NORMAL,
      ignoreCancelled = true
   )
   public void onLeftClick(NPCLeftClickEvent var1) {
      this.b(var1.getNPC(), var1.kY(), eG.LEFT_CLICK);
   }

   @EventHandler(
      priority = EventPriority.NORMAL,
      ignoreCancelled = true
   )
   public void onRightClick(NPCRightClickEvent var1) {
      this.b(var1.getNPC(), var1.kY(), eG.RIGHT_CLICK);
   }

   void a(NPC var1, eG var2, String var3) {
      eM var4 = this.d(var1, var2);
      if (var4.OP.remove(var3) == null) {
         throw new IllegalArgumentException(NV);
      } else {
         for (eN var6 : var4.OP.values()) {
            if (var6.OV.equals(var3)) {
               var6.OV = "";
            }

            if (var6.OR.equals(var3)) {
               var6.OR = "";
            }
         }

         if (var4.OO.equals(var3)) {
            var4.OO = var4.OP.isEmpty() ? "" : var4.OP.keySet().iterator().next();
         }

         this.a(var1, var2, var4);
      }
   }

   void a(NPC var1, eG var2, eM var3) {
      eQ var4 = this.a(var3);
      if (!var4.Pa.isEmpty()) {
         throw new IllegalArgumentException(var4.Pa.get(0));
      } else {
         var1.mU().f(this.a(var2), this.b(var3));
         this.NN.a(var1, var2);
      }
   }

   void b(NPC var1, eG var2, String var3) {
      eM var4 = this.d(var1, var2);
      if (!var4.OP.containsKey(var3)) {
         throw new IllegalArgumentException(NV);
      } else {
         var4.OO = var3;
         this.a(var1, var2, var4);
      }
   }

   eQ a(eM var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      if (var1.OP.size() > 45) {
         var2.add(NW);
      }

      if (!var1.OP.isEmpty() && !var1.OP.containsKey(var1.OO)) {
         var2.add(NX);
      }

      for (eN var5 : var1.OP.values()) {
         if (!var5.OV.isEmpty() && !var1.OP.containsKey(var5.OV)) {
            var2.add(NY + var5.OS + NZ + var5.OV + Oa);
         }

         if (!var5.OR.isEmpty() && !var1.OP.containsKey(var5.OR)) {
            var2.add(NY + var5.OS + Ob);
         }

         if (var5.OX.isCondition() && var5.OR.isEmpty()) {
            var3.add(Oc + var5.OS + Od);
         }

         if (var5.OX == eO.LOOP && (var5.OU < 1 || var5.OU > 64)) {
            var2.add(Oe + var5.OS + Of);
         }
      }

      if (var2.isEmpty() && !var1.OP.isEmpty()) {
         LinkedHashSet var7 = new LinkedHashSet();
         this.a(var1, var1.OO, var7);

         for (String var6 : var1.OP.keySet()) {
            if (!var7.contains(var6)) {
               var3.add(NY + var6 + Og);
            }
         }

         this.a(var1, var1.OO, new HashMap<>(), new ArrayDeque<>(), var2);
      }

      return new eQ(var2, var3);
   }

   private String a(String var1, NPC var2, Player var3) {
      return this.NS.a(var1, var3, var2).replace(Oh, var3.getName()).replace(Oi, fI.s(var2)).replace(Oj, Integer.toString(var2.mY()));
   }

   private void a(eM var1, String var2, Set<String> var3) {
      if (!var2.isEmpty() && var3.add(var2)) {
         eN var4 = var1.OP.get(var2);
         if (var4 != null) {
            this.a(var1, var4.OV, var3);
            this.a(var1, var4.OR, var3);
         }
      }
   }

   private void a(eM var1, String var2, Map<String, Integer> var3, Deque<String> var4, List<String> var5) {
      if (!var2.isEmpty() && var1.OP.containsKey(var2) && var3.getOrDefault(var2, 0) != 2) {
         if (var3.getOrDefault(var2, 0) != 1) {
            var3.put(var2, 1);
            var4.push(var2);
            eN var11 = var1.OP.get(var2);
            this.a(var1, var11.OV, var3, var4, var5);
            this.a(var1, var11.OR, var3, var4, var5);
            var4.pop();
            var3.put(var2, 2);
         } else {
            boolean var6 = false;
            ArrayList var7 = new ArrayList();

            for (String var9 : var4) {
               var7.add(var9);
               eN var10 = var1.OP.get(var9);
               if (var10 != null && var10.OX == eO.LOOP) {
                  var6 = true;
               }

               if (var9.equals(var2)) {
                  break;
               }
            }

            if (!var6) {
               Collections.reverse(var7);
               String var12 = Ok + String.join(Ol, var7) + Om;
               if (!var5.contains(var12)) {
                  var5.add(var12);
               }
            }
         }
      }
   }

   private void a(Player var1, String var2) {
      try {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);
         var4.writeUTF(On);
         var4.writeUTF(var2);
         var1.sendPluginMessage(this.NR, Oo, var3.toByteArray());
      } catch (Exception var5) {
         this.NR.getLogger().warning(Op + var1.getName() + Oq + var2 + Or);
      }
   }

   private eM ah(String var1) {
      eM var2 = new eM();
      if (var1 != null && !var1.isEmpty()) {
         String[] var3 = var1.split(Os, -1);
         if (var3.length != 0 && var3[0].startsWith(Ot)) {
            var2.OO = var3[0].substring(3);

            for (int var4 = 1; var4 < var3.length; var4++) {
               String[] var5 = var3[var4].split(Ou, -1);
               if (var5.length == 9) {
                  try {
                     String var6 = var5[0];
                     eO var7 = eO.valueOf(var5[1]);
                     String var8 = new String(NL.decode(var5[2]), StandardCharsets.UTF_8);
                     eN var9 = new eN(var6, var7, var8, var5[3], var5[4], Integer.parseInt(var5[5]), Integer.parseInt(var5[6]), Integer.parseInt(var5[7]));
                     var9.OT = new String(NL.decode(var5[8]), StandardCharsets.UTF_8);
                     if (var6.matches(Ov) && var2.OP.size() < 45) {
                        var2.OP.put(var6, var9);
                     }
                  } catch (IllegalArgumentException var10) {
                  }
               }
            }

            return var2;
         } else {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private String b(eM var1) {
      StringBuilder var2 = new StringBuilder(Ot).append(var1.OO);

      for (eN var4 : var1.OP.values()) {
         var2.append('\n')
            .append(var4.OS)
            .append(';')
            .append(var4.OX.name())
            .append(';')
            .append(NM.encodeToString(var4.value.getBytes(StandardCharsets.UTF_8)))
            .append(';')
            .append(var4.OV)
            .append(';')
            .append(var4.OR)
            .append(';')
            .append(var4.OQ)
            .append(';')
            .append(var4.OW)
            .append(';')
            .append(var4.OU)
            .append(';')
            .append(NM.encodeToString(var4.OT.getBytes(StandardCharsets.UTF_8)));
      }

      return var2.toString();
   }

   private void b(NPC var1, Player var2, eG var3) {
      eM var4 = this.c(var1, eG.ANY_CLICK);
      eM var5 = this.c(var1, var3);
      if (!var4.OP.isEmpty() || !var5.OP.isEmpty()) {
         long var6 = System.currentTimeMillis();
         long var8 = this.NN.b(var1);
         String var10 = var1.iE() + Ow + var2.getUniqueId();
         Long var11 = this.NQ.get(var10);
         if (var11 == null || var11 <= var6) {
            if (var8 > 0L) {
               this.NQ.put(var10, var6 + var8);
            } else {
               this.NQ.remove(var10);
            }

            if (!var4.OP.isEmpty()) {
               this.a(new eL(var1, var2, var4), var4.OO);
            }

            if (!var5.OP.isEmpty()) {
               this.a(new eL(var1, var2, var5), var5.OO);
            }
         }
      }
   }

   private void a(eL var1, String var2) {
      if (!var2.isEmpty() && var1.OM.isOnline() && ++var1.OK <= 256) {
         eN var3 = var1.OJ.OP.get(var2);
         if (var3 != null) {
            int var4 = var1.ON.merge(var3.OS, 1, (var0, var1x) -> var0 + var1x);
            if (var4 > 64) {
               this.NR.getLogger().warning(Oz + var1.npc.mY() + Oa);
            } else {
               String var5 = this.a(var3.value, var1.npc, var1.OM);
               this.NO.a(var1.npc, var3.OX.name().toLowerCase(Locale.ROOT));
               if (var3.OX != eO.END) {
                  if (var3.OX == eO.WAIT) {
                     long var8 = this.ai(var5);
                     NexusCoreAPI.in().a(var1.OM, () -> this.a(var1, var3.OV), var8);
                  } else if (var3.OX == eO.LOOP) {
                     int var6 = var1.OL.merge(var3.OS, 1, (var0, var1x) -> var0 + var1x);
                     this.a(var1, var6 <= var3.OU ? var3.OV : var3.OR);
                  } else if (var3.OX.isCondition()) {
                     this.a(var1, this.a(var3.OX, var5, var1) ? var3.OV : var3.OR);
                  } else if (this.b(var3.OX, var5, var1)) {
                     this.a(var1, var3.OV);
                  }
               }
            }
         }
      } else {
         if (var1.OK > 256) {
            this.NR.getLogger().warning(Ox + var1.npc.mY() + Oy);
         }
      }
   }

   private boolean a(eO var1, String var2, eL var3) {
      if (var1 == eO.CONDITION_PERMISSION) {
         boolean var17 = var2.startsWith(OA);
         String var19 = var17 ? var2.substring(1) : var2;
         return var3.OM.hasPermission(var19) != var17;
      } else if (var1 == eO.CONDITION_ITEM) {
         String[] var16 = var2.trim().split(OB);
         Material var18 = var16.length == 0 ? null : Material.matchMaterial(var16[0].replace(OA, ""));
         if (var18 == null) {
            return false;
         } else {
            int var6 = 1;
            if (var16.length > 1) {
               try {
                  var6 = Math.max(1, Integer.parseInt(var16[1]));
               } catch (NumberFormatException var12) {
                  return false;
               }
            }

            int var7 = 0;

            for (ItemStack var11 : var3.OM.getInventory().getContents()) {
               if (var11 != null && var11.getType() == var18) {
                  var7 += var11.getAmount();
               }
            }

            boolean var20 = var7 >= var6;
            return var2.trim().startsWith(OA) ? !var20 : var20;
         }
      } else if (var1 == eO.CONDITION_CHANCE) {
         try {
            double var15 = Double.parseDouble(var2);
            return this.NT.nextDouble() * 100.0 < Math.max(0.0, Math.min(100.0, var15));
         } catch (NumberFormatException var13) {
            return false;
         }
      } else {
         eP var4 = eP.ak(var2);
         if (var4 != null && this.NS.bc(var4.OY)) {
            String var5 = this.NS.a(var3.OM.getUniqueId(), var3.npc, var4.OY, "");
            if (var1 == eO.CONDITION_STATE_EQUALS) {
               return var5.equalsIgnoreCase(var4.OZ);
            } else {
               try {
                  return Double.parseDouble(var5) >= Double.parseDouble(var4.OZ);
               } catch (NumberFormatException var14) {
                  return false;
               }
            }
         } else {
            return false;
         }
      }
   }

   private String a(eG var1) {
      return OC + var1.name().toLowerCase(Locale.ROOT);
   }

   private String c(eM var1) {
      int var2 = 1;

      while (var1.OP.containsKey(Integer.toString(var2))) {
         var2++;
      }

      return Integer.toString(var2);
   }

   private long ai(String var1) {
      String var2 = var1.trim().toLowerCase(Locale.ROOT);

      try {
         long var3;
         if (var2.endsWith(OD)) {
            var3 = Long.parseLong(var2.substring(0, var2.length() - 2)) / 50L;
         } else if (var2.endsWith(OE)) {
            var3 = Long.parseLong(var2.substring(0, var2.length() - 1));
         } else {
            String var5 = var2.endsWith(OF) ? var2.substring(0, var2.length() - 1) : var2;
            var3 = Math.multiplyExact(Long.parseLong(var5), 20L);
         }

         return Math.max(1L, Math.min(1728000L, var3));
      } catch (ArithmeticException | NumberFormatException var6) {
         return 1L;
      }
   }

   private Location a(NPC var1, Player var2, String var3) {
      if (!var3.equalsIgnoreCase(OG)) {
         String[] var13 = var3.trim().replace(',', ' ').split(OB);
         if (var13.length >= 3 && var13.length <= 4) {
            try {
               World var5 = var13.length == 4 ? Bukkit.getWorld(var13[3]) : var2.getWorld();
               double var6 = Double.parseDouble(var13[0]);
               double var8 = Double.parseDouble(var13[1]);
               double var10 = Double.parseDouble(var13[2]);
               return var5 != null && Double.isFinite(var6) && Double.isFinite(var8) && Double.isFinite(var10) ? new Location(var5, var6, var8, var10) : null;
            } catch (NumberFormatException var12) {
               return null;
            }
         } else {
            return null;
         }
      } else {
         Location var4 = var1.nr();
         return var4 != null && var4.getWorld() != null ? var4.clone() : null;
      }
   }

   private boolean b(eO var1, String var2, eL var3) {
      Player var4 = var3.OM;
      NPC var5 = var3.npc;
      if (var1 == eO.MESSAGE) {
         Messaging.a(var4, var2);
      } else if (var1 == eO.PLAYER_COMMAND) {
         var4.performCommand(this.ac(var2));
      } else if (var1 == eO.CONSOLE_COMMAND) {
         String var11 = this.ac(var2);
         NexusCoreAPI.in().i(() -> {
            ConsoleCommandSender var1x = Bukkit.getConsoleSender();
            Bukkit.dispatchCommand(var1x, var11);
         });
      } else if (var1 == eO.TELEPORT) {
         Location var10 = this.a(var5, var4, var2);
         if (var10 == null) {
            this.NP.a(var4, OH);
            return false;
         }

         SpigotUtil.b(var4, var10, TeleportCause.PLUGIN);
      } else if (var1 == eO.SEND_TO_SERVER) {
         this.a(var4, var2.trim());
      } else if (var1 == eO.PLAY_SOUND) {
         try {
            var4.playSound(var4.getLocation(), var2, 1.0F, 1.0F);
         } catch (IllegalArgumentException var9) {
            return false;
         }
      } else if (var1 == eO.SET_STATE || var1 == eO.ADD_STATE) {
         eP var6 = eP.ak(var2);
         if (var6 == null || !this.NS.bc(var6.OY)) {
            return false;
         }

         if (var1 == eO.SET_STATE) {
            this.NS.b(var4.getUniqueId(), var5, var6.OY, var6.OZ);
         } else {
            try {
               this.NS.a(var4.getUniqueId(), var5, var6.OY, Long.parseLong(var6.OZ));
            } catch (NumberFormatException var8) {
               return false;
            }
         }
      } else if (var1 == eO.CLEAR_STATE) {
         if (!this.NS.bc(var2.trim())) {
            return false;
         }

         this.NS.a(var4.getUniqueId(), var5, var2.trim());
      } else if (var1 == eO.OPEN_SHOP) {
         var5.l(ShopTrait.class).getDefaultShop().display(var4);
      }

      return true;
   }

   private String ac(String var1) {
      return var1.startsWith(OI) ? var1.substring(1) : var1;
   }
}
