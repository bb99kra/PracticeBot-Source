/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.td;
import com.sheldera.practicebot.x.ti;
import com.sheldera.practicebot.x.wc;
import com.sheldera.practicebot.x.wd;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public class sV {
    private final JavaPlugin dhv;
    private final String dhw;
    private File dhx;
    private FileConfiguration dhy;
    private String title;
    private int size;
    private Material dhz;
    private String dhA;
    private boolean dhB;
    private final Map<String, tc> dhC = new LinkedHashMap<String, tc>();

    public sV(JavaPlugin javaPlugin, String string) {
        this.dhv = javaPlugin;
        this.dhw = string;
        File file = new File(javaPlugin.getDataFolder(), "gui");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.dhx = new File(file, string + ".yml");
    }

    private void cj(String string) {
        JavaPlugin javaPlugin = this.dhv;
        if (javaPlugin instanceof PracticeBotPlugin) {
            PracticeBotPlugin practiceBotPlugin = (PracticeBotPlugin)javaPlugin;
            practiceBotPlugin.cj(string);
        }
    }

    public void rJ() {
        this.dhy = wd.a(this.dhv, this.dhx, "gui/" + this.dhw + ".yml");
        this.LC();
        this.cj("Loaded GUI: " + this.dhw + " with " + this.dhC.size() + " items");
    }

    private void LC() {
        String string;
        ConfigurationSection configurationSection;
        this.title = this.cO(this.dhy.getString("title", "&8GUI"));
        this.size = this.dhy.getInt("size", 27);
        if (this.size < 9 || this.size > 54 || this.size % 9 != 0) {
            this.size = 27;
        }
        if ((configurationSection = this.dhy.getConfigurationSection("filler")) != null) {
            this.dhB = configurationSection.getBoolean("enabled", true);
            string = configurationSection.getString("material", "GRAY_STAINED_GLASS_PANE");
            try {
                this.dhz = Material.valueOf((String)string.toUpperCase());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.dhz = Material.GRAY_STAINED_GLASS_PANE;
            }
            this.dhA = this.cO(configurationSection.getString("name", " "));
        } else {
            this.dhB = true;
            this.dhz = Material.GRAY_STAINED_GLASS_PANE;
            this.dhA = " ";
        }
        this.dhC.clear();
        string = this.dhy.getConfigurationSection("items");
        if (string != null) {
            for (String string2 : string.getKeys(false)) {
                ConfigurationSection configurationSection2 = string.getConfigurationSection(string2);
                if (configurationSection2 == null) continue;
                tc tc2 = this.a(string2, configurationSection2);
                this.dhC.put(string2, tc2);
            }
        }
    }

    private tc a(String string, ConfigurationSection configurationSection) {
        Object object2;
        tc tc2 = new tc(string);
        tc2.dd(configurationSection.getInt("slot", 0));
        String string2 = configurationSection.getString("material", "STONE");
        try {
            tc2.ad(Material.valueOf((String)string2.toUpperCase()));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            tc2.ad(Material.STONE);
        }
        tc2.s0(this.cO(configurationSection.getString("name", "&fItem")));
        tc2.de(configurationSection.getInt("amount", 1));
        tc2.Y(configurationSection.getBoolean("glow", false));
        tc2.ew(configurationSection.getString("action", "none"));
        tc2.aO(configurationSection.getString("permission", null));
        tc2.ex(configurationSection.getString("sound", null));
        tc2.t((float)configurationSection.getDouble("sound-volume", 0.8));
        tc2.u((float)configurationSection.getDouble("sound-pitch", 1.1));
        tc2.df(configurationSection.getInt("custom-model-data", -1));
        List list = configurationSection.getStringList("lore");
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Object object2 : list) {
            arrayList.add(this.cO((String)object2));
        }
        tc2.n(arrayList);
        List list2 = configurationSection.getStringList("item-flags");
        object2 = new ArrayList();
        ConfigurationSection configurationSection2 = list2.iterator();
        while (configurationSection2.hasNext()) {
            String string3 = (String)configurationSection2.next();
            try {
                object2.add(ItemFlag.valueOf((String)string3.toUpperCase()));
            }
            catch (IllegalArgumentException illegalArgumentException) {}
        }
        tc2.o((List<ItemFlag>)object2);
        configurationSection2 = configurationSection.getConfigurationSection("states");
        if (configurationSection2 != null) {
            for (String string4 : configurationSection2.getKeys(false)) {
                ConfigurationSection configurationSection3 = configurationSection2.getConfigurationSection(string4);
                if (configurationSection3 == null) continue;
                tc2.b(string4, this.a(string, string4, configurationSection3));
            }
        }
        return tc2;
    }

    private td a(String string, String string2, ConfigurationSection configurationSection) {
        Object object;
        td td2 = new td();
        if (configurationSection.contains("material")) {
            object = configurationSection.getString("material", "");
            Material material = Material.matchMaterial((String)(object == null ? "" : object));
            if (material != null && material.isItem()) {
                td2.ad(material);
            } else {
                this.dhv.getLogger().warning("Invalid material in " + this.dhw + ".yml at items." + string + ".states." + string2 + ".material; using the base material.");
            }
        }
        if (configurationSection.contains("name")) {
            td2.s0(this.cO(configurationSection.getString("name", "")));
        }
        if (configurationSection.contains("lore")) {
            object = new ArrayList();
            for (String string3 : configurationSection.getStringList("lore")) {
                object.add(this.cO(string3));
            }
            td2.n((List<String>)object);
        }
        if (configurationSection.contains("amount")) {
            td2.c(configurationSection.getInt("amount", 1));
        }
        if (configurationSection.contains("glow")) {
            td2.e(configurationSection.getBoolean("glow"));
        }
        if (configurationSection.contains("custom-model-data")) {
            td2.d(configurationSection.getInt("custom-model-data", -1));
        }
        if (configurationSection.contains("item-flags")) {
            object = new ArrayList<ItemFlag>();
            for (String string3 : configurationSection.getStringList("item-flags")) {
                try {
                    object.add((ItemFlag)ItemFlag.valueOf((String)string3.toUpperCase(Locale.ROOT)));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    this.dhv.getLogger().warning("Invalid item flag in " + this.dhw + ".yml at items." + string + ".states." + string2 + ": " + string3);
                }
            }
            td2.o((List<ItemFlag>)object);
        }
        return td2;
    }

    public void save() {
        this.dhy.set("title", (Object)this.eg(this.title));
        this.dhy.set("size", (Object)this.size);
        this.dhy.set("filler.enabled", (Object)this.dhB);
        this.dhy.set("filler.material", (Object)this.dhz.name());
        this.dhy.set("filler.name", (Object)this.eg(this.dhA));
        this.dhy.set("items", null);
        for (Map.Entry<String, tc> entry : this.dhC.entrySet()) {
            String string = entry.getKey();
            tc tc2 = entry.getValue();
            String string2 = "items." + string;
            this.dhy.set(string2 + ".slot", (Object)tc2.Mp());
            this.dhy.set(string2 + ".material", (Object)tc2.Mq().name());
            this.dhy.set(string2 + ".name", (Object)this.eg(tc2.jx()));
            this.dhy.set(string2 + ".amount", (Object)tc2.Ms());
            this.dhy.set(string2 + ".glow", (Object)tc2.Mt());
            this.dhy.set(string2 + ".action", (Object)tc2.Mu());
            if (tc2.Mv() != null) {
                this.dhy.set(string2 + ".permission", (Object)tc2.Mv());
            }
            if (tc2.Mw() != null) {
                this.dhy.set(string2 + ".sound", (Object)tc2.Mw());
                this.dhy.set(string2 + ".sound-volume", (Object)Float.valueOf(tc2.Mx()));
                this.dhy.set(string2 + ".sound-pitch", (Object)Float.valueOf(tc2.My()));
            }
            if (tc2.Mz() > 0) {
                this.dhy.set(string2 + ".custom-model-data", (Object)tc2.Mz());
            }
            ArrayList<String> arrayList = new ArrayList<String>();
            for (String string3 : tc2.Mr()) {
                arrayList.add(this.eg(string3));
            }
            this.dhy.set(string2 + ".lore", arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (ItemFlag itemFlag : tc2.MA()) {
                arrayList2.add(itemFlag.name());
            }
            if (!arrayList2.isEmpty()) {
                this.dhy.set(string2 + ".item-flags", (Object)arrayList2);
            }
            for (Map.Entry<String, td> entry2 : tc2.MC().entrySet()) {
                this.a(string2 + ".states." + entry2.getKey(), entry2.getValue());
            }
        }
        try {
            this.dhy.save(this.dhx);
        }
        catch (IOException iOException) {
            this.dhv.getLogger().severe("Failed to save GUI config: " + this.dhw);
            iOException.printStackTrace();
        }
    }

    private void a(String string, td td2) {
        ArrayList<String> arrayList;
        if (this.dhy.getConfigurationSection(string) == null) {
            this.dhy.createSection(string);
        }
        if (td2.Mq() != null) {
            this.dhy.set(string + ".material", (Object)td2.Mq().name());
        }
        if (td2.jx() != null) {
            this.dhy.set(string + ".name", (Object)this.eg(td2.jx()));
        }
        if (td2.Mr() != null) {
            arrayList = new ArrayList<String>();
            for (String string2 : td2.Mr()) {
                arrayList.add(this.eg(string2));
            }
            this.dhy.set(string + ".lore", arrayList);
        }
        if (td2.MF() != null) {
            this.dhy.set(string + ".amount", (Object)td2.MF());
        }
        if (td2.MG() != null) {
            this.dhy.set(string + ".glow", (Object)td2.MG());
        }
        if (td2.MH() != null) {
            this.dhy.set(string + ".custom-model-data", (Object)td2.MH());
        }
        if (td2.MA() != null) {
            arrayList = new ArrayList();
            for (ItemFlag itemFlag : td2.MA()) {
                arrayList.add(itemFlag.name());
            }
            this.dhy.set(string + ".item-flags", arrayList);
        }
    }

    public ItemStack b(tc tc2) {
        return this.a(tc2, null);
    }

    public ItemStack a(tc tc2, Map<String, String> map) {
        return this.a(tc2, null, map);
    }

    public ItemStack a(tc tc2, String string, Map<String, String> map) {
        ItemStack itemStack = new ItemStack((tc2 = tc2.et(string)).Mq(), tc2.Ms());
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            String string2 = tc2.jx();
            List<String> list = new ArrayList<String>(tc2.Mr());
            if (map != null) {
                for (Map.Entry<String, String> itemFlag : map.entrySet()) {
                    string2 = string2.replace(itemFlag.getKey(), itemFlag.getValue());
                }
                list = sV.a(list, map);
            }
            itemMeta.setDisplayName(string2);
            itemMeta.setLore(list);
            ti.b(itemMeta);
            if (tc2.Mt()) {
                itemMeta.addEnchant(Enchantment.UNBREAKING, 1, true);
                itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
            }
            for (ItemFlag itemFlag : tc2.MA()) {
                itemMeta.addItemFlags(new ItemFlag[]{itemFlag});
            }
            if (tc2.Mz() > 0) {
                itemMeta.setCustomModelData(Integer.valueOf(tc2.Mz()));
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    static List<String> a(List<String> list, Map<String, String> map) {
        if (list == null || list.isEmpty() || map == null || map.isEmpty()) {
            return list == null ? new ArrayList<String>() : new ArrayList<String>(list);
        }
        ArrayList<String> arrayList = new ArrayList<String>(list.size());
        for (String string : list) {
            String string2 = string == null ? "" : string;
            boolean bl2 = false;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!string2.contains(entry.getKey())) continue;
                bl2 = true;
                string2 = string2.replace(entry.getKey(), Objects.toString(entry.getValue(), ""));
            }
            if (bl2 && wc.K(string2).isBlank()) continue;
            arrayList.add(string2);
        }
        return arrayList;
    }

    public ItemStack LD() {
        ItemStack itemStack = new ItemStack(this.dhz);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(this.dhA);
            ti.c(itemMeta);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public void LE() {
        boolean bl2;
        if (this.dhx.exists() && !(bl2 = this.dhx.delete())) {
            this.dhv.getLogger().warning("Could not delete config file: " + this.dhx.getName());
        }
        this.rJ();
    }

    public String LF() {
        return this.dhw;
    }

    public String getTitle() {
        return this.title;
    }

    public int getSize() {
        return this.size;
    }

    public Material LG() {
        return this.dhz;
    }

    public String LH() {
        return this.dhA;
    }

    public boolean LI() {
        return this.dhB;
    }

    public Map<String, tc> LJ() {
        return this.dhC;
    }

    public FileConfiguration LK() {
        return this.dhy;
    }

    public File LL() {
        return this.dhx;
    }

    public tc ee(String string) {
        return this.dhC.get(string);
    }

    public tc cZ(int n2) {
        for (tc tc2 : this.dhC.values()) {
            if (tc2.Mp() != n2) continue;
            return tc2;
        }
        return null;
    }

    public void j(String string, int n2) {
        tc tc2 = this.dhC.get(string);
        if (tc2 != null) {
            tc2.dd(n2);
        }
    }

    public boolean da(int n2) {
        return this.cZ(n2) != null;
    }

    public void setTitle(String string) {
        this.title = this.cO(string);
    }

    public void setSize(int n2) {
        this.size = n2;
    }

    public void ac(Material material) {
        this.dhz = material;
    }

    public void ef(String string) {
        this.dhA = this.cO(string);
    }

    public void X(boolean bl2) {
        this.dhB = bl2;
    }

    private String cO(String string) {
        return wc.cO(string);
    }

    private String eg(String string) {
        return wc.eg(string);
    }

    public void hs() {
        this.rJ();
    }
}

