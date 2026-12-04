package nexus.libs.kyori.adventure.platform.facet;

import java.io.Closeable;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArraySet;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Listener;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.title.Title;
import nexus.libs.kyori.adventure.title.Title$Times;
import nexus.libs.kyori.adventure.title.TitlePart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;

@Internal
public class FacetAudience<V> implements Closeable, Audience {
   @NotNull
   protected final FacetAudienceProvider<V, FacetAudience<V>> provider;
   @NotNull
   private final Set<V> viewers;
   @Nullable
   private V viewer;
   private volatile Pointers pointers;
   private final Facet$Chat<V, Object> chat;
   private final Facet$ActionBar<V, Object> actionBar;
   private final Facet$Title<V, Object, Object, Object> title;
   private final Facet$Sound<V, Object> sound;
   private final Facet$EntitySound<V, Object> entitySound;
   private final Facet$Book<V, Object, Object> book;
   private final Facet$BossBar$Builder<V, Facet$BossBar<V>> bossBar;
   @Nullable
   private final Map<BossBar, Facet$BossBar<V>> bossBars;
   private final Facet$TabList<V, Object> tabList;
   @NotNull
   private final Collection<? extends Facet$Pointers<V>> pointerProviders;

   public FacetAudience(
      @NotNull FacetAudienceProvider var1,
      @NotNull Collection<? extends V> var2,
      @Nullable Collection<? extends Facet$Chat> var3,
      @Nullable Collection<? extends Facet$ActionBar> var4,
      @Nullable Collection<? extends Facet$Title> var5,
      @Nullable Collection<? extends Facet$Sound> var6,
      @Nullable Collection<? extends Facet$EntitySound> var7,
      @Nullable Collection<? extends Facet$Book> var8,
      @Nullable Collection<? extends Facet$BossBar$Builder> var9,
      @Nullable Collection<? extends Facet$TabList> var10,
      @Nullable Collection<? extends Facet$Pointers> var11
   ) {
      this.provider = Objects.requireNonNull(var1, "audience provider");
      this.viewers = new CopyOnWriteArraySet<>();

      for (Object var13 : Objects.requireNonNull(var2, "viewers")) {
         this.addViewer((V)var13);
      }

      this.refresh();
      this.chat = Facet.of(var3, this.viewer);
      this.actionBar = Facet.of(var4, this.viewer);
      this.title = Facet.of(var5, this.viewer);
      this.sound = Facet.of(var6, this.viewer);
      this.entitySound = Facet.of(var7, this.viewer);
      this.book = Facet.of(var8, this.viewer);
      this.bossBar = Facet.of(var9, this.viewer);
      this.bossBars = this.bossBar == null ? null : Collections.synchronizedMap(new IdentityHashMap<>(4));
      this.tabList = Facet.of(var10, this.viewer);
      this.pointerProviders = (Collection<? extends Facet$Pointers<V>>)(var11 == null ? Collections.emptyList() : var11);
   }

   public void addViewer(@NotNull V var1) {
      if (this.viewers.add((V)var1) && this.viewer == null) {
         this.viewer = (V)var1;
         this.refresh();
      }
   }

   public void removeViewer(@NotNull V var1) {
      if (this.viewers.remove(var1) && this.viewer == var1) {
         this.viewer = this.viewers.isEmpty() ? null : this.viewers.iterator().next();
         this.refresh();
      }

      if (this.bossBars != null) {
         for (Facet$BossBar var3 : this.bossBars.values()) {
            var3.removeViewer(var1);
         }
      }
   }

   public void refresh() {
      synchronized (this) {
         this.pointers = null;
      }

      if (this.bossBars != null) {
         for (Entry var2 : this.bossBars.entrySet()) {
            BossBar var3 = (BossBar)var2.getKey();
            Facet$BossBar var4 = (Facet$BossBar)var2.getValue();
            var4.bossBarNameChanged(var3, var3.name(), var3.name());
         }
      }
   }

   @Override
   public void sendMessage(@NotNull Identity var1, @NotNull Component var2, @NotNull MessageType var3) {
      if (this.chat != null) {
         Object var4 = this.createMessage(var2, this.chat);
         if (var4 != null) {
            for (Object var6 : this.viewers) {
               this.chat.sendMessage((V)var6, var1, var4, var3);
            }
         }
      }
   }

   @Override
   public void sendMessage(@NotNull Component var1, ChatType$Bound var2) {
      if (this.chat != null) {
         Object var3 = this.createMessage(var1, this.chat);
         if (var3 != null) {
            Component var4 = this.provider.componentRenderer.render(var2.name(), this);
            Component var5 = null;
            if (var2.target() != null) {
               var5 = this.provider.componentRenderer.render(var2.target(), this);
            }

            ChatType$Bound var6 = var2.type().bind(var4, var5);

            for (Object var8 : this.viewers) {
               this.chat.sendMessage((V)var8, Identity.nil(), var3, var6);
            }
         }
      }
   }

   @Override
   public void sendMessage(@NotNull SignedMessage var1, ChatType$Bound var2) {
      if (var1.isSystem()) {
         Object var3 = var1.unsignedContent() != null ? var1.unsignedContent() : Component.text(var1.message());
         this.sendMessage((Component)var3, var2);
      } else {
         Audience.super.sendMessage(var1, var2);
      }
   }

   @Override
   public void sendActionBar(@NotNull Component var1) {
      if (this.actionBar != null) {
         Object var2 = this.createMessage(var1, this.actionBar);
         if (var2 != null) {
            for (Object var4 : this.viewers) {
               this.actionBar.sendMessage((V)var4, var2);
            }
         }
      }
   }

   @Override
   public void playSound(Sound var1) {
      if (this.sound != null) {
         for (Object var3 : this.viewers) {
            Object var4 = this.sound.createPosition((V)var3);
            if (var4 != null) {
               this.sound.playSound((V)var3, var1, var4);
            }
         }
      }
   }

   @Override
   public void playSound(@NotNull Sound var1, Sound$Emitter var2) {
      if (this.entitySound != null) {
         if (var2 == Sound$Emitter.self()) {
            for (Object var4 : this.viewers) {
               Object var5 = this.entitySound.createForSelf((V)var4, var1);
               if (var5 != null) {
                  this.entitySound.playSound((V)var4, var5);
               }
            }
         } else {
            Object var6 = this.entitySound.createForEmitter(var1, var2);
            if (var6 == null) {
               return;
            }

            for (Object var8 : this.viewers) {
               this.entitySound.playSound((V)var8, var6);
            }
         }
      }
   }

   @Override
   public void playSound(Sound var1, double var2, double var4, double var6) {
      if (this.sound != null) {
         Object var8 = this.sound.createPosition(var2, var4, var6);

         for (Object var10 : this.viewers) {
            this.sound.playSound((V)var10, var1, var8);
         }
      }
   }

   @Override
   public void stopSound(@NotNull SoundStop var1) {
      if (this.sound != null) {
         for (Object var3 : this.viewers) {
            this.sound.stopSound((V)var3, var1);
         }
      }
   }

   @Override
   public void openBook(Book var1) {
      if (this.book != null) {
         String var2 = this.toPlain(var1.title());
         String var3 = this.toPlain(var1.author());
         LinkedList var4 = new LinkedList();

         for (Component var6 : var1.pages()) {
            Object var7 = this.createMessage(var6, this.book);
            if (var7 != null) {
               var4.add(var7);
            }
         }

         if (var2 != null && var3 != null && !var4.isEmpty()) {
            Object var8 = this.book.createBook(var2, var3, var4);
            if (var8 != null) {
               for (Object var10 : this.viewers) {
                  this.book.openBook((V)var10, var8);
               }
            }
         }
      }
   }

   private String toPlain(Component var1) {
      if (var1 == null) {
         return null;
      } else {
         StringBuilder var2 = new StringBuilder();
         ComponentFlattener.basic().flatten(this.provider.componentRenderer.render(var1, this), var2::append);
         return var2.toString();
      }
   }

   @Override
   public void showTitle(Title var1) {
      if (this.title != null) {
         Object var2 = this.createMessage(var1.title(), this.title);
         Object var3 = this.createMessage(var1.subtitle(), this.title);
         Title$Times var4 = var1.times();
         int var5 = var4 == null ? -1 : this.title.toTicks(var4.fadeIn());
         int var6 = var4 == null ? -1 : this.title.toTicks(var4.stay());
         int var7 = var4 == null ? -1 : this.title.toTicks(var4.fadeOut());
         Object var8 = this.title.createTitleCollection();
         if (var5 != -1 || var6 != -1 || var7 != -1) {
            this.title.contributeTimes(var8, var5, var6, var7);
         }

         this.title.contributeSubtitle(var8, var3);
         this.title.contributeTitle(var8, var2);
         Object var9 = this.title.completeTitle(var8);
         if (var9 != null) {
            for (Object var11 : this.viewers) {
               this.title.showTitle((V)var11, var9);
            }
         }
      }
   }

   @Override
   public <T> void sendTitlePart(@NotNull TitlePart<T> var1, @NotNull T var2) {
      if (this.title != null) {
         Objects.requireNonNull(var2, "value");
         Object var3 = this.title.createTitleCollection();
         if (var1 == TitlePart.TITLE) {
            Object var4 = this.createMessage((Component)var2, this.title);
            if (var4 != null) {
               this.title.contributeTitle(var3, var4);
            }
         } else if (var1 == TitlePart.SUBTITLE) {
            Object var8 = this.createMessage((Component)var2, this.title);
            if (var8 != null) {
               this.title.contributeSubtitle(var3, var8);
            }
         } else {
            if (var1 != TitlePart.TIMES) {
               throw new IllegalArgumentException("Unknown TitlePart '" + var1 + "'");
            }

            Title$Times var9 = (Title$Times)var2;
            int var5 = this.title.toTicks(var9.fadeIn());
            int var6 = this.title.toTicks(var9.stay());
            int var7 = this.title.toTicks(var9.fadeOut());
            if (var5 != -1 || var6 != -1 || var7 != -1) {
               this.title.contributeTimes(var3, var5, var6, var7);
            }
         }

         Object var10 = this.title.completeTitle(var3);
         if (var10 != null) {
            for (Object var12 : this.viewers) {
               this.title.showTitle((V)var12, var10);
            }
         }
      }
   }

   @Override
   public void clearTitle() {
      if (this.title != null) {
         for (Object var2 : this.viewers) {
            this.title.clearTitle((V)var2);
         }
      }
   }

   @Override
   public void resetTitle() {
      if (this.title != null) {
         for (Object var2 : this.viewers) {
            this.title.resetTitle((V)var2);
         }
      }
   }

   @Override
   public void showBossBar(@NotNull BossBar var1) {
      if (this.bossBar != null && this.bossBars != null) {
         Object var2;
         synchronized (this.bossBars) {
            var2 = this.bossBars.get(var1);
            if (var2 == null) {
               var2 = new FacetBossBarListener<>(this.bossBar.createBossBar(this.viewers), var1x -> this.provider.componentRenderer.render(var1x, this));
               this.bossBars.put(var1, (Facet$BossBar<V>)var2);
            }
         }

         if (((Facet$BossBar)var2).isEmpty()) {
            ((Facet$BossBar)var2).bossBarInitialized(var1);
            var1.addListener((BossBar$Listener)var2);
         }

         for (Object var4 : this.viewers) {
            ((Facet$BossBar<Object>)var2).addViewer(var4);
         }
      }
   }

   @Override
   public void hideBossBar(@NotNull BossBar var1) {
      if (this.bossBars != null) {
         Facet$BossBar var2 = this.bossBars.get(var1);
         if (var2 != null) {
            for (Object var4 : this.viewers) {
               var2.removeViewer(var4);
            }

            if (var2.isEmpty() && this.bossBars.remove(var1) != null) {
               var1.removeListener(var2);
               var2.close();
            }
         }
      }
   }

   @Override
   public void sendPlayerListHeader(@NotNull Component var1) {
      if (this.tabList != null) {
         Object var2 = this.createMessage(var1, this.tabList);
         if (var2 == null) {
            return;
         }

         for (Object var4 : this.viewers) {
            this.tabList.send((V)var4, var2, null);
         }
      }
   }

   @Override
   public void sendPlayerListFooter(@NotNull Component var1) {
      if (this.tabList != null) {
         Object var2 = this.createMessage(var1, this.tabList);
         if (var2 == null) {
            return;
         }

         for (Object var4 : this.viewers) {
            this.tabList.send((V)var4, null, var2);
         }
      }
   }

   @Override
   public void sendPlayerListHeaderAndFooter(@NotNull Component var1, @NotNull Component var2) {
      if (this.tabList != null) {
         Object var3 = this.createMessage(var1, this.tabList);
         Object var4 = this.createMessage(var2, this.tabList);
         if (var3 == null || var4 == null) {
            return;
         }

         for (Object var6 : this.viewers) {
            this.tabList.send((V)var6, var3, var4);
         }
      }
   }

   @NotNull
   @Override
   public Pointers pointers() {
      if (this.pointers == null) {
         synchronized (this) {
            if (this.pointers == null) {
               Object var2 = this.viewer;
               if (var2 == null) {
                  return Pointers.empty();
               }

               Pointers$Builder var3 = Pointers.builder();
               this.contributePointers(var3);

               for (Facet$Pointers var5 : this.pointerProviders) {
                  if (var5.isApplicable(var2)) {
                     var5.contributePointers(var2, var3);
                  }
               }

               return this.pointers = var3.build();
            }
         }
      }

      return this.pointers;
   }

   @OverrideOnly
   protected void contributePointers(Pointers$Builder var1) {
   }

   @Override
   public void close() {
      if (this.bossBars != null) {
         for (BossBar var2 : new LinkedList<>(this.bossBars.keySet())) {
            this.hideBossBar(var2);
         }

         this.bossBars.clear();
      }

      for (Object var4 : this.viewers) {
         this.removeViewer((V)var4);
      }

      this.viewers.clear();
   }

   @Nullable
   private Object createMessage(@NotNull Component var1, Facet$Message<V, Object> var2) {
      Component var3 = this.provider.componentRenderer.render(var1, this);
      Object var4 = this.viewer;
      return var4 == null ? null : var2.createMessage(var4, var3);
   }
}
