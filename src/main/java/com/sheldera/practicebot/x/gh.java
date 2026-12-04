/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.retrooper.packetevents.PacketEvents
 *  com.github.retrooper.packetevents.PacketEventsAPI
 *  com.google.common.collect.Iterables
 *  io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder
 *  net.milkbowl.vault.economy.Economy
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.RegisteredServiceProvider
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.LocationLookup;
import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.NexusPlugin;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NexusPreReloadEvent;
import com.sheldera.nexusnpc.api.event.NexusReloadEvent;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.npc.MemoryNPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.npc.SimpleNPCDataStore;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.Translator;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.practicebot.x.eu;
import com.sheldera.practicebot.x.fL;
import com.sheldera.practicebot.x.fU;
import com.sheldera.practicebot.x.fW;
import com.sheldera.practicebot.x.gA;
import com.sheldera.practicebot.x.gD;
import com.sheldera.practicebot.x.gF;
import com.sheldera.practicebot.x.gH;
import com.sheldera.practicebot.x.gI;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.ge;
import com.sheldera.practicebot.x.gf;
import com.sheldera.practicebot.x.gi;
import com.sheldera.practicebot.x.gj;
import com.sheldera.practicebot.x.gk;
import com.sheldera.practicebot.x.gl;
import com.sheldera.practicebot.x.gm;
import com.sheldera.practicebot.x.gn;
import com.sheldera.practicebot.x.gu;
import com.sheldera.practicebot.x.gv;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.gz;
import com.sheldera.practicebot.x.hH;
import com.sheldera.practicebot.x.hN;
import com.sheldera.practicebot.x.hQ;
import com.sheldera.practicebot.x.hd;
import com.sheldera.practicebot.x.hh;
import com.sheldera.practicebot.x.hj;
import com.sheldera.practicebot.x.if;
import com.sheldera.practicebot.x.jA;
import com.sheldera.practicebot.x.jB;
import com.sheldera.practicebot.x.jW;
import com.sheldera.practicebot.x.jw;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lg;
import com.sheldera.practicebot.x.lk;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.we;
import com.sheldera.practicebot.x.wf;
import com.sheldera.practicebot.x.wl;
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.jar.JarFile;
import java.util.logging.Level;
import java.util.stream.Stream;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class gh
extends JavaPlugin
implements NexusPlugin {
    final List<NPCRegistry> aRs = new ArrayList<NPCRegistry>();
    private AsyncChunkCache aRt;
    private BehaviorRegistry aRu;
    private final CommandManager aRv = new CommandManager();
    private gv aRw;
    boolean enabled;
    private ExpressionRegistry arT;
    private LocationLookup aRx;
    private final NMSHelper aRy = new gi(this);
    hh aRz;
    boolean aRA;
    gn aRB;
    SchedulerTask aRC;
    private boolean aRD = true;
    NPCDataStore aRE;
    private jB aRF;
    private hd aRG;
    jW shops;
    final Map<String, NPCRegistry> aRH = new HashMap<String, NPCRegistry>();
    private TemplateRegistry aRI;
    NPCRegistry aRJ;
    private hj aRK;
    private static final /* synthetic */ String aRL;
    private static final /* synthetic */ String aRM;
    private static final /* synthetic */ String aRN;
    private static final /* synthetic */ String aRO;
    private static final /* synthetic */ String aRP;
    private static final /* synthetic */ String aRQ;
    private static final /* synthetic */ String aRR;
    private static final /* synthetic */ String aRS;
    private static final /* synthetic */ String aRT;
    private static final /* synthetic */ String aRU;
    private static final /* synthetic */ String aRV;
    private static final /* synthetic */ String aRW;
    private static final /* synthetic */ String aRX;
    private static final /* synthetic */ String aRY;
    private static final /* synthetic */ String aRZ;
    private static final /* synthetic */ String aSa;
    private static final /* synthetic */ String aSb;
    private static final /* synthetic */ String aSc;
    private static final /* synthetic */ String aSd;
    private static final /* synthetic */ String aSe;
    private static final /* synthetic */ String aSf;
    private static final /* synthetic */ String aSg;
    private static final /* synthetic */ String aSh;
    private static final /* synthetic */ String aSi;
    private static final /* synthetic */ String aSj;
    private static final /* synthetic */ String aSk;
    private static final /* synthetic */ String aSl;
    private static final /* synthetic */ String aSm;
    private static final /* synthetic */ String aSn;
    private static final /* synthetic */ String aSo;
    private static final /* synthetic */ String aSp;
    private static final /* synthetic */ String aSq;
    private static final /* synthetic */ String aSr;
    private static final /* synthetic */ String aSs;
    private static final /* synthetic */ String aSt;
    private static final /* synthetic */ String aSu;
    private static final /* synthetic */ String aSv;
    private static final /* synthetic */ String aSw;
    private static final /* synthetic */ String aSx;
    private static final /* synthetic */ String aSy;
    private static final /* synthetic */ String aSz;
    private static final /* synthetic */ String aSA;
    private static final /* synthetic */ String aSB;
    private static final /* synthetic */ String aSC;
    private static final /* synthetic */ String aSD;
    private static final /* synthetic */ String aSE;
    private static final /* synthetic */ String aSF;
    private static final /* synthetic */ String aSG;
    private static final /* synthetic */ String aSH;
    private static final /* synthetic */ String aSI;
    private static final /* synthetic */ String aSJ;
    private static final /* synthetic */ String aSK;
    private static final /* synthetic */ String aSL;
    private static final /* synthetic */ String aSM;
    private static final /* synthetic */ String aSN;
    private static final /* synthetic */ String aSO;
    private static final /* synthetic */ String aSP;
    private static final /* synthetic */ String aSQ;
    private static final /* synthetic */ String aSR;
    private static final /* synthetic */ String aSS;
    private static final /* synthetic */ String aST;
    private static final /* synthetic */ String aSU;
    private static final /* synthetic */ String aSV;
    private static final /* synthetic */ String aSW;
    private static final /* synthetic */ String aSX;
    private static final /* synthetic */ String aSY;
    private static final /* synthetic */ String aSZ;
    private static final /* synthetic */ String aTa;
    private static final /* synthetic */ String aTb;
    private static final /* synthetic */ String aTc;
    private static final /* synthetic */ String aTd;
    private static final /* synthetic */ String aTe;
    private static final /* synthetic */ String aTf;

    @Override
    public NPCRegistry a(NPCDataStore nPCDataStore) {
        hh hh2 = new hh(nPCDataStore, this, aRL + UUID.randomUUID().toString());
        this.aRs.add(hh2);
        return hh2;
    }

    @Override
    public NPCRegistry a(String string, NPCDataStore nPCDataStore) {
        hh hh2 = new hh(nPCDataStore, this, string);
        this.aRH.put(string, hh2);
        return hh2;
    }

    private NPCDataStore d(File file) {
        YamlStorage yamlStorage = new YamlStorage(new File(file, gw.STORAGE_FILE.asString()), aRM);
        if (!yamlStorage.oJ()) {
            return null;
        }
        return SimpleNPCDataStore.a(yamlStorage);
    }

    private void ag(boolean bl2) {
        for (NPCRegistry nPCRegistry : Arrays.asList(this.aRz, this.aRJ)) {
            if (nPCRegistry == null) continue;
            if (bl2) {
                if (nPCRegistry == this.aRz) {
                    this.po();
                } else {
                    nPCRegistry.nA();
                }
            }
            if (SpigotUtil.oF() && !this.isEnabled()) {
                return;
            }
            nPCRegistry.b(DespawnReason.RELOAD);
        }
    }

    @Override
    public AsyncChunkCache ia() {
        if (this.aRt == null) {
            this.aRt = new AsyncChunkCache(this, Runtime.getRuntime().availableProcessors() > 12 ? 4 : 2, gw.NEXUS_PATHFINDER_ASYNC_CHUNK_CACHE_TTL.asDuration().toMillis());
        }
        return this.aRt;
    }

    @Override
    public BehaviorRegistry ib() {
        return this.aRu;
    }

    @Override
    public CommandManager ic() {
        return this.aRv;
    }

    public NPCDataStore oY() {
        return this.aRE;
    }

    public hd oZ() {
        return this.aRG;
    }

    @Override
    public ExpressionRegistry ig() {
        return this.arT;
    }

    @Override
    public LocationLookup ii() {
        return this.aRx;
    }

    @Override
    public NPCRegistry bo(String string) {
        if (string.equals(this.aRz.jx())) {
            return this.aRz;
        }
        return this.aRH.get(string);
    }

    @Override
    public NMSHelper ij() {
        return this.aRy;
    }

    @Override
    public Iterable<NPCRegistry> ik() {
        return () -> new gj(this);
    }

    @Override
    public NPCRegistry il() {
        return this.aRz;
    }

    public hd pa() {
        return this.aRG;
    }

    @Override
    public ClassLoader iF() {
        return this.getClassLoader();
    }

    public gn pb() {
        return this.aRB;
    }

    public jB pc() {
        return this.aRF;
    }

    public jW pd() {
        return this.shops;
    }

    @Override
    public TemplateRegistry io() {
        return this.aRI;
    }

    @Override
    public NPCRegistry ip() {
        return this.aRJ;
    }

    @Override
    public TraitFactory iq() {
        return this.aRK;
    }

    private void pe() {
        this.arT = new ExpressionRegistry();
        this.arT.a(new hH());
        this.aRu = new hN(this.arT);
    }

    private void pf() {
        this.pg();
        we we2 = new we(this);
        we2.RN();
        we2.a(wl.dKt);
        we2.c(wf.RJ().fG(aRN).fH(aRO).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aRR).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aRS).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aRT).fI(aRU).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aRV).fI(aRU).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aRW).fI(aRX).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aRY).fI(aRX).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aRZ).fI(aRX).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSa).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSb).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSc).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSd).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSe).fI(aSf).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aSg).fH(aSh).fI(aSi).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSj).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSk).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSl).fI(aRP).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSm).fI(aRX).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aRN).fH(aSn).fI(aRX).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aSo).fH(aSp).fI(aSq).an(aSr, aSs).an(aRN, aRQ).RK());
        we2.c(wf.RJ().fG(aSo).fH(aSt).fI(aSq).an(aSr, aSs).an(aRN, aRQ).RK());
    }

    private void pg() {
        Path path2 = this.getDataFolder().toPath().resolve(aSu);
        if (!Files.isDirectory(path2, new LinkOption[0])) {
            return;
        }
        try (Stream<Path> stream = Files.walk(path2, new FileVisitOption[0]);){
            Iterator iterator = stream.filter(path -> path.getFileName().toString().endsWith(aTf)).iterator();
            while (iterator.hasNext()) {
                boolean bl2;
                Path path3 = (Path)iterator.next();
                try (JarFile jarFile = new JarFile(path3.toFile());){
                    bl2 = jarFile.stream().anyMatch(jarEntry -> jarEntry.getName().startsWith(aTe));
                }
                if (bl2) continue;
                Files.deleteIfExists(path3);
            }
        }
        catch (IOException iOException) {
            throw new IllegalStateException(aSv, iOException);
        }
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        Object[] objectArray = new Object[]{commandSender, this.aRG == null ? null : this.aRG.l(commandSender)};
        return this.aRv.b(command, stringArray, commandSender, objectArray);
    }

    public void ph() {
        if (this.enabled) {
            this.po();
            this.aRD = false;
        }
    }

    public void onDisable() {
        if (!this.enabled) {
            return;
        }
        gR.py();
        this.ag(this.aRD);
        HandlerList.unregisterAll((Plugin)this);
        this.aRu = null;
        this.aRI = null;
        this.aRz = null;
        this.aRx = null;
        if (this.aRt != null) {
            this.aRt.shutdown();
            this.aRt = null;
        }
        this.enabled = false;
        this.aRD = true;
        if.shutdown();
        hQ.qg();
        lc.shutdown();
        NexusCoreAPI.shutdown();
        if (this.aRA) {
            PacketEvents.getAPI().terminate();
        }
        this.aRF.close();
        this.aRF = null;
    }

    public void onEnable() {
        this.pf();
        lg.sS();
        NexusCoreAPI.a(this);
        this.aRw = new gv(this.getDataFolder());
        this.pk();
        try {
            lc.sG();
        }
        catch (Exception exception) {
            if (Messaging.ow()) {
                exception.printStackTrace();
            }
            Messaging.b(aSw, this.getDescription().getVersion());
            lc.shutdown();
            NexusCoreAPI.shutdown();
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        this.aRE = this.d(this.getDataFolder());
        this.pe();
        this.shops = new jW(new YamlStorage(new File(this.getDataFolder(), aSx), aSy));
        if (this.aRE == null || !this.shops.rK()) {
            Messaging.b(aSz, new Object[0]);
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        this.aRK = new hj(this);
        Bukkit.getPluginManager().registerEvents((Listener)this.aRK, (Plugin)this);
        this.aRz = new hh(this.aRE, this, aSA);
        this.aRJ = new hh(new MemoryNPCDataStore(), this, aSB);
        this.aRx = new LocationLookup(this.aRz);
        this.aRx.a(NexusCoreAPI.im(), 0L, 5L);
        this.aRG = new hd(this);
        this.pl();
        this.aRI = new TemplateRegistry(new File(this.getDataFolder(), aSC).toPath());
        if (!new File(this.getDataFolder(), aSD).exists()) {
            new File(this.getDataFolder(), aSD).mkdir();
        }
        Bukkit.getPluginManager().registerEvents((Listener)new fL(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new Placeholders(), (Plugin)this);
        Plugin plugin = Bukkit.getPluginManager().getPlugin(aSE);
        if (plugin != null && plugin.isEnabled()) {
            new gm(this.aRG).register();
        }
        this.pj();
        this.pi();
        lc.load(this.aRv);
        Bukkit.getMessenger().registerOutgoingPluginChannel((Plugin)this, aSF);
        this.aRv.a(this);
        this.aRv.i(command -> aTc + command.km()[0] + (command.ks().length > 0 && !command.ks()[0].isEmpty() ? aTd + command.ks()[0] : ""));
        if (NexusCoreAPI.in().a(new gk(this), 1L) == null) {
            Messaging.b(aSG, new Object[0]);
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
        }
        try {
            Class.forName(aSH);
            this.aRF = new jA(this);
        }
        catch (ClassNotFoundException classNotFoundException) {
            this.aRF = new jw(this);
        }
    }

    @Override
    public void iG() {
        Messaging.b(aSI, new Object[0]);
        Bukkit.getPluginManager().disablePlugin((Plugin)this);
    }

    public void onLoad() {
        if (SpigotUtil.oF()) {
            return;
        }
        try {
            PacketEvents.setAPI((PacketEventsAPI)SpigotPacketEventsBuilder.build((Plugin)this));
            PacketEvents.getAPI().load();
            this.aRA = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public void ad(Class<?> clazz) {
        try {
            this.aRv.d(clazz);
        }
        catch (Throwable throwable) {
            Messaging.a(aSJ, new Object[0]);
            throwable.printStackTrace();
        }
    }

    private void pi() {
        this.aRv.a(new eu(this));
        this.aRv.d(gz.class);
        this.aRv.d(gA.class);
        this.aRv.d(gD.class);
        this.aRv.d(gF.class);
        this.aRv.d(gH.class);
        this.aRv.d(gI.class);
    }

    public void hs() {
        this.getServer().getPluginManager().callEvent((Event)new NexusPreReloadEvent());
        this.aRC.cancel();
        gR.py();
        this.aRw.hs();
        this.ag(false);
        if.reset();
        hQ.qg();
        this.aRI = new TemplateRegistry(new File(this.getDataFolder(), aSC).toPath());
        this.aRE.nl();
        this.aRE.b(this.aRz);
        this.shops.rK();
        this.shops.rJ();
        this.aRC = new lk().a((Plugin)this, 0L, 1L);
        this.getServer().getPluginManager().callEvent((Event)new NexusReloadEvent());
    }

    @Override
    public void bp(String string) {
        this.aRH.remove(string);
    }

    void V(int n2) {
        NexusCoreAPI.in().a(new gl(this), n2, (long)n2);
    }

    @Override
    public void b(NPCDataStore nPCDataStore) {
        if (nPCDataStore == null) {
            throw new IllegalArgumentException(aSK);
        }
        this.ag(true);
        this.aRE = nPCDataStore;
        this.aRz = new hh(this.aRE, this, aSL + UUID.randomUUID().toString());
        this.aRE.b(this.aRz);
    }

    private void pj() {
        try {
            RegisteredServiceProvider registeredServiceProvider = Bukkit.getServicesManager().getRegistration(Economy.class);
            if (registeredServiceProvider != null && registeredServiceProvider.getProvider() != null) {
                Economy economy = (Economy)registeredServiceProvider.getProvider();
                Bukkit.getPluginManager().registerEvents((Listener)new gu(economy), (Plugin)this);
            }
            Messaging.a(aSM, new Object[0]);
        }
        catch (NoClassDefFoundError noClassDefFoundError) {
            // empty catch block
        }
    }

    private void pk() {
        Locale locale = Locale.getDefault();
        String string = gw.LOCALE.asString();
        if (!string.isEmpty()) {
            String[] stringArray = string.split(aSN);
            switch (stringArray.length) {
                case 1: {
                    locale = new Locale(stringArray[0]);
                    break;
                }
                case 2: {
                    locale = new Locale(stringArray[0], stringArray[1]);
                    break;
                }
                case 3: {
                    locale = new Locale(stringArray[0], stringArray[1], stringArray[2]);
                    break;
                }
            }
        }
        Translator.b(new File(this.getDataFolder(), aSO), locale);
        if (!locale.getLanguage().equals(aSP)) {
            Messaging.a(aSQ, locale.getLanguage());
        }
    }

    protected int hw() {
        return 2463;
    }

    private void pl() {
        File file = new File(this.getDataFolder(), aSR);
        try {
            Files.createDirectories(file.toPath().getParent(), new FileAttribute[0]);
            InputStream inputStream = this.getResource(aSS);
            if (inputStream == null) {
                inputStream = this.getResource(aSR);
            }
            if (inputStream == null) {
                throw new IOException(aST);
            }
            try (InputStream inputStream2 = inputStream;){
                Files.copy(inputStream2, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        }
        catch (IOException iOException) {
            throw new IllegalStateException(aSU, iOException);
        }
    }

    void pm() {
        int n2 = this.hw();
        if (n2 <= 0) {
            return;
        }
        try {
            fU fU2 = new fU(this, n2);
            fU2.a(new gf(aSV, () -> this.aRz == null ? 0 : Iterables.size((Iterable)this.aRz)));
            fU2.a(new gf(aSW, () -> this.aRz == null ? 0 : (int)this.aRI.nD().stream().filter(template -> !template.nC().getNamespace().equals(aSA)).count()));
            fU2.a(new ge(aSX, () -> Locale.getDefault().getLanguage()));
            fU2.a(new fW(aSY, () -> {
                HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
                for (NPC nPC : this.aRz) {
                    for (Trait trait : nPC.nd()) {
                        if (!this.aRK.e(trait)) continue;
                        hashMap.put(trait.getName(), hashMap.getOrDefault(trait.getName(), 0) + 1);
                    }
                }
                return hashMap;
            }));
        }
        catch (Exception exception) {
            Messaging.a(aSZ, exception.getMessage());
        }
    }

    public void pn() {
        if (this.aRE == null) {
            return;
        }
        if (SpigotUtil.oF() && this.isEnabled()) {
            this.a(false, null);
            return;
        }
        this.aRE.c(this.aRz);
        this.shops.rL();
        this.shops.nm();
        this.aRE.nm();
    }

    public void a(boolean bl2, Runnable runnable) {
        Object object2;
        if (this.aRE == null) {
            if (runnable != null) {
                runnable.run();
            }
            return;
        }
        if (!SpigotUtil.oF()) {
            if (bl2) {
                this.po();
            } else {
                this.pn();
            }
            if (runnable != null) {
                runnable.run();
            }
            return;
        }
        ArrayList<NPC> arrayList = new ArrayList<NPC>();
        for (Object object2 : this.aRz) {
            arrayList.add((NPC)object2);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        object2 = () -> {
            if (!atomicBoolean.compareAndSet(false, true)) {
                return;
            }
            Runnable runnable2 = () -> {
                NPCDataStore nPCDataStore = this.aRE;
                synchronized (nPCDataStore) {
                    this.shops.rL();
                    if (bl2) {
                        this.shops.nn();
                        this.aRE.nn();
                    } else {
                        this.shops.nm();
                        this.aRE.nm();
                    }
                }
                if (runnable != null) {
                    runnable.run();
                }
            };
            if (NexusCoreAPI.in().i(runnable2) == null) {
                runnable2.run();
            }
        };
        if (arrayList.isEmpty()) {
            object2.run();
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
        for (NPC nPC : arrayList) {
            AtomicBoolean atomicBoolean2 = new AtomicBoolean();
            Runnable runnable2 = () -> this.a(atomicBoolean2, nPC, atomicInteger, (Runnable)object2);
            CurrentLocation currentLocation = nPC.n(CurrentLocation.class);
            Location location = currentLocation == null ? null : currentLocation.getLocation();
            SchedulerTask schedulerTask = location == null || location.getWorld() == null ? NexusCoreAPI.in().i(runnable2) : NexusCoreAPI.in().b(location, runnable2);
            if (schedulerTask != null) continue;
            runnable2.run();
        }
    }

    public void po() {
        if (this.aRE == null) {
            return;
        }
        this.aRE.c(this.aRz);
        this.shops.rL();
        this.shops.nn();
        this.aRE.nn();
    }

    @Override
    public /* synthetic */ NPCSelector if() {
        return this.oZ();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private /* synthetic */ void a(AtomicBoolean atomicBoolean, NPC nPC, AtomicInteger atomicInteger, Runnable runnable) {
        if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            NPCDataStore nPCDataStore = this.aRE;
            synchronized (nPCDataStore) {
                if (this.aRz.N(nPC.mY()) == nPC) {
                    this.aRE.ai(nPC);
                } else {
                    this.aRE.ah(nPC);
                }
            }
        }
        catch (Throwable throwable) {
            this.getLogger().log(Level.SEVERE, aTa + nPC.mY() + aTb, throwable);
        }
        finally {
            if (atomicInteger.decrementAndGet() == 0) {
                runnable.run();
            }
        }
    }

    static {
        aRL = nL.h("iUFE2vwKfx5t+A==", -1228806243);
        aRM = nL.h("BwwdWW+Kk4egcX+dLroXCg==", 2118959931);
        aRN = nL.h("EzfkQIjImW7MBw==", -452852931);
        aRO = nL.h("gLeZzLhXWG05YjGmDJnhQ6VJS7j25lghc/k=", -1138176740);
        aRP = nL.h("VRaX9w5S", 1431582286);
        aRQ = nL.h("LZqFgTozIXfnKvIb+3E3ydh5", -1455743915);
        aRR = nL.h("mvu4SJmOxlh+Ca466w==", 1321922083);
        aRS = nL.h("U9N0TUssPSLNItEVEA==", 1653127314);
        aRT = nL.h("63LbbKEAsnEp5cV6158m", 662930222);
        aRU = nL.h("SkQk9tY=", 1775428978);
        aRV = nL.h("OKsxNYWTx8cD3CjagFuKJFdN", 1994599284);
        aRW = nL.h("hWHroKzqbx/M3+v+32SBOpk+MYZVWCGcgQ==", 756647986);
        aRX = nL.h("+BORLbI=", -2014197053);
        aRY = nL.h("TtFe5EVA1JeGa1KvtPsDoxlkA/lehA==", -1206541457);
        aRZ = nL.h("nbsBllfSMNqFXzdsj/H7W9c2L2Y+VKXTo00kQxU5xe08MBvH", -346264923);
        aSa = nL.h("7gnVOoYta9guV5igJTaEuwOI9xsCCZy8h9rFMkPs0NU=", -82497379);
        aSb = nL.h("WhiHnmHfN14XFAZl9Q==", 152776531);
        aSc = nL.h("PIxsMkdAnR+9hSt666IST2REFicL2psw2Drw+5ZZ", 1161971587);
        aSd = nL.h("GASfxz2ldOvAdAbtLIWW6fpTMNPvfcsq0wdI9tGR", 842882203);
        aSe = nL.h("h/0m4qCZ", -958830973);
        aSf = nL.h("RFP5jPs=", -1424204440);
        aSg = nL.h("DEw5jdyd/H/c7j6qbg==", 330136427);
        aSh = nL.h("0S/b8iB7iCA=", -1823687691);
        aSi = nL.h("ZKtytxs=", 418390765);
        aSj = nL.h("G5y6M4FDaa7ClUhRdBobWo5fc67wXcTkcU1aSpOkPQri", -1781484334);
        aSk = nL.h("pAVb3ZXr7DA4jWYVTg59mf1l9BUkqx7wjaZEpuc1vH5XI+FDRAixYTVl", -955286681);
        aSl = nL.h("6VWmdvvwsptjtqQAMsoITSbldw8lpY6gkRLh4QhGrXXIE9x/06hf45wn", 724430086);
        aSm = nL.h("P4GWFTG85V0iuCKbwaAuU2a8Gv5GsVMO", -573218584);
        aSn = nL.h("DUGXkH2im6NafViO1EGVDxwR1NuAsxLyNwGcvG4=", -1851624193);
        aSo = nL.h("MsaoTuSA+nIkJlDK", 1104197);
        aSp = nL.h("ZeYd9lva422M/1gFHb2r+CudGoxxww==", -322084799);
        aSq = nL.h("Ds2ANUk=", 1738699250);
        aSr = nL.h("uR0vmPr5pcEI1WV08E51+tJfdAhGzNKt8I2i6tvyFg==", 586292278);
        aSs = nL.h("ewXYEzJzMy7o7R+c5//KHMqCiu5HHdFuSpW8FT7CkhK9cJ7Mqizr", -1086827509);
        aSt = nL.h("lIwKZ/pPC9bqKzjTnVafY1WLkpP1Rsht9FD0dxfwji1U", 424208017);
        aSu = nL.h("zk0F", 562841861);
        aSv = nL.h("P0bNrcsiPrk7RFcvsXTOhOhE5TW+KHEA1VrV+t5XG2EAzdL43EMYfQFyONjD", 1157775966);
        aSw = nL.h("KU6o6MT6Bj/mwHI3UbpD88vsWrtGC0Ci/jYh/75jZ6xo5S3o/0oumPM6QA==", 1646360231);
        aSx = nL.h("n9S36muvQJZO", 101941658);
        aSy = nL.h("yquUu2zHqsMOQG3qyRw=", 1092440189);
        aSz = nL.h("2qYERK9DLfU2PyELmr1FyQXYYQJ4NEPWGEQ=", -492799882);
        aSA = nL.h("gQbtqwNFa9g=", 514699224);
        aSB = nL.h("+05QwoGn6S43vHHr946EAp1u", 132528398);
        aSC = nL.h("Fzc6DeWmyPCc", 902914110);
        aSD = nL.h("YNhjS8o=", -2084406326);
        aSE = nL.h("zNYVfhBsRIwuOP5u86o=", 1038731326);
        aSF = nL.h("MwpyDipSfbeGDA==", 1676932654);
        aSG = nL.h("CqnsSDdtsFaq5HMv4kTjTFRjBxXG2IBl", -998637525);
        aSH = nL.h("g0jw+cJu7JmlRoMBDKQ2OlAUMMjGW/nxqNJBIHoxMFcy2X3N", 1119291534);
        aSI = nL.h("rdDEz7FaHBNeGcphifzilG+04kE71k3i2lpOadDUag==", 1725771275);
        aSJ = nL.h("Up4DGsRZVnoAuwd7gH0txsIQVAy83wqAP3EudUDA7A==", 1130965858);
        aSK = nL.h("JmSOcvjsv4h5YL2HPnfrRA==", 1224031864);
        aSL = nL.h("nkd2psY/SFDP+sVdDk99IA==", -821528886);
        aSM = nL.h("URIEdPjgHqU3KZwyBK5L/g+o21KGv/E=", -599831023);
        aSN = nL.h("vJs/AEs=", -492389765);
        aSO = nL.h("/qaQcw==", -343695733);
        aSP = nL.h("zH4=", 221790653);
        aSQ = nL.h("ncp177OhPZpW0s6Qa8hj74jMNC85H8fQIYQTqNeHdN8xbczQcIM54uoV", 1663679002);
        aSR = nL.h("sukVRxj/5rnk6d6IPT1uoghQ8Qtfp3fGH1ZWtg==", 487644562);
        aSS = nL.h("737jsMpzKg2IiqomZ+SOiaYIbK3lBR6Mcfi4ud4Bf6hR5g0=", -930468717);
        aST = nL.h("MH3OEKp0EbntZno0DwMQTZmMu8Pv4yh5tGhHOj+syrPpW+0=", 1079884567);
        aSU = nL.h("QC7MH2AzX+ET+KpRLZeIPKzqpD6q/zcCmHPOjuh7Pt1pPvpHyh2EZoJtBtSF3w==", 108507975);
        aSV = nL.h("1QrC8FLwcXnbwQ==", 1843688792);
        aSW = nL.h("PemrW+XWcgB+z8EXse4r", -2033950940);
        aSX = nL.h("He2ohBW4", 1594673656);
        aSY = nL.h("qziP4ZZ6", -1296062761);
        aSZ = nL.h("Klpt3iNaSxmYmg6vYP7nLnpe7zmZrviQ7FnjfJ0NXwj3P3pfTqz6Q2I=", -1050036488);
        aTa = nL.h("yULBdDRytx8JqqWIo0zyGGOa5ps=", -1349935810);
        aTb = nL.h("4EPqHylqVs5u7ijlhPhZllg3REZC", -1525709720);
        aTc = nL.h("/Q1a8PH6qw7oL24DA0kk/l8F", 1226239630);
        aTd = nL.h("Rw==", 508965509);
        aTe = nL.h("JQrqkEDI0PLXrq4=", 1433712291);
        aTf = nL.h("ewKVu3R/XdQVjgnxp/o=", -1493115883);
    }
}

