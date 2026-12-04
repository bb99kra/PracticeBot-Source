/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.p0;
import com.sheldera.practicebot.x.p1;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryPoolMXBean;
import java.lang.management.MemoryUsage;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.management.AttributeNotFoundException;
import javax.management.InstanceNotFoundException;
import javax.management.IntrospectionException;
import javax.management.MBeanException;
import javax.management.MBeanFeatureInfo;
import javax.management.MBeanInfo;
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
        long l2;
        long l3;
        int n2 = 0;
        int n3 = 2;
        do {
            o1.N();
            l3 = de;
            long l4 = df;
            long l5 = System.currentTimeMillis();
            System.gc();
            long l6 = System.currentTimeMillis();
            o1.N();
            l2 = de;
            long l7 = df;
            System.out.println("GC: " + l3 / 1024L / 1024L + "MB -> " + l2 / 1024L / 1024L + "MB  tGC=" + (l7 - l4) + "  tSys=" + (l6 - l5));
        } while ((Math.abs(l3 - l2) > 0x300000L || ++n2 < n3) && n2 < 5);
    }

    private static void N() {
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    public static void O() {
        p0 p02 = new p0();
        for (GarbageCollectorMXBean garbageCollectorMXBean : ManagementFactory.getGarbageCollectorMXBeans()) {
            try {
                dc.addNotificationListener(garbageCollectorMXBean.getObjectName(), p02, null, (Object)garbageCollectorMXBean);
            }
            catch (InstanceNotFoundException instanceNotFoundException) {
                throw new RuntimeException(instanceNotFoundException);
            }
        }
        o1.M();
        o1.reset();
    }

    private static void a(ObjectName objectName) {
        CompositeData compositeData;
        try {
            compositeData = (CompositeData)dc.getAttribute(objectName, "LastGcInfo");
        }
        catch (AttributeNotFoundException | InstanceNotFoundException | MBeanException | ReflectionException jMException) {
            jMException.printStackTrace();
            throw new RuntimeException();
        }
        String[] stringArray = new String[]{"GcThreadCount", "duration", "id", "startTime", "endTime"};
        Object[] objectArray = compositeData.getAll(stringArray);
        p1 p12 = new p1((Integer)objectArray[0], (Long)objectArray[1], (Long)objectArray[2], (Long)objectArray[3], (Long)objectArray[4]);
        String string = "memoryUsageBeforeGc";
        String string2 = "memoryUsageAfterGc";
        TabularData tabularData = (TabularData)compositeData.get(string);
        TabularData tabularData2 = (TabularData)compositeData.get(string2);
        for (String string3 : dd) {
            CompositeData compositeData2 = tabularData.get(new Object[]{string3});
            MemoryUsage memoryUsage = MemoryUsage.from((CompositeData)compositeData2.get("value"));
            CompositeData compositeData3 = tabularData2.get(new Object[]{string3});
            MemoryUsage memoryUsage2 = MemoryUsage.from((CompositeData)compositeData3.get("value"));
            long l2 = memoryUsage2.getUsed() - memoryUsage.getUsed();
            p12.j(l2);
        }
        de += p12.dl;
        df += p12.dh;
    }

    /*
     * Could not resolve type clashes
     */
    public static void P() {
        try {
            MBeanServer mBeanServer = ManagementFactory.getPlatformMBeanServer();
            Set<ObjectName> set = mBeanServer.queryNames(null, null);
            for (Object object : set) {
                if (!((ObjectName)object).toString().contains("GarbageCollector")) continue;
                System.out.println(object);
                Object object2 = mBeanServer.getMBeanInfo((ObjectName)object);
                for (MBeanFeatureInfo mBeanFeatureInfo : ((MBeanInfo)object2).getAttributes()) {
                    System.out.println("AI: " + mBeanFeatureInfo.getName() + "  --  " + mBeanFeatureInfo.getDescription());
                }
                for (MBeanFeatureInfo mBeanFeatureInfo : ((MBeanInfo)object2).getNotifications()) {
                    System.out.println("NI: " + mBeanFeatureInfo.getName() + "  --  " + mBeanFeatureInfo.getDescription());
                }
                for (MBeanFeatureInfo mBeanFeatureInfo : ((MBeanInfo)object2).getOperations()) {
                    System.out.println("OI: " + mBeanFeatureInfo.getName() + "  --  " + mBeanFeatureInfo.getDescription());
                }
                System.out.println("ColC: " + mBeanServer.getAttribute((ObjectName)object, "CollectionCount"));
                System.out.println("ColT: " + mBeanServer.getAttribute((ObjectName)object, "CollectionTime"));
                System.out.println("LGCI: " + mBeanServer.getAttribute((ObjectName)object, "LastGcInfo"));
                CompositeData compositeData = (CompositeData)mBeanServer.getAttribute((ObjectName)object, "LastGcInfo");
                System.out.println("cds: " + compositeData.getClass().getName() + " " + compositeData.getCompositeType());
                String[] stringArray = new String[]{"GcThreadCount", "duration", "endTime", "id", "memoryUsageAfterGc", "memoryUsageBeforeGc", "startTime"};
                for (String string : stringArray) {
                    Object object3 = compositeData.get(string);
                    if (!(object3 instanceof TabularData)) {
                        System.out.println(" " + string + " -> " + object3);
                    }
                    if (!(object3 instanceof TabularData)) continue;
                    TabularData tabularData = (TabularData)object3;
                    System.out.println("TD: " + string);
                    Collection<?> collection = tabularData.values();
                    for (CompositeData compositeData2 : collection) {
                        String[] stringArray2 = new String[]{"committed", "init", "max", "used"};
                        System.out.println("222- \"key\" -> " + compositeData2.get("key"));
                        for (String string2 : stringArray2) {
                            CompositeData compositeData3 = (CompositeData)compositeData2.get("value");
                            System.out.println("         " + string2 + " -> " + compositeData3.get(string2));
                        }
                    }
                }
                for (Object e2 : compositeData.values()) {
                    System.out.println("v=(" + e2.getClass().getName() + ")" + e2);
                }
            }
            for (Object object : ManagementFactory.getGarbageCollectorMXBeans()) {
                System.out.println("GC-Bean: " + object.getName() + "   c=" + object.getCollectionCount() + "  t=" + object.getCollectionTime());
            }
            for (Object object : ManagementFactory.getMemoryManagerMXBeans()) {
                System.out.println("MM-Bean: " + object.getName());
                for (String string : object.getMemoryPoolNames()) {
                }
            }
            MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
            System.out.println("M-Bean: pfc=deprecated  heap=" + memoryMXBean.getHeapMemoryUsage() + "  non-heap=" + memoryMXBean.getNonHeapMemoryUsage());
            for (Object object2 : ManagementFactory.getMemoryPoolMXBeans()) {
                System.out.println("MP-Bean: " + object2.getName() + "  " + (Object)((Object)object2.getType()) + "  peak=" + object2.getPeakUsage());
                for (String string : object2.getMemoryManagerNames()) {
                    System.out.println("MP-MM: " + string);
                }
            }
        }
        catch (InstanceNotFoundException | ReflectionException jMException) {
            throw new RuntimeException(jMException);
        }
        catch (IntrospectionException introspectionException) {
            throw new RuntimeException(introspectionException);
        }
        catch (AttributeNotFoundException attributeNotFoundException) {
            throw new RuntimeException(attributeNotFoundException);
        }
        catch (MBeanException mBeanException) {
            throw new RuntimeException(mBeanException);
        }
    }

    private static void a(TabularData tabularData, Object object, String string) {
        if (string.length() > 10) {
            System.out.println("ABORTING!");
            return;
        }
        string = string + " ";
        if (object instanceof String) {
            System.out.println(string + object);
            o1.a(tabularData, tabularData.get(new Object[]{object}), string + "+");
            return;
        }
        if (object instanceof CompositeData) {
            CompositeData compositeData = (CompositeData)object;
            System.out.println(string + "CD: " + compositeData.getCompositeType());
            for (Object obj : compositeData.values()) {
                o1.a(tabularData, obj, string);
            }
            return;
        }
        if (object instanceof Collection) {
            System.out.println(string + "Collection: " + object.getClass().getName());
            for (Object e2 : (Collection)object) {
                o1.a(tabularData, e2, string);
            }
            return;
        }
        if (object instanceof Long) {
            System.out.println(string + "Long: " + object);
            return;
        }
        System.out.println("Not supported: " + object.getClass());
    }

    static /* synthetic */ void b(ObjectName objectName) {
        o1.a(objectName);
    }

    static {
        List<MemoryPoolMXBean> list = ManagementFactory.getMemoryPoolMXBeans();
        dd = new String[list.size()];
        int n2 = 0;
        for (MemoryPoolMXBean memoryPoolMXBean : list) {
            o1.dd[n2++] = memoryPoolMXBean.getName();
        }
    }
}

