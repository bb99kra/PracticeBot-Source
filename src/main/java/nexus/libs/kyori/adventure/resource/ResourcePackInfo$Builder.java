package nexus.libs.kyori.adventure.resource;

import java.net.URI;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ResourcePackInfo$Builder extends AbstractBuilder<ResourcePackInfo>, ResourcePackInfoLike {
   @Contract("_ -> this")
   @NotNull
   ResourcePackInfo$Builder id(@NotNull UUID var1);

   @Contract("_ -> this")
   @NotNull
   ResourcePackInfo$Builder uri(@NotNull URI var1);

   @Contract("_ -> this")
   @NotNull
   ResourcePackInfo$Builder hash(@NotNull String var1);

   @NotNull
   ResourcePackInfo build();

   @NotNull
   default CompletableFuture<ResourcePackInfo> computeHashAndBuild() {
      return this.computeHashAndBuild(ForkJoinPool.commonPool());
   }

   @NotNull
   CompletableFuture<ResourcePackInfo> computeHashAndBuild(@NotNull Executor var1);

   @NotNull
   @Override
   default ResourcePackInfo asResourcePackInfo() {
      return this.build();
   }
}
