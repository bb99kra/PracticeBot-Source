package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.ArrayList;
import java.util.List;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitFacet$Book_1_20_5 extends CraftBukkitFacet$PacketFacet<Player> implements Facet$Book<Player, Object, ItemStack> {
   @Override
   public boolean isSupported() {
      return super.isSupported() && CraftBukkitAccess$Book_1_20_5.isSupported();
   }

   @Nullable
   public ItemStack createBook(@NotNull String var1, @NotNull String var2, @NotNull Iterable<Object> var3) {
      try {
         ItemStack var4 = new ItemStack(Material.WRITTEN_BOOK);
         ArrayList var5 = new ArrayList();

         for (Object var7 : var3) {
            var5.add((Object)CraftBukkitAccess$Book_1_20_5.CREATE_FILTERABLE.invoke((Object)var7));
         }

         Object var9 = (Object)CraftBukkitAccess$Book_1_20_5.NEW_BOOK_CONTENT
            .invoke((Object)(Object)CraftBukkitAccess$Book_1_20_5.CREATE_FILTERABLE.invoke((String)var1), (String)var2, (int)0, (List)var5, (boolean)true);
         Object var10 = (Object)CraftBukkitAccess$Book_1_20_5.CRAFT_ITEMSTACK_NMS_COPY.invoke((ItemStack)var4);
         CraftBukkitAccess$Book_1_20_5.MC_ITEMSTACK_SET.invoke((Object)var10, (Object)CraftBukkitAccess$Book_1_20_5.WRITTEN_BOOK_COMPONENT_TYPE, (Object)var9);
         return (ItemStack)CraftBukkitAccess$Book_1_20_5.CRAFT_ITEMSTACK_CRAFT_MIRROR.invoke((Object)var10);
      } catch (Throwable var8) {
         Knob.logError(var8, "Failed to apply written_book_content component to ItemStack");
         return null;
      }
   }

   public void openBook(@NotNull Player var1, @NotNull ItemStack var2) {
      PlayerInventory var3 = var1.getInventory();
      ItemStack var4 = var3.getItemInHand();

      try {
         var3.setItemInHand(var2);
         this.sendMessage(var1, (Object)CraftBukkitAccess$Book_1_20_5.NEW_PACKET_OPEN_BOOK.invoke((Object)CraftBukkitAccess$Book_1_20_5.HAND_MAIN));
      } catch (Throwable var9) {
         Knob.logError(var9, "Failed to send openBook packet: %s", var2);
      } finally {
         var3.setItemInHand(var4);
      }
   }
}
