package nexus.libs.megavex.scoreboardlibrary.api.objective;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ObjectiveDisplaySlot {
   @NotNull
   static ObjectiveDisplaySlot$PlayerList playerList() {
      return ObjectiveDisplaySlot$PlayerList.access$000();
   }

   @NotNull
   static ObjectiveDisplaySlot$Sidebar sidebar() {
      return ObjectiveDisplaySlot$Sidebar.access$100();
   }

   @NotNull
   static ObjectiveDisplaySlot$BelowName belowName() {
      return ObjectiveDisplaySlot$BelowName.access$200();
   }

   @NotNull
   static ObjectiveDisplaySlot$TeamSidebar teamSidebar(@NotNull NamedTextColor var0) {
      Preconditions.checkNotNull(var0);
      return new ObjectiveDisplaySlot$TeamSidebar(var0, null);
   }
}
