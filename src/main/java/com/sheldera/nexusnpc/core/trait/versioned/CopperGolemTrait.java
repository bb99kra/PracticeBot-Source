/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.CopperGolem
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.util.Locale;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.CopperGolem;
import org.bukkit.entity.EntityType;

@TraitName(value="coppergolemtrait")
public class CopperGolemTrait
extends Trait {
    @Persist
    private Object weather;
    private static MethodHandle PAPER_SET_WEATHER_STATE;
    private static MethodHandle SPIGOT_SET_WEATHER_STATE;
    private static Class WEATHER_STATE_CLASS;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;

    public CopperGolemTrait() {
        super($e$0);
    }

    private void _setWeatherState(Object object) {
        try {
            if (PAPER_SET_WEATHER_STATE != null) {
                PAPER_SET_WEATHER_STATE.invoke(this.npc.jw(), object);
            } else {
                SPIGOT_SET_WEATHER_STATE.invoke(this.npc.jw(), object);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    @Override
    public void load(DataKey dataKey) {
        if (this.weather != null && this.weather instanceof String) {
            try {
                this.weather = Enum.valueOf(WEATHER_STATE_CLASS, this.weather.toString());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                Messaging.f($e$1, this.npc, $e$2, this.weather.toString());
            }
        }
    }

    @Override
    public void run() {
        if (this.weather != null && this.npc.getCosmeticEntity() instanceof CopperGolem) {
            this._setWeatherState(this.weather);
        }
    }

    public void setWeatherState(Object object) {
        this.weather = object;
    }

    @Command(km={"npc"}, kv="coppergolem (--weatherstate state) (--weatheringtick tick)", kn="", ks={"coppergolem"}, kr=1, kq=1, fO="nexusnpc.npc.coppergolem")
    @Requirements(kQ=true, kP=true, kM={EntityType.COPPER_GOLEM})
    public static void copperGolem(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"weatherstate"}) String string, @Flag(kL={"weatheringtick"}) Long l2) {
        CopperGolemTrait copperGolemTrait = nPC.l(CopperGolemTrait.class);
        String string2 = "";
        if (string != null) {
            try {
                copperGolemTrait.setWeatherState(Enum.valueOf(WEATHER_STATE_CLASS, string.toUpperCase(Locale.ROOT)));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw new CommandException($e$3);
            }
            string2 = string2 + Messaging.c($e$4, string);
        }
        if (l2 != null) {
            ((CopperGolem)nPC.jw()).setNextWeatheringTick(l2.longValue());
            string2 = string2 + Messaging.c($e$5, l2);
        }
        if (!string2.isEmpty()) {
            Messaging.a(commandSender, string2);
        }
    }

    static {
        $e$0 = nL.h("Aktxe6q7CedY1e/vWMkzAw==", 1839706887);
        $e$1 = nL.h("vmwlbX6NRg1cmQ8jmxnNoJ3C+2s84b4FjKMGNXJ6PBzR2g==", 1921968870);
        $e$2 = nL.h("Qp4xYrk=", 151102562);
        $e$3 = nL.h("4lLUrL+VXDOAMkpw7XptIa1RVKzui/gAlXrnhHL4Z79rotca3ExZTL50GlfGLpEWLRszyI0MTw==", -1515524930);
        $e$4 = nL.h("/dWBxfdAMH4b5S2zrXeQWzemtV+NW5JVQPdbKG6K8w8eJNagTPmldPVSrh8CwtQdevkF", 1842145286);
        $e$5 = nL.h("Tzx+qTuyZkIvtmEkBUtyvHlpG60hT5+7q6hqPb5H89KH/aLm70Z6Y2l0OMFmMo5HWk0=", 167437034);
        $e$6 = nL.h("P7LL8VjCUeyb4idA0HgBwAHuZxowPnxZhHXP8eR4/ijPtO+enOKat/jUFN9KF/hr", 888643756);
        $e$7 = nL.h("8VB0fU61DgH/CI9SXsyd", -1182309399);
        $e$8 = nL.h("g6WYKY5KaPOmsGN9ftIfQkNR1cEOUyG8DUZHVdeBZdRjS1ag5WGv1m/4Yss=", -848727706);
        $e$9 = nL.h("S5AbhPUP41l0rk6OQQ3Mq5xN", 441874229);
        try {
            WEATHER_STATE_CLASS = Class.forName($e$6);
            SPIGOT_SET_WEATHER_STATE = lc.a(CopperGolem.class, $e$7, false, WEATHER_STATE_CLASS);
        }
        catch (ClassNotFoundException classNotFoundException) {
            try {
                WEATHER_STATE_CLASS = Class.forName($e$8);
                PAPER_SET_WEATHER_STATE = lc.a(CopperGolem.class, $e$9, true, WEATHER_STATE_CLASS);
            }
            catch (ClassNotFoundException classNotFoundException2) {
                classNotFoundException2.printStackTrace();
            }
        }
    }
}

