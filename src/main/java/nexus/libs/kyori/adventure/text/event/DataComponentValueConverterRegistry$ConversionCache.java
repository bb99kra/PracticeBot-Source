package nexus.libs.kyori.adventure.text.event;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.Nullable;

final class DataComponentValueConverterRegistry$ConversionCache {
   private static final ConcurrentMap<Class<?>, ConcurrentMap<Class<?>, DataComponentValueConverterRegistry$RegisteredConversion>> CACHE = new ConcurrentHashMap<>();
   private static final Map<Class<?>, Set<DataComponentValueConverterRegistry$RegisteredConversion>> CONVERSIONS = collectConversions();

   private static Map<Class<?>, Set<DataComponentValueConverterRegistry$RegisteredConversion>> collectConversions() {
      ConcurrentHashMap var0 = new ConcurrentHashMap();

      for (DataComponentValueConverterRegistry$Provider var2 : DataComponentValueConverterRegistry.access$000()) {
         Key var3 = Objects.requireNonNull(var2.id(), () -> "ID of provider " + var2 + " is null");

         for (DataComponentValueConverterRegistry$Conversion var5 : var2.conversions()) {
            var0.computeIfAbsent(var5.source(), var0x -> ConcurrentHashMap.newKeySet())
               .add(new DataComponentValueConverterRegistry$RegisteredConversion(var3, var5));
         }
      }

      for (Entry var7 : var0.entrySet()) {
         var7.setValue(Collections.unmodifiableSet((Set)var7.getValue()));
      }

      return new ConcurrentHashMap<>(var0);
   }

   static DataComponentValueConverterRegistry$RegisteredConversion compute(Class<?> var0, Class<?> var1) {
      ArrayDeque var2 = new ArrayDeque();
      var2.add(var0);

      Class var3;
      while ((var3 = (Class)var2.poll()) != null) {
         Set var4 = CONVERSIONS.get(var3);
         if (var4 != null) {
            DataComponentValueConverterRegistry$RegisteredConversion var5 = null;

            for (DataComponentValueConverterRegistry$RegisteredConversion var7 : var4) {
               Class var8 = var7.conversion.destination();
               if (var1.equals(var8)) {
                  return var7;
               }

               if (var1.isAssignableFrom(var8) && (var5 == null || var8.isAssignableFrom(var5.conversion.destination()))) {
                  var5 = var7;
               }
            }

            if (var5 != null) {
               return var5;
            }
         }

         addSupertypes(var3, var2);
      }

      return DataComponentValueConverterRegistry$RegisteredConversion.NONE;
   }

   private static void addSupertypes(Class<?> var0, Deque<Class<?>> var1) {
      if (var0.getSuperclass() != null) {
         var1.add(var0.getSuperclass());
      }

      var1.addAll(Arrays.asList(var0.getInterfaces()));
   }

   @Nullable
   static DataComponentValueConverterRegistry$RegisteredConversion converter(Class<? extends DataComponentValue> var0, Class<? extends DataComponentValue> var1) {
      DataComponentValueConverterRegistry$RegisteredConversion var2 = CACHE.computeIfAbsent(var0, var0x -> new ConcurrentHashMap<>())
         .computeIfAbsent(var1, var2x -> compute(var0, var1));
      return var2 == DataComponentValueConverterRegistry$RegisteredConversion.NONE ? null : var2;
   }
}
