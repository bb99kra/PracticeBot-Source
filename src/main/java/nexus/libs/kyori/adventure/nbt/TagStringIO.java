package nexus.libs.kyori.adventure.nbt;

import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public final class TagStringIO {
   private static final TagStringIO INSTANCE = new TagStringIO(new TagStringIO$Builder());
   private final boolean acceptLegacy;
   private final boolean emitLegacy;
   private final boolean acceptHeterogeneousLists;
   private final boolean emitHeterogeneousLists;
   private final String indent;

   @Deprecated
   @NotNull
   public static TagStringIO get() {
      return tagStringIO();
   }

   @NotNull
   public static TagStringIO tagStringIO() {
      return INSTANCE;
   }

   @NotNull
   public static TagStringIO$Builder builder() {
      return new TagStringIO$Builder();
   }

   private TagStringIO(@NotNull TagStringIO$Builder var1) {
      this.acceptLegacy = TagStringIO$Builder.access$000(var1);
      this.emitLegacy = TagStringIO$Builder.access$100(var1);
      this.acceptHeterogeneousLists = TagStringIO$Builder.access$200(var1);
      this.emitHeterogeneousLists = TagStringIO$Builder.access$300(var1);
      this.indent = TagStringIO$Builder.access$400(var1);
   }

   @NotNull
   public CompoundBinaryTag asCompound(@NotNull String var1) {
      Objects.requireNonNull(var1, "input");

      try {
         CharBuffer var2 = new CharBuffer(var1);
         TagStringReader var3 = new TagStringReader(var2);
         var3.legacy(this.acceptLegacy);
         var3.heterogeneousLists(this.acceptHeterogeneousLists);
         CompoundBinaryTag var4 = var3.compound();
         if (var2.skipWhitespace().hasMore()) {
            throw new IOException("Document had trailing content after first CompoundTag");
         } else {
            return var4;
         }
      } catch (StringTagParseException var5) {
         throw new IOException(var5);
      }
   }

   @NotNull
   public BinaryTag asTag(@NotNull String var1) {
      Objects.requireNonNull(var1, "input");

      try {
         CharBuffer var2 = new CharBuffer(var1);
         TagStringReader var3 = new TagStringReader(var2);
         var3.legacy(this.acceptLegacy);
         var3.heterogeneousLists(this.acceptHeterogeneousLists);
         BinaryTag var4 = var3.tag();
         if (var2.skipWhitespace().hasMore()) {
            throw new IOException("Document had trailing content after first Tag");
         } else {
            return var4;
         }
      } catch (StringTagParseException var5) {
         throw new IOException(var5);
      }
   }

   @NotNull
   public CompoundBinaryTag asCompound(@NotNull String var1, @NotNull Appendable var2) {
      Objects.requireNonNull(var1, "input");
      Objects.requireNonNull(var2, "remainder");

      try {
         CharBuffer var3 = new CharBuffer(var1);
         TagStringReader var4 = new TagStringReader(var3);
         var4.legacy(this.acceptLegacy);
         var4.heterogeneousLists(this.acceptHeterogeneousLists);
         CompoundBinaryTag var5 = var4.compound();
         var2.append(var3.takeRest());
         return var5;
      } catch (StringTagParseException var6) {
         throw new IOException(var6);
      }
   }

   @NotNull
   public BinaryTag asTag(@NotNull String var1, @NotNull Appendable var2) {
      Objects.requireNonNull(var1, "input");
      Objects.requireNonNull(var2, "remainder");

      try {
         CharBuffer var3 = new CharBuffer(var1);
         TagStringReader var4 = new TagStringReader(var3);
         var4.legacy(this.acceptLegacy);
         var4.heterogeneousLists(this.acceptHeterogeneousLists);
         BinaryTag var5 = var4.tag();
         var2.append(var3.takeRest());
         return var5;
      } catch (StringTagParseException var6) {
         throw new IOException(var6);
      }
   }

   @NotNull
   public String asString(@NotNull CompoundBinaryTag var1) {
      return this.asString((BinaryTag)var1);
   }

   @NotNull
   public String asString(@NotNull BinaryTag var1) {
      Objects.requireNonNull(var1, "input");
      StringBuilder var2 = new StringBuilder();
      TagStringWriter var3 = new TagStringWriter(var2, this.indent);

      try {
         var3.legacy(this.emitLegacy);
         var3.heterogeneousLists(this.emitHeterogeneousLists);
         var3.writeTag(var1);
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      return var2.toString();
   }

   public void toWriter(@NotNull CompoundBinaryTag var1, @NotNull Writer var2) {
      this.toWriter((BinaryTag)var1, var2);
   }

   public void toWriter(@NotNull BinaryTag var1, @NotNull Writer var2) {
      Objects.requireNonNull(var1, "input");
      Objects.requireNonNull(var2, "dest");
      TagStringWriter var3 = new TagStringWriter(var2, this.indent);

      try {
         var3.legacy(this.emitLegacy);
         var3.heterogeneousLists(this.emitHeterogeneousLists);
         var3.writeTag(var1);
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
   }
}
