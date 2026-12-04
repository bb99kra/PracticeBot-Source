/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.practicebot.x.eV;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fm;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;

final class fl {
    private static final int aet = 50;
    private final eV aeu;
    private final Map<UUID, Deque<fm>> aev = new LinkedHashMap<UUID, Deque<fm>>();
    private final File aew;
    private final fI aex;
    private final AtomicLong aey = new AtomicLong();
    private final Map<UUID, fm> aez = new LinkedHashMap<UUID, fm>();
    private static final /* synthetic */ String aeA;
    private static final /* synthetic */ String aeB;
    private static final /* synthetic */ String aeC;
    private static final /* synthetic */ String aeD;
    private static final /* synthetic */ String aeE;
    private static final /* synthetic */ String aeF;
    private static final /* synthetic */ String aeG;
    private static final /* synthetic */ String aeH;
    private static final /* synthetic */ String aeI;
    private static final /* synthetic */ String aeJ;
    private static final /* synthetic */ String aeK;
    private static final /* synthetic */ String aeL;
    private static final /* synthetic */ String aeM;
    private static final /* synthetic */ String aeN;
    private static final /* synthetic */ String aeO;
    private static final /* synthetic */ String aeP;
    private static final /* synthetic */ String aeQ;
    private static final /* synthetic */ String aeR;
    private static final /* synthetic */ String aeS;
    private static final /* synthetic */ String aeT;
    private static final /* synthetic */ String aeU;

    fl(fw fw2, eV eV2, fI fI2) {
        this.aeu = eV2;
        this.aex = fI2;
        this.aew = new File(fw2.getDataFolder(), aeA);
        this.a(eV2.a(this.aew));
    }

    synchronized fm a(NPC nPC, CommandSender commandSender, String string) {
        MemoryDataKey memoryDataKey = new MemoryDataKey();
        nPC.save(memoryDataKey);
        Map<String, Object> map = this.a(memoryDataKey.on());
        Deque deque = this.aev.computeIfAbsent(nPC.iE(), uUID -> new ArrayDeque());
        fm fm2 = (fm)deque.peekLast();
        if (fm2 != null && fm2.aeX.equals(map)) {
            return fm2;
        }
        fm fm3 = new fm(this.aey.incrementAndGet(), System.currentTimeMillis(), this.h(commandSender), string, map);
        deque.addLast(fm3);
        while (deque.size() > 50) {
            deque.removeFirst();
        }
        this.fY();
        return fm3;
    }

    synchronized void a(NPC nPC, CommandSender commandSender) {
        fm fm2 = this.aez.remove(nPC.iE());
        if (fm2 == null) {
            throw new IllegalStateException(aeB);
        }
        this.a(nPC, commandSender, aeC + fm2.aeY);
        this.fY();
    }

    synchronized boolean g(NPC nPC) {
        return this.aez.containsKey(nPC.iE());
    }

    synchronized List<fm> h(NPC nPC) {
        Deque<fm> deque = this.aev.get(nPC.iE());
        if (deque == null) {
            return Collections.emptyList();
        }
        ArrayList<fm> arrayList = new ArrayList<fm>(deque);
        Collections.reverse(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    synchronized fm a(NPC nPC, long l2, CommandSender commandSender) {
        Deque<fm> deque = this.aev.get(nPC.iE());
        if (deque == null) {
            return null;
        }
        for (fm fm2 : deque) {
            if (fm2.aeZ != l2) continue;
            this.a(nPC, commandSender, aeD + l2);
            this.a(nPC, fm2);
            this.fY();
            return fm2;
        }
        return null;
    }

    synchronized void b(NPC nPC, CommandSender commandSender, String string) {
        MemoryDataKey memoryDataKey = new MemoryDataKey();
        nPC.save(memoryDataKey);
        this.aez.put(nPC.iE(), new fm(0L, System.currentTimeMillis(), this.h(commandSender), string == null || string.trim().isEmpty() ? aeE : string.trim(), this.a(memoryDataKey.on())));
        this.fY();
    }

    synchronized fm b(NPC nPC, CommandSender commandSender) {
        Deque<fm> deque = this.aev.get(nPC.iE());
        if (deque == null || deque.isEmpty()) {
            return null;
        }
        fm fm2 = deque.removeLast();
        this.a(nPC, fm2);
        this.fY();
        return fm2;
    }

    synchronized fm i(NPC nPC) {
        fm fm2 = this.aez.remove(nPC.iE());
        if (fm2 == null) {
            return null;
        }
        this.a(nPC, fm2);
        this.fY();
        return fm2;
    }

    private String h(CommandSender commandSender) {
        if (commandSender == null) {
            return aeF;
        }
        if (commandSender instanceof Entity) {
            return commandSender.getName() + aeG + ((Entity)commandSender).getUniqueId();
        }
        return commandSender.getName();
    }

    private Map<String, Object> a(Map<String, Object> map) {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Map<String, Object> map2 = entry.getValue();
            if (map2 instanceof Map) {
                map2 = this.a(map2);
            } else if (map2 instanceof List) {
                map2 = this.a((List)((Object)map2));
            }
            linkedHashMap.put(entry.getKey(), map2);
        }
        return linkedHashMap;
    }

    /*
     * WARNING - void declaration
     */
    private List<Object> a(List<Object> list) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (Object object : list) {
            void map;
            if (object instanceof Map) {
                Map<String, Object> map2 = this.a((Map)object);
            } else if (object instanceof List) {
                List<Object> list2 = this.a((List)object);
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    private void fY() {
        this.aeu.a(aeH, this.aew, this::fZ);
    }

    private void a(YamlConfiguration yamlConfiguration) {
        Object object;
        Object object2;
        Object object3;
        this.aey.set(Math.max(0L, yamlConfiguration.getLong(aeI, 0L)));
        ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection(aeJ);
        if (configurationSection != null) {
            object3 = configurationSection.getKeys(false).iterator();
            while (object3.hasNext()) {
                Object object4;
                String string = (String)object3.next();
                try {
                    object4 = UUID.fromString(string);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    continue;
                }
                object2 = configurationSection.getMapList((String)string + aeK);
                object = new ArrayDeque();
                Iterator iterator = object2.iterator();
                while (iterator.hasNext()) {
                    Map map = (Map)iterator.next();
                    Object v2 = map.get(aeL);
                    if (!(v2 instanceof Map)) continue;
                    long l2 = this.q(map.get(aeM));
                    this.aey.accumulateAndGet(l2, Math::max);
                    object.addLast(new fm(l2, this.q(map.get(aeN)), this.r(map.get(aeO)), this.r(map.get(aeP)), this.a((Map)v2)));
                }
                while (object.size() > 50) {
                    object.removeFirst();
                }
                if (object.isEmpty()) continue;
                this.aev.put((UUID)object4, (Deque<fm>)object);
            }
        }
        if ((object3 = yamlConfiguration.getConfigurationSection(aeQ)) != null) {
            for (Object object4 : object3.getKeys(false)) {
                try {
                    object2 = UUID.fromString((String)object4);
                    object = object3.getConfigurationSection((String)object4);
                    if (object == null || !(object.get(aeL) instanceof Map)) continue;
                    this.aez.put((UUID)object2, new fm(0L, object.getLong(aeN), object.getString(aeO, aeF), object.getString(aeP, aeE), this.a((Map)object.get(aeL))));
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
        }
    }

    private long q(Object object) {
        return object instanceof Number ? ((Number)object).longValue() : 0L;
    }

    private void a(NPC nPC, fm fm2) {
        boolean bl2 = nPC.nv();
        if (bl2) {
            nPC.a(DespawnReason.RELOAD);
        }
        MemoryDataKey memoryDataKey = new MemoryDataKey(this.a(fm2.aeX));
        HashSet<Object> hashSet = new HashSet<Object>();
        String string = memoryDataKey.getString(aeR);
        if (!string.isEmpty()) {
            for (String string2 : string.split(aeS)) {
                if (string2.isEmpty()) continue;
                hashSet.add(string2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Trait trait : nPC.nd()) {
            arrayList.add(trait);
        }
        Iterator<Trait> iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Trait trait = iterator.next();
            if (hashSet.contains(trait.getName())) continue;
            nPC.p(trait.getClass());
        }
        nPC.load(memoryDataKey);
        this.aex.q(nPC);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Map<String, Object> fZ() {
        fl fl2 = this;
        synchronized (fl2) {
            LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
            linkedHashMap.put(aeT, 1);
            linkedHashMap.put(aeI, this.aey.get());
            LinkedHashMap<String, Object> linkedHashMap2 = new LinkedHashMap<String, Object>();
            for (Map.Entry<UUID, Deque<fm>> object : this.aev.entrySet()) {
                ArrayList<Map<String, Object>> arrayList = new ArrayList<Map<String, Object>>();
                for (fm fm2 : object.getValue()) {
                    arrayList.add(fm2.hm());
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put(aeU, arrayList);
                linkedHashMap2.put(object.getKey().toString(), linkedHashMap3);
            }
            linkedHashMap.put(aeJ, linkedHashMap2);
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry<UUID, fm> entry : this.aez.entrySet()) {
                linkedHashMap4.put(entry.getKey().toString(), entry.getValue().hm());
            }
            linkedHashMap.put(aeQ, linkedHashMap4);
            return linkedHashMap;
        }
    }

    private String r(Object object) {
        return object == null ? "" : object.toString();
    }

    static {
        aeA = nL.h("YiA+Z7rH8OSmubC2LqSKT4qmew==", -626306577);
        aeB = nL.h("RsBSept0hcmsj1elcnH8KsDUFukYIkyrYpolRdYyFg==", -2089382180);
        aeC = nL.h("i/TLrc9l", 81450105);
        aeD = nL.h("y9TiJ090kX+Tb2d4H+FZ9Q==", 1081150482);
        aeE = nL.h("p5W30iNF22391D+N", 1624841991);
        aeF = nL.h("3sMPc77n", 575679266);
        aeG = nL.h("ag==", 853812846);
        aeH = nL.h("H+HXFRIf7A==", 1997452436);
        aeI = nL.h("6TugE9fp8iwQ2FLipw==", 787851012);
        aeJ = nL.h("VHBK9A==", -646719862);
        aeK = nL.h("VGcjUCBVYOw=", -1298375531);
        aeL = nL.h("H8P/tQ==", -1784890875);
        aeM = nL.h("aZl82Y7vPSs=", 1124498611);
        aeN = nL.h("Fo/tGZ4OT81ccw==", -1054074892);
        aeO = nL.h("bg06Swg=", 2119509891);
        aeP = nL.h("49Tufi8v", -138471735);
        aeQ = nL.h("wbnFZB5r", -1259637984);
        aeR = nL.h("By1FfFHRZo36Ew==", -1024756397);
        aeS = nL.h("7g==", 497102624);
        aeT = nL.h("3EgLcGRiQoZTqosklhs=", -1942996046);
        aeU = nL.h("MmbjHp9WIw==", -408891389);
    }
}

