package com.sheldera.practicebot.x;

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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public abstract class wi {
   protected final wm dKk;
   protected final Path dKl;
   private final Set<String> dKm = new LinkedHashSet<>();
   private ws dKn;
   private final Map<String, wj> dKo = new HashMap<>();

   @Deprecated
   protected wi(wp var1, Path var2) {
      this.dKk = new wm(Objects.requireNonNull(var1, "logAdapter"));
      this.dKl = Objects.requireNonNull(var2, "dataDirectory").toAbsolutePath().resolve("lib");
   }

   protected wi(wp var1, Path var2, String var3) {
      this.dKk = new wm(Objects.requireNonNull(var1, "logAdapter"));
      this.dKl = Objects.requireNonNull(var2, "dataDirectory").toAbsolutePath().resolve(Objects.requireNonNull(var3, "directoryName"));
   }

   protected abstract void e(Path var1);

   protected void a(wf var1, Path var2) {
      String var4 = var1.Ry();
      wj var3;
      if (var4 != null) {
         var3 = this.dKo.computeIfAbsent(var4, var0 -> new wj());
      } else {
         var3 = new wj();
      }

      var3.f(var2);
   }

   public wj fL(String var1) {
      return this.dKo.get(var1);
   }

   public wl RL() {
      return this.dKk.RU();
   }

   public void a(wl var1) {
      this.dKk.b(var1);
   }

   public Collection<String> Rx() {
      LinkedList var1;
      synchronized (this.dKm) {
         var1 = new LinkedList<>(this.dKm);
      }

      return Collections.unmodifiableList(var1);
   }

   public void fM(String var1) {
      String var2 = Objects.requireNonNull(var1, "url").endsWith("/") ? var1 : var1 + '/';
      synchronized (this.dKm) {
         this.dKm.add(var2);
      }
   }

   public void RM() {
      this.fM(Paths.get(System.getProperty("user.home")).resolve(".m2/repository").toUri().toString());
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

   public Collection<String> a(wf var1) {
      LinkedHashSet var2 = new LinkedHashSet<>(Objects.requireNonNull(var1, "library").Rw());

      for (String var4 : var1.Rx()) {
         var2.add(var4 + var1.ol());
      }

      for (String var6 : this.Rx()) {
         var2.add(var6 + var1.ol());
      }

      return Collections.unmodifiableSet(var2);
   }

   private byte[] fN(String var1) {
      try {
         URLConnection var2 = new URL(Objects.requireNonNull(var1, "url")).openConnection();
         var2.setConnectTimeout(5000);
         var2.setReadTimeout(5000);
         var2.setRequestProperty("User-Agent", "libby/1.1.5");
         InputStream var3 = var2.getInputStream();

         byte[] var7;
         label72: {
            Object var8;
            try {
               label73: {
                  byte[] var5 = new byte[8192];
                  ByteArrayOutputStream var6 = new ByteArrayOutputStream();

                  int var4;
                  try {
                     while ((var4 = var3.read(var5)) != -1) {
                        var6.write(var5, 0, var4);
                     }
                  } catch (SocketTimeoutException var10) {
                     this.dKk.eP("Download timed out: " + var2.getURL());
                     var8 = null;
                     break label73;
                  }

                  this.dKk.fR("Downloaded library " + var2.getURL());
                  var7 = var6.toByteArray();
                  break label72;
               }
            } catch (Throwable var11) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var9) {
                     var11.addSuppressed(var9);
                  }
               }

               throw var11;
            }

            if (var3 != null) {
               var3.close();
            }

            return (byte[])var8;
         }

         if (var3 != null) {
            var3.close();
         }

         return var7;
      } catch (MalformedURLException var12) {
         throw new IllegalArgumentException(var12);
      } catch (IOException var13) {
         if (var13 instanceof FileNotFoundException) {
            this.dKk.fQ("File not found: " + var1);
         } else if (var13 instanceof SocketTimeoutException) {
            this.dKk.fQ("Connect timed out: " + var1);
         } else if (var13 instanceof UnknownHostException) {
            this.dKk.fQ("Unknown host: " + var1);
         } else {
            this.dKk.c("Unexpected IOException", var13);
         }

         return null;
      }
   }

   public Path b(wf var1) {
      Path var2 = this.dKl.resolve(Objects.requireNonNull(var1, "library").ol());
      if (Files.exists(var2)) {
         return var2;
      } else {
         Collection var3 = this.a(var1);
         if (var3.isEmpty()) {
            throw new RuntimeException("Library '" + var1 + "' couldn't be resolved, add a repository");
         } else {
            MessageDigest var4 = null;
            if (var1.RE()) {
               try {
                  var4 = MessageDigest.getInstance("SHA-256");
               } catch (NoSuchAlgorithmException var20) {
                  throw new RuntimeException(var20);
               }
            }

            Path var5 = var2.resolveSibling(var2.getFileName() + ".tmp");
            var5.toFile().deleteOnExit();

            Path var23;
            try {
               Files.createDirectories(var2.getParent());
               Iterator var6 = var3.iterator();

               byte[] var8;
               while (true) {
                  if (!var6.hasNext()) {
                     throw new RuntimeException("Failed to download library '" + var1 + "'");
                  }

                  String var7 = (String)var6.next();
                  var8 = this.fN(var7);
                  if (var8 != null) {
                     if (var4 == null) {
                        break;
                     }

                     byte[] var9 = var4.digest(var8);
                     if (Arrays.equals(var9, var1.RD())) {
                        break;
                     }

                     this.dKk.eP("*** INVALID CHECKSUM ***");
                     this.dKk.eP(" Library :  " + var1);
                     this.dKk.eP(" URL :  " + var7);
                     this.dKk.eP(" Expected :  " + Base64.getEncoder().encodeToString(var1.RD()));
                     this.dKk.eP(" Actual :  " + Base64.getEncoder().encodeToString(var9));
                  }
               }

               Files.write(var5, var8);
               Files.move(var5, var2);
               var23 = var2;
            } catch (IOException var21) {
               throw new UncheckedIOException(var21);
            } finally {
               try {
                  Files.deleteIfExists(var5);
               } catch (IOException var19) {
               }
            }

            return var23;
         }
      }
   }

   private Path a(Path var1, String var2, Collection<wq> var3) {
      Objects.requireNonNull(var1, "in");
      Objects.requireNonNull(var2, "out");
      Objects.requireNonNull(var3, "relocations");
      Path var4 = this.dKl.resolve(var2);
      if (Files.exists(var4)) {
         return var4;
      } else {
         Path var5 = var4.resolveSibling(var4.getFileName() + ".tmp");
         var5.toFile().deleteOnExit();
         synchronized (this) {
            if (this.dKn == null) {
               this.dKn = new ws(this);
            }
         }

         Path var6;
         try {
            this.dKn.a(var1, var5, var3);
            Files.move(var5, var4);
            this.dKk.fR("Relocations applied to " + this.dKl.getParent().relativize(var1));
            var6 = var4;
         } catch (IOException var16) {
            throw new UncheckedIOException(var16);
         } finally {
            try {
               Files.deleteIfExists(var5);
            } catch (IOException var15) {
            }
         }

         return var6;
      }
   }

   public void c(wf var1) {
      Path var2 = this.b(Objects.requireNonNull(var1, "library"));
      if (var1.RG()) {
         var2 = this.a(var2, var1.RH(), var1.RF());
      }

      if (var1.RI()) {
         this.a(var1, var2);
      } else {
         this.e(var2);
      }
   }
}
