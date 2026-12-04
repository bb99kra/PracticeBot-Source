/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.platform.facet.Facet;
import nexus.libs.kyori.adventure.platform.facet.FacetComponentFlattener$Translator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import nexus.libs.kyori.adventure.translation.TranslationRegistry;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class FacetComponentFlattener {
    private static final Pattern LOCALIZATION_PATTERN = Pattern.compile("%(?:(\\d+)\\$)?s");

    private FacetComponentFlattener() {
    }

    public static <V> ComponentFlattener get(V v2, Collection<? extends FacetComponentFlattener$Translator<V>> collection) {
        FacetComponentFlattener$Translator facetComponentFlattener$Translator = Facet.of(collection, v2);
        ComponentFlattener$Builder componentFlattener$Builder = (ComponentFlattener$Builder)ComponentFlattener.basic().toBuilder();
        componentFlattener$Builder.complexMapper(TranslatableComponent.class, (translatableComponent, consumer) -> {
            String string = translatableComponent.key();
            for (Translator object22 : GlobalTranslator.translator().sources()) {
                if (!(object22 instanceof TranslationRegistry) || !((TranslationRegistry)object22).contains(string)) continue;
                consumer.accept(GlobalTranslator.render(translatableComponent, Locale.getDefault()));
                return;
            }
            String string2 = facetComponentFlattener$Translator == null ? string : facetComponentFlattener$Translator.valueOrDefault(v2, string);
            Matcher matcher = LOCALIZATION_PATTERN.matcher(string2);
            List<Component> list = translatableComponent.args();
            int n2 = 0;
            int n3 = 0;
            while (matcher.find()) {
                int numberFormatException;
                if (n3 < matcher.start()) {
                    consumer.accept(Component.text(string2.substring(n3, matcher.start())));
                }
                n3 = matcher.end();
                String string3 = matcher.group(1);
                if (string3 != null) {
                    try {
                        numberFormatException = Integer.parseInt(string3) - 1;
                        if (numberFormatException >= list.size()) continue;
                        consumer.accept(list.get(numberFormatException));
                    }
                    catch (NumberFormatException numberFormatException2) {}
                    continue;
                }
                if ((numberFormatException = n2++) >= list.size()) continue;
                consumer.accept(list.get(numberFormatException));
            }
            if (n3 < string2.length()) {
                consumer.accept(Component.text(string2.substring(n3)));
            }
        });
        return (ComponentFlattener)componentFlattener$Builder.build();
    }
}

