package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;
import org.jetbrains.annotations.Debug.Renderer;

@Deprecated
@ScheduledForRemoval(
   inVersion = "5.0.0"
)
@Renderer(
   text = "this.debuggerString()",
   childrenArray = "this.children().toArray()",
   hasChildren = "!this.children().isEmpty()"
)
public abstract class AbstractComponent implements Component {
   protected final List<Component> children;
   protected final Style style;

   protected AbstractComponent(@NotNull List<? extends ComponentLike> var1, @NotNull Style var2) {
      this.children = ComponentLike.asComponents(var1, IS_NOT_EMPTY);
      this.style = var2;
   }

   @NotNull
   @Override
   public final List<Component> children() {
      return this.children;
   }

   @NotNull
   @Override
   public final Style style() {
      return this.style;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AbstractComponent)) {
         return false;
      } else {
         AbstractComponent var2 = (AbstractComponent)var1;
         return Objects.equals(this.children, var2.children) && Objects.equals(this.style, var2.style);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.children.hashCode();
      return 31 * var1 + this.style.hashCode();
   }

   @Override
   public abstract String toString();

   @NotNull
   @Override
   public ComponentBuilder<?, ?> toBuilder() {
      return ((BuildableComponent)this).toBuilder();
   }

   private String debuggerString() {
      Stream var1 = this.examinableProperties().filter(var0 -> !var0.name().equals("children"));
      return StringExaminer.simpleEscaping().examine(this.examinableName(), var1);
   }
}
