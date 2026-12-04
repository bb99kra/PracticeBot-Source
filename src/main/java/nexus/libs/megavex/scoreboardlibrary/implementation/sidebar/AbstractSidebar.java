package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.PlayerDisplayable;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.ScoreboardLibraryPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.LocaleLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractSidebar implements Sidebar, PlayerDisplayable {
   private final ScoreboardLibraryImpl scoreboardLibrary;
   private final ObjectivePacketAdapter packetAdapter;
   private final GlobalLineInfo[] lines;
   private Component title = Component.empty();
   private final Set<Player> players = new HashSet<>(8);
   private boolean closed;
   private final Queue<SidebarTask> taskQueue = new ConcurrentLinkedQueue<>();

   public AbstractSidebar(@NotNull ScoreboardLibraryImpl var1, int var2, @NotNull String var3) {
      this.scoreboardLibrary = var1;
      this.packetAdapter = var1.packetAdapter().createObjectiveAdapter(var3);
      this.lines = new GlobalLineInfo[var2];
   }

   @NotNull
   protected abstract Set<Player> internalPlayers();

   protected abstract void forEachLineHandler(@NotNull Consumer<LocaleLineHandler> var1);

   @Nullable
   protected abstract LocaleLineHandler addPlayer0(@NotNull Player var1);

   @Nullable
   protected abstract LocaleLineHandler removePlayer0(@NotNull Player var1);

   @Override
   public final void close() {
      if (!this.closed) {
         this.closed = true;
         this.taskQueue.add(SidebarTask$Close.INSTANCE);
      }
   }

   @Override
   public final boolean closed() {
      return this.closed;
   }

   @NotNull
   @Override
   public final Collection<Player> players() {
      return this.closed ? Collections.emptySet() : Collections.unmodifiableSet(this.players);
   }

   @Override
   public final boolean addPlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (this.players.add(var1)) {
         this.taskQueue.add(new SidebarTask$AddPlayer(var1));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public final boolean removePlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (this.players.remove(var1)) {
         this.taskQueue.add(new SidebarTask$RemovePlayer(var1));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public final int maxLines() {
      return this.lines.length;
   }

   @NotNull
   @Override
   public String objectiveName() {
      return this.packetAdapter.objectiveName();
   }

   @Override
   public final void line(int var1, @Nullable ComponentLike var2, @Nullable ScoreFormat var3) {
      this.checkClosed();
      Component var4 = var2 == null ? null : var2.asComponent();
      GlobalLineInfo var5 = this.getLineInfo(var1);
      boolean var6 = !Objects.equals(var5.value(), var4);
      boolean var7 = !Objects.equals(var5.scoreFormat(), var3);
      if (var6 || var7) {
         var5.value(var4);
         var5.scoreFormat(var3);
         this.taskQueue.add(new SidebarTask$UpdateLine(var1, var6, var7));
         this.updateScores();
      }
   }

   @Override
   public void refreshLine(int var1) {
      this.checkClosed();
      GlobalLineInfo var2 = this.lines[var1];
      if (var2 != null) {
         boolean var3 = var2.value() != null;
         boolean var4 = var2.scoreFormat() != null;
         this.taskQueue.add(new SidebarTask$UpdateLine(var1, var3, var4));
      }
   }

   @Nullable
   @Override
   public final Component line(int var1) {
      this.checkClosed();
      GlobalLineInfo var2 = this.lines[var1];
      return var2 == null ? null : var2.value();
   }

   @NotNull
   @Override
   public final Component title() {
      return this.title;
   }

   @Override
   public final void title(@NotNull ComponentLike var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      Component var2 = var1.asComponent();
      if (!Objects.equals(this.title, var2)) {
         this.title = var2;
         this.taskQueue.add(SidebarTask$UpdateTitle.INSTANCE);
      }
   }

   @Override
   public void refreshTitle() {
      this.checkClosed();
      this.taskQueue.add(SidebarTask$UpdateTitle.INSTANCE);
   }

   @NotNull
   public final ScoreboardLibraryImpl scoreboardLibrary() {
      return this.scoreboardLibrary;
   }

   public final ObjectivePacketAdapter packetAdapter() {
      return this.packetAdapter;
   }

   @Nullable
   public final GlobalLineInfo[] lines() {
      return this.lines;
   }

   @NotNull
   public final Queue<SidebarTask> taskQueue() {
      return this.taskQueue;
   }

   @Override
   public final void display(@NotNull Player var1) {
      Set var2 = Collections.singleton(var1);
      this.packetAdapter.sendProperties(var2, PropertiesPacketType.CREATE, this.title, ObjectiveRenderType.INTEGER, ScoreFormat.blank());
      LocaleLineHandler var3 = Objects.requireNonNull(this.addPlayer0(var1));
      var3.addPlayer(var1);
      var3.show(var1);
      this.packetAdapter.display(var2, ObjectiveDisplaySlot.sidebar());
   }

   public final boolean tick() {
      while (true) {
         SidebarTask var1 = this.taskQueue.poll();
         if (var1 == null) {
            return true;
         }

         if (var1 instanceof SidebarTask$Close) {
            this.forEachLineHandler(LocaleLineHandler::hide);
            this.packetAdapter.remove(this.internalPlayers());

            for (Player var14 : this.internalPlayers()) {
               Objects.requireNonNull(this.scoreboardLibrary.getPlayer(var14)).sidebarQueue().remove(this);
            }

            return false;
         }

         if (var1 instanceof SidebarTask$AddPlayer) {
            SidebarTask$AddPlayer var9 = (SidebarTask$AddPlayer)var1;
            ScoreboardLibraryPlayer var13 = this.scoreboardLibrary.getOrCreatePlayer(var9.player());
            var13.sidebarQueue().add(this);
         } else if (var1 instanceof SidebarTask$RemovePlayer) {
            SidebarTask$RemovePlayer var8 = (SidebarTask$RemovePlayer)var1;
            LocaleLineHandler var12 = this.removePlayer0(var8.player());
            if (var12 != null) {
               var12.hide(var8.player());
               var12.removePlayer(var8.player());
               this.packetAdapter.remove(Collections.singleton(var8.player()));
            }

            Objects.requireNonNull(this.scoreboardLibrary.getPlayer(var8.player())).sidebarQueue().remove(this);
         } else if (var1 instanceof SidebarTask$ReloadPlayer) {
            SidebarTask$ReloadPlayer var7 = (SidebarTask$ReloadPlayer)var1;
            LocaleLineHandler var11 = this.removePlayer0(var7.player());
            if (var11 != null) {
               this.packetAdapter.remove(Collections.singleton(var7.player()));
               var11.hide(var7.player());
               var11.removePlayer(var7.player());
               this.display(var7.player());
            }
         } else if (var1 instanceof SidebarTask$UpdateLine) {
            SidebarTask$UpdateLine var6 = (SidebarTask$UpdateLine)var1;
            this.forEachLineHandler(var2 -> {
               if (var6.updateValue()) {
                  Component var3 = this.lines[var6.line()].value();
                  Component var4 = var3 == null ? null : GlobalTranslator.render(var3, var2.locale());
                  var2.updateLine(var6.line(), var4);
               }

               if (var6.updateScore()) {
                  var2.updateScoreFormat(var6.line());
               }
            });
         } else if (var1 instanceof SidebarTask$UpdateScores) {
            this.forEachLineHandler(LocaleLineHandler::updateScores);

            for (GlobalLineInfo var5 : this.lines) {
               if (var5 != null) {
                  var5.updateScore(false);
               }
            }
         } else if (var1 instanceof SidebarTask$UpdateTitle) {
            this.packetAdapter
               .sendProperties(this.internalPlayers(), PropertiesPacketType.UPDATE, this.title, ObjectiveRenderType.INTEGER, ScoreFormat.blank());
         }
      }
   }

   private void updateScores() {
      int var1 = 0;

      for (GlobalLineInfo var5 : this.lines) {
         if (var5 != null && var5.value() != null) {
            var1++;
         }
      }

      boolean var9 = false;
      int var10 = 0;

      for (GlobalLineInfo var7 : this.lines) {
         if (var7 != null && var7.value() != null) {
            int var8 = var1 - var10 - 1;
            if (var7.objectiveScore() != var8) {
               var9 = true;
               var7.updateScore(true);
               var7.objectiveScore(var8);
            }

            var10++;
         }
      }

      if (var9) {
         this.taskQueue.add(SidebarTask$UpdateScores.INSTANCE);
      }
   }

   @NotNull
   private GlobalLineInfo getLineInfo(int var1) {
      GlobalLineInfo var2 = this.lines[var1];
      if (var2 == null) {
         char var3 = Character.toChars(128 + var1)[0];
         String var4 = "§" + var3;
         var2 = this.lines[var1] = new GlobalLineInfo(this, var4, var1);
         this.updateScores();
      }

      return var2;
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("Sidebar is closed");
      }
   }
}
