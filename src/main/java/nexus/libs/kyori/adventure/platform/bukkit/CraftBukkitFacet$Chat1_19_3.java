/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.NoSuchElementException;
import java.util.Optional;
import nexus.libs.kyori.adventure.chat.ChatType$Bound;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess$Chat1_19_3;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$Chat1_19_3
extends CraftBukkitFacet$Chat {
    CraftBukkitFacet$Chat1_19_3() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CraftBukkitAccess$Chat1_19_3.isSupported();
    }

    @Override
    public void sendMessage(@NotNull CommandSender commandSender, @NotNull Identity identity, @NotNull Object object, @NotNull Object object2) {
        if (!(object2 instanceof ChatType$Bound)) {
            super.sendMessage(commandSender, identity, object, object2);
        } else {
            ChatType$Bound chatType$Bound = (ChatType$Bound)object2;
            try {
                Object object3;
                Object object4 = this.createMessage(commandSender, chatType$Bound.name());
                Object object5 = chatType$Bound.target() != null ? this.createMessage(commandSender, chatType$Bound.target()) : null;
                Object object6 = CraftBukkitAccess$Chat1_19_3.ACTUAL_GET_REGISTRY_ACCESS.invoke(CraftBukkitAccess$Chat1_19_3.SERVER_PLAYER_GET_LEVEL.invoke(CRAFT_PLAYER_GET_HANDLE.invoke(commandSender)));
                Object t2 = CraftBukkitAccess$Chat1_19_3.REGISTRY_ACCESS_GET_REGISTRY_OPTIONAL.invoke(object6, CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_RESOURCE_KEY).orElseThrow(NoSuchElementException::new);
                Object object7 = CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke(chatType$Bound.type().key().namespace(), chatType$Bound.type().key().value());
                if (CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR != null) {
                    Object t3 = CraftBukkitAccess$Chat1_19_3.REGISTRY_GET_OPTIONAL.invoke(t2, object7).orElseThrow(NoSuchElementException::new);
                    int n2 = CraftBukkitAccess$Chat1_19_3.REGISTRY_GET_ID.invoke(t2, t3);
                    if (n2 < 0) {
                        throw new IllegalArgumentException("Could not get a valid network id from " + object2);
                    }
                    object3 = CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR.invoke(n2, object4, object5);
                } else {
                    Object t4 = CraftBukkitAccess$Chat1_19_3.REGISTRY_GET_HOLDER.invoke(t2, object7).orElseThrow(NoSuchElementException::new);
                    object3 = CraftBukkitAccess$Chat1_19_3.CHAT_TYPE_BOUND_CONSTRUCTOR.invoke(t4, object4, Optional.ofNullable(object5));
                }
                this.sendMessage(commandSender, CraftBukkitAccess$Chat1_19_3.DISGUISED_CHAT_PACKET_CONSTRUCTOR.invoke(object, object3));
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to send a 1.19.3+ message: %s %s", object, object2);
            }
        }
    }
}

