/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.chat.BaseComponent
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.BookMeta
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.bukkit.SpigotFacet$Message;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

final class SpigotFacet$Book
extends SpigotFacet$Message<Player>
implements Facet$Book<Player, BaseComponent[], ItemStack> {
    private static final boolean SUPPORTED = MinecraftReflection.hasMethod(Player.class, "openBook", ItemStack.class);

    protected SpigotFacet$Book() {
        super(Player.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    @Override
    @NotNull
    public ItemStack createBook(@NotNull String string, @NotNull String string2, @NotNull Iterable<BaseComponent[]> iterable) {
        ItemStack itemStack = new ItemStack(Material.WRITTEN_BOOK);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta instanceof BookMeta) {
            BookMeta bookMeta = (BookMeta)itemMeta;
            for (BaseComponent[] baseComponentArray : iterable) {
                bookMeta.spigot().addPage((BaseComponent[][])new BaseComponent[][]{baseComponentArray});
            }
            bookMeta.setTitle(string);
            bookMeta.setAuthor(string2);
            itemStack.setItemMeta((ItemMeta)bookMeta);
        }
        return itemStack;
    }

    @Override
    public void openBook(@NotNull Player player, @NotNull ItemStack itemStack) {
        player.openBook(itemStack);
    }
}

