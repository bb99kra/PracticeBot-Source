/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.CharBuffer;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.StringTagParseException;
import nexus.libs.kyori.adventure.nbt.TagStringIO$1;
import nexus.libs.kyori.adventure.nbt.TagStringIO$Builder;
import nexus.libs.kyori.adventure.nbt.TagStringReader;
import nexus.libs.kyori.adventure.nbt.TagStringWriter;
import org.jetbrains.annotations.NotNull;

public final class TagStringIO {
    private static final TagStringIO INSTANCE = new TagStringIO(new TagStringIO$Builder());
    private final boolean acceptLegacy;
    private final boolean emitLegacy;
    private final boolean acceptHeterogeneousLists;
    private final boolean emitHeterogeneousLists;
    private final String indent;

    @Deprecated
    @NotNull
    public static TagStringIO get() {
        return TagStringIO.tagStringIO();
    }

    @NotNull
    public static TagStringIO tagStringIO() {
        return INSTANCE;
    }

    @NotNull
    public static TagStringIO$Builder builder() {
        return new TagStringIO$Builder();
    }

    private TagStringIO(@NotNull TagStringIO$Builder tagStringIO$Builder) {
        this.acceptLegacy = TagStringIO$Builder.access$000(tagStringIO$Builder);
        this.emitLegacy = TagStringIO$Builder.access$100(tagStringIO$Builder);
        this.acceptHeterogeneousLists = TagStringIO$Builder.access$200(tagStringIO$Builder);
        this.emitHeterogeneousLists = TagStringIO$Builder.access$300(tagStringIO$Builder);
        this.indent = TagStringIO$Builder.access$400(tagStringIO$Builder);
    }

    @NotNull
    public CompoundBinaryTag asCompound(@NotNull String string) {
        Objects.requireNonNull(string, "input");
        try {
            CharBuffer charBuffer = new CharBuffer(string);
            TagStringReader tagStringReader = new TagStringReader(charBuffer);
            tagStringReader.legacy(this.acceptLegacy);
            tagStringReader.heterogeneousLists(this.acceptHeterogeneousLists);
            CompoundBinaryTag compoundBinaryTag = tagStringReader.compound();
            if (charBuffer.skipWhitespace().hasMore()) {
                throw new IOException("Document had trailing content after first CompoundTag");
            }
            return compoundBinaryTag;
        }
        catch (StringTagParseException stringTagParseException) {
            throw new IOException(stringTagParseException);
        }
    }

    @NotNull
    public BinaryTag asTag(@NotNull String string) {
        Objects.requireNonNull(string, "input");
        try {
            CharBuffer charBuffer = new CharBuffer(string);
            TagStringReader tagStringReader = new TagStringReader(charBuffer);
            tagStringReader.legacy(this.acceptLegacy);
            tagStringReader.heterogeneousLists(this.acceptHeterogeneousLists);
            BinaryTag binaryTag = tagStringReader.tag();
            if (charBuffer.skipWhitespace().hasMore()) {
                throw new IOException("Document had trailing content after first Tag");
            }
            return binaryTag;
        }
        catch (StringTagParseException stringTagParseException) {
            throw new IOException(stringTagParseException);
        }
    }

    @NotNull
    public CompoundBinaryTag asCompound(@NotNull String string, @NotNull Appendable appendable) {
        Objects.requireNonNull(string, "input");
        Objects.requireNonNull(appendable, "remainder");
        try {
            CharBuffer charBuffer = new CharBuffer(string);
            TagStringReader tagStringReader = new TagStringReader(charBuffer);
            tagStringReader.legacy(this.acceptLegacy);
            tagStringReader.heterogeneousLists(this.acceptHeterogeneousLists);
            CompoundBinaryTag compoundBinaryTag = tagStringReader.compound();
            appendable.append(charBuffer.takeRest());
            return compoundBinaryTag;
        }
        catch (StringTagParseException stringTagParseException) {
            throw new IOException(stringTagParseException);
        }
    }

    @NotNull
    public BinaryTag asTag(@NotNull String string, @NotNull Appendable appendable) {
        Objects.requireNonNull(string, "input");
        Objects.requireNonNull(appendable, "remainder");
        try {
            CharBuffer charBuffer = new CharBuffer(string);
            TagStringReader tagStringReader = new TagStringReader(charBuffer);
            tagStringReader.legacy(this.acceptLegacy);
            tagStringReader.heterogeneousLists(this.acceptHeterogeneousLists);
            BinaryTag binaryTag = tagStringReader.tag();
            appendable.append(charBuffer.takeRest());
            return binaryTag;
        }
        catch (StringTagParseException stringTagParseException) {
            throw new IOException(stringTagParseException);
        }
    }

    @NotNull
    public String asString(@NotNull CompoundBinaryTag compoundBinaryTag) {
        return this.asString((BinaryTag)compoundBinaryTag);
    }

    @NotNull
    public String asString(@NotNull BinaryTag binaryTag) {
        Objects.requireNonNull(binaryTag, "input");
        StringBuilder stringBuilder = new StringBuilder();
        try (TagStringWriter tagStringWriter = new TagStringWriter(stringBuilder, this.indent);){
            tagStringWriter.legacy(this.emitLegacy);
            tagStringWriter.heterogeneousLists(this.emitHeterogeneousLists);
            tagStringWriter.writeTag(binaryTag);
        }
        return stringBuilder.toString();
    }

    public void toWriter(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Writer writer) {
        this.toWriter((BinaryTag)compoundBinaryTag, writer);
    }

    public void toWriter(@NotNull BinaryTag binaryTag, @NotNull Writer writer) {
        Objects.requireNonNull(binaryTag, "input");
        Objects.requireNonNull(writer, "dest");
        try (TagStringWriter tagStringWriter = new TagStringWriter(writer, this.indent);){
            tagStringWriter.legacy(this.emitLegacy);
            tagStringWriter.heterogeneousLists(this.emitHeterogeneousLists);
            tagStringWriter.writeTag(binaryTag);
        }
    }

    /* synthetic */ TagStringIO(TagStringIO$Builder tagStringIO$Builder, TagStringIO$1 tagStringIO$1) {
        this(tagStringIO$Builder);
    }
}

