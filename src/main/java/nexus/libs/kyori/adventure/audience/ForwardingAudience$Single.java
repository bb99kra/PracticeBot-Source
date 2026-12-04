package nexus.libs.kyori.adventure.audience;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.chat.SignedMessage;
import nexus.libs.kyori.adventure.chat.SignedMessage$Signature;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.identity.Identified;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.title.TitlePart;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;

public interface ForwardingAudience$Single extends ForwardingAudience {
   @OverrideOnly
   @NotNull
   Audience audience();

   @Deprecated
   @NotNull
   @Override
   default Iterable<? extends Audience> audiences() {
      return Collections.singleton(this.audience());
   }

   @NotNull
   @Override
   default <T> Optional<T> get(@NotNull Pointer<T> var1) {
      return this.audience().get(var1);
   }

   @Contract("_, null -> null; _, !null -> !null")
   @Nullable
   @Override
   default <T> T getOrDefault(@NotNull Pointer<T> var1, @Nullable T var2) {
      return this.audience().getOrDefault(var1, (T)var2);
   }

   @Override
   default <T> T getOrDefaultFrom(@NotNull Pointer<T> var1, @NotNull Supplier<? extends T> var2) {
      return this.audience().getOrDefaultFrom(var1, var2);
   }

   @NotNull
   @Override
   default Audience filterAudience(@NotNull Predicate<? super Audience> var1) {
      Audience var2 = this.audience();
      return (Audience)(var1.test(var2) ? this : Audience.empty());
   }

   @Override
   default void forEachAudience(@NotNull Consumer<? super Audience> var1) {
      this.audience().forEachAudience(var1);
   }

   @NotNull
   @Override
   default Pointers pointers() {
      return this.audience().pointers();
   }

   @Override
   default void sendMessage(@NotNull Component var1) {
      this.audience().sendMessage(var1);
   }

   @Override
   default void sendMessage(@NotNull Component var1, ChatType$Bound var2) {
      this.audience().sendMessage(var1, var2);
   }

   @Override
   default void sendMessage(@NotNull SignedMessage var1, ChatType$Bound var2) {
      this.audience().sendMessage(var1, var2);
   }

   @Override
   default void deleteMessage(SignedMessage$Signature var1) {
      this.audience().deleteMessage(var1);
   }

   @Deprecated
   @Override
   default void sendMessage(@NotNull Identified var1, @NotNull Component var2, @NotNull MessageType var3) {
      this.audience().sendMessage(var1, var2, var3);
   }

   @Deprecated
   @Override
   default void sendMessage(@NotNull Identity var1, @NotNull Component var2, @NotNull MessageType var3) {
      this.audience().sendMessage(var1, var2, var3);
   }

   @Override
   default void sendActionBar(@NotNull Component var1) {
      this.audience().sendActionBar(var1);
   }

   @Override
   default void sendPlayerListHeader(@NotNull Component var1) {
      this.audience().sendPlayerListHeader(var1);
   }

   @Override
   default void sendPlayerListFooter(@NotNull Component var1) {
      this.audience().sendPlayerListFooter(var1);
   }

   @Override
   default void sendPlayerListHeaderAndFooter(@NotNull Component var1, @NotNull Component var2) {
      this.audience().sendPlayerListHeaderAndFooter(var1, var2);
   }

   @Override
   default <T> void sendTitlePart(@NotNull TitlePart<T> var1, @NotNull T var2) {
      this.audience().sendTitlePart(var1, var2);
   }

   @Override
   default void clearTitle() {
      this.audience().clearTitle();
   }

   @Override
   default void resetTitle() {
      this.audience().resetTitle();
   }

   @Override
   default void showBossBar(@NotNull BossBar var1) {
      this.audience().showBossBar(var1);
   }

   @Override
   default void hideBossBar(@NotNull BossBar var1) {
      this.audience().hideBossBar(var1);
   }

   @Override
   default void playSound(@NotNull Sound var1) {
      this.audience().playSound(var1);
   }

   @Override
   default void playSound(@NotNull Sound var1, double var2, double var4, double var6) {
      this.audience().playSound(var1, var2, var4, var6);
   }

   @Override
   default void playSound(@NotNull Sound var1, Sound$Emitter var2) {
      this.audience().playSound(var1, var2);
   }

   @Override
   default void stopSound(@NotNull SoundStop var1) {
      this.audience().stopSound(var1);
   }

   @Override
   default void openBook(@NotNull Book var1) {
      this.audience().openBook(var1);
   }

   @Override
   default void sendResourcePacks(@NotNull ResourcePackRequest var1) {
      this.audience().sendResourcePacks(var1.callback(Audiences.unwrapCallback(this, this.audience(), var1.callback())));
   }

   @Override
   default void removeResourcePacks(@NotNull Iterable<UUID> var1) {
      this.audience().removeResourcePacks(var1);
   }

   @Override
   default void removeResourcePacks(@NotNull UUID var1, @NotNull UUID... var2) {
      this.audience().removeResourcePacks(var1, var2);
   }

   @Override
   default void clearResourcePacks() {
      this.audience().clearResourcePacks();
   }

   @Override
   default void showDialog(@NotNull DialogLike var1) {
      this.audience().showDialog(var1);
   }

   @Override
   default void closeDialog() {
      this.audience().closeDialog();
   }
}
