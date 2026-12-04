package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import org.jetbrains.annotations.NotNull;

final class ObjectComponentImpl$BuilderImpl extends AbstractComponentBuilder<ObjectComponent, ObjectComponent$Builder> implements ObjectComponent$Builder {
   private ObjectContents objectContents;

   ObjectComponentImpl$BuilderImpl() {
   }

   ObjectComponentImpl$BuilderImpl(@NotNull ObjectComponent var1) {
      super(var1);
      this.objectContents = var1.contents();
   }

   @NotNull
   @Override
   public ObjectComponent$Builder contents(@NotNull ObjectContents var1) {
      this.objectContents = Objects.requireNonNull(var1, "contents");
      return this;
   }

   @NotNull
   public ObjectComponent build() {
      if (this.objectContents == null) {
         throw new IllegalStateException("contents must be set");
      } else {
         return ObjectComponentImpl.create(this.children, this.buildStyle(), this.objectContents);
      }
   }
}
