/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.io.BaseEncoding
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.event.Event
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.util.io.BukkitObjectInputStream
 *  org.bukkit.util.io.BukkitObjectOutputStream
 */
package com.sheldera.nexusnpc.api.util;

import com.google.common.base.Joiner;
import com.google.common.io.BaseEncoding;
import com.sheldera.nexusnpc.api.event.NexusDeserialiseMetaEvent;
import com.sheldera.nexusnpc.api.event.NexusSerialiseMetaEvent;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;

public class ItemStorage {
    private static boolean aID;
    private static final /* synthetic */ String aIE;
    private static final /* synthetic */ String aIF;
    private static final /* synthetic */ String aIG;
    private static final /* synthetic */ String aIH;
    private static final /* synthetic */ String aII;
    private static final /* synthetic */ String aIJ;
    private static final /* synthetic */ String aIK;
    private static final /* synthetic */ String aIL;
    private static final /* synthetic */ String aIM;
    private static final /* synthetic */ String aIN;
    private static final /* synthetic */ String aIO;
    private static final /* synthetic */ String aIP;
    private static final /* synthetic */ String aIQ;
    private static final /* synthetic */ String aIR;
    private static final /* synthetic */ String aIS;
    private static final /* synthetic */ String aIT;
    private static final /* synthetic */ String aIU;
    private static final /* synthetic */ String aIV;
    private static final /* synthetic */ String aIW;
    private static final /* synthetic */ String aIX;
    private static final /* synthetic */ String aIY;
    private static final /* synthetic */ String aIZ;

    private static void a(DataKey dataKey, ItemStack itemStack, List<String> list, String string) {
        if (dataKey.A(aIE)) {
            dataKey = dataKey.z1(aIE);
        }
        byte[] byArray = BaseEncoding.base64().decode((CharSequence)dataKey.getString(""));
        try {
            BukkitObjectInputStream bukkitObjectInputStream = new BukkitObjectInputStream((InputStream)new ByteArrayInputStream(byArray));
            ItemMeta itemMeta = (ItemMeta)bukkitObjectInputStream.readObject();
            if (list != null) {
                itemMeta.setLore(list);
            }
            if (string != null) {
                itemMeta.setDisplayName(string);
            }
            itemStack.setItemMeta(itemMeta);
            Bukkit.getPluginManager().callEvent((Event)new NexusDeserialiseMetaEvent(dataKey, itemStack));
            return;
        }
        catch (IOException | ClassNotFoundException exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static ItemStack u(DataKey dataKey) {
        String string;
        Material material = null;
        if (dataKey.A(aIF) && SpigotUtil.oG()) {
            string = new NamespacedKey(dataKey.getString(aIG, aIH), dataKey.getString(aIF).toLowerCase(Locale.ROOT));
            material = Material.getMaterial((String)string.getKey().toUpperCase(Locale.ROOT), (boolean)false);
        } else {
            string = dataKey.getString(aII, dataKey.getString(aIJ));
            if (string == null || string.length() == 0) {
                return null;
            }
            if (aID) {
                material = (Material)Registry.MATERIAL.get(SpigotUtil.U(string));
            } else {
                Material material2 = material = SpigotUtil.oG() ? Material.getMaterial((String)string, (boolean)false) : Material.matchMaterial((String)string);
            }
        }
        if (material == null || material == Material.AIR) {
            return null;
        }
        string = new ItemStack(material, dataKey.getInt(aIK), (short)dataKey.getInt(aIL, dataKey.getInt(aIM, 0)));
        if (dataKey.A(aIN) && string.getData() != null) {
            string.getData().setData((byte)dataKey.getInt(aIN));
        }
        if (dataKey.A(aIO)) {
            List<String> list = null;
            String string2 = null;
            if (dataKey.A(aIP) && dataKey.getBoolean(aIQ, false)) {
                list = Messaging.I(dataKey.getString(aIR));
                string2 = dataKey.getString(aIS);
                dataKey.setBoolean(aIQ, false);
            }
            ItemStorage.a(dataKey.z1(aIO), (ItemStack)string, list, string2);
        }
        return string;
    }

    public static void a(DataKey dataKey, ItemStack itemStack) {
        if (itemStack == null) {
            itemStack = new ItemStack(Material.AIR);
        }
        if (SpigotUtil.oG()) {
            dataKey.setString(aII, itemStack.getType().getKey().getNamespace().equals(aIH) ? itemStack.getType().getKey().getKey() : itemStack.getType().getKey().toString());
        } else {
            dataKey.setString(aII, itemStack.getType().name());
        }
        dataKey.setInt(aIK, itemStack.getAmount());
        if (itemStack.getDurability() != 0) {
            dataKey.setInt(aIL, itemStack.getDurability());
        } else {
            dataKey.B(aIL);
        }
        if (!SpigotUtil.oG() && itemStack.getData() != null) {
            dataKey.setInt(aIN, itemStack.getData().getData());
        } else {
            dataKey.B(aIN);
        }
        if (itemStack.hasItemMeta()) {
            ItemMeta itemMeta = itemStack.getItemMeta();
            dataKey.B(aIT);
            dataKey.B(aIU);
            if (itemMeta.hasDisplayName()) {
                dataKey.setString(aIS, itemMeta.getDisplayName());
                dataKey.setBoolean(aIQ, false);
            } else {
                dataKey.B(aIS);
            }
            if (itemMeta.hasLore()) {
                dataKey.setString(aIR, Joiner.on((String)aIV).join((Iterable)itemMeta.getLore()));
                dataKey.setBoolean(aIQ, false);
            } else {
                dataKey.B(aIR);
            }
            ItemStorage.a(dataKey.z1(aIO), itemStack.getType(), itemMeta);
        } else {
            dataKey.B(aIO);
        }
        dataKey.B(aIW);
    }

    private static void a(DataKey dataKey, Material material, ItemMeta itemMeta) {
        Object object;
        dataKey.B("");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            object = new BukkitObjectOutputStream((OutputStream)byteArrayOutputStream2);
            object.writeObject((Object)itemMeta);
            object = new BukkitObjectOutputStream((OutputStream)byteArrayOutputStream);
            object.writeObject((Object)Bukkit.getItemFactory().getItemMeta(material));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        catch (NullPointerException nullPointerException) {
            Messaging.f(aIX);
            nullPointerException.printStackTrace();
            return;
        }
        object = BaseEncoding.base64().encode(byteArrayOutputStream.toByteArray());
        String string = BaseEncoding.base64().encode(byteArrayOutputStream2.toByteArray());
        if (((String)object).equals(string)) {
            return;
        }
        dataKey.setString("", string);
        Bukkit.getPluginManager().callEvent((Event)new NexusSerialiseMetaEvent(dataKey, itemMeta));
    }

    static {
        aIE = nL.h("q62n/tWrCYIiea7e", 1933331428);
        aIF = nL.h("SuM5pfN4liE=", 381782004);
        aIG = nL.h("BkAyiTiyOVE0kF21I5w=", 250553900);
        aIH = nL.h("zl7YCJXsT/XV", 1713239718);
        aII = nL.h("YmNbIw==", -189420026);
        aIJ = nL.h("ogg=", 1204391744);
        aIK = nL.h("x1OSAu2H", -1589712446);
        aIL = nL.h("H6KoMk6v/3PDAg==", -571174628);
        aIM = nL.h("v/8Wog==", -165428420);
        aIN = nL.h("WflOa1s=", -304193614);
        aIO = nL.h("G/6vSA==", -1700865050);
        aIP = nL.h("glOr3ZNpULmGuuiwkpbMsCNNow==", -1182402211);
        aIQ = nL.h("Vt37jyis4Q/DMY0puLs8psIRTmLNWFiCPbU=", -1373396654);
        aIR = nL.h("PbwR5cewI/N+EFcMrfdamtwrlVLnMIfl", 85456011);
        aIS = nL.h("JiHOZDAv4/2xF57x2DHcQ6xZJSYd4jx0ED3xebS/ZF0=", 234319658);
        aIT = nL.h("aN3Z+Maj+H5Ld8o=", 1111327342);
        aIU = nL.h("WwWyPA==", 80114361);
        aIV = nL.h("hokalQ==", 36084049);
        aIW = nL.h("d9ail+WoVNvLGocv", -1284659809);
        aIX = nL.h("JC2gtUm6riDhmLcPxD93auxPmdNSto0hkUh2ICNdShu7bByWcX1oWHLPMpAD3wsK4ng=", 1472017467);
        aIY = nL.h("4/GclDZos8YuPyhyd/egk8GF1A==", -921689962);
        aIZ = nL.h("uW/1C3vmY1s=", -2072133469);
        aID = true;
        try {
            Class.forName(aIY).getField(aIZ);
        }
        catch (Throwable throwable) {
            aID = false;
        }
    }
}

