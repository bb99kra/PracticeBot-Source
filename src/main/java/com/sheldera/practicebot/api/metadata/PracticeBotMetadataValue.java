/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.metadata;

import com.sheldera.practicebot.api.metadata.PracticeBotMetadataType;

public record PracticeBotMetadataValue(PracticeBotMetadataType type, Object value) {
    public PracticeBotMetadataValue {
        if (practiceBotMetadataType == null) {
            throw new IllegalArgumentException("Metadata type cannot be null.");
        }
        object = practiceBotMetadataType.normalize(object);
    }
}

