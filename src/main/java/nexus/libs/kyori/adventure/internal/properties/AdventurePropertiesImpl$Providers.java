package nexus.libs.kyori.adventure.internal.properties;

import java.util.Optional;
import nexus.libs.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;

final class AdventurePropertiesImpl$Providers {
   @NotNull
   static final Optional<AdventureProperties$DefaultOverrideProvider> DEFAULT_PROVIDER = Services.service(AdventureProperties$DefaultOverrideProvider.class);
}
