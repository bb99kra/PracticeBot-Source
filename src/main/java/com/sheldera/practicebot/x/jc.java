/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  org.bukkit.Bukkit
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.CommandSender
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.jC;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jg;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class jc
implements Cloneable {
    @Persist
    String alreadyPurchasedMessage;
    @Persist
    String clickToConfirmMessage;
    @Persist
    List<jO> cost = new ArrayList<jO>();
    @Persist
    String costMessage;
    private List<String> bpV = ImmutableList.of();
    private String bpW;
    @Persist
    ItemStack display;
    @Persist
    int globalTimesPurchasable;
    @Persist
    String isClickableExpression;
    @Persist
    String isVisibleExpression;
    @Persist
    boolean maxRepeatsOnShiftClick;
    @Persist
    private int npurchases;
    @Persist(nF=UUID.class)
    final Map<UUID, Integer> purchases = new HashMap<UUID, Integer>();
    @Persist
    List<jO> result = new ArrayList<jO>();
    @Persist
    String resultMessage;
    @Persist
    int timesPurchasable;
    private static final Pattern bpX;
    private static final /* synthetic */ String bpY;
    private static final /* synthetic */ String bpZ;
    private static final /* synthetic */ String bqa;
    private static final /* synthetic */ String bqb;
    private static final /* synthetic */ String bqc;
    private static final /* synthetic */ String bqd;
    private static final /* synthetic */ String bqe;
    private static final /* synthetic */ String bqf;
    private static final /* synthetic */ String bqg;
    private static final /* synthetic */ String bqh;
    private static final /* synthetic */ String bqi;
    private static final /* synthetic */ String bqj;
    private static final /* synthetic */ String bqk;
    private static final /* synthetic */ String bql;
    private static final /* synthetic */ String bqm;
    private static final /* synthetic */ String bqn;
    private static final /* synthetic */ String bqo;
    private static final /* synthetic */ String bqp;
    private static final /* synthetic */ String bqq;
    private static final /* synthetic */ String bqr;

    public jc() {
        ConfigurationSection configurationSection = gw.SHOP_DEFAULT_ITEM_SETTINGS.asSection();
        this.alreadyPurchasedMessage = !configurationSection.getString(bpY, "").isEmpty() ? Messaging.H(configurationSection.getString(bpY)) : null;
        this.clickToConfirmMessage = !configurationSection.getString(bpZ, "").isEmpty() ? Messaging.H(configurationSection.getString(bpZ, "")) : null;
        this.costMessage = !configurationSection.getString(bqa, "").isEmpty() ? Messaging.H(configurationSection.getString(bqa)) : null;
        this.resultMessage = !configurationSection.getString(bqb, "").isEmpty() ? Messaging.H(configurationSection.getString(bqb)) : null;
        this.maxRepeatsOnShiftClick = configurationSection.getBoolean(bqc, false);
        this.timesPurchasable = configurationSection.getInt(bqd, 0);
        this.globalTimesPurchasable = configurationSection.getInt(bqe, 0);
        if (!configurationSection.getString(bqf, "").isEmpty()) {
            this.bpV = Messaging.I(configurationSection.getString(bqf));
        }
        if (!configurationSection.getString(bqg, "").isEmpty()) {
            this.bpW = Messaging.H(configurationSection.getString(""));
        }
    }

    private List<jQ> a(List<jO> list, Function<jO, jQ> function) {
        ArrayList<jQ> arrayList = new ArrayList<jQ>();
        for (jO jO2 : list) {
            jQ jQ2 = function.apply(jO2);
            if (!jQ2.rx()) {
                arrayList.forEach(jQ::ry);
                return null;
            }
            jQ2.run();
            arrayList.add(jQ2);
        }
        return arrayList;
    }

    private void a(List<jO> list, Function<jO, Boolean> function, jO jO2) {
        for (int i2 = 0; i2 < list.size(); ++i2) {
            if (!function.apply(list.get(i2)).booleanValue()) continue;
            if (jO2 == null) {
                list.remove(i2);
            } else {
                list.set(i2, jO2);
            }
            return;
        }
        if (jO2 != null) {
            list.add(jO2);
        }
    }

    void a(Function<jO, Boolean> function, jO jO2) {
        this.a(this.cost, function, jO2);
    }

    void b(Function<jO, Boolean> function, jO jO2) {
        this.a(this.result, function, jO2);
    }

    public jc qO() {
        try {
            jc jc2 = (jc)super.clone();
            jc2.cost = new ArrayList<jO>();
            for (jO jO2 : this.cost) {
                jc2.cost.add(jO2.rv());
            }
            jc2.result = new ArrayList<jO>();
            for (jO jO2 : this.result) {
                jc2.result.add(jO2.rv());
            }
            return jc2;
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new Error(cloneNotSupportedException);
        }
    }

    public List<jO> qP() {
        return this.cost;
    }

    public ItemStack ad(Player player) {
        Object object;
        Object object2;
        if (this.display == null) {
            return null;
        }
        if (this.isVisibleExpression != null) {
            try {
                object2 = NexusCoreAPI.ig().i1(this.isVisibleExpression);
                object = ExpressionScope.p(player);
                if (!object2.b((ExpressionScope)object)) {
                    return null;
                }
            }
            catch (ExpressionEngine$ExpressionCompileException expressionEngine$ExpressionCompileException) {
                expressionEngine$ExpressionCompileException.printStackTrace();
            }
        }
        if ((object = (object2 = this.display.clone()).getItemMeta()).hasDisplayName()) {
            object.setDisplayName(this.c(object.getDisplayName(), player));
        }
        if (gw.SHOP_USE_DEFAULT_DESCRIPTION.asBoolean() && !object.hasLore()) {
            ArrayList<String> arrayList = new ArrayList<String>();
            this.cost.forEach(jO2 -> arrayList.add(jO2.qF()));
            this.result.forEach(jO2 -> {
                if (!(jO2 instanceof jC)) {
                    arrayList.add(jO2.qF());
                }
            });
            if (this.timesPurchasable > 0) {
                arrayList.add(bqh + this.timesPurchasable);
            }
            object.setLore(arrayList);
        }
        if (object.hasLore()) {
            object.setLore(Lists.transform((List)object.getLore(), string -> this.c((String)string, player)));
        }
        object2.setItemMeta(object);
        return object2;
    }

    public List<jO> qQ() {
        return this.result;
    }

    public boolean qR() {
        return this.maxRepeatsOnShiftClick;
    }

    public boolean qS() {
        return this.clickToConfirmMessage != null;
    }

    public void a(ja ja2, jj jj2, Player player, boolean bl2, boolean bl3) {
        this.a(ja2, jj2, player, new kZ(new Inventory[]{player.getInventory()}), bl2, bl3);
    }

    void a(ja ja2, jj jj2, Player player, kZ kZ2, boolean bl2, boolean bl3) {
        int n2;
        List<jQ> list;
        if (this.isClickableExpression != null) {
            try {
                CompiledExpression compiledExpression = NexusCoreAPI.ig().i1(this.isClickableExpression);
                ExpressionScope expressionScope = ExpressionScope.p(player);
                if (!compiledExpression.b(expressionScope)) {
                    return;
                }
            }
            catch (ExpressionEngine$ExpressionCompileException expressionEngine$ExpressionCompileException) {
                expressionEngine$ExpressionCompileException.printStackTrace();
            }
        }
        if (this.globalTimesPurchasable > 0 && this.npurchases >= this.globalTimesPurchasable) {
            return;
        }
        if (this.timesPurchasable > 0 && this.purchases.getOrDefault(player.getUniqueId(), 0) >= this.timesPurchasable) {
            if (this.alreadyPurchasedMessage != null) {
                Messaging.b((CommandSender)player, this.c(this.alreadyPurchasedMessage, player));
            }
            return;
        }
        if (this.clickToConfirmMessage != null && !bl3) {
            Messaging.b((CommandSender)player, this.c(this.clickToConfirmMessage, player));
            return;
        }
        int n3 = Integer.MAX_VALUE;
        if (this.maxRepeatsOnShiftClick && bl2) {
            for (jO object2 : this.cost) {
                int n4 = object2.a((Entity)player, kZ2);
                if (n4 == -1) continue;
                n3 = Math.min(n3, n4);
            }
            if (n3 == 0) {
                return;
            }
        }
        if ((list = this.a(this.cost, arg_0 -> jc.b(jj2, player, kZ2, n2 = n3 == Integer.MAX_VALUE ? 1 : n3, arg_0))) == null) {
            if (this.costMessage != null) {
                Messaging.b((CommandSender)player, this.c(this.costMessage, player));
            }
            return;
        }
        if (this.a(this.result, (jO jO2) -> jO2.a(jj2, (Entity)player, kZ2, n2)) == null) {
            list.forEach(jQ::ry);
            return;
        }
        if (this.resultMessage != null) {
            Messaging.b((CommandSender)player, this.c(this.resultMessage, player));
        }
        if (this.timesPurchasable > 0) {
            this.purchases.put(player.getUniqueId(), this.purchases.getOrDefault(player.getUniqueId(), 0) + 1);
        }
        if (this.globalTimesPurchasable > 0) {
            ++this.npurchases;
        }
        if (jg.brl.getRegisteredListeners().length > 0) {
            Bukkit.getPluginManager().callEvent((Event)new jg(player, ja2, this));
        }
    }

    private String c(String string, Player player) {
        string = Placeholders.a(string, (OfflinePlayer)player);
        StringBuffer stringBuffer = new StringBuffer();
        Matcher matcher = bpX.matcher(string);
        while (matcher.find()) {
            if (matcher.group(1).equalsIgnoreCase(bqi)) {
                matcher.appendReplacement(stringBuffer, Integer.toString(this.timesPurchasable));
                continue;
            }
            if ((matcher.group(1).equalsIgnoreCase(bqj) ? this.cost : this.result).isEmpty()) {
                matcher.appendReplacement(stringBuffer, "");
                continue;
            }
            matcher.appendReplacement(stringBuffer, Joiner.on((String)bqk).join(Iterables.transform(matcher.group(1).equalsIgnoreCase(bqj) ? this.cost : this.result, jO::qF)).replace(bql, bqm).replace(bqn, bqo));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public void qT() {
        this.purchases.clear();
    }

    public void p(UUID uUID) {
        this.purchases.remove(uUID);
    }

    public void j(ItemStack itemStack) {
        Object object;
        ItemStack itemStack2 = this.display = itemStack == null ? null : itemStack.clone();
        if (this.display == null) {
            return;
        }
        if (this.bpW != null) {
            object = this.display.getItemMeta();
            object.setDisplayName(this.bpW.replace(bqp, object.getItemName()));
            this.display.setItemMeta((ItemMeta)object);
        }
        if (!this.bpV.isEmpty()) {
            object = new ArrayList();
            ItemMeta itemMeta = this.display.getItemMeta();
            for (String string : this.bpV) {
                if (string.trim().equals(bqq)) {
                    object.addAll(itemMeta.getLore());
                    continue;
                }
                object.add(string);
            }
            itemMeta.setLore((List)object);
            this.display.setItemMeta(itemMeta);
        }
    }

    public /* synthetic */ Object clone() {
        return this.qO();
    }

    private static /* synthetic */ jQ b(jj jj2, Player player, kZ kZ2, int n2, jO jO2) {
        return jO2.b(jj2, (Entity)player, kZ2, n2);
    }

    static {
        bpY = nL.h("CtxF3Sk8/8LSr7Iyi+aS5KAaJ7iHi8hUlA==", 257884087);
        bpZ = nL.h("VcBuQ9ZlSKsuDEYMvvoNSAFqzVGptnTH", 1929497007);
        bqa = nL.h("TAPDDKY/WsBifEbe", -550906218);
        bqb = nL.h("LLqNHW8X8S0fDF0Rkrc=", -1971603809);
        bqc = nL.h("W8W7eP/9DmjTfnBmECoG5OjE8d4SLJ8jovY=", 386348609);
        bqd = nL.h("mFeqVR4cEWVrX6pg6CMICIc=", 1005646666);
        bqe = nL.h("P+i84y2+AeVmqA1ORNJft6QWzLyATZ3H", -297994352);
        bqf = nL.h("Vox6hQ==", -492454066);
        bqg = nL.h("xE7l4Q==", 63523085);
        bqh = nL.h("FjKHFXHOKv5THhbEyWNPOA1RFg==", -1319736417);
        bqi = nL.h("sRMv2xysRSI00ur2OzwW1XY=", 1893139054);
        bqj = nL.h("3FuHSg==", -451084133);
        bqk = nL.h("eyo=", -1166166882);
        bql = nL.h("wQ==", -1097429628);
        bqm = nL.h("t8I=", 29233527);
        bqn = nL.h("gQ==", -1305590855);
        bqo = nL.h("RQI=", 1184146206);
        bqp = nL.h("S3x2KMbt7mp1sw==", 1782620487);
        bqq = nL.h("A2wkHoWsLrh8XQ==", 56833226);
        bqr = nL.h("417AIrGOJlUxh0m1zltSS50G6riSuA8OLd6Y3UFEJDh5", -1310627189);
        bpX = Pattern.compile(bqr, 2);
    }
}

