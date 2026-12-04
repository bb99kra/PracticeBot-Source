package nexus.libs.kyori.option.value;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nexus.libs.kyori.option.Option;

final class ValueSources$EnvironmentVariable implements ValueSource {
   private static final Pattern ENVIRONMENT_SUBST_PATTERN = Pattern.compile("[:\\-/]");
   private static final String ENVIRONMENT_VAR_SEPARATOR = "_";
   private final String prefix;

   ValueSources$EnvironmentVariable(String var1) {
      this.prefix = var1.isEmpty() ? "" : var1.toUpperCase(Locale.ROOT) + "_";
   }

   @Override
   public <T> T value(Option<T> var1) {
      StringBuffer var2 = new StringBuffer(var1.id().length() + this.prefix.length());
      var2.append(this.prefix);
      Matcher var3 = ENVIRONMENT_SUBST_PATTERN.matcher(var1.id());

      while (var3.find()) {
         var3.appendReplacement(var2, "_");
      }

      var3.appendTail(var2);
      String var4 = System.getenv(var2.toString().toUpperCase(Locale.ROOT));
      return (T)(var4 == null ? null : var1.valueType().parse(var4));
   }
}
