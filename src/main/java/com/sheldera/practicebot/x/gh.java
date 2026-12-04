package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.PacketEvents;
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
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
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
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class gh extends JavaPlugin implements NexusPlugin {
   final List<NPCRegistry> aRs = new ArrayList<>();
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
   final Map<String, NPCRegistry> aRH = new HashMap<>();
   private TemplateRegistry aRI;
   NPCRegistry aRJ;
   private hj aRK;

   @Override
   public NPCRegistry a(NPCDataStore var1) {
      hh var2 = new hh(var1, this, aRL + UUID.randomUUID().toString());
      this.aRs.add(var2);
      return var2;
   }

   @Override
   public NPCRegistry a(String var1, NPCDataStore var2) {
      hh var3 = new hh(var2, this, var1);
      this.aRH.put(var1, var3);
      return var3;
   }

   private NPCDataStore d(File var1) {
      YamlStorage var2 = new YamlStorage(new File(var1, gw.STORAGE_FILE.asString()), aRM);
      return !var2.oJ() ? null : SimpleNPCDataStore.a(var2);
   }

   private void ag(boolean var1) {
      for (NPCRegistry var3 : Arrays.asList(this.aRz, this.aRJ)) {
         if (var3 != null) {
            if (var1) {
               if (var3 == this.aRz) {
                  this.po();
               } else {
                  var3.nA();
               }
            }

            if (SpigotUtil.oF() && !this.isEnabled()) {
               return;
            }

            var3.b(DespawnReason.RELOAD);
         }
      }
   }

   @Override
   public AsyncChunkCache ia() {
      if (this.aRt == null) {
         this.aRt = new AsyncChunkCache(
            this, Runtime.getRuntime().availableProcessors() > 12 ? 4 : 2, gw.NEXUS_PATHFINDER_ASYNC_CHUNK_CACHE_TTL.asDuration().toMillis()
         );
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
   public NPCRegistry bo(String var1) {
      return (NPCRegistry)(var1.equals(this.aRz.jx()) ? this.aRz : this.aRH.get(var1));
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
      we var1 = new we(this);
      var1.RN();
      var1.a(wl.dKt);
      var1.c(wf.RJ().fG(aRN).fH(aRO).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aRR).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aRS).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aRT).fI(aRU).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aRV).fI(aRU).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aRW).fI(aRX).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aRY).fI(aRX).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aRZ).fI(aRX).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSa).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSb).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSc).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSd).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSe).fI(aSf).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aSg).fH(aSh).fI(aSi).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSj).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSk).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSl).fI(aRP).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSm).fI(aRX).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aRN).fH(aSn).fI(aRX).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aSo).fH(aSp).fI(aSq).an(aSr, aSs).an(aRN, aRQ).RK());
      var1.c(wf.RJ().fG(aSo).fH(aSt).fI(aSq).an(aSr, aSs).an(aRN, aRQ).RK());
   }

   private void pg() {
      Path var1 = this.getDataFolder().toPath().resolve(aSu);
      if (Files.isDirectory(var1)) {
         try {
            try (Stream var2 = Files.walk(var1)) {
               Iterator var3 = var2.filter(var0 -> var0.getFileName().toString().endsWith(aTf)).iterator();

               while (var3.hasNext()) {
                  Path var4 = (Path)var3.next();
                  JarFile var6 = new JarFile(var4.toFile());

                  boolean var5;
                  try {
                     var5 = var6.stream().anyMatch(var0 -> var0.getName().startsWith(aTe));
                  } catch (Throwable var11) {
                     try {
                        var6.close();
                     } catch (Throwable var10) {
                        var11.addSuppressed(var10);
                     }

                     throw var11;
                  }

                  var6.close();
                  if (!var5) {
                     Files.deleteIfExists(var4);
                  }
               }
            }
         } catch (IOException var13) {
            throw new IllegalStateException(aSv, var13);
         }
      }
   }

   @Override
   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      Object[] var5 = new Object[]{var1, this.aRG == null ? null : this.aRG.l(var1)};
      return this.aRv.b(var2, var4, var1, var5);
   }

   public void ph() {
      if (this.enabled) {
         this.po();
         this.aRD = false;
      }
   }

   @Override
   public void onDisable() {
      if (this.enabled) {
         gR.py();
         this.ag(this.aRD);
         HandlerList.unregisterAll(this);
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
         IfHelper.shutdown();
         hQ.qg();
         lc.shutdown();
         NexusCoreAPI.shutdown();
         if (this.aRA) {
            PacketEvents.getAPI().terminate();
         }

         this.aRF.close();
         this.aRF = null;
      }
   }

   @Override
   public void onEnable() {
      this.pf();
      lg.sS();
      NexusCoreAPI.a(this);
      this.aRw = new gv(this.getDataFolder());
      this.pk();

      try {
         lc.sG();
      } catch (Exception var4) {
         if (Messaging.ow()) {
            var4.printStackTrace();
         }

         Messaging.b(aSw, this.getDescription().getVersion());
         lc.shutdown();
         NexusCoreAPI.shutdown();
         Bukkit.getPluginManager().disablePlugin(this);
         return;
      }

      this.aRE = this.d(this.getDataFolder());
      this.pe();
      this.shops = new jW(new YamlStorage(new File(this.getDataFolder(), aSx), aSy));
      if (this.aRE != null && this.shops.rK()) {
         this.aRK = new hj(this);
         Bukkit.getPluginManager().registerEvents(this.aRK, this);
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

         Bukkit.getPluginManager().registerEvents(new fL(this), this);
         Bukkit.getPluginManager().registerEvents(new Placeholders(), this);
         Plugin var1 = Bukkit.getPluginManager().getPlugin(aSE);
         if (var1 != null && var1.isEnabled()) {
            new gm(this.aRG).register();
         }

         this.pj();
         this.pi();
         lc.load(this.aRv);
         Bukkit.getMessenger().registerOutgoingPluginChannel(this, aSF);
         this.aRv.a(this);
         this.aRv.i(var0 -> aTc + var0.km()[0] + (var0.ks().length > 0 && !var0.ks()[0].isEmpty() ? aTd + var0.ks()[0] : ""));
         if (NexusCoreAPI.in().a(new gk(this), 1L) == null) {
            Messaging.b(aSG);
            Bukkit.getPluginManager().disablePlugin(this);
         }

         try {
            Class.forName(aSH);
            this.aRF = new jA(this);
         } catch (ClassNotFoundException var3) {
            this.aRF = new jw(this);
         }
      } else {
         Messaging.b(aSz);
         Bukkit.getPluginManager().disablePlugin(this);
      }
   }

   @Override
   public void iG() {
      Messaging.b(aSI);
      Bukkit.getPluginManager().disablePlugin(this);
   }

   @Override
   public void onLoad() {
      if (!SpigotUtil.oF()) {
         try {
            PacketEvents.setAPI(SpigotPacketEventsBuilder.build(this));
            PacketEvents.getAPI().load();
            this.aRA = true;
         } catch (Throwable var2) {
         }
      }
   }

   public void ad(Class<?> var1) {
      try {
         this.aRv.d(var1);
      } catch (Throwable var3) {
         Messaging.a(aSJ);
         var3.printStackTrace();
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
      this.getServer().getPluginManager().callEvent(new NexusPreReloadEvent());
      this.aRC.cancel();
      gR.py();
      this.aRw.hs();
      this.ag(false);
      IfHelper.reset();
      hQ.qg();
      this.aRI = new TemplateRegistry(new File(this.getDataFolder(), aSC).toPath());
      this.aRE.nl();
      this.aRE.b(this.aRz);
      this.shops.rK();
      this.shops.rJ();
      this.aRC = new lk().a(this, 0L, 1L);
      this.getServer().getPluginManager().callEvent(new NexusReloadEvent());
   }

   @Override
   public void bp(String var1) {
      this.aRH.remove(var1);
   }

   void V(int var1) {
      NexusCoreAPI.in().a(new gl(this), var1, var1);
   }

   @Override
   public void b(NPCDataStore var1) {
      if (var1 == null) {
         throw new IllegalArgumentException(aSK);
      } else {
         this.ag(true);
         this.aRE = var1;
         this.aRz = new hh(this.aRE, this, aSL + UUID.randomUUID().toString());
         this.aRE.b(this.aRz);
      }
   }

   private void pj() {
      try {
         RegisteredServiceProvider var1 = Bukkit.getServicesManager().getRegistration(Economy.class);
         if (var1 != null && var1.getProvider() != null) {
            Economy var2 = (Economy)var1.getProvider();
            Bukkit.getPluginManager().registerEvents(new gu(var2), this);
         }

         Messaging.a(aSM);
      } catch (NoClassDefFoundError var3) {
      }
   }

   private void pk() {
      Locale var1 = Locale.getDefault();
      String var2 = gw.LOCALE.asString();
      if (!var2.isEmpty()) {
         String[] var3 = var2.split(aSN);
         switch (var3.length) {
            case 1:
               var1 = new Locale(var3[0]);
               break;
            case 2:
               var1 = new Locale(var3[0], var3[1]);
               break;
            case 3:
               var1 = new Locale(var3[0], var3[1], var3[2]);
         }
      }

      Translator.b(new File(this.getDataFolder(), aSO), var1);
      if (!var1.getLanguage().equals(aSP)) {
         Messaging.a(aSQ, var1.getLanguage());
      }
   }

   protected int hw() {
      return 2463;
   }

   private void pl() {
      File var1 = new File(this.getDataFolder(), aSR);

      try {
         Files.createDirectories(var1.toPath().getParent());
         InputStream var2 = this.getResource(aSS);
         if (var2 == null) {
            var2 = this.getResource(aSR);
         }

         if (var2 == null) {
            throw new IOException(aST);
         } else {
            InputStream var3 = var2;

            try {
               Files.copy(var3, var1.toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (Throwable var7) {
               if (var2 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var2 != null) {
               var2.close();
            }
         }
      } catch (IOException var8) {
         throw new IllegalStateException(aSU, var8);
      }
   }

   void pm() {
      int var1 = this.hw();
      if (var1 > 0) {
         try {
            fU var2 = new fU(this, var1);
            var2.a(new gf(aSV, () -> this.aRz == null ? 0 : Iterables.size(this.aRz)));
            var2.a(new gf(aSW, () -> this.aRz == null ? 0 : (int)this.aRI.nD().stream().filter(var0 -> !var0.nC().getNamespace().equals(aSA)).count()));
            var2.a(new ge(aSX, () -> Locale.getDefault().getLanguage()));
            var2.a(new fW(aSY, () -> {
               HashMap var1x = new HashMap();

               for (NPC var3x : this.aRz) {
                  for (Trait var5 : var3x.nd()) {
                     if (this.aRK.e(var5)) {
                        var1x.put(var5.getName(), var1x.getOrDefault(var5.getName(), 0) + 1);
                     }
                  }
               }

               return var1x;
            }));
         } catch (Exception var3) {
            Messaging.a(aSZ, var3.getMessage());
         }
      }
   }

   public void pn() {
      if (this.aRE != null) {
         if (SpigotUtil.oF() && this.isEnabled()) {
            this.a(false, null);
         } else {
            this.aRE.c(this.aRz);
            this.shops.rL();
            this.shops.nm();
            this.aRE.nm();
         }
      }
   }

   public void a(boolean var1, Runnable var2) {
      if (this.aRE == null) {
         if (var2 != null) {
            var2.run();
         }
      } else if (!SpigotUtil.oF()) {
         if (var1) {
            this.po();
         } else {
            this.pn();
         }

         if (var2 != null) {
            var2.run();
         }
      } else {
         ArrayList var3 = new ArrayList();

         for (NPC var5 : this.aRz) {
            var3.add(var5);
         }

         AtomicBoolean var14 = new AtomicBoolean();
         Runnable var15 = () -> {
            if (var14.compareAndSet(false, true)) {
               Runnable var4 = () -> {
                  synchronized (this.aRE) {
                     this.shops.rL();
                     if (var1) {
                        this.shops.nn();
                        this.aRE.nn();
                     } else {
                        this.shops.nm();
                        this.aRE.nm();
                     }
                  }

                  if (var2 != null) {
                     var2.run();
                  }
               };
               if (NexusCoreAPI.in().i(var4) == null) {
                  var4.run();
               }
            }
         };
         if (var3.isEmpty()) {
            var15.run();
         } else {
            AtomicInteger var6 = new AtomicInteger(var3.size());

            for (NPC var8 : var3) {
               AtomicBoolean var9 = new AtomicBoolean();
               Runnable var10 = () -> {
                  if (var9.compareAndSet(false, true)) {
                     try {
                        synchronized (this.aRE) {
                           if (this.aRz.N(var8.mY()) == var8) {
                              this.aRE.ai(var8);
                           } else {
                              this.aRE.ah(var8);
                           }
                        }
                     } catch (Throwable var12x) {
                        this.getLogger().log(Level.SEVERE, aTa + var8.mY() + aTb, var12x);
                     } finally {
                        if (var6.decrementAndGet() == 0) {
                           var15.run();
                        }
                     }
                  }
               };
               CurrentLocation var11 = var8.n(CurrentLocation.class);
               Location var12 = var11 == null ? null : var11.getLocation();
               SchedulerTask var13 = var12 != null && var12.getWorld() != null ? NexusCoreAPI.in().b(var12, var10) : NexusCoreAPI.in().i(var10);
               if (var13 == null) {
                  var10.run();
               }
            }
         }
      }
   }

   public void po() {
      if (this.aRE != null) {
         this.aRE.c(this.aRz);
         this.shops.rL();
         this.shops.nn();
         this.aRE.nn();
      }
   }
}
