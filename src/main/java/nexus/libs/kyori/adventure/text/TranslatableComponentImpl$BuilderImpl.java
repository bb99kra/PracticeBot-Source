package nexus.libs.kyori.adventure.text;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TranslatableComponentImpl$BuilderImpl
   extends AbstractComponentBuilder<TranslatableComponent, TranslatableComponent$Builder>
   implements TranslatableComponent$Builder {
   @Nullable
   private String key;
   @Nullable
   private String fallback;
   private List<TranslationArgument> args = Collections.emptyList();

   TranslatableComponentImpl$BuilderImpl() {
   }

   TranslatableComponentImpl$BuilderImpl(@NotNull TranslatableComponent var1) {
      super(var1);
      this.key = var1.key();
      this.args = var1.arguments();
      this.fallback = var1.fallback();
   }

   @NotNull
   @Override
   public TranslatableComponent$Builder key(@NotNull String var1) {
      this.key = var1;
      return this;
   }

   @NotNull
   @Override
   public TranslatableComponent$Builder arguments(@NotNull ComponentLike... var1) {
      Objects.requireNonNull(var1, "args");
      return var1.length == 0 ? this.arguments(Collections.emptyList()) : this.arguments(Arrays.asList(var1));
   }

   @NotNull
   @Override
   public TranslatableComponent$Builder arguments(@NotNull List<? extends ComponentLike> var1) {
      this.args = TranslatableComponentImpl.asArguments(Objects.requireNonNull(var1, "args"));
      return this;
   }

   @NotNull
   @Override
   public TranslatableComponent$Builder fallback(@Nullable String var1) {
      this.fallback = var1;
      return this;
   }

   @NotNull
   public TranslatableComponent build() {
      if (this.key == null) {
         throw new IllegalStateException("key must be set");
      } else {
         return TranslatableComponentImpl.create(this.children, this.buildStyle(), this.key, this.fallback, this.args);
      }
   }
}
