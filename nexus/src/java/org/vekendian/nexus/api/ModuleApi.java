package org.vekendian.nexus.api;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public interface ModuleApi {
    Activity activity();

    String appVersion();

    Context context();

    ClassLoader getModuleClassLoader(String str);

    Object loadModule(String str);

    void log(String str);

    void modulesChanged();

    String modulesDir();

    void toast(String str);
}
