/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.base.Splitter
 *  com.google.common.io.ByteArrayDataOutput
 *  com.google.common.io.ByteStreams
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Keyed
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCCollisionEvent;
import com.sheldera.nexusnpc.api.event.NPCPistonPushEvent;
import com.sheldera.nexusnpc.api.event.NPCPushEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Vector;

public class lp {
    private static String bMS;
    private static final Random bMT;
    private static boolean bMU;
    private static boolean bMV;
    private static final DecimalFormat bMW;
    private static final /* synthetic */ String bMX;
    private static final /* synthetic */ String bMY;
    private static final /* synthetic */ String bMZ;
    private static final /* synthetic */ String bNa;
    private static final /* synthetic */ String bNb;
    private static final /* synthetic */ String bNc;
    private static final /* synthetic */ String bNd;
    private static final /* synthetic */ String bNe;
    private static final /* synthetic */ String bNf;
    private static final /* synthetic */ String bNg;
    private static final /* synthetic */ String bNh;
    private static final /* synthetic */ String bNi;
    private static final /* synthetic */ String bNj;
    private static final /* synthetic */ String bNk;
    private static final /* synthetic */ String bNl;
    private static final /* synthetic */ String bNm;
    private static final /* synthetic */ String bNn;
    private static final /* synthetic */ String bNo;
    private static final /* synthetic */ String bNp;
    private static final /* synthetic */ String bNq;
    private static final /* synthetic */ String bNr;
    private static final /* synthetic */ String bNs;
    private static final /* synthetic */ String bNt;
    private static final /* synthetic */ String bNu;
    private static final /* synthetic */ String bNv;
    private static final /* synthetic */ String bNw;
    private static final /* synthetic */ String bNx;
    private static final /* synthetic */ String bNy;
    private static final /* synthetic */ String bNz;
    private static final /* synthetic */ String bNA;
    private static final /* synthetic */ String bNB;
    private static final /* synthetic */ String bNC;
    private static final /* synthetic */ String bND;
    private static final /* synthetic */ String bNE;
    private static final /* synthetic */ String bNF;
    private static final /* synthetic */ String bNG;
    private static final /* synthetic */ String bNH;
    private static final /* synthetic */ String bNI;
    private static final /* synthetic */ String bNJ;
    private static final /* synthetic */ String bNK;
    private static final /* synthetic */ String bNL;
    private static final /* synthetic */ String bNM;
    private static final /* synthetic */ String bNN;
    private static final /* synthetic */ String bNO;

    private lp() {
    }

    public static void d(NPC nPC, Entity entity) {
        if (NPCCollisionEvent.getHandlerList().getRegisteredListeners().length > 0) {
            Bukkit.getPluginManager().callEvent((Event)new NPCCollisionEvent(nPC, entity));
        }
    }

    public static boolean c0(NPC nPC) {
        if (nPC == null) {
            return false;
        }
        NPCPistonPushEvent nPCPistonPushEvent = new NPCPistonPushEvent(nPC);
        if (nPC.nt()) {
            nPCPistonPushEvent.setCancelled(true);
        }
        Bukkit.getPluginManager().callEvent((Event)nPCPistonPushEvent);
        return nPCPistonPushEvent.isCancelled();
    }

    public static Vector a(NPC nPC, double d2, double d3, double d4) {
        boolean bl2;
        boolean bl3 = bl2 = nPC == null || !nPC.nt() || nPC.mU().b(NPC$Metadata.COLLIDABLE) && (Boolean)nPC.mU().a(NPC$Metadata.COLLIDABLE) != false;
        if (NPCPushEvent.getHandlerList().getRegisteredListeners().length == 0) {
            return bl2 ? new Vector(d2, d3, d4) : null;
        }
        Vector vector = new Vector(d2, d3, d4);
        NPCPushEvent nPCPushEvent = new NPCPushEvent(nPC, vector, null);
        nPCPushEvent.setCancelled(!bl2);
        Bukkit.getPluginManager().callEvent((Event)nPCPushEvent);
        return !nPCPushEvent.isCancelled() ? nPCPushEvent.lx() : null;
    }

    public static float o(float f2) {
        float f3 = (float)((double)f2 % 360.0);
        if ((double)f3 >= 180.0) {
            f3 = (float)((double)f3 - 360.0);
        }
        if ((double)f3 < -180.0) {
            f3 = (float)((double)f3 + 360.0);
        }
        return f3;
    }

    public static float a(float f2, float f3, float f4, float f5) {
        while (f2 < f3) {
            f2 += f5;
        }
        while (f2 >= f4) {
            f2 -= f5;
        }
        return f2;
    }

    public static int a(TimeUnit timeUnit, Duration duration) {
        return (int)(timeUnit.convert(duration.getSeconds(), TimeUnit.SECONDS) + timeUnit.convert(duration.getNano(), TimeUnit.NANOSECONDS));
    }

    public static ItemStack a(Material material, String string) {
        return lp.c(material, string, null);
    }

    public static ItemStack c(Material material, String string, String string2) {
        ItemStack itemStack = new ItemStack(material, 1);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(ChatColor.RESET + Messaging.H(string));
        if (string2 != null) {
            itemMeta.setLore(Arrays.asList(Messaging.H(string2).split(bMX)));
        }
        itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static void a(Entity entity, float f2, float f3) {
        double d2 = Math.cos(Math.toRadians(f3));
        Vector vector = new Vector(Math.sin(Math.toRadians(f2)) * -d2, -Math.sin(Math.toRadians(f3)), Math.cos(Math.toRadians(f2)) * d2).normalize();
        lp.d(entity, entity.getLocation().clone().add(vector));
    }

    public static void b(Entity entity, Entity entity2) {
        if (entity2 == null || entity == null || entity.getWorld() != entity2.getWorld()) {
            return;
        }
        if (entity2 instanceof LivingEntity) {
            lc.look(entity, entity2);
        } else {
            lp.d(entity, entity2.getLocation());
        }
    }

    public static void d(Entity entity, Location location) {
        lp.a(entity, location, false);
    }

    public static void a(Entity entity, Location location, boolean bl2) {
        lp.a(entity, location, bl2, true);
    }

    public static void a(Entity entity, Location location, boolean bl2, boolean bl3) {
        if (location == null || entity.getWorld() != location.getWorld()) {
            return;
        }
        lc.look(entity, location, bl2, bl3);
    }

    public static Location g(Block block) {
        Location location = block.getLocation();
        Location location2 = new Location(location.getWorld(), (double)location.getBlockX() + 0.5, (double)location.getBlockY(), (double)location.getBlockZ() + 0.5);
        BoundingBox boundingBox = lc.getCollisionBox(block);
        if (boundingBox != null && boundingBox.aIp - boundingBox.aIs < 0.6) {
            location2.setY(location2.getY() + (boundingBox.aIp - boundingBox.aIs));
        }
        return location2;
    }

    public static Entity r(UUID uUID) {
        if (bMU) {
            return Bukkit.getEntity((UUID)uUID);
        }
        for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (!entity.getUniqueId().equals(uUID)) continue;
                return entity;
            }
        }
        return null;
    }

    public static Location y(Entity entity) {
        return entity instanceof LivingEntity ? ((LivingEntity)entity).getEyeLocation() : entity.getLocation();
    }

    public static EntityType b(String string, String ... stringArray) {
        try {
            return EntityType.valueOf((String)string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            for (String string2 : stringArray) {
                try {
                    return EntityType.valueOf((String)string2);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                }
            }
            return null;
        }
    }

    public static Material c(String string, String ... stringArray) {
        try {
            return Material.valueOf((String)string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            for (String string2 : stringArray) {
                try {
                    return Material.valueOf((String)string2);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                }
            }
            return null;
        }
    }

    public static Random sW() {
        return bMT;
    }

    public static String s(UUID uUID) {
        return bMY + uUID.toString().replace(bMZ, "").substring(0, 12);
    }

    public static float a(Entity entity, double d2, double d3) {
        Location location = entity.getLocation();
        double d4 = location.getX();
        double d5 = location.getZ();
        double d6 = d4 + d2;
        double d7 = d5 + d3;
        if (d5 > d7) {
            return (float)(-Math.toDegrees(Math.atan((d4 - d6) / (d5 - d7))));
        }
        if (d5 < d7) {
            return (float)(-Math.toDegrees(Math.atan((d4 - d6) / (d5 - d7)))) + 180.0f;
        }
        return location.getYaw();
    }

    public static boolean z(Entity entity) {
        Location location = entity.getLocation();
        if (!lp.w(location)) {
            return false;
        }
        Block block = location.getBlock();
        Block block2 = block.getRelative(BlockFace.UP);
        return block.getType().isSolid() && block2.getType().isSolid() && lc.isSolid(block) && lc.isSolid(block2);
    }

    public static boolean g(EntityType entityType) {
        if (entityType.name().equals(bNa) || entityType.name().equals(bNb) || entityType.name().equals(bNc) || entityType.name().contains(bNd) || entityType.name().equals(bNe) || entityType.name().equals(bNf) || entityType.name().equals(bNg)) {
            return true;
        }
        switch (entityType) {
            case BAT: 
            case BLAZE: 
            case ENDER_DRAGON: 
            case WITHER: {
                return true;
            }
        }
        return false;
    }

    public static boolean bK(String string) {
        return bMS != null ? string.startsWith(bMS) : false;
    }

    public static boolean a(ItemStack itemStack, Equipment$EquipmentSlot equipment$EquipmentSlot) {
        return bMV && itemStack.hasItemMeta() && itemStack.getItemMeta().hasEquippable() && itemStack.getItemMeta().getEquippable().getSlot() == equipment$EquipmentSlot.toBukkit();
    }

    public static boolean h(EntityType entityType) {
        String string = entityType.name();
        return entityType == EntityType.HORSE || string.contains(bNh) || string.equals(bNi) || string.equals(bNj) || string.equals(bNk) || string.equals(bNl) || string.equals(bNm);
    }

    public static boolean w(Location location) {
        if (location.getWorld() == null) {
            return false;
        }
        int n2 = location.getBlockX() >> 4;
        int n3 = location.getBlockZ() >> 4;
        return location.getWorld().isChunkLoaded(n2, n3);
    }

    public static boolean a(PlayerInteractEntityEvent playerInteractEntityEvent) {
        try {
            return playerInteractEntityEvent.getHand() == EquipmentSlot.OFF_HAND;
        }
        catch (NoSuchMethodError noSuchMethodError) {
            return false;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            return false;
        }
    }

    public static boolean c(PlayerInteractEvent playerInteractEvent) {
        try {
            return playerInteractEvent.getHand() == EquipmentSlot.OFF_HAND;
        }
        catch (NoSuchMethodError noSuchMethodError) {
            return false;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            return false;
        }
    }

    public static <T extends Keyed> String af(Class<T> clazz) {
        return bNn + Joiner.on((String)bNo).join(Bukkit.getRegistry(clazz).stream().map(keyed -> keyed.getKey().getKey()).iterator()).replace('_', ' ').toLowerCase(Locale.ROOT);
    }

    public static String h(Object[] objectArray) {
        return bNn + Joiner.on((String)bNo).join(objectArray).replace('_', ' ').toLowerCase(Locale.ROOT);
    }

    public static <T extends Enum<?>> T a(T[] TArray, String string) {
        string = string.replace('-', '_').replace(' ', '_');
        for (T t2 : TArray) {
            if (!string.equalsIgnoreCase(((Enum)t2).name()) && (!string.equalsIgnoreCase(bNp) || !((Enum)t2).name().equals(bNq))) continue;
            return t2;
        }
        for (T t2 : TArray) {
            String string2 = ((Enum)t2).name().toLowerCase(Locale.ROOT);
            if (!string2.replace(bNr, "").equals(string) && !string2.startsWith(string)) continue;
            return t2;
        }
        return null;
    }

    public static boolean e(Player player, String string) {
        if (string.contains(bNs) || string.isEmpty()) {
            return true;
        }
        for (String string2 : Splitter.on((char)',').split((CharSequence)string)) {
            Material material = SpigotUtil.oG() ? Material.matchMaterial((String)string2, (boolean)false) : Material.matchMaterial((String)string2);
            if (material != player.getInventory().getItemInHand().getType()) continue;
            return true;
        }
        return false;
    }

    public static Set<EntityType> g(String ... stringArray) {
        EnumSet<EntityType> enumSet = EnumSet.noneOf(EntityType.class);
        for (String string : stringArray) {
            try {
                enumSet.add(EntityType.valueOf((String)string));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        return enumSet;
    }

    public static String bL(String string) {
        return string.startsWith(bMS) ? string : bMS + string;
    }

    public static String c(String string, UUID uUID) {
        if (uUID.getMostSignificantBits() == 0L) {
            return lp.bM(string);
        }
        return string;
    }

    public static String a(Enum<?> enum_) {
        return enum_.name().toLowerCase(Locale.ROOT).replace('_', ' ');
    }

    public static String x(Location location) {
        return String.format(bNt, location.getWorld().getName(), bMW.format(location.getX()), bMW.format(location.getY()), bMW.format(location.getZ()), bMW.format(location.getYaw()), bMW.format(location.getPitch()));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(NPC nPC, Player player, String string, boolean bl2, boolean bl3) {
        List list = Splitter.on((char)' ').omitEmptyStrings().trimResults().limit(2).splitToList((CharSequence)string);
        String string2 = list.size() == 2 && ((String)list.get(0)).equalsIgnoreCase(bNu) ? (String)list.get(1) : null;
        String string3 = string;
        if (string.startsWith(bNv)) {
            string3 = bNw + string.replaceFirst(bNv, "").trim() + bNx;
        }
        if ((string3.startsWith(bNy) || string3.startsWith(bNz) || string3.startsWith(bNA)) && !string3.contains(bNB)) {
            string3 = string3 + bNC;
        }
        String string4 = Placeholders.a(string3, (CommandSender)player, nPC);
        Messaging.m(() -> bNG + string4 + bNH + (nPC == null ? -1 : nPC.mY()) + bNI + player);
        if (!bl3) {
            NexusCoreAPI.in().i(() -> Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), string4));
            return;
        }
        boolean bl4 = player.isOp();
        if (bl2) {
            lc.setOpWithoutSaving(player, true);
        }
        try {
            if (string2 != null) {
                ByteArrayDataOutput byteArrayDataOutput = ByteStreams.newDataOutput();
                byteArrayDataOutput.writeUTF(bND);
                byteArrayDataOutput.writeUTF(string2);
                player.sendPluginMessage(NexusCoreAPI.im(), bNE, byteArrayDataOutput.toByteArray());
            } else {
                player.chat(bNF + string4);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        finally {
            if (bl2 && !bl4) {
                lc.setOpWithoutSaving(player, false);
            }
        }
    }

    public static void a(List<Block> list, Material material) {
        if (list.isEmpty()) {
            return;
        }
        Location location = new Location(null, 0.0, 0.0, 0.0);
        for (Player player : list.get(0).getWorld().getPlayers()) {
            for (Block block : list) {
                if (material != null) {
                    player.sendBlockChange(block.getLocation(location), material, (byte)0);
                    continue;
                }
                if (SpigotUtil.oG()) {
                    player.sendBlockChange(block.getLocation(location), block.getBlockData());
                    continue;
                }
                player.sendBlockChange(block.getLocation(location), block.getType(), block.getData());
            }
        }
    }

    public static String bM(String string) {
        return string.replaceFirst(Pattern.quote(bMS), "");
    }

    static {
        bMX = nL.h("SQ==", -1448976534);
        bMY = nL.h("lnj4Fg==", 115362098);
        bMZ = nL.h("Aw==", 2000000578);
        bNa = nL.h("fDJ4", -2057618925);
        bNb = nL.h("vh9ixqYC", -2020715701);
        bNc = nL.h("C+NtWm8=", -505155142);
        bNd = nL.h("4jVVbYs=", 355605253);
        bNe = nL.h("bNqt", 2069368912);
        bNf = nL.h("G9v1sgDK7Q==", 1557183350);
        bNg = nL.h("Ycd5MX4J", 1399643525);
        bNh = nL.h("cTaB4w5N", -1060761429);
        bNi = nL.h("/HW8bRVk", -1504558077);
        bNj = nL.h("eli4xg==", -286435089);
        bNk = nL.h("C1TJyuY=", 1897765068);
        bNl = nL.h("Jfs6O8rbatTkoN/3", -1791339883);
        bNm = nL.h("rAZllFg=", 1852043966);
        bNn = nL.h("qk8nxybQLek=", -2088772871);
        bNo = nL.h("f+uBukIsDwYsKDKEsn7ylTs=", -531140671);
        bNp = nL.h("WMefVQ==", -263392630);
        bNq = nL.h("mo6O7vQz1po1S2q8", 1964781083);
        bNr = nL.h("2A==", -1402560573);
        bNs = nL.h("Ww==", 238459925);
        bNt = nL.h("++3wpPbRm6ysdKR7kW5AyHcqM2Su2mEUAA==", -2043401829);
        bNu = nL.h("p96TT0+6", -1456586732);
        bNv = nL.h("BVVf", 801297883);
        bNw = nL.h("cD423qvvmYvSEB8=", 897210227);
        bNx = nL.h("/JNCGmXnmrB9Zcns3ic=", 1780560950);
        bNy = nL.h("WUsa0Q==", 581252730);
        bNz = nL.h("nCQiKBmdbw3U+w==", 312612769);
        bNA = nL.h("YUFQ", 1189712316);
        bNB = nL.h("6vcLSFA=", 647553082);
        bNC = nL.h("vudZj5IFKj2tPw==", -1497331076);
        bND = nL.h("6BM3H3V2uw==", 482015383);
        bNE = nL.h("SPVrk2rpXExvdQ==", -1170813645);
        bNF = nL.h("7w==", -766093185);
        bNG = nL.h("4baqvvMMf6/TX5vRmmLIqA==", 832075129);
        bNH = nL.h("UoCH8+YSINU=", 1601586963);
        bNI = nL.h("oPN6jGWIDjju", 2007978965);
        bNJ = nL.h("XA==", -1286055856);
        bNK = nL.h("d79pvioAtf/txBOs9Q==", -153944271);
        bNL = nL.h("s/LH5cOxFQwt", -809357964);
        bNM = nL.h("WSrgd7cWgfY4tQbLBpalgfLt3TSdSE8r7qChR7/wHObi7Lm8mjECxl4=", -970652830);
        bNN = nL.h("Xf9mmjaG", -1821807099);
        bNO = nL.h("k7CHKmSBhV8Ta8To6Wc3", -1655652099);
        bMS = bNJ;
        bMT = ThreadLocalRandom.current();
        bMU = true;
        bMV = false;
        bMW = new DecimalFormat();
        bMW.setMaximumFractionDigits(2);
        try {
            ItemMeta.class.getMethod(bNK, new Class[0]);
            bMV = true;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            bMV = false;
        }
        try {
            Bukkit.class.getMethod(bNL, UUID.class);
        }
        catch (Exception exception) {
            bMU = false;
        }
        try {
            Class<?> clazz = Class.forName(bNM);
            Object object = clazz.getMethod(bNN, new Class[0]).invoke(null, new Object[0]);
            bMS = (String)object.getClass().getMethod(bNO, new Class[0]).invoke(object, new Object[0]);
        }
        catch (ClassNotFoundException classNotFoundException) {
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

