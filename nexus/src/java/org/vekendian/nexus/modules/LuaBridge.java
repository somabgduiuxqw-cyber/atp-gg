package org.vekendian.nexus.modules;

import android.content.Context;
import java.io.File;
import org.vekendian.nexus.api.ModuleInfo;
import org.vekendian.nexus.api.NexusExecutor;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class LuaBridge {
    static final String ERROR_NOT_RUNNING = "module system is not running";

    private LuaBridge() {
    }

    static Object callCategory(String str, String str2, String str3, String str4) {
        if ("modules".equals(str)) {
            return callModules(str2, str3, str4);
        }
        return "unknown function: nexus." + str3;
    }

    static Object callModules(String str, String str2, String str3) {
        Context contextApp = NexusHost.app();
        NexusExecutor nexusExecutorExecutor = NexusHost.executor();
        if (contextApp == null || nexusExecutorExecutor == null) {
            return ERROR_NOT_RUNNING;
        }
        try {
            String strSubstring = str2.substring(8);
            if ("list".equals(strSubstring)) {
                return LuaModules.list(nexusExecutorExecutor);
            }
            String strTrim = str3 == null ? "" : str3.trim();
            if (strTrim.length() != 0 && !"nil".equals(strTrim)) {
                if ("install".equals(strSubstring)) {
                    return LuaModules.install(contextApp, nexusExecutorExecutor, strTrim);
                }
                if ("spec".equals(strSubstring)) {
                    return LuaModules.spec(nexusExecutorExecutor, strTrim);
                }
                if ("loader".equals(strSubstring)) {
                    return LuaModules.loader(nexusExecutorExecutor, strTrim);
                }
                if ("invoke".equals(strSubstring)) {
                    return LuaModules.invoke(nexusExecutorExecutor, str3);
                }
                if ("source".equals(strSubstring)) {
                    return LuaModules.source(nexusExecutorExecutor, strTrim);
                }
                ModuleInfo moduleInfoFind = LuaModules.find(nexusExecutorExecutor, strTrim);
                if (moduleInfoFind == null) {
                    return "no module at " + strTrim;
                }
                if ("uninstall".equals(strSubstring)) {
                    if (LuaModules.uninstall(nexusExecutorExecutor, moduleInfoFind)) {
                        return null;
                    }
                    return "module could not be removed";
                }
                return "unknown function: nexus." + str2;
            }
            return "missing module path";
        } catch (Throwable th) {
            return ModuleLoader.describe(th);
        }
    }

    public static Object installPath(String str, String str2, String str3, String str4, String str5) {
        Context contextApp = NexusHost.app();
        NexusExecutor nexusExecutorExecutor = NexusHost.executor();
        return (contextApp == null || nexusExecutorExecutor == null) ? ERROR_NOT_RUNNING : LuaModules.install(contextApp, nexusExecutorExecutor, str, str2, str3, str4, str5);
    }

    public static Object installBytes(byte[] bArr, String str, String str2, String str3, String str4) {
        Context contextApp = NexusHost.app();
        NexusExecutor nexusExecutorExecutor = NexusHost.executor();
        return (contextApp == null || nexusExecutorExecutor == null) ? ERROR_NOT_RUNNING : LuaModules.installBytes(contextApp, nexusExecutorExecutor, bArr, str, str2, str3, str4);
    }

    public static boolean ready() {
        return (NexusHost.app() == null || NexusHost.executor() == null) ? false : true;
    }

    public static Object call(String str, String str2, String str3) {
        if (str2 == null) {
            return "unknown function";
        }
        int iIndexOf = str2.indexOf(46);
        if (iIndexOf <= 0) {
            return "unknown function: nexus." + str2;
        }
        return callCategory(str2.substring(0, iIndexOf), str, str2, str3);
    }

    public static int policy(String str, String str2) {
        Context contextApp = NexusHost.app();
        if (contextApp == null) {
            return 0;
        }
        return LuaPerms.allowed(contextApp, str, str2) ? 1 : 0;
    }

    public static void remember(String str, String str2) {
        Context contextApp = NexusHost.app();
        if (contextApp != null) {
            LuaPerms.remember(contextApp, str, str2);
        }
    }

    public static String[] capabilities() {
        return (String[]) PermRules.CAPABILITIES.clone();
    }

    public static boolean global(String str) {
        Context contextApp = NexusHost.app();
        return contextApp != null && LuaPerms.global(contextApp, str);
    }

    public static void setGlobal(String str, boolean z) {
        Context contextApp = NexusHost.app();
        if (contextApp != null) {
            LuaPerms.setGlobal(contextApp, str, z);
        }
    }

    public static boolean scriptOverride(String str) {
        Context contextApp = NexusHost.app();
        return contextApp != null && LuaPerms.anyScriptOverride(contextApp, str);
    }

    public static void migrateBroadGrants() {
        Context contextApp = NexusHost.app();
        if (contextApp != null) {
            LuaPerms.migrateBroadGrants(contextApp);
        }
    }

    public static void clearRemembered() {
        Context contextApp = NexusHost.app();
        if (contextApp != null) {
            LuaPerms.clearRemembered(contextApp);
        }
    }

    public static String permMessage(int i, String str, String str2) {
        Context contextApp = NexusHost.app();
        if (contextApp == null) {
            return str2;
        }
        String name = new File(str == null ? "" : str).getName();
        if (name.length() == 0) {
            if (str == null) {
                str = "";
            }
            name = str;
        }
        return String.format(contextApp.getString(i), name, str2);
    }
}
