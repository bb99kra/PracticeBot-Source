package com.sheldera.practicebot.x;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryManagerMXBean;
import java.lang.management.MemoryPoolMXBean;
import java.lang.management.MemoryUsage;
import java.util.Collection;
import java.util.List;
import javax.management.AttributeNotFoundException;
import javax.management.InstanceNotFoundException;
import javax.management.IntrospectionException;
import javax.management.MBeanAttributeInfo;
import javax.management.MBeanException;
import javax.management.MBeanInfo;
import javax.management.MBeanNotificationInfo;
import javax.management.MBeanOperationInfo;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import javax.management.ReflectionException;
import javax.management.openmbean.CompositeData;
import javax.management.openmbean.TabularData;

public class o1 {
   private static final MBeanServer dc = ManagementFactory.getPlatformMBeanServer();
   private static final String[] dd;
   private static long de;
   private static long df;

   public static void reset() {
      de = 0L;
      df = 0L;
   }

   public static long J() {
      return de;
   }

   public static long L() {
      return df;
   }

   public static void M() {
      int var12 = 0;
      byte var13 = 2;

      long var0;
      long var2;
      do {
         N();
         var0 = de;
         long var4 = df;
         long var8 = System.currentTimeMillis();
         System.gc();
         long var10 = System.currentTimeMillis();
         N();
         var2 = de;
         long var6 = df;
         System.out.println("GC: " + var0 / 1024L / 1024L + "MB -> " + var2 / 1024L / 1024L + "MB  tGC=" + (var6 - var4) + "  tSys=" + (var10 - var8));
         var12++;
      } while ((Math.abs(var0 - var2) > 3145728L || var12 < var13) && var12 < 5);
   }

   private static void N() {
      try {
         Thread.sleep(100L);
      } catch (InterruptedException var1) {
         Thread.currentThread().interrupt();
      }
   }

   public static void O() {
      p0 var0 = new p0();

      for (GarbageCollectorMXBean var2 : ManagementFactory.getGarbageCollectorMXBeans()) {
         try {
            dc.addNotificationListener(var2.getObjectName(), var0, null, var2);
         } catch (InstanceNotFoundException var4) {
            throw new RuntimeException(var4);
         }
      }

      M();
      reset();
   }

   private static void a(ObjectName var0) {
      CompositeData var1;
      try {
         var1 = (CompositeData)dc.getAttribute(var0, "LastGcInfo");
      } catch (InstanceNotFoundException | MBeanException | ReflectionException | AttributeNotFoundException var19) {
         var19.printStackTrace();
         throw new RuntimeException();
      }

      String[] var2 = new String[]{"GcThreadCount", "duration", "id", "startTime", "endTime"};
      Object[] var3 = var1.getAll(var2);
      p1 var4 = new p1((Integer)var3[0], (Long)var3[1], (Long)var3[2], (Long)var3[3], (Long)var3[4]);
      String var5 = "memoryUsageBeforeGc";
      String var6 = "memoryUsageAfterGc";
      TabularData var7 = (TabularData)var1.get(var5);
      TabularData var8 = (TabularData)var1.get(var6);

      for (String var12 : dd) {
         CompositeData var13 = var7.get(new Object[]{var12});
         MemoryUsage var14 = MemoryUsage.from((CompositeData)var13.get("value"));
         CompositeData var15 = var8.get(new Object[]{var12});
         MemoryUsage var16 = MemoryUsage.from((CompositeData)var15.get("value"));
         long var17 = var16.getUsed() - var14.getUsed();
         var4.j(var17);
      }

      de = de + var4.dl;
      df = df + var4.dh;
   }

   public static void P() {
      try {
         MBeanServer var0 = ManagementFactory.getPlatformMBeanServer();

         for (ObjectName var3 : var0.queryNames(null, null)) {
            if (var3.toString().contains("GarbageCollector")) {
               System.out.println(var3);
               MBeanInfo var4 = var0.getMBeanInfo(var3);

               for (MBeanAttributeInfo var8 : var4.getAttributes()) {
                  System.out.println("AI: " + var8.getName() + "  --  " + var8.getDescription());
               }

               for (MBeanNotificationInfo var50 : var4.getNotifications()) {
                  System.out.println("NI: " + var50.getName() + "  --  " + var50.getDescription());
               }

               for (MBeanOperationInfo var51 : var4.getOperations()) {
                  System.out.println("OI: " + var51.getName() + "  --  " + var51.getDescription());
               }

               System.out.println("ColC: " + var0.getAttribute(var3, "CollectionCount"));
               System.out.println("ColT: " + var0.getAttribute(var3, "CollectionTime"));
               System.out.println("LGCI: " + var0.getAttribute(var3, "LastGcInfo"));
               CompositeData var36 = (CompositeData)var0.getAttribute(var3, "LastGcInfo");
               System.out.println("cds: " + var36.getClass().getName() + " " + var36.getCompositeType());
               String[] var41 = new String[]{"GcThreadCount", "duration", "endTime", "id", "memoryUsageAfterGc", "memoryUsageBeforeGc", "startTime"};

               for (String var10 : var41) {
                  Object var11 = var36.get(var10);
                  if (!(var11 instanceof TabularData)) {
                     System.out.println(" " + var10 + " -> " + var11);
                  }

                  if (var11 instanceof TabularData) {
                     TabularData var12 = (TabularData)var11;
                     System.out.println("TD: " + var10);

                     for (CompositeData var15 : var12.values()) {
                        String[] var16 = new String[]{"committed", "init", "max", "used"};
                        System.out.println("222- \"key\" -> " + var15.get("key"));

                        for (String var20 : var16) {
                           CompositeData var21 = (CompositeData)var15.get("value");
                           System.out.println("         " + var20 + " -> " + var21.get(var20));
                        }
                     }
                  }
               }

               for (Object var53 : var36.values()) {
                  System.out.println("v=(" + var53.getClass().getName() + ")" + var53);
               }
            }
         }

         for (GarbageCollectorMXBean var29 : ManagementFactory.getGarbageCollectorMXBeans()) {
            System.out.println("GC-Bean: " + var29.getName() + "   c=" + var29.getCollectionCount() + "  t=" + var29.getCollectionTime());
         }

         for (MemoryManagerMXBean var30 : ManagementFactory.getMemoryManagerMXBeans()) {
            System.out.println("MM-Bean: " + var30.getName());

            for (String var48 : var30.getMemoryPoolNames()) {
               ;
            }
         }

         MemoryMXBean var28 = ManagementFactory.getMemoryMXBean();
         System.out.println("M-Bean: pfc=deprecated  heap=" + var28.getHeapMemoryUsage() + "  non-heap=" + var28.getNonHeapMemoryUsage());

         for (MemoryPoolMXBean var33 : ManagementFactory.getMemoryPoolMXBeans()) {
            System.out.println("MP-Bean: " + var33.getName() + "  " + var33.getType() + "  peak=" + var33.getPeakUsage());

            for (String var54 : var33.getMemoryManagerNames()) {
               System.out.println("MP-MM: " + var54);
            }
         }
      } catch (ReflectionException | InstanceNotFoundException var22) {
         throw new RuntimeException(var22);
      } catch (IntrospectionException var23) {
         throw new RuntimeException(var23);
      } catch (AttributeNotFoundException var24) {
         throw new RuntimeException(var24);
      } catch (MBeanException var25) {
         throw new RuntimeException(var25);
      }
   }

   private static void a(TabularData var0, Object var1, String var2) {
      if (var2.length() > 10) {
         System.out.println("ABORTING!");
      } else {
         Object var6 = var2 + " ";
         if (var1 instanceof String) {
            System.out.println(var6 + var1);
            a(var0, var0.get(new Object[]{var1}), var6 + "+");
         } else if (var1 instanceof CompositeData) {
            CompositeData var7 = (CompositeData)var1;
            System.out.println(var6 + "CD: " + var7.getCompositeType());

            for (Object var5 : var7.values()) {
               a(var0, var5, (String)var6);
            }
         } else if (!(var1 instanceof Collection)) {
            if (var1 instanceof Long) {
               System.out.println(var6 + "Long: " + var1);
            } else {
               System.out.println("Not supported: " + var1.getClass());
            }
         } else {
            System.out.println(var6 + "Collection: " + var1.getClass().getName());

            for (Object var4 : (Collection)var1) {
               a(var0, var4, (String)var6);
            }
         }
      }
   }

   static {
      List var0 = ManagementFactory.getMemoryPoolMXBeans();
      dd = new String[var0.size()];
      int var1 = 0;

      for (MemoryPoolMXBean var3 : var0) {
         dd[var1++] = var3.getName();
      }
   }
}
