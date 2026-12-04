/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.NexusEquipmentSlot;
import com.sheldera.nexusnpc.api.NexusInteractionStats;
import com.sheldera.nexusnpc.api.NexusNpcAPI;
import com.sheldera.nexusnpc.api.NexusNpcCreateRequest;
import com.sheldera.nexusnpc.api.NexusNpcDescriptor;
import com.sheldera.nexusnpc.api.NexusTrigger;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eG;
import com.sheldera.practicebot.x.eH;
import com.sheldera.practicebot.x.eI;
import com.sheldera.practicebot.x.fA;
import com.sheldera.practicebot.x.fH;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.fK;
import com.sheldera.practicebot.x.fd;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

final class fC
implements NexusNpcAPI {
    private final eD alc;
    private final eH ald;
    private final fd ale;
    private final fI alf;
    private final fA alg;
    private final fH alh;
    private static final /* synthetic */ String ali;
    private static final /* synthetic */ String alj;
    private static final /* synthetic */ String alk;
    private static final /* synthetic */ String all;
    private static final /* synthetic */ String alm;
    private static final /* synthetic */ String aln;
    private static final /* synthetic */ String alo;
    private static final /* synthetic */ String alp;
    private static final /* synthetic */ String alq;
    private static final /* synthetic */ String alr;
    private static final /* synthetic */ String als;
    private static final /* synthetic */ String alt;
    private static final /* synthetic */ String alu;
    private static final /* synthetic */ String alv;
    private static final /* synthetic */ String alw;

    fC(fI fI2, eD eD2, fA fA2, eH eH2, fH fH2, fd fd2) {
        this.alf = fI2;
        this.alc = eD2;
        this.alg = fA2;
        this.ald = eH2;
        this.alh = fH2;
        this.ale = fd2;
    }

    @Override
    public CompletableFuture<NPC> a(NexusNpcCreateRequest nexusNpcCreateRequest) {
        CompletableFuture<NPC> completableFuture = new CompletableFuture<NPC>();
        if (nexusNpcCreateRequest == null) {
            completableFuture.completeExceptionally(new IllegalArgumentException(ali));
            return completableFuture;
        }
        String string = nexusNpcCreateRequest.iC();
        if (string == null || !string.matches(alj)) {
            completableFuture.completeExceptionally(new IllegalArgumentException(alk));
            return completableFuture;
        }
        Location location = nexusNpcCreateRequest.getLocation();
        if (nexusNpcCreateRequest.shouldSpawn() && (location == null || location.getWorld() == null)) {
            completableFuture.completeExceptionally(new IllegalArgumentException(all));
            return completableFuture;
        }
        NexusCoreAPI.in().i(() -> {
            NPC nPC;
            if (!this.alf.a(string, (NPC)null)) {
                completableFuture.completeExceptionally(new IllegalArgumentException(alu + string));
                return;
            }
            try {
                nPC = NexusCoreAPI.il().a(nexusNpcCreateRequest.iB(), nexusNpcCreateRequest.iA());
                if (!this.alf.h(nPC, string)) {
                    nPC.j((CommandSender)Bukkit.getConsoleSender());
                    completableFuture.completeExceptionally(new IllegalStateException(alv));
                    return;
                }
                nPC.l(Spawned.class).setSpawned(nexusNpcCreateRequest.shouldSpawn());
                if (location != null) {
                    nPC.l(CurrentLocation.class).setLocation(location);
                }
                this.alf.q(nPC);
            }
            catch (RuntimeException runtimeException) {
                completableFuture.completeExceptionally(runtimeException);
                return;
            }
            if (!nexusNpcCreateRequest.shouldSpawn()) {
                completableFuture.complete(nPC);
                return;
            }
            NexusCoreAPI.in().b(location, () -> {
                try {
                    if (!nPC.a(location, SpawnReason.PLUGIN)) {
                        nPC.j((CommandSender)Bukkit.getConsoleSender());
                        completableFuture.completeExceptionally(new IllegalStateException(alw));
                    } else {
                        completableFuture.complete(nPC);
                    }
                }
                catch (RuntimeException runtimeException) {
                    nPC.j((CommandSender)Bukkit.getConsoleSender());
                    completableFuture.completeExceptionally(runtimeException);
                }
            });
        });
        return completableFuture;
    }

    @Override
    public CompletableFuture<Boolean> f(UUID uUID) {
        NPC nPC = this.alf.h(uUID);
        if (nPC == null) {
            return CompletableFuture.completedFuture(Boolean.FALSE);
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        this.c(nPC, () -> {
            try {
                nPC.j((CommandSender)Bukkit.getConsoleSender());
                completableFuture.complete(Boolean.TRUE);
            }
            catch (RuntimeException runtimeException) {
                completableFuture.completeExceptionally(runtimeException);
            }
        });
        return completableFuture;
    }

    @Override
    public CompletableFuture<Void> a(NPC nPC, Player player, NexusTrigger nexusTrigger) {
        CompletableFuture<Void> completableFuture = new CompletableFuture<Void>();
        if (nPC == null || player == null || nexusTrigger == null) {
            completableFuture.completeExceptionally(new IllegalArgumentException(alm));
            return completableFuture;
        }
        NexusCoreAPI.in().b((Entity)player, () -> {
            try {
                this.alc.a(nPC, player, eG.valueOf(nexusTrigger.name()));
                completableFuture.complete(null);
            }
            catch (RuntimeException runtimeException) {
                completableFuture.completeExceptionally(runtimeException);
            }
        });
        return completableFuture;
    }

    @Override
    public Optional<NPC> bf(String string) {
        return Optional.ofNullable(this.alf.bj(string));
    }

    @Override
    public Optional<NPC> g(UUID uUID) {
        return Optional.ofNullable(this.alf.h(uUID));
    }

    @Override
    public NexusInteractionStats l(NPC nPC) {
        if (nPC == null) {
            throw new IllegalArgumentException(aln);
        }
        eI eI2 = this.ald.c(nPC);
        return new NexusInteractionStats(nPC.iE(), eI2.gh(), eI2.gc(), eI2.ge(), eI2.ga(), eI2.gf(), eI2.gg());
    }

    @Override
    public String getApiVersion() {
        return alo;
    }

    @Override
    public String c(UUID uUID, NPC nPC, String string, String string2) {
        this.b(uUID, nPC, string);
        return this.alg.a(uUID, nPC, string, string2);
    }

    @Override
    public String m(NPC nPC) {
        if (nPC == null) {
            throw new IllegalArgumentException(aln);
        }
        return this.alf.r(nPC);
    }

    @Override
    public List<NexusNpcDescriptor> hy() {
        ArrayList<NexusNpcDescriptor> arrayList = new ArrayList<NexusNpcDescriptor>();
        for (fK fK2 : this.alf.hH()) {
            arrayList.add(new NexusNpcDescriptor(fK2.hQ(), fK2.hO(), fK2.displayName(), fK2.hP()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override
    public void g(Player player, NPC nPC) {
        if (player == null || nPC == null) {
            throw new IllegalArgumentException(alp);
        }
        this.ale.b((CommandSender)player, nPC);
    }

    @Override
    public void h(Player player, NPC nPC) {
        if (player == null || nPC == null) {
            throw new IllegalArgumentException(alp);
        }
        this.c(nPC, () -> {
            if (player.isOnline()) {
                nPC.l(ShopTrait.class).getDefaultShop().display(player);
            }
        });
    }

    @Override
    public CompletableFuture<Boolean> a(NPC nPC, NexusEquipmentSlot nexusEquipmentSlot, String string, String string2) {
        if (nPC == null || nexusEquipmentSlot == null) {
            return this.a(new IllegalArgumentException(alq));
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        this.c(nPC, () -> {
            try {
                completableFuture.complete(this.alh.a(nPC, Equipment$EquipmentSlot.valueOf(nexusEquipmentSlot.name()), string, string2));
            }
            catch (RuntimeException runtimeException) {
                completableFuture.completeExceptionally(runtimeException);
            }
        });
        return completableFuture;
    }

    @Override
    public CompletableFuture<Boolean> d(NPC nPC, String string) {
        if (nPC == null) {
            return this.a(new IllegalArgumentException(alr));
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        this.c(nPC, () -> {
            try {
                if (string == null || string.trim().isEmpty()) {
                    this.alh.n(nPC);
                    completableFuture.complete(Boolean.TRUE);
                } else {
                    completableFuture.complete(this.alh.f(nPC, string));
                }
            }
            catch (RuntimeException runtimeException) {
                completableFuture.completeExceptionally(runtimeException);
            }
        });
        return completableFuture;
    }

    @Override
    public void d(UUID uUID, NPC nPC, String string, String string2) {
        this.b(uUID, nPC, string);
        this.alg.b(uUID, nPC, string, string2);
    }

    @Override
    public CompletableFuture<Boolean> e(NPC nPC, String string) {
        if (nPC == null || string == null || !string.matches(alj)) {
            return this.a(new IllegalArgumentException(als));
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        this.c(nPC, () -> completableFuture.complete(this.alf.h(nPC, string)));
        return completableFuture;
    }

    private <T> CompletableFuture<T> a(Throwable throwable) {
        CompletableFuture completableFuture = new CompletableFuture();
        completableFuture.completeExceptionally(throwable);
        return completableFuture;
    }

    private void b(UUID uUID, NPC nPC, String string) {
        if (uUID == null || nPC == null || string == null || !this.alg.bc(string)) {
            throw new IllegalArgumentException(alt);
        }
    }

    private void c(NPC nPC, Runnable runnable) {
        Entity entity = nPC.jw();
        if (entity == null) {
            NexusCoreAPI.in().i(runnable);
        } else {
            NexusCoreAPI.in().b(entity, runnable);
        }
    }

    static {
        ali = nL.h("F/ywVwooFSryMvL5is3C4yQvxVkO8g==", -184974616);
        alj = nL.h("4vE5uSyUSa2rZn4Gs7bu1LgI15c=", -1743156044);
        alk = nL.h("bAAPOQz2eN8it3tiwQCR6tyMcR1v", 959330702);
        all = nL.h("R3VgDJ/58bI/2wgZer2r3ZN+nw/etE0B87nyJJyJUOOCBuXuO1nPSOmLOOYE/WrUmCz7/D+9mVrj", -1811597789);
        alm = nL.h("H/LoTyQeLt8cdHlxrJLpgNyFxyc6LqtMIDOFl8SpGAJpbGZg", 397681766);
        aln = nL.h("2tawOEuemZhJuH/Rh5OJgelM", 994368929);
        alo = nL.h("o2t/", 746529426);
        alp = nL.h("V6Lz94erp9vwP6b5Uh9VvchB7wTOSS06oQff", -266852078);
        alq = nL.h("UyjmLmw+UgyFApHPUuIi5G+QSSePUyhUMw==", -2035802569);
        alr = nL.h("FGQE9qkb2Z+6bWSyvptw", 471374383);
        als = nL.h("YbURsicbosqLXq9ExoA6mfWylN3boUjY", 1714153745);
        alt = nL.h("75pA7yu0TDbrJEwEgC9yYephYNPwaI9iOArLFsoa8JWV/tZ4IvGlI0yfqwE=", -2050096105);
        alu = nL.h("Mp8lVKq/1yr5fUybwxsvgkBKkh5xjxNdKq1+NcVglxkG", -2132067174);
        alv = nL.h("lk/Kq/p0T6LeQwrRwRzS9iaD9E+mx+x1", -1391072167);
        alw = nL.h("SFvSMqWJZa4+D+cosXWTvvXYujN1yQ==", 1498844793);
    }
}

