/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.Collections;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTagImpl;

final class ListBinaryTag0 {
    private static final String WRAPPER_KEY = "";

    private ListBinaryTag0() {
    }

    static BinaryTag unbox(CompoundBinaryTag compoundBinaryTag) {
        BinaryTag binaryTag;
        if (compoundBinaryTag.size() == 1 && (binaryTag = compoundBinaryTag.get(WRAPPER_KEY)) != null) {
            return binaryTag;
        }
        return compoundBinaryTag;
    }

    static CompoundBinaryTag box(BinaryTag binaryTag) {
        if (ListBinaryTag0.needsBox(binaryTag)) {
            return new CompoundBinaryTagImpl(Collections.singletonMap(WRAPPER_KEY, binaryTag));
        }
        return (CompoundBinaryTag)binaryTag;
    }

    private static boolean needsBox(BinaryTag binaryTag) {
        if (!(binaryTag instanceof CompoundBinaryTag)) {
            return true;
        }
        CompoundBinaryTag compoundBinaryTag = (CompoundBinaryTag)binaryTag;
        return compoundBinaryTag.size() == 1 && compoundBinaryTag.get(WRAPPER_KEY) != null;
    }
}

