/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.kg;
import com.sheldera.practicebot.x.kh;
import com.sheldera.practicebot.x.ki;
import com.sheldera.practicebot.x.kk;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kw;
import com.sheldera.practicebot.x.ky;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class kf
implements ky {
    private kh buK;
    final List<kv> buL = new ArrayList<kv>();
    float buM = -1.0f;
    final List<kv> buN = new ArrayList<kv>();
    NPC npc;
    boolean apl;
    final ac<kv> buO = ac.d(3);
    final ac<kv> buP = ac.d(3);
    static final AStarMachine<kk, ki> buQ;
    private static final /* synthetic */ String buR;
    private static final /* synthetic */ String buS;
    private static final /* synthetic */ String buT;
    private static final /* synthetic */ String buU;
    private static final /* synthetic */ String buV;
    private static final /* synthetic */ String buW;

    public void a(kv kv2) {
        this.buL.add(kv2);
        this.rN();
    }

    public void k(Collection<kv> collection) {
        this.buL.addAll(collection);
        this.rN();
    }

    public void b(kv kv2) {
        this.buN.add(kv2);
        this.rN();
    }

    public void l(Collection<kv> collection) {
        this.buN.addAll(collection);
        this.rN();
    }

    @Override
    public kw a(CommandSender commandSender, CommandContext commandContext) {
        if (!(commandSender instanceof Player)) {
            Messaging.a(commandSender, buR, new Object[0]);
            return null;
        }
        Player player = (Player)commandSender;
        return new kg(this, player, commandSender);
    }

    @Override
    public boolean iH() {
        return this.apl;
    }

    @Override
    public void load(DataKey dataKey) {
        DataKey dataKey2 = dataKey.A(buS) ? dataKey.z1(buS) : dataKey.z1(buT);
        for (DataKey object : dataKey2.ok()) {
            kv kv2 = PersistenceLoader.a(kv.class, object);
            if (kv2 == null) continue;
            this.buL.add(kv2);
        }
        DataKey dataKey3 = dataKey.A(buU) ? dataKey.z1(buU) : dataKey.z1(buV);
        for (DataKey dataKey4 : dataKey3.ok()) {
            kv kv3 = PersistenceLoader.a(kv.class, dataKey4);
            if (kv3 == null) continue;
            this.buN.add(kv3);
        }
        if (dataKey.A(buW)) {
            this.buM = (float)dataKey.getDouble(buW);
        }
        this.rN();
    }

    @Override
    public void onRemove() {
        if (this.buK == null) {
            return;
        }
        this.buK.rT();
        this.npc.mW().b(this.buK);
        this.buK = null;
    }

    @Override
    public void bx(NPC nPC) {
        this.npc = nPC;
        if (this.buK == null) {
            this.buK = new kh(this);
            nPC.mW().a(this.buK);
        }
    }

    void rN() {
        Location location;
        this.buO.clear();
        this.buP.clear();
        for (kv kv2 : this.buN) {
            location = kv2.getLocation();
            this.buO.a(new long[]{location.getBlockX(), location.getBlockY(), location.getBlockZ()}, kv2);
            this.buP.a(new long[]{location.getBlockX(), location.getBlockY(), location.getBlockZ()}, kv2);
        }
        for (kv kv2 : this.buL) {
            location = kv2.getLocation();
            this.buP.a(new long[]{location.getBlockX(), location.getBlockY(), location.getBlockZ()}, kv2);
        }
        if (this.buK != null) {
            this.buK.rT();
        }
    }

    @Override
    public void save(DataKey dataKey) {
        int n2;
        dataKey.B(buS);
        DataKey dataKey2 = dataKey.z1(buT);
        for (n2 = 0; n2 < this.buL.size(); ++n2) {
            PersistenceLoader.a(this.buL.get(n2), dataKey2.S(n2));
        }
        dataKey.B(buU);
        dataKey2 = dataKey.z1(buV);
        for (n2 = 0; n2 < this.buN.size(); ++n2) {
            PersistenceLoader.a(this.buN.get(n2), dataKey2.S(n2));
        }
        if (this.buM != -1.0f) {
            dataKey.setDouble(buW, this.buM);
        }
    }

    @Override
    public void q(boolean bl2) {
        this.apl = bl2;
        if (this.buK != null) {
            this.buK.rT();
        }
    }

    @Override
    public Iterable<kv> rO() {
        return Iterables.concat(this.buL, this.buN);
    }

    static {
        buR = nL.h("SmXJwr1vVpDYrwY5iORoKVQthTZzz5MeGqO/0n7gRiHvZT4WeZqgpTqVzAuQ", -243493470);
        buS = nL.h("BNHS1mYpfBv9sCaKnNFLP01R", -680201710);
        buT = nL.h("p5nR3mAwJ6Sdvg0H", 32367439);
        buU = nL.h("z+crzeQd9rgR6uU2t8Il", 1051256428);
        buV = nL.h("VywN/xGI", -2061947957);
        buW = nL.h("2/FQ+zrOYZ0=", -1872631187);
        buQ = AStarMachine.jP();
    }
}

