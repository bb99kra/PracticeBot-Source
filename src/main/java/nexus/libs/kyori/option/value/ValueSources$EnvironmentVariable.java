/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.value.ValueSource;

final class ValueSources$EnvironmentVariable
implements ValueSource {
    private static final Pattern ENVIRONMENT_SUBST_PATTERN = Pattern.compile("[:\\-/]");
    private static final String ENVIRONMENT_VAR_SEPARATOR = "_";
    private final String prefix;

    ValueSources$EnvironmentVariable(String string) {
        this.prefix = string.isEmpty() ? "" : string.toUpperCase(Locale.ROOT) + ENVIRONMENT_VAR_SEPARATOR;
    }

    @Override
    public <T> T value(Option<T> option) {
        StringBuffer stringBuffer = new StringBuffer(option.id().length() + this.prefix.length());
        stringBuffer.append(this.prefix);
        Matcher matcher = ENVIRONMENT_SUBST_PATTERN.matcher(option.id());
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, ENVIRONMENT_VAR_SEPARATOR);
        }
        matcher.appendTail(stringBuffer);
        String string = System.getenv(stringBuffer.toString().toUpperCase(Locale.ROOT));
        if (string == null) {
            return null;
        }
        return option.valueType().parse(string);
    }
}

