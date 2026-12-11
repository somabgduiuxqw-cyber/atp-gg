package org.vekendian.nexus.api;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleManifest {
    boolean autostart() default true;

    String[] dependsOn() default {};

    String description() default "";

    String entry() default "";

    String name() default "";

    ModuleType type() default ModuleType.LUA;

    int version() default 1;
}
