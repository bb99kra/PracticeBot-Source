/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.minimessage;

enum MiniMessageSerializer$Collector$TagState {
    TEXT(false),
    MID(true),
    MID_SELF_CLOSING(true);

    final boolean isTag;

    private MiniMessageSerializer$Collector$TagState(boolean bl2) {
        this.isTag = bl2;
    }
}

