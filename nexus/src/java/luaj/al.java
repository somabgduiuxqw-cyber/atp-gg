package luaj;

import java.io.File;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ao[] f384a = new ao[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final al[] f385b = new al[0];
    public int A;
    public int B;
    public LuaValue[] q;
    public int[] r;
    public int[] t;
    public l[] u;
    public LuaString w;
    public int x;
    public int y;
    public int z;
    int C = -1;
    public al[] s = f385b;
    public ao[] v = f384a;

    public String toString() {
        return new StringBuilder().append(this.w).append(':').append(this.x).append('-').append(this.y).toString();
    }

    public LuaString a(int i, int i2) {
        for (int i3 = 0; i3 < this.u.length && this.u[i3].f435b <= i2; i3++) {
            if (i2 < this.u[i3].f436c && i - 1 == 0) {
                return this.u[i3].f434a;
            }
        }
        return null;
    }

    public String b() {
        if (this.w == null) {
            return "null";
        }
        String strG0 = this.w.g0();
        if ((!strG0.startsWith("/") || !new File(strG0).exists()) && strG0.length() > 124) {
            strG0 = String.valueOf(strG0.substring(0, 124)) + "...";
        }
        if (strG0.startsWith("@") || strG0.startsWith("=")) {
            return strG0.substring(1);
        }
        if (strG0.startsWith("\u001b")) {
            return "=?";
        }
        return strG0;
    }
}
