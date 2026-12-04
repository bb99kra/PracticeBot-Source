/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Collections2
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.google.common.primitives.Primitives
 *  org.bukkit.Bukkit
 *  org.bukkit.Color
 *  org.bukkit.Keyed
 *  org.bukkit.Location
 *  org.bukkit.NamespacedKey
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.util.EulerAngle
 *  org.bukkit.util.Vector
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.sheldera.nexusnpc.api.persistence;

import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.common.primitives.Primitives;
import com.sheldera.nexusnpc.api.persistence.ColorPersister;
import com.sheldera.nexusnpc.api.persistence.ComponentPersister;
import com.sheldera.nexusnpc.api.persistence.DelegatePersistence;
import com.sheldera.nexusnpc.api.persistence.EulerAnglePersister;
import com.sheldera.nexusnpc.api.persistence.ItemStackPersister;
import com.sheldera.nexusnpc.api.persistence.LocationPersister;
import com.sheldera.nexusnpc.api.persistence.NamespacedKeyPersister;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.Persistable;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader$1;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader$PersistField;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.persistence.PersisterRegistry;
import com.sheldera.nexusnpc.api.persistence.PotionEffectPersister;
import com.sheldera.nexusnpc.api.persistence.QuaternionfPersister;
import com.sheldera.nexusnpc.api.persistence.UUIDPersister;
import com.sheldera.nexusnpc.api.persistence.Vector3fPersister;
import com.sheldera.nexusnpc.api.persistence.VectorPersister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class PersistenceLoader {
    private static final Map<Class<?>, Constructor<?>> aHe;
    private static final Map<Class<?>, PersistenceLoader$PersistField[]> aHf;
    private static final Map<Class<? extends Persister<?>>, Persister<?>> aHg;
    private static final Exception aHh;
    private static final Map<Class<?>, Class<? extends Persister<?>>> aHi;
    private static final Map<Class<?>, PersisterRegistry<?>> aHj;
    static boolean awQ;
    private static final /* synthetic */ String aHk;
    private static final /* synthetic */ String aHl;
    private static final /* synthetic */ String aHm;
    private static final /* synthetic */ String aHn;
    private static final /* synthetic */ String aHo;

    public static <T> PersisterRegistry<T> r(Class<?> clazz) {
        PersisterRegistry persisterRegistry = new PersisterRegistry();
        aHj.put(clazz, persisterRegistry);
        return persisterRegistry;
    }

    private static String f(String string, int n2) {
        return PersistenceLoader.p(string, Integer.toString(n2));
    }

    private static String p(String string, String string2) {
        if (string2.isEmpty()) {
            return string;
        }
        if (string2.charAt(0) == '.') {
            return string.isEmpty() ? string2.substring(1) : string + string2;
        }
        return string.isEmpty() ? string2 : string + '.' + string2;
    }

    private static void a(PersistenceLoader$PersistField persistenceLoader$PersistField, Object object, Object object2, DataKey dataKey) {
        Object object3;
        Set<Object> set;
        Class clazz = persistenceLoader$PersistField.nJ();
        Class<?> clazz2 = persistenceLoader$PersistField.nI();
        if (!Collection.class.isAssignableFrom(clazz2) && !Map.class.isAssignableFrom(clazz2)) {
            throw aHh;
        }
        if (Collection.class.isAssignableFrom(clazz) && !dataKey.A(persistenceLoader$PersistField.aHt)) {
            return;
        }
        if (Set.class.isAssignableFrom(clazz)) {
            set = Set.class.isAssignableFrom(clazz2) ? (EnumSet<Object>)clazz2.newInstance() : (persistenceLoader$PersistField.nJ().isEnum() ? EnumSet.noneOf(persistenceLoader$PersistField.nJ()) : (Set)(object2 != null && Set.class.isAssignableFrom(object2.getClass()) ? object2.getClass().newInstance() : Sets.newHashSet()));
            PersistenceLoader.a(set, dataKey, persistenceLoader$PersistField);
            object3 = set;
        } else if (Map.class.isAssignableFrom(clazz)) {
            if (Map.class.isAssignableFrom(clazz2)) {
                set = (Map)clazz2.newInstance();
            } else {
                boolean bl2 = object2 != null && Map.class.isAssignableFrom(object2.getClass()) && !object2.getClass().isInterface();
                set = (Map)(bl2 ? object2 : new HashMap());
            }
            PersistenceLoader.a(set, dataKey, persistenceLoader$PersistField);
            object3 = set;
        } else if (Collection.class.isAssignableFrom(clazz)) {
            set = !List.class.isAssignableFrom(clazz2) ? new ArrayList() : clazz2.newInstance();
            Object object4 = dataKey.y1(persistenceLoader$PersistField.aHt);
            if (object4 instanceof List && clazz2.isAssignableFrom(object4.getClass())) {
                set = (List)object4;
            } else {
                PersistenceLoader.a(set, dataKey, persistenceLoader$PersistField);
            }
            object3 = set;
        } else if (float[].class.isAssignableFrom(clazz)) {
            set = new ArrayList();
            for (DataKey dataKey2 : dataKey.z1(persistenceLoader$PersistField.aHt).ok()) {
                set.add(Float.valueOf((float)dataKey2.getDouble("")));
            }
            object3 = new float[set.size()];
            for (int i2 = 0; i2 < set.size(); ++i2) {
                ((float[])object3)[i2] = ((Float)set.get(i2)).floatValue();
            }
        } else if (double[].class.isAssignableFrom(clazz)) {
            set = new ArrayList<Object>();
            for (DataKey dataKey3 : dataKey.z1(persistenceLoader$PersistField.aHt).ok()) {
                set.add(dataKey3.getDouble(""));
            }
            object3 = new double[set.size()];
            for (int i3 = 0; i3 < set.size(); ++i3) {
                ((double[])object3)[i3] = (Double)set.get(i3);
            }
        } else if (int[].class.isAssignableFrom(clazz)) {
            set = new ArrayList();
            for (DataKey dataKey4 : dataKey.z1(persistenceLoader$PersistField.aHt).ok()) {
                set.add(dataKey4.getInt(""));
            }
            object3 = new int[set.size()];
            for (int i4 = 0; i4 < set.size(); ++i4) {
                ((int[])object3)[i4] = (Integer)set.get(i4);
            }
        } else {
            object3 = persistenceLoader$PersistField.aHt.equals(aHk) ? (Integer.TYPE.isAssignableFrom(clazz) ? Integer.valueOf(Integer.parseInt(dataKey.name())) : dataKey.name()) : PersistenceLoader.a(persistenceLoader$PersistField, dataKey.z1(persistenceLoader$PersistField.aHt));
        }
        if (object3 == null && persistenceLoader$PersistField.nL()) {
            throw aHh;
        }
        if (clazz.isPrimitive() || Primitives.isWrapperType(clazz)) {
            if (object3 == null) {
                return;
            }
            if (!Primitives.isWrapperType(clazz)) {
                clazz = Primitives.wrap(clazz);
            }
            if ((set = object3.getClass()) == Integer.class && clazz != Integer.class && clazz != Double.class && clazz != Long.class && clazz != Float.class) {
                return;
            }
            if (set == Float.class && clazz != Double.class && clazz != Float.class) {
                return;
            }
            if (set == Double.class && clazz != Double.class) {
                if (clazz == Float.class) {
                    object3 = Float.valueOf(((Double)object3).floatValue());
                } else {
                    return;
                }
            }
            if (set == Byte.class && clazz != Short.class && clazz != Byte.class && clazz != Integer.class && clazz != Double.class && clazz != Long.class && clazz != Float.class) {
                return;
            }
            if (set == Short.class && clazz != Short.class && clazz != Integer.class && clazz != Double.class && clazz != Long.class && clazz != Float.class) {
                return;
            }
            if (set == Character.class && clazz != Character.class && clazz != Short.class && clazz != Integer.class && clazz != Double.class && clazz != Long.class && clazz != Float.class) {
                return;
            }
        } else if (object3 != null && !clazz.isAssignableFrom(object3.getClass())) {
            if (dataKey.z1(persistenceLoader$PersistField.aHt).oo() && persistenceLoader$PersistField.aHs.getType() == String.class && persistenceLoader$PersistField.aHr == null) {
                persistenceLoader$PersistField.set(object, dataKey.z1(persistenceLoader$PersistField.aHt).name());
            }
            return;
        }
        if (object3 == null && persistenceLoader$PersistField.aHq != null) {
            persistenceLoader$PersistField.set(object, persistenceLoader$PersistField.aHq);
            return;
        }
        persistenceLoader$PersistField.set(object, object3);
    }

    private static void a(Collection<Object> collection, DataKey dataKey, PersistenceLoader$PersistField persistenceLoader$PersistField) {
        for (DataKey dataKey2 : dataKey.z1(persistenceLoader$PersistField.aHt).om()) {
            Object object = PersistenceLoader.a(persistenceLoader$PersistField, dataKey2, persistenceLoader$PersistField.nK());
            if (object == null) continue;
            collection.add(object);
        }
    }

    private static Object a(PersistenceLoader$PersistField persistenceLoader$PersistField, DataKey dataKey, Class<?> clazz) {
        Object object = PersistenceLoader.a(persistenceLoader$PersistField, dataKey);
        if (object == null || clazz == Object.class) {
            return object;
        }
        Class clazz2 = object.getClass();
        if (clazz.isPrimitive() || Primitives.isWrapperType(clazz)) {
            if (!Primitives.isWrapperType(clazz2)) {
                clazz2 = Primitives.wrap(clazz2);
            }
            if (clazz != clazz2) {
                if (clazz == Long.class) {
                    return ((Number)object).longValue();
                }
                if (clazz == Byte.class) {
                    return ((Number)object).byteValue();
                }
                if (clazz == Short.class) {
                    return ((Number)object).shortValue();
                }
                if (clazz == Float.class) {
                    return Float.valueOf(((Number)object).floatValue());
                }
                if (clazz == Double.class) {
                    return ((Number)object).doubleValue();
                }
                if (clazz == Integer.class) {
                    return ((Number)object).intValue();
                }
            }
        }
        return object;
    }

    private static void a(Map<Object, Object> map, DataKey dataKey, PersistenceLoader$PersistField persistenceLoader$PersistField) {
        for (DataKey dataKey2 : dataKey.z1(persistenceLoader$PersistField.aHt).om()) {
            Object object = PersistenceLoader.a(persistenceLoader$PersistField, dataKey2, persistenceLoader$PersistField.nK());
            if (object == null) continue;
            Object object2 = dataKey2.name();
            Class<?> clazz = persistenceLoader$PersistField.aHu.nF();
            if (clazz != String.class) {
                if (clazz.isPrimitive() || Primitives.isWrapperType(clazz)) {
                    if (clazz == Long.class) {
                        object2 = Long.parseLong(String.valueOf(object2));
                    }
                    if (clazz == Byte.class) {
                        object2 = Byte.parseByte(String.valueOf(object2));
                    }
                    if (clazz == Short.class) {
                        object2 = Short.parseShort(String.valueOf(object2));
                    }
                    if (clazz == Float.class) {
                        object2 = Float.valueOf(Float.parseFloat(String.valueOf(object2)));
                    }
                    if (clazz == Double.class) {
                        object2 = Double.parseDouble(String.valueOf(object2));
                    }
                    if (clazz == Integer.class) {
                        object2 = Integer.parseInt(String.valueOf(object2));
                    }
                } else if (clazz == UUID.class) {
                    object2 = UUID.fromString(String.valueOf(object2));
                } else if (SpigotUtil.z(clazz)) {
                    object2 = Bukkit.getRegistry(clazz).get(SpigotUtil.U(String.valueOf(object2).replace(',', '.')));
                } else if (clazz.isEnum()) {
                    object2 = Enum.valueOf(clazz, String.valueOf(object2));
                } else {
                    throw new UnsupportedOperationException();
                }
            }
            map.put(object2, object);
        }
    }

    private static Object a(PersistenceLoader$PersistField persistenceLoader$PersistField, DataKey dataKey) {
        Class<?> clazz;
        Class<?> clazz2 = clazz = persistenceLoader$PersistField.aHs.getType().isEnum() ? persistenceLoader$PersistField.aHs.getType() : PersistenceLoader.a(persistenceLoader$PersistField.aHs);
        if (persistenceLoader$PersistField.aHr == null) {
            if (SpigotUtil.z(clazz)) {
                Class<?> clazz3 = clazz;
                Object object = dataKey.y1("");
                if (object instanceof String) {
                    return Bukkit.getRegistry(clazz3).get(SpigotUtil.U(object.toString()));
                }
            } else if (clazz.isEnum()) {
                Class<?> clazz4 = clazz;
                Object object = dataKey.y1("");
                if (object instanceof String) {
                    try {
                        return Enum.valueOf(clazz4, object.toString());
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        // empty catch block
                    }
                }
            }
        }
        return persistenceLoader$PersistField.aHr == null ? dataKey.y1("") : persistenceLoader$PersistField.aHr.f(dataKey);
    }

    private static void s(Class<? extends Persister<?>> clazz) {
        if (aHg.containsKey(clazz)) {
            return;
        }
        try {
            Constructor<Persister<?>> constructor = clazz.getConstructor(new Class[0]);
            constructor.setAccessible(true);
            aHg.put(clazz, constructor.newInstance(new Object[0]));
        }
        catch (Exception exception) {
            exception.printStackTrace();
            aHg.put(clazz, null);
        }
    }

    private static Persister<?> t(Class<?> clazz) {
        if (aHj.containsKey(clazz)) {
            return aHj.get(clazz);
        }
        if (Component.class.isAssignableFrom(clazz)) {
            return aHj.get(Component.class);
        }
        return aHg.get(aHi.get(clazz));
    }

    static Persister<?> a(Field field, Class<?> clazz) {
        DelegatePersistence delegatePersistence = field.getAnnotation(DelegatePersistence.class);
        if (delegatePersistence == null) {
            return PersistenceLoader.t(clazz);
        }
        Persister<?> persister = aHg.get(delegatePersistence.mC());
        return persister == null ? aHg.get(aHi.get(clazz)) : persister;
    }

    private static PersistenceLoader$PersistField[] u(Class<?> clazz) {
        PersistenceLoader$PersistField[] persistenceLoader$PersistFieldArray = aHf.get(clazz);
        if (persistenceLoader$PersistFieldArray == null) {
            persistenceLoader$PersistFieldArray = PersistenceLoader.v(clazz);
            aHf.put(clazz, persistenceLoader$PersistFieldArray);
        }
        return persistenceLoader$PersistFieldArray;
    }

    private static PersistenceLoader$PersistField[] v(Class<?> clazz) {
        ArrayList arrayList = Lists.newArrayList((Object[])clazz.getDeclaredFields());
        for (Class<?> clazz2 = clazz.getSuperclass(); clazz2 != Object.class && clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            arrayList.addAll(Arrays.asList(clazz2.getDeclaredFields()));
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Field field = (Field)iterator.next();
            field.setAccessible(true);
            Persist persist = field.getAnnotation(Persist.class);
            if (persist == null) {
                iterator.remove();
                continue;
            }
            DelegatePersistence delegatePersistence = field.getAnnotation(DelegatePersistence.class);
            if (delegatePersistence == null) continue;
            Class<? extends Persister<?>> clazz3 = delegatePersistence.mC();
            PersistenceLoader.s(clazz3);
            Persister<?> persister = aHg.get(clazz3);
            if (persister != null) continue;
            iterator.remove();
        }
        return Collections2.transform((Collection)arrayList, PersistenceLoader$PersistField::new).toArray(new PersistenceLoader$PersistField[0]);
    }

    private static Class<?> a(Field field) {
        if (field.getGenericType() == null || !(field.getGenericType() instanceof ParameterizedType)) {
            return field.getType();
        }
        Type[] typeArray = ((ParameterizedType)field.getGenericType()).getActualTypeArguments();
        return typeArray.length > 0 && typeArray[0] instanceof Class ? (Class)typeArray[0] : field.getType();
    }

    public static <T> T a(Class<? extends T> clazz, DataKey dataKey) {
        T t2 = null;
        if (aHi.containsKey(clazz)) {
            return (T)PersistenceLoader.t(clazz).f(dataKey);
        }
        try {
            Constructor<?> constructor = aHe.get(clazz);
            if (constructor == null) {
                for (Constructor<?> constructor2 : clazz.getDeclaredConstructors()) {
                    DelegatePersistence delegatePersistence = constructor2.getAnnotation(DelegatePersistence.class);
                    if (delegatePersistence != null) {
                        PersistenceLoader.a(clazz, delegatePersistence.mC());
                        return (T)PersistenceLoader.t(clazz).f(dataKey);
                    }
                    if (constructor2.getParameterCount() != 0) continue;
                    constructor2.setAccessible(true);
                    constructor = constructor2;
                    aHe.put(clazz, constructor);
                    break;
                }
            }
            t2 = (T)constructor.newInstance(new Object[0]);
        }
        catch (Exception exception) {
            Messaging.f(aHl + clazz + aHm + dataKey);
            exception.printStackTrace();
        }
        if (t2 == null) {
            return null;
        }
        return PersistenceLoader.b(t2, dataKey);
    }

    public static <T> T b(T t2, DataKey dataKey) {
        PersistenceLoader$PersistField[] persistenceLoader$PersistFieldArray;
        Class<?> clazz = t2.getClass();
        for (PersistenceLoader$PersistField persistenceLoader$PersistField : persistenceLoader$PersistFieldArray = PersistenceLoader.u(clazz)) {
            try {
                persistenceLoader$PersistField.aa(t2);
                PersistenceLoader.a(persistenceLoader$PersistField, t2, persistenceLoader$PersistField.get(t2), persistenceLoader$PersistField.m(dataKey));
            }
            catch (Exception exception) {
                if (exception != aHh) {
                    exception.printStackTrace();
                }
                return null;
            }
        }
        if (t2 instanceof Persistable) {
            ((Persistable)t2).load(dataKey);
        }
        return t2;
    }

    public static void a(Class<?> clazz, Class<? extends Persister<?>> clazz2) {
        aHi.put(clazz, clazz2);
        PersistenceLoader.s(clazz2);
    }

    public static void a(Object object, DataKey dataKey) {
        PersistenceLoader$PersistField[] persistenceLoader$PersistFieldArray;
        Class<?> clazz = object.getClass();
        for (PersistenceLoader$PersistField persistenceLoader$PersistField : persistenceLoader$PersistFieldArray = PersistenceLoader.u(clazz)) {
            PersistenceLoader.a(persistenceLoader$PersistField, persistenceLoader$PersistField.get(object), persistenceLoader$PersistField.m(dataKey));
        }
        if (object instanceof Persistable) {
            ((Persistable)object).save(dataKey);
        }
    }

    private static void a(PersistenceLoader$PersistField persistenceLoader$PersistField, Object object, DataKey dataKey) {
        if (object == null) {
            dataKey.B(persistenceLoader$PersistField.aHt);
            return;
        }
        if (Collection.class.isAssignableFrom(persistenceLoader$PersistField.nJ())) {
            Collection collection = (Collection)object;
            dataKey.B(persistenceLoader$PersistField.aHt);
            int n2 = 0;
            for (Object e2 : collection) {
                String string = PersistenceLoader.f(persistenceLoader$PersistField.aHt, n2);
                PersistenceLoader.a(persistenceLoader$PersistField, dataKey.z1(string), e2);
                ++n2;
            }
        } else if (Map.class.isAssignableFrom(persistenceLoader$PersistField.nJ())) {
            Map map = (Map)object;
            dataKey.B(persistenceLoader$PersistField.aHt);
            for (Map.Entry entry : map.entrySet()) {
                String string;
                String string2 = "";
                if (awQ && entry.getKey() != null && entry.getKey() instanceof Keyed) {
                    string = ((Keyed)entry.getKey()).getKey();
                    string2 = string.getNamespace() + aHn + string.getKey().replace('.', ',');
                } else {
                    string2 = String.valueOf(entry.getKey());
                }
                string = PersistenceLoader.p(persistenceLoader$PersistField.aHt, string2);
                PersistenceLoader.a(persistenceLoader$PersistField, dataKey.z1(string), entry.getValue());
            }
        } else if (float[].class.isAssignableFrom(persistenceLoader$PersistField.nJ())) {
            float[] fArray = (float[])object;
            dataKey.B(persistenceLoader$PersistField.aHt);
            for (int i2 = 0; i2 < fArray.length; ++i2) {
                String string = PersistenceLoader.f(persistenceLoader$PersistField.aHt, i2);
                PersistenceLoader.a(persistenceLoader$PersistField, dataKey.z1(string), Float.valueOf(fArray[i2]));
            }
        } else if (double[].class.isAssignableFrom(persistenceLoader$PersistField.nJ())) {
            double[] dArray = (double[])object;
            dataKey.B(persistenceLoader$PersistField.aHt);
            for (int i3 = 0; i3 < dArray.length; ++i3) {
                String string = PersistenceLoader.f(persistenceLoader$PersistField.aHt, i3);
                PersistenceLoader.a(persistenceLoader$PersistField, dataKey.z1(string), dArray[i3]);
            }
        } else if (int[].class.isAssignableFrom(persistenceLoader$PersistField.nJ())) {
            int[] nArray = (int[])object;
            dataKey.B(persistenceLoader$PersistField.aHt);
            for (int i4 = 0; i4 < nArray.length; ++i4) {
                String string = PersistenceLoader.f(persistenceLoader$PersistField.aHt, i4);
                PersistenceLoader.a(persistenceLoader$PersistField, dataKey.z1(string), nArray[i4]);
            }
        } else {
            if (persistenceLoader$PersistField.aHt.equals(aHk)) {
                return;
            }
            PersistenceLoader.a(persistenceLoader$PersistField, dataKey.z1(persistenceLoader$PersistField.aHt), object);
        }
    }

    private static void a(PersistenceLoader$PersistField persistenceLoader$PersistField, DataKey dataKey, Object object) {
        if (persistenceLoader$PersistField.z(object)) {
            dataKey.B("");
            return;
        }
        if (persistenceLoader$PersistField.aHr != null) {
            persistenceLoader$PersistField.aHr.a(object, dataKey);
        } else if (awQ && object instanceof Keyed) {
            NamespacedKey namespacedKey = ((Keyed)object).getKey();
            dataKey.setString("", namespacedKey.getNamespace() + aHn + namespacedKey.getKey());
        } else if (object instanceof Enum) {
            dataKey.setString("", ((Enum)object).name());
        } else {
            if (dataKey.oo() && !(object instanceof Collection)) {
                return;
            }
            dataKey.g("", object);
        }
    }

    static {
        aHk = nL.h("use/3w==", -183140717);
        aHl = nL.h("Pe5n6DU/yWbajOUv8VOlmXKsh/MlyBdLEmrZog==", 1038884308);
        aHm = nL.h("Q6243dQ2yA==", 324004009);
        aHn = nL.h("Lg==", 669591674);
        aHo = nL.h("CRvsWs9ewfEhiJ9cdkQM0w==", -67566442);
        aHe = new WeakHashMap();
        aHf = new WeakHashMap();
        aHg = new WeakHashMap();
        aHh = new PersistenceLoader$1();
        aHi = new WeakHashMap();
        aHj = new WeakHashMap();
        awQ = false;
        PersistenceLoader.a(Color.class, ColorPersister.class);
        PersistenceLoader.a(Quaternionfc.class, QuaternionfPersister.class);
        PersistenceLoader.a(Quaternionf.class, QuaternionfPersister.class);
        PersistenceLoader.a(Vector3fc.class, Vector3fPersister.class);
        PersistenceLoader.a(Vector3f.class, Vector3fPersister.class);
        PersistenceLoader.a(Vector.class, VectorPersister.class);
        PersistenceLoader.a(Component.class, ComponentPersister.class);
        PersistenceLoader.a(Location.class, LocationPersister.class);
        PersistenceLoader.a(ItemStack.class, ItemStackPersister.class);
        PersistenceLoader.a(EulerAngle.class, EulerAnglePersister.class);
        PersistenceLoader.a(UUID.class, UUIDPersister.class);
        try {
            Class.forName(aHo);
            awQ = true;
            PersistenceLoader.a(NamespacedKey.class, NamespacedKeyPersister.class);
            PersistenceLoader.a(PotionEffect.class, PotionEffectPersister.class);
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
    }
}

