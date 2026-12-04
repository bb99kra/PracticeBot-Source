package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import org.jetbrains.annotations.NotNull;

public final class Placeholder {
   private Placeholder() {
   }

   public static TagResolver$Single parsed(@TagPattern @NotNull String var0, @NotNull String var1) {
      return TagResolver.resolver(var0, Tag.preProcessParsed(var1));
   }

   public static TagResolver$Single unparsed(@TagPattern @NotNull String var0, @NotNull String var1) {
      Objects.requireNonNull(var1, "value");
      return component(var0, Component.text(var1));
   }

   public static TagResolver$Single component(@TagPattern @NotNull String var0, @NotNull ComponentLike var1) {
      return TagResolver.resolver(var0, Tag.selfClosingInserting(var1));
   }

   public static TagResolver$Single styling(@TagPattern @NotNull String var0, @NotNull StyleBuilderApplicable... var1) {
      return TagResolver.resolver(var0, Tag.styling(var1));
   }
}
