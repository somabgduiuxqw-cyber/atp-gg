package org.vekendian.nexus.modules;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;
import org.vekendian.nexus.api.ModuleApi;
import org.vekendian.nexus.api.NexusExecutor;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class ModuleApiImpl implements ModuleApi {
    ModuleApiImpl() {
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public Context context() {
        return NexusHost.app();
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public Activity activity() {
        return NexusHost.activity();
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public void log(String str) {
        if (str == null) {
            str = "(null)";
        }
        Log.e(NexusHost.TAG, str);
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public void toast(String str) {
        if (str == null) {
            return;
        }
        NexusToast.show(context(), str, 0);
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public String modulesDir() {
        return NexusHost.modulesDir();
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public void modulesChanged() {
        NexusHost.rerender();
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public String appVersion() {
        Context context = context();
        if (context == null) {
            return "?";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.versionName == null ? "?" : packageInfo.versionName;
        } catch (Throwable unused) {
            return "?";
        }
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public ClassLoader getModuleClassLoader(String str) {
        NexusExecutor nexusExecutorExecutor = NexusHost.executor();
        if (nexusExecutorExecutor != null) {
            return nexusExecutorExecutor.loadLibrary(str);
        }
        return null;
    }

    @Override // org.vekendian.nexus.api.ModuleApi
    public Object loadModule(String str) {
        NexusExecutor nexusExecutorExecutor = NexusHost.executor();
        if (nexusExecutorExecutor != null) {
            return nexusExecutorExecutor.loadModule(str);
        }
        return null;
    }
}
