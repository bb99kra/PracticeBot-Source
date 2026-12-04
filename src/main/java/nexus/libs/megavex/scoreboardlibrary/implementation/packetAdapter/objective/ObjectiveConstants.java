package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective;

import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$BelowName;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$PlayerList;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$TeamSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import org.bukkit.ChatColor;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveConstants {
   public static final int MODE_CREATE = 0;
   public static final int MODE_REMOVE = 1;
   public static final int MODE_UPDATE = 2;
   public static final int LEGACY_VALUE_CHAR_LIMIT = 32;

   private ObjectiveConstants() {
   }

   public static int mode(@NotNull PropertiesPacketType var0) {
      switch (var0) {
         case CREATE:
            return 0;
         case UPDATE:
            return 2;
         default:
            throw new IllegalStateException();
      }
   }

   public static int displaySlotIndex(@NotNull ObjectiveDisplaySlot var0) {
      return displaySlotIndex(var0, true);
   }

   public static int displaySlotIndex(@NotNull ObjectiveDisplaySlot var0, boolean var1) {
      if (var0 instanceof ObjectiveDisplaySlot$PlayerList) {
         return 0;
      } else if (!(var0 instanceof ObjectiveDisplaySlot$Sidebar) && (var1 || !(var0 instanceof ObjectiveDisplaySlot$TeamSidebar))) {
         if (var0 instanceof ObjectiveDisplaySlot$BelowName) {
            return 2;
         } else {
            NamedTextColor var2 = ((ObjectiveDisplaySlot$TeamSidebar)var0).teamColor();
            char var3 = LegacyFormatUtil.getChar(var2);
            ChatColor var4 = ChatColor.getByChar(var3);
            return 3 + var4.ordinal();
         }
      } else {
         return 1;
      }
   }
}
