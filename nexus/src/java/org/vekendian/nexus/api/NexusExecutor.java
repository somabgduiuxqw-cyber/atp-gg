package org.vekendian.nexus.api;

import android.content.Context;
import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public interface NexusExecutor {
    String add(Context context, Uri uri);

    String add(Context context, Uri uri, String str, String str2, int i, String str3);

    String addBytes(Context context, byte[] bArr, String str, String str2, int i, String str3);

    String failure();

    String[] jarInvoke(String str, String str2, String str3);

    String[] jarSpec(String str);

    ClassLoader loadLibrary(String str);

    Object loadModule(String str);

    String[] luaSource(String str);

    List<ModuleInfo> modules();

    boolean remove(String str);

    boolean run(String str);

    void runAll();

    void stop(String str);

    void stopAll();
}
