/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.regex.Matcher;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$LocalPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$Tokens;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent$Pos
extends Examinable {
    @NotNull
    public static BlockNBTComponent$Pos fromString(@NotNull String string) {
        Matcher matcher = BlockNBTComponentImpl$Tokens.LOCAL_PATTERN.matcher(string);
        if (matcher.matches()) {
            return BlockNBTComponent$LocalPos.localPos(Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(3)), Double.parseDouble(matcher.group(5)));
        }
        Matcher matcher2 = BlockNBTComponentImpl$Tokens.WORLD_PATTERN.matcher(string);
        if (matcher2.matches()) {
            return BlockNBTComponent$WorldPos.worldPos(BlockNBTComponentImpl$Tokens.deserializeCoordinate(matcher2.group(1), matcher2.group(2)), BlockNBTComponentImpl$Tokens.deserializeCoordinate(matcher2.group(3), matcher2.group(4)), BlockNBTComponentImpl$Tokens.deserializeCoordinate(matcher2.group(5), matcher2.group(6)));
        }
        throw new IllegalArgumentException("Cannot convert position specification '" + string + "' into a position");
    }

    @NotNull
    public String asString();
}

