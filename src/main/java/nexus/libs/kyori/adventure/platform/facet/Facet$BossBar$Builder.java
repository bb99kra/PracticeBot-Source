package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface Facet$BossBar$Builder<V, B extends Facet$BossBar<V>> extends Facet<V> {
   @NotNull
   B createBossBar(@NotNull Collection<V> var1);
}
