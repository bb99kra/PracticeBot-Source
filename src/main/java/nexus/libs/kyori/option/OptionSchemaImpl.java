package nexus.libs.kyori.option;

import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class OptionSchemaImpl implements OptionSchema {
   final OptionState emptyState;
   final ConcurrentMap<String, Option<?>> options = new ConcurrentHashMap<>();

   OptionSchemaImpl(OptionSchemaImpl var1) {
      if (var1 != null) {
         this.options.putAll(var1.options);
      }

      this.emptyState = new OptionStateImpl(this, new IdentityHashMap<>());
   }

   @Override
   public Set<Option<?>> knownOptions() {
      return Collections.unmodifiableSet(new HashSet<>(this.options.values()));
   }

   @Override
   public boolean has(Option<?> var1) {
      Option var2 = this.options.get(var1.id());
      return var2 != null && var2.equals(var1);
   }

   @Override
   public OptionState$Builder stateBuilder() {
      return new OptionStateImpl$BuilderImpl(this);
   }

   @Override
   public OptionState$VersionedBuilder versionedStateBuilder() {
      return new OptionStateImpl$VersionedBuilderImpl(this);
   }

   @Override
   public OptionState emptyState() {
      return this.emptyState;
   }

   @Override
   public String toString() {
      return "OptionSchemaImpl{options=" + this.options + '}';
   }
}
