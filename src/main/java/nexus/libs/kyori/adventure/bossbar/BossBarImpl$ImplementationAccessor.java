package nexus.libs.kyori.adventure.bossbar;

import java.util.Optional;
import nexus.libs.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
final class BossBarImpl$ImplementationAccessor {
   private static final Optional<BossBarImplementation$Provider> SERVICE = Services.service(BossBarImplementation$Provider.class);

   private BossBarImpl$ImplementationAccessor() {
   }

   @NotNull
   static <I extends BossBarImplementation> I get(@NotNull BossBar var0, @NotNull Class<I> var1) {
      BossBarImplementation var2 = ((BossBarImpl)var0).implementation;
      if (var2 == null) {
         var2 = SERVICE.get().create(var0);
         ((BossBarImpl)var0).implementation = var2;
      }

      return (I)var1.cast(var2);
   }
}
