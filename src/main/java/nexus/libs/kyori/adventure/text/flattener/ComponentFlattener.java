package nexus.libs.kyori.adventure.text.flattener;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ComponentFlattener extends Buildable<ComponentFlattener, ComponentFlattener$Builder> {
   int NO_NESTING_LIMIT = -1;

   @NotNull
   static ComponentFlattener$Builder builder() {
      return new ComponentFlattenerImpl$BuilderImpl();
   }

   @NotNull
   static ComponentFlattener basic() {
      return ComponentFlattenerImpl.BASIC;
   }

   @NotNull
   static ComponentFlattener textOnly() {
      return ComponentFlattenerImpl.TEXT_ONLY;
   }

   void flatten(@NotNull Component var1, @NotNull FlattenerListener var2);
}
