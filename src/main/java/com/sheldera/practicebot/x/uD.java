/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

public final class uD {
    private static final Pattern dqg = Pattern.compile("[a-z0-9_-]+");
    private static final long dqh = 20L;
    private final PracticeBotPlugin dqi;
    private final File dqj;
    private final Map<UUID, Map<String, Long>> dqk = new ConcurrentHashMap<UUID, Map<String, Long>>();
    private final AtomicBoolean dql = new AtomicBoolean();
    private volatile ScheduledTask dqm;

    public uD(PracticeBotPlugin practiceBotPlugin) {
        this(practiceBotPlugin, new File(practiceBotPlugin.getDataFolder(), "template_kills.yml"));
    }

    uD(PracticeBotPlugin practiceBotPlugin, File file) {
        this.dqi = practiceBotPlugin;
        this.dqj = file;
    }

    public void rJ() {
        this.dqk.clear();
        if (!this.dqj.isFile()) {
            return;
        }
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)this.dqj);
        ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection("players");
        if (configurationSection == null) {
            return;
        }
        for (String string : configurationSection.getKeys(false)) {
            UUID uUID;
            try {
                uUID = UUID.fromString(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                continue;
            }
            ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection(string + ".kills");
            if (configurationSection2 == null) continue;
            ConcurrentHashMap<String, Long> concurrentHashMap = new ConcurrentHashMap<String, Long>();
            for (String string2 : configurationSection2.getKeys(false)) {
                String string3 = uD.normalizeTemplateKey(string2);
                long l2 = Math.max(0L, configurationSection2.getLong(string2));
                if (string3.isEmpty() || l2 <= 0L) continue;
                concurrentHashMap.put(string3, l2);
            }
            if (concurrentHashMap.isEmpty()) continue;
            this.dqk.put(uUID, concurrentHashMap);
        }
    }

    public long f(UUID uUID, String string) {
        String string2 = uD.normalizeTemplateKey(string);
        if (uUID == null || string2.isEmpty()) {
            return 0L;
        }
        Map<String, Long> map = this.dqk.get(uUID);
        return map == null ? 0L : Math.max(0L, map.getOrDefault(string2, 0L));
    }

    public Map<String, Long> bg(UUID uUID) {
        if (uUID == null) {
            return Map.of();
        }
        Map<String, Long> map = this.dqk.get(uUID);
        if (map == null || map.isEmpty()) {
            return Map.of();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        map.entrySet().stream().filter(entry -> entry.getValue() != null && (Long)entry.getValue() > 0L).sorted(Map.Entry.comparingByKey()).forEach(entry -> linkedHashMap.put((String)entry.getKey(), (Long)entry.getValue()));
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public boolean a(UUID uUID2, String string, long l2) {
        String string2 = uD.normalizeTemplateKey(string);
        if (uUID2 == null || string2.isEmpty() || l2 < 0L) {
            return false;
        }
        if (l2 == 0L) {
            Map<String, Long> map = this.dqk.get(uUID2);
            if (map != null) {
                map.remove(string2);
                if (map.isEmpty()) {
                    this.dqk.remove(uUID2, map);
                }
            }
        } else {
            this.dqk.computeIfAbsent(uUID2, uUID -> new ConcurrentHashMap()).put(string2, l2);
        }
        this.Ov();
        return true;
    }

    public boolean g(UUID uUID, String string) {
        String string2 = uD.normalizeTemplateKey(string);
        if (uUID == null || string2.isEmpty()) {
            return false;
        }
        Map<String, Long> map = this.dqk.get(uUID);
        if (map == null || map.remove(string2) == null) {
            return false;
        }
        if (map.isEmpty()) {
            this.dqk.remove(uUID, map);
        }
        this.Ov();
        return true;
    }

    public int bh(UUID uUID) {
        if (uUID == null) {
            return 0;
        }
        Map<String, Long> map = this.dqk.remove(uUID);
        if (map == null || map.isEmpty()) {
            return 0;
        }
        this.Ov();
        return map.size();
    }

    public int Os() {
        int n2 = this.dqk.values().stream().mapToInt(Map::size).sum();
        if (n2 > 0) {
            this.dqk.clear();
            this.Ov();
        }
        return n2;
    }

    public int eO(String string) {
        String string2 = uD.normalizeTemplateKey(string);
        if (string2.isEmpty()) {
            return 0;
        }
        int n2 = 0;
        for (Map.Entry<UUID, Map<String, Long>> entry : this.dqk.entrySet()) {
            Map<String, Long> map = entry.getValue();
            if (map.remove(string2) != null) {
                ++n2;
            }
            if (!map.isEmpty()) continue;
            this.dqk.remove(entry.getKey(), map);
        }
        if (n2 > 0) {
            this.Ov();
        }
        return n2;
    }

    public int Ot() {
        return this.dqk.size();
    }

    public int Ou() {
        return this.dqk.values().stream().mapToInt(Map::size).sum();
    }

    public void h(UUID uUID2, String string2) {
        String string3 = uD.normalizeTemplateKey(string2);
        if (uUID2 == null || string3.isEmpty()) {
            return;
        }
        this.dqk.computeIfAbsent(uUID2, uUID -> new ConcurrentHashMap()).compute(string3, (string, l2) -> l2 == null ? 1L : (l2 == Long.MAX_VALUE ? Long.MAX_VALUE : l2 + 1L));
        this.Ov();
    }

    public void shutdown() {
        ScheduledTask scheduledTask = this.dqm;
        if (scheduledTask != null) {
            scheduledTask.cancel();
            this.dqm = null;
        }
        this.dql.set(false);
        this.Ow();
    }

    private void Ov() {
        if (this.dqi == null || this.dqi.BD() == null || !this.dql.compareAndSet(false, true)) {
            return;
        }
        this.dqm = this.dqi.BD().d(() -> {
            this.dqm = null;
            this.dql.set(false);
            this.Ow();
        }, 20L);
    }

    synchronized void Ow() {
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        yamlConfiguration.set("data-version", (Object)1);
        for (Map.Entry<UUID, Map<String, Long>> object2 : this.dqk.entrySet()) {
            String atomicMoveNotSupportedException = "players." + String.valueOf(object2.getKey()) + ".kills.";
            for (Map.Entry<String, Long> entry : object2.getValue().entrySet()) {
                long l2 = Math.max(0L, entry.getValue());
                if (l2 <= 0L) continue;
                yamlConfiguration.set(atomicMoveNotSupportedException + entry.getKey(), (Object)l2);
            }
        }
        File file = this.dqj.getParentFile();
        if (!(file == null || file.exists() || file.mkdirs() || file.isDirectory())) {
            this.eP("Could not create the template kill statistics directory.");
            return;
        }
        File file2 = new File(this.dqj.getParentFile(), this.dqj.getName() + ".tmp");
        try {
            Files.writeString(file2.toPath(), (CharSequence)yamlConfiguration.saveToString(), StandardCharsets.UTF_8, new OpenOption[0]);
            try {
                Files.move(file2.toPath(), this.dqj.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
            catch (AtomicMoveNotSupportedException iOException) {
                Files.move(file2.toPath(), this.dqj.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        }
        catch (IOException iOException) {
            this.eP("Could not save template kill statistics: " + iOException.getMessage());
            try {
                Files.deleteIfExists(file2.toPath());
            }
            catch (IOException iOException2) {
                // empty catch block
            }
        }
    }

    static String normalizeTemplateKey(String string) {
        String string2 = string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
        return dqg.matcher(string2).matches() ? string2 : "";
    }

    private void eP(String string) {
        if (this.dqi != null) {
            this.dqi.getLogger().warning(string);
        }
    }
}

