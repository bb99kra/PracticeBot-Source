/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatMessageType
 *  net.md_5.bungee.api.chat.TextComponent
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.oy;
import com.sheldera.practicebot.x.pA;
import com.sheldera.practicebot.x.qV;
import com.sheldera.practicebot.x.tK;
import com.sheldera.practicebot.x.tl;
import com.sheldera.practicebot.x.tm;
import com.sheldera.practicebot.x.tn;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.vv;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

public final class ox {
    private final PracticeBotPlugin cwY;
    private final nO cwZ;
    private final Map<Integer, oy> cxa = new ConcurrentHashMap<Integer, oy>();
    private final Set<Integer> cxb = ConcurrentHashMap.newKeySet();
    private final Set<Integer> cxc = ConcurrentHashMap.newKeySet();

    public ox(PracticeBotPlugin practiceBotPlugin) {
        this.cwY = practiceBotPlugin;
        this.cwZ = practiceBotPlugin.Bs();
    }

    public void cs(int n2) {
        if (n2 >= 0) {
            this.cxa.remove(n2);
            this.cxb.add(n2);
        }
    }

    public void k(Player player, int n2) {
        Object object;
        if (player == null || n2 < 0) {
            return;
        }
        this.cxb.remove(n2);
        ud ud2 = uk.Oa().getById(n2);
        if (ud2 == null || !((object = ud2.jw()) instanceof Player)) {
            this.ct(n2);
            return;
        }
        Player player2 = (Player)object;
        object = player.getUniqueId();
        this.cxa.put(n2, new oy(Long.MAX_VALUE, (UUID)object, Integer.MIN_VALUE));
        this.cwY.BD().b((Entity)player2, () -> this.b((UUID)object, ud2), () -> this.ct(n2));
    }

    private void a(UUID uUID, ud ud2) {
        int n2;
        int n3 = ud2.mY();
        if (this.cxb.contains(n3)) {
            this.cxa.remove(n3);
            return;
        }
        if (!ud2.nv() || !ud2.o(nM.class)) {
            this.ct(n3);
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null || !this.k(nM2)) {
            this.cxa.remove(n3);
            return;
        }
        if (!this.cwZ.xX()) {
            this.cxc.add(n3);
            this.cxa.remove(n3);
            return;
        }
        boolean bl2 = !this.cxc.contains(n3);
        int n4 = n2 = bl2 ? this.cwZ.xY() : this.cwZ.xZ();
        if (n2 <= 0) {
            this.cxc.add(n3);
            this.cxa.remove(n3);
            this.b(uUID, this::bd);
            return;
        }
        long l2 = System.currentTimeMillis();
        this.cxa.put(n3, new oy(l2 + (long)n2 * 1000L, uUID, Integer.MIN_VALUE));
    }

    public void c(ud ud2, long l2) {
        int n2 = ud2.mY();
        oy oy2 = this.cxa.get(n2);
        if (oy2 == null) {
            return;
        }
        if (!ud2.nv() || !ud2.o(nM.class)) {
            this.cxa.remove(n2, oy2);
            this.cxc.remove(n2);
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null || !this.k(nM2)) {
            this.cxa.remove(n2, oy2);
            return;
        }
        long l3 = oy2.Df() - l2;
        if (l3 <= 0L) {
            if (this.cxa.remove(n2, oy2)) {
                this.cxc.add(n2);
                this.b(oy2.gE(), this::bd);
            }
            return;
        }
        int n3 = Math.max(1, (int)((l3 + 999L) / 1000L));
        if (n3 != oy2.Dg()) {
            oy oy3 = oy2.cv(n3);
            if (this.cxa.replace(n2, oy2, oy3)) {
                this.b(oy2.gE(), (Player player) -> this.l((Player)player, n3));
            }
        }
    }

    public boolean f(int n2, long l2) {
        if (this.cxb.contains(n2)) {
            return true;
        }
        oy oy2 = this.cxa.get(n2);
        return oy2 != null && oy2.Df() > l2;
    }

    public void ct(int n2) {
        this.cxa.remove(n2);
        this.cxb.remove(n2);
        this.cxc.remove(n2);
    }

    public void clear() {
        this.cxa.clear();
        this.cxb.clear();
        this.cxc.clear();
    }

    public static int a(InventoryHolder inventoryHolder) {
        if (inventoryHolder instanceof tl) {
            tl tl2 = (tl)inventoryHolder;
            return tl2.Fq();
        }
        if (inventoryHolder instanceof tm) {
            tm tm2 = (tm)inventoryHolder;
            return tm2.Fq();
        }
        if (inventoryHolder instanceof tn) {
            tn tn2 = (tn)inventoryHolder;
            return tn2.Fq();
        }
        if (inventoryHolder instanceof qV) {
            qV qV2 = (qV)inventoryHolder;
            return qV2.Fq();
        }
        if (inventoryHolder instanceof tK) {
            tK tK2 = (tK)inventoryHolder;
            return tK2.Fq();
        }
        if (inventoryHolder instanceof pA) {
            pA pA2 = (pA)inventoryHolder;
            return pA2.Fq();
        }
        if (inventoryHolder instanceof vv) {
            vv vv2 = (vv)inventoryHolder;
            return vv2.Fq();
        }
        return -1;
    }

    private boolean k(nM nM2) {
        return nM2.tO() || nM2.wP() || nM2.us() && nM2.uv() || nM2.ut() && nM2.uQ() || nM2.uu() && nM2.vy();
    }

    private void l(Player player, int n2) {
        this.h(player, nY.e("combat-start-countdown.counting", "{seconds}", Integer.toString(n2)));
        this.b(player, n2, false);
    }

    private void bd(Player player) {
        this.h(player, nY.cL("combat-start-countdown.started"));
        this.b(player, 0, true);
    }

    private void b(UUID uUID, Consumer<Player> consumer) {
        Player player = this.cwY.getServer().getPlayer(uUID);
        if (player == null) {
            return;
        }
        this.cwY.BD().c((Entity)player, () -> {
            if (player.isOnline()) {
                consumer.accept(player);
            }
        });
    }

    private void h(Player player, String string) {
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText((String)string));
    }

    private void b(Player player, int n2, boolean bl2) {
        Sound sound;
        if (!this.cwZ.ya()) {
            return;
        }
        NamespacedKey namespacedKey = NamespacedKey.fromString((String)this.cwZ.yb());
        Sound sound2 = sound = namespacedKey == null ? null : (Sound)Registry.SOUNDS.get(namespacedKey);
        if (sound == null) {
            sound = Sound.BLOCK_NOTE_BLOCK_CHIME;
        }
        float f2 = (float)this.cwZ.yd();
        float f3 = bl2 ? Math.min(2.0f, f2 + 0.22f) : Math.min(2.0f, f2 + (float)Math.max(0, 5 - n2) * 0.035f);
        player.playSound(player.getLocation(), sound, (float)this.cwZ.yc(), f3);
    }

    private /* synthetic */ void b(UUID uUID, ud ud2) {
        this.a(uUID, ud2);
    }
}

