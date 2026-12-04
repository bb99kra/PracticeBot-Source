/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text;

import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate$Type;

final class BlockNBTComponentImpl$Tokens {
    static final Pattern LOCAL_PATTERN = Pattern.compile("^\\^(-?\\d+(\\.\\d+)?) \\^(-?\\d+(\\.\\d+)?) \\^(-?\\d+(\\.\\d+)?)$");
    static final Pattern WORLD_PATTERN = Pattern.compile("^(~?)(-?\\d+) (~?)(-?\\d+) (~?)(-?\\d+)$");
    static final String LOCAL_SYMBOL = "^";
    static final String RELATIVE_SYMBOL = "~";
    static final String ABSOLUTE_SYMBOL = "";

    private BlockNBTComponentImpl$Tokens() {
    }

    static BlockNBTComponent$WorldPos$Coordinate deserializeCoordinate(String string, String string2) {
        int n2 = Integer.parseInt(string2);
        if (string.equals(ABSOLUTE_SYMBOL)) {
            return BlockNBTComponent$WorldPos$Coordinate.absolute(n2);
        }
        if (string.equals(RELATIVE_SYMBOL)) {
            return BlockNBTComponent$WorldPos$Coordinate.relative(n2);
        }
        throw new AssertionError();
    }

    static String serializeLocal(double d2) {
        return LOCAL_SYMBOL + d2;
    }

    static String serializeCoordinate(BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate) {
        return (blockNBTComponent$WorldPos$Coordinate.type() == BlockNBTComponent$WorldPos$Coordinate$Type.RELATIVE ? RELATIVE_SYMBOL : ABSOLUTE_SYMBOL) + blockNBTComponent$WorldPos$Coordinate.value();
    }
}

