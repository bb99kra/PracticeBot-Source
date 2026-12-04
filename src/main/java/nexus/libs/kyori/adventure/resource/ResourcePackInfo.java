package nexus.libs.kyori.adventure.resource;

import java.net.URI;
import java.util.UUID;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ResourcePackInfo extends ResourcePackInfoLike, Examinable {
   @NotNull
   static ResourcePackInfo resourcePackInfo(@NotNull UUID var0, @NotNull URI var1, @NotNull String var2) {
      return new ResourcePackInfoImpl(var0, var1, var2);
   }

   @NotNull
   static ResourcePackInfo$Builder resourcePackInfo() {
      return new ResourcePackInfoImpl$BuilderImpl();
   }

   @NotNull
   UUID id();

   @NotNull
   URI uri();

   @NotNull
   String hash();

   @NotNull
   @Override
   default ResourcePackInfo asResourcePackInfo() {
      return this;
   }
}
