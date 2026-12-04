package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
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

final class eD implements Listener {
   static final String LU = nL.h("AJTv5GO2Dqe69U24s9X4dE+5UVxqbiBLfacz4cbITso=", -322938359);
   private static final String LV = nL.h("BZPzDMzNSDuh23WlRRiAfCg=", -1973435163);
   private static final List<String> LW = Collections.unmodifiableList(
      Arrays.asList(eD.MC, eD.MD, eD.MF, eD.MG, eD.MI, eD.Mu, eD.Mi, eD.Mj, eD.Mx, eD.MA, eD.MJ, eD.ML, eD.MN, eD.MQ)
   );
   private static final Decoder LX = Base64.getUrlDecoder();
   private static final Encoder LY = Base64.getUrlEncoder().withoutPadding();
   private final eH LZ;
   private final fu Ma;
   private final Map<String, Long> Mb = new ConcurrentHashMap<>();
   private final fw Mc;
   private final fA Md;
   private final Random Me = new Random();
   private eK uF;

   eD(fw var1, fA var2, eH var3, fu var4) {
      this.Mc = var1;
      this.Md = var2;
      this.LZ = var3;
      this.Ma = var4;
   }

   void a(eK var1) {
      this.uF = var1;
   }

   void fQ() {
      this.Mb.clear();
   }

   List<String> fW() {
      return LW;
   }

   void a(NPC var1, eG var2) {
      var1.mU().n0(a(var2));
   }

   List<eE> b(NPC var1, eG var2) {
      String var3 = var1.mU().b(a(var2), "");
      if (var3.isEmpty()) {
         return new ArrayList<>();
      } else {
         ArrayList var4 = new ArrayList();

         for (String var8 : var3.split(Mf, -1)) {
            if (!var8.isEmpty()) {
               int var9 = var8.indexOf(59);
               String var10 = var9 < 0 ? var8 : var8.substring(0, var9);
               String var11 = "";
               if (var9 >= 0 && var9 + 1 < var8.length()) {
                  try {
                     var11 = new String(LX.decode(var8.substring(var9 + 1)), StandardCharsets.UTF_8);
                  } catch (IllegalArgumentException var13) {
                     this.Mc.getLogger().warning(Mg + var1.mY() + Mh);
                     continue;
                  }
               }

               if (this.z(var10)) {
                  var4.add(new eE(var10, var11));
               }
            }
         }

         return var4;
      }
   }

   boolean z(String var1) {
      return var1 != null && LW.contains(normalize(var1));
   }

   boolean aa(String var1) {
      String var2 = normalize(var1);
      return !var2.equals(Mi) && !var2.equals(Mj);
   }

   void a(NPC var1, eG var2, List<eE> var3) {
      if (var3.isEmpty()) {
         this.a(var1, var2);
      } else {
         StringBuilder var4 = new StringBuilder();

         for (eE var6 : var3) {
            if (var4.length() > 0) {
               var4.append('\n');
            }

            var4.append(normalize(var6.fX())).append(';').append(LY.encodeToString(var6.value().getBytes(StandardCharsets.UTF_8)));
         }

         var1.mU().f(a(var2), var4.toString());
      }
   }

   void a(NPC var1, long var2) {
      if (var2 <= 0L) {
         var1.mU().n0(Mk);
      } else {
         var1.mU().f(Mk, var2);
      }
   }

   long b(NPC var1) {
      Number var2 = var1.mU().b(Mk, 0L);
      return Math.max(0L, var2.longValue());
   }

   void a(NPC var1, Player var2, eG var3) {
      this.b(var1, var2, var3);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onLeftClick(NPCLeftClickEvent var1) {
      this.b(var1.getNPC(), var1.kY(), eG.LEFT_CLICK);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onRightClick(NPCRightClickEvent var1) {
      this.b(var1.getNPC(), var1.kY(), eG.RIGHT_CLICK);
   }

   private String a(String var1, NPC var2, Player var3) {
      return this.Md.a(var1, var3, var2).replace(Ml, var3.getName()).replace(Mm, fI.s(var2)).replace(Mn, String.valueOf(var2.mY()));
   }

   private void a(Player var1, String var2) {
      try {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);
         var4.writeUTF(Mo);
         var4.writeUTF(var2);
         var1.sendPluginMessage(this.Mc, Mp, var3.toByteArray());
      } catch (Exception var5) {
         this.Mc.getLogger().warning(Mq + var1.getName() + Mr + var2 + Ms);
      }
   }

   private void b(NPC var1, Player var2, eG var3) {
      if (this.uF == null || !this.uF.e(var1, var3)) {
         ArrayList var4 = new ArrayList<>(this.b(var1, eG.ANY_CLICK));
         var4.addAll(this.b(var1, var3));
         if (!var4.isEmpty()) {
            long var5 = System.currentTimeMillis();
            long var7 = this.b(var1);
            String var9 = var1.iE() + Mt + var2.getUniqueId();
            Long var10 = this.Mb.get(var9);
            if (var10 == null || var10 <= var5) {
               if (var7 > 0L) {
                  this.Mb.put(var9, var5 + var7);
               } else {
                  this.Mb.remove(var9);
               }

               this.a(var1, var2, var4, 0);
            }
         }
      }
   }

   private void a(NPC var1, Player var2, List<eE> var3, int var4) {
      if (var4 < var3.size() && var2.isOnline()) {
         eE var5 = (eE)var3.get(var4);
         String var6 = var5.fX();
         String var7 = this.a(var5.value(), var1, var2);
         this.LZ.a(var1, var6);
         if (var6.equals(Mu)) {
            long var21;
            try {
               var21 = Long.parseLong(var7);
            } catch (NumberFormatException var12) {
               this.Mc.getLogger().warning(Mv + var1.mY() + Mw + var7);
               this.a(var1, var2, var3, var4 + 1);
               return;
            }

            long var10 = Math.max(0L, Math.min(var21, 86400L)) * 20L;
            NexusCoreAPI.in().a(var2, () -> this.a(var1, var2, var3, var4 + 1), var10);
         } else if (var6.equals(Mi)) {
            if (var4 + 1 < var3.size()) {
               int var20 = var4 + 1 + this.Me.nextInt(var3.size() - var4 - 1);
               this.a(var1, var2, Collections.singletonList((eE)var3.get(var20)), 0);
            }
         } else {
            if (var6.equals(Mx)) {
               boolean var8 = var7.startsWith(My);
               String var9 = var8 ? var7.substring(1) : var7;
               if (var2.hasPermission(var9) == var8) {
                  this.Ma.a(var2, Mz);
                  return;
               }
            } else if (var6.equals(MA)) {
               if (!this.b(var2, var7)) {
                  this.Ma.a(var2, MB);
                  return;
               }
            } else if (var6.equals(MC)) {
               Messaging.a(var2, var7);
            } else if (var6.equals(MD)) {
               String var15 = ac(var7);
               if (var15.toLowerCase(Locale.ROOT).startsWith(ME)) {
                  this.a(var2, var15.substring(ME.length()).trim());
               } else {
                  var2.performCommand(var15);
               }
            } else if (var6.equals(MF)) {
               String var16 = ac(var7);
               NexusCoreAPI.in().i(() -> {
                  ConsoleCommandSender var1x = Bukkit.getConsoleSender();
                  Bukkit.dispatchCommand(var1x, var16);
               });
            } else if (var6.equals(MG)) {
               Location var17 = this.a(var1, var2, var7);
               if (var17 == null) {
                  this.Ma.a(var2, MH);
                  return;
               }

               SpigotUtil.b(var2, var17, TeleportCause.PLUGIN);
            } else if (var6.equals(MI)) {
               this.a(var2, var7.trim());
            } else if (var6.equals(MJ)) {
               try {
                  var2.playSound(var2.getLocation(), var7, 1.0F, 1.0F);
               } catch (IllegalArgumentException var14) {
                  this.Mc.getLogger().warning(MK + var1.mY() + Mw + var7);
               }
            } else if (var6.equals(ML)) {
               eF var18 = this.ab(var7);
               if (var18 == null || !this.Md.bc(var18.key)) {
                  this.Mc.getLogger().warning(MM + var1.mY() + Mw + var7);
                  return;
               }

               this.Md.b(var2.getUniqueId(), var1, var18.key, var18.MX);
            } else if (var6.equals(MN)) {
               eF var19 = this.ab(var7);
               if (var19 == null || !this.Md.bc(var19.key)) {
                  this.Mc.getLogger().warning(MO + var1.mY() + Mw + var7);
                  return;
               }

               try {
                  this.Md.a(var2.getUniqueId(), var1, var19.key, Long.parseLong(var19.MX));
               } catch (NumberFormatException var13) {
                  this.Mc.getLogger().warning(MP + var1.mY() + Mw + var7);
                  return;
               }
            } else if (var6.equals(MQ)) {
               if (!this.Md.bc(var7.trim())) {
                  this.Mc.getLogger().warning(MR + var1.mY() + Mw + var7);
                  return;
               }

               this.Md.a(var2.getUniqueId(), var1, var7.trim());
            }

            this.a(var1, var2, var3, var4 + 1);
         }
      }
   }

   private eF ab(String var1) {
      int var2 = var1.indexOf(61);
      if (var2 < 0) {
         var2 = var1.indexOf(32);
      }

      return var2 > 0 && var2 + 1 < var1.length() ? new eF(var1.substring(0, var2).trim(), var1.substring(var2 + 1).trim()) : null;
   }

   private Location a(NPC var1, Player var2, String var3) {
      if (!var3.equalsIgnoreCase(MS)) {
         String[] var13 = var3.trim().replace(',', ' ').split(MT);
         if (var13.length >= 3 && var13.length <= 4) {
            try {
               double var5 = Double.parseDouble(var13[0]);
               double var7 = Double.parseDouble(var13[1]);
               double var9 = Double.parseDouble(var13[2]);
               if (Double.isFinite(var5) && Double.isFinite(var7) && Double.isFinite(var9)) {
                  World var11 = var13.length == 4 ? Bukkit.getWorld(var13[3]) : var2.getWorld();
                  return var11 == null ? null : new Location(var11, var5, var7, var9);
               } else {
                  return null;
               }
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

   private boolean b(Player var1, String var2) {
      String[] var3 = var2.trim().split(MT);
      if (var3.length != 0 && !var3[0].isEmpty()) {
         boolean var4 = var3[0].startsWith(My);
         String var5 = var4 ? var3[0].substring(1) : var3[0];
         Material var6 = Material.matchMaterial(var5);
         if (var6 == null) {
            return false;
         } else {
            int var7 = 1;
            if (var3.length > 1) {
               try {
                  var7 = Math.max(1, Integer.parseInt(var3[1]));
               } catch (NumberFormatException var13) {
                  return false;
               }
            }

            int var8 = 0;

            for (ItemStack var12 : var1.getInventory().getContents()) {
               if (var12 != null && var12.getType() == var6) {
                  var8 += var12.getAmount();
               }
            }

            return var8 >= var7 != var4;
         }
      } else {
         return false;
      }
   }

   private static String a(eG var0) {
      return MU + var0.name().toLowerCase(Locale.ROOT);
   }

   static String normalize(String var0) {
      return var0.toLowerCase(Locale.ROOT).replace('-', '_');
   }

   private static String ac(String var0) {
      return var0.startsWith(MV) ? var0.substring(1) : var0;
   }
}
