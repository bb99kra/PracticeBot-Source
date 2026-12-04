/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

public class gv {
    private final YamlConfiguration aUc;
    private final File aUd;
    static boolean aUe;
    private static final /* synthetic */ String aUf;
    private static final /* synthetic */ String aUg;
    private static final /* synthetic */ String aUh;
    private static final /* synthetic */ String aUi;
    private static final /* synthetic */ String aUj;
    private static final /* synthetic */ String aUk;
    private static final /* synthetic */ String aUl;

    public gv(File file) {
        File file2 = new File(file, aUf);
        if (!file2.exists() && !file2.mkdirs()) {
            throw new IllegalStateException(aUg);
        }
        this.aUd = new File(file2, aUh);
        this.e(new File(file, aUi));
        this.aUc = YamlConfiguration.loadConfiguration((File)this.aUd);
        this.aUc.options().header(aUj);
        for (gw gw2 : gw.values()) {
            gw2.migrateLegacyPath(this.aUc);
            if (!this.aUc.contains(gw2.path)) {
                gw2.setAtKey(this.aUc);
                continue;
            }
            gw2.loadFromKey(this.aUc);
        }
        gv.b((ConfigurationSection)this.aUc);
        this.pv();
        this.save();
    }

    private void e(File file) {
        if (this.aUd.exists() || !file.exists()) {
            return;
        }
        try {
            Files.move(file.toPath(), this.aUd.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
        catch (IOException iOException) {
            try {
                Files.copy(file.toPath(), this.aUd.toPath(), StandardCopyOption.REPLACE_EXISTING);
                Files.delete(file.toPath());
            }
            catch (IOException iOException2) {
                iOException.addSuppressed(iOException2);
                throw new IllegalStateException(aUk, iOException);
            }
        }
    }

    public void hs() {
        try {
            this.aUc.load(this.aUd);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        for (gw gw2 : gw.values()) {
            gw2.migrateLegacyPath(this.aUc);
            if (!this.aUc.contains(gw2.path)) {
                gw2.setAtKey(this.aUc);
                continue;
            }
            gw2.loadFromKey(this.aUc);
        }
        gv.b((ConfigurationSection)this.aUc);
        this.pv();
        this.save();
    }

    private static void b(ConfigurationSection configurationSection) {
        for (String string : Lists.newArrayList((Iterable)configurationSection.getKeys(false))) {
            ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection(string);
            if (configurationSection2 == null) continue;
            gv.b(configurationSection2);
            if (!configurationSection2.getKeys(false).isEmpty()) continue;
            configurationSection.set(string, null);
        }
    }

    public void save() {
        try {
            this.aUc.save(this.aUd);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void pv() {
        File file = null;
        if (!gw.DEBUG_FILE.asString().isEmpty()) {
            file = new File(NexusCoreAPI.im().getDataFolder(), gw.DEBUG_FILE.asString());
        }
        Messaging.a(file, gw.DEBUG_MODE.asBoolean(), gw.RESET_FORMATTING_ON_COLOR_CHANGE.asBoolean(), gw.MESSAGE_COLOUR.asString(), gw.HIGHLIGHT_COLOUR.asString(), gw.ERROR_COLOUR.asString(), lc::sendComponent);
    }

    static {
        aUf = nL.h("F1ZWFWey4Q==", -1804308489);
        aUg = nL.h("qD25bFY8rrDuIeltroy7Ltr9cPW4QtgAAL0SyGJzUZYcZNR6ipKGBx7QN1miYVNdojMwf98n", 1633125111);
        aUh = nL.h("N4xrfrD8uL8WNA==", 1297563212);
        aUi = nL.h("pfiawgexDH81Kw==", -848685703);
        aUj = nL.h("nUAOO2t9aU8EPBmK36cdr08TfsISNLXzVgaw48pBL7/d2VXPbZmS8O2BF9A4WRsKl9SGnrFPCY/Ge25GvX3nDtxq4Jk1SXEuEDCsZMi2", -488683057);
        aUk = nL.h("yGLYga+OeSK8ivKF/EsEeFk8ZzF3TDOvchrHa9vvr0Ni/SVN8Se1S5U5Q4P3p3Q=", -399399367);
        aUl = nL.h("07/Kx6ul23pDeY8=", -719055911);
        aUe = true;
        try {
            ConfigurationSection.class.getMethod(aUl, String.class, List.class);
        }
        catch (NoSuchMethodException | SecurityException exception) {
            aUe = false;
        }
    }
}

