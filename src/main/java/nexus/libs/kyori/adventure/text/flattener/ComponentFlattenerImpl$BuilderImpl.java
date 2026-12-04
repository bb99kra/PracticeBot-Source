package nexus.libs.kyori.adventure.text.flattener;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import nexus.libs.kyori.adventure.internal.properties.AdventureProperties;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ComponentFlattenerImpl$BuilderImpl implements ComponentFlattener$Builder {
   private final InheritanceAwareMap$Builder<Component, ComponentFlattenerImpl$Handler> flatteners;
   @Nullable
   private Function<Component, String> unknownHandler;
   private int maxNestedDepth = AdventureProperties.DEFAULT_FLATTENER_NESTING_LIMIT.valueOr(-1);

   ComponentFlattenerImpl$BuilderImpl() {
      this.flatteners = InheritanceAwareMap.<Component, ComponentFlattenerImpl$Handler>builder().strict(true);
   }

   ComponentFlattenerImpl$BuilderImpl(InheritanceAwareMap<Component, ComponentFlattenerImpl$Handler> var1, @Nullable Function<Component, String> var2, int var3) {
      this.flatteners = InheritanceAwareMap.<Component, ComponentFlattenerImpl$Handler>builder(var1).strict(true);
      this.unknownHandler = var2;
      this.maxNestedDepth = var3;
   }

   @NotNull
   public ComponentFlattener build() {
      return new ComponentFlattenerImpl(this.flatteners.build(), this.unknownHandler, this.maxNestedDepth);
   }

   @Override
   public <T extends Component> ComponentFlattener$Builder mapper(@NotNull Class<T> var1, @NotNull Function<T, String> var2) {
      this.flatteners.put(var1, (var1x, var2x, var3, var4, var5) -> var3.component((String)var2.apply(var2x)));
      return this;
   }

   @Override
   public <T extends Component> ComponentFlattener$Builder complexMapper(@NotNull Class<T> var1, @NotNull BiConsumer<T, Consumer<Component>> var2) {
      this.flatteners
         .put(var1, (var1x, var2x, var3, var4, var5) -> var2.accept(var2x, var4x -> ComponentFlattenerImpl.access$000(var1x, var4x, var3, var4, var5 + 1)));
      return this;
   }

   @Override
   public ComponentFlattener$Builder unknownMapper(@Nullable Function<Component, String> var1) {
      this.unknownHandler = var1;
      return this;
   }

   @NotNull
   @Override
   public ComponentFlattener$Builder nestingLimit(int var1) {
      if (var1 != -1 && var1 < 1) {
         throw new IllegalArgumentException("limit must be positive or ComponentFlattener.NO_NESTING_LIMIT");
      } else {
         this.maxNestedDepth = var1;
         return this;
      }
   }
}
