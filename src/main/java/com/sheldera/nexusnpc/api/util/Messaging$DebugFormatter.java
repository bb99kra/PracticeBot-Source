/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.practicebot.x.nL;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

class Messaging$DebugFormatter
extends Formatter {
    private final SimpleDateFormat aKX = new SimpleDateFormat(aKY);
    private static final /* synthetic */ String aKY;
    private static final /* synthetic */ String aKZ;
    private static final /* synthetic */ String aLa;

    Messaging$DebugFormatter() {
    }

    @Override
    public String format(LogRecord logRecord) {
        Throwable throwable = logRecord.getThrown();
        String string = this.aKX.format(logRecord.getMillis());
        string = string + aKZ + logRecord.getLevel().getName().toUpperCase(Locale.ROOT) + aLa;
        string = string + logRecord.getMessage() + '\n';
        if (throwable != null) {
            StringWriter stringWriter = new StringWriter();
            throwable.printStackTrace(new PrintWriter(stringWriter));
            return string + stringWriter;
        }
        return string;
    }

    static {
        aKY = nL.h("bEsvY0ffh9zufSotxq1WR2JpGyE=", -1547260059);
        aKZ = nL.h("1g==", 1388486826);
        aLa = nL.h("m4M=", 1295168778);
    }
}

