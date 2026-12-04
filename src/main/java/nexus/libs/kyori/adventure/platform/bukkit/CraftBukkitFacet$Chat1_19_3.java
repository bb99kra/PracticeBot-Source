package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.NoSuchElementException;
import java.util.Optional;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$Chat1_19_3 extends CraftBukkitFacet$Chat {
   @Override
   public boolean isSupported() {
      return super.isSupported() && CraftBukkitAccess$Chat1_19_3.isSupported();
   }

   @Override
   public void sendMessage(@NotNull CommandSender var1, @NotNull Identity var2, @NotNull Object var3, @NotNull Object var4) {
      if (!(var4 instanceof ChatType$Bound)) {
         super.sendMessage(var1, var2, var3, var4);
      } else {
         ChatType$Bound var5 = (ChatType$Bound)var4;

         try {
            Object var6 = this.createMessage(var1, var5.name());
            Object var7 = var5.target() != null ? this.createMessage(var1, var5.target()) : null;
            Object var8 = (Object)CraftBukkitAccess$Chat1_19_3.ACTUAL_GET_REGISTRY_ACCESS
               .invoke(
                  (Object)(Object)CraftBukkitAccess$Chat1_19_3.SERVER_PLAYER_GET_LEVEL
                     .invoke((Object)(Object)CRAFT_PLAYER_GET_HANDLE.invoke((CommandSender)var1))
               );
            Object var9 = (Optional)CraftBukkitAccess$Chat1_19_3.REGISTRY_ACCESS_GET_REGISTRY_OPTIONAL
               .invoke((Object)var8, (Object)CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_RESOURCE_KEY)
               .orElseThrow(NoSuchElementException::new);
            Object var10 = (Object)CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke((String)var5.type().key().namespace(), (String)var5.type().key().value());
            Object var11;
            if (CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR != null) {
               Object var12 = (Optional)CraftBukkitAccess$Chat1_19_3.REGISTRY_GET_OPTIONAL
                  .invoke((Object)var9, (Object)var10)
                  .orElseThrow(NoSuchElementException::new);
               int var13 = (int)CraftBukkitAccess$Chat1_19_3.REGISTRY_GET_ID.invoke((Object)var9, (Object)var12);
               if (var13 < 0) {
                  throw new IllegalArgumentException("Could not get a valid network id from " + var4);
               }

               var11 = (Object)CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR.invoke((int)var13, (Object)var6, (Object)var7);
            } else {
               Object var15 = (Optional)CraftBukkitAccess$Chat1_19_3.REGISTRY_GET_HOLDER
                  .invoke((Object)var9, (Object)var10)
                  .orElseThrow(NoSuchElementException::new);
               var11 = (Object)CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_BOUND_CONSTRUCTOR
                  .invoke((Object)var15, (Object)var6, (Optional)Optional.ofNullable(var7));
            }

            this.sendMessage(var1, (Object)CraftBukkitAccess$Chat1_19_3.DISGUISED_CHAT_PACKET_CONSTRUCTOR.invoke((Object)var3, (Object)var11));
         } catch (Throwable var14) {
            Knob.logError(var14, "Failed to send a 1.19.3+ message: %s %s", var3, var4);
         }
      }
   }
}
