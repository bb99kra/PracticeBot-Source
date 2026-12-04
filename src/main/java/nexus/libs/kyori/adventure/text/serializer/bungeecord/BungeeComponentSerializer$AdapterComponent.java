/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonWriter
 *  net.md_5.bungee.api.chat.BaseComponent
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.stream.JsonWriter;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.SelfSerializable;
import org.jetbrains.annotations.NotNull;

class BungeeComponentSerializer$AdapterComponent
extends BaseComponent
implements SelfSerializable {
    private final Component component;
    private volatile String legacy;
    final /* synthetic */ BungeeComponentSerializer this$0;

    BungeeComponentSerializer$AdapterComponent(BungeeComponentSerializer bungeeComponentSerializer, Component component) {
        this.this$0 = bungeeComponentSerializer;
        this.component = component;
    }

    public String toLegacyText() {
        if (this.legacy == null) {
            this.legacy = BungeeComponentSerializer.access$100(this.this$0).serialize(this.component);
        }
        return this.legacy;
    }

    @NotNull
    public BaseComponent duplicate() {
        return this;
    }

    @Override
    public void write(JsonWriter jsonWriter) {
        BungeeComponentSerializer.access$200(this.this$0).serializer().getAdapter(Component.class).write(jsonWriter, (Object)this.component);
    }

    static /* synthetic */ Component access$000(BungeeComponentSerializer$AdapterComponent bungeeComponentSerializer$AdapterComponent) {
        return bungeeComponentSerializer$AdapterComponent.component;
    }
}

