package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SelectorComponent extends BuildableComponent<SelectorComponent, SelectorComponent$Builder>, ScopedComponent<SelectorComponent> {
   @NotNull
   String pattern();

   @Contract(
      pure = true
   )
   @NotNull
   SelectorComponent pattern(@NotNull String var1);

   @Nullable
   Component separator();

   @NotNull
   SelectorComponent separator(@Nullable ComponentLike var1);

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(
         Stream.of(ExaminableProperty.of("pattern", this.pattern()), ExaminableProperty.of("separator", this.separator())),
         BuildableComponent.super.examinableProperties()
      );
   }
}
