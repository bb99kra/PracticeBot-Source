/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.RegisteredListener
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler$NPCEventExtractor;
import com.sheldera.nexusnpc.api.trait.TraitInfo$1;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredListener;

public final class TraitInfo {
    private boolean aHT;
    private String name;
    private TraitTemplateParser aHU;
    private Supplier<? extends Trait> aBk;
    private boolean aHV;
    private final Class<? extends Trait> aHW;
    private static final /* synthetic */ String aHX;
    private static final /* synthetic */ String aHY;

    private TraitInfo(Class<? extends Trait> clazz) {
        this.aHW = clazz;
        this.aHU = TraitTemplateParser.y(clazz);
        TraitName traitName = clazz.getAnnotation(TraitName.class);
        if (traitName != null) {
            this.name = traitName.value().toLowerCase(Locale.ROOT);
        }
        try {
            Constructor<? extends Trait> constructor = clazz.getDeclaredConstructor(new Class[0]);
            constructor.setAccessible(true);
            this.aBk = () -> {
                try {
                    return (Trait)constructor.newInstance(new Object[0]);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            };
        }
        catch (NoSuchMethodException | SecurityException exception) {
            // empty catch block
        }
    }

    public TraitInfo nQ() {
        this.aHT = true;
        return this;
    }

    public void nR() {
        if (this.aBk == null) {
            try {
                this.aHW.getConstructor(new Class[0]);
            }
            catch (NoSuchMethodException noSuchMethodException) {
                throw new IllegalArgumentException(aHX);
            }
        }
    }

    public TraitTemplateParser nS() {
        return this.aHU;
    }

    public Class<? extends Trait> lG() {
        return this.aHW;
    }

    public String nT() {
        return this.name;
    }

    public boolean nU() {
        return this.aHT;
    }

    public TraitInfo nV() {
        this.aHV = true;
        return this;
    }

    public void a(Plugin plugin) {
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        for (Method method : this.aHW.getDeclaredMethods()) {
            TraitEventHandler$NPCEventExtractor traitEventHandler$NPCEventExtractor;
            TraitEventHandler traitEventHandler = method.getAnnotation(TraitEventHandler.class);
            if (traitEventHandler == null) continue;
            try {
                traitEventHandler$NPCEventExtractor = traitEventHandler.nN() != TraitEventHandler$NPCEventExtractor.class ? traitEventHandler.nN().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]) : event -> {
                    if (event instanceof NPCEvent) {
                        return ((NPCEvent)((Object)((Object)event))).getNPC();
                    }
                    if (event instanceof EntityEvent) {
                        return NexusCoreAPI.il().e(((EntityEvent)event).getEntity());
                    }
                    return null;
                };
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return;
            }
            Class<?> clazz = method.getParameterTypes()[0];
            try {
                HandlerList handlerList = null;
                for (Field field : clazz.getDeclaredFields()) {
                    if (field.getType() != HandlerList.class || !Modifier.isStatic(field.getModifiers())) continue;
                    field.setAccessible(true);
                    handlerList = (HandlerList)field.get(null);
                }
                if (handlerList == null) {
                    Messaging.f(aHY + clazz);
                    continue;
                }
                method.setAccessible(true);
                MethodHandle methodHandle = lookup.unreflect(method);
                handlerList.register(new RegisteredListener((Listener)new TraitInfo$1(this), (listener, event) -> {
                    NPC nPC = (NPC)traitEventHandler$NPCEventExtractor.apply(event);
                    if (nPC == null) {
                        return;
                    }
                    Trait trait = nPC.n(this.aHW);
                    if (trait == null) {
                        return;
                    }
                    try {
                        methodHandle.invoke(trait, event);
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                }, traitEventHandler.nO().priority(), plugin, traitEventHandler.nO().ignoreCancelled()));
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public boolean nW() {
        return this.aHV;
    }

    public <T extends Trait> T nX() {
        return (T)this.aBk.get();
    }

    public TraitInfo x0(String string) {
        Objects.requireNonNull(string);
        this.name = string.toLowerCase(Locale.ROOT);
        return this;
    }

    public TraitInfo l(Supplier<? extends Trait> supplier) {
        this.aBk = supplier;
        return this;
    }

    public TraitInfo a(TraitTemplateParser traitTemplateParser) {
        Objects.requireNonNull(traitTemplateParser);
        this.aHU = traitTemplateParser;
        return this;
    }

    public static TraitInfo x(Class<? extends Trait> clazz) {
        Objects.requireNonNull(clazz);
        return new TraitInfo(clazz);
    }

    static {
        aHX = nL.h("R02FbFlLgmXkRi9RWtG5hHHtbMiNwIyFpuf4tgDlkEWm8050rjimr4vGa8qqj1Mg", 827343364);
        aHY = nL.h("KR6vCuv9cPpuDYQWwlMOVS7YvYSyGWcN6sQCE322qUg=", -1649694874);
    }
}

