package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

public class ObjectiveDisplaySlot$TeamSidebar implements ObjectiveDisplaySlot {
   private final NamedTextColor teamColor;

   private ObjectiveDisplaySlot$TeamSidebar(@NotNull NamedTextColor var1) {
      this.teamColor = var1;
   }

   @NotNull
   public NamedTextColor teamColor() {
      return this.teamColor;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ObjectiveDisplaySlot$TeamSidebar var2 = (ObjectiveDisplaySlot$TeamSidebar)var1;
         return this.teamColor.equals(var2.teamColor);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.teamColor.hashCode();
   }

   @Override
   public String toString() {
      return "TeamSidebar{teamColor=" + this.teamColor + "}";
   }
}
