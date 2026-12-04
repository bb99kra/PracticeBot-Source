/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.ByteArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.ByteBinaryTag;
import nexus.libs.kyori.adventure.nbt.CharBuffer;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.DoubleBinaryTag;
import nexus.libs.kyori.adventure.nbt.FloatBinaryTag;
import nexus.libs.kyori.adventure.nbt.IntArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.IntBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.LongArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.LongBinaryTag;
import nexus.libs.kyori.adventure.nbt.NumberBinaryTag;
import nexus.libs.kyori.adventure.nbt.ShortBinaryTag;
import nexus.libs.kyori.adventure.nbt.StringBinaryTag;
import nexus.libs.kyori.adventure.nbt.Tokens;
import org.jetbrains.annotations.Nullable;

final class TagStringReader {
    private static final int MAX_DEPTH = 512;
    private static final int HEX_RADIX = 16;
    private static final int BINARY_RADIX = 2;
    private static final int DECIMAL_RADIX = 10;
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final long[] EMPTY_LONG_ARRAY = new long[0];
    private final CharBuffer buffer;
    private boolean acceptLegacy;
    private boolean acceptHeterogeneousLists;
    private int depth;

    TagStringReader(CharBuffer charBuffer) {
        this.buffer = charBuffer;
    }

    public CompoundBinaryTag compound() {
        this.buffer.expect('{');
        if (this.buffer.takeIf('}')) {
            return CompoundBinaryTag.empty();
        }
        CompoundBinaryTag$Builder compoundBinaryTag$Builder = CompoundBinaryTag.builder();
        while (this.buffer.hasMore()) {
            compoundBinaryTag$Builder.put(this.key(), this.tag());
            if (!this.separatorOrCompleteWith('}')) continue;
            return compoundBinaryTag$Builder.build();
        }
        throw this.buffer.makeError("Unterminated compound tag!");
    }

    public ListBinaryTag list() {
        boolean bl2;
        ListBinaryTag$Builder<BinaryTag> listBinaryTag$Builder = this.acceptHeterogeneousLists ? ListBinaryTag.heterogeneousListBinaryTag() : ListBinaryTag.builder();
        this.buffer.expect('[');
        boolean bl3 = bl2 = this.acceptLegacy && this.buffer.peek() == '0' && this.buffer.peek(1) == ':';
        if (!bl2 && this.buffer.takeIf(']')) {
            return ListBinaryTag.empty();
        }
        while (this.buffer.hasMore()) {
            if (bl2) {
                this.buffer.takeUntil(':');
            }
            BinaryTag binaryTag = this.tag();
            listBinaryTag$Builder.add(binaryTag);
            if (!this.separatorOrCompleteWith(']')) continue;
            return listBinaryTag$Builder.build();
        }
        throw this.buffer.makeError("Reached end of file without end of list tag!");
    }

    public BinaryTag array(char c2) {
        this.buffer.expect('[').expect(c2).expect(';');
        c2 = Character.toLowerCase(c2);
        if (c2 == 'b') {
            return ByteArrayBinaryTag.byteArrayBinaryTag(this.byteArray());
        }
        if (c2 == 'i') {
            return IntArrayBinaryTag.intArrayBinaryTag(this.intArray());
        }
        if (c2 == 'l') {
            return LongArrayBinaryTag.longArrayBinaryTag(this.longArray());
        }
        throw this.buffer.makeError("Type " + c2 + " is not a valid element type in an array!");
    }

    private byte[] byteArray() {
        if (this.buffer.takeIf(']')) {
            return EMPTY_BYTE_ARRAY;
        }
        ArrayList<Byte> arrayList = new ArrayList<Byte>();
        while (this.buffer.hasMore()) {
            CharSequence charSequence = this.buffer.skipWhitespace().takeUntil('b');
            try {
                arrayList.add(Byte.valueOf(charSequence.toString()));
            }
            catch (NumberFormatException numberFormatException) {
                throw this.buffer.makeError("All elements of a byte array must be bytes!");
            }
            if (!this.separatorOrCompleteWith(']')) continue;
            byte[] byArray = new byte[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                byArray[i2] = (Byte)arrayList.get(i2);
            }
            return byArray;
        }
        throw this.buffer.makeError("Reached end of document without array close");
    }

    private int[] intArray() {
        if (this.buffer.takeIf(']')) {
            return EMPTY_INT_ARRAY;
        }
        IntStream.Builder builder = IntStream.builder();
        while (this.buffer.hasMore()) {
            BinaryTag binaryTag = this.tag();
            if (!(binaryTag instanceof IntBinaryTag)) {
                throw this.buffer.makeError("All elements of an int array must be ints!");
            }
            builder.add(((IntBinaryTag)binaryTag).intValue());
            if (!this.separatorOrCompleteWith(']')) continue;
            return builder.build().toArray();
        }
        throw this.buffer.makeError("Reached end of document without array close");
    }

    private long[] longArray() {
        if (this.buffer.takeIf(']')) {
            return EMPTY_LONG_ARRAY;
        }
        LongStream.Builder builder = LongStream.builder();
        while (this.buffer.hasMore()) {
            CharSequence charSequence = this.buffer.skipWhitespace().takeUntil('l');
            try {
                builder.add(Long.parseLong(charSequence.toString()));
            }
            catch (NumberFormatException numberFormatException) {
                throw this.buffer.makeError("All elements of a long array must be longs!");
            }
            if (!this.separatorOrCompleteWith(']')) continue;
            return builder.build().toArray();
        }
        throw this.buffer.makeError("Reached end of document without array close");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String key() {
        this.buffer.skipWhitespace();
        char c2 = this.buffer.peek();
        try {
            if (c2 == '\'' || c2 == '\"') {
                String string = TagStringReader.unescape(this.buffer.takeUntil(this.buffer.take()).toString());
                return string;
            }
            StringBuilder stringBuilder = new StringBuilder();
            while (this.buffer.hasMore()) {
                char c3 = this.buffer.peek();
                if (!Tokens.id(c3)) {
                    if (!this.acceptLegacy) break;
                    if (c3 == '\\') {
                        this.buffer.take();
                        continue;
                    }
                    if (c3 == ':') break;
                    stringBuilder.append(this.buffer.take());
                    continue;
                }
                stringBuilder.append(this.buffer.take());
            }
            String string = stringBuilder.toString();
            return string;
        }
        finally {
            this.buffer.expect(':');
        }
    }

    public BinaryTag tag() {
        if (this.depth++ > 512) {
            throw this.buffer.makeError("Exceeded maximum allowed depth of 512 when reading tag");
        }
        try {
            char c2 = this.buffer.skipWhitespace().peek();
            switch (c2) {
                case '{': {
                    CompoundBinaryTag compoundBinaryTag = this.compound();
                    return compoundBinaryTag;
                }
                case '[': {
                    if (this.buffer.hasMore(2) && this.buffer.peek(2) == ';') {
                        BinaryTag binaryTag = this.array(this.buffer.peek(1));
                        return binaryTag;
                    }
                    ListBinaryTag listBinaryTag = this.list();
                    return listBinaryTag;
                }
                case '\"': 
                case '\'': {
                    this.buffer.advance();
                    StringBinaryTag stringBinaryTag = StringBinaryTag.stringBinaryTag(TagStringReader.unescape(this.buffer.takeUntil(c2).toString()));
                    return stringBinaryTag;
                }
            }
            BinaryTag binaryTag = this.scalar();
            return binaryTag;
        }
        finally {
            --this.depth;
        }
    }

    private BinaryTag scalar() {
        String string;
        block19: {
            char c2;
            boolean bl2;
            StringBuilder stringBuilder = new StringBuilder();
            while (this.buffer.hasMore()) {
                char c3 = this.buffer.peek();
                if (c3 == '\\') {
                    this.buffer.advance();
                    c3 = this.buffer.take();
                } else {
                    if (!Tokens.id(c3)) break;
                    this.buffer.advance();
                }
                stringBuilder.append(c3);
            }
            if (stringBuilder.length() == 0) {
                throw this.buffer.makeError("Expected a value but got nothing");
            }
            string = stringBuilder.toString();
            int n2 = this.extractRadix(stringBuilder, string);
            if (stringBuilder.length() == 0) {
                throw this.buffer.makeError("Input is a radix, not a number");
            }
            char c4 = stringBuilder.charAt(stringBuilder.length() - 1);
            boolean bl3 = false;
            boolean bl4 = bl2 = n2 != 16;
            if (stringBuilder.length() > 2 && ((c2 = stringBuilder.charAt(stringBuilder.length() - 2)) == 's' || c2 == 'u')) {
                bl3 = true;
                bl2 = c2 == 's';
                stringBuilder.deleteCharAt(stringBuilder.length() - 2);
            }
            c2 = '\u0000';
            char c5 = 'i';
            if (Tokens.numericType(c4) && (bl3 || n2 != 16)) {
                c2 = '\u0001';
                c5 = Character.toLowerCase(c4);
                stringBuilder.deleteCharAt(stringBuilder.length() - 1);
            }
            if (!(bl2 || c5 != 'f' && c5 != 'd')) {
                throw this.buffer.makeError("Cannot create unsigned floating point numbers");
            }
            String string2 = stringBuilder.toString().replace("_", "");
            if (c2 != '\u0000') {
                try {
                    NumberBinaryTag numberBinaryTag = this.parseNumberTag(string2, c5, n2, bl2);
                    if (numberBinaryTag != null) {
                        return numberBinaryTag;
                    }
                }
                catch (NumberFormatException numberFormatException) {}
            } else {
                try {
                    return IntBinaryTag.intBinaryTag(this.parseInt(string2, n2, bl2));
                }
                catch (NumberFormatException numberFormatException) {
                    if (string2.indexOf(46) == -1) break block19;
                    try {
                        return DoubleBinaryTag.doubleBinaryTag(Double.parseDouble(string2));
                    }
                    catch (NumberFormatException numberFormatException2) {
                        // empty catch block
                    }
                }
            }
        }
        if (string.equalsIgnoreCase("true")) {
            return ByteBinaryTag.ONE;
        }
        if (string.equalsIgnoreCase("false")) {
            return ByteBinaryTag.ZERO;
        }
        return StringBinaryTag.stringBinaryTag(string);
    }

    private int extractRadix(StringBuilder stringBuilder, String string) {
        int n2 = 0;
        char c2 = stringBuilder.charAt(0);
        if (c2 == '+' || c2 == '-') {
            n2 = 1;
        }
        int n3 = 2 + n2;
        int n4 = string.length() > n3 && (string.startsWith("0b", n2) || string.startsWith("0B", n2)) ? 2 : (string.startsWith("0x", n2) || string.startsWith("0X", n2) ? 16 : 10);
        if (n4 != 10) {
            stringBuilder.delete(n2, n3);
        }
        return n4;
    }

    @Nullable
    private NumberBinaryTag parseNumberTag(String string, char c2, int n2, boolean bl2) {
        switch (c2) {
            case 'b': {
                return ByteBinaryTag.byteBinaryTag(this.parseByte(string, n2, bl2));
            }
            case 's': {
                return ShortBinaryTag.shortBinaryTag(this.parseShort(string, n2, bl2));
            }
            case 'i': {
                return IntBinaryTag.intBinaryTag(this.parseInt(string, n2, bl2));
            }
            case 'l': {
                return LongBinaryTag.longBinaryTag(this.parseLong(string, n2, bl2));
            }
            case 'f': {
                float f2 = Float.parseFloat(string);
                if (!Float.isFinite(f2)) break;
                return FloatBinaryTag.floatBinaryTag(f2);
            }
            case 'd': {
                double d2 = Double.parseDouble(string);
                if (!Double.isFinite(d2)) break;
                return DoubleBinaryTag.doubleBinaryTag(d2);
            }
        }
        return null;
    }

    private byte parseByte(String string, int n2, boolean bl2) {
        if (bl2) {
            return Byte.parseByte(string, n2);
        }
        int n3 = Integer.parseInt(string, n2);
        if (n3 >> 8 == 0) {
            return (byte)n3;
        }
        throw new NumberFormatException();
    }

    private short parseShort(String string, int n2, boolean bl2) {
        if (bl2) {
            return Short.parseShort(string, n2);
        }
        int n3 = Integer.parseInt(string, n2);
        if (n3 >> 16 == 0) {
            return (short)n3;
        }
        throw new NumberFormatException();
    }

    private int parseInt(String string, int n2, boolean bl2) {
        return bl2 ? Integer.parseInt(string, n2) : Integer.parseUnsignedInt(string, n2);
    }

    private long parseLong(String string, int n2, boolean bl2) {
        return bl2 ? Long.parseLong(string, n2) : Long.parseUnsignedLong(string, n2);
    }

    private boolean separatorOrCompleteWith(char c2) {
        if (this.buffer.takeIf(c2)) {
            return true;
        }
        this.buffer.expect(',');
        return this.buffer.takeIf(c2);
    }

    private static String unescape(String string) {
        int n2 = string.indexOf(92);
        if (n2 == -1) {
            return string;
        }
        int n3 = 0;
        StringBuilder stringBuilder = new StringBuilder(string.length());
        do {
            stringBuilder.append(string, n3, n2);
        } while ((n2 = string.indexOf(92, (n3 = n2 + 1) + 1)) != -1);
        stringBuilder.append(string.substring(n3));
        return stringBuilder.toString();
    }

    public void legacy(boolean bl2) {
        this.acceptLegacy = bl2;
    }

    public void heterogeneousLists(boolean bl2) {
        this.acceptHeterogeneousLists = bl2;
    }
}

