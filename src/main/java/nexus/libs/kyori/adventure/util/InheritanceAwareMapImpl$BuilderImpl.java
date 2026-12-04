package nexus.libs.kyori.adventure.util;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;

final class InheritanceAwareMapImpl$BuilderImpl<C, V> implements InheritanceAwareMap$Builder<C, V> {
   private boolean strict;
   private final Map<Class<? extends C>, V> values = new LinkedHashMap<>();

   @NotNull
   public InheritanceAwareMap<C, V> build() {
      return new InheritanceAwareMapImpl<>(this.strict, Collections.unmodifiableMap(new LinkedHashMap<>(this.values)));
   }

   @NotNull
   @Override
   public InheritanceAwareMap$Builder<C, V> strict(boolean var1) {
      if (var1 && !this.strict) {
         for (Class var3 : this.values.keySet()) {
            InheritanceAwareMapImpl.access$000(var3, this.values);
         }
      }

      this.strict = var1;
      return this;
   }

   @NotNull
   @Override
   public InheritanceAwareMap$Builder<C, V> put(@NotNull Class<? extends C> var1, @NotNull V var2) {
      if (this.strict) {
         InheritanceAwareMapImpl.access$000(var1, this.values);
      }

      this.values.put(Objects.requireNonNull(var1, "clazz"), Objects.requireNonNull((V)var2, "value"));
      return this;
   }

   @NotNull
   @Override
   public InheritanceAwareMap$Builder<C, V> remove(@NotNull Class<? extends C> var1) {
      this.values.remove(Objects.requireNonNull(var1, "clazz"));
      return this;
   }

   @NotNull
   @Override
   public InheritanceAwareMap$Builder<C, V> putAll(@NotNull InheritanceAwareMap<? extends C, ? extends V> var1) {
      InheritanceAwareMapImpl var2 = (InheritanceAwareMapImpl)var1;
      if (this.strict && (!this.values.isEmpty() || !InheritanceAwareMapImpl.access$100(var2))) {
         for (Entry var4 : InheritanceAwareMapImpl.access$200(var2).entrySet()) {
            InheritanceAwareMapImpl.access$000((Class)var4.getKey(), this.values);
            this.values.put((Class<? extends C>)var4.getKey(), (V)var4.getValue());
         }

         return this;
      } else {
         this.values.putAll(InheritanceAwareMapImpl.access$200(var2));
         return this;
      }
   }
}
