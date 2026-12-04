/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormat;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormatSet;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LegacyComponentSerializerImpl$BuilderImpl
implements LegacyComponentSerializer$Builder {
    private char character = (char)167;
    private char hexCharacter = (char)35;
    private TextReplacementConfig urlReplacementConfig = null;
    private boolean hexColours = false;
    private boolean useTerriblyStupidHexFormat = false;
    private ComponentFlattener flattener = ComponentFlattener.basic();
    private CharacterAndFormatSet formats = CharacterAndFormatSet.DEFAULT;

    LegacyComponentSerializerImpl$BuilderImpl() {
        LegacyComponentSerializerImpl.BUILDER.accept(this);
    }

    LegacyComponentSerializerImpl$BuilderImpl(@NotNull LegacyComponentSerializerImpl legacyComponentSerializerImpl) {
        this();
        this.character = LegacyComponentSerializerImpl.access$400(legacyComponentSerializerImpl);
        this.hexCharacter = LegacyComponentSerializerImpl.access$800(legacyComponentSerializerImpl);
        this.urlReplacementConfig = LegacyComponentSerializerImpl.access$900(legacyComponentSerializerImpl);
        this.hexColours = LegacyComponentSerializerImpl.access$1000(legacyComponentSerializerImpl);
        this.useTerriblyStupidHexFormat = LegacyComponentSerializerImpl.access$1100(legacyComponentSerializerImpl);
        this.flattener = LegacyComponentSerializerImpl.access$1200(legacyComponentSerializerImpl);
        this.formats = LegacyComponentSerializerImpl.access$1300(legacyComponentSerializerImpl);
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder character(char c2) {
        this.character = c2;
        return this;
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder hexCharacter(char c2) {
        this.hexCharacter = c2;
        return this;
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder extractUrls() {
        return this.extractUrls(LegacyComponentSerializerImpl.DEFAULT_URL_PATTERN, null);
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern pattern) {
        return this.extractUrls(pattern, null);
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder extractUrls(@Nullable Style style) {
        return this.extractUrls(LegacyComponentSerializerImpl.DEFAULT_URL_PATTERN, style);
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern pattern, @Nullable Style style) {
        Objects.requireNonNull(pattern, "pattern");
        this.urlReplacementConfig = (TextReplacementConfig)TextReplacementConfig.builder().match(pattern).replacement(textComponent$Builder -> {
            String string = textComponent$Builder.content();
            if (!LegacyComponentSerializerImpl.URL_SCHEME_PATTERN.matcher(string).find()) {
                string = "http://" + string;
            }
            try {
                URI uRI = new URI(string);
                return (style == null ? textComponent$Builder : (TextComponent$Builder)textComponent$Builder.style(style)).clickEvent(ClickEvent.openUrl(string));
            }
            catch (URISyntaxException uRISyntaxException) {
                return textComponent$Builder;
            }
        }).build();
        return this;
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder hexColors() {
        this.hexColours = true;
        return this;
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder useUnusualXRepeatedCharacterHexFormat() {
        this.useTerriblyStupidHexFormat = true;
        return this;
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder flattener(@NotNull ComponentFlattener componentFlattener) {
        this.flattener = Objects.requireNonNull(componentFlattener, "flattener");
        return this;
    }

    @Override
    @NotNull
    public LegacyComponentSerializer$Builder formats(@NotNull List<CharacterAndFormat> list) {
        this.formats = CharacterAndFormatSet.of(list);
        return this;
    }

    @Override
    @NotNull
    public LegacyComponentSerializer build() {
        return new LegacyComponentSerializerImpl(this.character, this.hexCharacter, this.urlReplacementConfig, this.hexColours, this.useTerriblyStupidHexFormat, this.flattener, this.formats);
    }
}

