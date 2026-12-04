/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.chat;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.chat.ChatType;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ChatType$Bound
extends Examinable {
    @Contract(pure=true)
    @NotNull
    public ChatType type();

    @Contract(pure=true)
    @NotNull
    public Component name();

    @Contract(pure=true)
    @Nullable
    public Component target();

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("type", this.type()), ExaminableProperty.of("name", this.name()), ExaminableProperty.of("target", this.target()));
    }
}

