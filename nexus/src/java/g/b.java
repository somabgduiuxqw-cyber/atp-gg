package g;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import luaj.LuaString;
import luaj.LuaValue;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    DataOutputStream f105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f107f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f102a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f103b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f104c = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f108g = 0;

    public b(OutputStream outputStream, boolean z, boolean z2) {
        this.f105d = new DataOutputStream(outputStream);
        this.f106e = z;
        this.f107f = z2;
    }

    public static int a(luaj.h hVar, OutputStream outputStream, boolean z, boolean z2) throws IOException {
        b bVar = new b(outputStream, z, z2);
        bVar.h();
        bVar.g(hVar, null);
        return bVar.f108g;
    }

    void b(int i) throws IOException {
        this.f105d.write(i);
    }

    void c(luaj.h hVar) throws IOException {
        int[] iArr = hVar.f425b;
        int length = iArr.length;
        i(length);
        boolean z = this.f107f;
        if (z) {
            iArr = new int[length];
        }
        if (z) {
            luaj.g.x(hVar, iArr);
        }
        for (int i = 0; i < length; i++) {
            i(iArr[i]);
        }
    }

    void d(luaj.h hVar) throws IOException {
        DataOutputStream dataOutputStream = this.f105d;
        LuaValue[] luaValueArr = hVar.f424a;
        i(luaValueArr.length);
        for (LuaValue luaValue : luaValueArr) {
            int iC2 = luaValue.C2();
            if (iC2 == 0) {
                dataOutputStream.write(0);
            } else if (iC2 == 1) {
                dataOutputStream.write(1);
                b(luaValue.w2() ? 1 : 0);
            } else if (iC2 == 3) {
                int i = this.f103b;
                if (i == 0) {
                    dataOutputStream.write(3);
                    f(luaValue.x2());
                } else {
                    if (i != 1) {
                        if (i != 4) {
                            throw new IllegalArgumentException("number format not supported: " + this.f103b);
                        }
                        if (luaValue.h1()) {
                            dataOutputStream.write(-2);
                        }
                        dataOutputStream.write(3);
                        f(luaValue.x2());
                    } else {
                        if (!luaValue.h1()) {
                            throw new IllegalArgumentException("not an integer: " + luaValue);
                        }
                        dataOutputStream.write(3);
                    }
                    i(luaValue.y2());
                }
            } else {
                if (iC2 != 4) {
                    throw new IllegalArgumentException("bad type for " + luaValue);
                }
                dataOutputStream.write(4);
                j((LuaString) luaValue);
            }
        }
        int length = hVar.f426c.length;
        i(length);
        for (int i2 = 0; i2 < length; i2++) {
            g(hVar.f426c[i2], hVar.f430g);
        }
    }

    void e(luaj.h hVar, LuaString luaString) throws IOException {
        if (this.f106e || (luaString != null && luaString.P0(hVar.f430g))) {
            i(0);
        } else {
            j(hVar.f430g);
        }
        int[] iArr = hVar.f427d;
        int length = this.f106e ? 0 : iArr.length;
        i(length);
        for (int i = 0; i < length; i++) {
            i(iArr[i]);
        }
        f.b[] bVarArr = hVar.f428e;
        int length2 = this.f106e ? 0 : bVarArr.length;
        i(length2);
        for (int i2 = 0; i2 < length2; i2++) {
            f.b bVar = bVarArr[i2];
            j(bVar.f92a);
            i(bVar.f93b);
            i(bVar.f94c);
        }
        f.d[] dVarArr = hVar.f429f;
        int length3 = this.f106e ? 0 : dVarArr.length;
        i(length3);
        for (int i3 = 0; i3 < length3; i3++) {
            j(dVarArr[i3].f99a);
        }
    }

    void f(double d2) throws IOException {
        long jDoubleToLongBits = Double.doubleToLongBits(d2);
        if (this.f102a) {
            jDoubleToLongBits = Long.reverseBytes(jDoubleToLongBits);
        }
        this.f105d.writeLong(jDoubleToLongBits);
    }

    void g(luaj.h hVar, LuaString luaString) throws IOException {
        i(hVar.h);
        i(hVar.i);
        b(hVar.j);
        b(hVar.k);
        b(hVar.l);
        c(hVar);
        d(hVar);
        k(hVar);
        e(hVar, luaString);
    }

    void h() throws IOException {
        DataOutputStream dataOutputStream = this.f105d;
        dataOutputStream.write(luaj.a.n);
        dataOutputStream.write(82);
        dataOutputStream.write(0);
        dataOutputStream.write(this.f102a ? 1 : 0);
        dataOutputStream.write(4);
        dataOutputStream.write(4);
        dataOutputStream.write(4);
        dataOutputStream.write(this.f104c);
        dataOutputStream.write(this.f103b);
        dataOutputStream.write(luaj.a.o);
    }

    void i(int i) throws IOException {
        DataOutputStream dataOutputStream = this.f105d;
        if (this.f102a) {
            i = Integer.reverseBytes(i);
        }
        dataOutputStream.writeInt(i);
    }

    void j(LuaString luaString) throws IOException {
        if (luaString == null) {
            luaString = LuaValue.K2("");
        }
        int iY2 = luaString.r1().y2();
        i(iY2 + 1);
        luaString.q3(this.f105d, 0, iY2);
        this.f105d.write(0);
    }

    void k(luaj.h hVar) throws IOException {
        DataOutputStream dataOutputStream = this.f105d;
        f.d[] dVarArr = hVar.f429f;
        i(dVarArr.length);
        for (f.d dVar : dVarArr) {
            dataOutputStream.writeByte(dVar.f100b ? 1 : 0);
            dataOutputStream.writeByte(dVar.f101c);
        }
    }
}
