/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.EntityType
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.event.NPCRenameEvent;
import com.sheldera.nexusnpc.api.event.NexusEnableEvent;
import com.sheldera.nexusnpc.api.event.NexusReloadEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.practicebot.x.fJ;
import com.sheldera.practicebot.x.fK;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class fI
implements Listener {
    static final String anp = nL.h("08pFWwp7IPPI+mM=", 748254299);
    private final ConcurrentMap<String, Set<UUID>> anq = new ConcurrentHashMap<String, Set<UUID>>();
    private final ConcurrentMap<String, UUID> anr = new ConcurrentHashMap<String, UUID>();
    private final ConcurrentMap<UUID, NPC> ans = new ConcurrentHashMap<UUID, NPC>();
    private final ConcurrentMap<UUID, fK> ant = new ConcurrentHashMap<UUID, fK>();
    private volatile boolean anu = true;
    private volatile boolean anv = true;
    private static final /* synthetic */ String anw;
    private static final /* synthetic */ String anx;
    private static final /* synthetic */ String any;
    private static final /* synthetic */ String anz;
    private static final /* synthetic */ String anA;
    private static final /* synthetic */ String anB;
    private static final /* synthetic */ String anC;

    fI(YamlConfiguration yamlConfiguration) {
        this.b(yamlConfiguration);
    }

    void hF() {
        for (NPCRegistry nPCRegistry : NexusCoreAPI.ik()) {
            if (nPCRegistry == null) continue;
            for (NPC nPC : nPCRegistry) {
                this.t(nPC);
            }
        }
    }

    void clear() {
        this.anq.clear();
        this.anr.clear();
        this.ans.clear();
        this.ant.clear();
    }

    List<NPC> hG() {
        ArrayList<NPC> arrayList = new ArrayList<NPC>(this.ans.values());
        Collections.sort(arrayList, Comparator.comparingInt(NPC::mY));
        return arrayList;
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onNexusEnable(NexusEnableEvent nexusEnableEvent) {
        this.hI();
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onNexusReload(NexusReloadEvent nexusReloadEvent) {
        this.hI();
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onCreate(NPCCreateEvent nPCCreateEvent) {
        this.t(nPCCreateEvent.getNPC());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onRemove(NPCRemoveEvent nPCRemoveEvent) {
        this.u(nPCRemoveEvent.getNPC());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onRename(NPCRenameEvent nPCRenameEvent) {
        this.b(nPCRenameEvent.lB(), nPCRenameEvent.getNPC().iE());
        this.a(nPCRenameEvent.lA(), nPCRenameEvent.getNPC().iE());
        this.v(nPCRenameEvent.getNPC());
    }

    fJ bi(String string) {
        if (string == null || string.isEmpty()) {
            return fJ.hJ();
        }
        NPC nPC = this.bj(string);
        if (nPC != null) {
            return fJ.w(nPC);
        }
        try {
            NPC nPC2 = (NPC)this.ans.get(UUID.fromString(string));
            if (nPC2 != null) {
                return fJ.w(nPC2);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        return this.b((Set)this.anq.get(this.normalize(string)));
    }

    List<String> a(String string, int n2) {
        String string2 = string == null ? "" : string.toLowerCase(Locale.ROOT);
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        for (NPC nPC : this.ans.values()) {
            String string3 = fI.s(nPC);
            String string4 = fI.bk(nPC.jx());
            if (this.anv && string3.toLowerCase(Locale.ROOT).startsWith(string2)) {
                linkedHashSet.add(string3);
            }
            if (!this.anu || string4.isEmpty() || string4.indexOf(32) >= 0 || string4.indexOf(9) >= 0 || string4.equalsIgnoreCase(string3) || !string4.toLowerCase(Locale.ROOT).startsWith(string2)) continue;
            linkedHashSet.add(string4);
        }
        ArrayList arrayList = new ArrayList(linkedHashSet);
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        if (arrayList.size() > n2) {
            return new ArrayList<String>(arrayList.subList(0, n2));
        }
        return arrayList;
    }

    void b(YamlConfiguration yamlConfiguration) {
        this.anv = yamlConfiguration == null || yamlConfiguration.getBoolean(anw, true);
        this.anu = yamlConfiguration == null || yamlConfiguration.getBoolean(anx, true);
    }

    List<fK> hH() {
        ArrayList<fK> arrayList = new ArrayList<fK>(this.ant.values());
        Collections.sort(arrayList, Comparator.comparing(fK::hO, String.CASE_INSENSITIVE_ORDER));
        return arrayList;
    }

    NPC bj(String string) {
        if (string == null) {
            return null;
        }
        UUID uUID = (UUID)this.anr.get(this.normalize(string));
        return uUID == null ? null : (NPC)this.ans.get(uUID);
    }

    NPC h(UUID uUID) {
        return uUID == null ? null : (NPC)this.ans.get(uUID);
    }

    boolean a(String string, NPC nPC) {
        NPC nPC2 = this.bj(string);
        return nPC2 == null || nPC2 == nPC;
    }

    void q(NPC nPC) {
        if (nPC == null) {
            return;
        }
        UUID uUID = nPC.iE();
        for (Map.Entry entry : this.anr.entrySet()) {
            if (!uUID.equals(entry.getValue())) continue;
            this.anr.remove(entry.getKey(), uUID);
        }
        this.t(nPC);
    }

    boolean h(NPC nPC, String string) {
        String string2 = this.normalize(string);
        if (string2.isEmpty()) {
            return false;
        }
        UUID uUID = nPC.iE();
        UUID uUID2 = this.anr.putIfAbsent(string2, uUID);
        if (uUID2 != null && !uUID.equals(uUID2)) {
            return false;
        }
        try {
            nPC.mU().f(any, string);
        }
        catch (RuntimeException runtimeException) {
            if (uUID2 == null) {
                this.anr.remove(string2, uUID);
            }
            throw runtimeException;
        }
        for (Map.Entry entry : this.anr.entrySet()) {
            if (!uUID.equals(entry.getValue()) || string2.equals(entry.getKey())) continue;
            this.anr.remove(entry.getKey(), uUID);
        }
        this.v(nPC);
        return true;
    }

    String r(NPC nPC) {
        if (nPC == null) {
            return "";
        }
        fK fK2 = (fK)this.ant.get(nPC.iE());
        return fK2 == null ? fI.s(nPC) : fK2.hO();
    }

    static String s(NPC nPC) {
        String string = (String)nPC.mU().l1(any);
        if (string != null && !string.trim().isEmpty()) {
            return string.trim();
        }
        String string2 = fI.bk(nPC.jx()).replaceAll(anz, anA);
        return string2.isEmpty() ? anB + nPC.mY() : string2;
    }

    private <K> void a(ConcurrentMap<K, Set<UUID>> concurrentMap, K k2, UUID uUID) {
        concurrentMap.computeIfAbsent(k2, object -> ConcurrentHashMap.newKeySet()).add(uUID);
    }

    private void a(String string, UUID uUID) {
        String string2;
        String string3 = this.normalize(string);
        if (!string3.isEmpty()) {
            this.a(this.anq, string3, uUID);
        }
        if (!(string2 = this.normalize(fI.bk(string))).isEmpty() && !string2.equals(string3)) {
            this.a(this.anq, string2, uUID);
        }
    }

    private String normalize(String string) {
        return string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
    }

    private static String bk(String string) {
        String string2 = ChatColor.stripColor((String)string);
        return string2 == null ? "" : string2.trim();
    }

    private void t(NPC nPC) {
        String string;
        if (nPC == null) {
            return;
        }
        UUID uUID = nPC.iE();
        this.ans.put(uUID, nPC);
        this.a(nPC.jx(), uUID);
        String string2 = string = fI.s(nPC);
        int n2 = 2;
        UUID uUID2 = this.anr.putIfAbsent(this.normalize(string2), uUID);
        while (uUID2 != null && !uUID.equals(uUID2)) {
            string2 = string + anC + n2++;
            uUID2 = this.anr.putIfAbsent(this.normalize(string2), uUID);
        }
        if (!string2.equals(nPC.mU().l1(any))) {
            nPC.mU().f(any, string2);
        }
        this.v(nPC);
    }

    private void hI() {
        this.clear();
        this.hF();
    }

    private <K> void b(ConcurrentMap<K, Set<UUID>> concurrentMap, K k2, UUID uUID) {
        Set set = (Set)concurrentMap.get(k2);
        if (set == null) {
            return;
        }
        set.remove(uUID);
        if (set.isEmpty()) {
            concurrentMap.remove(k2, set);
        }
    }

    private void b(String string, UUID uUID) {
        String string2;
        String string3 = this.normalize(string);
        if (!string3.isEmpty()) {
            this.b(this.anq, string3, uUID);
        }
        if (!(string2 = this.normalize(fI.bk(string))).isEmpty() && !string2.equals(string3)) {
            this.b(this.anq, string2, uUID);
        }
    }

    private fJ b(Set<UUID> set) {
        if (set == null || set.isEmpty()) {
            return fJ.hJ();
        }
        ArrayList<NPC> arrayList = new ArrayList<NPC>();
        for (UUID uUID : set) {
            NPC nPC = (NPC)this.ans.get(uUID);
            if (nPC == null) continue;
            arrayList.add(nPC);
        }
        if (arrayList.isEmpty()) {
            return fJ.hJ();
        }
        Collections.sort(arrayList, Comparator.comparingInt(NPC::mY));
        return arrayList.size() == 1 ? fJ.w((NPC)arrayList.get(0)) : fJ.b(arrayList);
    }

    private void u(NPC nPC) {
        if (nPC == null) {
            return;
        }
        UUID uUID = nPC.iE();
        this.ans.remove(uUID, nPC);
        this.ant.remove(uUID);
        this.b(nPC.jx(), uUID);
        for (Map.Entry entry : this.anr.entrySet()) {
            if (!uUID.equals(entry.getValue())) continue;
            this.anr.remove(entry.getKey(), uUID);
        }
    }

    private void v(NPC nPC) {
        MobType mobType = nPC.n(MobType.class);
        EntityType entityType = mobType == null ? EntityType.PLAYER : mobType.getType();
        this.ant.put(nPC.iE(), new fK(nPC.iE(), fI.s(nPC), fI.bk(nPC.jx()), entityType));
    }

    static {
        anw = nL.h("gNjH8U+ZNSm0zSz4cr3ICnXgmB7aPfrGJSh5ucUBsxgNFvK2KkzY", 710597742);
        anx = nL.h("rXd7QbKRCDDsW5odwsOZ0cLXS6gJBBibJTNtgDmSkw2rF5TFoy8diH3V", 1481122237);
        any = nL.h("IF/FN1aeE+xT7r8=", -1720686764);
        anz = nL.h("luhKsdCfmj7O79IkSom8", -1710414299);
        anA = nL.h("HQ==", -1869601920);
        anB = nL.h("YlDgFQ==", -956516659);
        anC = nL.h("Mg==", -1008703681);
    }
}

