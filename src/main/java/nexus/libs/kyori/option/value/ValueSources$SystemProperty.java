/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.value.ValueSource;

final class ValueSources$SystemProperty
implements ValueSource {
    private static final Pattern SYSTEM_PROP_SUBST_PATTERN = Pattern.compile("[:/]");
    private static final String SYSTEM_PROPERTY_SEPARATOR = ".";
    private final String prefix;

    ValueSources$SystemProperty(String string) {
        this.prefix = string.isEmpty() ? "" : string + SYSTEM_PROPERTY_SEPARATOR;
    }

    @Override
    public <T> T value(Option<T> option) {
        StringBuffer stringBuffer = new StringBuffer(option.id().length() + this.prefix.length());
        stringBuffer.append(this.prefix);
        Matcher matcher = SYSTEM_PROP_SUBST_PATTERN.matcher(option.id());
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, SYSTEM_PROPERTY_SEPARATOR);
        }
        matcher.appendTail(stringBuffer);
        String string = System.getProperty(stringBuffer.toString());
        if (string == null) {
            return null;
        }
        return option.valueType().parse(string);
    }
}

