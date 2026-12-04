/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.Bukkit
 *  org.bukkit.Color
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Display$Billboard
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.TextDisplay
 *  org.bukkit.entity.TextDisplay$TextAlignment
 *  org.bukkit.scoreboard.Scoreboard
 *  org.bukkit.scoreboard.Team
 *  org.bukkit.scoreboard.Team$Option
 *  org.bukkit.scoreboard.Team$OptionStatus
 *  org.bukkit.util.Transformation
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.or;
import com.sheldera.practicebot.x.os;
import com.sheldera.practicebot.x.ot;
import com.sheldera.practicebot.x.ou;
import com.sheldera.practicebot.x.oz;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.wc;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Transformation;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class oq {
    static final int cwc = 16;
    private static final String cwd = "practicebot_nameplate";
    private static final String cwe = "practicebot_nameplate_npc_";
    private final PracticeBotPlugin cwf;
    private final oz cwg;
    private final Map<Integer, String> cwh = new ConcurrentHashMap<Integer, String>();
    private final Map<Integer, os> cwi = new ConcurrentHashMap<Integer, os>();
    private final Map<Integer, or> cwj = new ConcurrentHashMap<Integer, or>();
    private final Map<Integer, Long> cwk = new ConcurrentHashMap<Integer, Long>();
    private final Map<String, String> cwl = new ConcurrentHashMap<String, String>();
    private final AtomicBoolean cwm = new AtomicBoolean();
    private final Map<String, ou> cwn = new HashMap<String, ou>();

    public oq(PracticeBotPlugin practiceBotPlugin) {
        this.cwf = practiceBotPlugin;
        this.cwg = practiceBotPlugin.BD().Og() ? new oz(practiceBotPlugin) : null;
        practiceBotPlugin.BD().c(this::CV, 20L, 40L);
    }

    public os ac(String string, String string2) {
        String string3 = string == null ? "" : string;
        String string4 = string2 == null ? "Bot" : string2;
        String string5 = wc.K(string3);
        String string6 = wc.K(string4).trim();
        if (string6.isEmpty()) {
            string4 = string6 = "Bot";
        }
        String string7 = string5 + string6;
        os os2 = this.dc(string7);
        return this.cwf.Bs().xs() ? os2.dh(string3 + string4) : os2;
    }

    public boolean xs() {
        return this.cwf.Bs().xs();
    }

    public os db(String string) {
        String string2 = string == null ? "Bot" : string;
        String string3 = wc.K(string2).trim();
        if (string3.isEmpty()) {
            string3 = string2 = "Bot";
        }
        return this.dc(string3).dh(string2);
    }

    private os dc(String string) {
        os os2 = oq.a(string, (String string2) -> {
            String string3 = this.cwl.get(string2);
            if (string3 != null && !string3.equals(string)) {
                return true;
            }
            return Bukkit.getOnlinePlayers().stream().anyMatch(player -> player.getName().equals(string2));
        });
        this.cwl.putIfAbsent(os2.CX(), string);
        return os2;
    }

    static os a(String string, Predicate<String> predicate) {
        int n2;
        String string2;
        String string3 = string2 = string == null || string.isBlank() ? "Bot" : string;
        if (string2.length() <= 16) {
            return new os(string2, "", "");
        }
        for (int i2 = n2 = Math.min(16, string2.length()); i2 >= 1; --i2) {
            int n3 = 0;
            while (n3 + i2 <= string2.length()) {
                String string4 = string2.substring(n3, n3 + i2);
                if (!string4.isBlank() && string4.equals(string4.strip()) && !predicate.test(string4)) {
                    return new os(string4, string2.substring(0, n3), string2.substring(n3 + i2));
                }
                ++n3;
            }
        }
        return new os(string2.substring(0, 16), "", string2.substring(16));
    }

    public void a(ud ud2, os os2, boolean bl2) {
        if (ud2 == null || os2 == null) {
            return;
        }
        int n2 = ud2.mY();
        this.cwi.put(n2, os2);
        if (os2.CZ()) {
            this.a(ud2, os2);
        }
        if (!os2.CW()) {
            return;
        }
        String string = this.cwh.putIfAbsent(n2, os2.CX());
        if (string != null) {
            return;
        }
        this.cwf.BD().m(() -> {
            if (!os2.CX().equals(this.cwh.get(n2))) {
                return;
            }
            ou ou2 = this.cwn.get(os2.CX());
            if (ou2 == null) {
                ou2 = new ou(os2, bl2, 0);
                this.cwn.put(os2.CX(), ou2);
            }
            ++ou2.cwM;
            this.a(ou2, true);
        });
    }

    public boolean b(ud ud2, String string) {
        String string2;
        if (ud2 == null) {
            return false;
        }
        int n2 = ud2.mY();
        os os2 = this.cwi.get(n2);
        if (os2 == null || !os2.CZ()) {
            return false;
        }
        String string3 = string2 = string == null || string.isBlank() ? "Bot" : string;
        if (string2.equals(os2.CY())) {
            return true;
        }
        os os3 = os2.di(string2);
        this.cwi.put(n2, os3);
        this.cwl.put(os2.CX(), wc.K(string2).trim());
        this.a(ud2, os3);
        return true;
    }

    public void ae(ud ud2) {
        if (ud2 == null) {
            return;
        }
        int n2 = ud2.mY();
        os os2 = this.cwi.get(n2);
        if (os2 == null) {
            return;
        }
        if (os2.CZ()) {
            LivingEntity livingEntity;
            or or2 = this.cwj.get(n2);
            Entity entity = ud2.jw();
            LivingEntity livingEntity2 = entity instanceof LivingEntity && (livingEntity = (LivingEntity)entity).isValid() ? livingEntity : null;
            boolean bl2 = false;
            if (or2 != null && livingEntity2 != null && or2.cwp == livingEntity2 && or2.cwq.isValid()) {
                try {
                    bl2 = or2.cwq.getVehicle() == livingEntity2;
                }
                catch (RuntimeException runtimeException) {
                    // empty catch block
                }
            }
            if (!bl2) {
                this.a(ud2, os2);
            }
        }
        if (os2.CW()) {
            this.cwf.BD().m(() -> {
                ou ou2 = this.cwn.get(os2.CX());
                if (ou2 != null && os2.CX().equals(this.cwh.get(n2))) {
                    this.a(ou2, true);
                }
            });
        }
    }

    public void af(ud ud2) {
        if (ud2 == null) {
            return;
        }
        int n2 = ud2.mY();
        os os2 = this.cwi.get(n2);
        if (os2 == null || !os2.CZ()) {
            return;
        }
        long l2 = this.cwk.merge(n2, 1L, Long::sum);
        this.cp(n2);
        this.a(ud2, l2, 0, 1L);
    }

    private void a(ud ud2, long l2, int n2, long l3) {
        LivingEntity livingEntity;
        if (!this.b(ud2, l2)) {
            return;
        }
        Entity entity = ud2.jw();
        if (!(entity instanceof LivingEntity) || !(livingEntity = (LivingEntity)entity).isValid()) {
            this.a(ud2, l2, n2);
            return;
        }
        this.cwf.BD().a((Entity)livingEntity, () -> this.a(ud2, livingEntity, l2, n2), () -> this.a(ud2, l2, n2), l3);
    }

    private void a(ud ud2, LivingEntity livingEntity, long l2, int n2) {
        if (!this.b(ud2, l2)) {
            return;
        }
        os os2 = this.cwi.get(ud2.mY());
        if (os2 == null || !os2.CZ()) {
            this.cwk.remove(ud2.mY(), l2);
            return;
        }
        if (ud2.jw() != livingEntity || !livingEntity.isValid()) {
            this.a(ud2, l2, n2);
            return;
        }
        or or2 = this.cwj.get(ud2.mY());
        if (!oq.a(or2, livingEntity)) {
            this.a(ud2.mY(), livingEntity, os2);
            or2 = this.cwj.get(ud2.mY());
        }
        if (oq.a(or2, livingEntity)) {
            this.cwk.remove(ud2.mY(), l2);
        } else {
            this.a(ud2, l2, n2);
        }
    }

    private void a(ud ud2, long l2, int n2) {
        if (!this.b(ud2, l2)) {
            return;
        }
        if (n2 >= 5) {
            return;
        }
        this.cwf.BD().c(() -> this.a(ud2, l2, n2 + 1, 1L), 1L);
    }

    private boolean b(ud ud2, long l2) {
        return ud2 != null && l2 == this.cwk.getOrDefault(ud2.mY(), -1L) && this.cwi.containsKey(ud2.mY());
    }

    private static boolean a(or or2, LivingEntity livingEntity) {
        if (or2 == null || or2.cwp != livingEntity || !or2.cwq.isValid()) {
            return false;
        }
        try {
            return or2.cwq.getVehicle() == livingEntity;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    public void remove(int n2) {
        this.cwk.remove(n2);
        this.cwi.remove(n2);
        this.cp(n2);
        String string = this.cwh.remove(n2);
        if (string == null || this.cwf.BD() == null) {
            return;
        }
        this.cwf.BD().m(() -> this.dd(string));
    }

    public void shutdown() {
        for (Integer n2 : (Integer[])this.cwj.keySet().toArray(Integer[]::new)) {
            this.cp(n2);
        }
        for (ou ou2 : this.cwn.values()) {
            this.a(ou2);
        }
        this.cwn.clear();
        this.cwh.clear();
        this.cwi.clear();
        this.cwk.clear();
        this.cwl.clear();
    }

    public Set<UUID> CU() {
        HashSet<UUID> hashSet = new HashSet<UUID>();
        for (or or2 : this.cwj.values()) {
            hashSet.add(or2.cwq.getUniqueId());
        }
        return Set.copyOf(hashSet);
    }

    public boolean ac(Entity entity) {
        if (!(entity instanceof TextDisplay)) {
            return false;
        }
        UUID uUID = entity.getUniqueId();
        for (or or2 : this.cwj.values()) {
            if (!or2.cwq.getUniqueId().equals(uUID)) continue;
            return true;
        }
        return false;
    }

    public static boolean ad(Entity entity) {
        return entity instanceof TextDisplay && entity.getScoreboardTags().contains(cwd);
    }

    private void dd(String string) {
        ou ou2 = this.cwn.get(string);
        if (ou2 == null || --ou2.cwM > 0) {
            return;
        }
        this.cwn.remove(string);
        this.a(ou2);
    }

    public String b(int n2, String string) {
        os os2 = this.cwi.get(n2);
        return os2 == null ? string : os2.displayName();
    }

    private void CV() {
        if (this.cwn.isEmpty()) {
            return;
        }
        for (ou ou2 : this.cwn.values()) {
            this.a(ou2, false);
        }
    }

    private void a(ou ou2, boolean bl2) {
        if (this.cwg != null) {
            this.b(ou2, bl2);
            return;
        }
        Set<Scoreboard> set = Collections.newSetFromMap(new IdentityHashMap());
        set.add(Bukkit.getScoreboardManager().getMainScoreboard());
        Bukkit.getOnlinePlayers().forEach(player -> set.add(player.getScoreboard()));
        for (Scoreboard scoreboard : set) {
            Team team = ou2.cwK.get(scoreboard);
            if (team != null && !bl2) continue;
            if (team == null) {
                team = scoreboard.registerNewTeam(this.a(scoreboard, ou2.cwH.CX()));
                ou2.cwK.put(scoreboard, team);
            }
            team.setPrefix(ou2.cwH.prefix());
            team.setSuffix(ou2.cwH.suffix());
            team.setOption(Team.Option.NAME_TAG_VISIBILITY, ou2.cwH.CZ() ? Team.OptionStatus.NEVER : Team.OptionStatus.ALWAYS);
            team.setOption(Team.Option.COLLISION_RULE, ou2.cwI ? Team.OptionStatus.ALWAYS : Team.OptionStatus.NEVER);
            team.addEntry(ou2.cwH.CX());
        }
    }

    private void b(ou ou2, boolean bl2) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            boolean bl3;
            int n2;
            UUID uUID = player.getUniqueId();
            Integer n3 = ou2.cwL.put(uUID, n2 = player.getEntityId());
            boolean bl4 = bl3 = n3 != null && n3 == n2;
            if (bl3 && !bl2) continue;
            this.cwf.BD().b((Entity)player, () -> {
                if (player.isValid() && player.isOnline() && ou2.cwL.getOrDefault(uUID, -1) == n2) {
                    if (bl3) {
                        this.cwg.b(player, ou2.cwJ, ou2.cwH, ou2.cwI);
                    } else {
                        this.cwg.a(player, ou2.cwJ, ou2.cwH, ou2.cwI);
                    }
                }
            }, () -> ou2.cwL.remove(uUID, n2));
        }
    }

    private void a(ou ou2) {
        if (this.cwg != null) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                UUID uUID = player.getUniqueId();
                if (!ou2.cwL.containsKey(uUID)) continue;
                this.cwf.BD().c((Entity)player, () -> this.cwg.i(player, ou2.cwJ));
            }
            ou2.cwL.clear();
            return;
        }
        for (Team team : ou2.cwK.values()) {
            try {
                team.unregister();
            }
            catch (IllegalStateException illegalStateException) {}
        }
        ou2.cwK.clear();
    }

    private String a(Scoreboard scoreboard, String string) {
        String string2 = Integer.toUnsignedString(string.hashCode(), 36);
        Object object = "pb_" + string2;
        if (((String)object).length() > 16) {
            object = ((String)object).substring(0, 16);
        }
        String string3 = object;
        int n2 = 0;
        while (scoreboard.getTeam(string3) != null) {
            String string4 = Integer.toString(n2, 36);
            string3 = ((String)object).substring(0, Math.min(((String)object).length(), 16 - string4.length())) + string4;
            ++n2;
        }
        return string3;
    }

    static String de(String string) {
        long l2 = -3750763034362895579L;
        String string2 = string == null ? "" : string;
        for (int i2 = 0; i2 < string2.length(); ++i2) {
            l2 ^= (long)string2.charAt(i2);
            l2 *= 1099511628211L;
        }
        String string3 = Long.toUnsignedString(l2, 36);
        return "pbn_" + string3.substring(0, Math.min(12, string3.length()));
    }

    private void a(ud ud2, os os2) {
        LivingEntity livingEntity;
        Entity entity = ud2.jw();
        if (!(entity instanceof LivingEntity) || !(livingEntity = (LivingEntity)entity).isValid()) {
            return;
        }
        this.a(ud2.mY(), livingEntity, os2);
    }

    private void a(int n2, LivingEntity livingEntity, os os2) {
        this.cp(n2);
        this.a(livingEntity, null);
        try {
            TextDisplay textDisplay2 = (TextDisplay)livingEntity.getWorld().spawn(livingEntity.getLocation(), TextDisplay.class, textDisplay -> {
                textDisplay.setPersistent(false);
                textDisplay.setInvulnerable(true);
                textDisplay.setGravity(false);
                textDisplay.setSilent(true);
                textDisplay.setAlignment(TextDisplay.TextAlignment.CENTER);
                textDisplay.setTeleportDuration(0);
                this.a((TextDisplay)textDisplay, livingEntity.isSneaking());
                textDisplay.addScoreboardTag(cwd);
                textDisplay.addScoreboardTag(cwe + n2);
            });
            try {
                if (!livingEntity.addPassenger((Entity)textDisplay2)) {
                    textDisplay2.remove();
                    this.df("Minecraft rejected the nameplate attachment");
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                textDisplay2.remove();
                throw runtimeException;
            }
            or or2 = new or(n2, livingEntity, textDisplay2, os2);
            or2.cwu = this.cwf.Bs().xm();
            or2.cwv = livingEntity.isSneaking();
            this.cwj.put(n2, or2);
            this.a(or2, true);
            or2.aOf = this.cwf.BD().b((Entity)livingEntity, () -> this.a(or2, false), () -> this.b(or2), 1L, 1L);
        }
        catch (RuntimeException runtimeException) {
            this.df(runtimeException.getClass().getSimpleName() + ": " + runtimeException.getMessage());
        }
    }

    private void a(or or2, boolean bl2) {
        boolean bl3;
        if (this.cwj.get(or2.cwo) != or2 || !or2.cwp.isValid() || !or2.cwq.isValid()) {
            this.b(or2);
            return;
        }
        if (!this.a(or2)) {
            return;
        }
        long l2 = this.cwf.Bs().xm();
        if (or2.cwu != l2) {
            this.a(or2.cwq, or2.cwp.isSneaking());
            or2.cwu = l2;
            or2.cwv = or2.cwp.isSneaking();
            bl2 = true;
        }
        double d2 = or2.cwp.getHealth();
        double d3 = or2.cwp.getMaxHealth();
        boolean bl4 = Double.compare(d2, or2.cww) != 0 || Double.compare(d3, or2.cwx) != 0;
        boolean bl5 = or2.cwp.isSneaking();
        if (or2.cwv != bl5) {
            or2.cwq.setTextOpacity((byte)this.cwf.Bs().z1(bl5));
            or2.cwv = bl5;
        }
        boolean bl6 = bl3 = ++or2.cws >= this.cwf.Bs().xD();
        if (!(bl2 || bl4 || bl3)) {
            return;
        }
        or2.cws = 0L;
        or2.cww = d2;
        or2.cwx = d3;
        String string = oq.a(this.cwf.Bs().xE(), this.cwf.Bs().xI(), or2.cwr.CY(), d2, d3, this.cwf.Bs().xH(), this.cwf.Bs().xF(), this.cwf.Bs().xG());
        if (!string.equals(or2.cwt)) {
            or2.cwq.setText(string);
            or2.cwt = string;
        }
    }

    private void a(TextDisplay textDisplay, boolean bl2) {
        textDisplay.setBillboard(Display.Billboard.valueOf((String)this.cwf.Bs().xy()));
        textDisplay.setShadowed(this.cwf.Bs().xt());
        textDisplay.setSeeThrough(this.cwf.Bs().xu());
        textDisplay.setViewRange(this.cwf.Bs().xB());
        textDisplay.setLineWidth(this.cwf.Bs().xC());
        textDisplay.setTextOpacity((byte)this.cwf.Bs().z1(bl2));
        String string = this.cwf.Bs().xv();
        textDisplay.setDefaultBackground("VANILLA".equals(string));
        if (!"VANILLA".equals(string)) {
            int n2 = this.cwf.Bs().xw();
            int n3 = "CUSTOM".equals(string) ? this.cwf.Bs().xx() : 0;
            textDisplay.setBackgroundColor(Color.fromARGB((int)n3, (int)(n2 >>> 16 & 0xFF), (int)(n2 >>> 8 & 0xFF), (int)(n2 & 0xFF)));
        }
        float f2 = this.cwf.Bs().xz();
        textDisplay.setTransformation(new Transformation(new Vector3f(0.0f, this.cwf.Bs().xA(), 0.0f), new Quaternionf(), new Vector3f(f2, f2, f2), new Quaternionf()));
    }

    private boolean a(or or2) {
        if (or2.cwq.getVehicle() == or2.cwp) {
            if (++or2.cwy >= 20L) {
                or2.cwy = 0L;
                this.a(or2.cwp, or2.cwq);
            }
            return true;
        }
        try {
            if (Bukkit.isOwnedByCurrentRegion((Entity)or2.cwq) && or2.cwp.addPassenger((Entity)or2.cwq)) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        int n2 = or2.cwo;
        LivingEntity livingEntity = or2.cwp;
        os os2 = or2.cwr;
        this.b(or2);
        if (livingEntity.isValid() && this.cwi.get(n2) == os2) {
            this.a(n2, livingEntity, os2);
        }
        return false;
    }

    private void a(LivingEntity livingEntity, TextDisplay textDisplay) {
        for (Entity entity : livingEntity.getPassengers()) {
            TextDisplay textDisplay2;
            if (entity == textDisplay || !(entity instanceof TextDisplay) || !(textDisplay2 = (TextDisplay)entity).getScoreboardTags().contains(cwd)) continue;
            try {
                textDisplay2.remove();
            }
            catch (RuntimeException runtimeException) {}
        }
    }

    static String a(String string, String string2, String string3, double d2, double d3, int n2, boolean bl2, boolean bl3) {
        double d4 = Math.max(0.0, d3);
        double d5 = Math.max(0.0, Math.min(d2, d4));
        String string4 = (string == null ? "{name}" : string).replace("{name}", string3 == null ? "Bot" : string3);
        if (!bl2) {
            return wc.cO(string4);
        }
        String string5 = string2 == null ? "&c{health}\u2764" : string2;
        string5 = string5.replace("{max_health}", oq.a(d4, n2)).replace("{health}", oq.a(d5, n2)).replace("{max_hearts}", oq.a(d4 / 2.0, n2)).replace("{hearts}", oq.a(d5 / 2.0, n2)).replace("{percent}", oq.a(d4 <= 0.0 ? 0.0 : d5 * 100.0 / d4, n2));
        return wc.cO(bl3 ? string5 + "\n" + string4 : string4 + "\n" + string5);
    }

    private static String a(double d2, int n2) {
        int n3 = Math.max(0, Math.min(2, n2));
        return String.format(Locale.ROOT, "%." + n3 + "f", d2);
    }

    private void cp(int n2) {
        or or2 = this.cwj.remove(n2);
        if (or2 == null) {
            return;
        }
        this.c(or2);
    }

    private void b(or or2) {
        if (or2 == null) {
            return;
        }
        this.cwj.remove(or2.cwo, or2);
        this.c(or2);
    }

    private void c(or or2) {
        ScheduledTask scheduledTask = or2.aOf;
        if (scheduledTask != null) {
            scheduledTask.cancel();
        }
        UUID uUID = or2.cwq.getUniqueId();
        ot ot2 = ot.ae((Entity)or2.cwq);
        Runnable runnable = () -> {
            if (or2.cwq.isValid()) {
                or2.cwq.remove();
            }
        };
        boolean bl2 = false;
        try {
            if (!or2.cwq.isValid()) {
                bl2 = true;
            } else if (or2.cwq.getVehicle() == or2.cwp && Bukkit.isOwnedByCurrentRegion((Entity)or2.cwp)) {
                or2.cwp.removePassenger((Entity)or2.cwq);
                runnable.run();
                bl2 = !or2.cwq.isValid();
            } else if (Bukkit.isOwnedByCurrentRegion((Entity)or2.cwq)) {
                runnable.run();
                bl2 = !or2.cwq.isValid();
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        if (!bl2 && this.cwf.BD() != null) {
            this.cwf.BD().c((Entity)or2.cwq, runnable);
        }
        this.a(or2.cwo, uUID, ot2);
    }

    private void a(int n2, UUID uUID, ot ot2) {
        if (this.cwf.BD() == null || ot2 == null || ot2.cwD == null) {
            return;
        }
        World world = Bukkit.getWorld((UUID)ot2.cwD);
        if (world == null) {
            return;
        }
        Location location = new Location(world, ot2.cwE, ot2.cwF, ot2.cwG);
        this.cwf.BD().b(location, () -> {
            Entity entity = world.getEntity(uUID);
            if (oq.a(entity, n2)) {
                entity.remove();
            }
        }, 1L);
    }

    private static boolean a(Entity entity, int n2) {
        return entity instanceof TextDisplay && entity.getScoreboardTags().contains(cwd) && entity.getScoreboardTags().contains(cwe + n2);
    }

    private void df(String string) {
        if (this.cwm.compareAndSet(false, true)) {
            this.cwf.getLogger().warning("Could not create a bot TextDisplay nameplate: " + string);
        }
    }
}

