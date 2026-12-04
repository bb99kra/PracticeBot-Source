package nexus.libs.kyori.option.value;

final class ValueSources {
   static final ValueSource ENVIRONMENT = new ValueSources$EnvironmentVariable("");
   static final ValueSource SYSTEM_PROPERTIES = new ValueSources$SystemProperty("");

   private ValueSources() {
   }
}
