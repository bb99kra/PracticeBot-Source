package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.apache.logging.log4j.core.lookup.StrSubstitutor;

public class is implements Function<String, String> {
   private final Map<String, String> bnT = Maps.newHashMapWithExpectedSize(5);

   public is(long var1, TimeUnit var3) {
      long var4 = TimeUnit.SECONDS.convert(var1, var3);
      long var6 = TimeUnit.MINUTES.convert(var1, var3);
      long var8 = TimeUnit.HOURS.convert(var1, var3);
      long var10 = TimeUnit.DAYS.convert(var1, var3);
      this.bnT.put(bnU, "" + var4);
      this.bnT.put(bnV, "" + (var4 - TimeUnit.SECONDS.convert(var6, TimeUnit.MINUTES)));
      this.bnT.put(bnW, "" + var6);
      this.bnT.put(bnX, "" + (var6 - TimeUnit.MINUTES.convert(var8, TimeUnit.HOURS)));
      this.bnT.put(bnY, "" + var8);
      this.bnT.put(bnZ, "" + (var8 - TimeUnit.HOURS.convert(var10, TimeUnit.DAYS)));
      this.bnT.put(boa, "" + var10);
   }

   public String aN(String var1) {
      return StrSubstitutor.replace(var1, this.bnT, bob, boc);
   }
}
