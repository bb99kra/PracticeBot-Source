package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.Arrays;
import nexus.libs.kyori.adventure.text.flattener.FlattenerListener;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LegacyComponentSerializerImpl$Cereal implements FlattenerListener {
   private final StringBuilder sb;
   private final LegacyComponentSerializerImpl$Cereal$StyleState style;
   @Nullable
   private TextFormat lastWritten;
   private LegacyComponentSerializerImpl$Cereal$StyleState[] styles;
   private int head;

   private LegacyComponentSerializerImpl$Cereal(LegacyComponentSerializerImpl var1) {
      this.this$0 = var1;
      this.sb = new StringBuilder();
      this.style = new LegacyComponentSerializerImpl$Cereal$StyleState(this);
      this.styles = new LegacyComponentSerializerImpl$Cereal$StyleState[8];
      this.head = -1;
   }

   @Override
   public void pushStyle(@NotNull Style var1) {
      int var2 = ++this.head;
      if (var2 >= this.styles.length) {
         this.styles = Arrays.copyOf(this.styles, this.styles.length * 2);
      }

      LegacyComponentSerializerImpl$Cereal$StyleState var3 = this.styles[var2];
      if (var3 == null) {
         this.styles[var2] = var3 = new LegacyComponentSerializerImpl$Cereal$StyleState(this);
      }

      if (var2 > 0) {
         var3.set(this.styles[var2 - 1]);
      } else {
         var3.clear();
      }

      var3.apply(var1);
   }

   @Override
   public void component(@NotNull String var1) {
      if (!var1.isEmpty()) {
         if (this.head < 0) {
            throw new IllegalStateException("No style has been pushed!");
         }

         this.styles[this.head].applyFormat();
         this.sb.append(var1);
      }
   }

   @Override
   public void popStyle(@NotNull Style var1) {
      if (this.head-- < 0) {
         throw new IllegalStateException("Tried to pop beyond what was pushed!");
      }
   }

   void append(@NotNull TextFormat var1) {
      if (this.lastWritten != var1) {
         String var2 = LegacyComponentSerializerImpl.access$300(this.this$0, var1);
         if (var2 == null) {
            return;
         }

         this.sb.append(LegacyComponentSerializerImpl.access$400(this.this$0)).append(var2);
      }

      this.lastWritten = var1;
   }

   @Override
   public String toString() {
      return this.sb.toString();
   }
}
