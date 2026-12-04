package nexus.libs.kyori.option;

import java.util.Objects;
import java.util.Set;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface OptionSchema {
   static OptionSchema$Mutable globalSchema() {
      return OptionSchemaImpl$Instances.GLOBAL;
   }

   static OptionSchema$Mutable childSchema(OptionSchema var0) {
      OptionSchemaImpl var1;
      if (var0 instanceof OptionSchemaImpl$MutableImpl) {
         var1 = (OptionSchemaImpl)((OptionSchema$Mutable)var0).frozenView();
      } else {
         var1 = (OptionSchemaImpl)var0;
      }

      return new OptionSchemaImpl$MutableImpl(new OptionSchemaImpl(Objects.requireNonNull(var1, "impl")));
   }

   static OptionSchema$Mutable emptySchema() {
      return new OptionSchemaImpl$MutableImpl(new OptionSchemaImpl(null));
   }

   Set<Option<?>> knownOptions();

   boolean has(Option<?> var1);

   OptionState$Builder stateBuilder();

   OptionState$VersionedBuilder versionedStateBuilder();

   OptionState emptyState();
}
