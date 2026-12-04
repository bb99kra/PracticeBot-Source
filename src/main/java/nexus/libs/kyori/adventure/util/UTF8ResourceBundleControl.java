/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.util;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

@Deprecated
public final class UTF8ResourceBundleControl
extends ResourceBundle.Control {
    private static final UTF8ResourceBundleControl INSTANCE = new UTF8ResourceBundleControl();

    @Deprecated
    public static ResourceBundle.Control get() {
        return INSTANCE;
    }

    @Deprecated
    public static ResourceBundle.Control utf8ResourceBundleControl() {
        return INSTANCE;
    }

    @Override
    public ResourceBundle newBundle(String string, Locale locale, String string2, ClassLoader classLoader, boolean bl2) {
        if (string2.equals("java.properties")) {
            Object object;
            Object object2;
            String string3 = this.toBundleName(string, locale);
            String string4 = this.toResourceName(string3, "properties");
            InputStream inputStream = null;
            if (bl2) {
                object2 = classLoader.getResource(string4);
                if (object2 != null && (object = ((URL)object2).openConnection()) != null) {
                    ((URLConnection)object).setUseCaches(false);
                    inputStream = ((URLConnection)object).getInputStream();
                }
            } else {
                inputStream = classLoader.getResourceAsStream(string4);
            }
            if (inputStream != null) {
                object2 = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
                try {
                    object = new PropertyResourceBundle((Reader)object2);
                    return object;
                }
                finally {
                    ((InputStreamReader)object2).close();
                }
            }
            return null;
        }
        return super.newBundle(string, locale, string2, classLoader, bl2);
    }
}

