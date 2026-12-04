/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.chat;

import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;

final class SignedMessageImpl$SignatureImpl
implements SignedMessage$Signature {
    final byte[] signature;

    SignedMessageImpl$SignatureImpl(byte[] byArray) {
        this.signature = byArray;
    }

    @Override
    public byte[] bytes() {
        return this.signature;
    }
}

