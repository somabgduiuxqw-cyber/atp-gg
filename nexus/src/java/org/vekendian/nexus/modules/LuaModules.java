package org.vekendian.nexus.modules;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.List;
import org.vekendian.nexus.api.ModuleInfo;
import org.vekendian.nexus.api.NexusExecutor;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class LuaModules {
    static String state(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "idle" : "error" : "stopped" : "finished" : "running";
    }

    private LuaModules() {
    }

    static String[] list(NexusExecutor nexusExecutor) {
        List<ModuleInfo> listModules = nexusExecutor.modules();
        int size = listModules.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            ModuleInfo moduleInfo = listModules.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(field(moduleInfo.path()));
            sb.append('\t');
            sb.append(field(moduleInfo.name()));
            sb.append('\t');
            sb.append(field(idOf(moduleInfo.path())));
            sb.append('\t');
            sb.append(state(moduleInfo.state()));
            sb.append('\t');
            sb.append(moduleInfo.version());
            sb.append('\t');
            sb.append(moduleInfo.autostart() ? "true" : "false");
            sb.append('\t');
            sb.append(type(moduleInfo.type()));
            sb.append('\t');
            sb.append(field(moduleInfo.description()));
            sb.append('\t');
            sb.append(field(moduleInfo.message()));
            strArr[i] = sb.toString();
        }
        return strArr;
    }

    static Object install(Context context, NexusExecutor nexusExecutor, String str) {
        return install(context, nexusExecutor, str, null, null, null, null);
    }

    static Object install(Context context, NexusExecutor nexusExecutor, String str, String str2, String str3, String str4, String str5) {
        File file = new File(str);
        if (!file.isFile() || !file.canRead()) {
            return "cannot read " + str;
        }
        try {
            try {
                if (nexusExecutor.add(context, Uri.fromFile(file), str2, str3, parseVersion(str4), str5) == null) {
                    return "module could not be imported (expected .lua, .jar or .dex)";
                }
                return null;
            } catch (Throwable th) {
                return ModuleLoader.describe(th);
            }
        } catch (NumberFormatException unused) {
            return "version must be an integer";
        }
    }

    static Object installBytes(Context context, NexusExecutor nexusExecutor, byte[] bArr, String str, String str2, String str3, String str4) {
        if (bArr == null || bArr.length == 0) {
            return "empty module content";
        }
        try {
            try {
                if (nexusExecutor.addBytes(context, bArr, str, str2, parseVersion(str3), str4) == null) {
                    return "module could not be imported";
                }
                return null;
            } catch (Throwable th) {
                return ModuleLoader.describe(th);
            }
        } catch (NumberFormatException unused) {
            return "version must be an integer";
        }
    }

    private static int parseVersion(String str) {
        if (str == null || str.trim().length() == 0) {
            return 0;
        }
        return Integer.parseInt(str.trim());
    }

    static Object spec(NexusExecutor nexusExecutor, String str) {
        if (!known(nexusExecutor, str)) {
            return "no module at " + str;
        }
        try {
            return nexusExecutor.jarSpec(str);
        } catch (Throwable th) {
            return ModuleLoader.describe(th);
        }
    }

    static Object loader(NexusExecutor nexusExecutor, String str) {
        if (!known(nexusExecutor, str)) {
            return null;
        }
        try {
            return nexusExecutor.loadLibrary(str);
        } catch (Throwable th) {
            return ModuleLoader.describe(th);
        }
    }

    static Object invoke(NexusExecutor nexusExecutor, String str) {
        int iIndexOf = str.indexOf(9);
        int iIndexOf2 = iIndexOf < 0 ? -1 : str.indexOf(9, iIndexOf + 1);
        int iIndexOf3 = iIndexOf2 >= 0 ? str.indexOf(9, iIndexOf2 + 1) : -1;
        if (iIndexOf < 0 || iIndexOf2 < 0 || iIndexOf3 < 0) {
            return "malformed invoke record";
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1, iIndexOf2);
        String strSubstring3 = str.substring(iIndexOf3 + 1, str.length());
        if (!known(nexusExecutor, strSubstring)) {
            return "no module at " + strSubstring;
        }
        try {
            return nexusExecutor.jarInvoke(strSubstring, strSubstring2, strSubstring3);
        } catch (Throwable th) {
            return ModuleLoader.describe(th);
        }
    }

    static Object source(NexusExecutor nexusExecutor, String str) {
        if (!known(nexusExecutor, str)) {
            return "no module at " + str;
        }
        try {
            return nexusExecutor.luaSource(str);
        } catch (Throwable th) {
            return ModuleLoader.describe(th);
        }
    }

    private static boolean known(NexusExecutor nexusExecutor, String str) {
        if (str != null && str.length() != 0) {
            for (ModuleInfo moduleInfo : nexusExecutor.modules()) {
                if (str.equals(moduleInfo.path())) {
                    return true;
                }
                String strPath = moduleInfo.path();
                int iLastIndexOf = strPath.lastIndexOf(47);
                if (iLastIndexOf >= 0) {
                    strPath = strPath.substring(iLastIndexOf + 1);
                }
                int iLastIndexOf2 = strPath.lastIndexOf(46);
                if (iLastIndexOf2 > 0) {
                    strPath = strPath.substring(0, iLastIndexOf2);
                }
                if (str.equals(strPath)) {
                    return true;
                }
            }
        }
        return false;
    }

    static ModuleInfo find(NexusExecutor nexusExecutor, String str) {
        for (ModuleInfo moduleInfo : nexusExecutor.modules()) {
            if (str.equals(moduleInfo.path())) {
                return moduleInfo;
            }
        }
        return null;
    }

    static boolean uninstall(NexusExecutor nexusExecutor, ModuleInfo moduleInfo) {
        return nexusExecutor.remove(moduleInfo.path());
    }

    private static String idOf(String str) {
        if (str == null) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf >= 0) {
            str = str.substring(iLastIndexOf + 1);
        }
        return (str.endsWith(".lua") || str.endsWith(".jar") || str.endsWith(".dex")) ? str.substring(0, str.length() - 4) : str;
    }

    private static String type(ModuleInfo.Type type) {
        return type == null ? "lua" : type.name().toLowerCase();
    }

    private static String field(String str) {
        return str == null ? "" : str.replace('\t', ' ').replace('\n', ' ');
    }
}
