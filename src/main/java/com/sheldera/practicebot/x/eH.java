/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.eI;
import com.sheldera.practicebot.x.eJ;
import com.sheldera.practicebot.x.eV;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jg;
import com.sheldera.practicebot.x.lr;
import com.sheldera.practicebot.x.lt;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.LongAdder;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class eH
implements Listener {
    private static final Base64.Decoder MY;
    private static final Base64.Encoder MZ;
    private final eV Na;
    private final File Nb;
    private final ConcurrentMap<String, LongAdder> Nc = new ConcurrentHashMap<String, LongAdder>();
    private static final /* synthetic */ String Nd;
    private static final /* synthetic */ String Ne;
    private static final /* synthetic */ String Nf;
    private static final /* synthetic */ String Ng;
    private static final /* synthetic */ String Nh;
    private static final /* synthetic */ String Ni;
    private static final /* synthetic */ String Nj;
    private static final /* synthetic */ String Nk;
    private static final /* synthetic */ String Nl;
    private static final /* synthetic */ String Nm;
    private static final /* synthetic */ String Nn;
    private static final /* synthetic */ String No;
    private static final /* synthetic */ String Np;
    private static final /* synthetic */ String Nq;
    private static final /* synthetic */ String Nr;
    private static final /* synthetic */ String Ns;
    private static final /* synthetic */ String Nt;

    eH(fw fw2, eV eV2) {
        this.Na = eV2;
        this.Nb = new File(fw2.getDataFolder(), Nd);
        this.a(eV2.a(this.Nb));
        lr.b((string, player) -> this.ae((String)string));
    }

    void fQ() {
        lr.b(null);
        this.Na.b(Ne, this.Nb, this::fZ);
        this.Nc.clear();
    }

    List<eI> w0(int n2) {
        LinkedHashMap<String, eJ> linkedHashMap = new LinkedHashMap<String, eJ>();
        for (Map.Entry entry : this.Nc.entrySet()) {
            Object object = ((String)entry.getKey()).split(Nf, 3);
            if (((String[])object).length != 3 || !object[0].equals(Ng)) continue;
            eJ eJ2 = linkedHashMap.computeIfAbsent((String)object[1], eJ::new);
            eJ2.b((String)object[2], ((LongAdder)entry.getValue()).sum());
        }
        ArrayList arrayList = new ArrayList();
        for (Object object : linkedHashMap.values()) {
            arrayList.add(((eJ)object).gi());
        }
        arrayList.sort(Comparator.comparingLong(eI::gh).reversed());
        return arrayList.subList(0, Math.min(Math.max(0, n2), arrayList.size()));
    }

    void a(NPC nPC, String string) {
        this.a(this.b(nPC, Nh + this.normalize(string)), 1L);
    }

    void ae(String string) {
        this.a(this.d(string, Ni), 1L);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onLeftClick(NPCLeftClickEvent nPCLeftClickEvent) {
        if (lt.e1(nPCLeftClickEvent.getNPC())) {
            return;
        }
        this.a(this.b(nPCLeftClickEvent.getNPC(), Nj), 1L);
        this.a(this.b(nPCLeftClickEvent.getNPC(), Nk), 1L);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onRightClick(NPCRightClickEvent nPCRightClickEvent) {
        if (lt.e1(nPCRightClickEvent.getNPC())) {
            return;
        }
        this.a(this.b(nPCRightClickEvent.getNPC(), Nl), 1L);
        this.a(this.b(nPCRightClickEvent.getNPC(), Nk), 1L);
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onShopPurchase(jg jg2) {
        ja ja2 = jg2.qZ();
        this.a(this.d(ja2.jx(), Nm), 1L);
        Optional<NPC> optional = ja2.qK();
        if (optional.isPresent()) {
            this.a(this.b(optional.get(), Nn), 1L);
        }
    }

    eI c(NPC nPC) {
        String string = nPC.iE().toString();
        eJ eJ2 = new eJ(string);
        String string2 = No + string + Np;
        for (Map.Entry entry : this.Nc.entrySet()) {
            if (!((String)entry.getKey()).startsWith(string2)) continue;
            eJ2.b(((String)entry.getKey()).substring(string2.length()), ((LongAdder)entry.getValue()).sum());
        }
        long l2 = this.af(this.d(nPC.iE().toString(), Ni));
        long l3 = this.af(this.d(nPC.iE().toString(), Nm));
        eJ2.Ny = l2;
        eJ2.Nz = Math.max(eJ2.Nz, l3);
        return eJ2.gi();
    }

    private void fY() {
        this.Na.a(Ne, this.Nb, this::fZ);
    }

    private void a(String string2, long l2) {
        this.Nc.computeIfAbsent(string2, string -> new LongAdder()).add(l2);
        this.fY();
    }

    private void a(YamlConfiguration yamlConfiguration) {
        ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection(Nq);
        if (configurationSection == null) {
            return;
        }
        for (String string : configurationSection.getKeys(false)) {
            try {
                String string2 = new String(MY.decode(string), StandardCharsets.UTF_8);
                long l2 = configurationSection.getLong(string);
                if (l2 <= 0L || string2.length() > 256) continue;
                LongAdder longAdder = new LongAdder();
                longAdder.add(l2);
                this.Nc.put(string2, longAdder);
            }
            catch (IllegalArgumentException illegalArgumentException) {}
        }
    }

    private String normalize(String string) {
        return string == null ? Nr : string.toLowerCase(Locale.ROOT).replace('|', '_');
    }

    private String b(NPC nPC, String string) {
        return No + nPC.iE() + Np + string;
    }

    private String d(String string, String string2) {
        return Ns + this.normalize(string) + Np + string2;
    }

    private Map<String, Object> fZ() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        linkedHashMap.put(Nt, 1);
        LinkedHashMap<String, Long> linkedHashMap2 = new LinkedHashMap<String, Long>();
        ArrayList arrayList = new ArrayList(this.Nc.keySet());
        Collections.sort(arrayList);
        for (String string : arrayList) {
            long l2 = ((LongAdder)this.Nc.get(string)).sum();
            if (l2 <= 0L) continue;
            linkedHashMap2.put(MZ.encodeToString(string.getBytes(StandardCharsets.UTF_8)), l2);
        }
        linkedHashMap.put(Nq, linkedHashMap2);
        return linkedHashMap;
    }

    private long af(String string) {
        LongAdder longAdder = (LongAdder)this.Nc.get(string);
        return longAdder == null ? 0L : longAdder.sum();
    }

    static {
        Nd = nL.h("N0APhNVI1IMdRtloQs7sWZXQrGYK", 724911450);
        Ne = nL.h("/whrrg7OAOti", 724119207);
        Nf = nL.h("vqY=", -54088754);
        Ng = nL.h("sBlx", -874084262);
        Nh = nL.h("MBjJ32kFnI4=", -1642503324);
        Ni = nL.h("yi0Jayo=", -308951338);
        Nj = nL.h("JWqZ6nN2U09pOvg=", 1481420327);
        Nk = nL.h("TxtJNpAVG9itRPH4", -598657667);
        Nl = nL.h("U+jK+L28ryu3B+0+", 1251445628);
        Nm = nL.h("SGpe9Owxsh1K", -1661185684);
        Nn = nL.h("wIMXjQ7BgAxM1zQRB8A=", 1689619357);
        No = nL.h("2s5mKQ==", -1468696120);
        Np = nL.h("xA==", 1668440178);
        Nq = nL.h("xhllVFbXCQ==", -551235531);
        Nr = nL.h("tGyIuC4uiQ==", 344629715);
        Ns = nL.h("/LZZpBU=", -1435487121);
        Nt = nL.h("hFEGsQpeyxyyktXTSlk=", -1959128948);
        MY = Base64.getUrlDecoder();
        MZ = Base64.getUrlEncoder().withoutPadding();
    }
}

