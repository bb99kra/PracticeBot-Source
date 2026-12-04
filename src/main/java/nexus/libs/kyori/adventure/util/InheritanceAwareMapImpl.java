package nexus.libs.kyori.adventure.util;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class InheritanceAwareMapImpl<C, V> implements InheritanceAwareMap<C, V> {
   private static final Object NONE = new Object();
   static final InheritanceAwareMapImpl EMPTY = new InheritanceAwareMapImpl(false, Collections.emptyMap());
   private final Map<Class<? extends C>, V> declaredValues;
   private final boolean strict;
   private final transient ConcurrentMap<Class<? extends C>, Object> cache = new ConcurrentHashMap<>();

   InheritanceAwareMapImpl(boolean var1, Map<Class<? extends C>, V> var2) {
      this.strict = var1;
      this.declaredValues = var2;
   }

   @Override
   public boolean containsKey(@NotNull Class<? extends C> var1) {
      return this.get(var1) != null;
   }

   @Nullable
   @Override
   public V get(@NotNull Class<? extends C> var1) {
      Object var2 = this.cache.computeIfAbsent(var1, var1x -> {
         Object var2x = this.declaredValues.get(var1x);
         if (var2x != null) {
            return var2x;
         } else {
            for (Entry var4 : this.declaredValues.entrySet()) {
               if (((Class)var4.getKey()).isAssignableFrom((Class<?>)var1x)) {
                  return var4.getValue();
               }
            }

            return NONE;
         }
      });
      return (V)(var2 == NONE ? null : var2);
   }

   @NotNull
   @Override
   public InheritanceAwareMap<C, V> with(@NotNull Class<? extends C> var1, @NotNull V var2) {
      if (Objects.equals(this.declaredValues.get(var1), var2)) {
         return this;
      } else {
         if (this.strict) {
            validateNoneInHierarchy(var1, this.declaredValues);
         }

         LinkedHashMap var3 = new LinkedHashMap<>(this.declaredValues);
         var3.put(var1, var2);
         return new InheritanceAwareMapImpl<>(this.strict, Collections.unmodifiableMap(var3));
      }
   }

   @NotNull
   @Override
   public InheritanceAwareMap<C, V> without(@NotNull Class<? extends C> var1) {
      if (!this.declaredValues.containsKey(var1)) {
         return this;
      } else {
         LinkedHashMap var2 = new LinkedHashMap<>(this.declaredValues);
         var2.remove(var1);
         return new InheritanceAwareMapImpl<>(this.strict, Collections.unmodifiableMap(var2));
      }
   }

   private static void validateNoneInHierarchy(Class<?> var0, Map<? extends Class<?>, ?> var1) {
      for (Class var3 : var1.keySet()) {
         testHierarchy(var3, var0);
      }
   }

   private static void testHierarchy(Class<?> var0, Class<?> var1) {
      if (!var0.equals(var1) && (var0.isAssignableFrom(var1) || var1.isAssignableFrom(var0))) {
         throw new IllegalArgumentException(
            "Conflict detected between already registered type "
               + var0
               + " and newly registered type "
               + var1
               + "! Types in a strict inheritance-aware map must not share a common hierarchy!"
         );
      }
   }
}
