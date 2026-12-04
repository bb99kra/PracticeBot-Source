package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.stream.Stream;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectInputStream;

final class fn {
   private static final int aff = 6;
   private static final int afg = 10000;
   private static final int afh = 10000;
   private final eD afi;
   private final fI afj;
   private final fu afk;
   private final Map<UUID, fr> afl = new ConcurrentHashMap<>();
   private final fw afm;

   fn(fw var1, fI var2, eD var3, fu var4) {
      this.afm = var1;
      this.afj = var2;
      this.afi = var3;
      this.afk = var4;
   }

   void i(CommandSender var1) {
      if (!(var1 instanceof Player var2)) {
         this.a(var1, afn);
      } else {
         fr var3 = this.afl.get(var2.getUniqueId());
         if (var3 == null) {
            this.a(var1, afo);
         } else if (!var3.aiR.compareAndSet(true, false)) {
            this.a(var1, afp);
         } else {
            this.afk.g(var2, this.prefix() + afq);
            CompletableFuture.<File>supplyAsync(() -> this.a(var3)).whenComplete((var3x, var4) -> this.a(var2, () -> {
               if (var4 != null) {
                  var3.aiR.set(true);
                  this.afm.getLogger().log(Level.SEVERE, ain, var4);
                  this.a(var2, aio);
               } else {
                  this.afk.g(var2, this.prefix() + aip + this.ay(var3x.getPath()) + aiq + var3.aiP.size() + air);
                  fp var5 = new fp(var2, var3);
                  NexusCoreAPI.in().i(() -> this.b(var5));
               }
            }));
         }
      }
   }

   void fQ() {
      this.afl.clear();
   }

   File a(fs var1) {
      File var2 = new File(this.afm.getDataFolder(), afr);
      if (var1 == fs.LEGACY_NPC) {
         return new File(var2, afs);
      } else {
         return var1 == fs.LEGACY_YAML ? new File(var2, aft) : new File(var2, afu);
      }
   }

   void b(CommandSender var1, String var2, String var3) {
      if (!(var1 instanceof Player)) {
         this.a(var1, afv);
      } else {
         fs var4 = fs.parse(var2);
         if (var4 == null) {
            this.a(var1, afw);
         } else {
            Player var5 = (Player)var1;

            File var6;
            try {
               var6 = this.a(var4, var3);
            } catch (IllegalArgumentException | IOException var8) {
               this.a(var1, var8.getMessage());
               return;
            }

            this.afk.g(var5, this.prefix() + afx + this.ay(var6.getPath()) + afy);
            CompletableFuture.<fr>supplyAsync(() -> this.a(var4, var6)).whenComplete((var2x, var3x) -> this.a(var5, () -> {
               if (var3x != null) {
                  this.afm.getLogger().log(Level.SEVERE, ail, var3x);
                  this.a(var5, aim);
               } else {
                  this.afl.put(var5.getUniqueId(), var2x);
                  this.a(var5, var2x);
               }
            }));
         }
      }
   }

   fr j(Player var1) {
      return this.afl.get(var1.getUniqueId());
   }

   void f(CommandSender var1, String var2) {
      if (!(var1 instanceof Player)) {
         this.a(var1, afz);
      } else {
         fr var3 = this.afl.get(((Player)var1).getUniqueId());
         if (var3 == null) {
            this.a(var1, afA);
         } else {
            ft var4 = ft.parse(var2);
            if (var4 == null) {
               this.a(var1, afB);
            } else {
               var3.aiT = var4;
               this.a(var1, var3);
            }
         }
      }
   }

   private void a(fq var1, NPC var2) {
      var2.mU().c(NPC$Metadata.COLLIDABLE, var1.abR);
      var2.mU().c(NPC$Metadata.GLOWING, var1.aci);
      var2.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, !var1.aiG);
      var2.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, !var1.aiG);
      if (var1.aiH >= 0) {
         var2.mU().c(NPC$Metadata.TRACKING_RANGE, var1.aiH);
      }

      if (var1.aiC != null) {
         var2.l(ScoreboardTrait.class).setColor(var1.aiC);
      }

      if (var1.aiD) {
         LookClose var3 = var2.l(LookClose.class);
         var3.lookClose(true);
         if (var1.acC > 0.0) {
            var3.setRange(var1.acC);
         }
      }

      if (var1.aiE) {
         var2.l(MirrorTrait.class).setEnabled(true);
      } else if (var1.skinName != null && !var1.skinName.isEmpty() && var1.type == EntityType.PLAYER) {
         var2.l(SkinTrait.class).setSkinName(var1.skinName);
      }

      Equipment var6 = var2.l(Equipment.class);

      for (Entry var5 : var1.aiB.entrySet()) {
         var6.set((Equipment$EquipmentSlot)var5.getKey(), (ItemStack)var5.getValue());
      }

      for (Entry var8 : var1.aiz.entrySet()) {
         this.afi.a(var2, (eG)var8.getKey(), (List<eE>)var8.getValue());
      }

      if (var1.aiA > 0L) {
         this.afi.a(var2, var1.aiA);
      }
   }

   private File a(fr var1) {
      try {
         File var2 = new File(this.afm.getDataFolder(), afC + new SimpleDateFormat(afD).format(new Date()) + afE + var1.aiS.name().toLowerCase(Locale.ROOT));
         if (!var2.mkdirs() && !var2.isDirectory()) {
            throw new IOException(afF);
         } else {
            Path var3 = var1.aiQ.toPath();
            if (var1.aiQ.isFile()) {
               Files.copy(var3, new File(var2, var1.aiQ.getName()).toPath(), StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING);
               return var2;
            } else {
               try (Stream var4 = Files.walk(var3)) {
                  var4.forEach(var2x -> {
                     try {
                        Path var3x = var3.relativize(var2x);
                        Path var4x = var2.toPath().resolve(var3x);
                        if (Files.isDirectory(var2x)) {
                           Files.createDirectories(var4x);
                        } else {
                           Files.createDirectories(var4x.getParent());
                           Files.copy(var2x, var4x, StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING);
                        }
                     } catch (IOException var5) {
                        throw new fo(var5);
                     }
                  });
               } catch (fo var9) {
                  throw var9.ais;
               }

               return var2;
            }
         }
      } catch (IOException var10) {
         throw new IllegalStateException(var10);
      }
   }

   private void a(fp var1) {
      this.afl.remove(var1.aiw.getUniqueId());
      this.afm.a(true, null);
      this.a(var1.aiw, () -> this.afk.g(var1.aiw, this.prefix() + aih + var1.aiv.get() + aii + var1.aiy.get() + aij + var1.aiu.get() + aik));
   }

   private NPC a(fq var1, String var2, CommandSender var3) {
      MemoryDataKey var4 = var1.aiF.os();
      var4.C(afG).C(afH).setBoolean("", false);
      NPC var5 = NexusCoreAPI.il().a(var1.type, var1.name);

      try {
         var5.load(var4);
         if (!this.afj.h(var5, var2)) {
            throw new IllegalStateException(afI + var2);
         } else {
            var5.l(Spawned.class).setSpawned(true);
            var5.l(Owner.class).setOwner(var3);
            Location var6 = var5.l(CurrentLocation.class).getLocation();
            if (var6 != null && var6.getWorld() != null) {
               this.b(var5, var6);
            }

            this.afj.q(var5);
            return var5;
         }
      } catch (RuntimeException var7) {
         var5.j(var3);
         throw var7;
      }
   }

   private NPC b(fq var1, String var2, CommandSender var3) {
      World var4 = Bukkit.getWorld(var1.aiJ);
      if (var4 == null) {
         throw new IllegalStateException(afJ + var1.aiJ + afK);
      } else {
         Location var5 = new Location(var4, var1.aiK, var1.aiL, var1.aiN, var1.aiM, var1.pitch);
         NPC var6 = NexusCoreAPI.il().a(var1.type, var1.name);

         try {
            if (!this.afj.h(var6, var2)) {
               throw new IllegalStateException(afI + var2);
            } else {
               var6.s0(var1.abW != null && !var1.abW.isEmpty() ? var1.abW : var1.name);
               var6.l(Owner.class).setOwner(var3);
               var6.l(Spawned.class).setSpawned(true);
               var6.l(CurrentLocation.class).setLocation(var5);
               this.a(var1, var6);
               this.b(var6, var5);
               this.afj.q(var6);
               return var6;
            }
         } catch (RuntimeException var8) {
            var6.j(var3);
            throw var8;
         }
      }
   }

   private String aq(String var1) {
      try {
         return new String(Base64.getDecoder().decode(var1), StandardCharsets.UTF_8);
      } catch (IllegalArgumentException var3) {
         return var1;
      }
   }

   private ItemStack ar(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         try {
            ItemStack var4;
            try (BukkitObjectInputStream var2 = new BukkitObjectInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(var1)))) {
               Object var3 = var2.readObject();
               var4 = var3 instanceof ItemStack ? (ItemStack)var3 : null;
            }

            return var4;
         } catch (ClassNotFoundException | IllegalArgumentException | IOException var7) {
            return null;
         }
      } else {
         return null;
      }
   }

   private ItemStack as(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         try {
            byte[] var2 = Base64.getDecoder().decode(var1);
            Object var3 = ItemStack.class.getMethod(afL, byte[].class).invoke(null, var2);
            return var3 instanceof ItemStack ? (ItemStack)var3 : null;
         } catch (IllegalArgumentException | ReflectiveOperationException var4) {
            return null;
         }
      } else {
         return null;
      }
   }

   private EntityType at(String var1) {
      if (var1 == null) {
         return EntityType.PLAYER;
      } else {
         try {
            return EntityType.valueOf(var1.toUpperCase(Locale.ROOT).replace('-', '_'));
         } catch (IllegalArgumentException var3) {
            return EntityType.PLAYER;
         }
      }
   }

   private void a(YamlConfiguration var1, String var2, fq var3) {
      String var4 = var2.isEmpty() ? "" : var2 + afM;
      ConfigurationSection var5 = var1.getConfigurationSection(var4 + afN);
      if (var5 != null) {
         for (String var7 : var5.getKeys(false)) {
            eG var8 = eG.parse(var7);
            if (var8 == null) {
               var3.aiI.add(afO + var7);
            } else {
               ArrayList var9 = new ArrayList();
               Object var10 = var1.get(var4 + afP + var7);
               if (var10 instanceof List) {
                  for (Object var12 : (List)var10) {
                     if (var12 instanceof Map var13) {
                        this.a(var9, String.valueOf(var13.get(afQ)), var13.get(afR) == null ? "" : String.valueOf(var13.get(afR)), var3);
                     }
                  }
               } else {
                  ConfigurationSection var15 = var1.getConfigurationSection(var4 + afP + var7);
                  if (var15 != null) {
                     ArrayList var16 = new ArrayList<>(var15.getKeys(false));
                     Collections.sort(var16, (var1x, var2x) -> {
                        int var3x = this.av(var1x);
                        int var4x = this.av(var2x);
                        return var3x == var4x ? var1x.compareTo(var2x) : Integer.compare(var3x, var4x);
                     });

                     for (String var14 : var16) {
                        this.a(var9, var15.getString(var14 + afS, ""), var15.getString(var14 + afT, ""), var3);
                     }
                  }
               }

               if (!var9.isEmpty()) {
                  var3.aiz.put(var8, var9);
               }
            }
         }
      }
   }

   private void a(List<eE> var1, String var2, String var3, fq var4) {
      String var5 = var2.toLowerCase(Locale.ROOT).replace('-', '_');
      if (var5.equals(afU)) {
         var5 = afV;
      }

      if (this.afi.z(var5)) {
         var1.add(new eE(var5, var3));
      } else {
         var4.aiI.add(afW + var2);
      }
   }

   private fq a(YamlConfiguration var1, String var2, String var3) {
      fq var4 = new fq();
      String var5 = var2.isEmpty() ? "" : var2 + afM;
      var4.OS = var1.getString(var5 + afX, var3);
      var4.name = var1.getString(var5 + afY, var4.OS);
      var4.abW = var1.getString(var5 + afZ, var4.name);
      var4.type = this.at(var1.getString(var5 + aga, agb));
      var4.aiJ = var1.getString(var5 + agc, "");
      var4.aiK = var1.getDouble(var5 + agd);
      var4.aiL = var1.getDouble(var5 + agf);
      var4.aiN = var1.getDouble(var5 + agg);
      var4.aiM = (float)var1.getDouble(var5 + agh);
      var4.pitch = (float)var1.getDouble(var5 + agi);
      var4.aiG = var1.getBoolean(var5 + agj, false);
      var4.abR = var1.getBoolean(var5 + agk, true);
      var4.aci = var1.getBoolean(var5 + agl, false);
      var4.aiC = this.au(var1.getString(var5 + agm, agn));
      var4.aiD = var1.getBoolean(var5 + ago, false);
      var4.acC = var1.getDouble(var5 + agp, -1.0);
      var4.aiH = var1.getInt(var5 + agq, var1.getInt(var5 + agr, -1));
      var4.aiA = Math.max(0L, Math.round(var1.getDouble(var5 + ags, 0.0) * 1000.0));
      var4.skinName = var1.getString(var5 + agt, "");
      var4.aiE = var1.getBoolean(var5 + agu, false);
      ConfigurationSection var6 = var1.getConfigurationSection(var5 + agv);
      if (var6 != null) {
         for (String var8 : var6.getKeys(false)) {
            Equipment$EquipmentSlot var9 = this.aw(var8);
            if (var9 == null) {
               var4.aiI.add(agw + var8);
            } else {
               ItemStack var10 = var1.getItemStack(var5 + agx + var8);
               if (var10 == null) {
                  var10 = this.as(var6.getString(var8));
               }

               if (var10 != null && var10.getType() != Material.AIR) {
                  var4.aiB.put(var9, var10);
               }
            }
         }
      }

      this.a(var1, var2, var4);
      this.a(var4);
      return var4;
   }

   private fq a(YamlConfiguration var1, String var2) {
      fq var3 = new fq();
      var3.OS = var1.getString(afX, var2);
      var3.name = var3.OS;
      var3.type = this.at(var1.getString(aga, agb));
      var3.aiJ = var1.getString(agy, "");
      var3.aiK = var1.getDouble(agd);
      var3.aiL = var1.getDouble(agf);
      var3.aiN = var1.getDouble(agg);
      var3.aiM = (float)var1.getDouble(agh);
      var3.pitch = (float)var1.getDouble(agi);
      ConfigurationSection var4 = var1.getConfigurationSection(agz);
      if (var4 != null) {
         var3.abW = var4.getString(agA, "");
         if (var3.abW.isEmpty()) {
            String var5 = var4.getString(afY, "");
            var3.abW = this.aq(var5);
         }

         var3.aiD = !var4.getString(agB, agC).equalsIgnoreCase(agC);
         var3.acC = var4.getDouble(agD, -1.0);
         var3.aiH = var4.getInt(agE, -1);
         var3.aci = this.a(var4, agF, false);
         var3.aiC = this.au(var4.getString(agG, var4.getString(agH, agn)));
         String var9 = var4.getString(agI, "");
         if (var9.equalsIgnoreCase(agJ)) {
            var3.aiE = true;
         } else if (var9.toLowerCase(Locale.ROOT).startsWith(agK)) {
            var3.skinName = var9.substring(agK.length());
         }

         for (Entry var7 : this.hn().entrySet()) {
            ItemStack var8 = this.ar(var4.getString((String)var7.getKey()));
            if (var8 != null && var8.getType() != Material.AIR) {
               var3.aiB.put((Equipment$EquipmentSlot)var7.getValue(), var8);
            }
         }
      }

      List var10 = var1.getStringList(agL);
      if ((var3.abW == null || var3.abW.isEmpty()) && !var10.isEmpty()) {
         var3.abW = this.aq((String)var10.get(0));
      }

      this.a(var1.getStringList(afN), var3);
      this.a(var3);
      return var3;
   }

   private void a(List<String> var1, fq var2) {
      EnumMap var3 = new EnumMap<>(eG.class);
      long var4 = 0L;

      for (String var7 : var1) {
         String[] var8 = var7.split(agM, -1);
         if (var8.length < 4) {
            var2.aiI.add(agN);
         } else {
            String var9 = var8[0].toLowerCase(Locale.ROOT);
            String var10 = var9.contains(agO)
               ? afV
               : (!var9.contains(agP) && !var9.contains(agQ) ? (var9.contains(agS) ? agT : (var9.contains(agU) ? agU : "")) : agR);
            if (var10.isEmpty()) {
               var2.aiI.add(agV + var8[0]);
            } else {
               String var11 = this.aq(var8[1]);

               try {
                  var4 = Math.max(var4, Long.parseLong(var8[2]));
               } catch (NumberFormatException var17) {
               }

               eG var12 = var8[3].equalsIgnoreCase(agW) ? eG.LEFT_CLICK : (var8[3].equalsIgnoreCase(agX) ? eG.RIGHT_CLICK : eG.ANY_CLICK);
               List var13 = var3.computeIfAbsent(var12, var0 -> new ArrayList());
               if (var8.length > 4) {
                  try {
                     long var14 = Long.parseLong(var8[4]);
                     if (var14 > 0L) {
                        var13.add(new eE(agY, Long.toString(Math.max(1L, var14 / 20L))));
                     }
                  } catch (NumberFormatException var16) {
                  }
               }

               var13.add(new eE(var10, var11));
            }
         }
      }

      var2.aiA = var4;
      var2.aiz.putAll(var3);
   }

   private ChatColor au(String var1) {
      try {
         ChatColor var2 = ChatColor.valueOf(var1.toUpperCase(Locale.ROOT));
         return var2.isColor() ? var2 : ChatColor.WHITE;
      } catch (IllegalArgumentException var3) {
         return ChatColor.WHITE;
      }
   }

   private boolean a(ConfigurationSection var1, String var2, boolean var3) {
      Object var4 = var1.get(var2);
      if (var4 instanceof Boolean) {
         return (Boolean)var4;
      } else if (var4 instanceof Number) {
         return ((Number)var4).intValue() != 0;
      } else {
         if (var4 instanceof String) {
            String var5 = ((String)var4).trim();
            if (var5.equalsIgnoreCase(agZ) || var5.equals(aha) || var5.equalsIgnoreCase(ahb) || var5.equalsIgnoreCase(ahc)) {
               return true;
            }

            if (var5.equalsIgnoreCase(ahd) || var5.equals(ahe) || var5.equalsIgnoreCase(ahf) || var5.equalsIgnoreCase(ahg)) {
               return false;
            }
         }

         return var3;
      }
   }

   private int av(String var1) {
      try {
         return Integer.parseInt(var1);
      } catch (NumberFormatException var3) {
         return Integer.MAX_VALUE;
      }
   }

   private fr a(fs var1, File var2) {
      ArrayList var3 = new ArrayList();
      if (var1 == fs.LEGACY_NPC) {
         this.a(var2, var3);
      } else if (var1 == fs.LEGACY_YAML) {
         this.b(var2, var3);
      } else {
         this.c(var2, var3);
      }

      if (var3.size() > 10000) {
         throw new IllegalArgumentException(ahh);
      } else {
         int var4 = 0;
         int var5 = 0;

         for (fq var7 : var3) {
            if (this.afj.bj(var7.OS) != null) {
               var4++;
            }

            var5 += var7.aiI.size();
         }

         return new fr(var1, var2, var3, var4, var5);
      }
   }

   private void a(File var1, List<fq> var2) {
      if (!var1.isFile()) {
         throw new IllegalArgumentException(ahi);
      } else {
         YamlStorage var3 = new YamlStorage(var1);
         if (!var3.oJ()) {
            throw new IllegalArgumentException(ahj);
         } else {
            for (DataKey var5 : var3.Y(ahk).ok()) {
               fq var6 = new fq();
               var6.name = var5.getString(afY);
               var6.OS = this.a(var5, var6.name, var5.name());
               var6.type = this.at(var5.z1(afG).getString(aga, agb));
               var6.aiF = new MemoryDataKey(var5.on());
               var6.aiF.C(afG).C(afH).setBoolean("", false);
               var2.add(var6);
            }
         }
      }
   }

   private void b(File var1, List<fq> var2) {
      if (var1.isFile()) {
         YamlConfiguration var7 = YamlConfiguration.loadConfiguration(var1);
         ConfigurationSection var8 = var7.getConfigurationSection(ahl);
         if (var8 == null) {
            var2.add(this.a(var7, "", this.ax(var1.getName())));
         } else {
            for (String var6 : var8.getKeys(false)) {
               var2.add(this.a(var7, ahm + var6, var6));
            }
         }
      } else {
         for (File var4 : this.a(var1, ahn)) {
            YamlConfiguration var5 = YamlConfiguration.loadConfiguration(var4);
            var2.add(this.a(var5, "", this.ax(var4.getName())));
         }
      }
   }

   private void c(File var1, List<fq> var2) {
      if (var1.isFile()) {
         var2.add(this.a(YamlConfiguration.loadConfiguration(var1), this.ax(var1.getName())));
      } else {
         for (File var4 : this.a(var1, aho)) {
            var2.add(this.a(YamlConfiguration.loadConfiguration(var4), this.ax(var4.getName())));
         }
      }
   }

   private void b(fp var1) {
      int var2 = 0;

      while (var2++ < 6 && var1.ait < var1.aix.aiP.size()) {
         fq var3 = var1.aix.aiP.get(var1.ait++);
         String var4 = this.a(var3.OS, var1.aix.aiT);
         if (var4 == null) {
            var1.aiy.incrementAndGet();
         } else {
            try {
               if (var3.aiF != null) {
                  this.a(var3, var4, var1.aiw);
               } else {
                  this.b(var3, var4, var1.aiw);
               }

               var1.aiv.incrementAndGet();
            } catch (RuntimeException var6) {
               var1.aiu.incrementAndGet();
               this.afm.getLogger().log(Level.WARNING, ahp + var3.OS + ahq, (Throwable)var6);
            }
         }
      }

      if (var1.ait >= var1.aix.aiP.size()) {
         this.a(var1);
      } else {
         NexusCoreAPI.in().a(() -> this.b(var1), 1L);
      }
   }

   private File a(fs var1, String var2) {
      File var3 = var2 != null && !var2.trim().isEmpty() ? new File(var2.trim()) : this.a(var1);
      if (!var3.isAbsolute()) {
         var3 = new File(new File(afM).getCanonicalFile(), var3.getPath());
      }

      File var4 = var3.getCanonicalFile();
      File var5 = new File(afM).getCanonicalFile();
      if (!var4.toPath().startsWith(var5.toPath())) {
         throw new IllegalArgumentException(ahr);
      } else if (!var4.exists()) {
         throw new IllegalArgumentException(ahs + var4.getPath());
      } else {
         return var4;
      }
   }

   private void a(Player var1, Runnable var2) {
      if (this.afm.isEnabled() && var1.isOnline()) {
         NexusCoreAPI.in().b(var1, var2);
      }
   }

   private void a(CommandSender var1, fr var2) {
      this.afk.g(var1, aht);
      this.afk.g(var1, ahu + var2.aiS.name().toLowerCase(Locale.ROOT));
      this.afk.g(var1, ahv + this.ay(var2.aiQ.getPath()));
      this.afk.g(var1, ahw + var2.aiP.size() + ahx + var2.aiO + ahy + var2.aiU);
      this.afk.g(var1, ahz + var2.aiT.name().toLowerCase(Locale.ROOT));
      if (var2.aiP.isEmpty()) {
         this.afk.g(var1, ahA);
      } else {
         this.afk.g(var1, ahB);
      }
   }

   private void b(NPC var1, Location var2) {
      NexusCoreAPI.in().b(var2, () -> {
         if (!var1.a(var2, SpawnReason.COMMAND)) {
            this.afm.getLogger().warning(aif + fI.s(var1) + aig);
         }
      });
   }

   private String a(DataKey var1, String var2, String var3) {
      String var4 = var1.z1(ahC).getString(ahD);
      if (var4 == null || var4.trim().isEmpty()) {
         var4 = var2 == null ? var3 : var2.replaceAll(ahE, ahF);
      }

      return var4 != null && !var4.isEmpty() ? var4 : ahG + var3;
   }

   private String a(String var1, ft var2) {
      String var3 = var1 == null ? ahH : var1.replaceAll(ahE, ahF);
      if (var3.isEmpty()) {
         var3 = ahH;
      }

      if (this.afj.a(var3, null)) {
         return var3;
      } else if (var2 == ft.SKIP) {
         return null;
      } else {
         int var4 = 2;

         String var5;
         do {
            var5 = var3 + afE + var4++;
         } while (!this.afj.a(var5, null));

         return var5;
      }
   }

   private void a(fq var1) {
      if (var1.OS == null || var1.OS.trim().isEmpty()) {
         var1.OS = ahI + UUID.randomUUID().toString().substring(0, 8);
      }

      var1.OS = var1.OS.replaceAll(ahE, ahF);
      if (var1.name == null || var1.name.isEmpty()) {
         var1.name = var1.OS;
      }

      if (var1.aiJ == null || var1.aiJ.isEmpty()) {
         var1.aiI.add(ahJ);
      }
   }

   private List<File> a(File var1, String var2) {
      if (!var1.isDirectory()) {
         throw new IllegalArgumentException(ahK);
      } else {
         ArrayList var3 = new ArrayList();

         try (Stream var4 = Files.walk(var1.toPath())) {
            var4.filter(var0 -> Files.isRegularFile(var0))
               .filter(var1x -> var1x.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(var2))
               .limit(10001L)
               .forEach(var1x -> var3.add(var1x.toFile()));
         } catch (IOException var9) {
            throw new IllegalArgumentException(ahL, var9);
         }

         if (var3.size() > 10000) {
            throw new IllegalArgumentException(ahM);
         } else {
            Collections.sort(var3);
            return var3;
         }
      }
   }

   private Equipment$EquipmentSlot aw(String var1) {
      String var2 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT).replace('-', '_');
      if (var2.equals(ahN) || var2.equals(ahO) || var2.equals(ahP)) {
         return Equipment$EquipmentSlot.HAND;
      } else if (var2.equals(ahQ) || var2.equals(ahR)) {
         return Equipment$EquipmentSlot.OFF_HAND;
      } else if (var2.equals(ahS) || var2.equals(ahT)) {
         return Equipment$EquipmentSlot.HELMET;
      } else if (var2.equals(ahU) || var2.equals(ahV) || var2.equals(ahW)) {
         return Equipment$EquipmentSlot.CHESTPLATE;
      } else if (var2.equals(ahX) || var2.equals(ahY)) {
         return Equipment$EquipmentSlot.LEGGINGS;
      } else if (var2.equals(ahZ) || var2.equals(aia)) {
         return Equipment$EquipmentSlot.BOOTS;
      } else if (var2.equals(aib)) {
         return Equipment$EquipmentSlot.BODY;
      } else {
         return var2.equals(aic) ? Equipment$EquipmentSlot.SADDLE : null;
      }
   }

   private Map<String, Equipment$EquipmentSlot> hn() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(ahN, Equipment$EquipmentSlot.HAND);
      var1.put(ahQ, Equipment$EquipmentSlot.OFF_HAND);
      var1.put(ahS, Equipment$EquipmentSlot.HELMET);
      var1.put(ahU, Equipment$EquipmentSlot.CHESTPLATE);
      var1.put(ahX, Equipment$EquipmentSlot.LEGGINGS);
      var1.put(ahZ, Equipment$EquipmentSlot.BOOTS);
      return var1;
   }

   private String ax(String var1) {
      int var2 = var1.lastIndexOf(46);
      return var2 <= 0 ? var1 : var1.substring(0, var2);
   }

   private String prefix() {
      return this.afk.prefix();
   }

   private String ay(String var1) {
      return var1 == null ? "" : var1.replace(aid, "").replace(aie, "");
   }

   private void a(CommandSender var1, String var2) {
      this.afk.a(var1, this.ay(var2));
   }
}
