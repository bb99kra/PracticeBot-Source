package nexus.libs.kyori.option;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.Consumer;

final class OptionStateImpl$VersionedBuilderImpl implements OptionState$VersionedBuilder {
   private final OptionSchema schema;
   private final Map<Integer, OptionStateImpl$BuilderImpl> builders = new TreeMap<>();

   OptionStateImpl$VersionedBuilderImpl(OptionSchema var1) {
      this.schema = var1;
   }

   @Override
   public OptionState$Versioned build() {
      if (this.builders.isEmpty()) {
         return new OptionStateImpl$VersionedImpl(this.schema, Collections.emptySortedMap(), 0, this.schema.emptyState());
      } else {
         TreeMap var1 = new TreeMap();

         for (Entry var3 : this.builders.entrySet()) {
            var1.put((Integer)var3.getKey(), ((OptionStateImpl$BuilderImpl)var3.getValue()).build());
         }

         return new OptionStateImpl$VersionedImpl(
            this.schema, var1, (Integer)var1.lastKey(), OptionStateImpl$VersionedImpl.flattened(this.schema, var1, (Integer)var1.lastKey())
         );
      }
   }

   @Override
   public OptionState$VersionedBuilder version(int var1, Consumer<OptionState$Builder> var2) {
      Objects.requireNonNull(var2, "versionBuilder").accept(this.builders.computeIfAbsent(var1, var1x -> new OptionStateImpl$BuilderImpl(this.schema)));
      return this;
   }
}
