package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Collection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$BossBar$Builder1_9_To_1_15<V> extends ViaFacet<V> implements Facet$BossBar$Builder<V, Facet$BossBar<V>> {
   public ViaFacet$BossBar$Builder1_9_To_1_15(@NotNull Class<? extends V> var1, @NotNull Function<V, UserConnection> var2) {
      super(var1, var2, 356);
   }

   @Override
   public Facet$BossBar<V> createBossBar(@NotNull Collection<V> var1) {
      return new ViaFacet$BossBar<>("1_9", "1_8", this.viewerClass, this::findConnection, var1, null);
   }
}
