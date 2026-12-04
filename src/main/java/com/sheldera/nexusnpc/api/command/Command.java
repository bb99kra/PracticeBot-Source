package com.sheldera.nexusnpc.api.command;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Command {
   String[] km();

   String kn();

   String ko() default "";

   String kp() default "";

   int kq() default -1;

   int kr() default 0;

   String[] ks() default {""};

   boolean kt() default false;

   String fO() default "";

   boolean ku() default false;

   String kv() default "";

   String[] kw() default {};
}
