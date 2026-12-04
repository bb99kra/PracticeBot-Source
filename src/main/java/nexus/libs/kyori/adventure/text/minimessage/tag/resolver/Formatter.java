/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.text.ChoiceFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.JoinConfiguration;
import nexus.libs.kyori.adventure.text.JoinConfiguration$Builder;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;

public final class Formatter {
    private Formatter() {
    }

    @NotNull
    public static TagResolver number(@TagPattern @NotNull String string, @NotNull Number number) {
        return TagResolver.resolver(string, (argumentQueue, context) -> {
            NumberFormat numberFormat;
            if (argumentQueue.hasNext()) {
                String string = argumentQueue.pop().value();
                if (argumentQueue.hasNext()) {
                    String string2 = argumentQueue.pop().value();
                    numberFormat = new DecimalFormat(string2, new DecimalFormatSymbols(Locale.forLanguageTag(string)));
                } else {
                    numberFormat = string.contains(".") ? new DecimalFormat(string, DecimalFormatSymbols.getInstance()) : DecimalFormat.getInstance(Locale.forLanguageTag(string));
                }
            } else {
                numberFormat = DecimalFormat.getInstance();
            }
            return Tag.inserting(context.deserialize(numberFormat.format(number)));
        });
    }

    @NotNull
    public static TagResolver date(@TagPattern @NotNull String string, @NotNull TemporalAccessor temporalAccessor) {
        return TagResolver.resolver(string, (argumentQueue, context) -> {
            String string = argumentQueue.popOr("Format expected.").value();
            return Tag.inserting(context.deserialize(DateTimeFormatter.ofPattern(string).format(temporalAccessor)));
        });
    }

    @NotNull
    public static TagResolver choice(@TagPattern @NotNull String string, Number number) {
        return TagResolver.resolver(string, (argumentQueue, context) -> {
            String string = argumentQueue.popOr("Format expected.").value();
            ChoiceFormat choiceFormat = new ChoiceFormat(string);
            return Tag.inserting(context.deserialize(choiceFormat.format(number)));
        });
    }

    public static TagResolver booleanChoice(@TagPattern @NotNull String string, boolean bl2) {
        return TagResolver.resolver(string, (argumentQueue, context) -> {
            String string = argumentQueue.popOr("True format expected.").value();
            String string2 = argumentQueue.popOr("False format expected.").value();
            return Tag.inserting(context.deserialize(bl2 ? string : string2));
        });
    }

    public static TagResolver joining(@TagPattern @NotNull String string, @NotNull Iterable<? extends ComponentLike> iterable) {
        return TagResolver.resolver(string, (argumentQueue, context) -> {
            Object object;
            if (!argumentQueue.hasNext()) {
                return Tag.inserting(Component.join(JoinConfiguration.noSeparators(), iterable));
            }
            String string = argumentQueue.pop().value();
            JoinConfiguration$Builder joinConfiguration$Builder = JoinConfiguration.builder().separator(context.deserialize(string));
            if (argumentQueue.hasNext()) {
                object = argumentQueue.pop().value();
                joinConfiguration$Builder.lastSeparator(context.deserialize((String)object));
            }
            if (argumentQueue.hasNext()) {
                object = argumentQueue.pop().value();
                joinConfiguration$Builder.lastSeparatorIfSerial(context.deserialize((String)object));
            }
            object = (JoinConfiguration)joinConfiguration$Builder.build();
            return Tag.inserting(Component.join((JoinConfiguration)object, iterable));
        });
    }

    public static TagResolver joining(@TagPattern @NotNull String string, ComponentLike ... componentLikeArray) {
        return Formatter.joining(string, Arrays.asList(componentLikeArray));
    }
}

