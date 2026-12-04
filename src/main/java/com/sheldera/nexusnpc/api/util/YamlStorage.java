/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.yaml.snakeyaml.DumperOptions
 *  org.yaml.snakeyaml.DumperOptions$FlowStyle
 *  org.yaml.snakeyaml.LoaderOptions
 *  org.yaml.snakeyaml.Yaml
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Storage;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ForkJoinPool;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class YamlStorage
implements Storage {
    private final Map<String, Object> aNP = new LinkedHashMap<String, Object>();
    private final File aNQ;
    private final String aNR;
    private final boolean aNS;
    private static final /* synthetic */ String aNT;
    private static final /* synthetic */ String aNU;
    private static final /* synthetic */ String aNV;
    private static final /* synthetic */ String aNW;
    private static final /* synthetic */ String aNX;

    public YamlStorage(File file) {
        this(file, null);
    }

    public YamlStorage(File file, String string) {
        this(file, string, true);
    }

    public YamlStorage(File file, String string, boolean bl2) {
        this.aNQ = file;
        this.aNR = string;
        this.aNS = bl2;
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
            catch (IOException iOException) {
                Messaging.f(aNT + file.getName());
            }
            this.save();
        }
    }

    private Object al(Object object) {
        if (object instanceof Map) {
            LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
            for (Map.Entry entry : ((Map)object).entrySet()) {
                linkedHashMap.put((String)entry.getKey(), this.al(entry.getValue()));
            }
            return linkedHashMap;
        }
        if (object instanceof List) {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            for (Object e2 : (List)object) {
                arrayList.add(this.al(e2));
            }
            return arrayList;
        }
        return object;
    }

    private void af(boolean bl2) {
        Map map = (Map)this.al(this.aNP);
        if (this.aNS) {
            this.e(map);
        }
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        dumperOptions.setPrettyFlow(true);
        Yaml yaml = new Yaml(dumperOptions);
        Runnable runnable = () -> {
            try (FileWriter fileWriter = new FileWriter(this.aNQ);){
                if (this.aNR != null && !this.aNR.isEmpty()) {
                    fileWriter.write(aNW + this.aNR + aNX);
                }
                yaml.dump((Object)map, (Writer)fileWriter);
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        };
        if (bl2) {
            ForkJoinPool.commonPool().submit(runnable);
        } else {
            runnable.run();
        }
    }

    public boolean equals(Object object) {
        return object instanceof YamlStorage && Objects.equals(this.aNQ, ((YamlStorage)object).aNQ);
    }

    @Override
    public DataKey Y(String string) {
        return new MemoryDataKey(this.aNP).C(string);
    }

    public int hashCode() {
        return Objects.hashCode(this.aNQ);
    }

    private boolean c(Map<String, ?> map) {
        if (map.isEmpty()) {
            return false;
        }
        int n2 = 0;
        while (map.containsKey(String.valueOf(n2))) {
            ++n2;
        }
        return n2 == map.size();
    }

    @Override
    public boolean oJ() {
        boolean bl2;
        FileReader fileReader = new FileReader(this.aNQ);
        try {
            LoaderOptions loaderOptions = new LoaderOptions();
            loaderOptions.setCodePointLimit(0x4000000);
            Object object = new Yaml(loaderOptions).load((Reader)fileReader);
            this.aNP.clear();
            if (object instanceof Map) {
                this.aNP.putAll((Map)this.al(object));
            }
            if (this.aNS) {
                this.d(this.aNP);
            }
            bl2 = true;
        }
        catch (Throwable throwable) {
            try {
                try {
                    fileReader.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return false;
            }
        }
        fileReader.close();
        return bl2;
    }

    @Override
    public void save() {
        this.af(false);
    }

    @Override
    public void oK() {
        this.af(true);
    }

    public String toString() {
        return aNU + this.aNQ + aNV;
    }

    private void d(Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            LinkedHashMap<String, Object> linkedHashMap;
            Object object = entry.getValue();
            if (object instanceof Collection) {
                linkedHashMap = new LinkedHashMap<String, Object>();
                int n2 = 0;
                for (Object e2 : (Collection)object) {
                    Object object2 = this.al(e2);
                    linkedHashMap.put(String.valueOf(n2++), object2);
                    if (!(object2 instanceof Map)) continue;
                    this.d((Map)object2);
                }
                entry.setValue(linkedHashMap);
                continue;
            }
            if (!(object instanceof Map)) continue;
            linkedHashMap = new LinkedHashMap((Map)object);
            entry.setValue(linkedHashMap);
            this.d(linkedHashMap);
        }
    }

    private void e(Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : new ArrayList<Map.Entry<String, Object>>(map.entrySet())) {
            if (!(entry.getValue() instanceof Map)) continue;
            Map map2 = (Map)entry.getValue();
            this.e(map2);
            if (!this.c(map2)) continue;
            ArrayList arrayList = new ArrayList(map2.size());
            for (int i2 = 0; i2 < map2.size(); ++i2) {
                arrayList.add(map2.get(String.valueOf(i2)));
            }
            entry.setValue(arrayList);
        }
    }

    static {
        aNT = nL.h("uogu0c1PSRDTzxGH10SxxfWLu0u+0n0=", -226344778);
        aNU = nL.h("fhl40xA5Yler/ELFfh5MJ3A=", 477163381);
        aNV = nL.h("xA==", -1533279757);
        aNW = nL.h("RcI=", -234179413);
        aNX = nL.h("yQ==", 1311855026);
    }
}

