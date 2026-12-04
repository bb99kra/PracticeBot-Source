/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.resource;

import java.net.URI;
import java.util.UUID;
import nexus.libs.kyori.adventure.resource.ResourcePackInfo$Builder;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoImpl;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoImpl$BuilderImpl;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoLike;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ResourcePackInfo
extends ResourcePackInfoLike,
Examinable {
    @NotNull
    public static ResourcePackInfo resourcePackInfo(@NotNull UUID uUID, @NotNull URI uRI, @NotNull String string) {
        return new ResourcePackInfoImpl(uUID, uRI, string);
    }

    @NotNull
    public static ResourcePackInfo$Builder resourcePackInfo() {
        return new ResourcePackInfoImpl$BuilderImpl();
    }

    @NotNull
    public UUID id();

    @NotNull
    public URI uri();

    @NotNull
    public String hash();

    @Override
    @NotNull
    default public ResourcePackInfo asResourcePackInfo() {
        return this;
    }
}

