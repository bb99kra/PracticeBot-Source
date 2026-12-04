package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.EnumSet;
import java.util.Set;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LegacyComponentSerializerImpl$Cereal$StyleState {
   @Nullable
   private TextColor color;
   private final Set<TextDecoration> decorations;
   private boolean needsReset;

   LegacyComponentSerializerImpl$Cereal$StyleState(LegacyComponentSerializerImpl$Cereal var1) {
      this.this$1 = var1;
      this.decorations = EnumSet.noneOf(TextDecoration.class);
   }

   void set(@NotNull LegacyComponentSerializerImpl$Cereal$StyleState var1) {
      this.color = var1.color;
      this.decorations.clear();
      this.decorations.addAll(var1.decorations);
   }

   public void clear() {
      this.color = null;
      this.decorations.clear();
   }

   void apply(@NotNull Style var1) {
      TextColor var2 = var1.color();
      if (var2 != null) {
         this.color = var2;
      }

      int var3 = 0;

      for (int var4 = LegacyComponentSerializerImpl.access$500().length; var3 < var4; var3++) {
         TextDecoration var5 = LegacyComponentSerializerImpl.access$500()[var3];
         switch (var1.decoration(var5)) {
            case TRUE:
               this.decorations.add(var5);
               break;
            case FALSE:
               if (this.decorations.remove(var5)) {
                  this.needsReset = true;
               }
         }
      }
   }

   void applyFormat() {
      boolean var1 = this.color != LegacyComponentSerializerImpl$Cereal.access$600(this.this$1).color;
      if (this.needsReset) {
         if (!var1) {
            this.this$1.append(Reset.INSTANCE);
         }

         this.needsReset = false;
      }

      if (!var1 && LegacyComponentSerializerImpl$Cereal.access$700(this.this$1) != Reset.INSTANCE) {
         if (!this.decorations.containsAll(LegacyComponentSerializerImpl$Cereal.access$600(this.this$1).decorations)) {
            this.applyFullFormat();
         } else {
            for (TextDecoration var3 : this.decorations) {
               if (LegacyComponentSerializerImpl$Cereal.access$600(this.this$1).decorations.add(var3)) {
                  this.this$1.append(var3);
               }
            }
         }
      } else {
         this.applyFullFormat();
      }
   }

   private void applyFullFormat() {
      if (this.color != null) {
         this.this$1.append(this.color);
      } else {
         this.this$1.append(Reset.INSTANCE);
      }

      LegacyComponentSerializerImpl$Cereal.access$600(this.this$1).color = this.color;

      for (TextDecoration var2 : this.decorations) {
         this.this$1.append(var2);
      }

      LegacyComponentSerializerImpl$Cereal.access$600(this.this$1).decorations.clear();
      LegacyComponentSerializerImpl$Cereal.access$600(this.this$1).decorations.addAll(this.decorations);
   }
}
