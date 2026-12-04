package nexus.libs.kyori.option.value;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nexus.libs.kyori.option.Option;

final class ValueSources$SystemProperty implements ValueSource {
   private static final Pattern SYSTEM_PROP_SUBST_PATTERN = Pattern.compile("[:/]");
   private static final String SYSTEM_PROPERTY_SEPARATOR = ".";
   private final String prefix;

   ValueSources$SystemProperty(String var1) {
      this.prefix = var1.isEmpty() ? "" : var1 + ".";
   }

   @Override
   public <T> T value(Option<T> var1) {
      StringBuffer var2 = new StringBuffer(var1.id().length() + this.prefix.length());
      var2.append(this.prefix);
      Matcher var3 = SYSTEM_PROP_SUBST_PATTERN.matcher(var1.id());

      while (var3.find()) {
         var3.appendReplacement(var2, ".");
      }

      var3.appendTail(var2);
      String var4 = System.getProperty(var2.toString());
      return (T)(var4 == null ? null : var1.valueType().parse(var4));
   }
}
