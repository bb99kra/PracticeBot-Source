/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageSerializer;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageSerializer$Collector$TagState;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.ClaimConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.QuotingOverride;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MiniMessageSerializer$Collector
implements ClaimConsumer,
TokenEmitter {
    private static final String MARK = "__<'\"\\MARK__";
    private static final char[] TEXT_ESCAPES = new char[]{'\\', '<'};
    private static final char[] TAG_TOKENS = new char[]{'>', ':'};
    private static final char[] SINGLE_QUOTED_ESCAPES = new char[]{'\\', '\''};
    private static final char[] DOUBLE_QUOTED_ESCAPES = new char[]{'\\', '\"'};
    private final SerializableResolver resolver;
    private final boolean strict;
    private final StringBuilder consumer;
    private String[] activeTags = new String[4];
    private int tagLevel = 0;
    private MiniMessageSerializer$Collector$TagState tagState = MiniMessageSerializer$Collector$TagState.TEXT;
    @Nullable
    Emitable componentClaim;
    final Set<String> claimedStyleElements = new HashSet<String>();

    MiniMessageSerializer$Collector(SerializableResolver serializableResolver, boolean bl2, StringBuilder stringBuilder) {
        this.resolver = serializableResolver;
        this.strict = bl2;
        this.consumer = stringBuilder;
    }

    private void pushActiveTag(String string) {
        if (this.tagLevel >= this.activeTags.length) {
            this.activeTags = Arrays.copyOf(this.activeTags, this.activeTags.length * 2);
        }
        this.activeTags[this.tagLevel++] = string;
    }

    private String popTag(boolean bl2) {
        if (this.tagLevel-- <= 0) {
            throw new IllegalStateException("Unbalanced tags, tried to pop below depth");
        }
        String string = this.activeTags[this.tagLevel];
        if (!bl2 && string == MARK) {
            throw new IllegalStateException("Tried to pop past mark, tag stack: " + Arrays.toString(this.activeTags) + " @ " + this.tagLevel);
        }
        return string;
    }

    void mark() {
        this.pushActiveTag(MARK);
    }

    void popToMark() {
        String string;
        if (this.tagLevel == 0) {
            return;
        }
        while ((string = this.popTag(true)) != MARK) {
            this.emitClose(string);
        }
    }

    void popAll() {
        while (this.tagLevel > 0) {
            String string;
            if ((string = this.activeTags[--this.tagLevel]) == MARK) continue;
            this.emitClose(string);
        }
    }

    void completeTag() {
        if (this.tagState.isTag) {
            this.consumer.append('>');
            this.tagState = MiniMessageSerializer$Collector$TagState.TEXT;
        }
    }

    @Override
    @NotNull
    public MiniMessageSerializer$Collector tag(@NotNull String string) {
        this.completeTag();
        this.consumer.append('<');
        this.escapeTagContent(string, QuotingOverride.UNQUOTED);
        this.tagState = MiniMessageSerializer$Collector$TagState.MID;
        this.pushActiveTag(string);
        return this;
    }

    @Override
    @NotNull
    public TokenEmitter selfClosingTag(@NotNull String string) {
        this.completeTag();
        this.consumer.append('<');
        this.escapeTagContent(string, QuotingOverride.UNQUOTED);
        this.tagState = MiniMessageSerializer$Collector$TagState.MID_SELF_CLOSING;
        return this;
    }

    @Override
    @NotNull
    public TokenEmitter argument(@NotNull String string) {
        if (!this.tagState.isTag) {
            throw new IllegalStateException("Not within a tag!");
        }
        this.consumer.append(':');
        this.escapeTagContent(string, null);
        return this;
    }

    @Override
    @NotNull
    public TokenEmitter argument(@NotNull String string, @NotNull QuotingOverride quotingOverride) {
        if (!this.tagState.isTag) {
            throw new IllegalStateException("Not within a tag!");
        }
        this.consumer.append(':');
        this.escapeTagContent(string, Objects.requireNonNull(quotingOverride, "quotingPreference"));
        return this;
    }

    @Override
    @NotNull
    public TokenEmitter argument(@NotNull Component component) {
        String string = MiniMessageSerializer.serialize(component, this.resolver, this.strict);
        return this.argument(string, QuotingOverride.QUOTED);
    }

    @Override
    @NotNull
    public MiniMessageSerializer$Collector text(@NotNull String string) {
        this.completeTag();
        MiniMessageSerializer$Collector.appendEscaping(this.consumer, string, TEXT_ESCAPES, true);
        return this;
    }

    private void escapeTagContent(String string, @Nullable QuotingOverride quotingOverride) {
        boolean bl2 = quotingOverride == QuotingOverride.QUOTED;
        boolean bl3 = false;
        boolean bl4 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 == '>' || c2 == ':' || c2 == ' ') {
                bl2 = true;
                if (!bl3 || !bl4) continue;
                break;
            }
            if (c2 == '\'') {
                bl3 = true;
                break;
            }
            if (c2 != '\"') continue;
            bl4 = true;
            if (bl2 && bl3) break;
        }
        if (bl3) {
            this.consumer.append('\"');
            MiniMessageSerializer$Collector.appendEscaping(this.consumer, string, DOUBLE_QUOTED_ESCAPES, true);
            this.consumer.append('\"');
        } else if (bl4 || bl2) {
            this.consumer.append('\'');
            MiniMessageSerializer$Collector.appendEscaping(this.consumer, string, SINGLE_QUOTED_ESCAPES, true);
            this.consumer.append('\'');
        } else {
            MiniMessageSerializer$Collector.appendEscaping(this.consumer, string, TAG_TOKENS, false);
        }
    }

    static void appendEscaping(StringBuilder stringBuilder, String string, char[] cArray, boolean bl2) {
        int n2 = 0;
        boolean bl3 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            boolean bl4 = false;
            for (char c3 : cArray) {
                if (c2 != c3) continue;
                if (!bl2) {
                    throw new IllegalArgumentException("Invalid escapable character '" + c2 + "' found at index " + i2 + " in string '" + string + "'");
                }
                bl4 = true;
                break;
            }
            if (bl4) {
                if (bl3) {
                    stringBuilder.append(string, n2, i2);
                }
                n2 = i2 + 1;
                stringBuilder.append('\\').append(c2);
                continue;
            }
            bl3 = true;
        }
        if (n2 < string.length() && bl3) {
            stringBuilder.append(string, n2, string.length());
        }
    }

    @Override
    @NotNull
    public MiniMessageSerializer$Collector pop() {
        this.emitClose(this.popTag(false));
        return this;
    }

    private void emitClose(@NotNull String string) {
        if (this.tagState.isTag) {
            if (this.tagState == MiniMessageSerializer$Collector$TagState.MID) {
                this.consumer.append('/');
            }
            this.consumer.append('>');
            this.tagState = MiniMessageSerializer$Collector$TagState.TEXT;
        } else {
            this.consumer.append('<').append('/');
            this.escapeTagContent(string, QuotingOverride.UNQUOTED);
            this.consumer.append('>');
        }
    }

    @Override
    public void style(@NotNull String string, @NotNull Emitable emitable) {
        if (this.claimedStyleElements.add(Objects.requireNonNull(string, "claimKey"))) {
            emitable.emit(this);
        }
    }

    @Override
    public boolean component(@NotNull Emitable emitable) {
        if (this.componentClaim != null) {
            return false;
        }
        this.componentClaim = Objects.requireNonNull(emitable, "componentClaim");
        return true;
    }

    @Override
    public boolean componentClaimed() {
        return this.componentClaim != null;
    }

    @Override
    public boolean styleClaimed(@NotNull String string) {
        return this.claimedStyleElements.contains(string);
    }

    @Nullable
    Component flushClaims(Component component) {
        Component component2 = null;
        if (this.componentClaim != null) {
            this.componentClaim.emit(this);
            component2 = this.componentClaim.substitute();
            this.componentClaim = null;
        } else if (component instanceof TextComponent) {
            this.text(((TextComponent)component).content());
        } else {
            throw new IllegalStateException("Unclaimed component " + component);
        }
        this.claimedStyleElements.clear();
        return component2;
    }
}

