package luaj;

import android.ext.Tools;
import android.ext.e1;
import android.ext.n2;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import luaj.lib.jse.JseOsLib;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class Pf {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DataInputStream f265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f266f;
    private int h;
    private int i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private byte[] u = new byte[512];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pe f260a = new k(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f261b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f262c = {27, 76, 117, 97};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f263d = {25, -109, 13, 10, 26, 10};
    private static final LuaValue[] p = new LuaValue[0];
    private static final al[] q = new al[0];
    private static final l[] r = new l[0];
    private static final ao[] s = new ao[0];
    private static final int[] t = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f264g = false;

    public static void a(Globals globals) {
        globals.n = f260a;
    }

    int a() throws IOException {
        this.f265e.readFully(this.u, 0, 4);
        if (this.j) {
            return (this.u[3] << 24) | ((this.u[2] & 255) << 16) | ((this.u[1] & 255) << 8) | (this.u[0] & 255);
        }
        return (this.u[0] << 24) | ((this.u[1] & 255) << 16) | ((this.u[2] & 255) << 8) | (this.u[3] & 255);
    }

    int[] b() throws IOException {
        int i;
        byte b2;
        int iA = a();
        if (iA == 0) {
            return t;
        }
        int i2 = iA << 2;
        if (this.u.length < i2) {
            this.u = new byte[i2];
        }
        this.f265e.readFully(this.u, 0, i2);
        int[] iArr = new int[iA];
        int i3 = 0;
        int i4 = 0;
        while (i4 < iA) {
            if (this.j) {
                i = (this.u[i3 + 3] << 24) | ((this.u[i3 + 2] & 255) << 16) | ((this.u[i3 + 1] & 255) << 8);
                b2 = this.u[i3 + 0];
            } else {
                i = (this.u[i3 + 0] << 24) | ((this.u[i3 + 1] & 255) << 16) | ((this.u[i3 + 2] & 255) << 8);
                b2 = this.u[i3 + 3];
            }
            iArr[i4] = i | (b2 & 255);
            i4++;
            i3 += 4;
        }
        return iArr;
    }

    long c() throws IOException {
        int iA;
        int iA2;
        if (this.j) {
            iA2 = a();
            iA = a();
        } else {
            iA = a();
            iA2 = a();
        }
        return (((long) iA2) & 4294967295L) | (((long) iA) << 32);
    }

    LuaString d() throws IOException {
        int iC = this.l == 8 ? (int) c() : a();
        if (iC == 0) {
            return null;
        }
        byte[] bArr = new byte[iC];
        this.f265e.readFully(bArr, 0, iC);
        return LuaValue.L2(bArr, 0, bArr.length - 1);
    }

    public static LuaValue a(long j) {
        if ((Long.MAX_VALUE & j) == 0) {
            return LuaValue.f259g;
        }
        int i = ((int) ((j >> 52) & 2047)) - 1023;
        if (i >= 0 && i < 31) {
            long j2 = 4503599627370495L & j;
            int i2 = 52 - i;
            if ((((1 << i2) - 1) & j2) == 0) {
                int i3 = (1 << i) | ((int) (j2 >> i2));
                if ((j >> 63) != 0) {
                    i3 = -i3;
                }
                return LuaLong.I2(i3);
            }
        }
        return LuaValue.J2(Double.longBitsToDouble(j));
    }

    LuaValue e() {
        return this.o == 1 ? LuaLong.I2(a()) : a(c());
    }

    void a(al alVar) throws IOException {
        int iA = a();
        LuaValue[] luaValueArr = iA > 0 ? new LuaValue[iA] : p;
        for (int i = 0; i < iA; i++) {
            switch (this.f265e.readByte()) {
                case JseOsLib.EXEC_INTERRUPTED /* -2 */:
                    luaValueArr[i] = LuaLong.I2(a());
                    break;
                case -1:
                case ModuleInfo.STATE_FINISHED /* 2 */:
                default:
                    throw new IllegalStateException("bad constant");
                case ModuleInfo.STATE_IDLE /* 0 */:
                    luaValueArr[i] = LuaValue.f255c;
                    break;
                case 1:
                    luaValueArr[i] = this.f265e.readUnsignedByte() != 0 ? LuaValue.f256d : LuaValue.f257e;
                    break;
                case ModuleInfo.STATE_STOPPED /* 3 */:
                    luaValueArr[i] = e();
                    break;
                case ModuleInfo.STATE_ERROR /* 4 */:
                    luaValueArr[i] = d();
                    break;
            }
        }
        alVar.q = luaValueArr;
        int iA2 = a();
        al[] alVarArr = iA2 > 0 ? new al[iA2] : q;
        for (int i2 = 0; i2 < iA2; i2++) {
            alVarArr[i2] = f();
        }
        alVar.s = alVarArr;
    }

    void b(al alVar) throws IOException {
        int iA = a();
        alVar.v = iA > 0 ? new ao[iA] : s;
        for (int i = 0; i < iA; i++) {
            alVar.v[i] = new ao(null, this.f265e.readByte() != 0, this.f265e.readByte() & 255);
        }
    }

    void c(al alVar) throws IOException {
        LuaString luaStringD = d();
        if (luaStringD != null) {
            alVar.w = luaStringD;
        }
        alVar.t = b();
        int iA = a();
        alVar.u = iA > 0 ? new l[iA] : r;
        for (int i = 0; i < iA; i++) {
            alVar.u[i] = new l(d(), a(), a());
        }
        int iA2 = a();
        for (int i2 = 0; i2 < iA2; i2++) {
            alVar.v[i2].f392a = d();
        }
    }

    public al f() throws IOException {
        al alVar = new al();
        alVar.x = a();
        alVar.y = a();
        alVar.z = this.f265e.readUnsignedByte();
        alVar.A = this.f265e.readUnsignedByte();
        alVar.B = this.f265e.readUnsignedByte();
        if (alVar.B < alVar.z) {
            throw new d("Damaged script 2: .maxstacksize (" + alVar.B + ") < .numparams (" + alVar.z + ")");
        }
        alVar.r = b();
        a(alVar);
        b(alVar);
        c(alVar);
        return alVar;
    }

    public void g() throws IOException {
        this.h = this.f265e.readByte() & 255;
        this.i = this.f265e.readByte() & 255;
        byte b2 = this.f265e.readByte();
        this.j = b2 != 0;
        this.k = this.f265e.readByte() & 255;
        this.l = this.f265e.readByte() & 255;
        this.m = this.f265e.readByte() & 255;
        this.n = this.f265e.readByte() & 255;
        this.o = this.f265e.readByte() & 255;
        String str = "";
        if (this.h != 82) {
            str = String.valueOf("") + Hlp.zq(2131297063) + " " + Tools.a(Hlp.zq(2131296426), new Object[]{"'" + Integer.toHexString(82) + "'", "'" + Integer.toHexString(this.h) + "'"}) + "\n";
        }
        if (this.i != 0) {
            str = String.valueOf(str) + Hlp.zq(2131297059) + " " + Tools.a(Hlp.zq(2131296426), new Object[]{"'0'", "'" + this.i + "'"}) + "\n";
        }
        if (b2 != 0 && b2 != 1) {
            str = String.valueOf(str) + Hlp.zq(2131297057) + " " + Tools.a(Hlp.zq(2131296426), new Object[]{"'0' " + Hlp.zq(2131296840) + " '1'", "'" + (b2 & 255) + "'"}) + "\n";
        }
        if (this.k != 4) {
            str = String.valueOf(str) + Tools.a(Hlp.zq(2131297062), new Object[]{"int"}) + " " + Tools.a(Hlp.zq(2131296426), new Object[]{"'4'", "'" + this.k + "'"}) + "\n";
        }
        if (this.l != 4) {
            str = String.valueOf(str) + Tools.a(Hlp.zq(2131297062), new Object[]{"size_t"}) + " " + Tools.a(Hlp.zq(2131296426), new Object[]{"'4'", "'" + this.l + "'"}) + "\n";
        }
        if (this.m != 4) {
            str = String.valueOf(str) + Hlp.zq(2131297060) + " " + Tools.a(Hlp.zq(2131296426), new Object[]{"'4'", "'" + this.m + "'"}) + "\n";
        }
        if (this.n != 4 && this.n != 8) {
            str = String.valueOf(str) + Hlp.zq(2131297061) + " " + Tools.a(Hlp.zq(2131296426), new Object[]{"'4' " + Hlp.zq(2131296840) + " '8'", "'" + this.n + "'"}) + "\n";
        }
        if (str.length() > 0) {
            if (!f264g && !android.ext.u.c()) {
                f264g = true;
                j jVar = new j();
                jVar.f433a = str.trim();
                synchronized (jVar) {
                    n2.g(new Pg(this, jVar));
                    try {
                        jVar.wait();
                        if (jVar.f433a != null) {
                            throw new d(String.valueOf(Hlp.zq(2131296714).trim()) + "\n\n" + str + "\n" + Hlp.zq(2131296716).trim());
                        }
                    } catch (InterruptedException e2) {
                        e1.g("Interrupted wait", e2);
                        Thread.currentThread().interrupt();
                        throw new d(e2);
                    }
                }
            } else {
                String str2 = "-------------------\n" + Hlp.zq(2131296714).trim() + "\n\n" + str + "\n" + Hlp.zq(2131296716).trim() + "\n-------------------\n";
                Tools.a(str2.trim(), 1);
                aj.f377b.println(str2);
            }
        }
        for (int i = 0; i < f263d.length; i++) {
            byte b3 = this.f265e.readByte();
            if (b3 != f263d[i]) {
                throw new d("Unexpected byte in luac tail of header, index = " + i + " (" + (b3 & 255) + ", not " + (f263d[i] & 255) + ")");
            }
        }
    }

    public static al a(InputStream inputStream, String str) throws IOException {
        String strA = str == null ? null : a(str);
        Pf pf = new Pf(inputStream, strA);
        pf.g();
        if (str == null) {
            return null;
        }
        switch (pf.o) {
            case ModuleInfo.STATE_IDLE /* 0 */:
            case 1:
            case ModuleInfo.STATE_ERROR /* 4 */:
                return a(pf.f(), LuaString.K2(strA));
            case ModuleInfo.STATE_FINISHED /* 2 */:
            case ModuleInfo.STATE_STOPPED /* 3 */:
            default:
                throw new d("unsupported int size: " + pf.o);
        }
    }

    private static al a(al alVar, LuaString luaString) {
        if (alVar.w == null) {
            alVar.w = luaString;
        }
        for (int i = 0; i < alVar.s.length; i++) {
            a(alVar.s[i], alVar.w);
        }
        return alVar;
    }

    public static String a(String str) {
        if (str.startsWith("@") || str.startsWith("=")) {
            return str.substring(1);
        }
        if (str.startsWith("\u001b")) {
            return "=?";
        }
        return str;
    }

    private Pf(InputStream inputStream, String str) {
        this.f266f = str;
        this.f265e = new DataInputStream(inputStream);
    }
}
