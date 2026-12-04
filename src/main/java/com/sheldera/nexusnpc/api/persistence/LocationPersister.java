/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.LocationPersister$LazilyLoadedLocation;
import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

public class LocationPersister
implements Persister<Location> {
    private static final /* synthetic */ String aGT;
    private static final /* synthetic */ String aGU;
    private static final /* synthetic */ String aGV;
    private static final /* synthetic */ String aGW;
    private static final /* synthetic */ String aGX;
    private static final /* synthetic */ String aGY;
    private static final /* synthetic */ String aGZ;

    public Location k(DataKey dataKey) {
        if (!dataKey.A(aGT) && !dataKey.A(aGU)) {
            return null;
        }
        World world = null;
        UUID uUID = null;
        String string = null;
        if (dataKey.A(aGU)) {
            uUID = UUID.fromString(dataKey.getString(aGU));
            world = Bukkit.getWorld((UUID)uUID);
        }
        if (world == null && dataKey.A(aGT)) {
            world = Bukkit.getWorld((String)dataKey.getString(aGT));
            string = dataKey.getString(aGT);
        }
        double d2 = dataKey.getDouble(aGV);
        double d3 = dataKey.getDouble(aGW);
        double d4 = dataKey.getDouble(aGX);
        float f2 = this.p(dataKey.getDouble(aGY));
        float f3 = this.p(dataKey.getDouble(aGZ));
        return world == null ? new LocationPersister$LazilyLoadedLocation(uUID, string, d2, d3, d4, f2, f3) : new Location(world, d2, d3, d4, f2, f3);
    }

    private float p(double d2) {
        if (Double.isNaN(d2)) {
            return 0.0f;
        }
        return (float)(!Double.isFinite(d2) ? 0.0 : d2);
    }

    private double f(double d2) {
        if (Double.isInfinite(d2) || Double.isNaN(d2)) {
            return 0.0;
        }
        return new BigDecimal(d2).setScale(4, RoundingMode.HALF_DOWN).doubleValue();
    }

    @Override
    public void a(Location location, DataKey dataKey) {
        if (location.getWorld() != null) {
            dataKey.setString(aGU, location.getWorld().getUID().toString());
            dataKey.setString(aGT, location.getWorld().getName());
        }
        dataKey.setDouble(aGV, this.f(location.getX()));
        dataKey.setDouble(aGW, this.f(location.getY()));
        dataKey.setDouble(aGX, this.f(location.getZ()));
        dataKey.setDouble(aGY, this.f(location.getYaw()));
        dataKey.setDouble(aGZ, this.f(location.getPitch()));
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.k(dataKey);
    }

    static {
        aGT = nL.h("tSkAjOw=", -228234705);
        aGU = nL.h("Xel5ulDYrw==", 1192903525);
        aGV = nL.h("5g==", -1845416514);
        aGW = nL.h("Fg==", -1149810400);
        aGX = nL.h("Ag==", -597197367);
        aGY = nL.h("WaVK", -1595340090);
        aGZ = nL.h("iWaojz4=", 363448049);
    }
}

