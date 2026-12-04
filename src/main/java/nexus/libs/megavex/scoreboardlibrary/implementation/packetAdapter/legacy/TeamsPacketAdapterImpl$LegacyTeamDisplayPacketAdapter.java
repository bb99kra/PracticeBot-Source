package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.util.Locale;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import org.jetbrains.annotations.NotNull;

class TeamsPacketAdapterImpl$LegacyTeamDisplayPacketAdapter extends TeamsPacketAdapterImpl$AbstractTeamDisplayPacketAdapter<String> {
   public TeamsPacketAdapterImpl$LegacyTeamDisplayPacketAdapter(@NotNull ImmutableTeamProperties<String> var1, ImmutableTeamProperties var2) {
      super(var1, var2);
      this.this$0 = var1;
   }

   @NotNull
   protected String toLegacy(@NotNull String var1, @NotNull Locale var2) {
      return var1;
   }
}
