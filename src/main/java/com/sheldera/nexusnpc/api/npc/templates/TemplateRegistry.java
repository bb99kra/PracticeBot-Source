/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Multimap
 *  org.bukkit.NamespacedKey
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.base.Joiner;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry$TemplateErrorReporter;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry$TemplateLoadException;
import com.sheldera.nexusnpc.api.npc.templates.TemplateWorkspace;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bukkit.NamespacedKey;

public class TemplateRegistry {
    private final Path aGd;
    private final Map<NamespacedKey, Template> aGe = new HashMap<NamespacedKey, Template>();
    private final Multimap<String, Template> aGf = HashMultimap.create();
    private static final /* synthetic */ String aGg;
    private static final /* synthetic */ String aGh;
    private static final /* synthetic */ String aGi;
    private static final /* synthetic */ String aGj;
    private static final /* synthetic */ String aGk;
    private static final /* synthetic */ String aGl;
    private static final /* synthetic */ String aGm;
    private static final /* synthetic */ String aGn;
    private static final /* synthetic */ String aGo;
    private static final /* synthetic */ String aGp;
    private static final /* synthetic */ String aGq;
    private static final /* synthetic */ String aGr;
    private static final /* synthetic */ String aGs;
    private static final /* synthetic */ String aGt;
    private static final /* synthetic */ String aGu;
    private static final /* synthetic */ String aGv;
    private static final /* synthetic */ String aGw;
    private static final /* synthetic */ String aGx;
    private static final /* synthetic */ String aGy;
    private static final /* synthetic */ String aGz;

    public TemplateRegistry(Path path) {
        this.aGd = path;
        this.b(this.aGd);
    }

    public void a(NamespacedKey namespacedKey, NPC nPC) {
        String string = namespacedKey.getNamespace();
        String string2 = aGg;
        File file = new File(this.aGd.toFile(), string);
        file.mkdirs();
        File file2 = new File(file, string2);
        YamlStorage yamlStorage = new YamlStorage(file2);
        if (!yamlStorage.oJ()) {
            throw new IllegalStateException();
        }
        DataKey dataKey = yamlStorage.Y(namespacedKey.getKey()).z1(aGh);
        nPC.save(dataKey.z1(aGi));
        dataKey.setBoolean(aGj, true);
        dataKey.B(aGk);
        yamlStorage.save();
        try {
            this.aGe.remove(namespacedKey);
            this.a(string, file2);
        }
        catch (TemplateRegistry$TemplateLoadException templateRegistry$TemplateLoadException) {
            templateRegistry$TemplateLoadException.printStackTrace();
        }
    }

    public Collection<Template> nD() {
        return this.aGe.values();
    }

    public Template a(NamespacedKey namespacedKey) {
        return this.aGe.get(namespacedKey);
    }

    public Collection<Template> t1(String string) {
        return this.aGf.get((Object)string);
    }

    public boolean u0(String string) {
        return this.aGe.keySet().stream().anyMatch(namespacedKey -> namespacedKey.getNamespace().equals(string));
    }

    private void a(File file, String string, DataKey dataKey) {
        Template template;
        NamespacedKey namespacedKey = new NamespacedKey(string, dataKey.name().toLowerCase(Locale.ROOT));
        if (this.aGe.containsKey(namespacedKey)) {
            throw new TemplateRegistry$TemplateLoadException(aGl + namespacedKey);
        }
        TemplateRegistry$TemplateErrorReporter templateRegistry$TemplateErrorReporter = new TemplateRegistry$TemplateErrorReporter();
        try {
            template = Template.a(templateRegistry$TemplateErrorReporter, new TemplateWorkspace(file), namespacedKey, dataKey);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            throw new TemplateRegistry$TemplateLoadException(exception.getMessage());
        }
        if (templateRegistry$TemplateErrorReporter.aGA.size() > 0) {
            throw new TemplateRegistry$TemplateLoadException(Joiner.on((char)'\n').join(templateRegistry$TemplateErrorReporter.aGA));
        }
        this.aGe.put(namespacedKey, template);
        this.aGf.put((Object)namespacedKey.getKey(), (Object)template);
    }

    private void b(Path path) {
        try {
            Files.walk(path, 1, new FileVisitOption[0]).forEach(path2 -> {
                File file = path2.toFile();
                if (file.isFile() && file.getName().endsWith(aGt)) {
                    try {
                        this.a(path.toFile(), file);
                    }
                    catch (TemplateRegistry$TemplateLoadException templateRegistry$TemplateLoadException) {
                        Messaging.f(aGz + file.getName() + aGy + templateRegistry$TemplateLoadException.getMessage());
                    }
                }
            });
            Files.walk(path, 1, new FileVisitOption[0]).forEach(path2 -> {
                File file = path2.toFile();
                if (file.isDirectory() && !file.getName().contains(aGw)) {
                    try {
                        Files.walk(path2, 1, new FileVisitOption[0]).forEach(path -> {
                            File file2 = path.toFile();
                            if (file2.isFile() && file2.getName().endsWith(aGt)) {
                                try {
                                    this.a(file.getName(), file2);
                                }
                                catch (TemplateRegistry$TemplateLoadException templateRegistry$TemplateLoadException) {
                                    Messaging.f(aGx + file2.getName() + aGy + templateRegistry$TemplateLoadException.getMessage());
                                }
                            }
                        });
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                }
            });
            Messaging.e(aGm, this.aGe.size(), aGn);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void a(String string, File file) {
        YamlStorage yamlStorage = new YamlStorage(file);
        if (!yamlStorage.oJ()) {
            throw new TemplateRegistry$TemplateLoadException(aGo + file.getName());
        }
        DataKey dataKey = yamlStorage.Y("");
        for (DataKey dataKey2 : dataKey.om()) {
            this.a(file.getParentFile(), string, dataKey2);
        }
    }

    private void a(File file, File file2) {
        Messaging.e(aGp, file2.getName());
        YamlStorage yamlStorage = new YamlStorage(file2);
        if (!yamlStorage.oJ()) {
            throw new TemplateRegistry$TemplateLoadException(aGq + file2.getName());
        }
        File file3 = new File(file, aGr);
        if (!file3.exists() && !file3.mkdir()) {
            throw new TemplateRegistry$TemplateLoadException(aGs + file2.getName());
        }
        String string = file2.getName().replace(aGt, "");
        YamlStorage yamlStorage2 = new YamlStorage(new File(file3, file2.getName()));
        DataKey dataKey = yamlStorage.Y("");
        DataKey dataKey2 = yamlStorage2.Y(string + aGu);
        dataKey2.setBoolean(aGj, dataKey.getBoolean(aGj));
        dataKey2.g(aGi, dataKey.z1(aGi).on());
        yamlStorage2.save();
        file2.renameTo(new File(file, file2.getName() + aGv));
    }

    static {
        aGg = nL.h("epkShcg5yZOIS0zIxg==", -984172810);
        aGh = nL.h("jfkYR2HQDseXdoWY", -2037230512);
        aGi = nL.h("WKQOty7C6NTHkUsY", -158591115);
        aGj = nL.h("amz4UlKogeU=", 1404330189);
        aGk = nL.h("xnpf4QIFry3Reodtz4tdEkg=", -660916722);
        aGl = nL.h("gmAyLqxvUslTC0PAJO6GyCLYpYSHptQ=", 1178549079);
        aGm = nL.h("TFc/ELAz", 1101038924);
        aGn = nL.h("ZZma6jVEz5EeEQ==", 536828291);
        aGo = nL.h("yP9ptxkJQ0PjFZXrKlAl", 1955932396);
        aGp = nL.h("TpFv3ekw5/JjZOUvI6dRKxSM", 1181350014);
        aGq = nL.h("RlNswyS5cmyhYWHmPL0xtfon", -258972899);
        aGr = nL.h("vBe44M4XXz8=", 1130784277);
        aGs = nL.h("9ALIvU2yiiQUC7kHeb1NEJFhbesdttZFv+leh1msyosr2dMkyOSr3FVXzX8PDheTiIL7LQ==", -703066589);
        aGt = nL.h("7aCEDw==", -544145907);
        aGu = nL.h("B+rIr5IYob8saaBQlg==", -43257181);
        aGv = nL.h("cxDB2rnbrZCr", -30021586);
        aGw = nL.h("5A==", 60879722);
        aGx = nL.h("EbW24Dy0qwYyHZP2TAs=", -1969485968);
        aGy = nL.h("kzc=", -1936093055);
        aGz = nL.h("yRQ6CqHYKhhGqJPsm2OMkA==", -1742279894);
    }
}

