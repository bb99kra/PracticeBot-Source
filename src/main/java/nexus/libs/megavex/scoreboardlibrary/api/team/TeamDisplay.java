package nexus.libs.megavex.scoreboardlibrary.api.team;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface TeamDisplay {
   @NotNull
   ScoreboardTeam team();

   @NotNull
   Collection<String> entries();

   boolean addEntry(@NotNull String var1);

   boolean addEntries(@NotNull Collection<String> var1);

   boolean removeEntry(@NotNull String var1);

   boolean removeEntries(@NotNull Collection<String> var1);

   @NotNull
   Component displayName();

   @NotNull
   TeamDisplay displayName(@NotNull ComponentLike var1);

   @NotNull
   Component prefix();

   @NotNull
   TeamDisplay prefix(@NotNull ComponentLike var1);

   @NotNull
   Component suffix();

   @NotNull
   TeamDisplay suffix(@NotNull ComponentLike var1);

   boolean friendlyFire();

   @NotNull
   TeamDisplay friendlyFire(boolean var1);

   boolean canSeeFriendlyInvisibles();

   @NotNull
   TeamDisplay canSeeFriendlyInvisibles(boolean var1);

   @NotNull
   NameTagVisibility nameTagVisibility();

   @NotNull
   TeamDisplay nameTagVisibility(@NotNull NameTagVisibility var1);

   @NotNull
   CollisionRule collisionRule();

   @NotNull
   TeamDisplay collisionRule(@NotNull CollisionRule var1);

   @Nullable
   NamedTextColor playerColor();

   @NotNull
   TeamDisplay playerColor(@Nullable NamedTextColor var1);

   void refresh();
}
