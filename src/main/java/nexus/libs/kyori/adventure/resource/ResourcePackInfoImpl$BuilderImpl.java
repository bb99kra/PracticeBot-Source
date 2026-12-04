package nexus.libs.kyori.adventure.resource;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

final class ResourcePackInfoImpl$BuilderImpl implements ResourcePackInfo$Builder {
   private UUID id;
   private URI uri;
   private String hash;

   @NotNull
   @Override
   public ResourcePackInfo$Builder id(@NotNull UUID var1) {
      this.id = Objects.requireNonNull(var1, "id");
      return this;
   }

   @NotNull
   @Override
   public ResourcePackInfo$Builder uri(@NotNull URI var1) {
      this.uri = Objects.requireNonNull(var1, "uri");
      if (this.id == null) {
         this.id = UUID.nameUUIDFromBytes(var1.toString().getBytes(StandardCharsets.UTF_8));
      }

      return this;
   }

   @NotNull
   @Override
   public ResourcePackInfo$Builder hash(@NotNull String var1) {
      this.hash = Objects.requireNonNull(var1, "hash");
      return this;
   }

   @NotNull
   @Override
   public ResourcePackInfo build() {
      return new ResourcePackInfoImpl(this.id, this.uri, this.hash);
   }

   @NotNull
   @Override
   public CompletableFuture<ResourcePackInfo> computeHashAndBuild(@NotNull Executor var1) {
      return ResourcePackInfoImpl.computeHash(Objects.requireNonNull(this.uri, "uri"), var1).thenApply(var1x -> {
         this.hash(var1x);
         return this.build();
      });
   }
}
