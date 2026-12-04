/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.Vector
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Collection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$BossBarBuilder;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$Chat;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$CommandSenderPointers;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$ConsoleCommandSenderPointers;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$PlayerPointers;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$Sound;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$SoundWithCategory;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$TabList;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$ViaHook;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$ActionBar;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$ActionBarLegacy;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$ActionBar_1_17;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$Book1_13;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$BookPost1_13;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$BookPre1_13;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$Book_1_20_5;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$BossBar$Builder;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$BossBarWither$Builder;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$Chat;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$Chat1_19_3;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$EntitySound;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$EntitySound_1_19_3;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$TabList;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$Title;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$Title_1_17;
import nexus.libs.kyori.adventure.platform.bukkit.PaperFacet$TabList;
import nexus.libs.kyori.adventure.platform.facet.Facet;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$Book;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Facet$EntitySound;
import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.platform.facet.Facet$Sound;
import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import nexus.libs.kyori.adventure.platform.facet.FacetAudience;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$ActionBar;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$ActionBarTitle;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$BossBar$Builder;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$BossBar$Builder1_9_To_1_15;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$Chat;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$TabList;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$Title;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

final class BukkitAudience
extends FacetAudience<CommandSender> {
    static final ThreadLocal<Plugin> PLUGIN = new ThreadLocal();
    private static final Function<Player, UserConnection> VIA = new BukkitFacet$ViaHook();
    private static final Collection<Facet$Chat<? extends CommandSender, ?>> CHAT = Facet.of(() -> new ViaFacet$Chat<Player>(Player.class, VIA), () -> new CraftBukkitFacet$Chat1_19_3(), () -> new CraftBukkitFacet$Chat(), () -> new BukkitFacet$Chat());
    private static final Collection<Facet$ActionBar<Player, ?>> ACTION_BAR = Facet.of(() -> new ViaFacet$ActionBarTitle<Player>(Player.class, VIA), () -> new ViaFacet$ActionBar<Player>(Player.class, VIA), () -> new CraftBukkitFacet$ActionBar_1_17(), () -> new CraftBukkitFacet$ActionBar(), () -> new CraftBukkitFacet$ActionBarLegacy());
    private static final Collection<Facet$Title<Player, ?, ?, ?>> TITLE = Facet.of(() -> new ViaFacet$Title<Player>(Player.class, VIA), () -> new CraftBukkitFacet$Title_1_17(), () -> new CraftBukkitFacet$Title());
    private static final Collection<Facet.Sound<Player, Vector>> SOUND = Facet.of(() -> new BukkitFacet$SoundWithCategory(), () -> new BukkitFacet$Sound());
    private static final Collection<Facet.EntitySound<Player, Object>> ENTITY_SOUND = Facet.of(() -> new CraftBukkitFacet$EntitySound_1_19_3(), () -> new CraftBukkitFacet$EntitySound());
    private static final Collection<Facet.Book<Player, ?, ?>> BOOK = Facet.of(() -> new CraftBukkitFacet$Book_1_20_5(), () -> new CraftBukkitFacet$BookPost1_13(), () -> new CraftBukkitFacet$Book1_13(), () -> new CraftBukkitFacet$BookPre1_13());
    private static final Collection<Facet$BossBar$Builder<Player, ?>> BOSS_BAR = Facet.of(() -> new ViaFacet$BossBar$Builder<Player>(Player.class, VIA), () -> new ViaFacet$BossBar$Builder1_9_To_1_15<Player>(Player.class, VIA), () -> new CraftBukkitFacet$BossBar$Builder(), () -> new BukkitFacet$BossBarBuilder(), () -> new CraftBukkitFacet$BossBarWither$Builder());
    private static final Collection<Facet$TabList<Player, ?>> TAB_LIST = Facet.of(() -> new ViaFacet$TabList<Player>(Player.class, VIA), () -> new PaperFacet$TabList(), () -> new CraftBukkitFacet$TabList(), () -> new BukkitFacet$TabList());
    private static final Collection<Facet.Pointers<? extends CommandSender>> POINTERS = Facet.of(() -> new BukkitFacet$CommandSenderPointers(), () -> new BukkitFacet$ConsoleCommandSenderPointers(), () -> new BukkitFacet$PlayerPointers());
    @NotNull
    private final Plugin plugin;

    BukkitAudience(@NotNull Plugin plugin, FacetAudienceProvider<?, ?> facetAudienceProvider, @NotNull Collection<CommandSender> collection) {
        super(facetAudienceProvider, collection, CHAT, ACTION_BAR, TITLE, SOUND, ENTITY_SOUND, BOOK, BOSS_BAR, TAB_LIST, POINTERS);
        this.plugin = plugin;
    }

    @Override
    public void showBossBar(@NotNull BossBar bossBar) {
        PLUGIN.set(this.plugin);
        super.showBossBar(bossBar);
        PLUGIN.set(null);
    }
}

