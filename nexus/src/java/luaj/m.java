package luaj;

import java.io.File;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f530a = {96, 113, 65, 84, 80, 80, 92, 108, 60, 16, 60, 84, 108, 124, 124, 124, 124, 124, 124, 96, 96, 96, 104, 34, 188, 188, 188, 132, 228, 84, 80, 16, 98, 98, 4, 226, 20, 81, 80, 23, 124, 96, 124, 124, 124, 124, 124};

    public static int a(int i) {
        return (i >>> 0) & 63;
    }

    public static int b(int i) {
        return (i >>> 6) & 255;
    }

    public static int c(int i) {
        return (i >>> 6) & 67108863;
    }

    public static int d(int i) {
        return (i >>> 23) & 511;
    }

    public static int e(int i) {
        return (i >>> 14) & 511;
    }

    public static int f(int i) {
        return (i >>> 14) & 262143;
    }

    public static int g(int i) {
        return ((i >>> 14) & 262143) - 131071;
    }

    public static boolean h(int i) {
        return (i & 256) != 0;
    }

    public static int i(int i) {
        return i & (-257);
    }

    public static int j(int i) {
        return i | 256;
    }

    public static int k(int i) {
        return f530a[i] & 3;
    }

    public static int l(int i) {
        return (f530a[i] >>> 4) & 3;
    }

    public static int m(int i) {
        return (f530a[i] >>> 2) & 3;
    }

    public static boolean n(int i) {
        return (f530a[i] & 64) != 0;
    }

    public static boolean o(int i) {
        return (f530a[i] & 128) != 0;
    }

    public static String a(String str) {
        if (str.startsWith("=")) {
            return str.substring(1);
        }
        if (str.startsWith("@")) {
            str = str.substring(1);
        }
        if (!new File(str).exists()) {
            if (str.length() > 69) {
                str = String.valueOf(str.substring(0, 66)) + "...";
            }
            return "[string '" + str + "']";
        }
        return str;
    }
}
