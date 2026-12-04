/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.HashMap;
import java.util.Map;
import nexus.libs.kyori.adventure.key.InvalidKeyException;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.DataComponentValue$TagSerializable;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag$ActionHandler;
import org.jetbrains.annotations.NotNull;

final class HoverTag$ShowItem
implements HoverTag$ActionHandler<HoverEvent$ShowItem> {
    private static final HoverTag$ShowItem INSTANCE = new HoverTag$ShowItem();

    private HoverTag$ShowItem() {
    }

    @Override
    public HoverEvent$ShowItem parse(@NotNull ArgumentQueue argumentQueue, @NotNull Context context) {
        try {
            int n2;
            Key key = Key.key(argumentQueue.popOr("Show item hover needs at least an item ID").value());
            int n3 = n2 = argumentQueue.hasNext() ? argumentQueue.pop().asInt().orElseThrow(() -> context.newException("The count argument was not a valid integer")) : 1;
            if (argumentQueue.hasNext()) {
                String string = argumentQueue.peek().value();
                if (string.startsWith("{")) {
                    argumentQueue.pop();
                    return HoverTag$ShowItem.legacyShowItem(key, n2, string);
                }
                HashMap<Key, BinaryTagHolder> hashMap = new HashMap<Key, BinaryTagHolder>();
                while (argumentQueue.hasNext()) {
                    Key key2 = Key.key(argumentQueue.pop().value());
                    String string2 = argumentQueue.popOr("a value was expected for key " + key2).value();
                    hashMap.put(key2, BinaryTagHolder.binaryTagHolder(string2));
                }
                return HoverEvent$ShowItem.showItem((Keyed)key, n2, hashMap);
            }
            return HoverEvent$ShowItem.showItem(key, n2);
        }
        catch (NumberFormatException | InvalidKeyException runtimeException) {
            throw context.newException("Exception parsing show_item hover", runtimeException, argumentQueue);
        }
    }

    private static HoverEvent$ShowItem legacyShowItem(Key key, int n2, String string) {
        return HoverEvent$ShowItem.showItem(key, n2, BinaryTagHolder.binaryTagHolder(string));
    }

    @Override
    public void emit(HoverEvent$ShowItem hoverEvent$ShowItem, TokenEmitter tokenEmitter) {
        tokenEmitter.argument(HoverTag.compactAsString(hoverEvent$ShowItem.item()));
        if (hoverEvent$ShowItem.count() != 1 || HoverTag$ShowItem.hasLegacy(hoverEvent$ShowItem) || !hoverEvent$ShowItem.dataComponents().isEmpty()) {
            tokenEmitter.argument(Integer.toString(hoverEvent$ShowItem.count()));
            if (HoverTag$ShowItem.hasLegacy(hoverEvent$ShowItem)) {
                HoverTag$ShowItem.emitLegacyHover(hoverEvent$ShowItem, tokenEmitter);
            } else {
                for (Map.Entry<Key, DataComponentValue$TagSerializable> entry : hoverEvent$ShowItem.dataComponentsAs(DataComponentValue$TagSerializable.class).entrySet()) {
                    tokenEmitter.argument(entry.getKey().asMinimalString());
                    tokenEmitter.argument(entry.getValue().asBinaryTag().string());
                }
            }
        }
    }

    static boolean hasLegacy(HoverEvent$ShowItem hoverEvent$ShowItem) {
        return hoverEvent$ShowItem.nbt() != null;
    }

    static void emitLegacyHover(HoverEvent$ShowItem hoverEvent$ShowItem, TokenEmitter tokenEmitter) {
        if (hoverEvent$ShowItem.nbt() != null) {
            tokenEmitter.argument(hoverEvent$ShowItem.nbt().string());
        }
    }

    static /* synthetic */ HoverTag$ShowItem access$100() {
        return INSTANCE;
    }
}

