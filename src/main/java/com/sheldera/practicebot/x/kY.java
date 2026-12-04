/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Collections2
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Multimap
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.PropertyMap
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Collections2;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.UUID;
import java.util.stream.Collectors;

public class kY {
    public final String bzt;
    public Multimap<String, ln> bzu;
    public final UUID bzv;
    private static Constructor<GameProfile> bzw;
    private static Constructor<GameProfile> bzx;
    private static MethodHandle bzy;
    private static MethodHandle bzz;
    private static MethodHandle bzA;
    private static Constructor<?> bzB;
    private static final /* synthetic */ String bzC;
    private static final /* synthetic */ String bzD;
    private static final /* synthetic */ String bzE;
    private static final /* synthetic */ String bzF;
    private static final /* synthetic */ String bzG;
    private static final /* synthetic */ String bzH;
    private static final /* synthetic */ String bzI;

    public kY(String string, UUID uUID, Multimap<String, ln> multimap) {
        this.bzt = string;
        this.bzv = uUID;
        this.bzu = multimap;
    }

    public GameProfile ap(Object object) {
        try {
            HashMultimap hashMultimap = HashMultimap.create();
            for (String string : this.bzu.keySet()) {
                hashMultimap.putAll((Object)string, (Iterable)Collections2.transform((Collection)this.bzu.get((Object)string), ln2 -> {
                    try {
                        return bzB.newInstance(ln2.bMz, ln2.bMB, ln2.bMA);
                    }
                    catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException exception) {
                        exception.printStackTrace();
                        return null;
                    }
                }));
            }
            if (bzx != null) {
                return bzx.newInstance(kY.ar(object), kY.as(object), new PropertyMap((Multimap)hashMultimap));
            }
            if (bzw != null) {
                GameProfile gameProfile = bzw.newInstance(kY.ar(object), kY.as(object));
                kY.a(gameProfile, (Multimap)hashMultimap);
                return (GameProfile)GameProfile.class.cast(gameProfile);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return null;
    }

    public static kY aq(Object object) {
        if (object == null) {
            return null;
        }
        return new kY(kY.as(object), kY.ar(object), kY.at(object));
    }

    private static UUID ar(Object object) {
        try {
            return bzy.invoke(object);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    private static String as(Object object) {
        try {
            return bzz.invoke(object);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    private static Multimap<String, ln> at(Object object2) {
        try {
            Multimap multimap = bzA.invoke(object2);
            HashMultimap hashMultimap = HashMultimap.create();
            for (String string : multimap.keySet()) {
                hashMultimap.putAll((Object)string, (Iterable)multimap.get((Object)string).stream().map(object -> ln.av(object)).collect(Collectors.toList()));
            }
            return hashMultimap;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    private static void a(Object object, Multimap multimap) {
        try {
            Multimap multimap2 = bzA.invoke(object);
            multimap2.clear();
            multimap2.putAll(multimap);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    static {
        bzC = nL.h("7ypL3SpfpMyuv1soBm6YstePzh+5BQ35dBYa6vsH3JoY3rZhPKI=", 1610537887);
        bzD = nL.h("PNUaL4FZ/bYseeoDjA==", -1814324020);
        bzE = nL.h("0OUhlHMc+kxMEg==", 1052756234);
        bzF = nL.h("U/TQ2AzSHA==", -961521744);
        bzG = nL.h("A/Cg9Q==", -1340394171);
        bzH = nL.h("NdOHIYg=", 1350169560);
        bzI = nL.h("g58=", -1049081427);
        bzy = null;
        bzz = null;
        bzA = null;
        try {
            bzB = Class.forName(bzC).getConstructor(String.class, String.class, String.class);
            bzB.setAccessible(true);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException exception) {
            exception.printStackTrace();
        }
        try {
            bzx = GameProfile.class.getConstructor(UUID.class, String.class, PropertyMap.class);
            bzx.setAccessible(true);
        }
        catch (NoSuchMethodException | SecurityException exception) {
            try {
                bzw = GameProfile.class.getConstructor(UUID.class, String.class);
                bzw.setAccessible(true);
            }
            catch (NoSuchMethodException | SecurityException exception2) {
                exception2.printStackTrace();
            }
        }
        bzA = lc.a(GameProfile.class, bzD, false, new Class[0]);
        if (bzA == null) {
            bzA = lc.a(GameProfile.class, bzE, false, new Class[0]);
        }
        if ((bzz = lc.a(GameProfile.class, bzF, false, new Class[0])) == null) {
            bzz = lc.a(GameProfile.class, bzG, false, new Class[0]);
        }
        if ((bzy = lc.a(GameProfile.class, bzH, false, new Class[0])) == null) {
            bzy = lc.a(GameProfile.class, bzI, false, new Class[0]);
        }
    }
}

