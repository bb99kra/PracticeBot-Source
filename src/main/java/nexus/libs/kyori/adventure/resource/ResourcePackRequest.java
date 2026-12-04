package nexus.libs.kyori.adventure.resource;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ResourcePackRequest extends ResourcePackRequestLike, Examinable {
   @NotNull
   static ResourcePackRequest addingRequest(@NotNull ResourcePackInfoLike var0, @NotNull ResourcePackInfoLike... var1) {
      return resourcePackRequest().packs(var0, var1).replace(false).build();
   }

   @NotNull
   static ResourcePackRequest$Builder resourcePackRequest() {
      return new ResourcePackRequestImpl$BuilderImpl();
   }

   @NotNull
   static ResourcePackRequest$Builder resourcePackRequest(@NotNull ResourcePackRequest var0) {
      return new ResourcePackRequestImpl$BuilderImpl(Objects.requireNonNull(var0, "existing"));
   }

   @NotNull
   List<ResourcePackInfo> packs();

   @NotNull
   ResourcePackRequest packs(@NotNull Iterable<? extends ResourcePackInfoLike> var1);

   @NotNull
   ResourcePackCallback callback();

   @NotNull
   ResourcePackRequest callback(@NotNull ResourcePackCallback var1);

   boolean replace();

   @NotNull
   ResourcePackRequest replace(boolean var1);

   boolean required();

   @Nullable
   Component prompt();

   @NotNull
   @Override
   default ResourcePackRequest asResourcePackRequest() {
      return this;
   }
}
