package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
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
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public abstract class FacetAudienceProvider<V, A extends FacetAudience<V>> implements ForwardingAudience, AudienceProvider {
   public static final Locale DEFAULT_LOCALE = Locale.US;
   protected final ComponentRenderer<Pointered> componentRenderer;
   private final Audience console;
   private final Audience player;
   protected final Map<V, A> viewers;
   private final Map<UUID, A> players;
   private final Set<A> consoles;
   private A empty;
   private volatile boolean closed;

   public FacetAudienceProvider(@NotNull ComponentRenderer<Pointered> var1) {
      this.componentRenderer = Objects.requireNonNull(var1, "component renderer");
      this.viewers = new ConcurrentHashMap<>();
      this.players = new ConcurrentHashMap<>();
      this.consoles = new CopyOnWriteArraySet<>();
      this.console = new FacetAudienceProvider$1(this);
      this.player = Audience.audience(this.players.values());
      this.closed = false;
   }

   public void addViewer(@NotNull V var1) {
      if (!this.closed) {
         FacetAudience var2 = this.viewers
            .computeIfAbsent(Objects.requireNonNull((V)var1, "viewer"), var1x -> this.createAudience(Collections.singletonList((V)var1x)));
         FacetPointers$Type var3 = var2.getOrDefault(FacetPointers.TYPE, FacetPointers$Type.OTHER);
         if (var3 == FacetPointers$Type.PLAYER) {
            UUID var4 = var2.getOrDefault(Identity.UUID, null);
            if (var4 != null) {
               this.players.putIfAbsent(var4, (A)var2);
            }
         } else if (var3 == FacetPointers$Type.CONSOLE) {
            this.consoles.add((A)var2);
         }
      }
   }

   public void removeViewer(@NotNull V var1) {
      FacetAudience var2 = this.viewers.remove(var1);
      if (var2 != null) {
         FacetPointers$Type var3 = var2.getOrDefault(FacetPointers.TYPE, FacetPointers$Type.OTHER);
         if (var3 == FacetPointers$Type.PLAYER) {
            UUID var4 = var2.getOrDefault(Identity.UUID, null);
            if (var4 != null) {
               this.players.remove(var4);
            }
         } else if (var3 == FacetPointers$Type.CONSOLE) {
            this.consoles.remove(var2);
         }

         var2.close();
      }
   }

   public void refreshViewer(@NotNull V var1) {
      FacetAudience var2 = this.viewers.get(var1);
      if (var2 != null) {
         var2.refresh();
      }
   }

   @NotNull
   protected abstract A createAudience(@NotNull Collection<V> var1);

   @NotNull
   @Override
   public Iterable<? extends Audience> audiences() {
      return this.viewers.values();
   }

   @NotNull
   @Override
   public Audience all() {
      return this;
   }

   @NotNull
   @Override
   public Audience console() {
      return this.console;
   }

   @NotNull
   @Override
   public Audience players() {
      return this.player;
   }

   @NotNull
   @Override
   public Audience player(@NotNull UUID var1) {
      return this.players.getOrDefault(var1, this.empty());
   }

   @NotNull
   private A empty() {
      if (this.empty == null) {
         this.empty = this.createAudience(Collections.emptyList());
      }

      return this.empty;
   }

   @NotNull
   public Audience filter(@NotNull Predicate<V> var1) {
      return Audience.audience(filter(this.viewers.entrySet(), var1x -> var1.test(var1x.getKey()), Entry::getValue));
   }

   @NotNull
   private Audience filterPointers(@NotNull Predicate<Pointered> var1) {
      return Audience.audience(filter(this.viewers.entrySet(), var1x -> var1.test(var1x.getValue()), Entry::getValue));
   }

   @NotNull
   @Override
   public Audience permission(@NotNull String var1) {
      return this.filterPointers(var1x -> var1x.get(PermissionChecker.POINTER).orElse(PermissionChecker.always(TriState.FALSE)).test(var1));
   }

   @NotNull
   @Override
   public Audience world(@NotNull Key var1) {
      return this.filterPointers(var1x -> var1.equals(var1x.getOrDefault(FacetPointers.WORLD, null)));
   }

   @NotNull
   @Override
   public Audience server(@NotNull String var1) {
      return this.filterPointers(var1x -> var1.equals(var1x.getOrDefault(FacetPointers.SERVER, null)));
   }

   @Override
   public void close() {
      this.closed = true;

      for (Object var2 : this.viewers.keySet()) {
         this.removeViewer((V)var2);
      }
   }

   @NotNull
   private static <T, V> Iterable<V> filter(@NotNull Iterable<T> var0, @NotNull Predicate<T> var1, @NotNull Function<T, V> var2) {
      return new FacetAudienceProvider$2(var0, var1, var2);
   }
}
