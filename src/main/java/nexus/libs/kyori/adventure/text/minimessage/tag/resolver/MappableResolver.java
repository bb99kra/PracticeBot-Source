/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Map;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.NotNull;

interface MappableResolver {
    public boolean contributeToMap(@NotNull Map<String, Tag> var1);
}

