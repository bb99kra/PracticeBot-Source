/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.plugin.RegisteredServiceProvider
 */
package com.sheldera.practicebot.api;

import com.sheldera.practicebot.api.PracticeBotApi;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

public final class PracticeBotApiProvider {
    private PracticeBotApiProvider() {
    }

    public static PracticeBotApi get() {
        RegisteredServiceProvider registeredServiceProvider = Bukkit.getServicesManager().getRegistration(PracticeBotApi.class);
        if (registeredServiceProvider == null || registeredServiceProvider.getProvider() == null) {
            throw new IllegalStateException("PracticeBot API service is not available.");
        }
        return (PracticeBotApi)registeredServiceProvider.getProvider();
    }

    public static PracticeBotApi resolve() {
        return PracticeBotApiProvider.get();
    }
}

