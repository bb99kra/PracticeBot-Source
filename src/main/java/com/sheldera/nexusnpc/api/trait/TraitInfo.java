package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredListener;

public final class TraitInfo {
   private boolean aHT;
   private String name;
   private TraitTemplateParser aHU;
   private Supplier<? extends Trait> aBk;
   private boolean aHV;
   private final Class<? extends Trait> aHW;

   private TraitInfo(Class<? extends Trait> var1) {
      this.aHW = var1;
      this.aHU = TraitTemplateParser.y(var1);
      TraitName var2 = var1.getAnnotation(TraitName.class);
      if (var2 != null) {
         this.name = var2.value().toLowerCase(Locale.ROOT);
      }

      try {
         Constructor var3 = var1.getDeclaredConstructor();
         var3.setAccessible(true);
         this.aBk = () -> {
            try {
               return (Trait)var3.newInstance();
            } catch (Exception var2x) {
               var2x.printStackTrace();
               return null;
            }
         };
      } catch (SecurityException | NoSuchMethodException var4) {
      }
   }

   public TraitInfo nQ() {
      this.aHT = true;
      return this;
   }

   public void nR() {
      if (this.aBk == null) {
         try {
            this.aHW.getConstructor();
         } catch (NoSuchMethodException var2) {
            throw new IllegalArgumentException(aHX);
         }
      }
   }

   public TraitTemplateParser nS() {
      return this.aHU;
   }

   public Class<? extends Trait> lG() {
      return this.aHW;
   }

   public String nT() {
      return this.name;
   }

   public boolean nU() {
      return this.aHT;
   }

   public TraitInfo nV() {
      this.aHV = true;
      return this;
   }

   public void a(Plugin var1) {
      Lookup var2 = MethodHandles.lookup();

      for (Method var6 : this.aHW.getDeclaredMethods()) {
         TraitEventHandler var7 = var6.getAnnotation(TraitEventHandler.class);
         if (var7 != null) {
            TraitEventHandler$NPCEventExtractor var8;
            try {
               var8 = var7.nN() != TraitEventHandler$NPCEventExtractor.class ? var7.nN().getDeclaredConstructor().newInstance() : var0 -> {
                  if (var0 instanceof NPCEvent) {
                     return ((NPCEvent)var0).getNPC();
                  } else {
                     return var0 instanceof EntityEvent ? NexusCoreAPI.il().e(((EntityEvent)var0).getEntity()) : null;
                  }
               };
            } catch (Exception var15) {
               var15.printStackTrace();
               return;
            }

            Class var9 = var6.getParameterTypes()[0];

            try {
               HandlerList var10 = null;

               for (Field var14 : var9.getDeclaredFields()) {
                  if (var14.getType() == HandlerList.class && Modifier.isStatic(var14.getModifiers())) {
                     var14.setAccessible(true);
                     var10 = (HandlerList)var14.get(null);
                  }
               }

               if (var10 == null) {
                  Messaging.f(aHY + var9);
               } else {
                  var6.setAccessible(true);
                  MethodHandle var17 = var2.unreflect(var6);
                  var10.register(new RegisteredListener(new TraitInfo$1(this), (var3, var4) -> {
                     NPC var5 = var8.apply(var4);
                     if (var5 != null) {
                        Trait var6x = var5.n(this.aHW);
                        if (var6x != null) {
                           try {
                              var17.invoke((Trait)var6x, (Event)var4);
                           } catch (Throwable var8x) {
                              var8x.printStackTrace();
                           }
                        }
                     }
                  }, var7.nO().priority(), var1, var7.nO().ignoreCancelled()));
               }
            } catch (Exception var16) {
               var16.printStackTrace();
            }
         }
      }
   }

   public boolean nW() {
      return this.aHV;
   }

   public <T extends Trait> T nX() {
      return (T)this.aBk.get();
   }

   public TraitInfo x0(String var1) {
      Objects.requireNonNull(var1);
      this.name = var1.toLowerCase(Locale.ROOT);
      return this;
   }

   public TraitInfo l(Supplier<? extends Trait> var1) {
      this.aBk = var1;
      return this;
   }

   public TraitInfo a(TraitTemplateParser var1) {
      Objects.requireNonNull(var1);
      this.aHU = var1;
      return this;
   }

   public static TraitInfo x(Class<? extends Trait> var0) {
      Objects.requireNonNull(var0);
      return new TraitInfo(var0);
   }
}
