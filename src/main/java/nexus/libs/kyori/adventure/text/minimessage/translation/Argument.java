package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.Objects;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.TranslationArgumentLike;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;

public final class Argument {
   private Argument() {
   }

   @NotNull
   public static ComponentLike bool(@TagPattern @NotNull String var0, boolean var1) {
      return argument(var0, TranslationArgument.bool(var1));
   }

   @NotNull
   public static ComponentLike numeric(@TagPattern @NotNull String var0, @NotNull Number var1) {
      return argument(var0, TranslationArgument.numeric(var1));
   }

   @Deprecated
   @NotNull
   public static ComponentLike numeric(@TagPattern @NotNull String var0, @NotNull String var1) {
      return string(var0, var1);
   }

   @NotNull
   public static ComponentLike string(@TagPattern @NotNull String var0, @NotNull String var1) {
      return argument(var0, TranslationArgument.component(Component.text(var1)));
   }

   @NotNull
   public static ComponentLike component(@TagPattern @NotNull String var0, @NotNull ComponentLike var1) {
      return argument(var0, TranslationArgument.component(var1));
   }

   @NotNull
   public static ComponentLike argument(@TagPattern @NotNull String var0, @NotNull TranslationArgumentLike var1) {
      return argument(var0, Objects.requireNonNull(var1, "argument").asTranslationArgument());
   }

   @NotNull
   public static ComponentLike argument(@TagPattern @NotNull String var0, @NotNull TranslationArgument var1) {
      return Component.virtual(Void.class, new MiniMessageTranslatorArgument<>(var0, Objects.requireNonNull(var1, "argument")));
   }

   @NotNull
   public static ComponentLike tag(@TagPattern @NotNull String var0, @NotNull Tag var1) {
      return Component.virtual(Void.class, new MiniMessageTranslatorArgument<>(var0, Objects.requireNonNull(var1, "tag")));
   }

   @NotNull
   public static ComponentLike tagResolver(@NotNull TagResolver... var0) {
      return tagResolver(TagResolver.resolver(var0));
   }

   @NotNull
   public static ComponentLike tagResolver(@NotNull Iterable<TagResolver> var0) {
      return tagResolver(TagResolver.resolver(var0));
   }

   @NotNull
   public static ComponentLike tagResolver(@NotNull TagResolver var0) {
      return Component.virtual(Void.class, new MiniMessageTranslatorArgument<>("unused", Objects.requireNonNull(var0, "tagResolver")));
   }

   @NotNull
   public static ComponentLike target(@NotNull Pointered var0) {
      return Component.virtual(Void.class, new MiniMessageTranslatorTarget(Objects.requireNonNull(var0, "target")));
   }
}
