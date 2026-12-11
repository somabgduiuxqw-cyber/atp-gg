package lasm;

import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import lasm.LasmBase;
import luaj.LuaLong;
import luaj.LuaValue;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class a extends LasmBase implements e.a {
    private static int[] l;
    private static int[] m;
    private static int[] n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e.c f168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e.e f169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.f f170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e.f f171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f173g;
    private final int[] h;
    private List i;
    private int[] j;
    private int k;

    static {
        x();
        y();
        z();
    }

    public a(InputStream inputStream) {
        this(inputStream, null);
    }

    private int A() {
        e.f fVar = this.f170d;
        e.f fVarB = fVar.f86g;
        this.f171e = fVarB;
        if (fVarB == null) {
            fVarB = this.f168b.b();
            fVar.f86g = fVarB;
        }
        int i = fVarB.f80a;
        this.f172f = i;
        return i;
    }

    private e.f w(int i) throws e.d {
        e.f fVar = this.f170d;
        e.f fVarB = fVar.f86g;
        if (fVarB == null) {
            fVarB = this.f168b.b();
            fVar.f86g = fVarB;
        }
        this.f170d = fVarB;
        this.f172f = -1;
        e.f fVar2 = this.f170d;
        if (fVar2.f80a == i) {
            this.f173g++;
            return fVar2;
        }
        this.f170d = fVar;
        this.k = i;
        throw v();
    }

    private static void x() {
        l = new int[]{0, 0, -32, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 256, 67584, 0, 8273920, 58720288, 0, 0, 1879048192, 0, 0, 0, 0, 0, 0, 0, 0, -32, 0};
    }

    private static void y() {
        m = new int[]{0, 0, 2359295, 0, 251920384, 117702656, 134217728, 134217728, 1048576, 16777216, 0, 0, 0, 0, 0, 8388608, 64, 0, 0, 256000, 4096, 134217728, 176, 0, 0, 138412032, 138412032, 1028, 0, 0, 134217728, 537395200, 2359295, 0};
    }

    private static void z() {
        n = new int[]{1024, 16, 4192, 256, 1286144, 1277952, 24576, 8192, 4096, 131072, 4192, 128, 128, 128, 4192, 0, 0, 0, 2048, 0, 0, 8192, 0, 0, 2048, 8192, 8192, 0, 2048, 2048, 8192, 0, 0, 128};
    }

    public final b k() throws e.d {
        b bVar = new b();
        w(62);
        w(81);
        bVar.f430g = LasmBase.j(this.f170d);
        w(74);
        w(63);
        w(79);
        bVar.h = LasmBase.e(this.f170d);
        w(74);
        w(64);
        w(79);
        bVar.i = LasmBase.e(this.f170d);
        w(74);
        w(65);
        w(79);
        bVar.j = LasmBase.g(this.f170d, 255);
        w(74);
        w(66);
        w(79);
        bVar.k = LasmBase.g(this.f170d, 255);
        w(74);
        w(67);
        w(79);
        bVar.p(this.f170d);
        w(74);
        while (true) {
            int iA = this.f172f;
            if (iA == -1) {
                iA = A();
            }
            if (iA != 68) {
                break;
            }
            t(bVar);
        }
        this.h[1] = this.f173g;
        while (true) {
            o(bVar);
            int iA2 = this.f172f;
            if (iA2 == -1) {
                iA2 = A();
            }
            if (iA2 != 53 && iA2 != 76 && iA2 != 69 && iA2 != 70) {
                switch (iA2) {
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        break;
                    default:
                        this.h[2] = this.f173g;
                        while (true) {
                            int iA3 = this.f172f;
                            if (iA3 == -1) {
                                iA3 = A();
                            }
                            if (iA3 != 72) {
                                this.h[3] = this.f173g;
                                return bVar.j();
                            }
                            m(bVar);
                        }
                        break;
                }
            }
        }
    }

    public final e.f l() throws e.d {
        int iA = this.f172f;
        if (iA == -1) {
            iA = A();
        }
        if (iA == 52) {
            w(52);
            e.f fVarW = w(60);
            w(89);
            return fVarW;
        }
        if (iA == 76) {
            return w(76);
        }
        this.h[8] = this.f173g;
        w(-1);
        throw new e.d();
    }

    public final void m(b bVar) throws e.d {
        w(72);
        e.f fVarW = w(61);
        w(74);
        bVar.d(fVarW, k());
        w(73);
        w(74);
    }

    public final LuaValue n() throws e.d {
        int iA = this.f172f;
        if (iA == -1) {
            iA = A();
        }
        if (iA == 50) {
            w(50);
            w(88);
            w(79);
            LasmBase.Const r0 = new LasmBase.Const(this.f170d);
            w(89);
            return r0;
        }
        if (iA != 84) {
            switch (iA) {
                case 56:
                    w(56);
                    return LuaValue.f255c;
                case 57:
                    w(57);
                    return LuaValue.f256d;
                case 58:
                    w(58);
                    return LuaValue.f257e;
                default:
                    switch (iA) {
                        case 79:
                            w(79);
                            return LuaLong.I2(LasmBase.h(this.f170d));
                        case 80:
                            w(80);
                            break;
                        case 81:
                            w(81);
                            return LasmBase.j(this.f170d);
                        default:
                            this.h[5] = this.f173g;
                            w(-1);
                            throw new e.d();
                    }
                    break;
            }
        } else {
            w(84);
        }
        return LasmBase.i(this.f170d);
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0486 A[LOOP:1: B:222:0x0461->B:229:0x0486, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0470 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(lasm.b r20) throws e.d {
        /*
            Method dump skipped, instruction units count: 1512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lasm.a.o(lasm.b):void");
    }

    public final LasmBase.V p() throws e.d {
        int iA = this.f172f;
        if (iA == -1) {
            iA = A();
        }
        int i = 59;
        if (iA != 59) {
            i = 77;
            if (iA != 77) {
                this.h[7] = this.f173g;
                w(-1);
                throw new e.d();
            }
        }
        w(i);
        return new LasmBase.V(this.f170d);
    }

    public final LuaValue q() throws e.d {
        int iA = this.f172f;
        if (iA == -1) {
            iA = A();
        }
        if (iA != 50) {
            if (iA != 77) {
                if (iA != 84) {
                    switch (iA) {
                        case 56:
                        case 57:
                        case 58:
                            break;
                        case 59:
                            break;
                        default:
                            switch (iA) {
                                case 79:
                                case 80:
                                case 81:
                                    break;
                                default:
                                    this.h[4] = this.f173g;
                                    w(-1);
                                    throw new e.d();
                            }
                            break;
                    }
                }
            }
            return p();
        }
        return n();
    }

    public final LasmBase.Internal r() throws e.d {
        int iA = this.f172f;
        if (iA == -1) {
            iA = A();
        }
        if (iA == 59 || iA == 77) {
            return p();
        }
        if (iA == 78) {
            return s();
        }
        this.h[6] = this.f173g;
        w(-1);
        throw new e.d();
    }

    public final LasmBase.U s() throws e.d {
        w(78);
        return new LasmBase.U(this.f170d);
    }

    public final void t(b bVar) throws e.d {
        w(68);
        LasmBase.Internal internalR = r();
        int iA = this.f172f;
        if (iA == -1) {
            iA = A();
        }
        int i = 56;
        if (iA != 56) {
            i = 81;
            if (iA != 81) {
                this.h[9] = this.f173g;
                w(-1);
                throw new e.d();
            }
        }
        e.f fVarW = w(i);
        w(74);
        bVar.i(internalR, fVarW);
    }

    public final luaj.h u() throws e.d {
        int iA = this.f172f;
        if (iA == -1) {
            iA = A();
        }
        if (iA != 74) {
            this.h[0] = this.f173g;
        } else {
            w(74);
        }
        b bVarK = k();
        w(0);
        return bVarK;
    }

    public e.d v() {
        this.i.clear();
        boolean[] zArr = new boolean[90];
        int i = this.k;
        if (i >= 0) {
            zArr[i] = true;
            this.k = -1;
        }
        for (int i2 = 0; i2 < 34; i2++) {
            if (this.h[i2] == this.f173g) {
                for (int i3 = 0; i3 < 32; i3++) {
                    int i4 = 1 << i3;
                    if ((l[i2] & i4) != 0) {
                        zArr[i3] = true;
                    }
                    if ((m[i2] & i4) != 0) {
                        zArr[i3 + 32] = true;
                    }
                    if ((n[i2] & i4) != 0) {
                        zArr[i3 + 64] = true;
                    }
                }
            }
        }
        for (int i5 = 0; i5 < 90; i5++) {
            if (zArr[i5]) {
                int[] iArr = {i5};
                this.j = iArr;
                this.i.add(iArr);
            }
        }
        int[][] iArr2 = new int[this.i.size()][];
        for (int i6 = 0; i6 < this.i.size(); i6++) {
            iArr2[i6] = (int[]) this.i.get(i6);
        }
        return new e.d(this.f170d, iArr2, e.a.f62a);
    }

    public a(InputStream inputStream, String str) {
        this.h = new int[34];
        this.i = new ArrayList();
        this.k = -1;
        try {
            this.f169c = new e.e(inputStream, str, 1, 1);
            this.f168b = new e.c(this.f169c);
            this.f170d = new e.f();
            this.f172f = -1;
            this.f173g = 0;
            for (int i = 0; i < 34; i++) {
                this.h[i] = -1;
            }
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }
}
