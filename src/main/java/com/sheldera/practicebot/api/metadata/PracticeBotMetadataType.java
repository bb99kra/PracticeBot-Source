/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.metadata;

import java.util.UUID;

public enum PracticeBotMetadataType {
    STRING(String.class),
    BOOLEAN(Boolean.class),
    INTEGER(Integer.class),
    LONG(Long.class),
    DOUBLE(Double.class),
    UUID(UUID.class);

    private final Class<?> valueClass;

    private PracticeBotMetadataType(Class<?> clazz) {
        this.valueClass = clazz;
    }

    public Object normalize(Object object) {
        if (object == null) {
            throw new IllegalArgumentException("Metadata value cannot be null.");
        }
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> String.valueOf(object);
            case 1 -> PracticeBotMetadataType.requireType(object, Boolean.class);
            case 2 -> PracticeBotMetadataType.requireType(object, Integer.class);
            case 3 -> PracticeBotMetadataType.requireType(object, Long.class);
            case 4 -> PracticeBotMetadataType.requireType(object, Double.class);
            case 5 -> PracticeBotMetadataType.requireType(object, UUID.class);
        };
    }

    public boolean supports(Object object) {
        return object != null && (this == STRING || this.valueClass.isInstance(object));
    }

    private static <T> T requireType(Object object, Class<T> clazz) {
        if (!clazz.isInstance(object)) {
            throw new IllegalArgumentException("Expected metadata value of type " + clazz.getSimpleName() + ".");
        }
        return clazz.cast(object);
    }
}

