package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.Option;

@FunctionalInterface
public interface ValueSource {
   static ValueSource environmentVariable() {
      return environmentVariable("");
   }

   static ValueSource environmentVariable(String var0) {
      return new ValueSources$EnvironmentVariable(var0);
   }

   static ValueSource systemProperty() {
      return systemProperty("");
   }

   static ValueSource systemProperty(String var0) {
      return new ValueSources$SystemProperty(var0);
   }

   <T> T value(Option<T> var1);
}
