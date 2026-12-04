package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SelectorComponentImpl$BuilderImpl
   extends AbstractComponentBuilder<SelectorComponent, SelectorComponent$Builder>
   implements SelectorComponent$Builder {
   @Nullable
   private String pattern;
   @Nullable
   private Component separator;

   SelectorComponentImpl$BuilderImpl() {
   }

   SelectorComponentImpl$BuilderImpl(@NotNull SelectorComponent var1) {
      super(var1);
      this.pattern = var1.pattern();
      this.separator = var1.separator();
   }

   @NotNull
   @Override
   public SelectorComponent$Builder pattern(@NotNull String var1) {
      this.pattern = Objects.requireNonNull(var1, "pattern");
      return this;
   }

   @NotNull
   @Override
   public SelectorComponent$Builder separator(@Nullable ComponentLike var1) {
      this.separator = ComponentLike.unbox(var1);
      return this;
   }

   @NotNull
   public SelectorComponent build() {
      if (this.pattern == null) {
         throw new IllegalStateException("pattern must be set");
      } else {
         return SelectorComponentImpl.create(this.children, this.buildStyle(), this.pattern, this.separator);
      }
   }
}
