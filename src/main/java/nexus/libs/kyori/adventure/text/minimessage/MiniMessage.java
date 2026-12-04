package nexus.libs.kyori.adventure.text.minimessage;

import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tree.Node$Root;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.jetbrains.annotations.NotNull;

public interface MiniMessage extends ComponentSerializer<Component, Component, String> {
   @NotNull
   static MiniMessage miniMessage() {
      return MiniMessageImpl$Instances.INSTANCE;
   }

   @NotNull
   String escapeTags(@NotNull String var1);

   @NotNull
   String escapeTags(@NotNull String var1, @NotNull TagResolver var2);

   @NotNull
   default String escapeTags(@NotNull String var1, @NotNull TagResolver... var2) {
      return this.escapeTags(var1, TagResolver.resolver(var2));
   }

   @NotNull
   String stripTags(@NotNull String var1);

   @NotNull
   String stripTags(@NotNull String var1, @NotNull TagResolver var2);

   @NotNull
   default String stripTags(@NotNull String var1, @NotNull TagResolver... var2) {
      return this.stripTags(var1, TagResolver.resolver(var2));
   }

   @NotNull
   Component deserialize(@NotNull String var1, @NotNull Pointered var2);

   @NotNull
   Component deserialize(@NotNull String var1, @NotNull TagResolver var2);

   @NotNull
   Component deserialize(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver var3);

   @NotNull
   default Component deserialize(@NotNull String var1, @NotNull TagResolver... var2) {
      return this.deserialize(var1, TagResolver.resolver(var2));
   }

   @NotNull
   default Component deserialize(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver... var3) {
      return this.deserialize(var1, var2, TagResolver.resolver(var3));
   }

   Node$Root deserializeToTree(@NotNull String var1);

   Node$Root deserializeToTree(@NotNull String var1, @NotNull Pointered var2);

   Node$Root deserializeToTree(@NotNull String var1, @NotNull TagResolver var2);

   Node$Root deserializeToTree(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver var3);

   default Node$Root deserializeToTree(@NotNull String var1, @NotNull TagResolver... var2) {
      return this.deserializeToTree(var1, TagResolver.resolver(var2));
   }

   default Node$Root deserializeToTree(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver... var3) {
      return this.deserializeToTree(var1, var2, TagResolver.resolver(var3));
   }

   boolean strict();

   @NotNull
   TagResolver tags();

   static MiniMessage$Builder builder() {
      return new MiniMessageImpl$BuilderImpl();
   }
}
