/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.je;
import com.sheldera.practicebot.x.jh;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.jl;
import com.sheldera.practicebot.x.jm;
import com.sheldera.practicebot.x.jn;
import com.sheldera.practicebot.x.lr;
import com.sheldera.practicebot.x.lu;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

public class ja {
    @Persist(value="")
    String name;
    @Persist(nG=true)
    final List<je> pages = new ArrayList<je>();
    @Persist(nG=true)
    jj storage = new jj();
    @Persist
    private String title;
    @Persist
    private jn type = jn.DEFAULT;
    @Persist
    private String viewPermission;
    private static final /* synthetic */ String bpF;
    private static final /* synthetic */ String bpG;
    private static final /* synthetic */ String bpH;
    private static final /* synthetic */ String bpI;
    private static final /* synthetic */ String bpJ;

    private ja() {
    }

    public ja(String string) {
        this.name = string;
    }

    public boolean c(NPC nPC, CommandSender commandSender) {
        return commandSender.hasPermission(bpF) || commandSender.hasPermission(bpG) || commandSender.hasPermission(bpH + this.jx()) || nPC != null && nPC.l(Owner.class).isOwnedBy(commandSender);
    }

    public boolean ac(Player player) {
        if (this.viewPermission != null && !player.hasPermission(this.viewPermission)) {
            return false;
        }
        return gw.SHOP_GLOBAL_VIEW_PERMISSION.asString().isEmpty() || player.hasPermission(gw.SHOP_GLOBAL_VIEW_PERMISSION.asString());
    }

    public void a(jj jj2, Player player) {
        if (!this.ac(player)) {
            return;
        }
        if (this.pages.size() == 0) {
            Messaging.c((CommandSender)player, bpI);
            return;
        }
        lr.d(this.jx(), player);
        if (this.type == jn.TRADER) {
            NexusCoreAPI.a(new jm(this, jj2, player));
        } else if (!lu.open(this, jj2, player)) {
            InventoryMenu.c(new jl(this, jj2, player)).c((HumanEntity)player);
        }
    }

    public void display(Player player) {
        this.a(this.storage, player);
    }

    public void a(ShopTrait shopTrait, Player player) {
        InventoryMenu.c(new jh(shopTrait, this)).c((HumanEntity)player);
    }

    public String jx() {
        return this.name == null ? "" : this.name;
    }

    public Optional<NPC> qK() {
        if (this.name.contains(bpJ)) {
            try {
                UUID uUID = UUID.fromString(this.name);
                return Optional.ofNullable(NexusCoreAPI.il().o(uUID));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        return Optional.empty();
    }

    public je aD(int n2) {
        while (this.pages.size() <= n2) {
            this.pages.add(new je(n2));
        }
        return this.pages.get(n2);
    }

    public List<je> qL() {
        return this.pages;
    }

    public String qM() {
        return this.viewPermission;
    }

    public jn qN() {
        return this.type == null ? (this.type = jn.DEFAULT) : this.type;
    }

    public String getTitle() {
        return this.title == null ? "" : this.title;
    }

    public void g0(int n2) {
        for (int i2 = 0; i2 < this.pages.size(); ++i2) {
            if (this.pages.get((int)i2).index == n2) {
                this.pages.remove(i2--);
                n2 = -1;
                continue;
            }
            if (n2 != -1) continue;
            --this.pages.get((int)i2).index;
        }
    }

    public void aO(String string) {
        this.viewPermission = string;
        if (this.viewPermission != null && this.viewPermission.isEmpty()) {
            this.viewPermission = null;
        }
    }

    public void a(jn jn2) {
        this.type = jn2;
    }

    public void setTitle(String string) {
        this.title = string;
    }

    static {
        bpF = nL.h("e9J5mxnEFE+TjD9SU14=", 422088082);
        bpG = nL.h("lLEKRrYLyK9JqqEqazdnOBbgL3JnXQ==", 1847253561);
        bpH = nL.h("r6IJxkEbZAMvCeaKP4GeVVrGhxdf0ws=", -943929504);
        bpI = nL.h("ea7bdftDlMzETw==", 751172493);
        bpJ = nL.h("1A==", 1758211434);
    }
}

