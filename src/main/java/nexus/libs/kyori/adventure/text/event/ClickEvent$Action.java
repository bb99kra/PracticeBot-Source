/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Custom;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Dialog;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Int;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Text;
import nexus.libs.kyori.adventure.util.Index;
import org.jetbrains.annotations.NotNull;

public enum ClickEvent$Action {
    OPEN_URL("open_url", true, ClickEvent$Payload.Text.class),
    OPEN_FILE("open_file", false, ClickEvent$Payload.Text.class),
    RUN_COMMAND("run_command", true, ClickEvent$Payload.Text.class),
    SUGGEST_COMMAND("suggest_command", true, ClickEvent$Payload.Text.class),
    CHANGE_PAGE("change_page", true, ClickEvent$Payload.Int.class),
    COPY_TO_CLIPBOARD("copy_to_clipboard", true, ClickEvent$Payload.Text.class),
    SHOW_DIALOG("show_dialog", false, ClickEvent$Payload.Dialog.class),
    CUSTOM("custom", true, ClickEvent$Payload.Custom.class);

    public static final Index<String, ClickEvent$Action> NAMES;
    private final String name;
    private final boolean readable;
    private final Class<? extends ClickEvent$Payload> payloadType;

    private ClickEvent$Action(@NotNull String string2, boolean bl2, Class<? extends ClickEvent$Payload> clazz) {
        this.name = string2;
        this.readable = bl2;
        this.payloadType = clazz;
    }

    public boolean readable() {
        return this.readable;
    }

    public boolean supports(@NotNull ClickEvent$Payload clickEvent$Payload) {
        Objects.requireNonNull(clickEvent$Payload, "payload");
        return this.payloadType.isAssignableFrom(clickEvent$Payload.getClass());
    }

    @Deprecated
    @NotNull
    public Class<? extends ClickEvent$Payload> payloadType() {
        return this.payloadType;
    }

    @NotNull
    public String toString() {
        return this.name;
    }

    static {
        NAMES = Index.create(ClickEvent$Action.class, clickEvent$Action -> clickEvent$Action.name);
    }
}

