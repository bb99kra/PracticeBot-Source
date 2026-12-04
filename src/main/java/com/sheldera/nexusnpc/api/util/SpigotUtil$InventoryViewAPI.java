/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryView
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;

public class SpigotUtil$InventoryViewAPI {
    private final InventoryView aMX;
    private static final MethodHandle aMY;
    private static final MethodHandle aMZ;
    private static final MethodHandle aNa;
    private static final MethodHandle aNb;
    private static final MethodHandle aNc;
    private static final /* synthetic */ String aNd;
    private static final /* synthetic */ String aNe;
    private static final /* synthetic */ String aNf;
    private static final /* synthetic */ String aNg;
    private static final /* synthetic */ String aNh;

    public SpigotUtil$InventoryViewAPI(InventoryView inventoryView) {
        this.aMX = inventoryView;
    }

    public void close() {
        try {
            aMY.invoke(this.aMX);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public boolean equals(Object object) {
        if (this == object || object == null) {
            return true;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI = (SpigotUtil$InventoryViewAPI)object;
        if (this.aMX == null) {
            if (spigotUtil$InventoryViewAPI.aMX != null) {
                return false;
            }
        } else {
            try {
                if (!aMZ.invoke(this.aMX, spigotUtil$InventoryViewAPI.aMX)) {
                    return false;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return false;
            }
        }
        return true;
    }

    public Player le() {
        try {
            return aNa.invoke(this.aMX);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public Inventory oH() {
        try {
            return aNc.invoke(this.aMX);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public InventoryView oI() {
        return this.aMX;
    }

    public int hashCode() {
        try {
            return 31 + (this.aMX == null ? 0 : aNb.invoke(this.aMX));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return 31;
        }
    }

    private static MethodHandle a(Class<?> clazz, String string, Class<?> ... classArray) {
        try {
            Method method = null;
            try {
                method = clazz.getMethod(string, classArray);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return MethodHandles.publicLookup().unreflect(method);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        aNd = nL.h("+Qbh/3k=", -582148517);
        aNe = nL.h("p3SiK0n4", 578672057);
        aNf = nL.h("qHI/z1k1IpZn", -1338995084);
        aNg = nL.h("sP8cVmcLvYo=", 1176847002);
        aNh = nL.h("p+Yow2Rgi2/aMVvKG1GB", 1612670744);
        aMY = SpigotUtil$InventoryViewAPI.a(InventoryView.class, aNd, new Class[0]);
        aMZ = SpigotUtil$InventoryViewAPI.a(Object.class, aNe, Object.class);
        aNa = SpigotUtil$InventoryViewAPI.a(InventoryView.class, aNf, new Class[0]);
        aNb = SpigotUtil$InventoryViewAPI.a(Object.class, aNg, new Class[0]);
        aNc = SpigotUtil$InventoryViewAPI.a(InventoryView.class, aNh, new Class[0]);
    }
}

