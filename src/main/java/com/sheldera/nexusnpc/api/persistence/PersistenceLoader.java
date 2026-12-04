package com.sheldera.nexusnpc.api.persistence;

import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.common.primitives.Primitives;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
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
import java.util.Map.Entry;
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
   private static final Map<Class<?>, Constructor<?>> aHe = new WeakHashMap<>();
   private static final Map<Class<?>, PersistenceLoader$PersistField[]> aHf = new WeakHashMap<>();
   private static final Map<Class<? extends Persister<?>>, Persister<?>> aHg = new WeakHashMap<>();
   private static final Exception aHh = new PersistenceLoader$1();
   private static final Map<Class<?>, Class<? extends Persister<?>>> aHi = new WeakHashMap<>();
   private static final Map<Class<?>, PersisterRegistry<?>> aHj = new WeakHashMap<>();
   static boolean awQ = false;

   public static <T> PersisterRegistry<T> r(Class<?> var0) {
      PersisterRegistry var1 = new PersisterRegistry();
      aHj.put(var0, var1);
      return var1;
   }

   private static String f(String var0, int var1) {
      return p(var0, Integer.toString(var1));
   }

   private static String p(String var0, String var1) {
      if (var1.isEmpty()) {
         return var0;
      } else if (var1.charAt(0) == '.') {
         return var0.isEmpty() ? var1.substring(1) : var0 + var1;
      } else {
         return var0.isEmpty() ? var1 : var0 + '.' + var1;
      }
   }

   private static void a(PersistenceLoader$PersistField var0, Object var1, Object var2, DataKey var3) {
      Class var5 = var0.nJ();
      Class var6 = var0.nI();
      if (!Collection.class.isAssignableFrom(var6) && !Map.class.isAssignableFrom(var6)) {
         throw aHh;
      } else if (!Collection.class.isAssignableFrom(var5) || var3.A(var0.aHt)) {
         Object var4;
         if (Set.class.isAssignableFrom(var5)) {
            Object var7;
            if (Set.class.isAssignableFrom(var6)) {
               var7 = (Set)var6.newInstance();
            } else if (var0.nJ().isEnum()) {
               var7 = EnumSet.noneOf(var0.nJ());
            } else {
               var7 = (Set)(var2 != null && Set.class.isAssignableFrom(var2.getClass()) ? var2.getClass().newInstance() : Sets.newHashSet());
            }

            a((Collection<Object>)var7, var3, var0);
            var4 = var7;
         } else if (Map.class.isAssignableFrom(var5)) {
            Map var10;
            if (Map.class.isAssignableFrom(var6)) {
               var10 = (Map)var6.newInstance();
            } else {
               boolean var8 = var2 != null && Map.class.isAssignableFrom(var2.getClass()) && !var2.getClass().isInterface();
               var10 = (Map)(var8 ? var2 : new HashMap());
            }

            a(var10, var3, var0);
            var4 = var10;
         } else if (Collection.class.isAssignableFrom(var5)) {
            List var11 = (List)(!List.class.isAssignableFrom(var6) ? new ArrayList() : var6.newInstance());
            Object var16 = var3.y1(var0.aHt);
            if (var16 instanceof List && var6.isAssignableFrom(var16.getClass())) {
               var11 = (List)var16;
            } else {
               a(var11, var3, var0);
            }

            var4 = var11;
         } else if (float[].class.isAssignableFrom(var5)) {
            ArrayList var12 = new ArrayList();

            for (DataKey var9 : var3.z1(var0.aHt).ok()) {
               var12.add((float)var9.getDouble(""));
            }

            var4 = new float[var12.size()];

            for (int var18 = 0; var18 < var12.size(); var18++) {
               ((float[])var4)[var18] = (Float)var12.get(var18);
            }
         } else if (double[].class.isAssignableFrom(var5)) {
            ArrayList var13 = new ArrayList();

            for (DataKey var23 : var3.z1(var0.aHt).ok()) {
               var13.add(var23.getDouble(""));
            }

            var4 = new double[var13.size()];

            for (int var20 = 0; var20 < var13.size(); var20++) {
               ((double[])var4)[var20] = (Double)var13.get(var20);
            }
         } else if (int[].class.isAssignableFrom(var5)) {
            ArrayList var14 = new ArrayList();

            for (DataKey var24 : var3.z1(var0.aHt).ok()) {
               var14.add(var24.getInt(""));
            }

            var4 = new int[var14.size()];

            for (int var22 = 0; var22 < var14.size(); var22++) {
               ((int[])var4)[var22] = (Integer)var14.get(var22);
            }
         } else if (var0.aHt.equals(aHk)) {
            var4 = int.class.isAssignableFrom(var5) ? Integer.parseInt(var3.name()) : var3.name();
         } else {
            var4 = a(var0, var3.z1(var0.aHt));
         }

         if (var4 == null && var0.nL()) {
            throw aHh;
         } else {
            if (!var5.isPrimitive() && !Primitives.isWrapperType(var5)) {
               if (var4 != null && !var5.isAssignableFrom(var4.getClass())) {
                  if (var3.z1(var0.aHt).oo() && var0.aHs.getType() == String.class && var0.aHr == null) {
                     var0.set(var1, var3.z1(var0.aHt).name());
                  }

                  return;
               }
            } else {
               if (var4 == null) {
                  return;
               }

               if (!Primitives.isWrapperType(var5)) {
                  var5 = Primitives.wrap(var5);
               }

               Class var15 = var4.getClass();
               if (var15 == Integer.class && var5 != Integer.class && var5 != Double.class && var5 != Long.class && var5 != Float.class) {
                  return;
               }

               if (var15 == Float.class && var5 != Double.class && var5 != Float.class) {
                  return;
               }

               if (var15 == Double.class && var5 != Double.class) {
                  if (var5 != Float.class) {
                     return;
                  }

                  var4 = ((Double)var4).floatValue();
               }

               if (var15 == Byte.class
                  && var5 != Short.class
                  && var5 != Byte.class
                  && var5 != Integer.class
                  && var5 != Double.class
                  && var5 != Long.class
                  && var5 != Float.class) {
                  return;
               }

               if (var15 == Short.class && var5 != Short.class && var5 != Integer.class && var5 != Double.class && var5 != Long.class && var5 != Float.class) {
                  return;
               }

               if (var15 == Character.class
                  && var5 != Character.class
                  && var5 != Short.class
                  && var5 != Integer.class
                  && var5 != Double.class
                  && var5 != Long.class
                  && var5 != Float.class) {
                  return;
               }
            }

            if (var4 == null && var0.aHq != null) {
               var0.set(var1, var0.aHq);
            } else {
               var0.set(var1, var4);
            }
         }
      }
   }

   private static void a(Collection<Object> var0, DataKey var1, PersistenceLoader$PersistField var2) {
      for (DataKey var4 : var1.z1(var2.aHt).om()) {
         Object var5 = a(var2, var4, var2.nK());
         if (var5 != null) {
            var0.add(var5);
         }
      }
   }

   private static Object a(PersistenceLoader$PersistField var0, DataKey var1, Class<?> var2) {
      Object var3 = a(var0, var1);
      if (var3 != null && var2 != Object.class) {
         Class var4 = var3.getClass();
         if (var2.isPrimitive() || Primitives.isWrapperType(var2)) {
            if (!Primitives.isWrapperType(var4)) {
               var4 = Primitives.wrap(var4);
            }

            if (var2 != var4) {
               if (var2 == Long.class) {
                  return ((Number)var3).longValue();
               }

               if (var2 == Byte.class) {
                  return ((Number)var3).byteValue();
               }

               if (var2 == Short.class) {
                  return ((Number)var3).shortValue();
               }

               if (var2 == Float.class) {
                  return ((Number)var3).floatValue();
               }

               if (var2 == Double.class) {
                  return ((Number)var3).doubleValue();
               }

               if (var2 == Integer.class) {
                  return ((Number)var3).intValue();
               }
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   private static void a(Map<Object, Object> var0, DataKey var1, PersistenceLoader$PersistField var2) {
      for (DataKey var4 : var1.z1(var2.aHt).om()) {
         Object var5 = a(var2, var4, var2.nK());
         if (var5 != null) {
            Object var6 = var4.name();
            Class var7 = var2.aHu.nF();
            if (var7 != String.class) {
               if (!var7.isPrimitive() && !Primitives.isWrapperType(var7)) {
                  if (var7 == UUID.class) {
                     var6 = UUID.fromString(String.valueOf(var6));
                  } else if (SpigotUtil.z(var7)) {
                     var6 = Bukkit.getRegistry(var7).get(SpigotUtil.U(String.valueOf(var6).replace(',', '.')));
                  } else {
                     if (!var7.isEnum()) {
                        throw new UnsupportedOperationException();
                     }

                     var6 = Enum.valueOf(var7, String.valueOf(var6));
                  }
               } else {
                  if (var7 == Long.class) {
                     var6 = Long.parseLong(String.valueOf(var6));
                  }

                  if (var7 == Byte.class) {
                     var6 = Byte.parseByte(String.valueOf(var6));
                  }

                  if (var7 == Short.class) {
                     var6 = Short.parseShort(String.valueOf(var6));
                  }

                  if (var7 == Float.class) {
                     var6 = Float.parseFloat(String.valueOf(var6));
                  }

                  if (var7 == Double.class) {
                     var6 = Double.parseDouble(String.valueOf(var6));
                  }

                  if (var7 == Integer.class) {
                     var6 = Integer.parseInt(String.valueOf(var6));
                  }
               }
            }

            var0.put(var6, var5);
         }
      }
   }

   private static Object a(PersistenceLoader$PersistField var0, DataKey var1) {
      Class var2 = var0.aHs.getType().isEnum() ? var0.aHs.getType() : a(var0.aHs);
      if (var0.aHr == null) {
         if (SpigotUtil.z(var2)) {
            Object var4 = var1.y1("");
            if (var4 instanceof String) {
               return Bukkit.getRegistry(var2).get(SpigotUtil.U(var4.toString()));
            }
         } else if (var2.isEnum()) {
            Class var3 = var2;
            Object var7 = var1.y1("");
            if (var7 instanceof String) {
               try {
                  return Enum.valueOf(var3, var7.toString());
               } catch (IllegalArgumentException var6) {
               }
            }
         }
      }

      return var0.aHr == null ? var1.y1("") : var0.aHr.f(var1);
   }

   private static void s(Class<? extends Persister<?>> var0) {
      if (!aHg.containsKey(var0)) {
         try {
            Constructor var1 = var0.getConstructor();
            var1.setAccessible(true);
            aHg.put(var0, (Persister<?>)var1.newInstance());
         } catch (Exception var2) {
            var2.printStackTrace();
            aHg.put(var0, null);
         }
      }
   }

   private static Persister<?> t(Class<?> var0) {
      if (aHj.containsKey(var0)) {
         return aHj.get(var0);
      } else {
         return (Persister<?>)(Component.class.isAssignableFrom(var0) ? aHj.get(Component.class) : aHg.get(aHi.get(var0)));
      }
   }

   static Persister<?> a(Field var0, Class<?> var1) {
      DelegatePersistence var2 = var0.getAnnotation(DelegatePersistence.class);
      if (var2 == null) {
         return t(var1);
      } else {
         Persister var3 = aHg.get(var2.mC());
         return var3 == null ? aHg.get(aHi.get(var1)) : var3;
      }
   }

   private static PersistenceLoader$PersistField[] u(Class<?> var0) {
      PersistenceLoader$PersistField[] var1 = aHf.get(var0);
      if (var1 == null) {
         aHf.put(var0, var1 = v(var0));
      }

      return var1;
   }

   private static PersistenceLoader$PersistField[] v(Class<?> var0) {
      ArrayList var1 = Lists.newArrayList(var0.getDeclaredFields());

      for (Class var2 = var0.getSuperclass(); var2 != Object.class && var2 != null; var2 = var2.getSuperclass()) {
         var1.addAll(Arrays.asList(var2.getDeclaredFields()));
      }

      Iterator var3 = var1.iterator();

      while (var3.hasNext()) {
         Field var4 = (Field)var3.next();
         var4.setAccessible(true);
         Persist var5 = var4.getAnnotation(Persist.class);
         if (var5 == null) {
            var3.remove();
         } else {
            DelegatePersistence var6 = var4.getAnnotation(DelegatePersistence.class);
            if (var6 != null) {
               Class var7 = var6.mC();
               s(var7);
               Persister var8 = aHg.get(var7);
               if (var8 == null) {
                  var3.remove();
               }
            }
         }
      }

      return Collections2.transform(var1, PersistenceLoader$PersistField::new).toArray(new PersistenceLoader$PersistField[0]);
   }

   private static Class<?> a(Field var0) {
      if (var0.getGenericType() != null && var0.getGenericType() instanceof ParameterizedType) {
         Type[] var1 = ((ParameterizedType)var0.getGenericType()).getActualTypeArguments();
         return var1.length > 0 && var1[0] instanceof Class ? (Class)var1[0] : var0.getType();
      } else {
         return var0.getType();
      }
   }

   public static <T> T a(Class<? extends T> var0, DataKey var1) {
      Object var2 = null;
      if (aHi.containsKey(var0)) {
         return (T)t(var0).f(var1);
      } else {
         try {
            Constructor var3 = aHe.get(var0);
            if (var3 == null) {
               for (Constructor var7 : var0.getDeclaredConstructors()) {
                  DelegatePersistence var8 = var7.getAnnotation(DelegatePersistence.class);
                  if (var8 != null) {
                     a(var0, var8.mC());
                     return (T)t(var0).f(var1);
                  }

                  if (var7.getParameterCount() == 0) {
                     var7.setAccessible(true);
                     var3 = var7;
                     aHe.put(var0, var7);
                     break;
                  }
               }
            }

            var2 = var3.newInstance();
         } catch (Exception var9) {
            Messaging.f(aHl + var0 + aHm + var1);
            var9.printStackTrace();
         }

         return var2 == null ? null : b((T)var2, var1);
      }
   }

   public static <T> T b(T var0, DataKey var1) {
      Class var2 = var0.getClass();
      PersistenceLoader$PersistField[] var3 = u(var2);

      for (PersistenceLoader$PersistField var7 : var3) {
         try {
            var7.aa(var0);
            a(var7, var0, var7.get(var0), var7.m(var1));
         } catch (Exception var9) {
            if (var9 != aHh) {
               var9.printStackTrace();
            }

            return null;
         }
      }

      if (var0 instanceof Persistable) {
         ((Persistable)var0).load(var1);
      }

      return (T)var0;
   }

   public static void a(Class<?> var0, Class<? extends Persister<?>> var1) {
      aHi.put(var0, var1);
      s(var1);
   }

   public static void a(Object var0, DataKey var1) {
      Class var2 = var0.getClass();
      PersistenceLoader$PersistField[] var3 = u(var2);

      for (PersistenceLoader$PersistField var7 : var3) {
         a(var7, var7.get(var0), var7.m(var1));
      }

      if (var0 instanceof Persistable) {
         ((Persistable)var0).save(var1);
      }
   }

   private static void a(PersistenceLoader$PersistField var0, Object var1, DataKey var2) {
      if (var1 == null) {
         var2.B(var0.aHt);
      } else {
         if (Collection.class.isAssignableFrom(var0.nJ())) {
            Collection var3 = (Collection)var1;
            var2.B(var0.aHt);
            int var4 = 0;

            for (Object var6 : var3) {
               String var7 = f(var0.aHt, var4);
               a(var0, var2.z1(var7), var6);
               var4++;
            }
         } else if (Map.class.isAssignableFrom(var0.nJ())) {
            Map var8 = (Map)var1;
            var2.B(var0.aHt);

            for (Entry var16 : var8.entrySet()) {
               String var20 = "";
               if (awQ && var16.getKey() != null && var16.getKey() instanceof Keyed) {
                  NamespacedKey var22 = ((Keyed)var16.getKey()).getKey();
                  var20 = var22.getNamespace() + aHn + var22.getKey().replace('.', ',');
               } else {
                  var20 = String.valueOf(var16.getKey());
               }

               String var23 = p(var0.aHt, var20);
               a(var0, var2.z1(var23), var16.getValue());
            }
         } else if (float[].class.isAssignableFrom(var0.nJ())) {
            float[] var9 = (float[])var1;
            var2.B(var0.aHt);

            for (int var13 = 0; var13 < var9.length; var13++) {
               String var17 = f(var0.aHt, var13);
               a(var0, var2.z1(var17), var9[var13]);
            }
         } else if (double[].class.isAssignableFrom(var0.nJ())) {
            double[] var10 = (double[])var1;
            var2.B(var0.aHt);

            for (int var14 = 0; var14 < var10.length; var14++) {
               String var18 = f(var0.aHt, var14);
               a(var0, var2.z1(var18), var10[var14]);
            }
         } else if (int[].class.isAssignableFrom(var0.nJ())) {
            int[] var11 = (int[])var1;
            var2.B(var0.aHt);

            for (int var15 = 0; var15 < var11.length; var15++) {
               String var19 = f(var0.aHt, var15);
               a(var0, var2.z1(var19), var11[var15]);
            }
         } else {
            if (var0.aHt.equals(aHk)) {
               return;
            }

            a(var0, var2.z1(var0.aHt), var1);
         }
      }
   }

   private static void a(PersistenceLoader$PersistField var0, DataKey var1, Object var2) {
      if (var0.z(var2)) {
         var1.B("");
      } else {
         if (var0.aHr != null) {
            ((Persister<Object>)var0.aHr).a(var2, var1);
         } else if (awQ && var2 instanceof Keyed) {
            NamespacedKey var3 = ((Keyed)var2).getKey();
            var1.setString("", var3.getNamespace() + aHn + var3.getKey());
         } else if (var2 instanceof Enum) {
            var1.setString("", ((Enum)var2).name());
         } else {
            if (var1.oo() && !(var2 instanceof Collection)) {
               return;
            }

            var1.g("", var2);
         }
      }
   }

   static {
      a(Color.class, ColorPersister.class);
      a(Quaternionfc.class, QuaternionfPersister.class);
      a(Quaternionf.class, QuaternionfPersister.class);
      a(Vector3fc.class, Vector3fPersister.class);
      a(Vector3f.class, Vector3fPersister.class);
      a(Vector.class, VectorPersister.class);
      a(Component.class, ComponentPersister.class);
      a(Location.class, LocationPersister.class);
      a(ItemStack.class, ItemStackPersister.class);
      a(EulerAngle.class, EulerAnglePersister.class);
      a(UUID.class, UUIDPersister.class);

      try {
         Class.forName(aHo);
         awQ = true;
         a(NamespacedKey.class, NamespacedKeyPersister.class);
         a(PotionEffect.class, PotionEffectPersister.class);
      } catch (ClassNotFoundException var1) {
      }
   }
}
