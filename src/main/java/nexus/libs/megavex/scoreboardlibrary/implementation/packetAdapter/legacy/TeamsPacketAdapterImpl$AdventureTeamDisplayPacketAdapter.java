package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import org.jetbrains.annotations.NotNull;

class TeamsPacketAdapterImpl$AdventureTeamDisplayPacketAdapter extends TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter<Component> {
   public TeamsPacketAdapterImpl$AdventureTeamDisplayPacketAdapter(@NotNull ImmutableTeamProperties<Component> var1, ImmutableTeamProperties var2) {
      super(var1, var2);
      this.this$0 = var1;
   }

   @NotNull
   protected String toLegacy(@NotNull Component var1, @NotNull Locale var2) {
      return LegacyFormatUtil.serialize(var1, var2);
   }
}
