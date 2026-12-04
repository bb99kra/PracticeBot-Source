/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eW;
import com.sheldera.practicebot.x.eX;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.logging.Level;
import org.bukkit.configuration.file.YamlConfiguration;

final class eV {
    private static final long PU = 1500L;
    private final ConcurrentMap<String, eX> PV = new ConcurrentHashMap<String, eX>();
    private final fw PW;
    private final ScheduledExecutorService PX;
    private volatile boolean PY;
    private static final /* synthetic */ String PZ;
    private static final /* synthetic */ String Qa;
    private static final /* synthetic */ String Qb;
    private static final /* synthetic */ String Qc;

    eV(fw fw2) {
        this.PW = fw2;
        this.PX = Executors.newSingleThreadScheduledExecutor(new eW(this));
    }

    void close() {
        this.PY = true;
        for (eX eX2 : this.PV.values()) {
            eX2.cancel();
            this.a(eX2);
        }
        this.PX.shutdown();
        try {
            if (!this.PX.awaitTermination(8L, TimeUnit.SECONDS)) {
                this.PX.shutdownNow();
            }
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            this.PX.shutdownNow();
        }
        this.PV.clear();
    }

    YamlConfiguration a(File file) {
        return file.exists() ? YamlConfiguration.loadConfiguration((File)file) : new YamlConfiguration();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void a(String string2, File file, Supplier<Map<String, Object>> supplier) {
        if (this.PY) {
            return;
        }
        eX eX2 = this.PV.computeIfAbsent(string2, string -> new eX(file, supplier));
        eX2.a(file, supplier);
        eX eX3 = eX2;
        synchronized (eX3) {
            eX2.Qe = true;
            if (eX2.Qf == null || eX2.Qf.isDone()) {
                eX2.Qf = this.PX.schedule(() -> this.a(eX2), 1500L, TimeUnit.MILLISECONDS);
            }
        }
    }

    void b(String string2, File file, Supplier<Map<String, Object>> supplier) {
        eX eX2 = this.PV.computeIfAbsent(string2, string -> new eX(file, supplier));
        eX2.a(file, supplier);
        eX2.cancel();
        this.a(eX2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(eX eX2) {
        Map<String, Object> map;
        Supplier<Map<String, Object>> supplier;
        File file;
        eX eX3 = eX2;
        synchronized (eX3) {
            eX2.Qf = null;
            eX2.Qe = false;
            file = eX2.Nb;
            supplier = eX2.Qg;
        }
        try {
            map = supplier.get();
        }
        catch (RuntimeException runtimeException) {
            this.PW.getLogger().log(Level.SEVERE, PZ, runtimeException);
            return;
        }
        if (map == null) {
            map = Collections.emptyMap();
        }
        try {
            this.a(file, map);
        }
        catch (IOException iOException) {
            this.PW.getLogger().log(Level.SEVERE, Qa + file.getAbsolutePath(), iOException);
        }
        eX3 = eX2;
        synchronized (eX3) {
            if (!this.PY && eX2.Qe && (eX2.Qf == null || eX2.Qf.isDone())) {
                eX2.Qf = this.PX.schedule(() -> this.a(eX2), 1500L, TimeUnit.MILLISECONDS);
            }
        }
    }

    private void a(File file, Map<String, Object> map) {
        File file2 = file.getParentFile();
        if (file2 != null && !file2.exists() && !file2.mkdirs()) {
            throw new IOException(Qb + file2.getAbsolutePath());
        }
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        for (Map.Entry<String, Object> entry : new LinkedHashMap<String, Object>(map).entrySet()) {
            yamlConfiguration.set(entry.getKey(), entry.getValue());
        }
        File file3 = new File(file2, file.getName() + Qc);
        yamlConfiguration.save(file3);
        try {
            Files.move(file3.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
        catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
            Files.move(file3.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    static {
        PZ = nL.h("zQNrbcSwo3jzxUprd2Ss+ni15Q+EbJ2zXHNqZW0A94U1eeJJDdUZ9aP3FT7TQtE=", 978036561);
        Qa = nL.h("Qf919odIoWMce8xgP+TF", -625775947);
        Qb = nL.h("ZclGVN4gqNCspyMLnSkKqds=", 2034602574);
        Qc = nL.h("4ajBNw==", 1812485016);
    }
}

