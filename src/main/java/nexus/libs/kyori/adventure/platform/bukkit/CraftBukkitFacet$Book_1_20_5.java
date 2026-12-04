/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.ArrayList;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess$Book_1_20_5;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitFacet$Book_1_20_5
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$Book<Player, Object, ItemStack> {
    CraftBukkitFacet$Book_1_20_5() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CraftBukkitAccess$Book_1_20_5.isSupported();
    }

    @Override
    @Nullable
    public ItemStack createBook(@NotNull String string, @NotNull String string2, @NotNull Iterable<Object> iterable) {
        try {
            Object object2;
            ItemStack itemStack = new ItemStack(Material.WRITTEN_BOOK);
            ArrayList<Object> arrayList = new ArrayList<Object>();
            for (Object object2 : iterable) {
                arrayList.add(CraftBukkitAccess$Book_1_20_5.CREATE_FILTERABLE.invoke(object2));
            }
            Object object3 = CraftBukkitAccess$Book_1_20_5.NEW_BOOK_CONTENT.invoke(CraftBukkitAccess$Book_1_20_5.CREATE_FILTERABLE.invoke(string), string2, 0, arrayList, true);
            object2 = CraftBukkitAccess$Book_1_20_5.CRAFT_ITEMSTACK_NMS_COPY.invoke(itemStack);
            CraftBukkitAccess$Book_1_20_5.MC_ITEMSTACK_SET.invoke(object2, CraftBukkitAccess$Book_1_20_5.WRITTEN_BOOK_COMPONENT_TYPE, object3);
            return CraftBukkitAccess$Book_1_20_5.CRAFT_ITEMSTACK_CRAFT_MIRROR.invoke(object2);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to apply written_book_content component to ItemStack", new Object[0]);
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void openBook(@NotNull Player player, @NotNull ItemStack itemStack) {
        PlayerInventory playerInventory = player.getInventory();
        ItemStack itemStack2 = playerInventory.getItemInHand();
        try {
            playerInventory.setItemInHand(itemStack);
            this.sendMessage(player, CraftBukkitAccess$Book_1_20_5.NEW_PACKET_OPEN_BOOK.invoke(CraftBukkitAccess$Book_1_20_5.HAND_MAIN));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to send openBook packet: %s", itemStack);
        }
        finally {
            playerInventory.setItemInHand(itemStack2);
        }
    }
}

