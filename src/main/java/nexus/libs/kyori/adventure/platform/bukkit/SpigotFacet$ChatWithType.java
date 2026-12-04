package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class SpigotFacet$ChatWithType extends SpigotFacet$Message<Player> implements Facet$Chat<Player, BaseComponent[]> {
   private static final Class<?> PLAYER_CLASS = MinecraftReflection.findClass("org.bukkit.entity.Player$Spigot");
   private static final boolean SUPPORTED = MinecraftReflection.hasMethod(PLAYER_CLASS, "sendMessage", SpigotFacet.access$000(), BUNGEE_COMPONENT_TYPE);

   protected SpigotFacet$ChatWithType() {
      super(Player.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   @Nullable
   private ChatMessageType createType(@NotNull MessageType var1) {
      if (var1 == MessageType.CHAT) {
         return ChatMessageType.CHAT;
      } else if (var1 == MessageType.SYSTEM) {
         return ChatMessageType.SYSTEM;
      } else {
         Knob.logUnsupported(this, var1);
         return null;
      }
   }

   public void sendMessage(@NotNull Player var1, @NotNull Identity var2, BaseComponent[] var3, @NotNull Object var4) {
      ChatMessageType var5 = var4 instanceof MessageType ? this.createType((MessageType)var4) : ChatMessageType.SYSTEM;
      if (var5 != null) {
         var1.spigot().sendMessage(var5, var3);
      }
   }
}
