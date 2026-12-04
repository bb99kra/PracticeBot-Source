/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.Title
 *  com.destroystokyo.paper.Title$Builder
 *  net.md_5.bungee.api.chat.BaseComponent
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import com.destroystokyo.paper.Title;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.bukkit.SpigotFacet$Message;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class PaperFacet$Title
extends SpigotFacet$Message<Player>
implements Facet$Title<Player, BaseComponent[], Title.Builder, Title> {
    private static final boolean SUPPORTED = MinecraftReflection.hasClass("com.destroystokyo.paper.Title");

    protected PaperFacet$Title() {
        super(Player.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    @Override
    public Title.Builder createTitleCollection() {
        return Title.builder();
    }

    @Override
    public void contributeTitle(Title.Builder builder, BaseComponent[] baseComponentArray) {
        builder.title(baseComponentArray);
    }

    @Override
    public void contributeSubtitle(Title.Builder builder, BaseComponent[] baseComponentArray) {
        builder.subtitle(baseComponentArray);
    }

    @Override
    public void contributeTimes(Title.Builder builder, int n2, int n3, int n4) {
        if (n2 > -1) {
            builder.fadeIn(n2);
        }
        if (n3 > -1) {
            builder.stay(n3);
        }
        if (n4 > -1) {
            builder.fadeOut(n4);
        }
    }

    @Override
    @Nullable
    public Title completeTitle(Title.Builder builder) {
        return builder.build();
    }

    @Override
    public void showTitle(@NotNull Player player, Title title) {
        player.sendTitle(title);
    }

    @Override
    public void clearTitle(@NotNull Player player) {
        player.hideTitle();
    }

    @Override
    public void resetTitle(@NotNull Player player) {
        player.resetTitle();
    }
}

