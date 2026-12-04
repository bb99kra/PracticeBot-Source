/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.ApiStatus$OverrideOnly
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.io.Closeable;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.platform.facet.Facet;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Facet$EntitySound;
import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.platform.facet.Facet$Sound;
import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider;
import nexus.libs.kyori.adventure.platform.facet.FacetBossBarListener;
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
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public class FacetAudience<V>
implements Closeable,
Audience {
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

    public FacetAudience(@NotNull FacetAudienceProvider facetAudienceProvider, @NotNull Collection<? extends V> collection, @Nullable Collection<? extends Facet$Chat> collection2, @Nullable Collection<? extends Facet$ActionBar> collection3, @Nullable Collection<? extends Facet$Title> collection4, @Nullable Collection<? extends Facet$Sound> collection5, @Nullable Collection<? extends Facet$EntitySound> collection6, @Nullable Collection<? extends Facet$Book> collection7, @Nullable Collection<? extends Facet$BossBar$Builder> collection8, @Nullable Collection<? extends Facet$TabList> collection9, @Nullable Collection<? extends Facet$Pointers> collection10) {
        this.provider = Objects.requireNonNull(facetAudienceProvider, "audience provider");
        this.viewers = new CopyOnWriteArraySet<V>();
        for (V v2 : Objects.requireNonNull(collection, "viewers")) {
            this.addViewer(v2);
        }
        this.refresh();
        this.chat = Facet.of(collection2, this.viewer);
        this.actionBar = Facet.of(collection3, this.viewer);
        this.title = Facet.of(collection4, this.viewer);
        this.sound = Facet.of(collection5, this.viewer);
        this.entitySound = Facet.of(collection6, this.viewer);
        this.book = Facet.of(collection7, this.viewer);
        this.bossBar = Facet.of(collection8, this.viewer);
        this.bossBars = this.bossBar == null ? null : Collections.synchronizedMap(new IdentityHashMap(4));
        this.tabList = Facet.of(collection9, this.viewer);
        this.pointerProviders = collection10 == null ? Collections.emptyList() : collection10;
    }

    public void addViewer(@NotNull V v2) {
        if (this.viewers.add(v2) && this.viewer == null) {
            this.viewer = v2;
            this.refresh();
        }
    }

    public void removeViewer(@NotNull V v2) {
        if (this.viewers.remove(v2) && this.viewer == v2) {
            this.viewer = this.viewers.isEmpty() ? null : this.viewers.iterator().next();
            this.refresh();
        }
        if (this.bossBars == null) {
            return;
        }
        for (Facet$BossBar<V> facet$BossBar : this.bossBars.values()) {
            facet$BossBar.removeViewer(v2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void refresh() {
        FacetAudience facetAudience = this;
        synchronized (facetAudience) {
            this.pointers = null;
        }
        if (this.bossBars == null) {
            return;
        }
        for (Map.Entry entry : this.bossBars.entrySet()) {
            BossBar bossBar = (BossBar)entry.getKey();
            Facet$BossBar facet$BossBar = (Facet$BossBar)entry.getValue();
            facet$BossBar.bossBarNameChanged(bossBar, bossBar.name(), bossBar.name());
        }
    }

    @Override
    public void sendMessage(@NotNull Identity identity, @NotNull Component component, @NotNull MessageType messageType) {
        if (this.chat == null) {
            return;
        }
        Object object = this.createMessage(component, this.chat);
        if (object == null) {
            return;
        }
        for (V v2 : this.viewers) {
            this.chat.sendMessage(v2, identity, object, (Object)messageType);
        }
    }

    @Override
    public void sendMessage(@NotNull Component component, ChatType$Bound chatType$Bound) {
        if (this.chat == null) {
            return;
        }
        Object object = this.createMessage(component, this.chat);
        if (object == null) {
            return;
        }
        Component component2 = this.provider.componentRenderer.render(chatType$Bound.name(), this);
        Component component3 = null;
        if (chatType$Bound.target() != null) {
            component3 = this.provider.componentRenderer.render(chatType$Bound.target(), this);
        }
        ChatType$Bound chatType$Bound2 = chatType$Bound.type().bind(component2, component3);
        for (V v2 : this.viewers) {
            this.chat.sendMessage(v2, Identity.nil(), object, chatType$Bound2);
        }
    }

    @Override
    public void sendMessage(@NotNull SignedMessage signedMessage, ChatType$Bound chatType$Bound) {
        if (signedMessage.isSystem()) {
            Component component = signedMessage.unsignedContent() != null ? signedMessage.unsignedContent() : Component.text(signedMessage.message());
            this.sendMessage(component, chatType$Bound);
        } else {
            Audience.super.sendMessage(signedMessage, chatType$Bound);
        }
    }

    @Override
    public void sendActionBar(@NotNull Component component) {
        if (this.actionBar == null) {
            return;
        }
        Object object = this.createMessage(component, this.actionBar);
        if (object == null) {
            return;
        }
        for (V v2 : this.viewers) {
            this.actionBar.sendMessage(v2, object);
        }
    }

    @Override
    public void playSound(Sound sound) {
        if (this.sound == null) {
            return;
        }
        for (V v2 : this.viewers) {
            Object p2 = this.sound.createPosition(v2);
            if (p2 == null) continue;
            this.sound.playSound(v2, sound, p2);
        }
    }

    @Override
    public void playSound(@NotNull Sound sound, Sound$Emitter sound$Emitter) {
        if (this.entitySound == null) {
            return;
        }
        if (sound$Emitter == Sound$Emitter.self()) {
            for (V v2 : this.viewers) {
                Object object = this.entitySound.createForSelf(v2, sound);
                if (object == null) continue;
                this.entitySound.playSound(v2, object);
            }
        } else {
            Object object = this.entitySound.createForEmitter(sound, sound$Emitter);
            if (object == null) {
                return;
            }
            for (V v3 : this.viewers) {
                this.entitySound.playSound(v3, object);
            }
        }
    }

    @Override
    public void playSound(Sound sound, double d2, double d3, double d4) {
        if (this.sound == null) {
            return;
        }
        Object p2 = this.sound.createPosition(d2, d3, d4);
        for (V v2 : this.viewers) {
            this.sound.playSound(v2, sound, p2);
        }
    }

    @Override
    public void stopSound(@NotNull SoundStop soundStop) {
        if (this.sound == null) {
            return;
        }
        for (V v2 : this.viewers) {
            this.sound.stopSound(v2, soundStop);
        }
    }

    @Override
    public void openBook(Book book) {
        if (this.book == null) {
            return;
        }
        String string = this.toPlain(book.title());
        String string2 = this.toPlain(book.author());
        LinkedList<Object> linkedList = new LinkedList<Object>();
        for (Component object : book.pages()) {
            Object object2 = this.createMessage(object, this.book);
            if (object2 == null) continue;
            linkedList.add(object2);
        }
        if (string == null || string2 == null || linkedList.isEmpty()) {
            return;
        }
        Object object = this.book.createBook(string, string2, linkedList);
        if (object == null) {
            return;
        }
        for (Object object2 : this.viewers) {
            this.book.openBook(object2, object);
        }
    }

    private String toPlain(Component component) {
        if (component == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        ComponentFlattener.basic().flatten(this.provider.componentRenderer.render(component, this), stringBuilder::append);
        return stringBuilder.toString();
    }

    @Override
    public void showTitle(Title title) {
        if (this.title == null) {
            return;
        }
        Object object = this.createMessage(title.title(), this.title);
        Object object2 = this.createMessage(title.subtitle(), this.title);
        Title$Times title$Times = title.times();
        int n2 = title$Times == null ? -1 : this.title.toTicks(title$Times.fadeIn());
        int n3 = title$Times == null ? -1 : this.title.toTicks(title$Times.stay());
        int n4 = title$Times == null ? -1 : this.title.toTicks(title$Times.fadeOut());
        Object object3 = this.title.createTitleCollection();
        if (n2 != -1 || n3 != -1 || n4 != -1) {
            this.title.contributeTimes(object3, n2, n3, n4);
        }
        this.title.contributeSubtitle(object3, object2);
        this.title.contributeTitle(object3, object);
        Object object4 = this.title.completeTitle(object3);
        if (object4 == null) {
            return;
        }
        for (V v2 : this.viewers) {
            this.title.showTitle(v2, object4);
        }
    }

    @Override
    public <T> void sendTitlePart(@NotNull TitlePart<T> titlePart, @NotNull T t2) {
        Object object;
        if (this.title == null) {
            return;
        }
        Objects.requireNonNull(t2, "value");
        Object object2 = this.title.createTitleCollection();
        if (titlePart == TitlePart.TITLE) {
            object = this.createMessage((Component)t2, this.title);
            if (object != null) {
                this.title.contributeTitle(object2, object);
            }
        } else if (titlePart == TitlePart.SUBTITLE) {
            object = this.createMessage((Component)t2, this.title);
            if (object != null) {
                this.title.contributeSubtitle(object2, object);
            }
        } else if (titlePart == TitlePart.TIMES) {
            object = (Title$Times)t2;
            int n2 = this.title.toTicks(object.fadeIn());
            int n3 = this.title.toTicks(object.stay());
            int n4 = this.title.toTicks(object.fadeOut());
            if (n2 != -1 || n3 != -1 || n4 != -1) {
                this.title.contributeTimes(object2, n2, n3, n4);
            }
        } else {
            throw new IllegalArgumentException("Unknown TitlePart '" + titlePart + "'");
        }
        object = this.title.completeTitle(object2);
        if (object == null) {
            return;
        }
        for (V v2 : this.viewers) {
            this.title.showTitle(v2, object);
        }
    }

    @Override
    public void clearTitle() {
        if (this.title == null) {
            return;
        }
        for (V v2 : this.viewers) {
            this.title.clearTitle(v2);
        }
    }

    @Override
    public void resetTitle() {
        if (this.title == null) {
            return;
        }
        for (V v2 : this.viewers) {
            this.title.resetTitle(v2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void showBossBar(@NotNull BossBar bossBar) {
        Facet$BossBar facet$BossBar;
        if (this.bossBar == null || this.bossBars == null) {
            return;
        }
        Map<BossBar, Facet$BossBar<V>> map = this.bossBars;
        synchronized (map) {
            facet$BossBar = this.bossBars.get(bossBar);
            if (facet$BossBar == null) {
                facet$BossBar = new FacetBossBarListener<V>(this.bossBar.createBossBar(this.viewers), component -> this.provider.componentRenderer.render((Component)component, this));
                this.bossBars.put(bossBar, facet$BossBar);
            }
        }
        if (facet$BossBar.isEmpty()) {
            facet$BossBar.bossBarInitialized(bossBar);
            bossBar.addListener(facet$BossBar);
        }
        for (Object e2 : this.viewers) {
            facet$BossBar.addViewer(e2);
        }
    }

    @Override
    public void hideBossBar(@NotNull BossBar bossBar) {
        if (this.bossBars == null) {
            return;
        }
        Facet$BossBar<V> facet$BossBar = this.bossBars.get(bossBar);
        if (facet$BossBar == null) {
            return;
        }
        for (V v2 : this.viewers) {
            facet$BossBar.removeViewer(v2);
        }
        if (facet$BossBar.isEmpty() && this.bossBars.remove(bossBar) != null) {
            bossBar.removeListener(facet$BossBar);
            facet$BossBar.close();
        }
    }

    @Override
    public void sendPlayerListHeader(@NotNull Component component) {
        if (this.tabList != null) {
            Object object = this.createMessage(component, this.tabList);
            if (object == null) {
                return;
            }
            for (V v2 : this.viewers) {
                this.tabList.send(v2, object, null);
            }
        }
    }

    @Override
    public void sendPlayerListFooter(@NotNull Component component) {
        if (this.tabList != null) {
            Object object = this.createMessage(component, this.tabList);
            if (object == null) {
                return;
            }
            for (V v2 : this.viewers) {
                this.tabList.send(v2, null, object);
            }
        }
    }

    @Override
    public void sendPlayerListHeaderAndFooter(@NotNull Component component, @NotNull Component component2) {
        if (this.tabList != null) {
            Object object = this.createMessage(component, this.tabList);
            Object object2 = this.createMessage(component2, this.tabList);
            if (object == null || object2 == null) {
                return;
            }
            for (V v2 : this.viewers) {
                this.tabList.send(v2, object, object2);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @NotNull
    public Pointers pointers() {
        if (this.pointers == null) {
            FacetAudience facetAudience = this;
            synchronized (facetAudience) {
                if (this.pointers == null) {
                    V v2 = this.viewer;
                    if (v2 == null) {
                        return Pointers.empty();
                    }
                    Pointers$Builder pointers$Builder = Pointers.builder();
                    this.contributePointers(pointers$Builder);
                    for (Facet$Pointers<V> facet$Pointers : this.pointerProviders) {
                        if (!facet$Pointers.isApplicable(v2)) continue;
                        facet$Pointers.contributePointers(v2, pointers$Builder);
                    }
                    this.pointers = (Pointers)pointers$Builder.build();
                    return this.pointers;
                }
            }
        }
        return this.pointers;
    }

    @ApiStatus.OverrideOnly
    protected void contributePointers(Pointers$Builder pointers$Builder) {
    }

    @Override
    public void close() {
        if (this.bossBars != null) {
            for (BossBar object : new LinkedList<BossBar>(this.bossBars.keySet())) {
                this.hideBossBar(object);
            }
            this.bossBars.clear();
        }
        for (Object object : this.viewers) {
            this.removeViewer(object);
        }
        this.viewers.clear();
    }

    @Nullable
    private Object createMessage(@NotNull Component component, Facet$Message<V, Object> facet$Message) {
        Component component2 = this.provider.componentRenderer.render(component, this);
        V v2 = this.viewer;
        return v2 == null ? null : facet$Message.createMessage(v2, component2);
    }
}

