package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class EntityNBTComponentImpl$BuilderImpl
   extends AbstractNBTComponentBuilder<EntityNBTComponent, EntityNBTComponent$Builder>
   implements EntityNBTComponent$Builder {
   @Nullable
   private String selector;

   EntityNBTComponentImpl$BuilderImpl() {
   }

   EntityNBTComponentImpl$BuilderImpl(@NotNull EntityNBTComponent var1) {
      super(var1);
      this.selector = var1.selector();
   }

   @Override
   public EntityNBTComponent$Builder selector(@NotNull String var1) {
      this.selector = Objects.requireNonNull(var1, "selector");
      return this;
   }

   @NotNull
   public EntityNBTComponent build() {
      if (this.nbtPath == null) {
         throw new IllegalStateException("nbt path must be set");
      } else if (this.selector == null) {
         throw new IllegalStateException("selector must be set");
      } else {
         return EntityNBTComponentImpl.create(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.separator, this.selector);
      }
   }
}
