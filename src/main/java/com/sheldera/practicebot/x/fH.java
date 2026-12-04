/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.server.PluginEnableEvent
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fw;
import com.sheldera.practicebot.x.nL;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

final class fH
implements Listener {
    private static final String amx = nL.h("hLxWv8YOWxyONzQQgtVcmSkkiQih", 1739482255);
    private static final String amy = nL.h("2KnpJWDcS9bn6sDF/rrDaZYPMdxj", 677935371);
    private static final List<String> amz;
    private final Map<UUID, String> amA = new ConcurrentHashMap<UUID, String>();
    private final Map<UUID, Object> amB = new ConcurrentHashMap<UUID, Object>();
    private final fw amC;
    private volatile YamlConfiguration adK;
    private static final /* synthetic */ String amD;
    private static final /* synthetic */ String amE;
    private static final /* synthetic */ String amF;
    private static final /* synthetic */ String amG;
    private static final /* synthetic */ String amH;
    private static final /* synthetic */ String amI;
    private static final /* synthetic */ String amJ;
    private static final /* synthetic */ String amK;
    private static final /* synthetic */ String amL;
    private static final /* synthetic */ String amM;
    private static final /* synthetic */ String amN;
    private static final /* synthetic */ String amO;
    private static final /* synthetic */ String amP;
    private static final /* synthetic */ String amQ;
    private static final /* synthetic */ String amR;
    private static final /* synthetic */ String amS;
    private static final /* synthetic */ String amT;
    private static final /* synthetic */ String amU;
    private static final /* synthetic */ String amV;
    private static final /* synthetic */ String amW;
    private static final /* synthetic */ String amX;
    private static final /* synthetic */ String amY;
    private static final /* synthetic */ String amZ;
    private static final /* synthetic */ String ana;
    private static final /* synthetic */ String anb;
    private static final /* synthetic */ String anc;
    private static final /* synthetic */ String and;
    private static final /* synthetic */ String ane;
    private static final /* synthetic */ String anf;
    private static final /* synthetic */ String ang;
    private static final /* synthetic */ String anh;
    private static final /* synthetic */ String ani;
    private static final /* synthetic */ String anj;
    private static final /* synthetic */ String ank;
    private static final /* synthetic */ String anl;
    private static final /* synthetic */ String anm;
    private static final /* synthetic */ String ann;
    private static final /* synthetic */ String ano;

    fH(fw fw2, YamlConfiguration yamlConfiguration) {
        this.amC = fw2;
        this.adK = yamlConfiguration;
    }

    void a(NPC nPC, Equipment$EquipmentSlot equipment$EquipmentSlot) {
        nPC.mU().n0(this.d(equipment$EquipmentSlot));
        nPC.l(Equipment.class).set(equipment$EquipmentSlot, new ItemStack(Material.AIR));
    }

    void n(NPC nPC) {
        Entity entity = nPC.jw();
        String string = this.o(nPC);
        if (entity != null && !string.isEmpty()) {
            this.a(entity, string);
        }
        nPC.mU().n0(amD);
    }

    void fQ() {
        this.amA.clear();
        this.amB.clear();
    }

    List<String> hE() {
        return amz;
    }

    boolean bg(String string) {
        String string2 = this.normalize(string);
        if (!this.adK.getBoolean(amE + string2, true)) {
            return false;
        }
        String string3 = this.bh(string2);
        return string3 != null && Bukkit.getPluginManager().isPluginEnabled(string3);
    }

    void b(YamlConfiguration yamlConfiguration) {
        this.adK = yamlConfiguration;
    }

    String b(NPC nPC, Equipment$EquipmentSlot equipment$EquipmentSlot) {
        return nPC.mU().b(this.d(equipment$EquipmentSlot), "");
    }

    String o(NPC nPC) {
        return nPC.mU().b(amD, "");
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onDespawn(NPCDespawnEvent nPCDespawnEvent) {
        Entity entity = nPCDespawnEvent.getNPC().jw();
        if (entity != null) {
            String string = this.amA.get(entity.getUniqueId());
            if (string == null || string.isEmpty()) {
                string = this.o(nPCDespawnEvent.getNPC());
            }
            if (!string.isEmpty()) {
                this.a(entity, string);
            }
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onSpawn(NPCSpawnEvent nPCSpawnEvent) {
        NPC nPC = nPCSpawnEvent.getNPC();
        Entity entity = nPC.jw();
        if (entity == null) {
            return;
        }
        NexusCoreAPI.in().a(entity, () -> {
            if (nPC.nv() && nPC.jw() == entity) {
                this.p(nPC);
            }
        }, 1L);
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onVisualProviderEnable(PluginEnableEvent pluginEnableEvent) {
        String string = this.normalize(pluginEnableEvent.getPlugin().getName());
        if (!amz.contains(string) && !string.equals(amF)) {
            return;
        }
        for (NPCRegistry nPCRegistry : NexusCoreAPI.ik()) {
            for (NPC nPC : nPCRegistry) {
                Entity entity = nPC.jw();
                if (!nPC.nv() || entity == null) continue;
                NexusCoreAPI.in().a(entity, () -> {
                    if (nPC.nv() && nPC.jw() == entity) {
                        this.p(nPC);
                    }
                }, 1L);
            }
        }
    }

    ItemStack i(String string, String string2) {
        String string3 = this.normalize(string);
        if (string2 == null || string2.trim().isEmpty() || !this.bg(string3)) {
            return null;
        }
        try {
            if (string3.equals(amG)) {
                Object object = this.a(this.j(amH, amI), amJ, string2.trim());
                return this.s(this.a(object, amK));
            }
            if (string3.equals(amL)) {
                Object object = this.a(this.j(amM, amN), amO, string2.trim());
                return this.s(this.a(object, amP, amQ));
            }
            if (string3.equals(amR)) {
                Object object = this.a(this.j(amS, amT), amU, string2.trim());
                return this.s(this.a(object, amP, amQ));
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            this.amC.getLogger().log(Level.WARNING, amV + string3 + amW + string2 + amX + throwable.getMessage());
        }
        return null;
    }

    boolean a(NPC nPC, Equipment$EquipmentSlot equipment$EquipmentSlot, String string, String string2) {
        String string3 = this.normalize(string);
        ItemStack itemStack = this.i(string3, string2);
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return false;
        }
        nPC.mU().f(this.d(equipment$EquipmentSlot), string3 + amY + string2.trim());
        nPC.l(Equipment.class).set(equipment$EquipmentSlot, itemStack);
        return true;
    }

    boolean f(NPC nPC, String string) {
        if (string == null || string.trim().isEmpty() || !this.bg(amF)) {
            return false;
        }
        String string2 = string.trim();
        if (nPC.nv() && !this.g(nPC, string2)) {
            return false;
        }
        nPC.mU().f(amD, string2);
        return true;
    }

    private boolean g(NPC nPC, String string) {
        Entity entity = nPC.jw();
        if (entity == null) {
            return false;
        }
        String string2 = this.amA.get(entity.getUniqueId());
        if (string.equals(string2)) {
            return true;
        }
        try {
            Object object;
            Class<?> clazz = this.j(amZ, ana);
            Object object2 = this.a(clazz, anb, string);
            if (object2 == null) {
                return false;
            }
            try {
                object = this.t(this.a(clazz, anc, entity));
            }
            catch (NoSuchMethodException noSuchMethodException) {
                object = this.t(this.a(clazz, and, entity));
            }
            if (object == null) {
                return false;
            }
            this.a(object, ane, object2, Boolean.TRUE);
            String string3 = this.amA.get(entity.getUniqueId());
            if (string3 != null && !string3.equals(string)) {
                this.b(object, string3);
            }
            this.amB.put(entity.getUniqueId(), object);
            this.amA.put(entity.getUniqueId(), string);
            return true;
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            this.amC.getLogger().log(Level.WARNING, anf + string + ang + fI.s(nPC) + anh + throwable.getMessage());
            return false;
        }
    }

    private ItemStack s(Object object) {
        return object instanceof ItemStack ? ((ItemStack)object).clone() : null;
    }

    private Object a(Object object, String string) {
        if (object == null) {
            return null;
        }
        return object.getClass().getMethod(string, new Class[0]).invoke(object, new Object[0]);
    }

    private Object a(Object object, String string, Object ... objectArray) {
        if (object == null) {
            return null;
        }
        Method method = this.a(object.getClass(), string, false, objectArray);
        return method.invoke(object, objectArray);
    }

    private Object a(Object object, String ... stringArray) {
        ReflectiveOperationException reflectiveOperationException = null;
        for (String string : stringArray) {
            try {
                return this.a(object, string);
            }
            catch (ReflectiveOperationException reflectiveOperationException2) {
                reflectiveOperationException = reflectiveOperationException2;
            }
        }
        throw reflectiveOperationException == null ? new NoSuchMethodException() : reflectiveOperationException;
    }

    private Object a(Class<?> clazz, String string, String string2) {
        return clazz.getMethod(string, String.class).invoke(null, string2);
    }

    private Object a(Class<?> clazz, String string, Object ... objectArray) {
        return this.a(clazz, string, true, objectArray).invoke(null, objectArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(Entity entity, String string) {
        UUID uUID = entity.getUniqueId();
        Object object = this.amB.remove(uUID);
        try {
            if (object == null && this.bg(amF)) {
                Class<?> clazz = this.j(amZ, ana);
                object = this.t(this.a(clazz, ani, uUID));
            }
            if (object != null) {
                this.b(object, string);
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            this.amC.getLogger().log(Level.WARNING, anj + string + amX + throwable.getMessage());
        }
        finally {
            this.amA.remove(uUID);
        }
    }

    private void b(Object object, String string) {
        Object object2 = this.t(this.a(object, ank, new Object[]{string}));
        if (object2 != null) {
            try {
                this.a(object2, anl);
            }
            catch (NoSuchMethodException noSuchMethodException) {
                // empty catch block
            }
        }
    }

    private Object t(Object object) {
        return object instanceof Optional ? ((Optional)object).orElse(null) : object;
    }

    private Method a(Class<?> clazz, String string, boolean bl2, Object ... objectArray) {
        for (Method method : clazz.getMethods()) {
            if (!method.getName().equals(string) || method.getParameterCount() != objectArray.length || bl2 != Modifier.isStatic(method.getModifiers())) continue;
            Class<?>[] classArray = method.getParameterTypes();
            boolean bl3 = true;
            for (int i2 = 0; i2 < classArray.length; ++i2) {
                Object object = objectArray[i2];
                Class<?> clazz2 = this.b(classArray[i2]);
                if (object == null || clazz2.isAssignableFrom(object.getClass())) continue;
                bl3 = false;
                break;
            }
            if (!bl3) continue;
            return method;
        }
        throw new NoSuchMethodException(clazz.getName() + anm + string);
    }

    private String d(Equipment$EquipmentSlot equipment$EquipmentSlot) {
        return ann + equipment$EquipmentSlot.name().toLowerCase(Locale.ROOT);
    }

    private String normalize(String string) {
        return string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
    }

    private Class<?> j(String string, String string2) {
        Plugin plugin = Bukkit.getPluginManager().getPlugin(string);
        if (plugin == null || !plugin.isEnabled()) {
            throw new ClassNotFoundException(string + ano);
        }
        return Class.forName(string2, true, plugin.getClass().getClassLoader());
    }

    private String bh(String string) {
        String string2 = this.normalize(string);
        if (string2.equals(amG)) {
            return amH;
        }
        if (string2.equals(amL)) {
            return amM;
        }
        if (string2.equals(amR)) {
            return amS;
        }
        if (string2.equals(amF)) {
            return amZ;
        }
        return null;
    }

    private void p(NPC nPC) {
        if (!nPC.nv()) {
            return;
        }
        for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
            ItemStack itemStack;
            String string = this.b(nPC, equipment$EquipmentSlot);
            int n2 = string.indexOf(58);
            if (n2 <= 0 || n2 + 1 >= string.length() || (itemStack = this.i(string.substring(0, n2), string.substring(n2 + 1))) == null) continue;
            nPC.l(Equipment.class).set(equipment$EquipmentSlot, itemStack);
        }
        String string = this.o(nPC);
        if (!string.isEmpty()) {
            this.g(nPC, string);
        }
    }

    private Class<?> b(Class<?> clazz) {
        if (!clazz.isPrimitive()) {
            return clazz;
        }
        if (clazz == Boolean.TYPE) {
            return Boolean.class;
        }
        if (clazz == Integer.TYPE) {
            return Integer.class;
        }
        if (clazz == Long.TYPE) {
            return Long.class;
        }
        if (clazz == Double.TYPE) {
            return Double.class;
        }
        if (clazz == Float.TYPE) {
            return Float.class;
        }
        if (clazz == Short.TYPE) {
            return Short.class;
        }
        if (clazz == Byte.TYPE) {
            return Byte.class;
        }
        if (clazz == Character.TYPE) {
            return Character.class;
        }
        return clazz;
    }

    static {
        amD = nL.h("Ta63587ywD4HKfBvlQ9U61TkcuUT", 1884540130);
        amE = nL.h("Ry8Ect5DIIvrKS4TYKBBwdciGHHjsm7oftlt730=", 1937996084);
        amF = nL.h("qybTd0J0GSaEOFk=", -2060986772);
        amG = nL.h("VdzX3BzMoM4F2A==", 814893116);
        amH = nL.h("zQVJJ/c+aBaoDA==", 1841894912);
        amI = nL.h("0Onbu+rU6Hfo+dDeHT26PWdNUZn5IsSwTdXLWnt6anI38N4=", 812620300);
        amJ = nL.h("QuzUkuu52R06T+0=", 1389433917);
        amK = nL.h("5dl92yHbXY21kgZY", 1605413147);
        amL = nL.h("8o/f/rjG", 2110495002);
        amM = nL.h("ubrdSW2C", -943940420);
        amN = nL.h("+oypoLKyYQcLqFyBEQdcaV5lVlJxZxcK73ZJbhVdVXEQ", 121609573);
        amO = nL.h("VL7hzN9nyw5O+IQ=", 1372751584);
        amP = nL.h("7DDdkAg=", -227885444);
        amQ = nL.h("kFlT09Odm3tN", 1776795204);
        amR = nL.h("sZHzfg==", -1552142916);
        amS = nL.h("uGoSuw==", 224291608);
        amT = nL.h("Hv1KvVeKbhjj9Ek8BSMG2stmxq1uzeiK+MojkYg=", -1248837300);
        amU = nL.h("0YPZKhpRl5H8Gg==", 1754693989);
        amV = nL.h("g2gOeYZMKFYY3EOVTIMti+LV", -1727913439);
        amW = nL.h("TJcLmqgNUw==", -1207653639);
        amX = nL.h("2o/Q", -1116834605);
        amY = nL.h("8g==", -1631908965);
        amZ = nL.h("KQtOfLzWdpvFc9A=", -1936167473);
        ana = nL.h("qrTBsN5sKeXA3lDpSxIMjTxwHaveRhswRsy3eOOiYE7gvoWKq9FuRA==", -1531561518);
        anb = nL.h("9lEzre2+ytoBYKzf0yGOk8U=", -637850976);
        anc = nL.h("zrHUEw7zYxw58sJjCzl+HnTsSgI3fKC8", 1732652858);
        and = nL.h("paCEheMzlp/nWJpd0Y7XIolBgQ==", 1837039933);
        ane = nL.h("ik7H5tZkoFI=", 1282580049);
        anf = nL.h("+iTkmJvmPYwsPw0wvy1TAsGv1JegsAsVTUQ/4cT3hskqVD4=", 836666608);
        ang = nL.h("eRSsT5M=", 668190613);
        anh = nL.h("8io=", -132643618);
        ani = nL.h("tjDs/6+XFYDQfofeCTrELg==", -629748888);
        anj = nL.h("FEdby43vLC1nLWRHJPnaBXVPQAp7EsuuFmIFyybuiUeSiii2", -81115301);
        ank = nL.h("gB4aylq9kxdOSNs=", -734997259);
        anl = nL.h("U/Z+gChaCA==", 594080505);
        anm = nL.h("hg==", -1494159611);
        ann = nL.h("SpRabRedvaxPYEl0DocrF7x3abrJ", 362836477);
        ano = nL.h("OP2mfBfTSOHbg+NJ5XXl", -1386222251);
        amz = Collections.unmodifiableList(Arrays.asList(amG, amL, amR));
    }
}

