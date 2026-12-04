/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.event;

import java.net.URL;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.ClickCallback;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options$Builder;
import nexus.libs.kyori.adventure.text.event.ClickCallbackInternals;
import nexus.libs.kyori.adventure.text.event.ClickCallbackOptionsImpl;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Action;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Int;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Text;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClickEvent
implements StyleBuilderApplicable,
Examinable {
    private final ClickEvent$Action action;
    private final ClickEvent$Payload payload;

    @NotNull
    public static ClickEvent openUrl(@NotNull String string) {
        return new ClickEvent(ClickEvent$Action.OPEN_URL, ClickEvent$Payload.string(string));
    }

    @NotNull
    public static ClickEvent openUrl(@NotNull URL uRL) {
        return ClickEvent.openUrl(uRL.toExternalForm());
    }

    @NotNull
    public static ClickEvent openFile(@NotNull String string) {
        return new ClickEvent(ClickEvent$Action.OPEN_FILE, ClickEvent$Payload.string(string));
    }

    @NotNull
    public static ClickEvent runCommand(@NotNull String string) {
        return new ClickEvent(ClickEvent$Action.RUN_COMMAND, ClickEvent$Payload.string(string));
    }

    @NotNull
    public static ClickEvent suggestCommand(@NotNull String string) {
        return new ClickEvent(ClickEvent$Action.SUGGEST_COMMAND, ClickEvent$Payload.string(string));
    }

    @Deprecated
    @NotNull
    public static ClickEvent changePage(@NotNull String string) {
        Objects.requireNonNull(string, "page");
        return new ClickEvent(ClickEvent$Action.CHANGE_PAGE, ClickEvent$Payload.integer(Integer.parseInt(string)));
    }

    @NotNull
    public static ClickEvent changePage(int n2) {
        return new ClickEvent(ClickEvent$Action.CHANGE_PAGE, ClickEvent$Payload.integer(n2));
    }

    @NotNull
    public static ClickEvent copyToClipboard(@NotNull String string) {
        return new ClickEvent(ClickEvent$Action.COPY_TO_CLIPBOARD, ClickEvent$Payload.string(string));
    }

    @NotNull
    public static ClickEvent callback(@NotNull ClickCallback<Audience> clickCallback) {
        return ClickCallbackInternals.PROVIDER.create(Objects.requireNonNull(clickCallback, "function"), ClickCallbackOptionsImpl.DEFAULT);
    }

    @NotNull
    public static ClickEvent callback(@NotNull ClickCallback<Audience> clickCallback, ClickCallback$Options clickCallback$Options) {
        return ClickCallbackInternals.PROVIDER.create(Objects.requireNonNull(clickCallback, "function"), Objects.requireNonNull(clickCallback$Options, "options"));
    }

    @NotNull
    public static ClickEvent callback(@NotNull ClickCallback<Audience> clickCallback, @NotNull Consumer<ClickCallback$Options$Builder> consumer) {
        return ClickCallbackInternals.PROVIDER.create(Objects.requireNonNull(clickCallback, "function"), (ClickCallback$Options)AbstractBuilder.configureAndBuild(ClickCallback$Options.builder(), Objects.requireNonNull(consumer, "optionsBuilder")));
    }

    @NotNull
    public static ClickEvent showDialog(@NotNull DialogLike dialogLike) {
        Objects.requireNonNull(dialogLike, "dialog");
        return new ClickEvent(ClickEvent$Action.SHOW_DIALOG, ClickEvent$Payload.dialog(dialogLike));
    }

    @Deprecated
    @NotNull
    public static ClickEvent custom(@NotNull Key key, @NotNull String string) {
        return ClickEvent.custom(key, BinaryTagHolder.binaryTagHolder(string));
    }

    @NotNull
    public static ClickEvent custom(@NotNull Key key, @NotNull BinaryTagHolder binaryTagHolder) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(binaryTagHolder, "nbt");
        return new ClickEvent(ClickEvent$Action.CUSTOM, ClickEvent$Payload.custom(key, binaryTagHolder));
    }

    @Deprecated
    @NotNull
    public static ClickEvent clickEvent(@NotNull ClickEvent$Action clickEvent$Action, @NotNull String string) {
        if (clickEvent$Action == ClickEvent$Action.CHANGE_PAGE) {
            return ClickEvent.changePage(string);
        }
        if (!clickEvent$Action.payloadType().equals(ClickEvent$Payload$Text.class)) {
            throw new IllegalArgumentException("Action " + (Object)((Object)clickEvent$Action) + " does not support string payloads");
        }
        return new ClickEvent(clickEvent$Action, ClickEvent$Payload.string(string));
    }

    @NotNull
    public static ClickEvent clickEvent(@NotNull ClickEvent$Action clickEvent$Action, @NotNull ClickEvent$Payload clickEvent$Payload) {
        return new ClickEvent(clickEvent$Action, clickEvent$Payload);
    }

    private ClickEvent(@NotNull ClickEvent$Action clickEvent$Action, @NotNull ClickEvent$Payload clickEvent$Payload) {
        if (!clickEvent$Action.supports(clickEvent$Payload)) {
            throw new IllegalArgumentException("Action " + (Object)((Object)clickEvent$Action) + " does not support payload " + clickEvent$Payload);
        }
        this.action = Objects.requireNonNull(clickEvent$Action, "action");
        this.payload = Objects.requireNonNull(clickEvent$Payload, "payload");
    }

    @NotNull
    public ClickEvent$Action action() {
        return this.action;
    }

    @Deprecated
    @NotNull
    public String value() {
        if (this.payload instanceof ClickEvent$Payload$Text) {
            return ((ClickEvent$Payload$Text)this.payload).value();
        }
        if (this.action == ClickEvent$Action.CHANGE_PAGE) {
            return String.valueOf(((ClickEvent$Payload$Int)this.payload).integer());
        }
        throw new IllegalStateException("Payload is not a string payload, is " + this.payload);
    }

    @NotNull
    public ClickEvent$Payload payload() {
        return this.payload;
    }

    @Override
    public void styleApply(Style$Builder style$Builder) {
        style$Builder.clickEvent(this);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ClickEvent clickEvent = (ClickEvent)object;
        return this.action == clickEvent.action && Objects.equals(this.payload, clickEvent.payload);
    }

    public int hashCode() {
        int n2 = this.action.hashCode();
        n2 = 31 * n2 + this.payload.hashCode();
        return n2;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("action", (Object)this.action), ExaminableProperty.of("payload", this.payload));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

