/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.core.trait.waypoint;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.kf;
import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.ks;
import com.sheldera.practicebot.x.kx;
import com.sheldera.practicebot.x.lo;
import com.sheldera.practicebot.x.nL;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bukkit.command.CommandSender;

@TraitName(value="waypoints")
public class Waypoints
extends Trait {
    private kx provider = new kl();
    private String providerName = $e$1;
    private static final Map<String, Constructor<? extends kx>> PROVIDERS;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public Waypoints() {
        super($e$0);
    }

    private kx create(String string, Constructor<? extends kx> constructor) {
        if (constructor == null) {
            return null;
        }
        try {
            return constructor.newInstance(new Object[0]);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void describeProviders(CommandSender commandSender) {
        Messaging.b(commandSender, $e$2, new Object[0]);
        for (String string : PROVIDERS.keySet()) {
            Messaging.a(commandSender, $e$3 + lo.ax(string));
        }
    }

    public kx getCurrentProvider() {
        return this.provider;
    }

    public String getCurrentProviderName() {
        return this.providerName;
    }

    public gR getEditor(CommandSender commandSender, CommandContext commandContext) {
        return this.provider.a(commandSender, commandContext);
    }

    @Override
    public void load(DataKey dataKey) {
        this.providerName = dataKey.getString($e$4, $e$1);
        this.provider = this.create(this.providerName, PROVIDERS.get(this.providerName));
        if (this.provider == null) {
            return;
        }
        PersistenceLoader.b(this.provider, dataKey.z1(this.providerName));
        if (this.npc != null) {
            this.provider.bx(this.npc);
        }
    }

    @Override
    public void onSpawn() {
        if (this.provider != null) {
            this.provider.bx(this.getNPC());
        }
    }

    @Override
    public void save(DataKey dataKey) {
        if (this.provider == null) {
            return;
        }
        PersistenceLoader.a(this.provider, dataKey.z1(this.providerName));
        dataKey.setString($e$4, this.providerName);
    }

    public boolean setWaypointProvider(String string) {
        if (string == null || string.isEmpty()) {
            if (this.provider != null) {
                this.provider.onRemove();
            }
            this.provider = null;
            return true;
        }
        string = string.toLowerCase(Locale.ROOT);
        Constructor<? extends kx> constructor = PROVIDERS.get(string);
        if (this.provider != null) {
            this.provider.onRemove();
        }
        this.provider = null;
        this.providerName = null;
        if (constructor == null || (this.provider = this.create(string, constructor)) == null) {
            return false;
        }
        this.providerName = string;
        if (this.npc != null && this.npc.nv()) {
            this.provider.bx(this.npc);
        }
        return true;
    }

    public static void registerWaypointProvider(Class<? extends kx> clazz, String string) {
        try {
            PROVIDERS.put(string, clazz.getConstructor(new Class[0]));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    static {
        $e$0 = nL.h("xA9Dxya6ayUY", 163585508);
        $e$1 = nL.h("6S12b5C8", -2020975332);
        $e$2 = nL.h("C/Jp8x3DQhY31p1InbxSgJaKMJ9NNCTmCwihSKeQIXsiuBGLQRsYXpkJhEgW", 1501358663);
        $e$3 = nL.h("NmJMUTB/", -811831833);
        $e$4 = nL.h("A4n8ThM5bzs=", 2104564428);
        $e$5 = nL.h("17afHSxK", 1725194653);
        $e$6 = nL.h("hWuexcJA", 1494771661);
        PROVIDERS = new HashMap<String, Constructor<? extends kx>>();
        Waypoints.registerWaypointProvider(kl.class, $e$1);
        Waypoints.registerWaypointProvider(ks.class, $e$5);
        Waypoints.registerWaypointProvider(kf.class, $e$6);
    }
}

