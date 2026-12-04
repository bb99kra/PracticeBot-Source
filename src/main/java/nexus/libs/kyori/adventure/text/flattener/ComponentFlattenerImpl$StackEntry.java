package nexus.libs.kyori.adventure.text.flattener;

import nexus.libs.kyori.adventure.text.Component;

final class ComponentFlattenerImpl$StackEntry {
   final Component component;
   final int depth;
   final int stylesToPop;

   ComponentFlattenerImpl$StackEntry(Component var1, int var2, int var3) {
      this.component = var1;
      this.depth = var2;
      this.stylesToPop = var3;
   }
}
