package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

@Unmodifiable
final class DecorationMap extends AbstractMap<TextDecoration, TextDecoration$State> implements Examinable {
   static final TextDecoration[] DECORATIONS = TextDecoration.values();
   private static final TextDecoration$State[] STATES = TextDecoration$State.values();
   private static final int MAP_SIZE = DECORATIONS.length;
   private static final TextDecoration$State[] EMPTY_STATE_ARRAY = new TextDecoration$State[0];
   static final DecorationMap EMPTY = new DecorationMap(0);
   private static final DecorationMap$KeySet KEY_SET = new DecorationMap$KeySet();
   private final int bitSet;
   private volatile DecorationMap$EntrySet entrySet = null;
   private volatile DecorationMap$Values values = null;

   static DecorationMap fromMap(Map<TextDecoration, TextDecoration$State> var0) {
      if (var0 instanceof DecorationMap) {
         return (DecorationMap)var0;
      } else {
         int var1 = 0;

         for (TextDecoration var5 : DECORATIONS) {
            var1 |= var0.getOrDefault(var5, TextDecoration$State.NOT_SET).ordinal() * offset(var5);
         }

         return withBitSet(var1);
      }
   }

   static DecorationMap merge(Map<TextDecoration, TextDecoration$State> var0, Map<TextDecoration, TextDecoration$State> var1) {
      int var2 = 0;

      for (TextDecoration var6 : DECORATIONS) {
         var2 |= var0.getOrDefault(var6, var1.getOrDefault(var6, TextDecoration$State.NOT_SET)).ordinal() * offset(var6);
      }

      return withBitSet(var2);
   }

   private static DecorationMap withBitSet(int var0) {
      return var0 == 0 ? EMPTY : new DecorationMap(var0);
   }

   private static int offset(TextDecoration var0) {
      return 1 << var0.ordinal() * 2;
   }

   private DecorationMap(int var1) {
      this.bitSet = var1;
   }

   @NotNull
   public DecorationMap with(@NotNull TextDecoration var1, TextDecoration$State var2) {
      Objects.requireNonNull(var2, "state");
      Objects.requireNonNull(var1, "decoration");
      int var3 = offset(var1);
      return withBitSet(this.bitSet & ~(3 * var3) | var2.ordinal() * var3);
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Arrays.stream(DECORATIONS).map(var1 -> ExaminableProperty.of(var1.toString(), this.get(var1)));
   }

   public TextDecoration$State get(Object var1) {
      return var1 instanceof TextDecoration ? STATES[this.bitSet >> ((TextDecoration)var1).ordinal() * 2 & 3] : null;
   }

   @Override
   public boolean containsKey(Object var1) {
      return var1 instanceof TextDecoration;
   }

   @Override
   public int size() {
      return MAP_SIZE;
   }

   @Override
   public boolean isEmpty() {
      return false;
   }

   @NotNull
   @Override
   public Set<Entry<TextDecoration, TextDecoration$State>> entrySet() {
      if (this.entrySet == null) {
         synchronized (this) {
            if (this.entrySet == null) {
               this.entrySet = new DecorationMap$EntrySet(this);
            }
         }
      }

      return this.entrySet;
   }

   @NotNull
   @Override
   public Set<TextDecoration> keySet() {
      return KEY_SET;
   }

   @NotNull
   @Override
   public Collection<TextDecoration$State> values() {
      if (this.values == null) {
         synchronized (this) {
            if (this.values == null) {
               this.values = new DecorationMap$Values(this);
            }
         }
      }

      return this.values;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else {
         return var1 != null && var1.getClass() == DecorationMap.class ? this.bitSet == ((DecorationMap)var1).bitSet : false;
      }
   }

   @Override
   public int hashCode() {
      return this.bitSet;
   }
}
