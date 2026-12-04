package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

final class fH implements Listener {
   private static final String amx = nL.h("hLxWv8YOWxyONzQQgtVcmSkkiQih", 1739482255);
   private static final String amy = nL.h("2KnpJWDcS9bn6sDF/rrDaZYPMdxj", 677935371);
   private static final List<String> amz = Collections.unmodifiableList(Arrays.asList(fH.amG, fH.amL, fH.amR));
   private final Map<UUID, String> amA = new ConcurrentHashMap<>();
   private final Map<UUID, Object> amB = new ConcurrentHashMap<>();
   private final fw amC;
   private volatile YamlConfiguration adK;

   fH(fw var1, YamlConfiguration var2) {
      this.amC = var1;
      this.adK = var2;
   }

   void a(NPC var1, Equipment$EquipmentSlot var2) {
      var1.mU().n0(this.d(var2));
      var1.l(Equipment.class).set(var2, new ItemStack(Material.AIR));
   }

   void n(NPC var1) {
      Entity var2 = var1.jw();
      String var3 = this.o(var1);
      if (var2 != null && !var3.isEmpty()) {
         this.a(var2, var3);
      }

      var1.mU().n0(amD);
   }

   void fQ() {
      this.amA.clear();
      this.amB.clear();
   }

   List<String> hE() {
      return amz;
   }

   boolean bg(String var1) {
      String var2 = this.normalize(var1);
      if (!this.adK.getBoolean(amE + var2, true)) {
         return false;
      } else {
         String var3 = this.bh(var2);
         return var3 != null && Bukkit.getPluginManager().isPluginEnabled(var3);
      }
   }

   void b(YamlConfiguration var1) {
      this.adK = var1;
   }

   String b(NPC var1, Equipment$EquipmentSlot var2) {
      return var1.mU().b(this.d(var2), "");
   }

   String o(NPC var1) {
      return var1.mU().b(amD, "");
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onDespawn(NPCDespawnEvent var1) {
      Entity var2 = var1.getNPC().jw();
      if (var2 != null) {
         String var3 = this.amA.get(var2.getUniqueId());
         if (var3 == null || var3.isEmpty()) {
            var3 = this.o(var1.getNPC());
         }

         if (!var3.isEmpty()) {
            this.a(var2, var3);
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onSpawn(NPCSpawnEvent var1) {
      NPC var2 = var1.getNPC();
      Entity var3 = var2.jw();
      if (var3 != null) {
         NexusCoreAPI.in().a(var3, () -> {
            if (var2.nv() && var2.jw() == var3) {
               this.p(var2);
            }
         }, 1L);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onVisualProviderEnable(PluginEnableEvent var1) {
      String var2 = this.normalize(var1.getPlugin().getName());
      if (amz.contains(var2) || var2.equals(amF)) {
         for (NPCRegistry var4 : NexusCoreAPI.ik()) {
            for (NPC var6 : var4) {
               Entity var7 = var6.jw();
               if (var6.nv() && var7 != null) {
                  NexusCoreAPI.in().a(var7, () -> {
                     if (var6.nv() && var6.jw() == var7) {
                        this.p(var6);
                     }
                  }, 1L);
               }
            }
         }
      }
   }

   ItemStack i(String var1, String var2) {
      String var3 = this.normalize(var1);
      if (var2 != null && !var2.trim().isEmpty() && this.bg(var3)) {
         try {
            if (var3.equals(amG)) {
               Object var7 = this.a(this.j(amH, amI), amJ, var2.trim());
               return this.s(this.a(var7, amK));
            }

            if (var3.equals(amL)) {
               Object var6 = this.a(this.j(amM, amN), amO, var2.trim());
               return this.s(this.a(var6, amP, amQ));
            }

            if (var3.equals(amR)) {
               Object var4 = this.a(this.j(amS, amT), amU, var2.trim());
               return this.s(this.a(var4, amP, amQ));
            }
         } catch (LinkageError | ReflectiveOperationException var5) {
            this.amC.getLogger().log(Level.WARNING, amV + var3 + amW + var2 + amX + var5.getMessage());
         }

         return null;
      } else {
         return null;
      }
   }

   boolean a(NPC var1, Equipment$EquipmentSlot var2, String var3, String var4) {
      String var5 = this.normalize(var3);
      ItemStack var6 = this.i(var5, var4);
      if (var6 != null && var6.getType() != Material.AIR) {
         var1.mU().f(this.d(var2), var5 + amY + var4.trim());
         var1.l(Equipment.class).set(var2, var6);
         return true;
      } else {
         return false;
      }
   }

   boolean f(NPC var1, String var2) {
      if (var2 != null && !var2.trim().isEmpty() && this.bg(amF)) {
         String var3 = var2.trim();
         if (var1.nv() && !this.g(var1, var3)) {
            return false;
         } else {
            var1.mU().f(amD, var3);
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean g(NPC var1, String var2) {
      Entity var3 = var1.jw();
      if (var3 == null) {
         return false;
      } else {
         String var4 = this.amA.get(var3.getUniqueId());
         if (var2.equals(var4)) {
            return true;
         } else {
            try {
               Class var5 = this.j(amZ, ana);
               Object var6 = this.a(var5, anb, var2);
               if (var6 == null) {
                  return false;
               } else {
                  Object var7;
                  try {
                     var7 = this.t(this.a(var5, anc, var3));
                  } catch (NoSuchMethodException var9) {
                     var7 = this.t(this.a(var5, and, var3));
                  }

                  if (var7 == null) {
                     return false;
                  } else {
                     this.a(var7, ane, var6, Boolean.TRUE);
                     String var8 = this.amA.get(var3.getUniqueId());
                     if (var8 != null && !var8.equals(var2)) {
                        this.b(var7, var8);
                     }

                     this.amB.put(var3.getUniqueId(), var7);
                     this.amA.put(var3.getUniqueId(), var2);
                     return true;
                  }
               }
            } catch (LinkageError | ReflectiveOperationException var10) {
               this.amC.getLogger().log(Level.WARNING, anf + var2 + ang + fI.s(var1) + anh + var10.getMessage());
               return false;
            }
         }
      }
   }

   private ItemStack s(Object var1) {
      return var1 instanceof ItemStack ? ((ItemStack)var1).clone() : null;
   }

   private Object a(Object var1, String var2) {
      return var1 == null ? null : var1.getClass().getMethod(var2).invoke(var1);
   }

   private Object a(Object var1, String var2, Object... var3) {
      if (var1 == null) {
         return null;
      } else {
         Method var4 = this.a(var1.getClass(), var2, false, var3);
         return var4.invoke(var1, var3);
      }
   }

   private Object a(Object var1, String... var2) {
      ReflectiveOperationException var3 = null;

      for (String var7 : var2) {
         try {
            return this.a(var1, var7);
         } catch (ReflectiveOperationException var9) {
            var3 = var9;
         }
      }

      throw var3 == null ? new NoSuchMethodException() : var3;
   }

   private Object a(Class<?> var1, String var2, String var3) {
      return var1.getMethod(var2, String.class).invoke(null, var3);
   }

   private Object a(Class<?> var1, String var2, Object... var3) {
      return this.a(var1, var2, true, var3).invoke(null, var3);
   }

   private void a(Entity var1, String var2) {
      UUID var3 = var1.getUniqueId();
      Object var4 = this.amB.remove(var3);

      try {
         if (var4 == null && this.bg(amF)) {
            Class var5 = this.j(amZ, ana);
            var4 = this.t(this.a(var5, ani, var3));
         }

         if (var4 != null) {
            this.b(var4, var2);
         }
      } catch (LinkageError | ReflectiveOperationException var9) {
         this.amC.getLogger().log(Level.WARNING, anj + var2 + amX + var9.getMessage());
      } finally {
         this.amA.remove(var3);
      }
   }

   private void b(Object var1, String var2) {
      Object var3 = this.t(this.a(var1, ank, var2));
      if (var3 != null) {
         try {
            this.a(var3, anl);
         } catch (NoSuchMethodException var5) {
         }
      }
   }

   private Object t(Object var1) {
      return var1 instanceof Optional ? ((Optional)var1).orElse(null) : var1;
   }

   private Method a(Class<?> var1, String var2, boolean var3, Object... var4) {
      for (Method var8 : var1.getMethods()) {
         if (var8.getName().equals(var2) && var8.getParameterCount() == var4.length && var3 == Modifier.isStatic(var8.getModifiers())) {
            Class[] var9 = var8.getParameterTypes();
            boolean var10 = true;

            for (int var11 = 0; var11 < var9.length; var11++) {
               Object var12 = var4[var11];
               Class var13 = this.b(var9[var11]);
               if (var12 != null && !var13.isAssignableFrom(var12.getClass())) {
                  var10 = false;
                  break;
               }
            }

            if (var10) {
               return var8;
            }
         }
      }

      throw new NoSuchMethodException(var1.getName() + anm + var2);
   }

   private String d(Equipment$EquipmentSlot var1) {
      return ann + var1.name().toLowerCase(Locale.ROOT);
   }

   private String normalize(String var1) {
      return var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT);
   }

   private Class<?> j(String var1, String var2) {
      Plugin var3 = Bukkit.getPluginManager().getPlugin(var1);
      if (var3 != null && var3.isEnabled()) {
         return Class.forName(var2, true, var3.getClass().getClassLoader());
      } else {
         throw new ClassNotFoundException(var1 + ano);
      }
   }

   private String bh(String var1) {
      String var2 = this.normalize(var1);
      if (var2.equals(amG)) {
         return amH;
      } else if (var2.equals(amL)) {
         return amM;
      } else if (var2.equals(amR)) {
         return amS;
      } else {
         return var2.equals(amF) ? amZ : null;
      }
   }

   private void p(NPC var1) {
      if (var1.nv()) {
         for (Equipment$EquipmentSlot var5 : Equipment$EquipmentSlot.values()) {
            String var6 = this.b(var1, var5);
            int var7 = var6.indexOf(58);
            if (var7 > 0 && var7 + 1 < var6.length()) {
               ItemStack var8 = this.i(var6.substring(0, var7), var6.substring(var7 + 1));
               if (var8 != null) {
                  var1.l(Equipment.class).set(var5, var8);
               }
            }
         }

         String var9 = this.o(var1);
         if (!var9.isEmpty()) {
            this.g(var1, var9);
         }
      }
   }

   private Class<?> b(Class<?> var1) {
      if (!var1.isPrimitive()) {
         return var1;
      } else if (var1 == boolean.class) {
         return Boolean.class;
      } else if (var1 == int.class) {
         return Integer.class;
      } else if (var1 == long.class) {
         return Long.class;
      } else if (var1 == double.class) {
         return Double.class;
      } else if (var1 == float.class) {
         return Float.class;
      } else if (var1 == short.class) {
         return Short.class;
      } else if (var1 == byte.class) {
         return Byte.class;
      } else {
         return var1 == char.class ? Character.class : var1;
      }
   }
}
