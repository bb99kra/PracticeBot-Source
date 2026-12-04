/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.util.io.BukkitObjectInputStream
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.Trait;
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
import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eE;
import com.sheldera.practicebot.x.eG;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fo;
import com.sheldera.practicebot.x.fp;
import com.sheldera.practicebot.x.fq;
import com.sheldera.practicebot.x.fr;
import com.sheldera.practicebot.x.fs;
import com.sheldera.practicebot.x.ft;
import com.sheldera.practicebot.x.fu;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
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
import org.bukkit.entity.Entity;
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
    private final Map<UUID, fr> afl = new ConcurrentHashMap<UUID, fr>();
    private final fw afm;
    private static final /* synthetic */ String afn;
    private static final /* synthetic */ String afo;
    private static final /* synthetic */ String afp;
    private static final /* synthetic */ String afq;
    private static final /* synthetic */ String afr;
    private static final /* synthetic */ String afs;
    private static final /* synthetic */ String aft;
    private static final /* synthetic */ String afu;
    private static final /* synthetic */ String afv;
    private static final /* synthetic */ String afw;
    private static final /* synthetic */ String afx;
    private static final /* synthetic */ String afy;
    private static final /* synthetic */ String afz;
    private static final /* synthetic */ String afA;
    private static final /* synthetic */ String afB;
    private static final /* synthetic */ String afC;
    private static final /* synthetic */ String afD;
    private static final /* synthetic */ String afE;
    private static final /* synthetic */ String afF;
    private static final /* synthetic */ String afG;
    private static final /* synthetic */ String afH;
    private static final /* synthetic */ String afI;
    private static final /* synthetic */ String afJ;
    private static final /* synthetic */ String afK;
    private static final /* synthetic */ String afL;
    private static final /* synthetic */ String afM;
    private static final /* synthetic */ String afN;
    private static final /* synthetic */ String afO;
    private static final /* synthetic */ String afP;
    private static final /* synthetic */ String afQ;
    private static final /* synthetic */ String afR;
    private static final /* synthetic */ String afS;
    private static final /* synthetic */ String afT;
    private static final /* synthetic */ String afU;
    private static final /* synthetic */ String afV;
    private static final /* synthetic */ String afW;
    private static final /* synthetic */ String afX;
    private static final /* synthetic */ String afY;
    private static final /* synthetic */ String afZ;
    private static final /* synthetic */ String aga;
    private static final /* synthetic */ String agb;
    private static final /* synthetic */ String agc;
    private static final /* synthetic */ String agd;
    private static final /* synthetic */ String agf;
    private static final /* synthetic */ String agg;
    private static final /* synthetic */ String agh;
    private static final /* synthetic */ String agi;
    private static final /* synthetic */ String agj;
    private static final /* synthetic */ String agk;
    private static final /* synthetic */ String agl;
    private static final /* synthetic */ String agm;
    private static final /* synthetic */ String agn;
    private static final /* synthetic */ String ago;
    private static final /* synthetic */ String agp;
    private static final /* synthetic */ String agq;
    private static final /* synthetic */ String agr;
    private static final /* synthetic */ String ags;
    private static final /* synthetic */ String agt;
    private static final /* synthetic */ String agu;
    private static final /* synthetic */ String agv;
    private static final /* synthetic */ String agw;
    private static final /* synthetic */ String agx;
    private static final /* synthetic */ String agy;
    private static final /* synthetic */ String agz;
    private static final /* synthetic */ String agA;
    private static final /* synthetic */ String agB;
    private static final /* synthetic */ String agC;
    private static final /* synthetic */ String agD;
    private static final /* synthetic */ String agE;
    private static final /* synthetic */ String agF;
    private static final /* synthetic */ String agG;
    private static final /* synthetic */ String agH;
    private static final /* synthetic */ String agI;
    private static final /* synthetic */ String agJ;
    private static final /* synthetic */ String agK;
    private static final /* synthetic */ String agL;
    private static final /* synthetic */ String agM;
    private static final /* synthetic */ String agN;
    private static final /* synthetic */ String agO;
    private static final /* synthetic */ String agP;
    private static final /* synthetic */ String agQ;
    private static final /* synthetic */ String agR;
    private static final /* synthetic */ String agS;
    private static final /* synthetic */ String agT;
    private static final /* synthetic */ String agU;
    private static final /* synthetic */ String agV;
    private static final /* synthetic */ String agW;
    private static final /* synthetic */ String agX;
    private static final /* synthetic */ String agY;
    private static final /* synthetic */ String agZ;
    private static final /* synthetic */ String aha;
    private static final /* synthetic */ String ahb;
    private static final /* synthetic */ String ahc;
    private static final /* synthetic */ String ahd;
    private static final /* synthetic */ String ahe;
    private static final /* synthetic */ String ahf;
    private static final /* synthetic */ String ahg;
    private static final /* synthetic */ String ahh;
    private static final /* synthetic */ String ahi;
    private static final /* synthetic */ String ahj;
    private static final /* synthetic */ String ahk;
    private static final /* synthetic */ String ahl;
    private static final /* synthetic */ String ahm;
    private static final /* synthetic */ String ahn;
    private static final /* synthetic */ String aho;
    private static final /* synthetic */ String ahp;
    private static final /* synthetic */ String ahq;
    private static final /* synthetic */ String ahr;
    private static final /* synthetic */ String ahs;
    private static final /* synthetic */ String aht;
    private static final /* synthetic */ String ahu;
    private static final /* synthetic */ String ahv;
    private static final /* synthetic */ String ahw;
    private static final /* synthetic */ String ahx;
    private static final /* synthetic */ String ahy;
    private static final /* synthetic */ String ahz;
    private static final /* synthetic */ String ahA;
    private static final /* synthetic */ String ahB;
    private static final /* synthetic */ String ahC;
    private static final /* synthetic */ String ahD;
    private static final /* synthetic */ String ahE;
    private static final /* synthetic */ String ahF;
    private static final /* synthetic */ String ahG;
    private static final /* synthetic */ String ahH;
    private static final /* synthetic */ String ahI;
    private static final /* synthetic */ String ahJ;
    private static final /* synthetic */ String ahK;
    private static final /* synthetic */ String ahL;
    private static final /* synthetic */ String ahM;
    private static final /* synthetic */ String ahN;
    private static final /* synthetic */ String ahO;
    private static final /* synthetic */ String ahP;
    private static final /* synthetic */ String ahQ;
    private static final /* synthetic */ String ahR;
    private static final /* synthetic */ String ahS;
    private static final /* synthetic */ String ahT;
    private static final /* synthetic */ String ahU;
    private static final /* synthetic */ String ahV;
    private static final /* synthetic */ String ahW;
    private static final /* synthetic */ String ahX;
    private static final /* synthetic */ String ahY;
    private static final /* synthetic */ String ahZ;
    private static final /* synthetic */ String aia;
    private static final /* synthetic */ String aib;
    private static final /* synthetic */ String aic;
    private static final /* synthetic */ String aid;
    private static final /* synthetic */ String aie;
    private static final /* synthetic */ String aif;
    private static final /* synthetic */ String aig;
    private static final /* synthetic */ String aih;
    private static final /* synthetic */ String aii;
    private static final /* synthetic */ String aij;
    private static final /* synthetic */ String aik;
    private static final /* synthetic */ String ail;
    private static final /* synthetic */ String aim;
    private static final /* synthetic */ String ain;
    private static final /* synthetic */ String aio;
    private static final /* synthetic */ String aip;
    private static final /* synthetic */ String aiq;
    private static final /* synthetic */ String air;

    fn(fw fw2, fI fI2, eD eD2, fu fu2) {
        this.afm = fw2;
        this.afj = fI2;
        this.afi = eD2;
        this.afk = fu2;
    }

    void i(CommandSender commandSender) {
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, afn);
            return;
        }
        Player player = (Player)commandSender;
        fr fr2 = this.afl.get(player.getUniqueId());
        if (fr2 == null) {
            this.a(commandSender, afo);
            return;
        }
        if (!fr2.aiR.compareAndSet(true, false)) {
            this.a(commandSender, afp);
            return;
        }
        this.afk.g((CommandSender)player, this.prefix() + afq);
        CompletableFuture.supplyAsync(() -> this.a(fr2)).whenComplete((file, throwable) -> this.a(player, () -> {
            if (throwable != null) {
                fr2.aiR.set(true);
                this.afm.getLogger().log(Level.SEVERE, ain, (Throwable)throwable);
                this.a((CommandSender)player, aio);
                return;
            }
            this.afk.g((CommandSender)player, this.prefix() + aip + this.ay(file.getPath()) + aiq + fr2.aiP.size() + air);
            fp fp2 = new fp(player, fr2);
            NexusCoreAPI.in().i(() -> this.b(fp2));
        }));
    }

    void fQ() {
        this.afl.clear();
    }

    File a(fs fs2) {
        File file = new File(this.afm.getDataFolder(), afr);
        if (fs2 == fs.LEGACY_NPC) {
            return new File(file, afs);
        }
        if (fs2 == fs.LEGACY_YAML) {
            return new File(file, aft);
        }
        return new File(file, afu);
    }

    void b(CommandSender commandSender, String string, String string2) {
        File file;
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, afv);
            return;
        }
        fs fs2 = fs.parse(string);
        if (fs2 == null) {
            this.a(commandSender, afw);
            return;
        }
        Player player = (Player)commandSender;
        try {
            file = this.a(fs2, string2);
        }
        catch (IOException | IllegalArgumentException exception) {
            this.a(commandSender, exception.getMessage());
            return;
        }
        this.afk.g((CommandSender)player, this.prefix() + afx + this.ay(file.getPath()) + afy);
        CompletableFuture.supplyAsync(() -> this.a(fs2, file)).whenComplete((fr2, throwable) -> this.a(player, () -> {
            if (throwable != null) {
                this.afm.getLogger().log(Level.SEVERE, ail, (Throwable)throwable);
                this.a((CommandSender)player, aim);
                return;
            }
            this.afl.put(player.getUniqueId(), (fr)fr2);
            this.a((CommandSender)player, (fr)fr2);
        }));
    }

    fr j(Player player) {
        return this.afl.get(player.getUniqueId());
    }

    void f(CommandSender commandSender, String string) {
        if (!(commandSender instanceof Player)) {
            this.a(commandSender, afz);
            return;
        }
        fr fr2 = this.afl.get(((Player)commandSender).getUniqueId());
        if (fr2 == null) {
            this.a(commandSender, afA);
            return;
        }
        ft ft2 = ft.parse(string);
        if (ft2 == null) {
            this.a(commandSender, afB);
            return;
        }
        fr2.aiT = ft2;
        this.a(commandSender, fr2);
    }

    private void a(fq fq2, NPC nPC) {
        Trait trait;
        nPC.mU().c(NPC$Metadata.COLLIDABLE, fq2.abR);
        nPC.mU().c(NPC$Metadata.GLOWING, fq2.aci);
        nPC.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, !fq2.aiG);
        nPC.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, !fq2.aiG);
        if (fq2.aiH >= 0) {
            nPC.mU().c(NPC$Metadata.TRACKING_RANGE, fq2.aiH);
        }
        if (fq2.aiC != null) {
            nPC.l(ScoreboardTrait.class).setColor(fq2.aiC);
        }
        if (fq2.aiD) {
            trait = nPC.l(LookClose.class);
            ((LookClose)trait).lookClose(true);
            if (fq2.acC > 0.0) {
                ((LookClose)trait).setRange(fq2.acC);
            }
        }
        if (fq2.aiE) {
            nPC.l(MirrorTrait.class).setEnabled(true);
        } else if (fq2.skinName != null && !fq2.skinName.isEmpty() && fq2.type == EntityType.PLAYER) {
            nPC.l(SkinTrait.class).setSkinName(fq2.skinName);
        }
        trait = nPC.l(Equipment.class);
        for (Map.Entry<Equipment$EquipmentSlot, ItemStack> entry : fq2.aiB.entrySet()) {
            ((Equipment)trait).set(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<Enum, Object> entry : fq2.aiz.entrySet()) {
            this.afi.a(nPC, (eG)entry.getKey(), (List)entry.getValue());
        }
        if (fq2.aiA > 0L) {
            this.afi.a(nPC, fq2.aiA);
        }
    }

    private File a(fr fr2) {
        try {
            File file = new File(this.afm.getDataFolder(), afC + new SimpleDateFormat(afD).format(new Date()) + afE + fr2.aiS.name().toLowerCase(Locale.ROOT));
            if (!file.mkdirs() && !file.isDirectory()) {
                throw new IOException(afF);
            }
            Path path = fr2.aiQ.toPath();
            if (fr2.aiQ.isFile()) {
                Files.copy(path, new File(file, fr2.aiQ.getName()).toPath(), StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING);
                return file;
            }
            try (Stream<Path> stream = Files.walk(path, new FileVisitOption[0]);){
                stream.forEach(path2 -> {
                    try {
                        Path path3 = path.relativize((Path)path2);
                        Path path4 = file.toPath().resolve(path3);
                        if (Files.isDirectory(path2, new LinkOption[0])) {
                            Files.createDirectories(path4, new FileAttribute[0]);
                        } else {
                            Files.createDirectories(path4.getParent(), new FileAttribute[0]);
                            Files.copy(path2, path4, StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING);
                        }
                    }
                    catch (IOException iOException) {
                        throw new fo(iOException);
                    }
                });
            }
            catch (fo fo2) {
                throw fo2.ais;
            }
            return file;
        }
        catch (IOException iOException) {
            throw new IllegalStateException(iOException);
        }
    }

    private void a(fp fp2) {
        this.afl.remove(fp2.aiw.getUniqueId());
        this.afm.a(true, null);
        this.a(fp2.aiw, () -> this.afk.g((CommandSender)fp2.aiw, this.prefix() + aih + fp2.aiv.get() + aii + fp2.aiy.get() + aij + fp2.aiu.get() + aik));
    }

    private NPC a(fq fq2, String string, CommandSender commandSender) {
        MemoryDataKey memoryDataKey = fq2.aiF.os();
        memoryDataKey.C(afG).C(afH).setBoolean("", false);
        NPC nPC = NexusCoreAPI.il().a(fq2.type, fq2.name);
        try {
            nPC.load(memoryDataKey);
            if (!this.afj.h(nPC, string)) {
                throw new IllegalStateException(afI + string);
            }
            nPC.l(Spawned.class).setSpawned(true);
            nPC.l(Owner.class).setOwner(commandSender);
            Location location = nPC.l(CurrentLocation.class).getLocation();
            if (location != null && location.getWorld() != null) {
                this.b(nPC, location);
            }
            this.afj.q(nPC);
            return nPC;
        }
        catch (RuntimeException runtimeException) {
            nPC.j(commandSender);
            throw runtimeException;
        }
    }

    private NPC b(fq fq2, String string, CommandSender commandSender) {
        World world = Bukkit.getWorld((String)fq2.aiJ);
        if (world == null) {
            throw new IllegalStateException(afJ + fq2.aiJ + afK);
        }
        Location location = new Location(world, fq2.aiK, fq2.aiL, fq2.aiN, fq2.aiM, fq2.pitch);
        NPC nPC = NexusCoreAPI.il().a(fq2.type, fq2.name);
        try {
            if (!this.afj.h(nPC, string)) {
                throw new IllegalStateException(afI + string);
            }
            nPC.s0(fq2.abW == null || fq2.abW.isEmpty() ? fq2.name : fq2.abW);
            nPC.l(Owner.class).setOwner(commandSender);
            nPC.l(Spawned.class).setSpawned(true);
            nPC.l(CurrentLocation.class).setLocation(location);
            this.a(fq2, nPC);
            this.b(nPC, location);
            this.afj.q(nPC);
            return nPC;
        }
        catch (RuntimeException runtimeException) {
            nPC.j(commandSender);
            throw runtimeException;
        }
    }

    private String aq(String string) {
        try {
            return new String(Base64.getDecoder().decode(string), StandardCharsets.UTF_8);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return string;
        }
    }

    private ItemStack ar(String string) {
        ItemStack itemStack;
        if (string == null || string.isEmpty()) {
            return null;
        }
        BukkitObjectInputStream bukkitObjectInputStream = new BukkitObjectInputStream((InputStream)new ByteArrayInputStream(Base64.getDecoder().decode(string)));
        try {
            Object object = bukkitObjectInputStream.readObject();
            itemStack = object instanceof ItemStack ? (ItemStack)object : null;
        }
        catch (Throwable throwable) {
            try {
                try {
                    bukkitObjectInputStream.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (IOException | ClassNotFoundException | IllegalArgumentException exception) {
                return null;
            }
        }
        bukkitObjectInputStream.close();
        return itemStack;
    }

    private ItemStack as(String string) {
        if (string == null || string.isEmpty()) {
            return null;
        }
        try {
            byte[] byArray = Base64.getDecoder().decode(string);
            Object object = ItemStack.class.getMethod(afL, byte[].class).invoke(null, new Object[]{byArray});
            return object instanceof ItemStack ? (ItemStack)object : null;
        }
        catch (IllegalArgumentException | ReflectiveOperationException exception) {
            return null;
        }
    }

    private EntityType at(String string) {
        if (string == null) {
            return EntityType.PLAYER;
        }
        try {
            return EntityType.valueOf((String)string.toUpperCase(Locale.ROOT).replace('-', '_'));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return EntityType.PLAYER;
        }
    }

    private void a(YamlConfiguration yamlConfiguration, String string3, fq fq2) {
        String string4 = string3.isEmpty() ? "" : string3 + afM;
        ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection(string4 + afN);
        if (configurationSection == null) {
            return;
        }
        for (String string5 : configurationSection.getKeys(false)) {
            eG eG2 = eG.parse(string5);
            if (eG2 == null) {
                fq2.aiI.add(afO + string5);
                continue;
            }
            ArrayList<eE> arrayList = new ArrayList<eE>();
            Object object = yamlConfiguration.get(string4 + afP + string5);
            if (object instanceof List) {
                for (Object object2 : (List)object) {
                    if (!(object2 instanceof Map)) continue;
                    Map map = (Map)object2;
                    this.a(arrayList, String.valueOf(map.get(afQ)), map.get(afR) == null ? "" : String.valueOf(map.get(afR)), fq2);
                }
            } else {
                ConfigurationSection configurationSection2 = yamlConfiguration.getConfigurationSection(string4 + afP + string5);
                if (configurationSection2 != null) {
                    Object object2;
                    object2 = new ArrayList(configurationSection2.getKeys(false));
                    Collections.sort(object2, (string, string2) -> {
                        int n2;
                        int n3 = this.av((String)string);
                        return n3 == (n2 = this.av((String)string2)) ? string.compareTo((String)string2) : Integer.compare(n3, n2);
                    });
                    for (String string6 : object2) {
                        this.a(arrayList, configurationSection2.getString(string6 + afS, ""), configurationSection2.getString(string6 + afT, ""), fq2);
                    }
                }
            }
            if (arrayList.isEmpty()) continue;
            fq2.aiz.put(eG2, arrayList);
        }
    }

    private void a(List<eE> list, String string, String string2, fq fq2) {
        String string3 = string.toLowerCase(Locale.ROOT).replace('-', '_');
        if (string3.equals(afU)) {
            string3 = afV;
        }
        if (this.afi.z(string3)) {
            list.add(new eE(string3, string2));
        } else {
            fq2.aiI.add(afW + string);
        }
    }

    private fq a(YamlConfiguration yamlConfiguration, String string, String string2) {
        fq fq2 = new fq();
        String string3 = string.isEmpty() ? "" : string + afM;
        fq2.OS = yamlConfiguration.getString(string3 + afX, string2);
        fq2.name = yamlConfiguration.getString(string3 + afY, fq2.OS);
        fq2.abW = yamlConfiguration.getString(string3 + afZ, fq2.name);
        fq2.type = this.at(yamlConfiguration.getString(string3 + aga, agb));
        fq2.aiJ = yamlConfiguration.getString(string3 + agc, "");
        fq2.aiK = yamlConfiguration.getDouble(string3 + agd);
        fq2.aiL = yamlConfiguration.getDouble(string3 + agf);
        fq2.aiN = yamlConfiguration.getDouble(string3 + agg);
        fq2.aiM = (float)yamlConfiguration.getDouble(string3 + agh);
        fq2.pitch = (float)yamlConfiguration.getDouble(string3 + agi);
        fq2.aiG = yamlConfiguration.getBoolean(string3 + agj, false);
        fq2.abR = yamlConfiguration.getBoolean(string3 + agk, true);
        fq2.aci = yamlConfiguration.getBoolean(string3 + agl, false);
        fq2.aiC = this.au(yamlConfiguration.getString(string3 + agm, agn));
        fq2.aiD = yamlConfiguration.getBoolean(string3 + ago, false);
        fq2.acC = yamlConfiguration.getDouble(string3 + agp, -1.0);
        fq2.aiH = yamlConfiguration.getInt(string3 + agq, yamlConfiguration.getInt(string3 + agr, -1));
        fq2.aiA = Math.max(0L, Math.round(yamlConfiguration.getDouble(string3 + ags, 0.0) * 1000.0));
        fq2.skinName = yamlConfiguration.getString(string3 + agt, "");
        fq2.aiE = yamlConfiguration.getBoolean(string3 + agu, false);
        ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection(string3 + agv);
        if (configurationSection != null) {
            for (String string4 : configurationSection.getKeys(false)) {
                Equipment$EquipmentSlot equipment$EquipmentSlot = this.aw(string4);
                if (equipment$EquipmentSlot == null) {
                    fq2.aiI.add(agw + string4);
                    continue;
                }
                ItemStack itemStack = yamlConfiguration.getItemStack(string3 + agx + string4);
                if (itemStack == null) {
                    itemStack = this.as(configurationSection.getString(string4));
                }
                if (itemStack == null || itemStack.getType() == Material.AIR) continue;
                fq2.aiB.put(equipment$EquipmentSlot, itemStack);
            }
        }
        this.a(yamlConfiguration, string, fq2);
        this.a(fq2);
        return fq2;
    }

    private fq a(YamlConfiguration yamlConfiguration, String string) {
        Object object;
        fq fq2 = new fq();
        fq2.name = fq2.OS = yamlConfiguration.getString(afX, string);
        fq2.type = this.at(yamlConfiguration.getString(aga, agb));
        fq2.aiJ = yamlConfiguration.getString(agy, "");
        fq2.aiK = yamlConfiguration.getDouble(agd);
        fq2.aiL = yamlConfiguration.getDouble(agf);
        fq2.aiN = yamlConfiguration.getDouble(agg);
        fq2.aiM = (float)yamlConfiguration.getDouble(agh);
        fq2.pitch = (float)yamlConfiguration.getDouble(agi);
        ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection(agz);
        if (configurationSection != null) {
            fq2.abW = configurationSection.getString(agA, "");
            if (fq2.abW.isEmpty()) {
                object = configurationSection.getString(afY, "");
                fq2.abW = this.aq((String)object);
            }
            fq2.aiD = !configurationSection.getString(agB, agC).equalsIgnoreCase(agC);
            fq2.acC = configurationSection.getDouble(agD, -1.0);
            fq2.aiH = configurationSection.getInt(agE, -1);
            fq2.aci = this.a(configurationSection, agF, false);
            fq2.aiC = this.au(configurationSection.getString(agG, configurationSection.getString(agH, agn)));
            object = configurationSection.getString(agI, "");
            if (((String)object).equalsIgnoreCase(agJ)) {
                fq2.aiE = true;
            } else if (((String)object).toLowerCase(Locale.ROOT).startsWith(agK)) {
                fq2.skinName = ((String)object).substring(agK.length());
            }
            for (Map.Entry<String, Equipment$EquipmentSlot> entry : this.hn().entrySet()) {
                ItemStack itemStack = this.ar(configurationSection.getString(entry.getKey()));
                if (itemStack == null || itemStack.getType() == Material.AIR) continue;
                fq2.aiB.put(entry.getValue(), itemStack);
            }
        }
        object = yamlConfiguration.getStringList(agL);
        if ((fq2.abW == null || fq2.abW.isEmpty()) && !object.isEmpty()) {
            fq2.abW = this.aq((String)object.get(0));
        }
        this.a(yamlConfiguration.getStringList(afN), fq2);
        this.a(fq2);
        return fq2;
    }

    private void a(List<String> list, fq fq2) {
        EnumMap<eG, List> enumMap = new EnumMap<eG, List>(eG.class);
        long l2 = 0L;
        for (String string : list) {
            String string2;
            String[] stringArray = string.split(agM, -1);
            if (stringArray.length < 4) {
                fq2.aiI.add(agN);
                continue;
            }
            String string3 = stringArray[0].toLowerCase(Locale.ROOT);
            String string4 = string3.contains(agO) ? afV : (string3.contains(agP) || string3.contains(agQ) ? agR : (string3.contains(agS) ? agT : (string2 = string3.contains(agU) ? agU : "")));
            if (string2.isEmpty()) {
                fq2.aiI.add(agV + stringArray[0]);
                continue;
            }
            String string5 = this.aq(stringArray[1]);
            try {
                l2 = Math.max(l2, Long.parseLong(stringArray[2]));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            eG eG3 = stringArray[3].equalsIgnoreCase(agW) ? eG.LEFT_CLICK : (stringArray[3].equalsIgnoreCase(agX) ? eG.RIGHT_CLICK : eG.ANY_CLICK);
            List list2 = enumMap.computeIfAbsent(eG3, eG2 -> new ArrayList());
            if (stringArray.length > 4) {
                try {
                    long l3 = Long.parseLong(stringArray[4]);
                    if (l3 > 0L) {
                        list2.add(new eE(agY, Long.toString(Math.max(1L, l3 / 20L))));
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            list2.add(new eE(string2, string5));
        }
        fq2.aiA = l2;
        fq2.aiz.putAll(enumMap);
    }

    private ChatColor au(String string) {
        try {
            ChatColor chatColor = ChatColor.valueOf((String)string.toUpperCase(Locale.ROOT));
            return chatColor.isColor() ? chatColor : ChatColor.WHITE;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return ChatColor.WHITE;
        }
    }

    private boolean a(ConfigurationSection configurationSection, String string, boolean bl2) {
        Object object = configurationSection.get(string);
        if (object instanceof Boolean) {
            return (Boolean)object;
        }
        if (object instanceof Number) {
            return ((Number)object).intValue() != 0;
        }
        if (object instanceof String) {
            String string2 = ((String)object).trim();
            if (string2.equalsIgnoreCase(agZ) || string2.equals(aha) || string2.equalsIgnoreCase(ahb) || string2.equalsIgnoreCase(ahc)) {
                return true;
            }
            if (string2.equalsIgnoreCase(ahd) || string2.equals(ahe) || string2.equalsIgnoreCase(ahf) || string2.equalsIgnoreCase(ahg)) {
                return false;
            }
        }
        return bl2;
    }

    private int av(String string) {
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return Integer.MAX_VALUE;
        }
    }

    private fr a(fs fs2, File file) {
        ArrayList<fq> arrayList = new ArrayList<fq>();
        if (fs2 == fs.LEGACY_NPC) {
            this.a(file, arrayList);
        } else if (fs2 == fs.LEGACY_YAML) {
            this.b(file, arrayList);
        } else {
            this.c(file, arrayList);
        }
        if (arrayList.size() > 10000) {
            throw new IllegalArgumentException(ahh);
        }
        int n2 = 0;
        int n3 = 0;
        for (fq fq2 : arrayList) {
            if (this.afj.bj(fq2.OS) != null) {
                ++n2;
            }
            n3 += fq2.aiI.size();
        }
        return new fr(fs2, file, arrayList, n2, n3);
    }

    private void a(File file, List<fq> list) {
        if (!file.isFile()) {
            throw new IllegalArgumentException(ahi);
        }
        YamlStorage yamlStorage = new YamlStorage(file);
        if (!yamlStorage.oJ()) {
            throw new IllegalArgumentException(ahj);
        }
        for (DataKey dataKey : yamlStorage.Y(ahk).ok()) {
            fq fq2 = new fq();
            fq2.name = dataKey.getString(afY);
            fq2.OS = this.a(dataKey, fq2.name, dataKey.name());
            fq2.type = this.at(dataKey.z1(afG).getString(aga, agb));
            fq2.aiF = new MemoryDataKey(dataKey.on());
            fq2.aiF.C(afG).C(afH).setBoolean("", false);
            list.add(fq2);
        }
    }

    private void b(File file, List<fq> list) {
        if (file.isFile()) {
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file);
            ConfigurationSection configurationSection = yamlConfiguration.getConfigurationSection(ahl);
            if (configurationSection == null) {
                list.add(this.a(yamlConfiguration, "", this.ax(file.getName())));
            } else {
                for (String string : configurationSection.getKeys(false)) {
                    list.add(this.a(yamlConfiguration, ahm + string, string));
                }
            }
            return;
        }
        for (File file2 : this.a(file, ahn)) {
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file2);
            list.add(this.a(yamlConfiguration, "", this.ax(file2.getName())));
        }
    }

    private void c(File file, List<fq> list) {
        if (file.isFile()) {
            list.add(this.a(YamlConfiguration.loadConfiguration((File)file), this.ax(file.getName())));
            return;
        }
        for (File file2 : this.a(file, aho)) {
            list.add(this.a(YamlConfiguration.loadConfiguration((File)file2), this.ax(file2.getName())));
        }
    }

    private void b(fp fp2) {
        int n2 = 0;
        while (n2++ < 6 && fp2.ait < fp2.aix.aiP.size()) {
            fq fq2 = fp2.aix.aiP.get(fp2.ait++);
            String string = this.a(fq2.OS, fp2.aix.aiT);
            if (string == null) {
                fp2.aiy.incrementAndGet();
                continue;
            }
            try {
                if (fq2.aiF != null) {
                    this.a(fq2, string, (CommandSender)fp2.aiw);
                } else {
                    this.b(fq2, string, (CommandSender)fp2.aiw);
                }
                fp2.aiv.incrementAndGet();
            }
            catch (RuntimeException runtimeException) {
                fp2.aiu.incrementAndGet();
                this.afm.getLogger().log(Level.WARNING, ahp + fq2.OS + ahq, runtimeException);
            }
        }
        if (fp2.ait >= fp2.aix.aiP.size()) {
            this.a(fp2);
        } else {
            NexusCoreAPI.in().a(() -> this.b(fp2), 1L);
        }
    }

    private File a(fs fs2, String string) {
        File file;
        File file2 = file = string == null || string.trim().isEmpty() ? this.a(fs2) : new File(string.trim());
        if (!file.isAbsolute()) {
            file = new File(new File(afM).getCanonicalFile(), file.getPath());
        }
        File file3 = file.getCanonicalFile();
        File file4 = new File(afM).getCanonicalFile();
        if (!file3.toPath().startsWith(file4.toPath())) {
            throw new IllegalArgumentException(ahr);
        }
        if (!file3.exists()) {
            throw new IllegalArgumentException(ahs + file3.getPath());
        }
        return file3;
    }

    private void a(Player player, Runnable runnable) {
        if (this.afm.isEnabled() && player.isOnline()) {
            NexusCoreAPI.in().b((Entity)player, runnable);
        }
    }

    private void a(CommandSender commandSender, fr fr2) {
        this.afk.g(commandSender, aht);
        this.afk.g(commandSender, ahu + fr2.aiS.name().toLowerCase(Locale.ROOT));
        this.afk.g(commandSender, ahv + this.ay(fr2.aiQ.getPath()));
        this.afk.g(commandSender, ahw + fr2.aiP.size() + ahx + fr2.aiO + ahy + fr2.aiU);
        this.afk.g(commandSender, ahz + fr2.aiT.name().toLowerCase(Locale.ROOT));
        if (fr2.aiP.isEmpty()) {
            this.afk.g(commandSender, ahA);
        } else {
            this.afk.g(commandSender, ahB);
        }
    }

    private void b(NPC nPC, Location location) {
        NexusCoreAPI.in().b(location, () -> {
            if (!nPC.a(location, SpawnReason.COMMAND)) {
                this.afm.getLogger().warning(aif + fI.s(nPC) + aig);
            }
        });
    }

    private String a(DataKey dataKey, String string, String string2) {
        String string3 = dataKey.z1(ahC).getString(ahD);
        if (string3 == null || string3.trim().isEmpty()) {
            string3 = string == null ? string2 : string.replaceAll(ahE, ahF);
        }
        return string3 == null || string3.isEmpty() ? ahG + string2 : string3;
    }

    private String a(String string, ft ft2) {
        String string2;
        String string3;
        String string4 = string3 = string == null ? ahH : string.replaceAll(ahE, ahF);
        if (string3.isEmpty()) {
            string3 = ahH;
        }
        if (this.afj.a(string3, (NPC)null)) {
            return string3;
        }
        if (ft2 == ft.SKIP) {
            return null;
        }
        int n2 = 2;
        while (!this.afj.a(string2 = string3 + afE + n2++, (NPC)null)) {
        }
        return string2;
    }

    private void a(fq fq2) {
        if (fq2.OS == null || fq2.OS.trim().isEmpty()) {
            fq2.OS = ahI + UUID.randomUUID().toString().substring(0, 8);
        }
        fq2.OS = fq2.OS.replaceAll(ahE, ahF);
        if (fq2.name == null || fq2.name.isEmpty()) {
            fq2.name = fq2.OS;
        }
        if (fq2.aiJ == null || fq2.aiJ.isEmpty()) {
            fq2.aiI.add(ahJ);
        }
    }

    private List<File> a(File file, String string) {
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(ahK);
        }
        ArrayList<File> arrayList = new ArrayList<File>();
        try (Stream<Path> stream = Files.walk(file.toPath(), new FileVisitOption[0]);){
            stream.filter(path -> Files.isRegularFile(path, new LinkOption[0])).filter(path -> path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(string)).limit(10001L).forEach(path -> arrayList.add(path.toFile()));
        }
        catch (IOException iOException) {
            throw new IllegalArgumentException(ahL, iOException);
        }
        if (arrayList.size() > 10000) {
            throw new IllegalArgumentException(ahM);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private Equipment$EquipmentSlot aw(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.toLowerCase(Locale.ROOT).replace('-', '_');
        if (string2.equals(ahN) || string2.equals(ahO) || string2.equals(ahP)) {
            return Equipment$EquipmentSlot.HAND;
        }
        if (string2.equals(ahQ) || string2.equals(ahR)) {
            return Equipment$EquipmentSlot.OFF_HAND;
        }
        if (string2.equals(ahS) || string2.equals(ahT)) {
            return Equipment$EquipmentSlot.HELMET;
        }
        if (string2.equals(ahU) || string2.equals(ahV) || string2.equals(ahW)) {
            return Equipment$EquipmentSlot.CHESTPLATE;
        }
        if (string2.equals(ahX) || string2.equals(ahY)) {
            return Equipment$EquipmentSlot.LEGGINGS;
        }
        if (string2.equals(ahZ) || string2.equals(aia)) {
            return Equipment$EquipmentSlot.BOOTS;
        }
        if (string2.equals(aib)) {
            return Equipment$EquipmentSlot.BODY;
        }
        if (string2.equals(aic)) {
            return Equipment$EquipmentSlot.SADDLE;
        }
        return null;
    }

    private Map<String, Equipment$EquipmentSlot> hn() {
        LinkedHashMap<String, Equipment$EquipmentSlot> linkedHashMap = new LinkedHashMap<String, Equipment$EquipmentSlot>();
        linkedHashMap.put(ahN, Equipment$EquipmentSlot.HAND);
        linkedHashMap.put(ahQ, Equipment$EquipmentSlot.OFF_HAND);
        linkedHashMap.put(ahS, Equipment$EquipmentSlot.HELMET);
        linkedHashMap.put(ahU, Equipment$EquipmentSlot.CHESTPLATE);
        linkedHashMap.put(ahX, Equipment$EquipmentSlot.LEGGINGS);
        linkedHashMap.put(ahZ, Equipment$EquipmentSlot.BOOTS);
        return linkedHashMap;
    }

    private String ax(String string) {
        int n2 = string.lastIndexOf(46);
        return n2 <= 0 ? string : string.substring(0, n2);
    }

    private String prefix() {
        return this.afk.prefix();
    }

    private String ay(String string) {
        return string == null ? "" : string.replace(aid, "").replace(aie, "");
    }

    private void a(CommandSender commandSender, String string) {
        this.afk.a(commandSender, this.ay(string));
    }

    static {
        afn = nL.h("FHv7KT4OxL9aOUGXk0Rx+cHV4sgQlg2KwG8+rIzV7OMRMsdAgAv1Y+MiNmWwe56YrxnPQxNcfOxXoWJE/fdG7nWeEeVR1g==", -561325212);
        afo = nL.h("JMifSIU9dxWTFz9JvZrU4yPvJ7nLL9MpXDjpPumAWunsvlFQcZkbV8JPIKJUxd8GRar9mYbCBfPE8RDUNIIW", -1418057354);
        afp = nL.h("tXUbASJZKpYUH7rXKy0nx1vynI20r61eyqZWm26AWg==", -14075524);
        afq = nL.h("nlzXcJ9A5PG4Hn4KM/9X0MFOY3FImJDaXz2ZdUJH2mcwuW2RmvicIEx6Dgs7FuA=", -554572959);
        afr = nL.h("/BAyEadT", -1396664396);
        afs = nL.h("6F0uzie9PhO09VoYCDg=", 1217694965);
        aft = nL.h("F/NksvKbMh69jD8=", 1995059633);
        afu = nL.h("5ynRZXO82OtRICZrOxiZ", 286773971);
        afv = nL.h("pr7pvGhYtUg4weORUzAmU0iKQ0+uGSUey+GqiNmwJzTY8D+Y3tVqqGkaDG+QfW8p43Y=", 1378197139);
        afw = nL.h("so7bwpQQoZ63VNUVZ8Q3E+yR24mecv5Rs7RGAOaNTQc6EM4UHql+hwYu59RToHOai+9aT80YSgr4fOk=", 1199637870);
        afx = nL.h("kVqeYMPJiTRDMzfP8bPp0MqZ5BeNjw==", 2012183838);
        afy = nL.h("XsXwTEuRIVbL85GMPZgA6/39/eMXOCpEOwAZuOUj7e3BO2E=", -441578390);
        afz = nL.h("NzhC5ImfnfyrxpQ5L2TjO9G3AwXTKNy2JtyGjvltLFe07Qgxu+VLmumnq2Npxh8=", -2039572617);
        afA = nL.h("8M7U17+c/6fCln7Dten1OlsRjG9Xsi5FDuc=", 1771710132);
        afB = nL.h("oeai9y/mBygF1T9cuviiz1jHoPjWpof5IZdVU4zrDCa9p6r16MAtopM+", 1363930681);
        afC = nL.h("vUYrplhgSzyyAQOSCEionw==", 1490060246);
        afD = nL.h("1XP5cS6FTvK3qsVF1A4a", -407981403);
        afE = nL.h("Hg==", 1165517646);
        afF = nL.h("oAumz1l++TWTTYCGJUtU908qUOb0tPRvR7xl5ulQ", 767378983);
        afG = nL.h("dUtGSPY8", -812203691);
        afH = nL.h("6v0k87SSEQ==", -246409227);
        afI = nL.h("WQ8gSwqrYwr00NktFoGrVa+kPr1ovd1XIlXBn19CwaOj/0tN1MDhDgU=", 146515009);
        afJ = nL.h("j9S1s4U/LQ==", 1796488755);
        afK = nL.h("CXuXPUgCs1Lw/6F+wcTv", -251805624);
        afL = nL.h("oGDAfOxSq4VJYWKiqgr2qQ==", 1590661313);
        afM = nL.h("/w==", -1339727608);
        afN = nL.h("hrWSEfnU+g==", 21426088);
        afO = nL.h("D8O3RZNrb+u6sg8g9o+kMDGh/UbF8+vj2ttn", 662684460);
        afP = nL.h("kFPNLLIDlu8=", -2027326119);
        afQ = nL.h("rWqvIr/g", 1264919420);
        afR = nL.h("DyQkXMA=", 1510479820);
        afS = nL.h("eQ540D+sEw==", 1818640240);
        afT = nL.h("aNOhmWil", -1014473716);
        afU = nL.h("8NWVpgUpcc0uMKhvwUw=", 1158536783);
        afV = nL.h("QuvItTmitqH80RRAbCjN", -974639461);
        afW = nL.h("G+WRYe/UlVBZqfC6NmKffJbGkg==", 849220574);
        afX = nL.h("TdQ=", -2061952871);
        afY = nL.h("Fz5Jtg==", 1849413977);
        afZ = nL.h("TwL2AoE7d1Lvgbc=", -934570812);
        aga = nL.h("rpdCXQ==", 48479644);
        agb = nL.h("MV6M+m6n", -896035466);
        agc = nL.h("bqNfpSZMXT2W51n85Ug=", 1847890262);
        agd = nL.h("Y6k3fjtzJUIOmQ==", -823084196);
        agf = nL.h("wBznEggX9HPTMA==", -192959005);
        agg = nL.h("cBqN1HeEODnkZA==", 1995539769);
        agh = nL.h("74lZvgyljLnCwWTt", -383882749);
        agi = nL.h("bPYcPchSMuQe7/KDmfI=", -398672865);
        agj = nL.h("OzhAjt5Lad39", -1340190374);
        agk = nL.h("+uviZ6eDY7N/Pw==", 70864173);
        agl = nL.h("/z7q2AjBag==", 1586273877);
        agm = nL.h("QDQNowcTPNd2BKYR", -1503566316);
        agn = nL.h("vfwEFGo=", 716325078);
        ago = nL.h("Pi6+VrfT5IXapH9N", 1548755612);
        agp = nL.h("0i8sLY21NMgLQsSbSBetdpVDH5M=", 1734688246);
        agq = nL.h("zbPRQYQ9uII+gLQU/2L+A8PQ", 1320641462);
        agr = nL.h("RS8gSjQj/fo6PkKVRrbNAnUc1w==", 1037415039);
        ags = nL.h("klgDogn5yK47CrQ8PWm/6SdC5Q==", -679742809);
        agt = nL.h("I2Q0DMvW3iJKtvJl15fK", 1558614492);
        agu = nL.h("X8sU6DkzhTQ34NmBaGzq", 239523288);
        agv = nL.h("faAQRqDOCbmn", -940945694);
        agw = nL.h("le7XjtqcF4yzYMka0HnHXmu1hbAArxoPVMcU", 1702004826);
        agx = nL.h("yAe9IYWUL3EkPQ==", -1024134809);
        agy = nL.h("VxbH9hQ=", -1294688297);
        agz = nL.h("9kHjklaHf+UGRQ==", 1478507290);
        agA = nL.h("Tnj/Xf6ANjQFL38u", -317287701);
        agB = nL.h("ak8pDQ==", -1514860287);
        agC = nL.h("rXM+k84=", -1299387271);
        agD = nL.h("ygOU6g/8/XaSLHxffQ==", -1132295614);
        agE = nL.h("SrXyXzZRklFxSUGxdA==", 1437329435);
        agF = nL.h("7eLzXg==", -1919511254);
        agG = nL.h("fCALG9v3SMjQsA==", -498857516);
        agH = nL.h("kKzVJHaqNIiggTg=", -534687233);
        agI = nL.h("mAvn2w==", -697842203);
        agJ = nL.h("bAycRQMU", 613467603);
        agK = nL.h("4Hl6RY6nUZ7T", 1037677481);
        agL = nL.h("gTAsuqM3SpXOEqL2hsE=", -1932206847);
        agM = nL.h("3Q==", -1825299966);
        agN = nL.h("9wu7Q/9I3a6z1A77ktN4ZQhtpY8SS0iyUTeR8LuFZJy7", -1175313475);
        agO = nL.h("OFkZcLRI4jsM2XdOVMM=", 812164332);
        agP = nL.h("rs3O1GU4YyVyS5EjBw==", 1922912228);
        agQ = nL.h("IuCnwtU1c4Dfag==", 2117496107);
        agR = nL.h("AMBGetwJcm0GRk1XIHA=", -1132347218);
        agS = nL.h("oniKFsAhobciJD0V", 279486873);
        agT = nL.h("iyBAGkAMYVZ4GzUbXdo=", -1512851831);
        agU = nL.h("zWZZTbiF/g==", 1261932180);
        agV = nL.h("z6Cuf5u7dnbs8DsP2NMkMOetYlEVXruTVihAYX7uzbeK01Sa", 2129905523);
        agW = nL.h("BRuhM1uct8+UZQ==", -1891593592);
        agX = nL.h("JG8Ooj3O6W9dsdM=", 1973799624);
        agY = nL.h("Bd2QOw==", 494905581);
        agZ = nL.h("0MtN9w==", -574916448);
        aha = nL.h("6g==", -1673728277);
        ahb = nL.h("SQgm", 2902849);
        ahc = nL.h("19Y=", -2116759990);
        ahd = nL.h("Z5JM8Pc=", 793521580);
        ahe = nL.h("tQ==", 1230161238);
        ahf = nL.h("nUE=", -1269632859);
        ahg = nL.h("VzPt", -1289650852);
        ahh = nL.h("vR8Y3lBcGazfc2w99ZlfE7DDmJK64abJbayrdvhix09Grwd3p3RhbIA=", -1417987530);
        ahi = nL.h("DKRymqkPt0UoCFC6PSPEwAixNB0aoxy148OHVITkmgHk6RyU6ECestuJ", 1416242485);
        ahj = nL.h("1cQsldS1kTBgrhAPmuu2I2Dwcl6qXfFd5kT8CPq0gUtL9Mfq", -1470355621);
        ahk = nL.h("tPUe", -2118449347);
        ahl = nL.h("R4QsIw==", -1501739515);
        ahm = nL.h("xsQKPXw=", 785223581);
        ahn = nL.h("H9AGM3o=", 377942509);
        aho = nL.h("0srgew==", 1682602777);
        ahp = nL.h("eohx4sjxNf4Bh/ai3soAUgJfBXZ1PQ==", -1173790331);
        ahq = nL.h("7w==", -650402659);
        ahr = nL.h("lVdDzoKa+X0AYkTHR2ufgByugt4+2WgwdtP0nHGxtwhTVmlm/EpWdTlW6T5UxG4=", 1710469020);
        ahs = nL.h("tTwfsO0l8/tI61W/17cdI+QZNH845LQsZxHPineU", 847829785);
        aht = nL.h("iQbdCRkqdJjogVf7Yu8nmxD+t6GNkv/CfgTpubquw6pjhY3XHw4LzSG1Ozg79WCzbx3g/psbs7uDYO27FgMKkQ==", 1130843062);
        ahu = nL.h("7SFNNmg7mB0g/kqg1THloQ4mzf1B2YKEIMqZwQ==", -835723593);
        ahv = nL.h("rTeyrc1rnyhlHSAmUBsyPuVG3AIDBq1HhDI=", 1811528370);
        ahw = nL.h("qebCSukLcr595hLuwKvp6b0/Zo03cXkm3wc=", -809786224);
        ahx = nL.h("QE+ztz0D5fr5iMi4bf8V0l8VBVLncDHubZ27fvL38JY=", -1944326900);
        ahy = nL.h("fywTGW4h9fUqKW9UskN/Z7lVqK/8RT2BPpC7GWbeIA==", -256795874);
        ahz = nL.h("sb3gJV0pi2MjcpZF7u8ZiH3FhYcNgb8DQSWrhlKMStOg7uHmcA==", -434316827);
        ahA = nL.h("n0di3QG+I9Xbih9othJYf0fQn0HhugShturF63zO7mIxP+z9yVI=", -1419494800);
        ahB = nL.h("JuInOwF2g/fLljuyj3qhQC/SmRv/2gDO8oSChsaFsiKiwCQMjtTAvMbxEcPO04uk486Mc2UFj+e+hZecVfbco4EOVKqUNSoR65KNEDp9TqqrgjbxsYBfdHd2A38/iShm1gMXrnEm+DY=", -671450682);
        ahC = nL.h("cLvB+vIVq2w=", 823183563);
        ahD = nL.h("rwl9MtURFIKrSlg=", -1778592241);
        ahE = nL.h("vonPHlDonMMr6B9q1r4J", 881548196);
        ahF = nL.h("zw==", 1704342172);
        ahG = nL.h("oTiJmQ==", 235999076);
        ahH = nL.h("l+y60bZ5MdG3/O7U", 235511071);
        ahI = nL.h("783dO9j17P0C", 1312210640);
        ahJ = nL.h("x1CNMUfYKDOqqZuS0w==", -611054918);
        ahK = nL.h("HI3KuZ5Noh0gLrtwwSnrZdnNbxMnhVsnFNQYq5CzJeo=", 943570671);
        ahL = nL.h("MsfOwriXGgoRqnFDzEcyooRUP1nGiuMucPonYQ==", -1546038747);
        ahM = nL.h("FJ9Wy6Nvv47uPtotfJNsgMZgaH1E7C2NBqQbYfsxrBDoKGP7Mn2UDCQh", -1769354915);
        ahN = nL.h("nNqgNg==", 1591140577);
        ahO = nL.h("tJJmhSbssz5v", 542611167);
        ahP = nL.h("6dbvpaCB6Xs=", 1035386280);
        ahQ = nL.h("GnrUVncsIg==", 958779849);
        ahR = nL.h("z0/lyM70rvM=", -474489056);
        ahS = nL.h("a4YMAtQs", -177036235);
        ahT = nL.h("tyqewQ==", -715917672);
        ahU = nL.h("xenoJ0rKm/QXIQ==", -1108578948);
        ahV = nL.h("zapj8aZpjOGqfYQ=", -2049381886);
        ahW = nL.h("BLwpgIg=", -1128600432);
        ahX = nL.h("Cxvfsx2myMM=", -237421043);
        ahY = nL.h("8TeDMw==", -1282633725);
        ahZ = nL.h("5uJQewg=", 1564902297);
        aia = nL.h("RSGvyw==", -1719043717);
        aib = nL.h("c+/NVA==", 1138465846);
        aic = nL.h("H4N9K4LI", 1332896033);
        aid = nL.h("Qg==", 0x552555F);
        aie = nL.h("xQ==", -1765891501);
        aif = nL.h("8f7s2oxlKPYHoNHTYHw=", -167389396);
        aig = nL.h("tlH/hLxMfIy0Z8qzwbvovUOk29d1bIyxCZCSKUe6uuZgVtRYOaD63Q==", 2133554933);
        aih = nL.h("BB6VIZDZmJytSUstY5RDwmbsBfgdhTuZPUq/Uu5zGA==", -847375624);
        aii = nL.h("WLDdbatGVDQS+aEU+5+ef5FPRkwr4DY=", -1579900174);
        aij = nL.h("dKGKVQtKNT+yQ0lSAqHfwq95x9VY1R8=", -1675462179);
        aik = nL.h("QiOREIktHfbiOx8waXY=", 506018449);
        ail = nL.h("+OnoDmckwKvBtdiKM9b80MvqcxXjw50zQnVdYZhNz+M=", 1391999568);
        aim = nL.h("QmAED8aSvovIOssuf+8bhVhLWNIVC2DUzp60MhcusySZKLpD/l8zqjTg3XKt/ugmEYMbtxnyAA==", -127526262);
        ain = nL.h("wihWVQNKOtxBBq9DNnm3qVKGT0dFFTz0HIlPRZyMTg==", 643814889);
        aio = nL.h("bCnWEMdtXzGhJqc5+EBED2oNqkGbQQVc4WYD3rraR097nIN0L3sChg221+zSLMV/R+G1aoEH1bE=", 483519979);
        aip = nL.h("YZ7wiRaoq5WlkCF+86Uf87wgNWBmO9LdWgkGzIlm+Q==", 681651726);
        aiq = nL.h("Lu2ql0x63hENx/6JD72kMtue", -1804956688);
        air = nL.h("LxO0opMajlo=", 1399612676);
    }
}

