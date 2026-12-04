package nexus.libs.kyori.adventure.text.serializer.json;

public enum JSONOptions$HoverEventValueMode {
   SNAKE_CASE,
   CAMEL_CASE,
   VALUE_FIELD,
   ALL;

   @Deprecated
   public static final JSONOptions$HoverEventValueMode MODERN_ONLY = CAMEL_CASE;
   @Deprecated
   public static final JSONOptions$HoverEventValueMode LEGACY_ONLY = VALUE_FIELD;
   @Deprecated
   public static final JSONOptions$HoverEventValueMode BOTH = ALL;
}
