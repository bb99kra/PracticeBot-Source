package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

final class SpigotFacet$Book extends SpigotFacet$Message<Player> implements Facet$Book<Player, BaseComponent[], ItemStack> {
   private static final boolean SUPPORTED = MinecraftReflection.hasMethod(Player.class, "openBook", ItemStack.class);

   protected SpigotFacet$Book() {
      super(Player.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   @NotNull
   public ItemStack createBook(@NotNull String var1, @NotNull String var2, @NotNull Iterable<BaseComponent[]> var3) {
      ItemStack var4 = new ItemStack(Material.WRITTEN_BOOK);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 instanceof BookMeta) {
         BookMeta var6 = (BookMeta)var5;

         for (BaseComponent[] var8 : var3) {
            var6.spigot().addPage(var8);
         }

         var6.setTitle(var1);
         var6.setAuthor(var2);
         var4.setItemMeta(var6);
      }

      return var4;
   }

   public void openBook(@NotNull Player var1, @NotNull ItemStack var2) {
      var1.openBook(var2);
   }
}
