package nexus.libs.kyori.adventure.platform.facet;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class FacetBase<V> implements Facet<V> {
   protected final Class<? extends V> viewerClass;

   public FacetBase(@Nullable Class<? extends V> var1) {
      this.viewerClass = var1;
   }

   @Override
   public boolean isSupported() {
      return this.viewerClass != null;
   }

   @Override
   public boolean isApplicable(@NotNull V var1) {
      return this.viewerClass != null && this.viewerClass.isInstance(var1);
   }
}
