package nexus.libs.kyori.adventure.text.minimessage;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tree.Node$Root;
import nexus.libs.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageImpl implements MiniMessage {
   private static final Optional<MiniMessage$Provider> SERVICE = Services.service(MiniMessage$Provider.class);
   static final Consumer<MiniMessage$Builder> BUILDER = SERVICE.map(MiniMessage$Provider::builder).orElseGet(() -> var0 -> {});
   static final UnaryOperator<String> DEFAULT_NO_OP = UnaryOperator.identity();
   static final UnaryOperator<Component> DEFAULT_COMPACTING_METHOD = Component::compact;
   private final boolean strict;
   private final boolean emitVirtuals;
   @Nullable
   private final Consumer<String> debugOutput;
   private final UnaryOperator<Component> postProcessor;
   private final UnaryOperator<String> preProcessor;
   final MiniMessageParser parser;

   MiniMessageImpl(
      @NotNull TagResolver var1,
      boolean var2,
      boolean var3,
      @Nullable Consumer<String> var4,
      @NotNull UnaryOperator<String> var5,
      @NotNull UnaryOperator<Component> var6
   ) {
      this.parser = new MiniMessageParser(var1);
      this.strict = var2;
      this.emitVirtuals = var3;
      this.debugOutput = var4;
      this.preProcessor = var5;
      this.postProcessor = var6;
   }

   @NotNull
   public Component deserialize(@NotNull String var1) {
      return this.parser.parseFormat(this.newContext(var1, null, null));
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull String var1, @NotNull Pointered var2) {
      return this.parser.parseFormat(this.newContext(var1, Objects.requireNonNull(var2, "target"), null));
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull String var1, @NotNull TagResolver var2) {
      return this.parser.parseFormat(this.newContext(var1, null, Objects.requireNonNull(var2, "tagResolver")));
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver var3) {
      return this.parser.parseFormat(this.newContext(var1, Objects.requireNonNull(var2, "target"), Objects.requireNonNull(var3, "tagResolver")));
   }

   @Override
   public Node$Root deserializeToTree(@NotNull String var1) {
      return this.parser.parseToTree(this.newContext(var1, null, null));
   }

   @Override
   public Node$Root deserializeToTree(@NotNull String var1, @NotNull Pointered var2) {
      return this.parser.parseToTree(this.newContext(var1, Objects.requireNonNull(var2, "target"), null));
   }

   @Override
   public Node$Root deserializeToTree(@NotNull String var1, @NotNull TagResolver var2) {
      return this.parser.parseToTree(this.newContext(var1, null, Objects.requireNonNull(var2, "tagResolver")));
   }

   @Override
   public Node$Root deserializeToTree(@NotNull String var1, @NotNull Pointered var2, @NotNull TagResolver var3) {
      return this.parser.parseToTree(this.newContext(var1, Objects.requireNonNull(var2, "target"), Objects.requireNonNull(var3, "tagResolver")));
   }

   @NotNull
   public String serialize(@NotNull Component var1) {
      return MiniMessageSerializer.serialize(var1, this.serialResolver(null), this.strict);
   }

   private SerializableResolver serialResolver(@Nullable TagResolver var1) {
      if (var1 == null) {
         if (this.parser.tagResolver instanceof SerializableResolver) {
            return (SerializableResolver)this.parser.tagResolver;
         }
      } else {
         TagResolver var2 = TagResolver.resolver(this.parser.tagResolver, var1);
         if (var2 instanceof SerializableResolver) {
            return (SerializableResolver)var2;
         }
      }

      return (SerializableResolver)TagResolver.empty();
   }

   @NotNull
   @Override
   public String escapeTags(@NotNull String var1) {
      return this.parser.escapeTokens(this.newContext(var1, null, null));
   }

   @NotNull
   @Override
   public String escapeTags(@NotNull String var1, @NotNull TagResolver var2) {
      return this.parser.escapeTokens(this.newContext(var1, null, var2));
   }

   @NotNull
   @Override
   public String stripTags(@NotNull String var1) {
      return this.parser.stripTokens(this.newContext(var1, null, null));
   }

   @NotNull
   @Override
   public String stripTags(@NotNull String var1, @NotNull TagResolver var2) {
      return this.parser.stripTokens(this.newContext(var1, null, var2));
   }

   @Override
   public boolean strict() {
      return this.strict;
   }

   @NotNull
   @Override
   public TagResolver tags() {
      return this.parser.tagResolver;
   }

   @NotNull
   private ContextImpl newContext(@NotNull String var1, @Nullable Pointered var2, @Nullable TagResolver var3) {
      Objects.requireNonNull(var1, "input");
      return new ContextImpl(this.strict, this.emitVirtuals, this.debugOutput, var1, this, var2, var3, this.preProcessor, this.postProcessor);
   }
}
