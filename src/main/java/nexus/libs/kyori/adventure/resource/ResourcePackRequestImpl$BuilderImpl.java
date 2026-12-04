package nexus.libs.kyori.adventure.resource;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.MonkeyBars;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ResourcePackRequestImpl$BuilderImpl implements ResourcePackRequest$Builder {
   private List<ResourcePackInfo> packs;
   private ResourcePackCallback cb;
   private boolean replace;
   private boolean required;
   @Nullable
   private Component prompt;

   ResourcePackRequestImpl$BuilderImpl() {
      this.packs = Collections.emptyList();
      this.cb = ResourcePackCallback.noOp();
      this.replace = false;
   }

   ResourcePackRequestImpl$BuilderImpl(@NotNull ResourcePackRequest var1) {
      this.packs = var1.packs();
      this.cb = var1.callback();
      this.replace = var1.replace();
      this.required = var1.required();
      this.prompt = var1.prompt();
   }

   @NotNull
   @Override
   public ResourcePackRequest$Builder packs(@NotNull ResourcePackInfoLike var1, @NotNull ResourcePackInfoLike... var2) {
      this.packs = MonkeyBars.nonEmptyArrayToList(ResourcePackInfoLike::asResourcePackInfo, var1, var2);
      return this;
   }

   @NotNull
   @Override
   public ResourcePackRequest$Builder packs(@NotNull Iterable<? extends ResourcePackInfoLike> var1) {
      this.packs = MonkeyBars.toUnmodifiableList(ResourcePackInfoLike::asResourcePackInfo, var1);
      return this;
   }

   @NotNull
   @Override
   public ResourcePackRequest$Builder callback(@NotNull ResourcePackCallback var1) {
      this.cb = Objects.requireNonNull(var1, "cb");
      return this;
   }

   @NotNull
   @Override
   public ResourcePackRequest$Builder replace(boolean var1) {
      this.replace = var1;
      return this;
   }

   @NotNull
   @Override
   public ResourcePackRequest$Builder required(boolean var1) {
      this.required = var1;
      return this;
   }

   @NotNull
   @Override
   public ResourcePackRequest$Builder prompt(@Nullable Component var1) {
      this.prompt = var1;
      return this;
   }

   @NotNull
   public ResourcePackRequest build() {
      return new ResourcePackRequestImpl(this.packs, this.cb, this.replace, this.required, this.prompt);
   }
}
