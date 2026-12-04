package nexus.libs.kyori.adventure.internal.properties;

import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class AdventurePropertiesImpl$PropertyImpl<T> implements AdventureProperties$Property<T> {
   private final String name;
   private final Function<String, T> parser;
   @Nullable
   private final T defaultValue;
   private final boolean allowProviderDefaultOverride;
   private boolean valueCalculated;
   @Nullable
   private T value;

   AdventurePropertiesImpl$PropertyImpl(@NotNull String var1, @NotNull Function<String, T> var2, @Nullable T var3, boolean var4) {
      this.name = var1;
      this.parser = var2;
      this.defaultValue = (T)var3;
      this.allowProviderDefaultOverride = var4;
   }

   @Nullable
   @Override
   public T value() {
      if (!this.valueCalculated) {
         String var1 = AdventurePropertiesImpl.systemPropertyName(this.name);
         String var2 = System.getProperty(var1, AdventurePropertiesImpl.access$000().getProperty(this.name));
         if (var2 != null) {
            this.value = this.parser.apply(var2);
         }

         if (this.value == null) {
            if (this.allowProviderDefaultOverride) {
               this.value = AdventurePropertiesImpl$Providers.DEFAULT_PROVIDER
                  .<T>map(var1x -> var1x.overrideDefault(this, this.defaultValue))
                  .orElse(this.defaultValue);
            } else {
               this.value = this.defaultValue;
            }
         }

         this.valueCalculated = true;
      }

      return this.value;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return this == var1;
   }

   @Override
   public int hashCode() {
      return this.name.hashCode();
   }
}
