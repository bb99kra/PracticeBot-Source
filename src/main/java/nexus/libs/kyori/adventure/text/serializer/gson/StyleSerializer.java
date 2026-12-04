/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSyntaxException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Map;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Action;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Custom;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Int;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Text;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.format.ShadowColor;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonHacks;
import nexus.libs.kyori.adventure.text.serializer.gson.SerializerFactory;
import nexus.libs.kyori.adventure.text.serializer.gson.StyleSerializer$1;
import nexus.libs.kyori.adventure.text.serializer.gson.TextColorWrapper;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions$ClickEventValueMode;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions$HoverEventValueMode;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions$ShadowColorEmitMode;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.util.ARGBLike;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import nexus.libs.kyori.option.OptionState;

final class StyleSerializer
extends TypeAdapter<Style> {
    private static final TextDecoration[] DECORATIONS = new TextDecoration[]{TextDecoration.BOLD, TextDecoration.ITALIC, TextDecoration.UNDERLINED, TextDecoration.STRIKETHROUGH, TextDecoration.OBFUSCATED};
    private static final String FALLBACK_URL_PROTOCOL = "https://";
    private final LegacyHoverEventSerializer legacyHover;
    private final boolean emitValueFieldHover;
    private final boolean emitCamelCaseHover;
    private final boolean emitSnakeCaseHover;
    private final boolean emitCamelCaseClick;
    private final boolean emitSnakeCaseClick;
    private final boolean strictEventValues;
    private final boolean emitShadowColor;
    private final boolean emitStringPage;
    private final boolean emitClickUrlHttps;
    private final Gson gson;

    static TypeAdapter<Style> create(LegacyHoverEventSerializer legacyHoverEventSerializer, OptionState optionState, Gson gson) {
        JSONOptions$HoverEventValueMode jSONOptions$HoverEventValueMode = optionState.value(JSONOptions.EMIT_HOVER_EVENT_TYPE);
        JSONOptions$ClickEventValueMode jSONOptions$ClickEventValueMode = optionState.value(JSONOptions.EMIT_CLICK_EVENT_TYPE);
        return new StyleSerializer(legacyHoverEventSerializer, jSONOptions$HoverEventValueMode == JSONOptions$HoverEventValueMode.VALUE_FIELD || jSONOptions$HoverEventValueMode == JSONOptions$HoverEventValueMode.ALL, jSONOptions$HoverEventValueMode == JSONOptions$HoverEventValueMode.CAMEL_CASE || jSONOptions$HoverEventValueMode == JSONOptions$HoverEventValueMode.ALL, jSONOptions$HoverEventValueMode == JSONOptions$HoverEventValueMode.SNAKE_CASE || jSONOptions$HoverEventValueMode == JSONOptions$HoverEventValueMode.ALL, jSONOptions$ClickEventValueMode == JSONOptions$ClickEventValueMode.CAMEL_CASE || jSONOptions$ClickEventValueMode == JSONOptions$ClickEventValueMode.BOTH, jSONOptions$ClickEventValueMode == JSONOptions$ClickEventValueMode.SNAKE_CASE || jSONOptions$ClickEventValueMode == JSONOptions$ClickEventValueMode.BOTH, optionState.value(JSONOptions.VALIDATE_STRICT_EVENTS), optionState.value(JSONOptions.SHADOW_COLOR_MODE) != JSONOptions$ShadowColorEmitMode.NONE, optionState.value(JSONOptions.EMIT_CHANGE_PAGE_CLICK_EVENT_PAGE_AS_STRING), optionState.value(JSONOptions.EMIT_CLICK_URL_HTTPS), gson).nullSafe();
    }

    private StyleSerializer(LegacyHoverEventSerializer legacyHoverEventSerializer, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, Gson gson) {
        this.legacyHover = legacyHoverEventSerializer;
        this.emitValueFieldHover = bl2;
        this.emitCamelCaseHover = bl3;
        this.emitSnakeCaseHover = bl4;
        this.emitCamelCaseClick = bl5;
        this.emitSnakeCaseClick = bl6;
        this.strictEventValues = bl7;
        this.emitShadowColor = bl8;
        this.emitStringPage = bl9;
        this.emitClickUrlHttps = bl10;
        this.gson = gson;
    }

    public Style read(JsonReader jsonReader) {
        jsonReader.beginObject();
        Style$Builder style$Builder = Style.style();
        while (jsonReader.hasNext()) {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            String string = jsonReader.nextName();
            if (string.equals("font")) {
                style$Builder.font((Key)this.gson.fromJson(jsonReader, SerializerFactory.KEY_TYPE));
                continue;
            }
            if (string.equals("color")) {
                object5 = (TextColorWrapper)this.gson.fromJson(jsonReader, SerializerFactory.COLOR_WRAPPER_TYPE);
                if (object5.color != null) {
                    style$Builder.color(object5.color);
                    continue;
                }
                if (object5.decoration == null) continue;
                style$Builder.decoration(object5.decoration, TextDecoration$State.TRUE);
                continue;
            }
            if (string.equals("shadow_color")) {
                style$Builder.shadowColor((ARGBLike)this.gson.fromJson(jsonReader, SerializerFactory.SHADOW_COLOR_TYPE));
                continue;
            }
            if (TextDecoration.NAMES.keys().contains(string)) {
                style$Builder.decoration(TextDecoration.NAMES.value(string), GsonHacks.readBoolean(jsonReader));
                continue;
            }
            if (string.equals("insertion")) {
                style$Builder.insertion(jsonReader.nextString());
                continue;
            }
            if (string.equals("click_event") || string.equals("clickEvent")) {
                jsonReader.beginObject();
                object5 = null;
                object4 = null;
                object3 = null;
                object2 = null;
                while (jsonReader.hasNext()) {
                    object = jsonReader.nextName();
                    if (((String)object).equals("action")) {
                        object5 = (ClickEvent$Action)((Object)this.gson.fromJson(jsonReader, SerializerFactory.CLICK_ACTION_TYPE));
                        continue;
                    }
                    if (((String)object).equals("page")) {
                        if (jsonReader.peek() == JsonToken.NUMBER) {
                            object2 = jsonReader.nextInt();
                            continue;
                        }
                        if (jsonReader.peek() == JsonToken.STRING) {
                            object2 = Integer.parseInt(jsonReader.nextString());
                            continue;
                        }
                        if (jsonReader.peek() == JsonToken.NULL) {
                            throw ComponentSerializerImpl.notSureHowToDeserialize(object);
                        }
                        jsonReader.skipValue();
                        continue;
                    }
                    if (((String)object).equals("value") || ((String)object).equals("url") || ((String)object).equals("path") || ((String)object).equals("command") || ((String)object).equals("payload")) {
                        if (jsonReader.peek() == JsonToken.NULL) {
                            if (this.strictEventValues) {
                                throw ComponentSerializerImpl.notSureHowToDeserialize(object);
                            }
                            jsonReader.nextNull();
                            continue;
                        }
                        object4 = jsonReader.nextString();
                        continue;
                    }
                    if (((String)object).equals("id")) {
                        object3 = Key.key(jsonReader.nextString());
                        continue;
                    }
                    jsonReader.skipValue();
                }
                if (object5 != null && ((ClickEvent$Action)((Object)object5)).readable()) {
                    switch (StyleSerializer$1.$SwitchMap$net$kyori$adventure$text$event$ClickEvent$Action[((Enum)object5).ordinal()]) {
                        case 1: {
                            if (object4 == null) break;
                            style$Builder.clickEvent(ClickEvent.openUrl((String)object4));
                            break;
                        }
                        case 2: {
                            if (object4 == null) break;
                            style$Builder.clickEvent(ClickEvent.runCommand((String)object4));
                            break;
                        }
                        case 3: {
                            if (object4 == null) break;
                            style$Builder.clickEvent(ClickEvent.suggestCommand((String)object4));
                            break;
                        }
                        case 4: {
                            if (object2 == null) break;
                            style$Builder.clickEvent(ClickEvent.changePage((Integer)object2));
                            break;
                        }
                        case 5: {
                            if (object4 == null) break;
                            style$Builder.clickEvent(ClickEvent.copyToClipboard((String)object4));
                            break;
                        }
                        case 6: {
                            if (object3 == null || object4 == null) break;
                            style$Builder.clickEvent(ClickEvent.custom((Key)object3, (String)object4));
                            break;
                        }
                    }
                }
                jsonReader.endObject();
                continue;
            }
            if (string.equals("hover_event") || string.equals("hoverEvent")) {
                JsonElement jsonElement;
                object5 = (JsonObject)this.gson.fromJson(jsonReader, JsonObject.class);
                if (object5 == null || (object4 = object5.getAsJsonPrimitive("action")) == null || !((HoverEvent$Action)(object3 = (HoverEvent$Action)this.gson.fromJson((JsonElement)object4, SerializerFactory.HOVER_ACTION_TYPE))).readable()) continue;
                object = ((HoverEvent$Action)object3).type();
                if (object5.has("contents")) {
                    jsonElement = object5.get("contents");
                    if (GsonHacks.isNullOrEmpty(jsonElement)) {
                        if (this.strictEventValues) {
                            throw ComponentSerializerImpl.notSureHowToDeserialize(jsonElement);
                        }
                        object2 = null;
                    } else {
                        object2 = SerializerFactory.COMPONENT_TYPE.isAssignableFrom((Class<?>)object) ? this.gson.fromJson(jsonElement, SerializerFactory.COMPONENT_TYPE) : (SerializerFactory.SHOW_ITEM_TYPE.isAssignableFrom((Class<?>)object) ? this.gson.fromJson(jsonElement, SerializerFactory.SHOW_ITEM_TYPE) : (SerializerFactory.SHOW_ENTITY_TYPE.isAssignableFrom((Class<?>)object) ? this.gson.fromJson(jsonElement, SerializerFactory.SHOW_ENTITY_TYPE) : null));
                    }
                } else if (object5.has("value")) {
                    jsonElement = object5.get("value");
                    if (GsonHacks.isNullOrEmpty(jsonElement)) {
                        if (this.strictEventValues) {
                            throw ComponentSerializerImpl.notSureHowToDeserialize(jsonElement);
                        }
                        object2 = null;
                    } else if (SerializerFactory.COMPONENT_TYPE.isAssignableFrom((Class<?>)object)) {
                        Component component = (Component)this.gson.fromJson(jsonElement, SerializerFactory.COMPONENT_TYPE);
                        object2 = this.legacyHoverEventContents((HoverEvent$Action<?>)object3, component);
                    } else {
                        object2 = SerializerFactory.STRING_TYPE.isAssignableFrom((Class<?>)object) ? this.gson.fromJson(jsonElement, SerializerFactory.STRING_TYPE) : null;
                    }
                } else if (SerializerFactory.SHOW_ITEM_TYPE.isAssignableFrom((Class<?>)object)) {
                    object2 = this.gson.fromJson((JsonElement)object5, SerializerFactory.SHOW_ITEM_TYPE);
                } else if (SerializerFactory.SHOW_ENTITY_TYPE.isAssignableFrom((Class<?>)object)) {
                    object2 = this.gson.fromJson((JsonElement)object5, SerializerFactory.SHOW_ENTITY_TYPE);
                } else {
                    if (this.strictEventValues) {
                        throw ComponentSerializerImpl.notSureHowToDeserialize(object5);
                    }
                    object2 = null;
                }
                if (object2 == null) continue;
                style$Builder.hoverEvent(HoverEvent.hoverEvent(object3, object2));
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return style$Builder.build();
    }

    private Object legacyHoverEventContents(HoverEvent$Action<?> hoverEvent$Action, Component component) {
        if (hoverEvent$Action == HoverEvent$Action.SHOW_TEXT) {
            return component;
        }
        if (this.legacyHover != null) {
            try {
                if (hoverEvent$Action == HoverEvent$Action.SHOW_ENTITY) {
                    return this.legacyHover.deserializeShowEntity(component, this.decoder());
                }
                if (hoverEvent$Action == HoverEvent$Action.SHOW_ITEM) {
                    return this.legacyHover.deserializeShowItem(component);
                }
            }
            catch (IOException iOException) {
                throw new JsonParseException((Throwable)iOException);
            }
        }
        throw new UnsupportedOperationException();
    }

    private Codec$Decoder<Component, String, JsonParseException> decoder() {
        return string -> (Component)this.gson.fromJson(string, SerializerFactory.COMPONENT_TYPE);
    }

    private Codec$Encoder<Component, String, JsonParseException> encoder() {
        return component -> this.gson.toJson(component, SerializerFactory.COMPONENT_TYPE);
    }

    public void write(JsonWriter jsonWriter, Style style) {
        Object object;
        String string;
        ShadowColor shadowColor;
        Object object2;
        Object object3;
        jsonWriter.beginObject();
        for (TextDecoration object42 : DECORATIONS) {
            object3 = style.decoration(object42);
            if (object3 == TextDecoration$State.NOT_SET) continue;
            object2 = TextDecoration.NAMES.key(object42);
            assert (object2 != null);
            jsonWriter.name((String)object2);
            jsonWriter.value(object3 == TextDecoration$State.TRUE);
        }
        TextColor textColor = style.color();
        if (textColor != null) {
            jsonWriter.name("color");
            this.gson.toJson((Object)textColor, SerializerFactory.COLOR_TYPE, jsonWriter);
        }
        if ((shadowColor = style.shadowColor()) != null && this.emitShadowColor) {
            jsonWriter.name("shadow_color");
            this.gson.toJson((Object)shadowColor, SerializerFactory.SHADOW_COLOR_TYPE, jsonWriter);
        }
        if ((string = style.insertion()) != null) {
            jsonWriter.name("insertion");
            jsonWriter.value(string);
        }
        if ((object3 = style.clickEvent()) != null) {
            object2 = ((ClickEvent)object3).action();
            if (this.emitSnakeCaseClick) {
                jsonWriter.name("click_event");
                jsonWriter.beginObject();
                jsonWriter.name("action");
                this.gson.toJson(object2, SerializerFactory.CLICK_ACTION_TYPE, jsonWriter);
                if (((ClickEvent$Action)((Object)object2)).readable()) {
                    Object object4;
                    object = ((ClickEvent)object3).payload();
                    if (object instanceof ClickEvent$Payload$Text) {
                        switch (StyleSerializer$1.$SwitchMap$net$kyori$adventure$text$event$ClickEvent$Action[((Enum)object2).ordinal()]) {
                            case 1: {
                                jsonWriter.name("url");
                                break;
                            }
                            case 2: 
                            case 3: {
                                jsonWriter.name("command");
                                break;
                            }
                            case 5: {
                                jsonWriter.name("value");
                            }
                        }
                        object4 = ((ClickEvent$Payload$Text)object).value();
                        if (object2 == ClickEvent$Action.OPEN_URL && this.emitClickUrlHttps && !StyleSerializer.isValidUrlScheme((String)object4)) {
                            object4 = FALLBACK_URL_PROTOCOL + object4;
                        }
                        jsonWriter.value((String)object4);
                    } else if (object instanceof ClickEvent$Payload$Custom) {
                        object4 = (ClickEvent$Payload$Custom)object;
                        jsonWriter.name("id");
                        this.gson.toJson((Object)object4.key(), SerializerFactory.KEY_TYPE, jsonWriter);
                        jsonWriter.name("payload");
                        jsonWriter.value(object4.data());
                    } else if (object instanceof ClickEvent$Payload$Int) {
                        object4 = (ClickEvent$Payload$Int)object;
                        jsonWriter.name("page");
                        if (this.emitStringPage) {
                            jsonWriter.value(String.valueOf(object4.integer()));
                        } else {
                            jsonWriter.value((long)object4.integer());
                        }
                    }
                }
                jsonWriter.endObject();
            }
            if (this.emitCamelCaseClick && ((ClickEvent$Action)((Object)object2)).payloadType() == ClickEvent$Payload$Text.class) {
                jsonWriter.name("clickEvent");
                jsonWriter.beginObject();
                jsonWriter.name("action");
                this.gson.toJson(object2, SerializerFactory.CLICK_ACTION_TYPE, jsonWriter);
                jsonWriter.name("value");
                object = ((ClickEvent)object3).value();
                if (object2 == ClickEvent$Action.OPEN_URL && this.emitClickUrlHttps && !StyleSerializer.isValidUrlScheme((String)object)) {
                    object = FALLBACK_URL_PROTOCOL + (String)object;
                }
                jsonWriter.value((String)object);
                jsonWriter.endObject();
            }
        }
        if ((object2 = style.hoverEvent()) != null && ((this.emitSnakeCaseHover || this.emitCamelCaseHover) && ((HoverEvent)object2).action() != HoverEvent$Action.SHOW_ACHIEVEMENT || this.emitValueFieldHover)) {
            object = ((HoverEvent)object2).action();
            if (this.emitSnakeCaseHover && object != HoverEvent$Action.SHOW_ACHIEVEMENT) {
                jsonWriter.name("hover_event");
                jsonWriter.beginObject();
                jsonWriter.name("action");
                this.gson.toJson(object, SerializerFactory.HOVER_ACTION_TYPE, jsonWriter);
                if (object == HoverEvent$Action.SHOW_ITEM) {
                    for (Map.Entry entry : this.gson.toJsonTree(((HoverEvent)object2).value(), SerializerFactory.SHOW_ITEM_TYPE).getAsJsonObject().entrySet()) {
                        jsonWriter.name((String)entry.getKey());
                        this.gson.toJson((JsonElement)entry.getValue(), jsonWriter);
                    }
                } else if (object == HoverEvent$Action.SHOW_ENTITY) {
                    for (Map.Entry entry : this.gson.toJsonTree(((HoverEvent)object2).value(), SerializerFactory.SHOW_ENTITY_TYPE).getAsJsonObject().entrySet()) {
                        jsonWriter.name((String)entry.getKey());
                        this.gson.toJson((JsonElement)entry.getValue(), jsonWriter);
                    }
                } else if (object == HoverEvent$Action.SHOW_TEXT) {
                    jsonWriter.name("value");
                    this.gson.toJson(((HoverEvent)object2).value(), SerializerFactory.COMPONENT_TYPE, jsonWriter);
                } else {
                    throw new JsonParseException("Don't know how to serialize " + ((HoverEvent)object2).value());
                }
                jsonWriter.endObject();
            }
            if (this.emitCamelCaseHover || this.emitValueFieldHover) {
                jsonWriter.name("hoverEvent");
                jsonWriter.beginObject();
                jsonWriter.name("action");
                this.gson.toJson(object, SerializerFactory.HOVER_ACTION_TYPE, jsonWriter);
                if (this.emitCamelCaseHover && object != HoverEvent$Action.SHOW_ACHIEVEMENT) {
                    jsonWriter.name("contents");
                    if (object == HoverEvent$Action.SHOW_ITEM) {
                        this.gson.toJson(((HoverEvent)object2).value(), SerializerFactory.SHOW_ITEM_TYPE, jsonWriter);
                    } else if (object == HoverEvent$Action.SHOW_ENTITY) {
                        this.gson.toJson(((HoverEvent)object2).value(), SerializerFactory.SHOW_ENTITY_TYPE, jsonWriter);
                    } else if (object == HoverEvent$Action.SHOW_TEXT) {
                        this.gson.toJson(((HoverEvent)object2).value(), SerializerFactory.COMPONENT_TYPE, jsonWriter);
                    } else {
                        throw new JsonParseException("Don't know how to serialize " + ((HoverEvent)object2).value());
                    }
                }
                if (this.emitValueFieldHover) {
                    jsonWriter.name("value");
                    this.serializeLegacyHoverEvent((HoverEvent<?>)object2, jsonWriter);
                }
                jsonWriter.endObject();
            }
        }
        if ((object = style.font()) != null) {
            jsonWriter.name("font");
            this.gson.toJson(object, SerializerFactory.KEY_TYPE, jsonWriter);
        }
        jsonWriter.endObject();
    }

    private void serializeLegacyHoverEvent(HoverEvent<?> hoverEvent, JsonWriter jsonWriter) {
        if (hoverEvent.action() == HoverEvent$Action.SHOW_TEXT) {
            this.gson.toJson(hoverEvent.value(), SerializerFactory.COMPONENT_TYPE, jsonWriter);
        } else if (hoverEvent.action() == HoverEvent$Action.SHOW_ACHIEVEMENT) {
            this.gson.toJson(hoverEvent.value(), String.class, jsonWriter);
        } else if (this.legacyHover != null) {
            Component component = null;
            try {
                if (hoverEvent.action() == HoverEvent$Action.SHOW_ENTITY) {
                    component = this.legacyHover.serializeShowEntity((HoverEvent$ShowEntity)hoverEvent.value(), this.encoder());
                } else if (hoverEvent.action() == HoverEvent$Action.SHOW_ITEM) {
                    component = this.legacyHover.serializeShowItem((HoverEvent$ShowItem)hoverEvent.value());
                }
            }
            catch (IOException iOException) {
                throw new JsonSyntaxException((Throwable)iOException);
            }
            if (component != null) {
                this.gson.toJson((Object)component, SerializerFactory.COMPONENT_TYPE, jsonWriter);
            } else {
                jsonWriter.nullValue();
            }
        } else {
            jsonWriter.nullValue();
        }
    }

    private static boolean isValidUrlScheme(String string) {
        return string.startsWith("http://") || string.startsWith(FALLBACK_URL_PROTOCOL);
    }

    static {
        EnumSet<TextDecoration> enumSet = EnumSet.allOf(TextDecoration.class);
        for (TextDecoration textDecoration : DECORATIONS) {
            enumSet.remove(textDecoration);
        }
        if (!enumSet.isEmpty()) {
            throw new IllegalStateException("Gson serializer is missing some text decorations: " + enumSet);
        }
    }
}

