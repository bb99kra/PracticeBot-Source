package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamDisplayImpl implements TeamDisplay, ImmutableTeamProperties<Component> {
   private final ScoreboardTeamImpl team;
   private final TeamDisplayPacketAdapter packetAdapter;
   private final Set<Player> players = new HashSet<>(4);
   private final List<String> entries = new ArrayList<>(4);
   private final List<String> syncedEntries = new ArrayList<>(4);
   private Component displayName = Component.empty();
   private Component prefix = Component.empty();
   private Component suffix = Component.empty();
   private boolean friendlyFire;
   private boolean canSeeFriendlyInvisibles;
   private NameTagVisibility nameTagVisibility = NameTagVisibility.ALWAYS;
   private CollisionRule collisionRule = CollisionRule.ALWAYS;
   private NamedTextColor playerColor = null;

   public TeamDisplayImpl(@NotNull ScoreboardTeamImpl var1) {
      this.team = var1;
      this.packetAdapter = var1.packetAdapter().createTeamDisplayAdapter(this);
      this.packetAdapter.updateTeamPackets();
   }

   @NotNull
   @Override
   public ScoreboardTeam team() {
      return this.team;
   }

   @NotNull
   @Override
   public Collection<String> entries() {
      return Collections.unmodifiableCollection(this.entries);
   }

   @NotNull
   @Override
   public Collection<String> syncedEntries() {
      return this.syncedEntries;
   }

   @Override
   public boolean addEntry(@NotNull String var1) {
      if (!this.entries.contains(var1)) {
         this.entries.add(var1);
         this.team.teamManager().taskQueue().add(new TeamManagerTask$AddEntries(this, Collections.singleton(var1)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean addEntries(@NotNull Collection<String> var1) {
      HashSet var2 = new HashSet<>(this.entries);
      ArrayList var3 = new ArrayList(var1);
      var3.removeIf(var2::contains);
      if (!var3.isEmpty()) {
         this.entries.addAll(var3);
         this.team.teamManager().taskQueue().add(new TeamManagerTask$AddEntries(this, var3));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean removeEntry(@NotNull String var1) {
      if (this.entries.remove(var1)) {
         this.team.teamManager().taskQueue().add(new TeamManagerTask$RemoveEntries(this, Collections.singleton(var1)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean removeEntries(@NotNull Collection<String> var1) {
      ArrayList var2 = new ArrayList(var1);
      var2.retainAll(this.entries);
      if (!var2.isEmpty()) {
         this.entries.removeAll(var2);
         this.team.teamManager().taskQueue().add(new TeamManagerTask$RemoveEntries(this, var2));
         return true;
      } else {
         return false;
      }
   }

   @NotNull
   @Override
   public Component displayName() {
      return this.displayName;
   }

   @NotNull
   @Override
   public TeamDisplay displayName(@NotNull ComponentLike var1) {
      Preconditions.checkNotNull(var1);
      Component var2 = var1.asComponent();
      if (!Objects.equals(this.displayName, var2)) {
         this.displayName = var2;
         this.scheduleUpdate();
      }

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
      Preconditions.checkNotNull(var1);
      Component var2 = var1.asComponent();
      if (!Objects.equals(this.prefix, var2)) {
         this.prefix = var2;
         this.scheduleUpdate();
      }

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
      Preconditions.checkNotNull(var1);
      Component var2 = var1.asComponent();
      if (!Objects.equals(this.suffix, var2)) {
         this.suffix = var2;
         this.scheduleUpdate();
      }

      return this;
   }

   @Override
   public boolean friendlyFire() {
      return this.friendlyFire;
   }

   @NotNull
   @Override
   public TeamDisplay friendlyFire(boolean var1) {
      if (this.friendlyFire != var1) {
         this.friendlyFire = var1;
         this.scheduleUpdate();
      }

      return this;
   }

   @Override
   public boolean canSeeFriendlyInvisibles() {
      return this.canSeeFriendlyInvisibles;
   }

   @NotNull
   @Override
   public TeamDisplay canSeeFriendlyInvisibles(boolean var1) {
      if (this.canSeeFriendlyInvisibles != var1) {
         this.canSeeFriendlyInvisibles = var1;
         this.scheduleUpdate();
      }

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
      Preconditions.checkNotNull(var1);
      if (!Objects.equals(this.nameTagVisibility, var1)) {
         this.nameTagVisibility = var1;
         this.scheduleUpdate();
      }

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
      Preconditions.checkNotNull(var1);
      if (!Objects.equals(this.collisionRule, var1)) {
         this.collisionRule = var1;
         this.scheduleUpdate();
      }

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
      if (!Objects.equals(this.playerColor, var1)) {
         this.playerColor = var1;
         this.scheduleUpdate();
      }

      return this;
   }

   @Override
   public void refresh() {
      this.scheduleUpdate();
   }

   @NotNull
   public TeamDisplayPacketAdapter packetAdapter() {
      return this.packetAdapter;
   }

   @NotNull
   public Set<Player> players() {
      return this.players;
   }

   public void handleUpdateDisplay() {
      this.packetAdapter.updateTeamPackets();
      this.packetAdapter().sendProperties(PropertiesPacketType.UPDATE, this.players());
   }

   public void handleAddEntries(@NotNull Collection<String> var1) {
      this.packetAdapter.sendEntries(EntriesPacketType.ADD, this.players(), var1);
      this.syncedEntries.addAll(var1);
      this.packetAdapter.updateTeamPackets();
   }

   public void handleRemoveEntries(@NotNull Collection<String> var1) {
      this.packetAdapter.sendEntries(EntriesPacketType.REMOVE, this.players(), var1);
      this.syncedEntries.removeAll(var1);
      this.packetAdapter.updateTeamPackets();
   }

   private void scheduleUpdate() {
      Queue var1 = this.team.teamManager().taskQueue();
      TeamManagerTask var2 = (TeamManagerTask)var1.peek();
      if (!(var2 instanceof TeamManagerTask$UpdateTeamDisplay) || ((TeamManagerTask$UpdateTeamDisplay)var2).teamDisplay() != this) {
         var1.add(new TeamManagerTask$UpdateTeamDisplay(this));
      }
   }
}
