package org.vekendian.nexus.modules;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class LuaPerms {
    static final String KEY_PREFIX_GLOBAL = "g:";
    static final String KEY_PREFIX_SCRIPT = "s:";
    static final String PREFS = "nexus_perms";

    private LuaPerms() {
    }

    static boolean allowed(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesPrefs = prefs(context);
        for (String str3 : PermRules.candidateKeys(str, str2)) {
            if (sharedPreferencesPrefs.getBoolean(str3, false)) {
                return true;
            }
        }
        return false;
    }

    static void remember(Context context, String str, String str2) {
        prefs(context).edit().putBoolean(PermRules.scriptKey(str, str2), true).apply();
    }

    static boolean global(Context context, String str) {
        return prefs(context).getBoolean(KEY_PREFIX_GLOBAL + str, false);
    }

    static boolean anyScriptOverride(Context context, String str) {
        String str2 = ":" + str;
        for (String str3 : prefs(context).getAll().keySet()) {
            if (str3.startsWith(KEY_PREFIX_SCRIPT) && str3.endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    static void setGlobal(Context context, String str, boolean z) {
        SharedPreferences.Editor editorEdit = prefs(context).edit();
        String str2 = KEY_PREFIX_GLOBAL + str;
        if (z) {
            editorEdit.putBoolean(str2, true);
        } else {
            editorEdit.remove(str2);
        }
        editorEdit.apply();
    }

    static void migrateBroadGrants(Context context) {
        SharedPreferences sharedPreferencesPrefs = prefs(context);
        Map<String, ?> all = sharedPreferencesPrefs.getAll();
        SharedPreferences.Editor editorEdit = sharedPreferencesPrefs.edit();
        boolean z = false;
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            if (Boolean.TRUE.equals(entry.getValue())) {
                String strSubstring = null;
                if ("g:*".equals(key) || "g:modules.*".equals(key)) {
                    strSubstring = KEY_PREFIX_GLOBAL;
                } else if (key.startsWith(KEY_PREFIX_SCRIPT) && (key.endsWith(":*") || key.endsWith(":modules.*"))) {
                    strSubstring = key.substring(0, key.lastIndexOf(58) + 1);
                }
                if (strSubstring != null) {
                    for (String str : PermRules.CAPABILITIES) {
                        editorEdit.putBoolean(strSubstring + str, true);
                    }
                    editorEdit.remove(key);
                    z = true;
                }
            }
        }
        if (z) {
            editorEdit.commit();
        }
    }

    static void clearRemembered(Context context) {
        SharedPreferences sharedPreferencesPrefs = prefs(context);
        SharedPreferences.Editor editorEdit = sharedPreferencesPrefs.edit();
        for (Map.Entry<String, ?> entry : sharedPreferencesPrefs.getAll().entrySet()) {
            if (entry.getKey().startsWith(KEY_PREFIX_SCRIPT)) {
                editorEdit.remove(entry.getKey());
            }
        }
        editorEdit.apply();
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }
}
