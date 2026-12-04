package nexus.libs.kyori.adventure.bossbar;

import java.util.Set;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface BossBar extends Examinable {
   float MIN_PROGRESS = 0.0F;
   float MAX_PROGRESS = 1.0F;
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   float MIN_PERCENT = 0.0F;
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   float MAX_PERCENT = 1.0F;

   @NotNull
   static BossBar bossBar(@NotNull ComponentLike var0, float var1, @NotNull BossBar$Color var2, @NotNull BossBar$Overlay var3) {
      BossBarImpl.checkProgress(var1);
      return bossBar(var0.asComponent(), var1, var2, var3);
   }

   @NotNull
   static BossBar bossBar(@NotNull Component var0, float var1, @NotNull BossBar$Color var2, @NotNull BossBar$Overlay var3) {
      BossBarImpl.checkProgress(var1);
      return new BossBarImpl(var0, var1, var2, var3);
   }

   @NotNull
   static BossBar bossBar(@NotNull ComponentLike var0, float var1, @NotNull BossBar$Color var2, @NotNull BossBar$Overlay var3, @NotNull Set<BossBar$Flag> var4) {
      BossBarImpl.checkProgress(var1);
      return bossBar(var0.asComponent(), var1, var2, var3, var4);
   }

   @NotNull
   static BossBar bossBar(@NotNull Component var0, float var1, @NotNull BossBar$Color var2, @NotNull BossBar$Overlay var3, @NotNull Set<BossBar$Flag> var4) {
      BossBarImpl.checkProgress(var1);
      return new BossBarImpl(var0, var1, var2, var3, var4);
   }

   @NotNull
   Component name();

   @Contract("_ -> this")
   @NotNull
   default BossBar name(@NotNull ComponentLike var1) {
      return this.name(var1.asComponent());
   }

   @Contract("_ -> this")
   @NotNull
   BossBar name(@NotNull Component var1);

   float progress();

   @Contract("_ -> this")
   @NotNull
   BossBar progress(float var1);

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default float percent() {
      return this.progress();
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @Contract("_ -> this")
   @NotNull
   default BossBar percent(float var1) {
      return this.progress(var1);
   }

   @NotNull
   BossBar$Color color();

   @Contract("_ -> this")
   @NotNull
   BossBar color(@NotNull BossBar$Color var1);

   @NotNull
   BossBar$Overlay overlay();

   @Contract("_ -> this")
   @NotNull
   BossBar overlay(@NotNull BossBar$Overlay var1);

   @NotNull
   Set<BossBar$Flag> flags();

   @Contract("_ -> this")
   @NotNull
   BossBar flags(@NotNull Set<BossBar$Flag> var1);

   boolean hasFlag(@NotNull BossBar$Flag var1);

   @Contract("_ -> this")
   @NotNull
   BossBar addFlag(@NotNull BossBar$Flag var1);

   @Contract("_ -> this")
   @NotNull
   BossBar removeFlag(@NotNull BossBar$Flag var1);

   @Contract("_ -> this")
   @NotNull
   BossBar addFlags(@NotNull BossBar$Flag... var1);

   @Contract("_ -> this")
   @NotNull
   BossBar removeFlags(@NotNull BossBar$Flag... var1);

   @Contract("_ -> this")
   @NotNull
   BossBar addFlags(@NotNull Iterable<BossBar$Flag> var1);

   @Contract("_ -> this")
   @NotNull
   BossBar removeFlags(@NotNull Iterable<BossBar$Flag> var1);

   @Contract("_ -> this")
   @NotNull
   BossBar addListener(@NotNull BossBar$Listener var1);

   @Contract("_ -> this")
   @NotNull
   BossBar removeListener(@NotNull BossBar$Listener var1);

   @NotNull
   Iterable<? extends BossBarViewer> viewers();

   @NotNull
   default BossBar addViewer(@NotNull Audience var1) {
      var1.showBossBar(this);
      return this;
   }

   @NotNull
   default BossBar removeViewer(@NotNull Audience var1) {
      var1.hideBossBar(this);
      return this;
   }
}
