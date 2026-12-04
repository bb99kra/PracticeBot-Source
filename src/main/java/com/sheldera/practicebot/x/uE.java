/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.World
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.uF;
import com.sheldera.practicebot.x.uG;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.wc;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class uE {
    private static final String dqn = "kill-taunts";
    private static final int dqo = 1200;
    private static final long dqp = 3600000L;
    private final PracticeBotPlugin dqq;
    private final Map<UUID, Long> dqr = new ConcurrentHashMap<UUID, Long>();

    public uE(PracticeBotPlugin practiceBotPlugin) {
        this.dqq = practiceBotPlugin;
    }

    public void r(ud ud2, Player player, nM nM2) {
        if (ud2 == null || player == null || nM2 == null) {
            return;
        }
        String string = this.dqq.BE().y(ud2);
        uG uG2 = this.eQ(string);
        if (!uG2.dqs || uG2.dqz.isEmpty() || !uE.ay(uG2.dqt)) {
            return;
        }
        UUID uUID = ud2.iE();
        long l2 = System.currentTimeMillis();
        long l3 = this.dqr.getOrDefault(uUID, 0L);
        if (uG2.dqw > 0L && l2 - l3 < uG2.dqw) {
            return;
        }
        this.dqr.put(uUID, l2);
        this.bz(l2);
        String string2 = uG2.dqz.get(ThreadLocalRandom.current().nextInt(uG2.dqz.size()));
        String string3 = wc.cO(uE.a(uG2.dqy, string2, this.dqq.BE().k(ud2), player.getName(), string == null ? "none" : string, nM2.tp().name().toLowerCase(Locale.ROOT)));
        UUID uUID2 = player.getUniqueId();
        UUID uUID3 = player.getWorld().getUID();
        long l4 = uE.am(uG2.dqu, uG2.dqv);
        this.dqq.BD().b((Entity)player, () -> this.a(uG2.dqx, uUID2, uUID3, string3), l4);
    }

    public void shutdown() {
        this.dqr.clear();
    }

    private uG eQ(String string) {
        FileConfiguration fileConfiguration = this.dqq.Bs().xl();
        boolean bl2 = fileConfiguration.getBoolean("kill-taunts.enabled", true);
        double d2 = uE.d(fileConfiguration.getDouble("kill-taunts.chance-percent", 5.0), 0.0, 100.0);
        List<String> list = uE.p(fileConfiguration.getStringList("kill-taunts.messages"));
        if (string != null && !string.isBlank()) {
            String string2 = "kill-taunts.template-overrides." + string;
            bl2 = fileConfiguration.getBoolean(string2 + ".enabled", bl2);
            d2 = uE.d(fileConfiguration.getDouble(string2 + ".chance-percent", d2), 0.0, 100.0);
            List<String> list2 = uE.p(fileConfiguration.getStringList(string2 + ".messages"));
            if (!list2.isEmpty()) {
                list = list2;
            }
        }
        int n2 = uE.ad(fileConfiguration.getInt("kill-taunts.delay.min-ticks", 10), 0, 1200);
        int n3 = uE.ad(fileConfiguration.getInt("kill-taunts.delay.max-ticks", 30), n2, 1200);
        long l2 = Math.min(3600L, Math.max(0L, fileConfiguration.getLong("kill-taunts.cooldown-seconds", 15L)));
        long l3 = l2 * 1000L;
        uF uF2 = uF.parse(fileConfiguration.getString("kill-taunts.audience", "WORLD"));
        String string3 = fileConfiguration.getString("kill-taunts.format", "&7[&b{bot}&7] &f{message}");
        return new uG(bl2, d2, n2, n3, l3, uF2, string3 == null ? "{message}" : string3, List.copyOf(list));
    }

    private void a(uF uF2, UUID uUID, UUID uUID2, String string) {
        if (!this.dqq.isEnabled()) {
            return;
        }
        if (uF2 == uF.VICTIM) {
            Player player = Bukkit.getPlayer((UUID)uUID);
            if (player != null) {
                this.dqq.BD().c((Entity)player, () -> player.sendMessage(string));
            }
            return;
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.dqq.BD().c((Entity)player, () -> {
                World world;
                if (!player.isOnline()) {
                    return;
                }
                if (uF2 == uF.WORLD && !(world = player.getWorld()).getUID().equals(uUID2)) {
                    return;
                }
                player.sendMessage(string);
            });
        }
    }

    private void bz(long l2) {
        if (this.dqr.size() < 512) {
            return;
        }
        this.dqr.entrySet().removeIf(entry -> l2 - (Long)entry.getValue() > 3600000L);
    }

    static String a(String string, String string2, String string3, String string4, String string5, String string6) {
        String string7 = string2 == null ? "" : string2;
        return (string == null ? "{message}" : string).replace("{message}", string7).replace("{bot}", uE.ay(string3)).replace("{player}", uE.ay(string4)).replace("{template}", uE.ay(string5)).replace("{type}", uE.ay(string6));
    }

    private static boolean ay(double d2) {
        return d2 >= 100.0 || d2 > 0.0 && ThreadLocalRandom.current().nextDouble(100.0) < d2;
    }

    private static long am(int n2, int n3) {
        return n2 >= n3 ? (long)n2 : ThreadLocalRandom.current().nextLong(n2, (long)n3 + 1L);
    }

    private static List<String> p(List<String> list) {
        return list == null ? List.of() : list.stream().filter(string -> string != null && !string.isBlank()).toList();
    }

    private static String ay(String string) {
        return string == null ? "" : string;
    }

    private static int ad(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

