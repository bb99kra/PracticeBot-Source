/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.CharStreams
 *  com.mojang.authlib.GameProfile
 *  org.json.simple.JSONObject
 *  org.json.simple.parser.JSONParser
 */
package com.sheldera.practicebot.x;

import com.google.common.io.CharStreams;
import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.nL;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class lb {
    private static final ExecutorService bJN;
    private static final /* synthetic */ String bJO;
    private static final /* synthetic */ String bJP;
    private static final /* synthetic */ String bJQ;
    private static final /* synthetic */ String bJR;
    private static final /* synthetic */ String bJS;
    private static final /* synthetic */ String bJT;
    private static final /* synthetic */ String bJU;
    private static final /* synthetic */ String bJV;
    private static final /* synthetic */ String bJW;
    private static final /* synthetic */ String bJX;
    private static final /* synthetic */ String bJY;
    private static final /* synthetic */ String bJZ;
    private static final /* synthetic */ String bKa;
    private static final /* synthetic */ String bKb;
    private static final /* synthetic */ String bKc;
    private static final /* synthetic */ String bKd;
    private static final /* synthetic */ String bKe;
    private static final /* synthetic */ String bKf;
    private static final /* synthetic */ String bKg;
    private static final /* synthetic */ String bKh;
    private static final /* synthetic */ String bKi;
    private static final /* synthetic */ String bKj;
    private static final /* synthetic */ String bKk;
    private static final /* synthetic */ String bKl;
    private static final /* synthetic */ String bKm;
    private static final /* synthetic */ String bKn;
    private static final /* synthetic */ String bKo;
    private static final /* synthetic */ String bKp;
    private static final /* synthetic */ String bKq;
    private static final /* synthetic */ String bKr;
    private static final /* synthetic */ String bKs;
    private static final /* synthetic */ String bKt;
    private static final /* synthetic */ String bKu;
    private static final /* synthetic */ String bKv;
    private static final /* synthetic */ String bKw;

    public static JSONObject a(byte[] byArray, boolean bl2) {
        return bJN.submit(() -> {
            FilterOutputStream filterOutputStream = null;
            InputStreamReader inputStreamReader = null;
            URL uRL = new URI(bKm + (bl2 ? bKn : "")).toURL();
            HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
            httpURLConnection.setRequestMethod(bKc);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty(bJQ, bJR);
            httpURLConnection.setRequestProperty(bKd, bKe);
            httpURLConnection.setRequestProperty(bKf, bKo);
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(30000);
            filterOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            ((DataOutputStream)filterOutputStream).writeBytes(bKp);
            ((DataOutputStream)filterOutputStream).writeBytes(bKq);
            ((DataOutputStream)filterOutputStream).writeBytes(bKr);
            filterOutputStream.write(byArray);
            ((DataOutputStream)filterOutputStream).writeBytes(bKs);
            ((DataOutputStream)filterOutputStream).writeBytes(bKp);
            ((DataOutputStream)filterOutputStream).writeBytes(bKt);
            if (bl2) {
                ((DataOutputStream)filterOutputStream).writeBytes(bKp);
                ((DataOutputStream)filterOutputStream).writeBytes(bKu);
                ((DataOutputStream)filterOutputStream).writeBytes(bKv);
            }
            ((DataOutputStream)filterOutputStream).writeBytes(bKw);
            ((DataOutputStream)filterOutputStream).flush();
            filterOutputStream.close();
            inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            String string = CharStreams.toString((Readable)inputStreamReader);
            if (Messaging.ow()) {
                Messaging.d(string);
            }
            if (httpURLConnection.getResponseCode() != 200) {
                JSONObject jSONObject = null;
                return jSONObject;
            }
            JSONObject jSONObject = (JSONObject)new JSONParser().parse(string);
            JSONObject jSONObject2 = (JSONObject)jSONObject.get((Object)bKl);
            httpURLConnection.disconnect();
            JSONObject jSONObject3 = jSONObject2;
            return jSONObject3;
            finally {
                if (filterOutputStream != null) {
                    try {
                        filterOutputStream.close();
                    }
                    catch (IOException iOException) {}
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    }
                    catch (IOException iOException) {}
                }
            }
        }).get();
    }

    public static JSONObject b(String string, boolean bl2) {
        return bJN.submit(() -> {
            FilterOutputStream filterOutputStream = null;
            InputStreamReader inputStreamReader = null;
            URL uRL = new URI(bKb).toURL();
            HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
            httpURLConnection.setRequestMethod(bKc);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty(bJQ, bJR);
            httpURLConnection.setRequestProperty(bKd, bKe);
            httpURLConnection.setRequestProperty(bJS, bJT);
            httpURLConnection.setRequestProperty(bKf, bJT);
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(30000);
            filterOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put((Object)bKg, (Object)string);
            jSONObject.put((Object)bKh, (Object)"");
            if (bl2) {
                jSONObject.put((Object)bKi, (Object)bKj);
            }
            ((DataOutputStream)filterOutputStream).writeBytes(jSONObject.toJSONString().replace(bKk, ""));
            filterOutputStream.close();
            inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            String string2 = CharStreams.toString((Readable)inputStreamReader);
            if (Messaging.ow()) {
                Messaging.d(string2);
            }
            if (httpURLConnection.getResponseCode() != 200) {
                JSONObject jSONObject2 = null;
                return jSONObject2;
            }
            JSONObject jSONObject3 = (JSONObject)new JSONParser().parse(string2);
            JSONObject jSONObject4 = (JSONObject)jSONObject3.get((Object)bKl);
            httpURLConnection.disconnect();
            JSONObject jSONObject5 = jSONObject4;
            return jSONObject5;
            finally {
                if (filterOutputStream != null) {
                    try {
                        filterOutputStream.close();
                    }
                    catch (IOException iOException) {}
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    }
                    catch (IOException iOException) {}
                }
            }
        }).get();
    }

    public static GameProfile c(String string, long l2) {
        return bJN.submit(() -> {
            InputStreamReader inputStreamReader = null;
            URL uRL = new URI(bJV + l2).toURL();
            HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
            httpURLConnection.setRequestMethod(bJP);
            httpURLConnection.setRequestProperty(bJQ, bJR);
            httpURLConnection.setRequestProperty(bJS, bJT);
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(20000);
            inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            String string2 = CharStreams.toString((Readable)inputStreamReader);
            if (Messaging.ow()) {
                Messaging.d(string2);
            }
            if (httpURLConnection.getResponseCode() != 200) {
                GameProfile gameProfile = null;
                return gameProfile;
            }
            JSONObject jSONObject = (JSONObject)new JSONParser().parse(string2);
            httpURLConnection.disconnect();
            String string3 = Long.toHexString(l2);
            GameProfile gameProfile = new GameProfile(UUID.fromString(bJW + string3.substring(0, 4) + bJX + string3.substring(4)), string);
            GameProfile gameProfile2 = new ln((String)jSONObject.get((Object)bJY), (String)jSONObject.get((Object)bJZ), (String)jSONObject.get((Object)bKa)).ap(gameProfile);
            return gameProfile2;
            finally {
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    }
                    catch (IOException iOException) {}
                }
            }
        }).get();
    }

    public static Long bI(String string) {
        return bJN.submit(() -> {
            InputStreamReader inputStreamReader = null;
            try {
                URL uRL = new URI(bJO + string).toURL();
                HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
                httpURLConnection.setRequestMethod(bJP);
                httpURLConnection.setRequestProperty(bJQ, bJR);
                httpURLConnection.setRequestProperty(bJS, bJT);
                httpURLConnection.setConnectTimeout(2000);
                httpURLConnection.setReadTimeout(10000);
                inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                String string2 = CharStreams.toString((Readable)inputStreamReader);
                if (Messaging.ow()) {
                    Messaging.d(string2);
                }
                if (httpURLConnection.getResponseCode() != 200) {
                    Long l2 = null;
                    return l2;
                }
                JSONObject jSONObject = (JSONObject)new JSONParser().parse(string2);
                httpURLConnection.disconnect();
                if (!jSONObject.containsKey((Object)bJU)) {
                    Long l3 = null;
                    return l3;
                }
                Long l4 = ((Number)jSONObject.get((Object)bJU)).longValue();
                return l4;
            }
            finally {
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    }
                    catch (IOException iOException) {}
                }
            }
        }).get();
    }

    static {
        bJO = nL.h("0guSeMp4QJRLjalapDtO4ql+dqRsTZei/az/Ro/hOxsReIralU4=", 1470010720);
        bJP = nL.h("WuE4", -473962753);
        bJQ = nL.h("Zpw1XNXAcsyljQ==", -1620502251);
        bJR = nL.h("kDmZlQaWPMhGqRbn", 43076061);
        bJS = nL.h("nxgKT0O3", -852593480);
        bJT = nL.h("rM83J2tGkDvoSynTeJVbbA==", 1254046833);
        bJU = nL.h("pmvsWQ==", -620653831);
        bJV = nL.h("ARj4PpCiLPJBj4R2U3peQObfWtE6OadhE9neApHlWlLE", 1307780504);
        bJW = nL.h("1e19JnbcEpPZTqV5t7P177SU0g==", 1372821211);
        bJX = nL.h("ng==", 2000133704);
        bJY = nL.h("zlqgfF5AlNrNPw==", 1100489251);
        bJZ = nL.h("edzRWwY=", 1893049408);
        bKa = nL.h("yvCpw51Dald0", 1133680078);
        bKb = nL.h("jIW7B/dAj7+AOzsybRN5AyeG9W1m21ijRNhQ7N05ULKVZ+9G0Q==", 1530522832);
        bKc = nL.h("mOE3Ug==", -1858130246);
        bKd = nL.h("3ao64uKRjh9Y/i4fRA==", -683800754);
        bKe = nL.h("a6huXtcGZxs=", 1278072315);
        bKf = nL.h("bViZq4J/TaqjtKzC", 1906308707);
        bKg = nL.h("syww", -1228561299);
        bKh = nL.h("OgS3fg==", 1659688408);
        bKi = nL.h("lKF1IZ8ntg==", 2016568028);
        bKj = nL.h("sDcXng==", 1825806156);
        bKk = nL.h("+g==", 1674379784);
        bKl = nL.h("iDMr6Q==", -1999517849);
        bKm = nL.h("q7cawuxsa//ypKR6fU+dN+ks+Er1/ONLutLGNlwWcz4tVdCwo1/Y6A==", -1045331994);
        bKn = nL.h("TmOe+5jvmHKCC0k=", 1356106470);
        bKo = nL.h("zCeQOPLD4SI087TEisOKp/j2WyzF2MAFzHFmfkvxD7IMKA==", 2009928538);
        bKp = nL.h("99wMDXFtrmp1", 732045093);
        bKq = nL.h("KvKXInn25FHGS1srDv0LrLhwEGOGglQXHXMBECWkQwp1/8Z9NGlS/hMMGz/d1kCi7IVikC5NnGFHB7C7yfiecoIG", 736885672);
        bKr = nL.h("PdlO+7/ImYSFPm0yQIPzLvMr/cSNFJKmlY5k", 2041053206);
        bKs = nL.h("1NQ=", -922874880);
        bKt = nL.h("NO1eVKt0Xrtcumb7M6sWTrKc+4zMxSylcNaCAC/FbcI6rotqzALbLu79lq1r1Cb/LfM=", -846788884);
        bKu = nL.h("1d9cBocijza/vjUZL3EA+Bjcbjs6/KG3GM5mUeLE+oMDPoXNneqgb7pCoHNp8W/YQ0ll", -14023051);
        bKv = nL.h("Zi2pXUyj", 538026153);
        bKw = nL.h("zkC0PvOWcuCvFWQ=", 518020877);
        bJN = Executors.newSingleThreadExecutor();
    }
}

