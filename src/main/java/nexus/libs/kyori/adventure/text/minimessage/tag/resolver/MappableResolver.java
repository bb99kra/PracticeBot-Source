package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Map;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.NotNull;

interface MappableResolver {
   boolean contributeToMap(@NotNull Map<String, Tag> var1);
}
