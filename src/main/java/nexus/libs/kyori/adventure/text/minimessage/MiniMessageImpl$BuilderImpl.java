package nexus.libs.kyori.adventure.text.minimessage;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageImpl$BuilderImpl implements MiniMessage$Builder {
   private TagResolver tagResolver = TagResolver.standard();
   private boolean strict = false;
   private boolean emitVirtuals = true;
   private Consumer<String> debug = null;
   private UnaryOperator<Component> postProcessor = MiniMessageImpl.DEFAULT_COMPACTING_METHOD;
   private UnaryOperator<String> preProcessor = MiniMessageImpl.DEFAULT_NO_OP;

   MiniMessageImpl$BuilderImpl() {
      MiniMessageImpl.BUILDER.accept(this);
   }

   MiniMessageImpl$BuilderImpl(MiniMessageImpl var1) {
      this();
      this.tagResolver = var1.parser.tagResolver;
      this.strict = MiniMessageImpl.access$100(var1);
      this.debug = MiniMessageImpl.access$200(var1);
      this.postProcessor = MiniMessageImpl.access$300(var1);
      this.preProcessor = MiniMessageImpl.access$400(var1);
   }

   @NotNull
   @Override
   public MiniMessage$Builder tags(@NotNull TagResolver var1) {
      this.tagResolver = Objects.requireNonNull(var1, "tags");
      return this;
   }

   @NotNull
   @Override
   public MiniMessage$Builder editTags(@NotNull Consumer<TagResolver$Builder> var1) {
      Objects.requireNonNull(var1, "adder");
      TagResolver$Builder var2 = TagResolver.builder().resolver(this.tagResolver);
      var1.accept(var2);
      this.tagResolver = var2.build();
      return this;
   }

   @NotNull
   @Override
   public MiniMessage$Builder strict(boolean var1) {
      this.strict = var1;
      return this;
   }

   @NotNull
   @Override
   public MiniMessage$Builder emitVirtuals(boolean var1) {
      this.emitVirtuals = var1;
      return this;
   }

   @NotNull
   @Override
   public MiniMessage$Builder debug(@Nullable Consumer<String> var1) {
      this.debug = var1;
      return this;
   }

   @NotNull
   @Override
   public MiniMessage$Builder postProcessor(@NotNull UnaryOperator<Component> var1) {
      this.postProcessor = Objects.requireNonNull(var1, "postProcessor");
      return this;
   }

   @NotNull
   @Override
   public MiniMessage$Builder preProcessor(@NotNull UnaryOperator<String> var1) {
      this.preProcessor = Objects.requireNonNull(var1, "preProcessor");
      return this;
   }

   @NotNull
   @Override
   public MiniMessage build() {
      return new MiniMessageImpl(this.tagResolver, this.strict, this.emitVirtuals, this.debug, this.preProcessor, this.postProcessor);
   }
}
