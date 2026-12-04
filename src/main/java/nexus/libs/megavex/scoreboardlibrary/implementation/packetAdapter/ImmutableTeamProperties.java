package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ImmutableTeamProperties<T> {
   @NotNull
   default Collection<String> syncedEntries() {
      return ImmutableList.of();
   }

   @NotNull
   T displayName();

   @NotNull
   T prefix();

   @NotNull
   T suffix();

   default boolean friendlyFire() {
      return false;
   }

   default boolean canSeeFriendlyInvisibles() {
      return false;
   }

   @NotNull
   default NameTagVisibility nameTagVisibility() {
      return NameTagVisibility.ALWAYS;
   }

   @NotNull
   default CollisionRule collisionRule() {
      return CollisionRule.ALWAYS;
   }

   @Nullable
   default NamedTextColor playerColor() {
      return null;
   }

   default int packOptions() {
      byte var1 = 0;
      if (this.friendlyFire()) {
         var1 |= 1;
      }

      if (this.canSeeFriendlyInvisibles()) {
         var1 |= 2;
      }

      return var1;
   }
}
