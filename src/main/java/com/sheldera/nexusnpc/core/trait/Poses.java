/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Paginator;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.practicebot.x.lm;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

@TraitName(value="poses")
public class Poses
extends Trait {
    @Persist
    private String defaultPose;
    private final Map<String, lm> poses = new HashMap<String, lm>();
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
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;

    public Poses() {
        super($e$0);
    }

    public boolean addPose(String string, Location location) {
        return this.addPose(string, location, false);
    }

    public boolean addPose(String string, Location location, boolean bl2) {
        string = string.toLowerCase();
        lm lm2 = new lm(string, location.getPitch(), location.getYaw());
        if (this.poses.containsKey(string)) {
            return false;
        }
        this.poses.put(string, lm2);
        if (bl2) {
            this.defaultPose = string;
        }
        return true;
    }

    private void assumePose(float f2, float f3) {
        if (!this.npc.nv()) {
            this.npc.a(this.npc.nr(), SpawnReason.COMMAND);
        }
        this.npc.l(RotationTrait.class).getPhysicalSession().a(f2, f3);
    }

    public void assumePose(Location location) {
        this.assumePose(location.getYaw(), location.getPitch());
    }

    public void assumePose(String string) {
        if (string == null) {
            return;
        }
        lm lm2 = this.poses.get(string.toLowerCase());
        this.assumePose(lm2.sV(), lm2.qA());
    }

    public void describe(CommandSender commandSender, int n2) {
        Paginator paginator = new Paginator().S($e$1).ae(commandSender instanceof ConsoleCommandSender);
        paginator.addLine($e$2);
        int n3 = 0;
        for (lm lm2 : this.poses.values()) {
            String string = $e$3 + n3 + $e$4 + lm2.jx() + $e$5 + lm2.qA() + $e$6 + lm2.sV();
            paginator.addLine(string);
            ++n3;
        }
        if (!paginator.sendPage(commandSender, n2)) {
            throw new CommandException($e$7, n2);
        }
    }

    public lm getPose(String string) {
        return string == null ? null : this.poses.get(string.toLowerCase());
    }

    public boolean hasPose(String string) {
        if (string == null) {
            return false;
        }
        return this.poses.containsKey(string.toLowerCase());
    }

    @Override
    public void load(DataKey dataKey) {
        this.poses.clear();
        for (DataKey dataKey2 : dataKey.z1($e$8).ok()) {
            try {
                String[] stringArray = dataKey2.getString("").split($e$9);
                this.poses.put(stringArray[0].toLowerCase(), new lm(stringArray[0], Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2])));
            }
            catch (NumberFormatException numberFormatException) {
                Messaging.a($e$a, dataKey2.name(), numberFormatException.getMessage());
            }
        }
    }

    public boolean removePose(String string) {
        return string == null ? false : this.poses.remove(string.toLowerCase()) != null;
    }

    @Override
    public void run() {
        LookClose lookClose;
        if (!this.hasPose(this.defaultPose) || this.npc.jn().isNavigating()) {
            return;
        }
        if (this.npc.o(LookClose.class) && (lookClose = this.npc.l(LookClose.class)).isEnabled() && lookClose.canSeeTarget()) {
            return;
        }
        this.assumePose(this.defaultPose);
    }

    @Override
    public void save(DataKey dataKey) {
        dataKey.B($e$8);
        int n2 = 0;
        for (lm lm2 : this.poses.values()) {
            dataKey.setString($e$b + n2, lm2.sB());
            ++n2;
        }
    }

    public void setDefaultPose(String string) {
        this.defaultPose = string;
    }

    static {
        $e$0 = nL.h("ZGjJ108=", 1208411042);
        $e$1 = nL.h("0IhXXg==", -1014350048);
        $e$2 = nL.h("LGtZmospaJPN3ptdHVST0q9mereOuoj0n+IiwRUvvYkZGIKhD6aC", -969810615);
        $e$3 = nL.h("GC3GjZWrXg==", 2083923765);
        $e$4 = nL.h("pcBO2aWAir0hOw==", -2127202914);
        $e$5 = nL.h("TNSJIFE5lQ==", -1427827470);
        $e$6 = nL.h("bg==", 1390699077);
        $e$7 = nL.h("gyI+4Xlw5TL8pEgTdnNcIKf4GM+UrjFSq10Rl+3g", 1235474392);
        $e$8 = nL.h("DAJiwg==", -214569813);
        $e$9 = nL.h("eA==", 1494322555);
        $e$a = nL.h("Nur3WXoqo4Obk0aTleqiIr9vIynseqGfD0gMo57+N8oJv8CR45+HBJ+JhPY=", 1574929179);
        $e$b = nL.h("78RBvsw=", 1148255607);
    }
}

