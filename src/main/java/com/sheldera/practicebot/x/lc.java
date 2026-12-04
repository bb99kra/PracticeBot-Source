/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Iterables
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.GameProfileRepository
 *  com.mojang.authlib.ProfileLookupCallback
 *  com.mojang.authlib.minecraft.client.MinecraftClient
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Registry
 *  org.bukkit.Sound
 *  org.bukkit.World
 *  org.bukkit.attribute.Attributable
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.entity.Enderman
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.FishHook
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Ocelot
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Tameable
 *  org.bukkit.entity.Wither
 *  org.bukkit.event.Event
 *  org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryView
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.SkullMeta
 *  org.bukkit.scoreboard.Team
 *  org.bukkit.util.Vector
 *  org.slf4j.helpers.NOPLogger
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.ProfileLookupCallback;
import com.mojang.authlib.minecraft.client.MinecraftClient;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.event.NPCKnockbackEvent;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.EntityDim;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.iD;
import com.sheldera.practicebot.x.jZ;
import com.sheldera.practicebot.x.kU;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.kW;
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.kd;
import com.sheldera.practicebot.x.ld;
import com.sheldera.practicebot.x.le;
import com.sheldera.practicebot.x.lf;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.attribute.Attributable;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Wither;
import org.bukkit.event.Event;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Vector;
import org.slf4j.helpers.NOPLogger;

public class lc {
    private static lf bKx;
    private static MethodHandle bKy;
    private static boolean bKz;
    private static MethodHandle bKA;
    private static final MethodHandles.Lookup bKB;
    private static Field bKC;
    private static boolean bKD;
    private static MethodHandle bKE;
    private static boolean bKF;
    private static boolean bKG;
    private static MethodHandle bKH;
    private static MethodHandle bKI;
    private static MethodHandle bKJ;
    private static MethodHandle bKK;
    private static MethodHandle bKL;
    private static MethodHandle bKM;
    private static MethodHandle bKN;
    private static MethodHandle bKO;
    private static final /* synthetic */ String bKP;
    private static final /* synthetic */ String bKQ;
    private static final /* synthetic */ String bKR;
    private static final /* synthetic */ String bKS;
    private static final /* synthetic */ String bKT;
    private static final /* synthetic */ String bKU;
    private static final /* synthetic */ String bKV;
    private static final /* synthetic */ String bKW;
    private static final /* synthetic */ String bKX;
    private static final /* synthetic */ String bKY;
    private static final /* synthetic */ String bKZ;
    private static final /* synthetic */ String bLa;
    private static final /* synthetic */ String bLb;
    private static final /* synthetic */ String bLc;
    private static final /* synthetic */ String bLd;
    private static final /* synthetic */ String bLe;
    private static final /* synthetic */ String bLf;
    private static final /* synthetic */ String bLg;
    private static final /* synthetic */ String bLh;
    private static final /* synthetic */ String bLi;
    private static final /* synthetic */ String bLj;
    private static final /* synthetic */ String bLk;
    private static final /* synthetic */ String bLl;
    private static final /* synthetic */ String bLm;
    private static final /* synthetic */ String bLn;
    private static final /* synthetic */ String bLo;
    private static final /* synthetic */ String bLp;
    private static final /* synthetic */ String bLq;
    private static final /* synthetic */ String bLr;
    private static final /* synthetic */ String bLs;
    private static final /* synthetic */ String bLt;
    private static final /* synthetic */ String bLu;
    private static final /* synthetic */ String bLv;
    private static final /* synthetic */ String bLw;
    private static final /* synthetic */ String bLx;
    private static final /* synthetic */ String bLy;
    private static final /* synthetic */ String bLz;
    private static final /* synthetic */ String bLA;
    private static final /* synthetic */ String bLB;
    private static final /* synthetic */ String bLC;
    private static final /* synthetic */ String bLD;
    private static final /* synthetic */ String bLE;
    private static final /* synthetic */ String bLF;
    private static final /* synthetic */ String bLG;
    private static final /* synthetic */ String bLH;
    private static final /* synthetic */ String bLI;
    private static final /* synthetic */ String bLJ;
    private static final /* synthetic */ String bLK;
    private static final /* synthetic */ String bLL;
    private static final /* synthetic */ String bLM;
    private static final /* synthetic */ String bLN;
    private static final /* synthetic */ String bLO;
    private static final /* synthetic */ String bLP;

    private lc() {
    }

    public static void activate(Entity entity) {
        bKx.activate(entity);
    }

    public static Long sF() {
        if (bKE == null) {
            return null;
        }
        try {
            return bKE.invoke();
        }
        catch (Throwable throwable) {
            throw new IllegalStateException(bKP, throwable);
        }
    }

    public static void addEntityToWorld(Entity entity, CreatureSpawnEvent.SpawnReason spawnReason, Consumer<Boolean> consumer) {
        bKx.addEntityToWorld(entity, spawnReason, consumer);
    }

    public static void addOrRemoveFromPlayerList(Entity entity, boolean bl2) {
        NexusCoreAPI.in().a(entity.getLocation(), () -> bKx.addOrRemoveFromPlayerList(entity, bl2));
    }

    public static void attack(LivingEntity livingEntity, LivingEntity livingEntity2) {
        bKx.attack(livingEntity, livingEntity2);
    }

    public static float[][] a(float f2, double[][] dArray) {
        float[][] fArrayArray = new float[8][];
        float f3 = (float)(dArray[1][1] - dArray[2][1]) * 10.0f * ((float)Math.PI / 180);
        float f4 = (float)Math.cos(f3);
        float f5 = (float)Math.sin(f3);
        float f6 = f2 * ((float)Math.PI / 180);
        float f7 = (float)Math.sin(f6);
        float f8 = (float)Math.cos(f6);
        fArrayArray[2] = new float[]{f7 * 0.5f, 0.0f, -f8 * 0.5f};
        fArrayArray[6] = new float[]{f8 * 4.5f, 2.0f, f7 * 4.5f};
        fArrayArray[7] = new float[]{f8 * -4.5f, 2.0f, f7 * -4.5f};
        float f9 = (float)(dArray[1][1] - dArray[0][1]);
        fArrayArray[0] = new float[]{f7 * 6.5f * f4, f9 + f5 * 6.5f, -f8 * 6.5f * f4};
        fArrayArray[1] = new float[]{f7 * 5.5f * f4, f9 + f5 * 5.5f, -f8 * 5.5f * f4};
        for (int i2 = 3; i2 < 6; ++i2) {
            float f10 = f6 + lp.o((float)(dArray[i2][0] - dArray[1][0])) * ((float)Math.PI / 180);
            float f11 = (float)Math.sin(f10);
            float f12 = (float)Math.cos(f10);
            float f13 = (float)(i2 - 2) * 2.0f;
            fArrayArray[i2] = new float[]{-(f7 * 1.5f + f11 * f13) * f4, (float)(dArray[i2][1] - dArray[1][1] - (double)((f13 + 1.5f) * f5) + 1.5), (f8 * 1.5f + f12 * f13) * f4};
        }
        return fArrayArray;
    }

    public static void a(NPC nPC, float f2, double d2, double d3, Consumer<NPCKnockbackEvent> consumer) {
        Vector vector;
        if (nPC.jw() == null) {
            return;
        }
        if (bKF && nPC.jw() instanceof Attributable && (vector = ((Attributable)nPC.jw()).getAttribute((Attribute)SpigotUtil.a(Registry.ATTRIBUTE, bKQ, bKR))) != null) {
            f2 = (float)((double)f2 * (1.0 - vector.getValue()));
        }
        vector = nPC.jw().getVelocity();
        Vector vector2 = new Vector(d2, 0.0, d3).normalize().multiply(f2);
        Vector vector3 = new Vector(vector.getX() / 2.0 - vector2.getX() - vector.getX(), -vector.getY() + (nPC.jw().isOnGround() ? Math.min(0.4, vector.getY() / 2.0 + (double)f2) : vector.getY()), vector.getZ() / 2.0 - vector2.getZ() - vector.getZ());
        NPCKnockbackEvent nPCKnockbackEvent = new NPCKnockbackEvent(nPC, f2, vector3, null);
        Bukkit.getPluginManager().callEvent((Event)nPCKnockbackEvent);
        if (!bKD) {
            nPCKnockbackEvent.lp().multiply(new Vector(-1, 0, -1));
        }
        if (!nPCKnockbackEvent.isCancelled()) {
            consumer.accept(nPCKnockbackEvent);
        }
    }

    public static void cancelMoveDestination(Entity entity) {
        bKx.cancelMoveDestination(entity);
    }

    public static boolean canNavigateTo(Entity entity, Location location, NavigatorParameters navigatorParameters) {
        return bKx.canNavigateTo(entity, location, navigatorParameters);
    }

    public static void a(ItemMeta itemMeta) {
        if (bKz) {
            return;
        }
        if (bKy == null) {
            Class clazz = itemMeta.getClass();
            while (!clazz.getName().contains(bKS)) {
                clazz = clazz.getSuperclass();
            }
            bKy = lc.d(clazz, bKT);
            if (bKy == null) {
                bKz = true;
                return;
            }
        }
        try {
            bKy.invoke(itemMeta, null);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static Iterable<Object> createBundlePacket(List<Object> list) {
        return bKx.createBundlePacket(list);
    }

    public static kV o(Entity entity) {
        return lc.createPacketTracker(entity, new kW());
    }

    public static kV createPacketTracker(Entity entity, kW kW2) {
        return bKx.createPacketTracker(entity, kW2);
    }

    public static GameProfile fillProfileProperties(GameProfile gameProfile, boolean bl2) {
        return bKx.fillProfileProperties(gameProfile, bl2);
    }

    public static void a(String[] stringArray, ProfileLookupCallback profileLookupCallback) {
        if (bKG) {
            bKx.getGameProfileRepository().findProfilesByNames(stringArray, profileLookupCallback);
            return;
        }
        if (bKA == null) {
            try {
                Class<?> clazz = Class.forName(bKU);
                Object object = clazz.getField(bKV).get(null);
                MethodHandle methodHandle = lc.a(bKx.getGameProfileRepository().getClass(), bKW, false, String[].class, clazz, ProfileLookupCallback.class);
                bKA = MethodHandles.insertArguments(methodHandle, 2, object);
            }
            catch (Exception exception) {
                bKA = lc.a(bKx.getGameProfileRepository().getClass(), bKW, false, String[].class, ProfileLookupCallback.class);
            }
        }
        try {
            bKA.invoke(bKx.getGameProfileRepository(), stringArray, profileLookupCallback);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static BlockBreaker getBlockBreaker(Entity entity, Block block, BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration) {
        return bKx.getBlockBreaker(entity, block, blockBreaker$BlockBreakerConfiguration);
    }

    public static Object getBossBar(Entity entity) {
        return bKx.getBossBar(entity);
    }

    public static BoundingBox getBoundingBox(Entity entity) {
        return bKx.getBoundingBox(entity);
    }

    public static double p(Entity entity) {
        return bKx.p(entity);
    }

    public static BoundingBox getCollisionBox(Block block) {
        if (block.getType() == Material.AIR) {
            return BoundingBox.aIu;
        }
        return bKx.getCollisionBox(block).y(block.getX(), block.getY(), block.getZ());
    }

    public static BoundingBox b(BlockData blockData) {
        return bKx.getCollisionBox(blockData);
    }

    public static Map<String, Object> getComponentMap(ItemStack itemStack) {
        return bKx.getComponentMap(itemStack);
    }

    public static Location getDestination(Entity entity) {
        return bKx.getDestination(entity);
    }

    public static int c(NPC nPC, int n2) {
        return nPC == null || nPC.jn().iK().ja() == -1 ? n2 : nPC.jn().iK().ja();
    }

    public static Field a(Class<?> clazz, String string) {
        return lc.a(clazz, string, true);
    }

    public static Field a(Class<?> clazz, String string, boolean bl2) {
        if (clazz == null) {
            return null;
        }
        Field field = null;
        try {
            field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return field;
        }
        catch (Exception exception) {
            if (bl2) {
                Messaging.b(bKX, string, exception.getLocalizedMessage());
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
            }
            return null;
        }
    }

    private static List<Field> a(Class<?> clazz, Class<?> clazz2, boolean bl2) {
        ArrayList<Field> arrayList = new ArrayList<Field>();
        for (Field field : clazz.getDeclaredFields()) {
            if (bl2 ^ Modifier.isStatic(field.getModifiers()) || field.getType() != clazz2) continue;
            arrayList.add(field);
            field.setAccessible(true);
        }
        return arrayList;
    }

    public static List<MethodHandle> b(Class<?> clazz, Class<?> clazz2) {
        List<Field> list = lc.a(clazz, clazz2, false);
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        return list.stream().map(field -> {
            try {
                return bKB.unreflectGetter((Field)field);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return null;
            }
        }).filter(methodHandle -> methodHandle != null).collect(Collectors.toList());
    }

    public static MethodHandle b(Class<?> clazz, String string) {
        return lc.b(clazz, string, true);
    }

    public static MethodHandle b(Class<?> clazz, String string, boolean bl2) {
        return lc.a(lc.a(clazz, string, bl2), bl2);
    }

    public static MethodHandle a(Field field, boolean bl2) {
        if (field == null) {
            return null;
        }
        if (bKC == null) {
            if (bKO == null) {
                Object object;
                try {
                    object = lc.a(Class.forName(bKY), bKZ).get(null);
                }
                catch (Exception exception) {
                    if (bl2) {
                        Messaging.b(bKX, field.getName(), exception.getLocalizedMessage());
                        if (Messaging.ow()) {
                            exception.printStackTrace();
                        }
                    }
                    return null;
                }
                bKO = lc.a(object.getClass(), bLa, true, Field.class).bindTo(object);
                bKH = lc.a(object.getClass(), bLb, true, Field.class).bindTo(object);
                bKN = lc.a(object.getClass(), bLc, true, Object.class, Long.TYPE, Object.class).bindTo(object);
                bKL = lc.a(object.getClass(), bLd, true, Object.class, Long.TYPE, Integer.TYPE).bindTo(object);
                bKK = lc.a(object.getClass(), bLe, true, Object.class, Long.TYPE, Float.TYPE).bindTo(object);
                bKJ = lc.a(object.getClass(), bLf, true, Object.class, Long.TYPE, Double.TYPE).bindTo(object);
                bKI = lc.a(object.getClass(), bLg, true, Object.class, Long.TYPE, Boolean.TYPE).bindTo(object);
                bKM = lc.a(object.getClass(), bLh, true, Object.class, Long.TYPE, Long.TYPE).bindTo(object);
            }
            try {
                boolean bl3 = Modifier.isStatic(field.getModifiers());
                long l2 = (Long)(bl3 ? bKO.invoke(field) : bKH.invoke(field));
                MethodHandle methodHandle = field.getType() == Integer.TYPE ? bKL : (field.getType() == Boolean.TYPE ? bKI : (field.getType() == Double.TYPE ? bKJ : (field.getType() == Float.TYPE ? bKK : (field.getType() == Long.TYPE ? bKM : bKN))));
                return bl3 ? MethodHandles.insertArguments(methodHandle, 0, field.getDeclaringClass(), l2) : MethodHandles.insertArguments(methodHandle, 1, l2);
            }
            catch (Throwable throwable) {
                if (bl2) {
                    Messaging.b(bKX, field.getName(), throwable.getLocalizedMessage());
                    if (Messaging.ow()) {
                        throwable.printStackTrace();
                    }
                }
                return null;
            }
        }
        try {
            bKC.setInt(field, field.getModifiers() & 0xFFFFFFEF);
        }
        catch (Exception exception) {
            if (bl2) {
                Messaging.b(bKX, field.getName(), exception.getLocalizedMessage());
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
            }
            return null;
        }
        try {
            return bKB.unreflectSetter(field);
        }
        catch (Exception exception) {
            if (bl2) {
                Messaging.b(bKX, field.getName(), exception.getLocalizedMessage());
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
            }
            return null;
        }
    }

    public static MethodHandle c(Class<?> clazz, Class<?> clazz2) {
        try {
            List<Field> list = lc.a(clazz, clazz2, false);
            if (list.isEmpty()) {
                return null;
            }
            return lc.a(list.get(0), true);
        }
        catch (Exception exception) {
            Messaging.b(bKX, clazz2, exception.getLocalizedMessage());
            if (Messaging.ow()) {
                exception.printStackTrace();
            }
            return null;
        }
    }

    public static MethodHandle d(Class<?> clazz, Class<?> clazz2) {
        try {
            List<Field> list = lc.a(clazz, clazz2, false);
            if (list.isEmpty()) {
                return null;
            }
            return bKB.unreflectGetter(list.get(0));
        }
        catch (Exception exception) {
            Messaging.b(bKX, clazz2, exception.getLocalizedMessage());
            if (Messaging.ow()) {
                exception.printStackTrace();
            }
            return null;
        }
    }

    public static MethodHandle a(Class<?> clazz, boolean bl2, Class<?> ... classArray) {
        return lc.a(clazz, bl2, null, classArray);
    }

    public static MethodHandle a(Class<?> clazz, boolean bl2, Class<?> clazz2, Class<?> ... classArray) {
        if (clazz == null) {
            return null;
        }
        try {
            Method method = null;
            for (Method method2 : clazz.getDeclaredMethods()) {
                Class<?>[] classArray2;
                if (clazz2 != null && !clazz2.equals(method2.getReturnType()) || (classArray2 = method2.getParameterTypes()).length != classArray.length) continue;
                method = method2;
                for (int i2 = 0; i2 < classArray2.length; ++i2) {
                    if (classArray2[i2] == classArray[i2]) continue;
                    method = null;
                    break;
                }
                if (method != null) break;
            }
            if (method == null) {
                return null;
            }
            method.setAccessible(true);
            return bKB.unreflect(method);
        }
        catch (Exception exception) {
            if (bl2) {
                Messaging.b(bLi, exception.getLocalizedMessage());
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
            }
            return null;
        }
    }

    public static MethodHandle e(Class<?> clazz, Class<?> clazz2) {
        try {
            List<Field> list = lc.a(clazz, clazz2, false);
            if (list.isEmpty()) {
                return null;
            }
            return bKB.unreflectSetter(list.get(0));
        }
        catch (Exception exception) {
            Messaging.b(bKX, clazz2, exception.getLocalizedMessage());
            return null;
        }
    }

    public static MethodHandle f(Class<?> clazz, Class<?> clazz2) {
        try {
            List<Field> list = lc.a(clazz, clazz2, true);
            if (list.isEmpty()) {
                return null;
            }
            return bKB.unreflectGetter(list.get(0));
        }
        catch (Exception exception) {
            Messaging.b(bKX, clazz2, exception.getLocalizedMessage());
            return null;
        }
    }

    public static <T> T g(Class<?> clazz, Class<?> clazz2) {
        try {
            return (T)lc.f(clazz, clazz2).invoke();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static float getForwardBackwardMovement(Entity entity) {
        return bKx.getForwardBackwardMovement(entity);
    }

    public static MethodHandle c(Class<?> clazz, String string) {
        return lc.c(clazz, string, true);
    }

    public static MethodHandle c(Class<?> clazz, String string, boolean bl2) {
        try {
            return bKB.unreflectGetter(lc.a(clazz, string, bl2));
        }
        catch (Exception exception) {
            if (bl2) {
                Messaging.b(bKX, string, exception.getLocalizedMessage());
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
            }
            return null;
        }
    }

    public static float getHeadYaw(Entity entity) {
        return bKx.getHeadYaw(entity);
    }

    public static float a(NPC nPC, float f2) {
        if (nPC == null) {
            return f2;
        }
        if (nPC.mU().b(NPC$Metadata.JUMP_POWER_SUPPLIER)) {
            return ((Float)((Function)nPC.mU().a(NPC$Metadata.JUMP_POWER_SUPPLIER)).apply(nPC)).floatValue();
        }
        return f2;
    }

    public static List<kU> getMetadata(Entity entity) {
        return bKx.getMetadata(entity);
    }

    public static MethodHandle a(Class<?> clazz, String string, boolean bl2, Class<?> ... classArray) {
        if (clazz == null) {
            return null;
        }
        try {
            Method method = clazz.getDeclaredMethod(string, classArray);
            method.setAccessible(true);
            return bKB.unreflect(method);
        }
        catch (Exception exception) {
            if (bl2) {
                Messaging.b(bLi, string, exception.getLocalizedMessage());
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
            }
            return null;
        }
    }

    public static float getMovementSpeed(Entity entity) {
        return bKx.getMovementSpeed(entity);
    }

    public static kV getPacketTracker(Entity entity) {
        PacketNPC packetNPC;
        if (entity == null) {
            return null;
        }
        if (entity instanceof hz && (packetNPC = ((hz)entity).getNPC().n(PacketNPC.class)) != null) {
            return packetNPC.getPacketTracker();
        }
        if (!entity.isValid()) {
            return null;
        }
        return bKx.getPacketTracker(entity);
    }

    public static kV q(Entity entity) {
        return entity == null ? null : bKx.getPacketTracker(entity);
    }

    public static List<Entity> getPassengers(Entity entity) {
        return bKx.getPassengers(entity);
    }

    public static GameProfile getProfile(Player player) {
        return bKx.getProfile(player);
    }

    public static GameProfile getProfile(SkullMeta skullMeta) {
        return bKx.getProfile(skullMeta);
    }

    public static float getRidingHeightOffset(Entity entity, Entity entity2) {
        return bKx.getRidingHeightOffset(entity, entity2);
    }

    public static MethodHandle d(Class<?> clazz, String string) {
        return lc.d(clazz, string, true);
    }

    public static MethodHandle d(Class<?> clazz, String string, boolean bl2) {
        try {
            return bKB.unreflectSetter(lc.a(clazz, string, bl2));
        }
        catch (Exception exception) {
            if (bl2) {
                Messaging.b(bKX, string, exception.getLocalizedMessage());
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
            }
            return null;
        }
    }

    public static Collection<MethodHandle> h(Class<?> clazz, Class<?> clazz2) {
        List<Field> list = lc.a(clazz, clazz2, false);
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        return list.stream().map(field -> {
            try {
                return bKB.unreflectSetter((Field)field);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return null;
            }
        }).filter(methodHandle -> methodHandle != null).collect(Collectors.toList());
    }

    public static String getSoundPath(Sound sound) {
        return bKx.getSoundPath(sound);
    }

    public static Entity getSource(BlockCommandSender blockCommandSender) {
        return bKx.getSource(blockCommandSender);
    }

    public static <T> T e(Class<?> clazz, String string) {
        try {
            return (T)lc.c(clazz, string).invoke();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public static float getStepHeight(Entity entity) {
        return bKx.getStepHeight(entity);
    }

    public static hx getTargetNavigator(Entity entity, Entity entity2, NavigatorParameters navigatorParameters) {
        return bKx.getTargetNavigator(entity, entity2, navigatorParameters);
    }

    public static ht getTargetNavigator(Entity entity, Iterable<Vector> iterable, NavigatorParameters navigatorParameters) {
        return bKx.getTargetNavigator(entity, iterable, navigatorParameters);
    }

    public static ht getTargetNavigator(Entity entity, Location location, NavigatorParameters navigatorParameters) {
        return bKx.getTargetNavigator(entity, location, navigatorParameters);
    }

    public static Entity getVehicle(Entity entity) {
        return bKx.getVehicle(entity);
    }

    public static Collection<Player> r(Entity entity) {
        return bKx.r(entity);
    }

    public static double getWidth(Entity entity) {
        return bKx.getWidth(entity);
    }

    public static float getXZMovement(Entity entity) {
        return bKx.getXZMovement(entity);
    }

    public static float getYaw(Entity entity) {
        return bKx.getYaw(entity);
    }

    public static void i(Class<?> clazz, Class<?> clazz2) {
        try {
            Class<?> clazz3 = Class.forName(bLj);
            Method method = Class.class.getMethod(bLk, new Class[0]);
            Method method2 = clazz3.getMethod(bLl, String.class, clazz3);
            method2.invoke(method.invoke(clazz, new Object[0]), clazz.getPackage().getName(), method.invoke(clazz2, new Object[0]));
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static boolean a(NPC nPC, Supplier<Boolean> supplier, Runnable runnable) {
        if (nPC == null) {
            return supplier.get();
        }
        boolean bl2 = nPC.nt();
        if (!bl2 || !nPC.mU().a(NPC$Metadata.LEASH_PROTECTED, bl2).booleanValue()) {
            return supplier.get();
        }
        if (supplier.get().booleanValue()) {
            runnable.run();
        }
        return false;
    }

    public static boolean isOnGround(Entity entity) {
        return bKx.isOnGround(entity);
    }

    public static boolean isSneaking(Entity entity) {
        return bKx.isSneaking(entity);
    }

    public static boolean isSolid(Block block) {
        return bKx.isSolid(block);
    }

    public static boolean isValid(Entity entity) {
        return bKx.isValid(entity);
    }

    public static void load(CommandManager commandManager) {
        bKx.load(commandManager);
    }

    public static void sG() {
        int[] nArray = SpigotUtil.oE();
        String string = null;
        switch (nArray[1]) {
            case 8: {
                string = bLm;
                break;
            }
            case 10: {
                string = bLn;
                break;
            }
            case 11: {
                string = bLo;
                break;
            }
            case 12: {
                string = bLp;
                break;
            }
            case 13: {
                string = bLq;
                break;
            }
            case 14: {
                string = bLr;
                break;
            }
            case 15: {
                string = bLs;
                break;
            }
            case 16: {
                string = bLt;
                break;
            }
            case 17: {
                string = bLu;
                break;
            }
            case 18: {
                string = bLv;
                break;
            }
            case 19: {
                string = bLw;
                break;
            }
            case 20: {
                string = bLx;
                break;
            }
            case 21: {
                string = nArray[2] < 9 ? bLy : (nArray[2] < 11 ? bLz : bLA);
            }
        }
        switch (nArray[0]) {
            case 26: 
            case 27: {
                string = bLB + nArray[1] + bLC;
            }
        }
        Class<?> clazz = null;
        try {
            clazz = Class.forName(bLD);
        }
        catch (ClassNotFoundException classNotFoundException) {
            clazz = Class.forName(bLE + string + bLF);
        }
        lc.i(clazz, lc.class);
        bKx = (lf)Class.forName(bLG + string + bLH).getConstructor(new Class[0]).newInstance(new Object[0]);
    }

    public static void look(Entity entity, Entity entity2) {
        bKx.look(entity, entity2);
    }

    public static void look(Entity entity, float f2, float f3) {
        bKx.look(entity, f2, f3);
    }

    public static void look(Entity entity, Location location, boolean bl2, boolean bl3) {
        bKx.look(entity, location, bl2, bl3);
    }

    public static void markPoseDirty(Entity entity) {
        bKx.markPoseDirty(entity);
    }

    public static void mount(Entity entity, Entity entity2) {
        bKx.mount(entity, entity2);
    }

    public static InventoryView openAnvilInventory(Player player, Inventory inventory, String string) {
        return bKx.openAnvilInventory(player, inventory, string);
    }

    public static void playAnimation(lh lh2, Player player, Iterable<Player> iterable) {
        bKx.playAnimation(lh2, player, iterable);
    }

    public static Runnable af(Player player) {
        return bKx.playerTicker(player instanceof hz ? ((hz)player).getNPC() : null, player);
    }

    public static void positionInteractionText(Player player, Entity entity, Entity entity2, double d2) {
        bKx.positionInteractionText(player, entity, entity2, d2);
    }

    public static void registerEntityClass(Class<?> clazz, Object object) {
        bKx.registerEntityClass(clazz, object);
    }

    public static void remove(Entity entity) {
        NexusCoreAPI.in().a(entity.getLocation(), () -> bKx.remove(entity));
    }

    public static void removeFromServerPlayerList(Player player) {
        NexusCoreAPI.in().a((Entity)player, () -> bKx.removeFromServerPlayerList(player));
    }

    public static void removeFromWorld(Entity entity) {
        NexusCoreAPI.in().a(entity, () -> bKx.removeFromWorld(entity));
    }

    public static void removeHookIfNecessary(FishHook fishHook) {
        NexusCoreAPI.in().a((Entity)fishHook, () -> bKx.removeHookIfNecessary(fishHook));
    }

    public static void s(Entity entity) {
        bKx.replaceTrackerEntry(entity);
    }

    public static void sendCameraPacket(Player player, Entity entity) {
        bKx.sendCameraPacket(player, entity);
    }

    public static void sendComponent(Player player, Object object) {
        bKx.sendComponent(player, object);
    }

    public static void b(Entity entity, Iterable<Player> iterable) {
        lc.a(entity, iterable, null, null, null);
    }

    public static void a(Entity entity, Iterable<Player> iterable, Float f2, Float f3, Float f4) {
        bKx.sendPositionUpdate(entity, iterable, false, f2, f3, f4);
    }

    public static void a(Entity entity, Float f2, Float f3, Float f4) {
        lc.a(entity, f2, f3, f4, (Player player) -> true);
    }

    public static void a(Entity entity, Float f2, Float f3, Float f4, Function<Player, Boolean> function) {
        lc.a(entity, Iterables.filter(NexusCoreAPI.ii().b(entity.getLocation(), 64.0), player -> (function == null || (Boolean)function.apply((Player)player) != false) && !player.equals((Object)entity)), f2, f3, f4);
    }

    public static boolean sendTabListAdd(Player player, Player player2) {
        return bKx.sendTabListAdd(player, player2);
    }

    public static void a(Player player, Player player2) {
        bKx.sendTabListRemove(player, (Collection<Player>)ImmutableList.of((Object)player2));
    }

    public static void sendTeamPacket(Player player, Team team, int n2) {
        bKx.sendTeamPacket(player, team, n2);
    }

    public static void sendTeamPacket(Player player, String string, Collection<String> collection, ChatColor chatColor, boolean bl2, boolean bl3, int n2) {
        bKx.sendTeamPacket(player, string, collection, chatColor, bl2, bl3, n2);
    }

    public static void setAggressive(Entity entity, boolean bl2) {
        bKx.setAggressive(entity, bl2);
    }

    public static void setAllayDancing(Entity entity, boolean bl2) {
        bKx.setAllayDancing(entity, bl2);
    }

    public static void setArmadilloState(Entity entity, jZ jZ2) {
        bKx.setArmadilloState(entity, jZ2);
    }

    public static void setBodyYaw(Entity entity, float f2) {
        bKx.setBodyYaw(entity, f2);
    }

    public static void setBoundingBox(Entity entity, BoundingBox boundingBox) {
        bKx.setBoundingBox(entity, boundingBox);
    }

    public static void setCamelPose(Entity entity, kb kb2) {
        bKx.setCamelPose(entity, kb2);
    }

    public static void setCustomName(Entity entity, Object object, String string) {
        bKx.setCustomName(entity, object, string);
    }

    public static void setDestination(Entity entity, double d2, double d3, double d4, float f2) {
        bKx.setDestination(entity, d2, d3, d4, f2);
    }

    public static void setDimensions(Entity entity, EntityDim entityDim) {
        bKx.setDimensions(entity, entityDim);
    }

    public static void setEndermanAngry(Enderman enderman, boolean bl2) {
        bKx.setEndermanAngry(enderman, bl2);
    }

    public static void setHeadAndBodyYaw(Entity entity, float f2) {
        bKx.setHeadAndBodyYaw(entity, f2);
    }

    public static void setHeadYaw(Entity entity, float f2) {
        bKx.setHeadYaw(entity, f2);
    }

    public static void a(LivingEntity livingEntity, double d2) {
        bKx.a(livingEntity, d2);
    }

    public static void setLocationDirectly(Entity entity, Location location) {
        bKx.setLocationDirectly(entity, location);
    }

    public static void setLyingDown(Entity entity, boolean bl2) {
        bKx.setLyingDown(entity, bl2);
    }

    public static void setMannequinDescription(Entity entity, Object object) {
        bKx.setMannequinDescription(entity, object);
    }

    public static void setNavigationTarget(Entity entity, Entity entity2, float f2) {
        bKx.setNavigationTarget(entity, entity2, f2);
    }

    public static void setNavigationType(Entity entity, ld ld2) {
        bKx.setNavigationType(entity, ld2);
    }

    public static void setNoGravity(Entity entity, boolean bl2) {
        bKx.setNoGravity(entity, bl2);
    }

    public static void setOpWithoutSaving(Player player, boolean bl2) {
        bKx.setOpWithoutSaving(player, bl2);
    }

    public static void setPandaSitting(Entity entity, boolean bl2) {
        bKx.setPandaSitting(entity, bl2);
    }

    public static void setPeekShulker(Entity entity, int n2) {
        if (!entity.getType().name().equals(bLI)) {
            throw new IllegalArgumentException(bLJ);
        }
        bKx.setPeekShulker(entity, n2);
    }

    public static void setPiglinDancing(Entity entity, boolean bl2) {
        bKx.setPiglinDancing(entity, bl2);
    }

    public static void setPitch(Entity entity, float f2) {
        bKx.setPitch(entity, f2);
    }

    public static void setPolarBearRearing(Entity entity, boolean bl2) {
        bKx.setPolarBearRearing(entity, bl2);
    }

    public static void setPose(Entity entity, iD iD2) {
        bKx.setPose(entity, iD2);
    }

    public static void sendEntityPose(Entity entity, iD iD2, Player player) {
        bKx.sendEntityPose(entity, iD2, player);
    }

    public static void sendSittingPacket(Entity entity, Location location, Player player, boolean bl2) {
        bKx.sendSittingPacket(entity, location, player, bl2);
    }

    public static void destroySittingVehicle(Entity entity) {
        bKx.destroySittingVehicle(entity);
    }

    public static void sendVirtualTextDisplay(Entity entity, Player player, UUID uUID, le le2) {
        bKx.sendVirtualTextDisplay(entity, player, uUID, le2);
    }

    public static void updateVirtualTextDisplay(Player player, UUID uUID, le le2) {
        bKx.updateVirtualTextDisplay(player, uUID, le2);
    }

    public static void destroyVirtualTextDisplay(Entity entity, Player player, UUID uUID) {
        bKx.destroyVirtualTextDisplay(entity, player, uUID);
    }

    public static void forgetVirtualTextDisplay(UUID uUID) {
        bKx.forgetVirtualTextDisplay(uUID);
    }

    public static void refreshEntityForPlayer(Entity entity, Player player) {
        bKx.refreshEntityForPlayer(entity, player);
    }

    public static void setProfile(SkullMeta skullMeta, GameProfile gameProfile) {
        bKx.setProfile(skullMeta, gameProfile);
    }

    public static void setShouldJump(Entity entity) {
        bKx.setShouldJump(entity);
    }

    public static void setSitting(Ocelot ocelot, boolean bl2) {
        bKx.setSitting(ocelot, bl2);
    }

    public static void setSitting(Tameable tameable, boolean bl2) {
        bKx.setSitting(tameable, bl2);
    }

    public static void setSneaking(Entity entity, boolean bl2) {
        bKx.setSneaking(entity, bl2);
    }

    public static void setSnifferState(Entity entity, kd kd2) {
        bKx.setSnifferState(entity, kd2);
    }

    public static void setStepHeight(Entity entity, float f2) {
        NexusCoreAPI.in().a(entity, () -> bKx.setStepHeight(entity, f2));
    }

    public static void a(Team team, boolean bl2) {
        bKx.a(team, bl2);
    }

    public static void setTextDisplayComponent(Entity entity, Object object) {
        bKx.setTextDisplayComponent(entity, object);
    }

    public static void setVerticalMovement(Entity entity, double d2) {
        bKx.setVerticalMovement(entity, d2);
    }

    public static void setWardenPose(Entity entity, Object object) {
        bKx.setWardenPose(entity, object);
    }

    public static void a(Wither wither, int n2) {
        bKx.a(wither, n2);
    }

    public static boolean a(NPC nPC, Supplier<Boolean> supplier) {
        return nPC != null && nPC.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS) ? false : supplier.get();
    }

    public static boolean shouldJump(Entity entity) {
        return bKx.shouldJump(entity);
    }

    public static void shutdown() {
        if (bKx != null) {
            bKx.shutdown();
            bKx = null;
            bKA = null;
        }
    }

    public static void sleep(Player player, boolean bl2) {
        bKx.sleep(player, bl2);
    }

    public static void trySwim(Entity entity) {
        lc.trySwim(entity, MinecraftBlockExaminer.d(entity) ? 0.02f : 0.04f);
    }

    public static void trySwim(Entity entity, float f2) {
        bKx.trySwim(entity, f2);
    }

    public static void updateInventoryTitle(Player player, SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI, String string) {
        bKx.updateInventoryTitle(player, spigotUtil$InventoryViewAPI, string);
    }

    public static void updateNavigationWorld(Entity entity, World world) {
        bKx.updateNavigationWorld(entity, world);
    }

    public static void updatePathfindingRange(NPC nPC, float f2) {
        bKx.updatePathfindingRange(nPC, f2);
    }

    static {
        bKP = nL.h("UwIEnQgUfaRNn/dxMytvqEFYH+Tn8gyhDU2paOU+qiXWIhO8HXg=", -292996315);
        bKQ = nL.h("bHwr7WzDW04hdA2EZskfTL8qJoQK6tS8Cv5Zbw==", -864734457);
        bKR = nL.h("yLHchdMUV1PuztyHGgeTEHm+nB8=", 1631213716);
        bKS = nL.h("1kLtHOjpuYcZKBGOwA==", 393398484);
        bKT = nL.h("d4ImllLgqbeO", -979894142);
        bKU = nL.h("vEXeBRmGJXOzutB4CdxiNRjH75dvnEzF", -2099712766);
        bKV = nL.h("NiFe4khDmU14", 1879592588);
        bKW = nL.h("5VpLDFDUOojz4wCPCsApXB0KUQ==", 1025233296);
        bKX = nL.h("Wk+eorNOHVnU9wuvVgisF9iLIuIy21Mz0XBBodLNNE2Q", -258686103);
        bKY = nL.h("OOISQ/QHaUGqYdXySQem", -1980123129);
        bKZ = nL.h("tN8mNte4kjcL", 221077984);
        bLa = nL.h("vSA/NhGFdG9+ADMrsSjnVwg=", 1222532884);
        bLb = nL.h("qnd8SB0h+uvRb9DG4kqRA5o=", 287527163);
        bLc = nL.h("RVeZDtRtjwqS", -283182299);
        bLd = nL.h("YvRtJWAn", -2035774341);
        bLe = nL.h("HHPKGN4uMcA=", 2118525667);
        bLf = nL.h("f00434oC4+QK", 1417025353);
        bLg = nL.h("xzwK0Bwr70tSgg==", -556639681);
        bLh = nL.h("2pWAsc/HqQ==", 2072289891);
        bLi = nL.h("7m2HzN+0MdSdnbxij0K/Qw+X3mRmKV6hXaQVE8qN+ezu2w==", -730370391);
        bLj = nL.h("OMpKrGakt9EWOuCLhtrqrA==", -462888022);
        bLk = nL.h("7rNDW6rjTdar", -507058532);
        bLl = nL.h("1lT1nnnuDjs=", 1069170028);
        bLm = nL.h("E/UNWeKIrA==", -1470075905);
        bLn = nL.h("Ojvfs8E/aGw=", -1543263937);
        bLo = nL.h("ZjHKekya+M8=", 2115400369);
        bLp = nL.h("Bvlp9kkBcAA=", 1399039113);
        bLq = nL.h("fklYcAOvv5E=", -1489081566);
        bLr = nL.h("uHM6h0eTwfU=", 1861599510);
        bLs = nL.h("O5TMoEWhfbY=", -31552035);
        bLt = nL.h("ZXxRSqTDbjc=", -416327495);
        bLu = nL.h("W05jzHdFPsw=", 1782476823);
        bLv = nL.h("F7UC7AU2uvY=", -453725725);
        bLw = nL.h("aR3bYOC36LE=", 2039757709);
        bLx = nL.h("fRGZIXficHo=", -943057857);
        bLy = nL.h("5E3INwAZpZ4=", 311409688);
        bLz = nL.h("wUJeNhdN9E0=", -1055429472);
        bLA = nL.h("V7Dlos9+fCs=", -416263043);
        bLB = nL.h("CIqTNw==", 1181885281);
        bLC = nL.h("W7VN", 190492381);
        bLD = nL.h("RHXfMvOMTxM/Wx51AELjThj2SRVpGZ669cYKAP9SbdsZ", 1722481716);
        bLE = nL.h("l0erkatXU0iki9pFDF8QwQvLW0Iq", -616692939);
        bLF = nL.h("TV0Whkl4mg==", 803834779);
        bLG = nL.h("AI4oP6QV7w4hrtX8bnHyTd/zpNMmvY+SuCM=", -1234233562);
        bLH = nL.h("SmgomkDm6AZCHkRSVw==", -187425072);
        bLI = nL.h("BNHkrp1biQ==", 624904955);
        bLJ = nL.h("HOLk0cce0HBA2V+BD/3nnVMPgNrhr+2K", 1487933247);
        bLK = nL.h("XHvDtN6MsKZq6pwPMTe9+7Fv4aMez0K2zJ2XJrkTV+6PsY82OrLOj++ryLgGKqRmWsbHkqJBOxTcLH9M1s5aPxg=", -818217129);
        bLL = nL.h("u5WWUChZJNhPaB7/Xg6tYUxsZX3PdAzSphKUIM+7gWjx", -1418594471);
        bLM = nL.h("/gobvYENjoy8Yy91p+n80nIKtKwVlMfwRfJUn2TC0cuSEMtccYabYZN7GfIXNHlwLA==", 1345919284);
        bLN = nL.h("4YjxGUy8kz1BO58C+NQ=", -1497846165);
        bLO = nL.h("xYDRJE943maK", 362563339);
        bLP = nL.h("Q69pnn7P", -954757301);
        bKB = MethodHandles.lookup();
        bKD = true;
        bKF = true;
        bKG = true;
        try {
            Class.forName(bLK);
        }
        catch (ClassNotFoundException classNotFoundException) {
            bKD = false;
        }
        try {
            Class.forName(bLL);
        }
        catch (ClassNotFoundException classNotFoundException) {
            bKF = false;
        }
        try {
            bKE = lc.a(Class.forName(bLM), bLN, false, new Class[0]);
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        try {
            GameProfileRepository.class.getMethod(bKW, String[].class, ProfileLookupCallback.class);
        }
        catch (Exception exception) {
            bKG = false;
        }
        lc.i(Field.class, lc.class);
        bKC = lc.a(Field.class, bLO, false);
        try {
            lc.b(MinecraftClient.class, bLP).invoke(NOPLogger.NOP_LOGGER);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

