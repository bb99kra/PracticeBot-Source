package com.sheldera.nexusnpc.core.trait.waypoint;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.kf;
import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.ks;
import com.sheldera.practicebot.x.kx;
import com.sheldera.practicebot.x.lo;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bukkit.command.CommandSender;

@TraitName("waypoints")
public class Waypoints extends Trait {
   private kx provider = new kl();
   private String providerName;
   private static final Map<String, Constructor<? extends kx>> PROVIDERS = new HashMap<>();

   public Waypoints() {
      super($e$0);
      this.providerName = $e$1;
   }

   private kx create(String var1, Constructor<? extends kx> var2) {
      if (var2 == null) {
         return null;
      } else {
         try {
            return (kx)var2.newInstance();
         } catch (Exception var4) {
            var4.printStackTrace();
            return null;
         }
      }
   }

   public void describeProviders(CommandSender var1) {
      Messaging.b(var1, $e$2);

      for (String var3 : PROVIDERS.keySet()) {
         Messaging.a(var1, $e$3 + lo.ax(var3));
      }
   }

   public kx getCurrentProvider() {
      return this.provider;
   }

   public String getCurrentProviderName() {
      return this.providerName;
   }

   public gR getEditor(CommandSender var1, CommandContext var2) {
      return this.provider.a(var1, var2);
   }

   @Override
   public void load(DataKey var1) {
      this.providerName = var1.getString($e$4, $e$1);
      this.provider = this.create(this.providerName, PROVIDERS.get(this.providerName));
      if (this.provider != null) {
         PersistenceLoader.b(this.provider, var1.z1(this.providerName));
         if (this.npc != null) {
            this.provider.bx(this.npc);
         }
      }
   }

   @Override
   public void onSpawn() {
      if (this.provider != null) {
         this.provider.bx(this.getNPC());
      }
   }

   @Override
   public void save(DataKey var1) {
      if (this.provider != null) {
         PersistenceLoader.a(this.provider, var1.z1(this.providerName));
         var1.setString($e$4, this.providerName);
      }
   }

   public boolean setWaypointProvider(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         var1 = var1.toLowerCase(Locale.ROOT);
         Constructor var2 = PROVIDERS.get(var1);
         if (this.provider != null) {
            this.provider.onRemove();
         }

         this.provider = null;
         this.providerName = null;
         if (var2 != null && (this.provider = this.create(var1, var2)) != null) {
            this.providerName = var1;
            if (this.npc != null && this.npc.nv()) {
               this.provider.bx(this.npc);
            }

            return true;
         } else {
            return false;
         }
      } else {
         if (this.provider != null) {
            this.provider.onRemove();
         }

         this.provider = null;
         return true;
      }
   }

   public static void registerWaypointProvider(Class<? extends kx> var0, String var1) {
      try {
         PROVIDERS.put(var1, var0.getConstructor());
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   static {
      registerWaypointProvider(kl.class, $e$1);
      registerWaypointProvider(ks.class, $e$5);
      registerWaypointProvider(kf.class, $e$6);
   }
}
