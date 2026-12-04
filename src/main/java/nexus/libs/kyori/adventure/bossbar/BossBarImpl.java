/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.bossbar;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Listener;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.bossbar.BossBarImplementation;
import nexus.libs.kyori.adventure.bossbar.BossBarViewer;
import nexus.libs.kyori.adventure.bossbar.HackyBossBarPlatformBridge;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BossBarImpl
extends HackyBossBarPlatformBridge
implements BossBar {
    private final List<BossBar$Listener> listeners = new CopyOnWriteArrayList<BossBar$Listener>();
    private Component name;
    private float progress;
    private BossBar$Color color;
    private BossBar$Overlay overlay;
    private final Set<BossBar$Flag> flags = EnumSet.noneOf(BossBar$Flag.class);
    @Nullable
    BossBarImplementation implementation;

    BossBarImpl(@NotNull Component component, float f2, @NotNull BossBar$Color bossBar$Color, @NotNull BossBar$Overlay bossBar$Overlay) {
        this.name = Objects.requireNonNull(component, "name");
        this.progress = f2;
        this.color = Objects.requireNonNull(bossBar$Color, "color");
        this.overlay = Objects.requireNonNull(bossBar$Overlay, "overlay");
    }

    BossBarImpl(@NotNull Component component, float f2, @NotNull BossBar$Color bossBar$Color, @NotNull BossBar$Overlay bossBar$Overlay, @NotNull Set<BossBar$Flag> set) {
        this(component, f2, bossBar$Color, bossBar$Overlay);
        this.flags.addAll(set);
    }

    @Override
    @NotNull
    public Component name() {
        return this.name;
    }

    @Override
    @NotNull
    public BossBar name(@NotNull Component component) {
        Objects.requireNonNull(component, "name");
        Component component2 = this.name;
        this.name = component;
        this.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarNameChanged(this, component2, component));
        return this;
    }

    @Override
    public float progress() {
        return this.progress;
    }

    @Override
    @NotNull
    public BossBar progress(float f2) {
        BossBarImpl.checkProgress(f2);
        float f3 = this.progress;
        if (f2 != f3) {
            this.progress = f2;
            this.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarProgressChanged(this, f3, f2));
        }
        return this;
    }

    static void checkProgress(float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("progress must be between 0.0 and 1.0, was " + f2);
        }
    }

    @Override
    @NotNull
    public BossBar$Color color() {
        return this.color;
    }

    @Override
    @NotNull
    public BossBar color(@NotNull BossBar$Color bossBar$Color) {
        Objects.requireNonNull(bossBar$Color, "color");
        BossBar$Color bossBar$Color2 = this.color;
        if (bossBar$Color != bossBar$Color2) {
            this.color = bossBar$Color;
            this.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarColorChanged(this, bossBar$Color2, bossBar$Color));
        }
        return this;
    }

    @Override
    @NotNull
    public BossBar$Overlay overlay() {
        return this.overlay;
    }

    @Override
    @NotNull
    public BossBar overlay(@NotNull BossBar$Overlay bossBar$Overlay) {
        Objects.requireNonNull(bossBar$Overlay, "overlay");
        BossBar$Overlay bossBar$Overlay2 = this.overlay;
        if (bossBar$Overlay != bossBar$Overlay2) {
            this.overlay = bossBar$Overlay;
            this.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarOverlayChanged(this, bossBar$Overlay2, bossBar$Overlay));
        }
        return this;
    }

    @Override
    @NotNull
    public Set<BossBar$Flag> flags() {
        return Collections.unmodifiableSet(this.flags);
    }

    @Override
    @NotNull
    public BossBar flags(@NotNull Set<BossBar$Flag> set) {
        if (set.isEmpty() && !this.flags.isEmpty()) {
            EnumSet<BossBar$Flag> enumSet = EnumSet.copyOf(this.flags);
            this.flags.clear();
            this.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarFlagsChanged(this, Collections.emptySet(), enumSet));
        } else if (!this.flags.equals(set)) {
            EnumSet<BossBar$Flag> enumSet = EnumSet.copyOf(this.flags);
            this.flags.clear();
            this.flags.addAll(set);
            EnumSet<BossBar$Flag> enumSet2 = EnumSet.copyOf(set);
            enumSet2.removeIf(enumSet::contains);
            EnumSet<BossBar$Flag> enumSet3 = EnumSet.copyOf(enumSet);
            enumSet3.removeIf(this.flags::contains);
            this.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarFlagsChanged(this, enumSet2, enumSet3));
        }
        return this;
    }

    @Override
    public boolean hasFlag(@NotNull BossBar$Flag bossBar$Flag) {
        return this.flags.contains((Object)bossBar$Flag);
    }

    @Override
    @NotNull
    public BossBar addFlag(@NotNull BossBar$Flag bossBar$Flag) {
        return this.editFlags(bossBar$Flag, Set::add, BossBarImpl::onFlagsAdded);
    }

    @Override
    @NotNull
    public BossBar removeFlag(@NotNull BossBar$Flag bossBar$Flag) {
        return this.editFlags(bossBar$Flag, Set::remove, BossBarImpl::onFlagsRemoved);
    }

    @NotNull
    private BossBar editFlags(@NotNull BossBar$Flag bossBar$Flag, @NotNull BiPredicate<Set<BossBar$Flag>, BossBar$Flag> biPredicate, BiConsumer<BossBarImpl, Set<BossBar$Flag>> biConsumer) {
        if (biPredicate.test(this.flags, bossBar$Flag)) {
            biConsumer.accept(this, Collections.singleton(bossBar$Flag));
        }
        return this;
    }

    @Override
    @NotNull
    public BossBar addFlags(BossBar$Flag ... bossBar$FlagArray) {
        return this.editFlags(bossBar$FlagArray, Set::add, BossBarImpl::onFlagsAdded);
    }

    @Override
    @NotNull
    public BossBar removeFlags(BossBar$Flag ... bossBar$FlagArray) {
        return this.editFlags(bossBar$FlagArray, Set::remove, BossBarImpl::onFlagsRemoved);
    }

    @NotNull
    private BossBar editFlags(BossBar$Flag[] bossBar$FlagArray, BiPredicate<Set<BossBar$Flag>, BossBar$Flag> biPredicate, BiConsumer<BossBarImpl, Set<BossBar$Flag>> biConsumer) {
        if (bossBar$FlagArray.length == 0) {
            return this;
        }
        EnumSet<BossBar$Flag> enumSet = null;
        int n2 = bossBar$FlagArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!biPredicate.test(this.flags, bossBar$FlagArray[i2])) continue;
            if (enumSet == null) {
                enumSet = EnumSet.noneOf(BossBar$Flag.class);
            }
            enumSet.add(bossBar$FlagArray[i2]);
        }
        if (enumSet != null) {
            biConsumer.accept(this, enumSet);
        }
        return this;
    }

    @Override
    @NotNull
    public BossBar addFlags(@NotNull Iterable<BossBar$Flag> iterable) {
        return this.editFlags(iterable, Set::add, BossBarImpl::onFlagsAdded);
    }

    @Override
    @NotNull
    public BossBar removeFlags(@NotNull Iterable<BossBar$Flag> iterable) {
        return this.editFlags(iterable, Set::remove, BossBarImpl::onFlagsRemoved);
    }

    @NotNull
    private BossBar editFlags(Iterable<BossBar$Flag> iterable, BiPredicate<Set<BossBar$Flag>, BossBar$Flag> biPredicate, BiConsumer<BossBarImpl, Set<BossBar$Flag>> biConsumer) {
        EnumSet<BossBar$Flag> enumSet = null;
        for (BossBar$Flag bossBar$Flag : iterable) {
            if (!biPredicate.test(this.flags, bossBar$Flag)) continue;
            if (enumSet == null) {
                enumSet = EnumSet.noneOf(BossBar$Flag.class);
            }
            enumSet.add(bossBar$Flag);
        }
        if (enumSet != null) {
            biConsumer.accept(this, enumSet);
        }
        return this;
    }

    @Override
    @NotNull
    public BossBar addListener(@NotNull BossBar$Listener bossBar$Listener) {
        this.listeners.add(bossBar$Listener);
        return this;
    }

    @Override
    @NotNull
    public BossBar removeListener(@NotNull BossBar$Listener bossBar$Listener) {
        this.listeners.remove(bossBar$Listener);
        return this;
    }

    @Override
    @NotNull
    public Iterable<? extends BossBarViewer> viewers() {
        if (this.implementation != null) {
            return this.implementation.viewers();
        }
        return Collections.emptyList();
    }

    private void forEachListener(@NotNull Consumer<BossBar$Listener> consumer) {
        for (BossBar$Listener bossBar$Listener : this.listeners) {
            consumer.accept(bossBar$Listener);
        }
    }

    private static void onFlagsAdded(BossBarImpl bossBarImpl, Set<BossBar$Flag> set) {
        bossBarImpl.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarFlagsChanged(bossBarImpl, set, Collections.emptySet()));
    }

    private static void onFlagsRemoved(BossBarImpl bossBarImpl, Set<BossBar$Flag> set) {
        bossBarImpl.forEachListener(bossBar$Listener -> bossBar$Listener.bossBarFlagsChanged(bossBarImpl, Collections.emptySet(), set));
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("name", this.name), ExaminableProperty.of("progress", this.progress), ExaminableProperty.of("color", (Object)this.color), ExaminableProperty.of("overlay", (Object)this.overlay), ExaminableProperty.of("flags", this.flags));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

