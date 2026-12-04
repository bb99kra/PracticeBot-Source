/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.plugin.RegisteredServiceProvider
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.NexusNpcAPI;
import com.sheldera.practicebot.x.nL;
import java.util.Optional;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

public final class NexusAPI {
    private static final /* synthetic */ String aog;

    private NexusAPI() {
    }

    public static NexusNpcAPI hX() {
        return NexusAPI.hY().orElseThrow(() -> new IllegalStateException(aog));
    }

    public static Optional<NexusNpcAPI> hY() {
        RegisteredServiceProvider registeredServiceProvider = Bukkit.getServicesManager().getRegistration(NexusNpcAPI.class);
        return registeredServiceProvider == null ? Optional.empty() : Optional.ofNullable((NexusNpcAPI)registeredServiceProvider.getProvider());
    }

    static {
        aog = nL.h("I15GeC+FH5f3pWqtTJc5xcPvU/Tpo//9eguHmWbeRFtwgPAphrVDkbh/BtPaNLA=", -1567593492);
    }
}

