package org.vekendian.nexus.modules;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class PermRules {
    static final String ALL = "*";
    static final int ALLOW = 1;
    static final int ASK = 0;
    static final String[] CAPABILITIES = {"modules.install", "modules.uninstall", "modules.list", "modules.import"};
    static final String MODULES_GROUP = "modules.*";

    private PermRules() {
    }

    static String[] candidateKeys(String str, String str2) {
        ArrayList arrayList = new ArrayList(4);
        add(arrayList, scriptKey(str, str2));
        add(arrayList, "g:" + str2);
        int iIndexOf = str2 == null ? -1 : str2.indexOf(46);
        if (iIndexOf > 0) {
            add(arrayList, "g:" + str2.substring(0, iIndexOf) + ".*");
        }
        add(arrayList, "g:*");
        return (String[]) arrayList.toArray(new String[0]);
    }

    private static void add(ArrayList<String> arrayList, String str) {
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
    }

    static String scriptKey(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("s:");
        if (str == null) {
            str = "";
        }
        sb.append(digest(str));
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    static boolean granted(Map<String, Boolean> map, String str, String str2) {
        for (String str3 : candidateKeys(str, str2)) {
            if (Boolean.TRUE.equals(map.get(str3))) {
                return true;
            }
        }
        return false;
    }

    static String digest(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                sb.append(Character.forDigit((b2 >> 4) & 15, 16));
                sb.append(Character.forDigit(b2 & 15, 16));
            }
            return sb.toString();
        } catch (Exception unused) {
            return Integer.toHexString(str.hashCode());
        }
    }
}
