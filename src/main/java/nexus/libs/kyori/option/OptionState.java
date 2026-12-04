package nexus.libs.kyori.option;

import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface OptionState {
   @Deprecated
   static OptionState emptyOptionState() {
      return OptionSchema.globalSchema().emptyState();
   }

   @Deprecated
   static OptionState$Builder optionState() {
      return OptionSchema.globalSchema().stateBuilder();
   }

   @Deprecated
   static OptionState$VersionedBuilder versionedOptionState() {
      return OptionSchema.globalSchema().versionedStateBuilder();
   }

   OptionSchema schema();

   boolean has(Option<?> var1);

   <V> V value(Option<V> var1);
}
