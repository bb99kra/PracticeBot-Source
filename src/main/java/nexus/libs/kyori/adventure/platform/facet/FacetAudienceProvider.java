/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Function;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.ForwardingAudience;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.permission.PermissionChecker;
import nexus.libs.kyori.adventure.platform.AudienceProvider;
import nexus.libs.kyori.adventure.platform.facet.FacetAudience;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider$1;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider$2;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers$Type;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.Internal
public abstract class FacetAudienceProvider<V, A extends FacetAudience<V>>
implements ForwardingAudience,
AudienceProvider {
    public static final Locale DEFAULT_LOCALE = Locale.US;
    protected final ComponentRenderer<Pointered> componentRenderer;
    private final Audience console;
    private final Audience player;
    protected final Map<V, A> viewers;
    private final Map<UUID, A> players;
    private final Set<A> consoles;
    private A empty;
    private volatile boolean closed;

    public FacetAudienceProvider(@NotNull ComponentRenderer<Pointered> componentRenderer) {
        this.componentRenderer = Objects.requireNonNull(componentRenderer, "component renderer");
        this.viewers = new ConcurrentHashMap<V, A>();
        this.players = new ConcurrentHashMap<UUID, A>();
        this.consoles = new CopyOnWriteArraySet<A>();
        this.console = new FacetAudienceProvider$1(this);
        this.player = Audience.audience(this.players.values());
        this.closed = false;
    }

    public void addViewer(@NotNull V v2) {
        if (this.closed) {
            return;
        }
        FacetAudience facetAudience = this.viewers.computeIfAbsent((FacetAudience)Objects.requireNonNull(v2, "viewer"), (Function<FacetAudience, A>)((Function<Object, FacetAudience>)object -> this.createAudience(Collections.singletonList(object))));
        FacetPointers$Type facetPointers$Type = facetAudience.getOrDefault(FacetPointers.TYPE, FacetPointers$Type.OTHER);
        if (facetPointers$Type == FacetPointers$Type.PLAYER) {
            UUID uUID = facetAudience.getOrDefault(Identity.UUID, null);
            if (uUID != null) {
                this.players.putIfAbsent(uUID, facetAudience);
            }
        } else if (facetPointers$Type == FacetPointers$Type.CONSOLE) {
            this.consoles.add(facetAudience);
        }
    }

    public void removeViewer(@NotNull V v2) {
        FacetAudience facetAudience = (FacetAudience)this.viewers.remove(v2);
        if (facetAudience == null) {
            return;
        }
        FacetPointers$Type facetPointers$Type = facetAudience.getOrDefault(FacetPointers.TYPE, FacetPointers$Type.OTHER);
        if (facetPointers$Type == FacetPointers$Type.PLAYER) {
            UUID uUID = facetAudience.getOrDefault(Identity.UUID, null);
            if (uUID != null) {
                this.players.remove(uUID);
            }
        } else if (facetPointers$Type == FacetPointers$Type.CONSOLE) {
            this.consoles.remove(facetAudience);
        }
        facetAudience.close();
    }

    public void refreshViewer(@NotNull V v2) {
        FacetAudience facetAudience = (FacetAudience)this.viewers.get(v2);
        if (facetAudience != null) {
            facetAudience.refresh();
        }
    }

    @NotNull
    protected abstract A createAudience(@NotNull Collection<V> var1);

    @Override
    @NotNull
    public Iterable<? extends Audience> audiences() {
        return this.viewers.values();
    }

    @Override
    @NotNull
    public Audience all() {
        return this;
    }

    @Override
    @NotNull
    public Audience console() {
        return this.console;
    }

    @Override
    @NotNull
    public Audience players() {
        return this.player;
    }

    @Override
    @NotNull
    public Audience player(@NotNull UUID uUID) {
        return (Audience)this.players.getOrDefault(uUID, this.empty());
    }

    @NotNull
    private A empty() {
        if (this.empty == null) {
            this.empty = this.createAudience(Collections.emptyList());
        }
        return this.empty;
    }

    @NotNull
    public Audience filter(@NotNull Predicate<V> predicate) {
        return Audience.audience(FacetAudienceProvider.filter(this.viewers.entrySet(), entry -> predicate.test(entry.getKey()), Map.Entry::getValue));
    }

    @NotNull
    private Audience filterPointers(@NotNull Predicate<Pointered> predicate) {
        return Audience.audience(FacetAudienceProvider.filter(this.viewers.entrySet(), entry -> predicate.test((Pointered)entry.getValue()), Map.Entry::getValue));
    }

    @Override
    @NotNull
    public Audience permission(@NotNull String string) {
        return this.filterPointers(pointered -> pointered.get(PermissionChecker.POINTER).orElse(PermissionChecker.always(TriState.FALSE)).test(string));
    }

    @Override
    @NotNull
    public Audience world(@NotNull Key key) {
        return this.filterPointers(pointered -> key.equals(pointered.getOrDefault(FacetPointers.WORLD, null)));
    }

    @Override
    @NotNull
    public Audience server(@NotNull String string) {
        return this.filterPointers(pointered -> string.equals(pointered.getOrDefault(FacetPointers.SERVER, null)));
    }

    @Override
    public void close() {
        this.closed = true;
        for (V v2 : this.viewers.keySet()) {
            this.removeViewer(v2);
        }
    }

    @NotNull
    private static <T, V> Iterable<V> filter(@NotNull Iterable<T> iterable, @NotNull Predicate<T> predicate, @NotNull Function<T, V> function) {
        return new FacetAudienceProvider$2(iterable, predicate, function);
    }

    static /* synthetic */ Set access$000(FacetAudienceProvider facetAudienceProvider) {
        return facetAudienceProvider.consoles;
    }
}

