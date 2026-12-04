package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "\"ListBinaryTag[type=\" + this.type.toString() + \"]\"",
   childrenArray = "this.tags.toArray()",
   hasChildren = "!this.tags.isEmpty()"
)
final class ListBinaryTagImpl extends AbstractBinaryTag implements ListBinaryTag {
   static final ListBinaryTag EMPTY = new ListBinaryTagImpl(BinaryTagTypes.END, false, Collections.emptyList());
   private final List<BinaryTag> tags;
   private final boolean permitsHeterogeneity;
   private final BinaryTagType<? extends BinaryTag> elementType;
   private final int hashCode;

   ListBinaryTagImpl(BinaryTagType<? extends BinaryTag> var1, boolean var2, List<BinaryTag> var3) {
      this.tags = Collections.unmodifiableList(var3);
      this.permitsHeterogeneity = var2;
      this.elementType = var1;
      this.hashCode = var3.hashCode();
   }

   @NotNull
   @Override
   public BinaryTagType<? extends BinaryTag> elementType() {
      return this.elementType;
   }

   @Override
   public int size() {
      return this.tags.size();
   }

   @Override
   public boolean isEmpty() {
      return this.tags.isEmpty();
   }

   @NotNull
   @Override
   public BinaryTag get(int var1) {
      return this.tags.get(var1);
   }

   @NotNull
   @Override
   public ListBinaryTag set(int var1, @NotNull BinaryTag var2, @Nullable Consumer<? super BinaryTag> var3) {
      BinaryTagType var4 = validateTagType(var2, this.elementType, this.permitsHeterogeneity);
      return this.edit(var3x -> {
         BinaryTag var4x = var3x.set(var1, var2);
         if (var3 != null) {
            var3.accept(var4x);
         }
      }, var4);
   }

   @NotNull
   @Override
   public ListBinaryTag remove(int var1, @Nullable Consumer<? super BinaryTag> var2) {
      return this.edit(var2x -> {
         BinaryTag var3 = var2x.remove(var1);
         if (var2 != null) {
            var2.accept(var3);
         }
      }, null);
   }

   @NotNull
   public ListBinaryTag add(BinaryTag var1) {
      BinaryTagType var2 = validateTagType(var1, this.elementType, this.permitsHeterogeneity);
      return this.edit(var1x -> var1x.add(var1), var2);
   }

   @NotNull
   public ListBinaryTag add(Iterable<? extends BinaryTag> var1) {
      if (var1 instanceof Collection && ((Collection)var1).isEmpty()) {
         return this;
      } else {
         BinaryTagType var2 = validateTagType(var1, this.permitsHeterogeneity);
         return this.edit(var1x -> {
            for (BinaryTag var3 : var1) {
               var1x.add(var3);
            }
         }, var2);
      }
   }

   static void noAddEnd(BinaryTag var0) {
      if (var0.type() == BinaryTagTypes.END) {
         throw new IllegalArgumentException(String.format("Cannot add a %s to a %s", BinaryTagTypes.END, BinaryTagTypes.LIST));
      }
   }

   static BinaryTagType<?> validateTagType(Iterable<? extends BinaryTag> var0, boolean var1) {
      BinaryTagType var2 = null;

      for (BinaryTag var4 : var0) {
         if (var2 == null) {
            noAddEnd(var4);
            var2 = var4.type();
         } else {
            validateTagType(var4, var2, var1);
            if (var2 != var4.type()) {
               var2 = BinaryTagTypes.LIST_WILDCARD;
            }
         }
      }

      return var2;
   }

   static BinaryTagType<?> validateTagType(BinaryTag var0, BinaryTagType<? extends BinaryTag> var1, boolean var2) {
      noAddEnd(var0);
      if (var1 == BinaryTagTypes.END) {
         return var0.type();
      } else if (var0.type() != var1 && !var2) {
         throw new IllegalArgumentException(String.format("Trying to add tag of type %s to list of %s", var0.type(), var1));
      } else {
         return var0.type() != var1 ? BinaryTagTypes.LIST_WILDCARD : var1;
      }
   }

   private ListBinaryTag edit(Consumer<List<BinaryTag>> var1, @Nullable BinaryTagType<? extends BinaryTag> var2) {
      ArrayList var3 = new ArrayList<>(this.tags);
      var1.accept(var3);
      BinaryTagType var4 = this.elementType;
      if (var2 != null) {
         var4 = var2;
      }

      return new ListBinaryTagImpl(var4, this.permitsHeterogeneity, new ArrayList<>(var3));
   }

   @NotNull
   @Override
   public Stream<BinaryTag> stream() {
      return this.tags.stream();
   }

   @NotNull
   @Override
   public ListBinaryTag unwrapHeterogeneity() {
      if (this.permitsHeterogeneity) {
         return this;
      } else if (this.elementType != BinaryTagTypes.COMPOUND) {
         return new ListBinaryTagImpl(this.elementType, true, this.tags);
      } else {
         ArrayList var1 = null;
         ListIterator var3 = this.tags.listIterator();

         while (var3.hasNext()) {
            BinaryTag var2 = (BinaryTag)var3.next();
            BinaryTag var4 = ListBinaryTag0.unbox((CompoundBinaryTag)var2);
            if (var4 != var2 && var1 == null) {
               var1 = new ArrayList(this.tags.size());
               int var5 = var3.nextIndex() - 1;

               for (int var6 = 0; var6 < var5; var6++) {
                  var1.add(this.tags.get(var6));
               }
            }

            if (var1 != null) {
               var1.add(var4);
            }
         }

         return new ListBinaryTagImpl(
            var1 == null ? BinaryTagTypes.COMPOUND : BinaryTagTypes.LIST_WILDCARD, true, (List<BinaryTag>)(var1 == null ? this.tags : var1)
         );
      }
   }

   @NotNull
   @Override
   public ListBinaryTag wrapHeterogeneity() {
      if (this.elementType != BinaryTagTypes.LIST_WILDCARD) {
         return this;
      } else {
         ArrayList var1 = new ArrayList(this.tags.size());

         for (BinaryTag var3 : this.tags) {
            var1.add(ListBinaryTag0.box(var3));
         }

         return new ListBinaryTagImpl(BinaryTagTypes.COMPOUND, false, var1);
      }
   }

   @NotNull
   @Override
   public Iterator<BinaryTag> iterator() {
      Iterator var1 = this.tags.iterator();
      return new ListBinaryTagImpl$1(this, var1);
   }

   @Override
   public void forEach(Consumer<? super BinaryTag> var1) {
      this.tags.forEach(var1);
   }

   @Override
   public Spliterator<BinaryTag> spliterator() {
      return Spliterators.spliterator(this.tags, 1040);
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 instanceof ListBinaryTagImpl && this.tags.equals(((ListBinaryTagImpl)var1).tags);
   }

   @Override
   public int hashCode() {
      return this.hashCode;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("tags", this.tags), ExaminableProperty.of("type", this.elementType));
   }
}
