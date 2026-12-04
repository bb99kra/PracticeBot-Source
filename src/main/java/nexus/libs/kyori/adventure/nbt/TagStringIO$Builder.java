package nexus.libs.kyori.adventure.nbt;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

public class TagStringIO$Builder {
   private boolean acceptLegacy = true;
   private boolean emitLegacy = false;
   private boolean acceptHeterogeneousLists = false;
   private boolean emitHeterogeneousLists = false;
   private String indent = "";

   TagStringIO$Builder() {
   }

   @NotNull
   public TagStringIO$Builder indent(int var1) {
      if (var1 == 0) {
         this.indent = "";
      } else if (!this.indent.isEmpty() && this.indent.charAt(0) != ' ' || var1 != this.indent.length()) {
         char[] var2 = new char[var1];
         Arrays.fill(var2, ' ');
         this.indent = String.copyValueOf(var2);
      }

      return this;
   }

   @NotNull
   public TagStringIO$Builder indentTab(int var1) {
      if (var1 == 0) {
         this.indent = "";
      } else if (!this.indent.isEmpty() && this.indent.charAt(0) != '\t' || var1 != this.indent.length()) {
         char[] var2 = new char[var1];
         Arrays.fill(var2, '\t');
         this.indent = String.copyValueOf(var2);
      }

      return this;
   }

   @NotNull
   public TagStringIO$Builder acceptLegacy(boolean var1) {
      this.acceptLegacy = var1;
      return this;
   }

   @NotNull
   public TagStringIO$Builder emitLegacy(boolean var1) {
      this.emitLegacy = var1;
      return this;
   }

   @NotNull
   public TagStringIO$Builder acceptHeterogeneousLists(boolean var1) {
      this.acceptHeterogeneousLists = var1;
      return this;
   }

   @NotNull
   public TagStringIO$Builder emitHeterogeneousLists(boolean var1) {
      this.emitHeterogeneousLists = var1;
      return this;
   }

   @NotNull
   public TagStringIO build() {
      return new TagStringIO(this, null);
   }
}
