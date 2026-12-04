package nexus.libs.kyori.adventure.platform;

import java.util.UUID;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import org.jetbrains.annotations.NotNull;

public interface AudienceProvider extends AutoCloseable {
   @NotNull
   Audience all();

   @NotNull
   Audience console();

   @NotNull
   Audience players();

   @NotNull
   Audience player(@NotNull UUID var1);

   @NotNull
   default Audience permission(@NotNull Key var1) {
      return this.permission(var1.namespace() + '.' + var1.value());
   }

   @NotNull
   Audience permission(@NotNull String var1);

   @NotNull
   Audience world(@NotNull Key var1);

   @NotNull
   Audience server(@NotNull String var1);

   @NotNull
   ComponentFlattener flattener();

   @Override
   void close();
}
