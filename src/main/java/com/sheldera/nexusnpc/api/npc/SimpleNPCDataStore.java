package com.sheldera.nexusnpc.api.npc;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Storage;
import com.sheldera.practicebot.x.nL;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.bukkit.entity.EntityType;

public class SimpleNPCDataStore implements NPCDataStore {
   private final Storage aFp;
   private static final String aFq = nL.h("oCI9FUXOMBWb5/b2GKy8wcVcd2duSx8s0g3OnWgoJP0Y3slqksxAqm0=", -39743348);
   private static final String aFr = nL.h("lrKjEAXqFnM08IG4ahy7Np7S9+mbbHQnm2NjSLwXy4+jSB2jaWE6", -233995240);

   public SimpleNPCDataStore(Storage var1) {
      this.aFp = var1;
   }

   @Override
   public void ah(NPC var1) {
      this.aFp.Y(aFs).B(Integer.toString(var1.mY()));
   }

   @Override
   public void c(Iterable<String> var1) {
      for (DataKey var3 : this.aFp.Y(aFs).om()) {
         Set var4 = Splitter.on(',').splitToStream(var3.getString(aFt)).collect(Collectors.toSet());
         DataKey var5 = var3.z1(aFu);

         for (String var7 : var1) {
            var7 = var7.toLowerCase(Locale.ROOT);
            var5.B(var7);
            var4.remove(var7);
         }

         var3.setString(aFt, Joiner.on(',').join(var4));
      }
   }

   @Override
   public int a(NPCRegistry var1) {
      DataKey var2 = this.aFp.Y("");
      int var3 = var2.getInt(aFv, -1);
      if (var3 != -1 && var1.N(var3 + 1) == null) {
         var3++;
      } else {
         int var4 = Integer.MIN_VALUE;

         for (NPC var6 : var1) {
            if (var6.mY() > var4) {
               var4 = var6.mY();
            }
         }

         var3 = var4 == Integer.MIN_VALUE ? 0 : var4 + 1;
      }

      var2.setInt(aFv, var3);
      return var3;
   }

   @Override
   public void b(NPCRegistry var1) {
      for (DataKey var3 : this.aFp.Y(aFs).ok()) {
         int var4 = Integer.parseInt(var3.name());
         if (!var3.A(aFw)) {
            Messaging.a(aFx, var4);
         } else {
            String var5 = var3.z1(aFu).getString(aFy, aFz);
            EntityType var6 = t0(var5);
            if (var6 == null) {
               Messaging.a(aFA, var5);
            } else {
               NPC var7 = var1.a(var6, !var3.getString(aFB).isEmpty() ? UUID.fromString(var3.getString(aFB)) : UUID.randomUUID(), var4, var3.getString(aFw));
               var7.load(var3);
            }
         }
      }
   }

   @Override
   public void nl() {
      this.aFp.oJ();
   }

   @Override
   public void nm() {
      this.aFp.oK();
   }

   @Override
   public void nn() {
      this.aFp.save();
   }

   @Override
   public void ai(NPC var1) {
      var1.save(this.aFp.Y(aFC + var1.mY()));
   }

   @Override
   public void c(NPCRegistry var1) {
      for (NPC var3 : var1) {
         this.ai(var3);
      }
   }

   public static NPCDataStore a(Storage var0) {
      return new SimpleNPCDataStore(var0);
   }

   private static EntityType t0(String var0) {
      EntityType var1;
      try {
         var1 = EntityType.valueOf(var0);
      } catch (IllegalArgumentException var3) {
         var1 = EntityType.fromName(var0);
      }

      return var1 != null ? var1 : a(EntityType.values(), var0);
   }

   private static <T extends Enum<?>> T a(T[] var0, String var1) {
      Enum var2 = null;

      for (Enum var6 : var0) {
         String var7 = var6.name();
         if (var7.matches(var1)
            || var7.equalsIgnoreCase(var1)
            || var7.replace(aFD, "").equalsIgnoreCase(var1)
            || var7.replace('_', '-').equalsIgnoreCase(var1)
            || var7.replace('_', ' ').equalsIgnoreCase(var1)
            || var7.startsWith(var1)) {
            var2 = var6;
            break;
         }
      }

      return (T)var2;
   }
}
