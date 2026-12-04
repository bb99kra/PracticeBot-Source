package nexus.libs.kyori.adventure.audience;

import java.util.ArrayList;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.identity.Identified;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.title.TitlePart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;

@FunctionalInterface
public interface ForwardingAudience extends Audience {
   @OverrideOnly
   @NotNull
   Iterable<? extends Audience> audiences();

   @NotNull
   @Override
   default Pointers pointers() {
      return Pointers.empty();
   }

   @NotNull
   @Override
   default Audience filterAudience(@NotNull Predicate<? super Audience> var1) {
      ArrayList var2 = null;

      for (Audience var4 : this.audiences()) {
         if (var1.test(var4)) {
            Audience var5 = var4.filterAudience(var1);
            if (var5 != Audience.empty()) {
               if (var2 == null) {
                  var2 = new ArrayList();
               }

               var2.add(var5);
            }
         }
      }

      return (Audience)(var2 != null ? Audience.audience(var2) : Audience.empty());
   }

   @Override
   default void forEachAudience(@NotNull Consumer<? super Audience> var1) {
      for (Audience var3 : this.audiences()) {
         var3.forEachAudience(var1);
      }
   }

   @Override
   default void sendMessage(@NotNull Component var1) {
      for (Audience var3 : this.audiences()) {
         var3.sendMessage(var1);
      }
   }

   @Override
   default void sendMessage(@NotNull Component var1, ChatType$Bound var2) {
      for (Audience var4 : this.audiences()) {
         var4.sendMessage(var1, var2);
      }
   }

   @Override
   default void sendMessage(@NotNull SignedMessage var1, ChatType$Bound var2) {
      for (Audience var4 : this.audiences()) {
         var4.sendMessage(var1, var2);
      }
   }

   @Override
   default void deleteMessage(SignedMessage$Signature var1) {
      for (Audience var3 : this.audiences()) {
         var3.deleteMessage(var1);
      }
   }

   @Deprecated
   @Override
   default void sendMessage(@NotNull Identified var1, @NotNull Component var2, @NotNull MessageType var3) {
      for (Audience var5 : this.audiences()) {
         var5.sendMessage(var1, var2, var3);
      }
   }

   @Deprecated
   @Override
   default void sendMessage(@NotNull Identity var1, @NotNull Component var2, @NotNull MessageType var3) {
      for (Audience var5 : this.audiences()) {
         var5.sendMessage(var1, var2, var3);
      }
   }

   @Override
   default void sendActionBar(@NotNull Component var1) {
      for (Audience var3 : this.audiences()) {
         var3.sendActionBar(var1);
      }
   }

   @Override
   default void sendPlayerListHeader(@NotNull Component var1) {
      for (Audience var3 : this.audiences()) {
         var3.sendPlayerListHeader(var1);
      }
   }

   @Override
   default void sendPlayerListFooter(@NotNull Component var1) {
      for (Audience var3 : this.audiences()) {
         var3.sendPlayerListFooter(var1);
      }
   }

   @Override
   default void sendPlayerListHeaderAndFooter(@NotNull Component var1, @NotNull Component var2) {
      for (Audience var4 : this.audiences()) {
         var4.sendPlayerListHeaderAndFooter(var1, var2);
      }
   }

   @Override
   default <T> void sendTitlePart(@NotNull TitlePart<T> var1, @NotNull T var2) {
      for (Audience var4 : this.audiences()) {
         var4.sendTitlePart(var1, var2);
      }
   }

   @Override
   default void clearTitle() {
      for (Audience var2 : this.audiences()) {
         var2.clearTitle();
      }
   }

   @Override
   default void resetTitle() {
      for (Audience var2 : this.audiences()) {
         var2.resetTitle();
      }
   }

   @Override
   default void showBossBar(@NotNull BossBar var1) {
      for (Audience var3 : this.audiences()) {
         var3.showBossBar(var1);
      }
   }

   @Override
   default void hideBossBar(@NotNull BossBar var1) {
      for (Audience var3 : this.audiences()) {
         var3.hideBossBar(var1);
      }
   }

   @Override
   default void playSound(@NotNull Sound var1) {
      for (Audience var3 : this.audiences()) {
         var3.playSound(var1);
      }
   }

   @Override
   default void playSound(@NotNull Sound var1, double var2, double var4, double var6) {
      for (Audience var9 : this.audiences()) {
         var9.playSound(var1, var2, var4, var6);
      }
   }

   @Override
   default void playSound(@NotNull Sound var1, Sound$Emitter var2) {
      for (Audience var4 : this.audiences()) {
         var4.playSound(var1, var2);
      }
   }

   @Override
   default void stopSound(@NotNull SoundStop var1) {
      for (Audience var3 : this.audiences()) {
         var3.stopSound(var1);
      }
   }

   @Override
   default void openBook(@NotNull Book var1) {
      for (Audience var3 : this.audiences()) {
         var3.openBook(var1);
      }
   }

   @Override
   default void sendResourcePacks(@NotNull ResourcePackRequest var1) {
      for (Audience var3 : this.audiences()) {
         var3.sendResourcePacks(var1);
      }
   }

   @Override
   default void removeResourcePacks(@NotNull Iterable<UUID> var1) {
      for (Audience var3 : this.audiences()) {
         var3.removeResourcePacks(var1);
      }
   }

   @Override
   default void removeResourcePacks(@NotNull UUID var1, @NotNull UUID... var2) {
      for (Audience var4 : this.audiences()) {
         var4.removeResourcePacks(var1, var2);
      }
   }

   @Override
   default void clearResourcePacks() {
      for (Audience var2 : this.audiences()) {
         var2.clearResourcePacks();
      }
   }

   @Override
   default void showDialog(@NotNull DialogLike var1) {
      for (Audience var3 : this.audiences()) {
         var3.showDialog(var1);
      }
   }

   @Override
   default void closeDialog() {
      for (Audience var2 : this.audiences()) {
         var2.closeDialog();
      }
   }
}
