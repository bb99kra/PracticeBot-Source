/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.world.WorldLoadEvent
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kR;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.WorldLoadEvent;

@TraitName(value="anchors")
public class Anchors
extends Trait {
    private final List<kR> anchors = new ArrayList<kR>();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public Anchors() {
        super($e$0);
    }

    public boolean addAnchor(String string, Location location) {
        kR kR2 = new kR(string, location);
        if (this.anchors.contains(kR2)) {
            return false;
        }
        this.anchors.add(kR2);
        return true;
    }

    @EventHandler
    private void checkWorld(WorldLoadEvent worldLoadEvent) {
        for (kR kR2 : this.anchors) {
            if (kR2.sA()) continue;
            kR2.oJ();
        }
    }

    public kR getAnchor(String string) {
        for (kR kR2 : this.anchors) {
            if (!kR2.jx().equalsIgnoreCase(string)) continue;
            return kR2;
        }
        return null;
    }

    public List<kR> getAnchors() {
        return this.anchors;
    }

    @Override
    public void load(DataKey dataKey) {
        for (DataKey dataKey2 : dataKey.z1($e$1).ok()) {
            String[] stringArray = dataKey2.getString("").split($e$2);
            try {
                Location location = new Location(Bukkit.getServer().getWorld(stringArray[1]), Double.parseDouble(stringArray[2]), Double.parseDouble(stringArray[3]), Double.parseDouble(stringArray[4]));
                this.anchors.add(new kR(stringArray[0], location));
            }
            catch (NumberFormatException numberFormatException) {
                Messaging.a($e$3, dataKey2.name(), numberFormatException.getMessage());
            }
            catch (NullPointerException nullPointerException) {
                this.anchors.add(new kR(stringArray[0], dataKey2.getString("").split($e$2, 2)[1]));
            }
        }
    }

    public boolean removeAnchor(kR kR2) {
        return this.anchors.remove(kR2);
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.B($e$1);
        dataKey = dataKey.z1($e$1);
        for (int i2 = 0; i2 < this.anchors.size(); ++i2) {
            dataKey.setString(String.valueOf(i2), this.anchors.get(i2).sB());
        }
    }

    static {
        $e$0 = nL.h("Fwplc96Feg==", 2099293037);
        $e$1 = nL.h("1v8dhg==", 26961255);
        $e$2 = nL.h("UA==", -784856149);
        $e$3 = nL.h("voN257tk7LiAZwdc5kfO58aexyA4URUEdSkw/NAUDBZwtsQXPKdiQoFAonZLMQ==", -1195681865);
    }
}

