package nexus.libs.kyori.adventure.text.minimessage;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.ParsingExceptionImpl;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TagPart;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class ContextImpl implements Context {
   private static final Token[] EMPTY_TOKEN_ARRAY = new Token[0];
   private final boolean strict;
   private final boolean emitVirtuals;
   private final Consumer<String> debugOutput;
   private String message;
   private final MiniMessage miniMessage;
   @Nullable
   private final Pointered target;
   private final TagResolver tagResolver;
   private final UnaryOperator<String> preProcessor;
   private final UnaryOperator<Component> postProcessor;

   ContextImpl(
      boolean var1,
      boolean var2,
      Consumer<String> var3,
      String var4,
      MiniMessage var5,
      @Nullable Pointered var6,
      @Nullable TagResolver var7,
      @Nullable UnaryOperator<String> var8,
      @Nullable UnaryOperator<Component> var9
   ) {
      this.strict = var1;
      this.emitVirtuals = var2;
      this.debugOutput = var3;
      this.message = var4;
      this.miniMessage = var5;
      this.target = var6;
      this.tagResolver = var7 == null ? TagResolver.empty() : var7;
      this.preProcessor = var8 == null ? UnaryOperator.identity() : var8;
      this.postProcessor = var9 == null ? UnaryOperator.identity() : var9;
   }

   public boolean strict() {
      return this.strict;
   }

   @Override
   public boolean emitVirtuals() {
      return this.emitVirtuals;
   }

   public Consumer<String> debugOutput() {
      return this.debugOutput;
   }

   @NotNull
   public String message() {
      return this.message;
   }

   void message(@NotNull String var1) {
      this.message = var1;
   }

   @NotNull
   public TagResolver extraTags() {
      return this.tagResolver;
   }

   public UnaryOperator<Component> postProcessor() {
      return this.postProcessor;
   }

   public UnaryOperator<String> preProcessor() {
      return this.preProcessor;
   }

   @Nullable
   @Override
   public Pointered target() {
      return this.target;
   }

   @NotNull
   @Override
   public Pointered targetOrThrow() {
      return this.target;
   }

   @NotNull
   @Override
   public <T extends Pointered> T targetAsType(@NotNull Class<T> var1) {
      if (Objects.requireNonNull(var1, "targetClass").isInstance(this.target)) {
         return (T)var1.cast(this.target);
      } else {
         throw this.newException("A target with type " + var1.getSimpleName() + " is required for this deserialization attempt");
      }
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull String var1) {
      return this.deserializeWithOptionalTarget(Objects.requireNonNull(var1, "message"), this.tagResolver);
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull String var1, @NotNull TagResolver var2) {
      Objects.requireNonNull(var1, "message");
      TagResolver var3 = TagResolver.builder().resolver(this.tagResolver).resolver(var2).build();
      return this.deserializeWithOptionalTarget(var1, var3);
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull String var1, @NotNull TagResolver... var2) {
      Objects.requireNonNull(var1, "message");
      TagResolver var3 = TagResolver.builder().resolver(this.tagResolver).resolvers(var2).build();
      return this.deserializeWithOptionalTarget(var1, var3);
   }

   @NotNull
   @Override
   public ParsingException newException(@NotNull String var1) {
      return new ParsingExceptionImpl(var1, this.message, null, false, EMPTY_TOKEN_ARRAY);
   }

   @NotNull
   @Override
   public ParsingException newException(@NotNull String var1, @NotNull ArgumentQueue var2) {
      return new ParsingExceptionImpl(var1, this.message, null, false, tagsToTokens(((ArgumentQueueImpl)var2).args));
   }

   @NotNull
   @Override
   public ParsingException newException(@NotNull String var1, @Nullable Throwable var2, @NotNull ArgumentQueue var3) {
      return new ParsingExceptionImpl(var1, this.message, var2, false, tagsToTokens(((ArgumentQueueImpl)var3).args));
   }

   @NotNull
   private Component deserializeWithOptionalTarget(@NotNull String var1, @NotNull TagResolver var2) {
      return this.target != null ? this.miniMessage.deserialize(var1, this.target, var2) : this.miniMessage.deserialize(var1, var2);
   }

   private static Token[] tagsToTokens(List<? extends Tag$Argument> var0) {
      Token[] var1 = new Token[var0.size()];
      int var2 = 0;

      for (int var3 = var1.length; var2 < var3; var2++) {
         var1[var2] = ((TagPart)var0.get(var2)).token();
      }

      return var1;
   }
}
