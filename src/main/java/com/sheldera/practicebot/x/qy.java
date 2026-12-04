/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Chunk
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.generator.WorldInfo
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.qA;
import com.sheldera.practicebot.x.qz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.generator.WorldInfo;

final class qy {
    private static final long cJM = 30000L;
    private final PracticeBotPlugin cJN;
    private final Map<String, qA> cJO = new ConcurrentHashMap<String, qA>();

    qy(PracticeBotPlugin practiceBotPlugin) {
        this.cJN = practiceBotPlugin;
    }

    boolean f(CommandSender commandSender, String[] stringArray) {
        World world;
        if (stringArray.length > 3) {
            return this.ab(commandSender);
        }
        boolean bl2 = false;
        String string = null;
        for (int i2 = 1; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].equalsIgnoreCase("confirm")) {
                bl2 = true;
                continue;
            }
            if (string == null) {
                string = stringArray[i2];
                continue;
            }
            return this.ab(commandSender);
        }
        World world2 = world = string == null ? null : this.dl(string);
        if (string != null && world == null) {
            commandSender.sendMessage(nY.d("cleanup-admin.world-not-found", "{world}", string));
            return true;
        }
        String string2 = world == null ? "*" : world.getUID().toString();
        String string3 = this.aa(commandSender);
        if (!bl2) {
            this.a(commandSender, world, false, qz2 -> {
                if (qz2.Hb() > 0) {
                    this.cJO.put(string3, new qA(string2, System.currentTimeMillis() + 30000L));
                } else {
                    this.cJO.remove(string3);
                }
                commandSender.sendMessage(nY.d("cleanup-admin.scan", "{scope}", this.h(world), "{npcs}", String.valueOf(qz2.Hc()), "{nameplates}", String.valueOf(qz2.Hd())));
                if (qz2.Hb() > 0) {
                    commandSender.sendMessage(nY.d("cleanup-admin.confirm", new String[]{"{command}", world == null ? "/pbadmin cleanup confirm" : "/pbadmin cleanup " + world.getName() + " confirm"}));
                }
            });
            return true;
        }
        qA qA2 = this.cJO.remove(string3);
        if (qA2 == null || qA2.Fp() < System.currentTimeMillis() || !qA2.He().equals(string2)) {
            commandSender.sendMessage(nY.cK("cleanup-admin.expired"));
            return true;
        }
        this.a(commandSender, world, true, qz2 -> commandSender.sendMessage(nY.d("cleanup-admin.cleaned", "{scope}", this.h(world), "{npcs}", String.valueOf(qz2.Hc()), "{nameplates}", String.valueOf(qz2.Hd()))));
        return true;
    }

    List<String> h(String[] stringArray) {
        if (stringArray.length == 2) {
            ArrayList<String> arrayList = new ArrayList<String>(List.of("confirm"));
            Bukkit.getWorlds().stream().map(WorldInfo::getName).forEach(arrayList::add);
            return this.a(arrayList, stringArray[1]);
        }
        if (stringArray.length == 3 && !stringArray[1].equalsIgnoreCase("confirm")) {
            return this.a(List.of("confirm"), stringArray[2]);
        }
        return List.of();
    }

    private void a(CommandSender commandSender, World world, boolean bl2, Consumer<qz> consumer) {
        commandSender.sendMessage(nY.d("cleanup-admin.started", "{mode}", bl2 ? "cleanup" : "scan", "{scope}", this.h(world)));
        int n2 = bl2 ? this.cJN.BE().e(world) : this.cJN.BE().d(world).size();
        this.cJN.BD().m(() -> {
            Object object2;
            ArrayList arrayList = new ArrayList();
            List<World> list = world == null ? Bukkit.getWorlds() : List.of(world);
            for (Object object2 : list) {
                Collections.addAll(arrayList, object2.getLoadedChunks());
            }
            if (arrayList.isEmpty()) {
                this.a(commandSender, consumer, new qz(n2, 0));
                return;
            }
            AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
            object2 = new AtomicInteger();
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            Runnable runnable = () -> this.a(atomicBoolean, commandSender, consumer, n2, (AtomicInteger)object2);
            this.cJN.BD().c(runnable, 100L);
            for (Chunk chunk : arrayList) {
                World world2 = chunk.getWorld();
                Location location = new Location(world2, (double)((chunk.getX() << 4) + 8), (double)world2.getMinHeight(), (double)((chunk.getZ() << 4) + 8));
                this.cJN.BD().c(location, () -> this.a(chunk, (AtomicInteger)object2, bl2, atomicInteger, runnable));
            }
        });
    }

    private void a(CommandSender commandSender, Consumer<qz> consumer, qz qz2) {
        if (commandSender instanceof Player) {
            Player player = (Player)commandSender;
            this.cJN.BD().c((Entity)player, () -> consumer.accept(qz2));
        } else {
            consumer.accept(qz2);
        }
    }

    private World dl(String string) {
        World world2 = Bukkit.getWorld((String)string);
        if (world2 != null) {
            return world2;
        }
        return Bukkit.getWorlds().stream().filter(world -> world.getName().equalsIgnoreCase(string)).findFirst().orElse(null);
    }

    private String h(World world) {
        return world == null ? "all loaded worlds" : world.getName();
    }

    private String aa(CommandSender commandSender) {
        Object object;
        if (commandSender instanceof Player) {
            Player player = (Player)commandSender;
            object = player.getUniqueId().toString();
        } else {
            object = "console:" + commandSender.getName().toLowerCase(Locale.ROOT);
        }
        return object;
    }

    private List<String> a(List<String> list, String string) {
        String string3 = string == null ? "" : string.toLowerCase(Locale.ROOT);
        return list.stream().filter(string2 -> string2.toLowerCase(Locale.ROOT).startsWith(string3)).toList();
    }

    private boolean ab(CommandSender commandSender) {
        commandSender.sendMessage(nY.cK("invalid-usage.cleanup-admin"));
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private /* synthetic */ void a(Chunk chunk, AtomicInteger atomicInteger, boolean bl2, AtomicInteger atomicInteger2, Runnable runnable) {
        try {
            for (Entity entity : chunk.getEntities()) {
                if (!this.cJN.BE().aa(entity) || this.cJN.BE().ab(entity)) continue;
                atomicInteger.incrementAndGet();
                if (!bl2) continue;
                entity.remove();
            }
        }
        finally {
            if (atomicInteger2.decrementAndGet() == 0) {
                runnable.run();
            }
        }
    }

    private /* synthetic */ void a(AtomicBoolean atomicBoolean, CommandSender commandSender, Consumer consumer, int n2, AtomicInteger atomicInteger) {
        if (atomicBoolean.compareAndSet(false, true)) {
            this.a(commandSender, consumer, new qz(n2, atomicInteger.get()));
        }
    }
}

