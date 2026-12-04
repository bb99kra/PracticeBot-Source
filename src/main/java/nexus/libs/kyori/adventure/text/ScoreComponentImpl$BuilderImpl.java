package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ScoreComponentImpl$BuilderImpl extends AbstractComponentBuilder<ScoreComponent, ScoreComponent$Builder> implements ScoreComponent$Builder {
   @Nullable
   private String name;
   @Nullable
   private String objective;
   @Nullable
   private String value;

   ScoreComponentImpl$BuilderImpl() {
   }

   ScoreComponentImpl$BuilderImpl(@NotNull ScoreComponent var1) {
      super(var1);
      this.name = var1.name();
      this.objective = var1.objective();
      this.value = var1.value();
   }

   @NotNull
   @Override
   public ScoreComponent$Builder name(@NotNull String var1) {
      this.name = Objects.requireNonNull(var1, "name");
      return this;
   }

   @NotNull
   @Override
   public ScoreComponent$Builder objective(@NotNull String var1) {
      this.objective = Objects.requireNonNull(var1, "objective");
      return this;
   }

   @Deprecated
   @NotNull
   @Override
   public ScoreComponent$Builder value(@Nullable String var1) {
      this.value = var1;
      return this;
   }

   @NotNull
   public ScoreComponent build() {
      if (this.name == null) {
         throw new IllegalStateException("name must be set");
      } else if (this.objective == null) {
         throw new IllegalStateException("objective must be set");
      } else {
         return ScoreComponentImpl.create(this.children, this.buildStyle(), this.name, this.objective, this.value);
      }
   }
}
