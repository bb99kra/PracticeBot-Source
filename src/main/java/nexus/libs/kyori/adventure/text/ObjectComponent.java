package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

public interface ObjectComponent extends BuildableComponent<ObjectComponent, ObjectComponent$Builder>, ScopedComponent<ObjectComponent> {
   @NotNull
   ObjectContents contents();

   @NotNull
   ObjectComponent contents(@NotNull ObjectContents var1);

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("contents", this.contents())), BuildableComponent.super.examinableProperties());
   }
}
