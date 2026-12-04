package nexus.libs.kyori.adventure.resource;

import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ResourcePackRequest$Builder extends AbstractBuilder<ResourcePackRequest>, ResourcePackRequestLike {
   @Contract("_, _ -> this")
   @NotNull
   ResourcePackRequest$Builder packs(@NotNull ResourcePackInfoLike var1, @NotNull ResourcePackInfoLike... var2);

   @Contract("_ -> this")
   @NotNull
   ResourcePackRequest$Builder packs(@NotNull Iterable<? extends ResourcePackInfoLike> var1);

   @Contract("_ -> this")
   @NotNull
   ResourcePackRequest$Builder callback(@NotNull ResourcePackCallback var1);

   @Contract("_ -> this")
   @NotNull
   ResourcePackRequest$Builder replace(boolean var1);

   @Contract("_ -> this")
   @NotNull
   ResourcePackRequest$Builder required(boolean var1);

   @Contract("_ -> this")
   @NotNull
   ResourcePackRequest$Builder prompt(@Nullable Component var1);

   @NotNull
   @Override
   default ResourcePackRequest asResourcePackRequest() {
      return this.build();
   }
}
