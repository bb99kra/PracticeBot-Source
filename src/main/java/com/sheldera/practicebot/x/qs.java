/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.generator.WorldInfo
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.qt;
import com.sheldera.practicebot.x.qu;
import com.sheldera.practicebot.x.qv;
import com.sheldera.practicebot.x.qw;
import com.sheldera.practicebot.x.qx;
import com.sheldera.practicebot.x.tj;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.wc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.generator.WorldInfo;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class qs {
    private static final int cIH = 8;
    private static final double cII = 20.0;
    private static final double cIJ = 512.0;
    private static final int cIK = 60;
    private static final int cIL = 1000000;
    private static final List<String> cIM = List.of("list", "nearby", "total", "info", "debug", "inventory", "move", "move_here", "teleport", "stop", "continue", "freeze", "unfreeze", "heal", "restart", "kill", "target", "target_clear", "give_effect", "remove_effect", "despawn");
    private static final Set<String> cIN = Set.of("move", "move_here", "stop", "continue", "freeze", "unfreeze", "heal", "restart", "kill", "target", "target_clear", "give_effect", "remove_effect", "despawn");
    private static final List<String> cIO = List.of("--type", "--template", "--world", "--state", "--target", "--page");
    private final PracticeBotPlugin cIP;

    qs(PracticeBotPlugin practiceBotPlugin) {
        this.cIP = practiceBotPlugin;
    }

    boolean f(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length < 2 || stringArray[1].equalsIgnoreCase("help")) {
            this.y(commandSender);
            return true;
        }
        return switch (stringArray[1].toLowerCase(Locale.ROOT)) {
            case "list" -> this.g(commandSender, stringArray);
            case "nearby" -> this.h(commandSender, stringArray);
            case "total" -> this.i(commandSender, stringArray);
            case "info" -> this.j(commandSender, stringArray);
            case "debug" -> this.k(commandSender, stringArray);
            case "inventory" -> this.l(commandSender, stringArray);
            case "move" -> this.m(commandSender, stringArray);
            case "move_here" -> this.n(commandSender, stringArray);
            case "teleport" -> this.o(commandSender, stringArray);
            case "stop" -> this.p(commandSender, stringArray);
            case "continue" -> this.q(commandSender, stringArray);
            case "freeze" -> this.a(commandSender, stringArray, true);
            case "unfreeze" -> this.a(commandSender, stringArray, false);
            case "heal" -> this.r(commandSender, stringArray);
            case "restart" -> this.s(commandSender, stringArray);
            case "kill" -> this.t(commandSender, stringArray);
            case "target" -> this.u(commandSender, stringArray);
            case "target_clear" -> this.v(commandSender, stringArray);
            case "give_effect" -> this.w(commandSender, stringArray);
            case "remove_effect" -> this.x(commandSender, stringArray);
            case "despawn" -> this.y(commandSender, stringArray);
            default -> {
                this.n(commandSender, nY.cK("invalid-usage.bot-admin"));
                yield true;
            }
        };
    }

    List<String> h(String[] stringArray) {
        if (stringArray.length == 2) {
            return this.a(cIM, stringArray[1]);
        }
        if (stringArray.length < 3) {
            return List.of();
        }
        String string = stringArray[1].toLowerCase(Locale.ROOT);
        if (string.equals("list")) {
            return this.i(stringArray);
        }
        if (stringArray.length == 3) {
            if (string.equals("nearby")) {
                return this.a(List.of("10", "20", "50", "100"), stringArray[2]);
            }
            if (this.dq(string)) {
                return this.f(stringArray[2], cIN.contains(string));
            }
            return List.of();
        }
        if (string.equals("move")) {
            if (stringArray.length >= 4 && stringArray.length <= 6) {
                return this.a(List.of("~", "~1", "~-1", "0"), stringArray[stringArray.length - 1]);
            }
            if (stringArray.length == 7) {
                return this.do(stringArray[6]);
            }
        }
        if (string.equals("target") && stringArray.length == 4) {
            return this.dp(stringArray[3]);
        }
        if (string.equals("give_effect")) {
            if (stringArray.length == 4) {
                return this.g(stringArray[3], false);
            }
            if (stringArray.length == 5) {
                return this.a(List.of("30", "60", "300", "infinite"), stringArray[4]);
            }
            if (stringArray.length == 6) {
                return this.a(List.of("1", "2", "3"), stringArray[5]);
            }
        }
        if (string.equals("remove_effect") && stringArray.length == 4) {
            return this.g(stringArray[3], true);
        }
        return List.of();
    }

    private List<String> i(String[] stringArray) {
        if (stringArray.length == 3) {
            ArrayList<String> arrayList = new ArrayList<String>(List.of("1", "2", "3"));
            arrayList.addAll(cIO);
            return this.a(arrayList, stringArray[2]);
        }
        String string = stringArray[stringArray.length - 2].toLowerCase(Locale.ROOT);
        String string2 = stringArray[stringArray.length - 1];
        return switch (string) {
            case "--type" -> this.a(List.of("normal", "crystal", "mace", "cart", "uhc"), string2);
            case "--template" -> this.a(this.cIP.BJ().Qy(), string2);
            case "--world" -> this.do(string2);
            case "--state" -> this.a(List.of("idle", "navigating", "follow", "random_walk", "pvp", "crystal_pvp", "mace", "cart", "uhc", "stopped", "frozen"), string2);
            case "--target" -> {
                ArrayList<String> var6_7 = new ArrayList<String>(List.of("none"));
                var6_7.addAll(Bukkit.getOnlinePlayers().stream().map(Player::getName).toList());
                yield this.a(var6_7, string2);
            }
            case "--page" -> this.a(List.of("1", "2", "3"), string2);
            default -> this.a(cIO, string2);
        };
    }

    private boolean g(CommandSender commandSender, String[] stringArray) {
        Player player;
        qv qv2;
        try {
            qv2 = qs.j(stringArray);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return this.m(commandSender, "&c" + illegalArgumentException.getMessage() + " &7Use: &6/pbadmin bot list [page] [--type value] [--template key] [--world world] [--state state] [--target player|none]");
        }
        Object object = null;
        if (qv2.GX() != null && !qv2.GX().equals("none")) {
            player = this.dm(qv2.GX());
            if (player == null) {
                return this.m(commandSender, "&cTarget filter must be an online player or 'none'.");
            }
            object = player.getUniqueId();
        }
        player = object;
        List<ud> list = this.GC().stream().filter(ud2 -> this.a((ud)ud2, qv2, (UUID)player)).toList();
        int n2 = Math.max(1, (list.size() + 8 - 1) / 8);
        int n3 = Math.min(qv2.gB(), n2);
        int n4 = Math.min((n3 - 1) * 8, list.size());
        int n5 = Math.min(n4 + 8, list.size());
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(nY.d("bot-admin.list-header", "{page}", String.valueOf(n3), "{pages}", String.valueOf(n2), "{total}", String.valueOf(list.size())));
        if (list.isEmpty()) {
            arrayList.add(nY.cL("bot-admin.none"));
        } else {
            for (ud ud3 : list.subList(n4, n5)) {
                String string = this.cIP.BE().y(ud3);
                nM nM2 = ud3.ah(nM.class);
                arrayList.add(nY.e("bot-admin.list-entry", "{bot}", this.al(ud3), "{type}", nM2 == null ? "UNKNOWN" : nM2.tp().name(), "{template}", string == null ? "-" : string));
            }
        }
        this.a(commandSender, arrayList);
        return true;
    }

    private boolean a(ud ud2, qv qv2, UUID uUID) {
        UUID uUID2;
        nM nM2 = ud2.ah(nM.class);
        if (qv2.GW() != null && (nM2 == null || nM2.tp() != qv2.GW())) {
            return false;
        }
        String string = this.cIP.BE().y(ud2);
        if (!(qv2.GF() == null || string != null && string.equalsIgnoreCase(qv2.GF()))) {
            return false;
        }
        if (qv2.GV() != null) {
            World world;
            uUID2 = this.cIP.BE().i(ud2);
            World world2 = world = uUID2 == null ? null : Bukkit.getWorld((UUID)uUID2);
            if (world == null || !world.getName().equalsIgnoreCase(qv2.GV())) {
                return false;
            }
        }
        if (qv2.GE() != null && !this.a(nM2, ud2).equalsIgnoreCase(qv2.GE())) {
            return false;
        }
        if (qv2.GX() != null) {
            UUID uUID3 = uUID2 = nM2 == null ? null : nM2.tG();
            if (qv2.GX().equals("none")) {
                return uUID2 == null;
            }
            return uUID != null && uUID.equals(uUID2);
        }
        return true;
    }

    private boolean h(CommandSender commandSender, String[] stringArray) {
        if (!(commandSender instanceof Player)) {
            return this.z(commandSender);
        }
        Player player = (Player)commandSender;
        if (stringArray.length > 3) {
            return this.m(commandSender, "&eUsage: &6/pbadmin bot nearby [radius]");
        }
        Double d2 = stringArray.length == 3 ? this.du(stringArray[2]) : 20.0;
        if (d2 == null || d2 <= 0.0 || d2 > 512.0) {
            return this.m(commandSender, "&cRadius must be between 0 and 512 blocks.");
        }
        Location location = player.getLocation().clone();
        List<ud> list = this.GC();
        if (list.isEmpty()) {
            this.n(commandSender, nY.d("bot-admin.nearby-none", "{radius}", this.ah(d2)));
            return true;
        }
        List<qx> list2 = Collections.synchronizedList(new ArrayList());
        AtomicInteger atomicInteger = new AtomicInteger(list.size());
        for (ud ud2 : list) {
            Player player2 = this.ak(ud2);
            if (player2 == null) {
                this.a(commandSender, (double)d2, list2, atomicInteger);
                continue;
            }
            Runnable runnable = () -> this.a(commandSender, (double)d2, list2, atomicInteger);
            this.cIP.BD().b((Entity)player2, () -> {
                try {
                    double d3;
                    if (this.h(ud2, player2) && player2.getWorld().getUID().equals(location.getWorld().getUID()) && (d3 = player2.getLocation().distanceSquared(location)) <= d2 * d2) {
                        list2.add(new qx(ud2.mY(), this.al(ud2), Math.sqrt(d3)));
                    }
                }
                finally {
                    runnable.run();
                }
            }, runnable);
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(CommandSender commandSender, double d2, List<qx> list, AtomicInteger atomicInteger) {
        List<qx> list2;
        if (atomicInteger.decrementAndGet() != 0) {
            return;
        }
        List<qx> list3 = list;
        synchronized (list3) {
            list2 = list.stream().sorted(Comparator.comparingDouble(qx::cZ)).toList();
        }
        list3 = new ArrayList<qx>();
        list3.add((qx)((Object)nY.d("bot-admin.nearby-header", "{radius}", this.ah(d2), "{count}", String.valueOf(list2.size()))));
        if (list2.isEmpty()) {
            list3.add((qx)((Object)nY.cL("bot-admin.none")));
        } else {
            for (qx qx2 : list2) {
                list3.add((qx)((Object)nY.e("bot-admin.nearby-entry", "{bot}", qx2.GD(), "{distance}", this.ah(qx2.cZ()))));
            }
        }
        this.a(commandSender, list3);
    }

    private boolean i(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length != 2) {
            return this.m(commandSender, "&eUsage: &6/pbadmin bot total");
        }
        this.n(commandSender, nY.d("bot-admin.total", "{count}", String.valueOf(this.cIP.BE().Cp().size())));
        return true;
    }

    private boolean j(CommandSender commandSender, String[] stringArray) {
        ud ud2 = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot info <id>");
        if (ud2 == null) {
            return true;
        }
        Player player = this.a(commandSender, ud2);
        if (player == null) {
            return true;
        }
        this.cIP.BD().b((Entity)player, () -> {
            if (!this.h(ud2, player)) {
                this.c(commandSender, ud2.mY());
                return;
            }
            nM nM2 = ud2.ah(nM.class);
            Location location = player.getLocation();
            AttributeInstance attributeInstance = player.getAttribute(Attribute.MAX_HEALTH);
            qu qu2 = new qu(this.al(ud2), nM2 == null ? "UNKNOWN" : nM2.tp().name(), this.cIP.BE().y(ud2), nM2 == null ? null : nM2.tE(), nM2 == null ? null : nM2.tG(), player.getHealth(), attributeInstance == null ? player.getMaxHealth() : attributeInstance.getValue(), location.getWorld().getName(), location.getX(), location.getY(), location.getZ(), this.a(nM2, ud2), nM2 != null && nM2.uc());
            this.a(commandSender, qu2);
        }, () -> this.c(commandSender, ud2.mY()));
        return true;
    }

    private void a(CommandSender commandSender, qu qu2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(nY.d("bot-admin.info-header", "{bot}", qu2.GD()));
        arrayList.add(nY.e("bot-admin.info-type", "{type}", qu2.fX(), "{template}", this.dk(qu2.GF())));
        arrayList.add(nY.e("bot-admin.info-owner", "{owner}", this.ai(qu2.GT()), "{target}", this.ai(qu2.GI())));
        arrayList.add(nY.e("bot-admin.info-health", "{health}", this.ah(qu2.En()), "{max}", this.ah(qu2.GU())));
        arrayList.add(nY.e("bot-admin.info-location", "{world}", qu2.GV(), "{x}", this.ah(qu2.x()), "{y}", this.ah(qu2.y()), "{z}", this.ah(qu2.z())));
        arrayList.add(nY.e("bot-admin.info-state", "{state}", qu2.GE(), "{frozen}", qu2.frozen() ? "yes" : "no"));
        this.a(commandSender, arrayList);
    }

    private boolean k(CommandSender commandSender, String[] stringArray) {
        ud ud2 = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot debug <id>");
        if (ud2 == null) {
            return true;
        }
        Player player = this.a(commandSender, ud2);
        if (player == null) {
            return true;
        }
        this.cIP.BD().b((Entity)player, () -> {
            Player player2;
            if (!this.h(ud2, player)) {
                this.c(commandSender, ud2.mY());
                return;
            }
            nM nM2 = ud2.ah(nM.class);
            if (nM2 == null) {
                this.c(commandSender, ud2.mY());
                return;
            }
            long l2 = System.currentTimeMillis();
            Location location = player.getLocation().clone();
            qt qt2 = new qt(this.al(ud2), this.a(nM2, ud2), nM2.tp().name(), this.cIP.BE().y(ud2), ud2.NX().isNavigating(), nM2.ud(), nM2.uc(), nM2.tG(), location, player.isOnGround(), player.isInWater(), player.isSwimming(), player.isGliding(), player.getVelocity().length(), nM2.cdG, nM2.an(l2), nM2.ceg, nM2.wH(), nM2.cfn, Math.max(0L, l2 - nM2.cdA), nM2.ag(l2));
            Player player3 = player2 = qt2.GI() == null ? null : Bukkit.getPlayer((UUID)qt2.GI());
            if (player2 == null) {
                this.a(commandSender, qt2, "-");
                return;
            }
            this.cIP.BD().b((Entity)player2, () -> {
                Location location2 = player2.getLocation();
                String string = location2.getWorld().getUID().equals(location.getWorld().getUID()) ? this.ah(Math.sqrt(location2.distanceSquared(location))) : "different world";
                this.a(commandSender, qt2, player2.getName() + " / " + string + " blocks");
            }, () -> this.a(commandSender, qt2, player2.getName() + " / unavailable"));
        }, () -> this.c(commandSender, ud2.mY()));
        return true;
    }

    private void a(CommandSender commandSender, qt qt2, String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(nY.d("bot-admin.debug-header", "{bot}", qt2.GD()));
        arrayList.add(nY.e("bot-admin.debug-mode", "{type}", qt2.fX(), "{template}", this.dk(qt2.GF()), "{state}", qt2.GE()));
        arrayList.add(nY.e("bot-admin.debug-control", "{navigating}", this.F(qt2.GG()), "{stopped}", this.F(qt2.GH()), "{frozen}", this.F(qt2.frozen())));
        arrayList.add(nY.e("bot-admin.debug-target", "{target}", string));
        arrayList.add(nY.e("bot-admin.debug-physics", "{ground}", this.F(qt2.Ga()), "{water}", this.F(qt2.GJ()), "{swimming}", this.F(qt2.GK()), "{gliding}", this.F(qt2.GL()), "{speed}", this.ah(qt2.GM())));
        arrayList.add(nY.e("bot-admin.debug-combat", "{blocking}", this.F(qt2.GN()), "{knockback}", this.F(qt2.GO()), "{crit}", this.F(qt2.GP()), "{consumable}", this.F(qt2.GQ())));
        arrayList.add(nY.e("bot-admin.debug-timing", "{attack_ms}", String.valueOf(qt2.GS()), "{warmup}", String.valueOf(qt2.warmupTicks()), "{stuck}", String.valueOf(qt2.GR())));
        this.a(commandSender, arrayList);
    }

    private boolean l(CommandSender commandSender, String[] stringArray) {
        if (!(commandSender instanceof Player)) {
            return this.z(commandSender);
        }
        Player player = (Player)commandSender;
        ud ud2 = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot inventory <id>");
        if (ud2 == null) {
            return true;
        }
        Player player2 = this.a(commandSender, ud2);
        if (player2 == null) {
            return true;
        }
        this.cIP.BD().b((Entity)player2, () -> {
            if (!this.h(ud2, player2)) {
                this.c(commandSender, ud2.mY());
                return;
            }
            qw qw2 = new qw(ud2.mY(), this.cIP.BE().k(ud2), this.d(player2.getInventory().getStorageContents()), this.d(player2.getInventory().getArmorContents()), this.x(player2.getInventory().getItemInOffHand()));
            this.cIP.BD().c((Entity)player, () -> this.a(player, qw2));
        }, () -> this.c(commandSender, ud2.mY()));
        return true;
    }

    private void a(Player player, qw qw2) {
        if (!player.isOnline()) {
            return;
        }
        String string = wc.K(qw2.name());
        String string2 = wc.cO("&8Bot Inventory: &f#" + qw2.id() + " " + string);
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new tj(qw2.id()), (int)54, (String)string2);
        ItemStack[] itemStackArray = qw2.GY();
        for (int i2 = 0; i2 < Math.min(36, itemStackArray.length); ++i2) {
            inventory.setItem(i2, this.x(itemStackArray[i2]));
        }
        ItemStack itemStack = this.b(Material.GRAY_STAINED_GLASS_PANE, "&8Armor / Offhand");
        for (int i3 = 36; i3 < 45; ++i3) {
            inventory.setItem(i3, itemStack.clone());
        }
        ItemStack[] itemStackArray2 = qw2.GZ();
        for (int i4 = 0; i4 < Math.min(4, itemStackArray2.length); ++i4) {
            inventory.setItem(45 + i4, this.x(itemStackArray2[i4]));
        }
        inventory.setItem(50, this.x(qw2.Ha()));
        inventory.setItem(53, this.b(Material.PAPER, "&aRead-only inventory snapshot"));
        player.openInventory(inventory);
    }

    private boolean m(CommandSender commandSender, String[] stringArray) {
        World world;
        List<ud> list = this.a(commandSender, stringArray, -1, "&eUsage: &6/pbadmin bot move <id|*> <x> <y> <z> [world]", true);
        if (list == null) {
            return true;
        }
        if (stringArray.length != 6 && stringArray.length != 7) {
            return this.m(commandSender, "&eUsage: &6/pbadmin bot move <id|*> <x> <y> <z> [world]");
        }
        World world2 = world = stringArray.length == 7 ? this.dl(stringArray[6]) : null;
        if (stringArray.length == 7 && world == null) {
            this.n(commandSender, nY.d("bot-admin.world-not-found", "{world}", stringArray[6]));
            return true;
        }
        for (ud ud2 : list) {
            Player player = this.a(commandSender, ud2);
            if (player == null) continue;
            this.cIP.BD().b((Entity)player, () -> {
                if (!this.h(ud2, player)) {
                    this.c(commandSender, ud2.mY());
                    return;
                }
                Location location = player.getLocation();
                Double d2 = qs.i(stringArray[3], location.getX());
                Double d3 = qs.i(stringArray[4], location.getY());
                Double d4 = qs.i(stringArray[5], location.getZ());
                if (d2 == null || d3 == null || d4 == null) {
                    this.m(commandSender, "&cCoordinates must be finite numbers or relative values such as ~ or ~2.5.");
                    return;
                }
                World world2 = world == null ? location.getWorld() : world;
                Location location2 = new Location(world2, d2.doubleValue(), d3.doubleValue(), d4.doubleValue(), location.getYaw(), location.getPitch());
                this.a(commandSender, ud2, player, location2);
            }, () -> this.c(commandSender, ud2.mY()));
        }
        return true;
    }

    private boolean n(CommandSender commandSender, String[] stringArray) {
        if (!(commandSender instanceof Player)) {
            return this.z(commandSender);
        }
        Player player = (Player)commandSender;
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot move_here <id|*>", true);
        if (list == null) {
            return true;
        }
        Location location = player.getLocation().clone();
        for (ud ud2 : list) {
            Player player2 = this.a(commandSender, ud2);
            if (player2 == null) continue;
            this.cIP.BD().b((Entity)player2, () -> this.a(commandSender, ud2, player2, location.clone()), () -> this.c(commandSender, ud2.mY()));
        }
        return true;
    }

    private void a(CommandSender commandSender, ud ud2, Player player, Location location) {
        Location location2;
        if (!this.h(ud2, player)) {
            this.c(commandSender, ud2.mY());
            return;
        }
        ud2.NX().cancelNavigation();
        player.setVelocity(new Vector());
        player.setFallDistance(0.0f);
        nM nM2 = ud2.ah(nM.class);
        Location location3 = location2 = nM2 != null && nM2.uc() ? nM2.wV() : null;
        if (nM2 != null && nM2.uc()) {
            nM2.y(location);
        }
        player.teleportAsync(location).whenComplete((bl2, throwable) -> {
            if (throwable != null || !Boolean.TRUE.equals(bl2)) {
                if (nM2 != null && nM2.uc()) {
                    this.cIP.BD().c((Entity)player, () -> {
                        if (location2 == null) {
                            nM2.wW();
                        } else {
                            nM2.y(location2);
                        }
                    });
                }
                this.n(commandSender, nY.d("bot-admin.teleport-failed", "{bot}", this.al(ud2)));
                return;
            }
            this.n(commandSender, nY.d("bot-admin.moved", "{bot}", this.al(ud2), "{world}", location.getWorld().getName(), "{x}", this.ah(location.getX()), "{y}", this.ah(location.getY()), "{z}", this.ah(location.getZ())));
        });
    }

    private boolean o(CommandSender commandSender, String[] stringArray) {
        if (!(commandSender instanceof Player)) {
            return this.z(commandSender);
        }
        Player player = (Player)commandSender;
        ud ud2 = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot teleport <id>");
        if (ud2 == null) {
            return true;
        }
        Player player2 = this.a(commandSender, ud2);
        if (player2 == null) {
            return true;
        }
        float f2 = player.getLocation().getYaw();
        float f3 = player.getLocation().getPitch();
        this.cIP.BD().b((Entity)player2, () -> {
            if (!this.h(ud2, player2)) {
                this.c(commandSender, ud2.mY());
                return;
            }
            Location location = player2.getLocation().clone();
            location.setYaw(f2);
            location.setPitch(f3);
            this.cIP.BD().c((Entity)player, () -> player.teleportAsync(location).whenComplete((bl2, throwable) -> {
                if (throwable != null || !Boolean.TRUE.equals(bl2)) {
                    this.n(commandSender, nY.d("bot-admin.teleport-failed", "{bot}", this.al(ud2)));
                } else {
                    this.n(commandSender, nY.d("bot-admin.teleported", "{bot}", this.al(ud2)));
                }
            }));
        }, () -> this.c(commandSender, ud2.mY()));
        return true;
    }

    private boolean p(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot stop <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                nM nM2 = ud2.ah(nM.class);
                if (nM2 == null) {
                    this.c(commandSender, ud2.mY());
                    return;
                }
                nM2.bj(true);
                this.cIP.BF().e(ud2, (Player)player, nM2);
                this.n(commandSender, nY.d("bot-admin.stopped", "{bot}", this.al(ud2), "{id}", String.valueOf(ud2.mY())));
            });
        }
        return true;
    }

    private boolean q(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot continue <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                nM nM2 = ud2.ah(nM.class);
                if (nM2 == null) {
                    this.c(commandSender, ud2.mY());
                    return;
                }
                nM2.bj(false);
                this.cIP.BE().b(ud2, nM2);
                this.cIP.BF().ag(ud2);
                this.n(commandSender, nY.d("bot-admin.continued", "{bot}", this.al(ud2)));
            });
        }
        return true;
    }

    private boolean a(CommandSender commandSender, String[] stringArray, boolean bl2) {
        List<ud> list = this.a(commandSender, stringArray, 3, bl2 ? "&eUsage: &6/pbadmin bot freeze <id|*>" : "&eUsage: &6/pbadmin bot unfreeze <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                nM nM2 = ud2.ah(nM.class);
                if (nM2 == null) {
                    this.c(commandSender, ud2.mY());
                    return;
                }
                nM2.bi(bl2);
                if (bl2) {
                    nM2.y(player.getLocation());
                    this.cIP.BF().e(ud2, (Player)player, nM2);
                    player.setGravity(false);
                    player.setVelocity(new Vector());
                } else {
                    player.setGravity(true);
                    this.cIP.BE().b(ud2, nM2);
                }
                this.n(commandSender, nY.d(bl2 ? "bot-admin.frozen" : "bot-admin.unfrozen", "{bot}", this.al(ud2)));
            });
        }
        return true;
    }

    private boolean r(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot heal <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                AttributeInstance attributeInstance = player.getAttribute(Attribute.MAX_HEALTH);
                player.setHealth(attributeInstance == null ? player.getMaxHealth() : attributeInstance.getValue());
                player.setFireTicks(0);
                this.n(commandSender, nY.d("bot-admin.healed", "{bot}", this.al(ud2)));
            });
        }
        return true;
    }

    private boolean s(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot restart <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                if (this.cIP.BE().j(ud2)) {
                    this.n(commandSender, nY.d("bot-admin.restarted", "{bot}", this.al(ud2)));
                } else {
                    this.c(commandSender, ud2.mY());
                }
            });
        }
        return true;
    }

    private boolean t(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot kill <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                String string = this.al(ud2);
                player.setHealth(0.0);
                this.n(commandSender, nY.d("bot-admin.killed", "{bot}", string));
            });
        }
        return true;
    }

    private boolean u(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 4, "&eUsage: &6/pbadmin bot target <id|*> <player>", true);
        if (list == null) {
            return true;
        }
        Player player = this.dm(stringArray[3]);
        if (player == null) {
            this.n(commandSender, nY.d("bot-admin.player-not-found", "{player}", stringArray[3]));
            return true;
        }
        for (ud ud2 : list) {
            Player player2 = this.a(commandSender, ud2);
            if (player2 == null) continue;
            if (player2.getUniqueId().equals(player.getUniqueId())) {
                this.m(commandSender, "&c" + this.al(ud2) + " cannot target itself.");
                continue;
            }
            boolean bl2 = this.cIP.BE().a(ud2, player.getUniqueId(), PracticeBotTargetChangeCause.API);
            if (bl2) {
                this.n(commandSender, nY.d("bot-admin.target-set", "{bot}", this.al(ud2), "{target}", player.getName()));
                continue;
            }
            this.c(commandSender, ud2.mY());
        }
        return true;
    }

    private boolean v(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot target_clear <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            if (this.cIP.BE().a(ud2, null, PracticeBotTargetChangeCause.API)) {
                this.n(commandSender, nY.d("bot-admin.target-cleared", "{bot}", this.al(ud2)));
                continue;
            }
            this.c(commandSender, ud2.mY());
        }
        return true;
    }

    private boolean w(CommandSender commandSender, String[] stringArray) {
        Integer n2;
        List<ud> list = this.a(commandSender, stringArray, -1, "&eUsage: &6/pbadmin bot give_effect <id|*> <effect> [seconds|infinite] [level]", true);
        if (list == null) {
            return true;
        }
        if (stringArray.length < 4 || stringArray.length > 6) {
            return this.m(commandSender, "&eUsage: &6/pbadmin bot give_effect <id|*> <effect> [seconds|infinite] [level]");
        }
        PotionEffectType potionEffectType = this.dn(stringArray[3]);
        if (potionEffectType == null) {
            this.n(commandSender, nY.d("bot-admin.effect-not-found", "{effect}", stringArray[3]));
            return true;
        }
        Integer n3 = stringArray.length >= 5 ? qs.dv(stringArray[4]) : Integer.valueOf(1200);
        Integer n4 = n2 = stringArray.length >= 6 ? qs.dt(stringArray[5]) : Integer.valueOf(1);
        if (n3 == null || n2 == null || n2 > 256) {
            return this.m(commandSender, "&cUse a duration of 1-1000000 seconds (or infinite) and a level of 1-256.");
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                player.addPotionEffect(new PotionEffect(potionEffectType, n3.intValue(), n2 - 1, false, true, true), true);
                this.n(commandSender, nY.d("bot-admin.effect-given", "{bot}", this.al(ud2), "{effect}", this.e(potionEffectType), "{level}", String.valueOf(n2)));
            });
        }
        return true;
    }

    private boolean x(CommandSender commandSender, String[] stringArray) {
        PotionEffectType potionEffectType;
        List<ud> list = this.a(commandSender, stringArray, 4, "&eUsage: &6/pbadmin bot remove_effect <id|*> <effect|all>", true);
        if (list == null) {
            return true;
        }
        boolean bl2 = stringArray[3].equalsIgnoreCase("all");
        PotionEffectType potionEffectType2 = potionEffectType = bl2 ? null : this.dn(stringArray[3]);
        if (!bl2 && potionEffectType == null) {
            this.n(commandSender, nY.d("bot-admin.effect-not-found", "{effect}", stringArray[3]));
            return true;
        }
        for (ud ud2 : list) {
            this.a(commandSender, ud2, (Player player) -> {
                if (bl2) {
                    List list = List.copyOf(player.getActivePotionEffects());
                    list.forEach(potionEffect -> player.removePotionEffect(potionEffect.getType()));
                } else {
                    player.removePotionEffect(potionEffectType);
                }
                this.n(commandSender, nY.d("bot-admin.effect-removed", "{bot}", this.al(ud2), "{effect}", bl2 ? "all" : this.e(potionEffectType)));
            });
        }
        return true;
    }

    private boolean y(CommandSender commandSender, String[] stringArray) {
        List<ud> list = this.a(commandSender, stringArray, 3, "&eUsage: &6/pbadmin bot despawn <id|*>", true);
        if (list == null) {
            return true;
        }
        for (ud ud2 : list) {
            String string = this.al(ud2);
            if (this.cIP.BE().a(ud2, oi.MANUAL)) {
                this.n(commandSender, nY.d("bot-admin.despawned", "{bot}", string));
                continue;
            }
            this.c(commandSender, ud2.mY());
        }
        return true;
    }

    private void a(CommandSender commandSender, ud ud2, Consumer<Player> consumer) {
        Player player = this.a(commandSender, ud2);
        if (player == null) {
            return;
        }
        this.cIP.BD().b((Entity)player, () -> {
            if (!this.h(ud2, player)) {
                this.c(commandSender, ud2.mY());
                return;
            }
            consumer.accept(player);
        }, () -> this.c(commandSender, ud2.mY()));
    }

    private ud a(CommandSender commandSender, String[] stringArray, int n2, String string) {
        if (n2 >= 0 && stringArray.length != n2 || stringArray.length < 3) {
            this.m(commandSender, string);
            return null;
        }
        Integer n3 = qs.ds(stringArray[2]);
        if (n3 == null) {
            this.m(commandSender, "&cBot ID must be a whole number. Use &6/pbadmin bot list&c.");
            return null;
        }
        ud ud2 = this.cIP.BE().cm(n3);
        if (ud2 == null) {
            this.c(commandSender, n3);
            return null;
        }
        return ud2;
    }

    private List<ud> a(CommandSender commandSender, String[] stringArray, int n2, String string, boolean bl2) {
        if (n2 >= 0 && stringArray.length != n2 || stringArray.length < 3) {
            this.m(commandSender, string);
            return null;
        }
        if (stringArray[2].equals("*")) {
            if (!bl2) {
                this.m(commandSender, string);
                return null;
            }
            List<ud> list = this.GC();
            if (list.isEmpty()) {
                this.n(commandSender, nY.cK("bot-admin.none"));
            }
            return list;
        }
        Integer n3 = qs.ds(stringArray[2]);
        if (n3 == null) {
            this.m(commandSender, "&cBot ID must be a whole number or * for all supported actions. Use &6/pbadmin bot list&c.");
            return null;
        }
        ud ud2 = this.cIP.BE().cm(n3);
        if (ud2 == null) {
            this.c(commandSender, n3);
            return null;
        }
        return List.of(ud2);
    }

    private Player a(CommandSender commandSender, ud ud2) {
        Player player = this.ak(ud2);
        if (player == null) {
            this.c(commandSender, ud2.mY());
        }
        return player;
    }

    private Player ak(ud ud2) {
        Player player;
        Entity entity;
        return ud2 != null && ud2.nv() && (entity = ud2.jw()) instanceof Player ? (player = (Player)entity) : null;
    }

    private boolean h(ud ud2, Player player) {
        return ud2 != null && player != null && player.isValid() && ud2.nv() && ud2.jw() == player && this.cIP.BE().h(ud2);
    }

    private void y(CommandSender commandSender) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(nY.cK("bot-admin.help-header"));
        arrayList.addAll(nY.cM("bot-admin.help-lines"));
        this.a(commandSender, arrayList);
    }

    private boolean m(CommandSender commandSender, String string) {
        this.n(commandSender, wc.cO(nY.Ax() + string));
        return true;
    }

    private boolean z(CommandSender commandSender) {
        this.n(commandSender, nY.cL("player-only"));
        return true;
    }

    private void c(CommandSender commandSender, int n2) {
        this.n(commandSender, nY.d("bot-admin.not-found", "{id}", String.valueOf(n2)));
    }

    private void n(CommandSender commandSender, String string) {
        this.a(commandSender, List.of(string));
    }

    private void a(CommandSender commandSender, List<String> list) {
        Runnable runnable = () -> list.forEach(arg_0 -> ((CommandSender)commandSender).sendMessage(arg_0));
        if (commandSender instanceof Player) {
            Player player = (Player)commandSender;
            this.cIP.BD().c((Entity)player, runnable);
        } else {
            runnable.run();
        }
    }

    private List<ud> GC() {
        return this.cIP.BE().Cp().stream().sorted(Comparator.comparingInt(ud::mY)).toList();
    }

    private String al(ud ud2) {
        return "#" + ud2.mY() + " (" + this.cIP.BE().k(ud2) + ")";
    }

    private String a(nM nM2, ud ud2) {
        if (nM2 == null) {
            return "UNKNOWN";
        }
        if (nM2.uc()) {
            return "FROZEN";
        }
        if (nM2.ud()) {
            return "STOPPED";
        }
        if (nM2.us()) {
            return "MACE";
        }
        if (nM2.ut()) {
            return "CART";
        }
        if (nM2.uu()) {
            return "UHC";
        }
        if (nM2.wP()) {
            return "CRYSTAL_PVP";
        }
        if (nM2.tO()) {
            return "PVP";
        }
        if (ud2.NX().isNavigating()) {
            return "NAVIGATING";
        }
        if (nM2.tX()) {
            return "FOLLOW";
        }
        if (nM2.tY()) {
            return "RANDOM_WALK";
        }
        return "IDLE";
    }

    private String ai(UUID uUID) {
        if (uUID == null) {
            return "-";
        }
        Player player = Bukkit.getPlayer((UUID)uUID);
        return player == null ? uUID.toString() : player.getName();
    }

    private String dk(String string) {
        return string == null || string.isBlank() ? "-" : string;
    }

    private World dl(String string) {
        World world2 = Bukkit.getWorld((String)string);
        if (world2 != null) {
            return world2;
        }
        return Bukkit.getWorlds().stream().filter(world -> world.getName().equalsIgnoreCase(string)).findFirst().orElse(null);
    }

    private Player dm(String string) {
        Player player2 = Bukkit.getPlayerExact((String)string);
        if (player2 != null) {
            return player2;
        }
        return Bukkit.getOnlinePlayers().stream().filter(player -> player.getName().equalsIgnoreCase(string)).findFirst().orElse(null);
    }

    private PotionEffectType dn(String string) {
        if (string == null || string.isBlank()) {
            return null;
        }
        String string2 = string.toLowerCase(Locale.ROOT).replace("minecraft:", "").replace('-', '_').replace(' ', '_');
        PotionEffectType potionEffectType = PotionEffectType.getByKey((NamespacedKey)NamespacedKey.minecraft((String)string2));
        return potionEffectType != null ? potionEffectType : PotionEffectType.getByName((String)string2.toUpperCase(Locale.ROOT));
    }

    private String e(PotionEffectType potionEffectType) {
        return potionEffectType == null ? "unknown" : potionEffectType.getKey().getKey();
    }

    private List<String> f(String string, boolean bl2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (bl2) {
            arrayList.add("*");
        }
        this.GC().stream().map(this::am).forEach(arrayList::add);
        return this.a(arrayList, string);
    }

    private String am(ud ud2) {
        String string = wc.K(this.cIP.BE().k(ud2));
        if (string == null || string.isBlank()) {
            string = "Bot";
        }
        string = string.trim().replaceAll("\\s+", "_");
        return ud2.mY() + "(" + string + ")";
    }

    private List<String> do(String string) {
        return this.a(Bukkit.getWorlds().stream().map(WorldInfo::getName).toList(), string);
    }

    private List<String> dp(String string) {
        return this.a(Bukkit.getOnlinePlayers().stream().map(Player::getName).toList(), string);
    }

    private List<String> g(String string, boolean bl2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (bl2) {
            arrayList.add("all");
        }
        Arrays.stream(PotionEffectType.values()).filter(Objects::nonNull).map(this::e).distinct().sorted().forEach(arrayList::add);
        return this.a(arrayList, string);
    }

    private List<String> a(Collection<String> collection, String string) {
        String string3 = string == null ? "" : string.toLowerCase(Locale.ROOT);
        return collection.stream().filter(string2 -> string2.toLowerCase(Locale.ROOT).startsWith(string3)).toList();
    }

    private boolean dq(String string) {
        return !string.equals("list") && !string.equals("nearby") && !string.equals("total") && !string.equals("help");
    }

    static qv j(String[] stringArray) {
        int n2 = 1;
        nN nN2 = null;
        String string = null;
        String string2 = null;
        String string3 = null;
        String string4 = null;
        boolean bl2 = false;
        block16: for (int i2 = 2; i2 < stringArray.length; ++i2) {
            String string5;
            Object object;
            String string6 = stringArray[i2];
            if (!string6.startsWith("--") && !bl2) {
                object = qs.dt(string6);
                if (object == null) {
                    throw new IllegalArgumentException("Page must be a positive whole number.");
                }
                n2 = (Integer)object;
                bl2 = true;
                continue;
            }
            object = string6.toLowerCase(Locale.ROOT);
            if (!cIO.contains(object) || i2 + 1 >= stringArray.length) {
                throw new IllegalArgumentException("Unknown or incomplete list filter: " + string6);
            }
            if ((string5 = stringArray[++i2].trim()).isEmpty()) {
                throw new IllegalArgumentException("A list filter value cannot be empty.");
            }
            switch (object) {
                case "--page": {
                    Integer n3 = qs.dt(string5);
                    if (n3 == null) {
                        throw new IllegalArgumentException("Page must be a positive whole number.");
                    }
                    n2 = n3;
                    continue block16;
                }
                case "--type": {
                    nN2 = qs.dr(string5);
                    if (nN2 != null) continue block16;
                    throw new IllegalArgumentException("Unknown bot type: " + string5);
                }
                case "--template": {
                    string = string5.toLowerCase(Locale.ROOT);
                    continue block16;
                }
                case "--world": {
                    string2 = string5;
                    continue block16;
                }
                case "--state": {
                    string3 = string5.toUpperCase(Locale.ROOT);
                    continue block16;
                }
                case "--target": {
                    string4 = string5.toLowerCase(Locale.ROOT);
                    continue block16;
                }
                default: {
                    throw new IllegalArgumentException("Unknown list filter: " + string6);
                }
            }
        }
        return new qv(n2, nN2, string, string2, string3, string4);
    }

    private static nN dr(String string) {
        if (string == null) {
            return null;
        }
        return switch (string.trim().toLowerCase(Locale.ROOT)) {
            case "normal" -> nN.NORMAL;
            case "crystal", "cpvp", "crystal_pvp" -> nN.CPVP;
            case "mace" -> nN.MACE;
            case "cart" -> nN.CART;
            case "uhc" -> nN.UHC;
            case "dummy" -> nN.DUMMY;
            default -> null;
        };
    }

    static Integer ds(String string) {
        int n2;
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.startsWith("#")) {
            string2 = string2.substring(1);
        }
        for (n2 = 0; n2 < string2.length() && Character.isDigit(string2.charAt(n2)); ++n2) {
        }
        if (n2 == 0) {
            return null;
        }
        try {
            int n3 = Integer.parseInt(string2.substring(0, n2));
            return n3 >= 0 ? Integer.valueOf(n3) : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    static Double i(String string, double d2) {
        if (string == null || string.isBlank()) {
            return null;
        }
        try {
            double d3 = string.charAt(0) == '~' ? d2 + (string.length() == 1 ? 0.0 : Double.parseDouble(string.substring(1))) : Double.parseDouble(string);
            return Double.isFinite(d3) ? Double.valueOf(d3) : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    static Integer dt(String string) {
        try {
            int n2 = Integer.parseInt(string);
            return n2 > 0 ? Integer.valueOf(n2) : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private Double du(String string) {
        try {
            double d2 = Double.parseDouble(string);
            return Double.isFinite(d2) ? Double.valueOf(d2) : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    static Integer dv(String string) {
        if (string.equalsIgnoreCase("infinite") || string.equalsIgnoreCase("permanent")) {
            return -1;
        }
        Integer n2 = qs.dt(string);
        return n2 == null || n2 > 1000000 ? null : Integer.valueOf(n2 * 20);
    }

    private String ah(double d2) {
        return String.format(Locale.US, "%.1f", d2);
    }

    private String F(boolean bl2) {
        return bl2 ? "yes" : "no";
    }

    private ItemStack[] d(ItemStack[] itemStackArray) {
        if (itemStackArray == null) {
            return new ItemStack[0];
        }
        ItemStack[] itemStackArray2 = new ItemStack[itemStackArray.length];
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            itemStackArray2[i2] = this.x(itemStackArray[i2]);
        }
        return itemStackArray2;
    }

    private ItemStack x(ItemStack itemStack) {
        return itemStack == null || itemStack.getType().isAir() ? null : itemStack.clone();
    }

    private ItemStack b(Material material, String string) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(wc.cO(string));
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }
}

