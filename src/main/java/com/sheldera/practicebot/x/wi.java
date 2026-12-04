/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wf;
import com.sheldera.practicebot.x.wj;
import com.sheldera.practicebot.x.wl;
import com.sheldera.practicebot.x.wm;
import com.sheldera.practicebot.x.wp;
import com.sheldera.practicebot.x.wq;
import com.sheldera.practicebot.x.ws;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public abstract class wi {
    protected final wm dKk;
    protected final Path dKl;
    private final Set<String> dKm = new LinkedHashSet<String>();
    private ws dKn;
    private final Map<String, wj> dKo = new HashMap<String, wj>();

    @Deprecated
    protected wi(wp wp2, Path path) {
        this.dKk = new wm(Objects.requireNonNull(wp2, "logAdapter"));
        this.dKl = Objects.requireNonNull(path, "dataDirectory").toAbsolutePath().resolve("lib");
    }

    protected wi(wp wp2, Path path, String string) {
        this.dKk = new wm(Objects.requireNonNull(wp2, "logAdapter"));
        this.dKl = Objects.requireNonNull(path, "dataDirectory").toAbsolutePath().resolve(Objects.requireNonNull(string, "directoryName"));
    }

    protected abstract void e(Path var1);

    protected void a(wf wf2, Path path) {
        String string2 = wf2.Ry();
        wj wj2 = string2 != null ? this.dKo.computeIfAbsent(string2, string -> new wj(new URL[0])) : new wj(new URL[0]);
        wj2.f(path);
    }

    public wj fL(String string) {
        return this.dKo.get(string);
    }

    public wl RL() {
        return this.dKk.RU();
    }

    public void a(wl wl2) {
        this.dKk.b(wl2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Collection<String> Rx() {
        LinkedList<String> linkedList;
        Set<String> set = this.dKm;
        synchronized (set) {
            linkedList = new LinkedList<String>(this.dKm);
        }
        return Collections.unmodifiableList(linkedList);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void fM(String string) {
        String string2 = Objects.requireNonNull(string, "url").endsWith("/") ? string : string + '/';
        Set<String> set = this.dKm;
        synchronized (set) {
            this.dKm.add(string2);
        }
    }

    public void RM() {
        this.fM(Paths.get(System.getProperty("user.home"), new String[0]).resolve(".m2/repository").toUri().toString());
    }

    public void RN() {
        this.fM("https://repo1.maven.org/maven2/");
    }

    public void RO() {
        this.fM("https://oss.sonatype.org/content/groups/public/");
    }

    public void RP() {
        this.fM("https://jcenter.bintray.com/");
    }

    public void RQ() {
        this.fM("https://jitpack.io/");
    }

    public Collection<String> a(wf wf2) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>(Objects.requireNonNull(wf2, "library").Rw());
        for (String string : wf2.Rx()) {
            linkedHashSet.add(string + wf2.ol());
        }
        for (String string : this.Rx()) {
            linkedHashSet.add(string + wf2.ol());
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private byte[] fN(String string) {
        try {
            URLConnection uRLConnection = new URL(Objects.requireNonNull(string, "url")).openConnection();
            uRLConnection.setConnectTimeout(5000);
            uRLConnection.setReadTimeout(5000);
            uRLConnection.setRequestProperty("User-Agent", "libby/1.1.5");
            InputStream inputStream = uRLConnection.getInputStream();
            try {
                byte[] byArray2 = new byte[8192];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    int n2;
                    while ((n2 = inputStream.read(byArray2)) != -1) {
                        byteArrayOutputStream.write(byArray2, 0, n2);
                    }
                }
                catch (SocketTimeoutException socketTimeoutException) {
                    this.dKk.eP("Download timed out: " + uRLConnection.getURL());
                    byte[] byArray3 = null;
                    if (inputStream == null) return byArray3;
                    inputStream.close();
                    return byArray3;
                }
                this.dKk.fR("Downloaded library " + uRLConnection.getURL());
                byte[] byArray = byteArrayOutputStream.toByteArray();
                return byArray;
            }
            finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    }
                    catch (Throwable throwable2) {
                        Throwable throwable;
                        throwable.addSuppressed(throwable2);
                    }
                }
            }
        }
        catch (MalformedURLException malformedURLException) {
            throw new IllegalArgumentException(malformedURLException);
        }
        catch (IOException iOException) {
            if (iOException instanceof FileNotFoundException) {
                this.dKk.fQ("File not found: " + string);
                return null;
            }
            if (iOException instanceof SocketTimeoutException) {
                this.dKk.fQ("Connect timed out: " + string);
                return null;
            }
            if (iOException instanceof UnknownHostException) {
                this.dKk.fQ("Unknown host: " + string);
                return null;
            }
            this.dKk.c("Unexpected IOException", iOException);
            return null;
        }
    }

    public Path b(wf wf2) {
        Path path = this.dKl.resolve(Objects.requireNonNull(wf2, "library").ol());
        if (Files.exists(path, new LinkOption[0])) {
            return path;
        }
        Collection<String> collection = this.a(wf2);
        if (collection.isEmpty()) {
            throw new RuntimeException("Library '" + wf2 + "' couldn't be resolved, add a repository");
        }
        MessageDigest messageDigest = null;
        if (wf2.RE()) {
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
            }
            catch (NoSuchAlgorithmException noSuchAlgorithmException) {
                throw new RuntimeException(noSuchAlgorithmException);
            }
        }
        Path path2 = path.resolveSibling(path.getFileName() + ".tmp");
        path2.toFile().deleteOnExit();
        try {
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            for (String string : collection) {
                Object object;
                byte[] byArray = this.fN(string);
                if (byArray == null) continue;
                if (messageDigest != null && !Arrays.equals(object = messageDigest.digest(byArray), wf2.RD())) {
                    this.dKk.eP("*** INVALID CHECKSUM ***");
                    this.dKk.eP(" Library :  " + wf2);
                    this.dKk.eP(" URL :  " + string);
                    this.dKk.eP(" Expected :  " + Base64.getEncoder().encodeToString(wf2.RD()));
                    this.dKk.eP(" Actual :  " + Base64.getEncoder().encodeToString((byte[])object));
                    continue;
                }
                Files.write(path2, byArray, new OpenOption[0]);
                Files.move(path2, path, new CopyOption[0]);
                object = path;
                return object;
            }
        }
        catch (IOException iOException) {
            throw new UncheckedIOException(iOException);
        }
        finally {
            try {
                Files.deleteIfExists(path2);
            }
            catch (IOException iOException) {}
        }
        throw new RuntimeException("Failed to download library '" + wf2 + "'");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Path a(Path path, String string, Collection<wq> collection) {
        Objects.requireNonNull(path, "in");
        Objects.requireNonNull(string, "out");
        Objects.requireNonNull(collection, "relocations");
        Path path2 = this.dKl.resolve(string);
        if (Files.exists(path2, new LinkOption[0])) {
            return path2;
        }
        Path path3 = path2.resolveSibling(path2.getFileName() + ".tmp");
        path3.toFile().deleteOnExit();
        Object object = this;
        synchronized (object) {
            if (this.dKn == null) {
                this.dKn = new ws(this);
            }
        }
        try {
            this.dKn.a(path, path3, collection);
            Files.move(path3, path2, new CopyOption[0]);
            this.dKk.fR("Relocations applied to " + this.dKl.getParent().relativize(path));
            object = path2;
            return object;
        }
        catch (IOException iOException) {
            throw new UncheckedIOException(iOException);
        }
        finally {
            try {
                Files.deleteIfExists(path3);
            }
            catch (IOException iOException) {}
        }
    }

    public void c(wf wf2) {
        Path path = this.b(Objects.requireNonNull(wf2, "library"));
        if (wf2.RG()) {
            path = this.a(path, wf2.RH(), wf2.RF());
        }
        if (wf2.RI()) {
            this.a(wf2, path);
        } else {
            this.e(path);
        }
    }
}

