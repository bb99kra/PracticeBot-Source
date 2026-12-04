/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.minimessage.tag;

import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.examination.Examinable;

abstract class AbstractTag
implements Tag,
Examinable {
    AbstractTag() {
    }

    public final String toString() {
        return Internals.toString(this);
    }
}

