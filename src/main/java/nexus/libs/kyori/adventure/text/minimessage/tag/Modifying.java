package nexus.libs.kyori.adventure.text.minimessage.tag;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.tree.Node;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;

@OverrideOnly
public interface Modifying extends Tag {
   default void visit(@NotNull Node var1, int var2) {
   }

   default void postVisit() {
   }

   Component apply(@NotNull Component var1, int var2);
}
