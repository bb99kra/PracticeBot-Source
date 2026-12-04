package nexus.libs.kyori.adventure.text.minimessage;

import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface MiniMessage$Builder extends AbstractBuilder<MiniMessage> {
   @NotNull
   MiniMessage$Builder tags(@NotNull TagResolver var1);

   @NotNull
   MiniMessage$Builder editTags(@NotNull Consumer<TagResolver$Builder> var1);

   @NotNull
   MiniMessage$Builder strict(boolean var1);

   @NotNull
   MiniMessage$Builder emitVirtuals(boolean var1);

   @NotNull
   MiniMessage$Builder debug(@Nullable Consumer<String> var1);

   @NotNull
   MiniMessage$Builder postProcessor(@NotNull UnaryOperator<Component> var1);

   @NotNull
   MiniMessage$Builder preProcessor(@NotNull UnaryOperator<String> var1);

   @NotNull
   MiniMessage build();
}
