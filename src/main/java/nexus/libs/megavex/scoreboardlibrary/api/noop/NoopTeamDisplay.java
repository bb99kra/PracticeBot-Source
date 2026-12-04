package nexus.libs.megavex.scoreboardlibrary.api.noop;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class NoopTeamDisplay implements TeamDisplay {
   private final NoopScoreboardTeam team;
   private final Set<String> entries = new HashSet<>();
   private Component displayName = Component.empty();
   private Component prefix = Component.empty();
   private Component suffix = Component.empty();
   private boolean friendlyFire;
   private boolean canSeeFriendlyInvisibles;
   private NameTagVisibility nameTagVisibility = NameTagVisibility.ALWAYS;
   private CollisionRule collisionRule = CollisionRule.ALWAYS;
   private NamedTextColor playerColor = null;

   NoopTeamDisplay(@NotNull NoopScoreboardTeam var1) {
      this.team = var1;
   }

   @NotNull
   @Override
   public ScoreboardTeam team() {
      return this.team;
   }

   @NotNull
   @Override
   public Collection<String> entries() {
      return Collections.unmodifiableSet(this.entries);
   }

   @Override
   public boolean addEntry(@NotNull String var1) {
      return this.entries.add(var1);
   }

   @Override
   public boolean addEntries(@NotNull Collection<String> var1) {
      return this.entries.addAll(var1);
   }

   @Override
   public boolean removeEntry(@NotNull String var1) {
      return this.entries.remove(var1);
   }

   @Override
   public boolean removeEntries(@NotNull Collection<String> var1) {
      return this.entries.removeAll(var1);
   }

   @NotNull
   @Override
   public Component displayName() {
      return this.displayName;
   }

   @NotNull
   @Override
   public TeamDisplay displayName(@NotNull ComponentLike var1) {
      this.displayName = var1.asComponent();
      return this;
   }

   @NotNull
   @Override
   public Component prefix() {
      return this.prefix;
   }

   @NotNull
   @Override
   public TeamDisplay prefix(@NotNull ComponentLike var1) {
      this.prefix = var1.asComponent();
      return this;
   }

   @NotNull
   @Override
   public Component suffix() {
      return this.suffix;
   }

   @NotNull
   @Override
   public TeamDisplay suffix(@NotNull ComponentLike var1) {
      this.suffix = var1.asComponent();
      return this;
   }

   @Override
   public boolean friendlyFire() {
      return this.friendlyFire;
   }

   @NotNull
   @Override
   public TeamDisplay friendlyFire(boolean var1) {
      this.friendlyFire = var1;
      return this;
   }

   @Override
   public boolean canSeeFriendlyInvisibles() {
      return this.canSeeFriendlyInvisibles;
   }

   @NotNull
   @Override
   public TeamDisplay canSeeFriendlyInvisibles(boolean var1) {
      this.canSeeFriendlyInvisibles = var1;
      return this;
   }

   @NotNull
   @Override
   public NameTagVisibility nameTagVisibility() {
      return this.nameTagVisibility;
   }

   @NotNull
   @Override
   public TeamDisplay nameTagVisibility(@NotNull NameTagVisibility var1) {
      this.nameTagVisibility = var1;
      return this;
   }

   @NotNull
   @Override
   public CollisionRule collisionRule() {
      return this.collisionRule;
   }

   @NotNull
   @Override
   public TeamDisplay collisionRule(@NotNull CollisionRule var1) {
      this.collisionRule = var1;
      return this;
   }

   @Nullable
   @Override
   public NamedTextColor playerColor() {
      return this.playerColor;
   }

   @NotNull
   @Override
   public TeamDisplay playerColor(@Nullable NamedTextColor var1) {
      this.playerColor = var1;
      return this;
   }

   @Override
   public void refresh() {
   }
}
