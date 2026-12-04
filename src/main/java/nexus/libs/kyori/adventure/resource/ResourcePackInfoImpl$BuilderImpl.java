/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.resource;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import nexus.libs.kyori.adventure.resource.ResourcePackInfo;
import nexus.libs.kyori.adventure.resource.ResourcePackInfo$Builder;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoImpl;
import org.jetbrains.annotations.NotNull;

final class ResourcePackInfoImpl$BuilderImpl
implements ResourcePackInfo$Builder {
    private UUID id;
    private URI uri;
    private String hash;

    ResourcePackInfoImpl$BuilderImpl() {
    }

    @Override
    @NotNull
    public ResourcePackInfo$Builder id(@NotNull UUID uUID) {
        this.id = Objects.requireNonNull(uUID, "id");
        return this;
    }

    @Override
    @NotNull
    public ResourcePackInfo$Builder uri(@NotNull URI uRI) {
        this.uri = Objects.requireNonNull(uRI, "uri");
        if (this.id == null) {
            this.id = UUID.nameUUIDFromBytes(uRI.toString().getBytes(StandardCharsets.UTF_8));
        }
        return this;
    }

    @Override
    @NotNull
    public ResourcePackInfo$Builder hash(@NotNull String string) {
        this.hash = Objects.requireNonNull(string, "hash");
        return this;
    }

    @Override
    @NotNull
    public ResourcePackInfo build() {
        return new ResourcePackInfoImpl(this.id, this.uri, this.hash);
    }

    @Override
    @NotNull
    public CompletableFuture<ResourcePackInfo> computeHashAndBuild(@NotNull Executor executor) {
        return ResourcePackInfoImpl.computeHash(Objects.requireNonNull(this.uri, "uri"), executor).thenApply(string -> {
            this.hash((String)string);
            return this.build();
        });
    }
}

