package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.LocationLookup$PerPlayerMetadata;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.jp;
import com.sheldera.practicebot.x.jq;
import com.sheldera.practicebot.x.jr;
import com.sheldera.practicebot.x.js;
import com.sheldera.practicebot.x.jt;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;

@TraitName("scoreboardtrait")
public class ScoreboardTrait extends Trait {
   private static final String ENTITY_TAG = nL.h("gP/8kpOaldoSJuxaMVH+", -1725871670);
   private static final String LEGACY_ENTITY_TAG = nL.h("zH0B0o/3bUIS", 747201507);
   private boolean changed;
   @Persist
   private ChatColor color;
   private String lastName;
   private final LocationLookup$PerPlayerMetadata<Boolean> metadata;
   private ChatColor previousGlowingColor;
   private final jp scoreboard;
   @Persist
   private Set<String> tags;
   private static boolean SUPPORT_COLLIDABLE_SETOPTION = true;
   private static boolean SUPPORT_GLOWING_COLOR = false;
   private static boolean SUPPORT_TAGS = false;
   private static boolean SUPPORT_TEAM_SETOPTION = true;

   public ScoreboardTrait() {
      this(((gh)NexusCoreAPI.im()).pc().rl());
   }

   public ScoreboardTrait(jp var1) {
      super($e$0);
      this.tags = Sets.newHashSet(new String[]{$e$1});
      this.metadata = NexusCoreAPI.ii().a($e$2, (var0, var1x) -> {
         for (NPC var3 : Iterables.concat(NexusCoreAPI.ik())) {
            ScoreboardTrait var4 = var3.n(ScoreboardTrait.class);
            if (var4 != null) {
               jq var5 = var4.getTeam();
               if (var5 != null && !var0.b(var1x.getPlayer().getUniqueId(), var5.jx())) {
                  var5.a(var1x.getPlayer(), jt.ADD_OR_MODIFY);
                  var0.a(var1x.getPlayer().getUniqueId(), var5.jx(), true);
               }
            }
         }
      });
      this.scoreboard = Objects.requireNonNull(var1, $e$2);
   }

   private void clearClientTeams(jq var1) {
      for (Player var3 : Bukkit.getOnlinePlayers()) {
         if (this.metadata.c(var3.getUniqueId(), var1.jx())) {
            var1.a(var3, jt.REMOVE);
         }
      }
   }

   public void createTeam(String var1) {
      String var2 = lp.s(this.npc.iE());
      this.npc.mU().b(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME, var2);
      jq var3 = this.scoreboard.aV(var2);
      if (var3 == null) {
         var3 = this.scoreboard.aX(var2);
      }

      if (!var3.aZ(var1)) {
         this.clearClientTeams(var3);
      }

      var3.aY(var1);
   }

   public ChatColor getColor() {
      return this.color;
   }

   public Set<String> getTags() {
      this.normalizeEntityTag();
      return this.tags;
   }

   private jq getTeam() {
      String var1 = this.npc.mU().a(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME, "");
      return var1.isEmpty() ? null : this.scoreboard.aV(var1);
   }

   @Override
   public void load(DataKey var1) {
      if (this.color != null && this.color.isFormat()) {
         this.color = null;
      }

      this.normalizeEntityTag();
   }

   private void normalizeEntityTag() {
      if (this.tags == null) {
         this.tags = Sets.newHashSet(new String[]{$e$1});
      } else {
         if (this.tags.remove($e$3)) {
            this.tags.add($e$1);
         }
      }
   }

   @Override
   public void onDespawn(DespawnReason var1) {
      this.previousGlowingColor = null;
      String var2 = this.lastName;
      String var3 = this.npc.mU().a(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME, "");
      if (!var3.isEmpty()) {
         jq var4 = this.scoreboard.aV(var3);
         this.npc.mU().c(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME);
         if (var4 != null && var2 != null && var4.aZ(var2)) {
            Runnable var5 = () -> {
               if (!this.npc.nv()) {
                  try {
                     var4.getSize();
                  } catch (IllegalStateException var5x) {
                     return;
                  }

                  if (var4.getSize() <= 1) {
                     this.clearClientTeams(var4);
                     this.scoreboard.aW(var3);
                  } else {
                     var4.bA(var2);
                  }
               }
            };
            if (var1 != DespawnReason.REMOVAL && var1 != DespawnReason.RELOAD) {
               NexusCoreAPI.in().a(this.npc.jw(), var5, var1 == DespawnReason.DEATH && this.npc.jw() instanceof LivingEntity ? 20L : 2L);
            } else {
               var5.run();
            }
         } else {
            try {
               if (var4 != null && var4.getSize() == 0) {
                  this.clearClientTeams(var4);
                  this.scoreboard.aW(var3);
               }
            } catch (IllegalStateException var6) {
            }
         }
      }
   }

   @Override
   public void onRemove() {
      this.onDespawn(DespawnReason.REMOVAL);
   }

   @Override
   public void onSpawn() {
      this.changed = true;
      this.normalizeEntityTag();
      if (SUPPORT_TAGS) {
         this.npc.jw().getScoreboardTags().clear();
         this.npc.jw().getScoreboardTags().addAll(this.tags);
      }
   }

   public void setColor(ChatColor var1) {
      if (var1.isFormat()) {
         throw new IllegalArgumentException();
      } else if (this.color != var1) {
         this.color = var1;
         this.previousGlowingColor = null;
         this.changed = true;
      }
   }

   public void setTags(Set<String> var1) {
      this.tags = var1;
   }

   public void update() {
      this.normalizeEntityTag();
      if (SUPPORT_TAGS && !this.npc.jw().getScoreboardTags().equals(this.tags)) {
         this.tags = Sets.newHashSet(this.npc.jw().getScoreboardTags());
      }

      String var1 = this.npc.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true).toString();
      boolean var2 = !this.npc.ne() && (var1.equals($e$4) || var1.equals($e$5));
      jq var3 = this.getTeam();
      if (var3 != null) {
         if (!gw.USE_SCOREBOARD_TEAMS.asBoolean()) {
            for (Player var9 : Bukkit.getOnlinePlayers()) {
               this.metadata.c(var9.getUniqueId(), var3.jx());
               var3.a(var9, jt.REMOVE);
            }

            this.scoreboard.aW(var3.jx());
            this.npc.mU().c(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME);
         } else {
            if (this.npc.nv()) {
               this.lastName = this.npc.jw() instanceof Player && this.npc.jw().getName() != null ? this.npc.jw().getName() : this.npc.iE().toString();
            }

            if (SUPPORT_TEAM_SETOPTION) {
               js var4 = var2 ? js.ALWAYS_SHOW : js.NEVER_SHOW;
               if (var4 != var3.rj()) {
                  this.changed = true;
               }

               var3.a(var4);
            }

            if (SUPPORT_COLLIDABLE_SETOPTION) {
               jr var6 = this.npc.mU().a(NPC$Metadata.COLLIDABLE, !this.npc.nt()) ? jr.ALWAYS : jr.NEVER;
               if (var6 != var3.rh()) {
                  this.changed = true;
               }

               var3.a(var6);
            }

            if (this.color != null
               && SUPPORT_GLOWING_COLOR
               && (var3.getColor() == null || this.previousGlowingColor == null || this.color != this.previousGlowingColor)) {
               var3.setColor(this.color);
               this.previousGlowingColor = this.color;
               this.changed = true;
            }

            if (this.changed) {
               for (Player var5 : Bukkit.getOnlinePlayers()) {
                  if (!var5.hasMetadata($e$6)) {
                     if (this.metadata.b(var5.getUniqueId(), var3.jx())) {
                        var3.a(var5, jt.UPDATE);
                     } else {
                        var3.a(var5, jt.ADD_OR_MODIFY);
                        this.metadata.a(var5.getUniqueId(), var3.jx(), true);
                     }
                  }
               }

               var3.refresh();
               this.changed = false;
            }
         }
      }
   }

   static {
      try {
         Entity.class.getDeclaredMethod($e$7);
         SUPPORT_TAGS = true;
      } catch (SecurityException | NoSuchMethodException var2) {
      }

      try {
         Team.class.getDeclaredMethod($e$8);
         SUPPORT_GLOWING_COLOR = true;
      } catch (SecurityException | NoSuchMethodException var1) {
      }
   }
}
