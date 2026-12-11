package luaj.a;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import luaj.LuaString;
import luaj.LuaValue;
import luaj.Pf;
import luaj.aj;
import luaj.al;
import luaj.ao;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    DataOutputStream f298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f300c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f302e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f303f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f304g = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f301d = 0;

    public b(OutputStream outputStream, boolean z, boolean z2) {
        this.f298a = new DataOutputStream(outputStream);
        this.f299b = z;
        this.f300c = z2;
    }

    void a(int i) throws IOException {
        this.f298a.write(i);
    }

    void b(int i) throws IOException {
        DataOutputStream dataOutputStream = this.f298a;
        if (this.f302e) {
            i = Integer.reverseBytes(i);
        }
        dataOutputStream.writeInt(i);
    }

    void a(LuaString luaString) throws IOException {
        if (luaString == null) {
            luaString = LuaValue.K2("");
        }
        int iY2 = luaString.r1().y2();
        b(iY2 + 1);
        luaString.q3(this.f298a, 0, iY2);
        this.f298a.write(0);
    }

    void a(double d2) throws IOException {
        long jDoubleToLongBits = Double.doubleToLongBits(d2);
        if (this.f302e) {
            jDoubleToLongBits = Long.reverseBytes(jDoubleToLongBits);
        }
        this.f298a.writeLong(jDoubleToLongBits);
    }

    void a(al alVar) throws IOException {
        int[] iArr = alVar.r;
        int length = iArr.length;
        b(length);
        if (this.f300c) {
            iArr = new int[length];
        }
        if (this.f300c) {
            aj.a(alVar, iArr);
        }
        for (int i = 0; i < length; i++) {
            b(iArr[i]);
        }
    }

    void b(al alVar) throws IOException {
        DataOutputStream dataOutputStream = this.f298a;
        LuaValue[] luaValueArr = alVar.q;
        b(luaValueArr.length);
        for (LuaValue luaValue : luaValueArr) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    dataOutputStream.write(0);
                    break;
                case 1:
                    dataOutputStream.write(1);
                    a(luaValue.w2() ? 1 : 0);
                    break;
                case ModuleInfo.STATE_FINISHED /* 2 */:
                default:
                    throw new IllegalArgumentException("bad type for " + luaValue);
                case ModuleInfo.STATE_STOPPED /* 3 */:
                    switch (this.f303f) {
                        case ModuleInfo.STATE_IDLE /* 0 */:
                            dataOutputStream.write(3);
                            a(luaValue.x2());
                            break;
                        case 1:
                            if (!luaValue.j1()) {
                                throw new IllegalArgumentException("not an integer: " + luaValue);
                            }
                            dataOutputStream.write(3);
                            b(luaValue.y2());
                            break;
                            break;
                        case ModuleInfo.STATE_FINISHED /* 2 */:
                        case ModuleInfo.STATE_STOPPED /* 3 */:
                        default:
                            throw new IllegalArgumentException("number format not supported: " + this.f303f);
                        case ModuleInfo.STATE_ERROR /* 4 */:
                            if (luaValue.j1()) {
                                dataOutputStream.write(-2);
                                b(luaValue.y2());
                            } else {
                                dataOutputStream.write(3);
                                a(luaValue.x2());
                            }
                            break;
                    }
                    break;
                case ModuleInfo.STATE_ERROR /* 4 */:
                    dataOutputStream.write(4);
                    a((LuaString) luaValue);
                    break;
            }
        }
        int length = alVar.s.length;
        b(length);
        for (int i = 0; i < length; i++) {
            b(alVar.s[i], alVar.w);
        }
    }

    void c(al alVar) throws IOException {
        DataOutputStream dataOutputStream = this.f298a;
        ao[] aoVarArr = alVar.v;
        b(aoVarArr.length);
        for (ao aoVar : aoVarArr) {
            dataOutputStream.writeByte(aoVar.f393b ? 1 : 0);
            dataOutputStream.writeByte(aoVar.f394c);
        }
    }

    void a(al alVar, LuaString luaString) throws IOException {
        if (this.f299b || (luaString != null && luaString.T1(alVar.w))) {
            b(0);
        } else {
            a(alVar.w);
        }
        int[] iArr = alVar.t;
        int length = this.f299b ? 0 : iArr.length;
        b(length);
        for (int i = 0; i < length; i++) {
            b(iArr[i]);
        }
        luaj.l[] lVarArr = alVar.u;
        int length2 = this.f299b ? 0 : lVarArr.length;
        b(length2);
        for (int i2 = 0; i2 < length2; i2++) {
            luaj.l lVar = lVarArr[i2];
            a(lVar.f434a);
            b(lVar.f435b);
            b(lVar.f436c);
        }
        ao[] aoVarArr = alVar.v;
        int length3 = this.f299b ? 0 : aoVarArr.length;
        b(length3);
        for (int i3 = 0; i3 < length3; i3++) {
            a(aoVarArr[i3].f392a);
        }
    }

    void b(al alVar, LuaString luaString) throws IOException {
        b(alVar.x);
        b(alVar.y);
        a(alVar.z);
        a(alVar.A);
        a(alVar.B);
        a(alVar);
        b(alVar);
        c(alVar);
        a(alVar, luaString);
    }

    void a() throws IOException {
        DataOutputStream dataOutputStream = this.f298a;
        dataOutputStream.write(Pf.f262c);
        dataOutputStream.write(82);
        dataOutputStream.write(0);
        dataOutputStream.write(this.f302e ? 1 : 0);
        dataOutputStream.write(4);
        dataOutputStream.write(4);
        dataOutputStream.write(4);
        dataOutputStream.write(this.f304g);
        dataOutputStream.write(this.f303f);
        dataOutputStream.write(Pf.f263d);
    }

    public static int a(al alVar, OutputStream outputStream, boolean z, boolean z2) throws IOException {
        b bVar = new b(outputStream, z, z2);
        bVar.a();
        bVar.b(alVar, null);
        return bVar.f301d;
    }
}
