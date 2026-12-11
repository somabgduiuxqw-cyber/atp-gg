package g;

import g.c;
import g.h;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Hashtable;
import luaj.LuaDouble;
import luaj.LuaLong;
import luaj.LuaString;
import luaj.LuaValue;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class g extends g.a {
    protected static final String[] r = {"(for control)", "(for generator)", "(for index)", "(for limit)", "(for state)", "(for step)", "break"};
    private static final Hashtable s = new Hashtable();
    static final String[] t;
    static final Hashtable u;
    static C0003g[] v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final i f127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final i f128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    g.c f129g;
    h.a h;
    InputStream i;
    int k;
    LuaString m;
    LuaString n;
    byte o;
    d l = new d();
    private b p = new b();
    private final int[] q = new int[24];
    char[] j = new char[32];

    static class b implements CharSequence {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        char[] f130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f131b;

        b() {
        }

        @Override // java.lang.CharSequence
        public char charAt(int i) {
            return this.f130a[i];
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.f131b;
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int i, int i2) {
            return null;
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f132a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        k f133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f135d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f136e;

        c() {
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        j[] f137a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        f[] f139c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f[] f141e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f138b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f140d = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f142f = 0;

        d() {
        }

        public String toString() {
            return "Dyndata [actvar=" + Arrays.toString(this.f137a) + ", n_actvar=" + this.f138b + ", gt=" + Arrays.toString(this.f139c) + ", n_gt=" + this.f140d + ", label=" + Arrays.toString(this.f141e) + ", n_label=" + this.f142f + ']';
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        k f144b = new k();

        e() {
        }
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LuaString f145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        short f148d;

        public f(LuaString luaString, int i, int i2, short s) {
            this.f145a = luaString;
            this.f146b = i;
            this.f147c = i2;
            this.f148d = s;
        }

        public String toString() {
            return "Labeldesc [name=" + this.f145a + ", pc=" + this.f146b + ", line=" + this.f147c + ", nactvar=" + ((int) this.f148d) + ']';
        }
    }

    /* JADX INFO: renamed from: g.g$g, reason: collision with other inner class name */
    static class C0003g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte f149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte f150b;

        public C0003g(int i, int i2) {
            this.f149a = (byte) i;
            this.f150b = (byte) i2;
        }
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LuaValue f151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LuaString f152b;

        private h() {
        }
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final h f154b;

        private i() {
            this.f154b = new h();
        }

        public void a(i iVar) {
            this.f153a = iVar.f153a;
            h hVar = this.f154b;
            h hVar2 = iVar.f154b;
            hVar.f151a = hVar2.f151a;
            hVar.f152b = hVar2.f152b;
        }
    }

    static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final short f155a;

        j(int i) {
            this.f155a = (short) i;
        }

        public String toString() {
            return "Vardesc [idx=" + ((int) this.f155a) + ']';
        }
    }

    static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f157b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final g.e f158c = new g.e();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final g.e f159d = new g.e();

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            short f160a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            short f161b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            short f162c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            LuaValue f163d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f164e;

            a() {
            }

            public LuaValue a() {
                LuaValue luaValue = this.f163d;
                return luaValue == null ? LuaLong.I2(this.f164e) : luaValue;
            }

            public void b(LuaValue luaValue) {
                this.f163d = luaValue;
            }
        }

        k() {
        }

        boolean a() {
            return this.f158c.f123a != this.f159d.f123a;
        }

        void b(int i, int i2) {
            this.f159d.f123a = -1;
            this.f158c.f123a = -1;
            this.f156a = i;
            this.f157b.f164e = i2;
        }

        boolean c() {
            return this.f156a == 5 && this.f158c.f123a == -1 && this.f159d.f123a == -1;
        }

        public void d(k kVar) {
            this.f159d.f123a = kVar.f159d.f123a;
            this.f156a = kVar.f156a;
            this.f158c.f123a = kVar.f158c.f123a;
            a aVar = this.f157b;
            a aVar2 = kVar.f157b;
            aVar.f163d = aVar2.f163d;
            aVar.f160a = aVar2.f160a;
            aVar.f161b = aVar2.f161b;
            aVar.f162c = aVar2.f162c;
            aVar.f164e = aVar2.f164e;
        }
    }

    static {
        int i2 = 0;
        while (true) {
            String[] strArr = r;
            if (i2 >= strArr.length) {
                break;
            }
            s.put(strArr[i2], Boolean.TRUE);
            i2++;
        }
        t = new String[]{"and", "break", "do", "else", "elseif", "end", "false", "for", "function", "goto", "if", "in", "local", "nil", "not", "or", "repeat", "return", "then", "true", "until", "while", "//", "..", "...", "==", ">=", "<=", "~=", "<<", ">>", "::", "<eof>", "<number>", "<integer>", "<name>", "<string>"};
        u = new Hashtable();
        for (int i3 = 0; i3 < 22; i3++) {
            u.put(LuaValue.K2(t[i3]), Integer.valueOf(i3 + 257));
        }
        v = new C0003g[]{new C0003g(60, 60), new C0003g(60, 60), new C0003g(70, 70), new C0003g(70, 70), new C0003g(70, 70), new C0003g(100, 90), new C0003g(50, 40), new C0003g(30, 30), new C0003g(30, 30), new C0003g(30, 30), new C0003g(30, 30), new C0003g(30, 30), new C0003g(30, 30), new C0003g(20, 20), new C0003g(10, 10), new C0003g(70, 70), new C0003g(36, 36), new C0003g(32, 32), new C0003g(34, 34), new C0003g(38, 38), new C0003g(38, 38)};
    }

    public g(h.a aVar, InputStream inputStream) {
        this.f127e = new i();
        this.f128f = new i();
        this.i = inputStream;
        this.h = aVar;
    }

    private void B1() {
        if (this.f124b == 35) {
            while (!j0() && this.f124b != -1) {
                h1();
            }
        }
    }

    public static int H0(int i2) {
        return i2 <= 57 ? i2 - 48 : i2 <= 70 ? i2 - 55 : i2 - 87;
    }

    public static boolean K0(String str) {
        return s.containsKey(str);
    }

    public static boolean L0(int i2) {
        return (i2 >= 48 && i2 <= 57) || (i2 >= 97 && i2 <= 122) || ((i2 >= 65 && i2 <= 90) || i2 == 95);
    }

    private static final String M(Object obj) {
        return N(String.valueOf(obj));
    }

    public static boolean M0(int i2) {
        return (i2 >= 97 && i2 <= 122) || (i2 >= 65 && i2 <= 90);
    }

    private static final String N(String str) {
        return '\'' + str + '\'';
    }

    private static boolean N0(int i2) {
        return i2 < 32 || i2 == 255;
    }

    public static boolean O0(int i2) {
        return i2 >= 48 && i2 <= 57;
    }

    public static boolean P0(int i2) {
        return i2 >= 0 && i2 <= 32;
    }

    public static boolean Q0(int i2) {
        return (i2 >= 48 && i2 <= 57) || (i2 >= 97 && i2 <= 102) || (i2 >= 65 && i2 <= 70);
    }

    static int Z0(int i2) {
        int i3 = 0;
        while (i2 >= 16) {
            i2 = (i2 + 1) >> 1;
            i3++;
        }
        if (i2 < 8) {
            return i2;
        }
        return (i2 - 8) | ((i3 + 1) << 3);
    }

    void A0(k kVar, int i2) {
        int i3;
        g.c cVar = this.f129g;
        k kVar2 = new k();
        i iVar = this.f127e;
        int i4 = iVar.f153a;
        if (i4 == 40) {
            g1();
            if (this.f127e.f153a == 41) {
                kVar2.f156a = 0;
            } else {
                q0(kVar2);
                cVar.h1(kVar2);
            }
            Z(41, 40, i2);
        } else if (i4 == 123) {
            i0(kVar2);
        } else if (i4 != 293) {
            J1("function arguments expected");
            return;
        } else {
            g0(kVar2, iVar.f154b.f152b);
            g1();
        }
        g.a.C(kVar.f156a == 6);
        int i5 = kVar.f157b.f164e;
        if (G0(kVar2.f156a)) {
            i3 = -1;
        } else {
            if (kVar2.f156a != 0) {
                cVar.o0(kVar2);
            }
            i3 = cVar.p - (i5 + 1);
        }
        kVar.b(12, cVar.T(29, i5, i3 + 1, 2));
        cVar.s0(i2);
        cVar.p = (short) (i5 + 1);
    }

    void A1(k kVar) {
        LuaString luaStringG1 = G1();
        g.c cVar = this.f129g;
        boolean z = true;
        if (g.c.k1(cVar, luaStringG1, kVar, 1) == 0) {
            k kVar2 = new k();
            g.c.k1(cVar, this.n, kVar, 1);
            int i2 = kVar.f156a;
            if (i2 != 7 && i2 != 8) {
                z = false;
            }
            g.a.C(z);
            g0(kVar2, luaStringG1);
            cVar.E0(kVar, kVar2);
        }
    }

    boolean B0(k kVar) {
        int i2;
        A1(kVar);
        while (true) {
            i2 = this.f127e.f153a;
            if (i2 != 46) {
                break;
            }
            t0(kVar);
        }
        if (i2 != 58) {
            return false;
        }
        t0(kVar);
        return true;
    }

    void C0(int i2) {
        k kVar = new k();
        k kVar2 = new k();
        g1();
        U(kVar2, B0(kVar), i2);
        this.f129g.l1(kVar, kVar2);
        this.f129g.s0(i2);
    }

    int C1() {
        int i2;
        int i3 = this.f124b;
        w1();
        int i4 = 0;
        while (true) {
            i2 = this.f124b;
            if (i2 != 61) {
                break;
            }
            w1();
            i4++;
        }
        return i2 == i3 ? i4 : (-i4) - 1;
    }

    int D0(int i2) {
        if (i2 == 37) {
            return 4;
        }
        if (i2 == 38) {
            return 16;
        }
        if (i2 == 42) {
            return 2;
        }
        if (i2 == 43) {
            return 0;
        }
        if (i2 == 45) {
            return 1;
        }
        if (i2 == 47) {
            return 3;
        }
        if (i2 == 60) {
            return 9;
        }
        if (i2 == 62) {
            return 11;
        }
        if (i2 == 94) {
            return 5;
        }
        if (i2 == 124) {
            return 17;
        }
        if (i2 == 126) {
            return 18;
        }
        if (i2 == 257) {
            return 13;
        }
        if (i2 == 272) {
            return 14;
        }
        if (i2 == 279) {
            return 15;
        }
        if (i2 == 280) {
            return 6;
        }
        switch (i2) {
            case 282:
                return 8;
            case 283:
                return 12;
            case 284:
                return 10;
            case 285:
                return 7;
            case 286:
                return 19;
            case 287:
                return 20;
            default:
                return 21;
        }
    }

    void D1() {
        while (true) {
            int i2 = this.f127e.f153a;
            if (i2 != 59 && i2 != 288) {
                return;
            } else {
                E1();
            }
        }
    }

    int E0(int i2) {
        if (i2 == 35) {
            return 2;
        }
        if (i2 == 45) {
            return 0;
        }
        if (i2 != 126) {
            return i2 != 271 ? 3 : 1;
        }
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void E1() {
        /*
            r3 = this;
            int r0 = r3.f125c
            r3.k0()
            g.g$i r1 = r3.f127e
            int r1 = r1.f153a
            r2 = 59
            if (r1 == r2) goto L7f
            r2 = 269(0x10d, float:3.77E-43)
            if (r1 == r2) goto L6c
            r2 = 278(0x116, float:3.9E-43)
            if (r1 == r2) goto L68
            r2 = 288(0x120, float:4.04E-43)
            if (r1 == r2) goto L5d
            r2 = 258(0x102, float:3.62E-43)
            if (r1 == r2) goto L53
            r2 = 259(0x103, float:3.63E-43)
            if (r1 == r2) goto L47
            r2 = 273(0x111, float:3.83E-43)
            if (r1 == r2) goto L43
            r2 = 274(0x112, float:3.84E-43)
            if (r1 == r2) goto L3c
            switch(r1) {
                case 264: goto L38;
                case 265: goto L34;
                case 266: goto L53;
                case 267: goto L30;
                default: goto L2c;
            }
        L2c:
            r3.s0()
            goto L82
        L30:
            r3.I0(r0)
            goto L82
        L34:
            r3.C0(r0)
            goto L82
        L38:
            r3.z0(r0)
            goto L82
        L3c:
            r3.g1()
            r3.u1()
            goto L82
        L43:
            r3.t1(r0)
            goto L82
        L47:
            r3.g1()
            r3.S()
            r1 = 262(0x106, float:3.67E-43)
            r3.Z(r1, r2, r0)
            goto L82
        L53:
            g.c r0 = r3.f129g
            int r0 = r0.H0()
            r3.F0(r0)
            goto L82
        L5d:
            r3.g1()
            luaj.LuaString r1 = r3.G1()
            r3.R0(r1, r0)
            goto L82
        L68:
            r3.P1(r0)
            goto L82
        L6c:
            r3.g1()
            r0 = 265(0x109, float:3.71E-43)
            boolean r0 = r3.L1(r0)
            if (r0 == 0) goto L7b
            r3.W0()
            goto L82
        L7b:
            r3.X0()
            goto L82
        L7f:
            r3.g1()
        L82:
            g.c r0 = r3.f129g
            luaj.h r1 = r0.f109b
            int r1 = r1.l
            short r2 = r0.p
            if (r1 < r2) goto L92
            short r0 = r0.n
            if (r2 < r0) goto L92
            r0 = 1
            goto L93
        L92:
            r0 = 0
        L93:
            g.a.C(r0)
            g.c r0 = r3.f129g
            short r1 = r0.n
            r0.p = r1
            r3.S0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.g.E1():void");
    }

    void F0(int i2) {
        LuaString luaStringK2;
        int i3 = this.f125c;
        if (L1(266)) {
            luaStringK2 = G1();
        } else {
            g1();
            luaStringK2 = LuaString.K2("break");
        }
        LuaString luaString = luaStringK2;
        d dVar = this.l;
        f[] fVarArrD = g.a.D(dVar.f139c, dVar.f140d + 1);
        dVar.f139c = fVarArrD;
        d dVar2 = this.l;
        int i4 = dVar2.f140d;
        dVar2.f140d = i4 + 1;
        v0(d1(fVarArrD, i4, luaString, i3, i2));
    }

    void F1() {
        while (!T(true)) {
            int i2 = this.f127e.f153a;
            E1();
            if (i2 == 274) {
                return;
            }
        }
    }

    boolean G0(int i2) {
        return i2 == 12 || i2 == 13;
    }

    LuaString G1() {
        W(292);
        LuaString luaString = this.f127e.f154b.f152b;
        g1();
        return luaString;
    }

    int H1(k kVar, int i2) {
        k0();
        int iE0 = E0(this.f127e.f153a);
        if (iE0 != 3) {
            int i3 = this.f125c;
            g1();
            H1(kVar, 80);
            this.f129g.Y0(iE0, kVar, i3);
        } else {
            z1(kVar);
        }
        int iD0 = D0(this.f127e.f153a);
        while (iD0 != 21 && v[iD0].f149a > i2) {
            k kVar2 = new k();
            int i4 = this.f125c;
            g1();
            this.f129g.F0(iD0, kVar);
            int iH1 = H1(kVar2, v[iD0].f150b);
            this.f129g.X0(iD0, kVar, kVar2, i4);
            iD0 = iH1;
        }
        S0();
        return iD0;
    }

    void I0(int i2) {
        g.e eVar = new g.e(-1);
        do {
            K1(eVar);
        } while (this.f127e.f153a == 261);
        if (L1(260)) {
            S();
        }
        Z(262, 267, i2);
        this.f129g.W0(eVar.f123a);
    }

    void I1(k kVar) {
        int i2 = this.f125c;
        k1(kVar);
        while (true) {
            int i3 = this.f127e.f153a;
            if (i3 != 40) {
                if (i3 == 46) {
                    t0(kVar);
                } else if (i3 == 58) {
                    k kVar2 = new k();
                    g1();
                    b0(kVar2);
                    this.f129g.f1(kVar, kVar2);
                    A0(kVar, i2);
                } else if (i3 == 91) {
                    k kVar3 = new k();
                    this.f129g.n0(kVar);
                    Q1(kVar3);
                    this.f129g.E0(kVar, kVar3);
                } else if (i3 != 123 && i3 != 293) {
                    return;
                }
            }
            this.f129g.o0(kVar);
            A0(kVar, i2);
        }
    }

    void J0() {
        int i2 = this.f124b;
        g.a.C(j0());
        h1();
        if (j0() && this.f124b != i2) {
            h1();
        }
        int i3 = this.f125c + 1;
        this.f125c = i3;
        if (i3 >= 2147483645) {
            J1("chunk has too many lines (> 2147483645)");
        }
    }

    void J1(String str) {
        T0(str, this.f127e.f153a);
    }

    void K1(g.e eVar) {
        int iH0;
        k kVar = new k();
        c.a aVar = new c.a();
        g1();
        r0(kVar);
        c0(275);
        int i2 = this.f127e.f153a;
        if (i2 == 266 || i2 == 258) {
            this.f129g.B0(kVar);
            this.f129g.j0(aVar, false);
            F0(kVar.f158c.f123a);
            D1();
            if (T(false)) {
                this.f129g.K0();
                return;
            }
            iH0 = this.f129g.H0();
        } else {
            this.f129g.C0(kVar);
            this.f129g.j0(aVar, false);
            iH0 = kVar.f159d.f123a;
        }
        F1();
        this.f129g.K0();
        int i3 = this.f127e.f153a;
        if (i3 == 260 || i3 == 261) {
            g.c cVar = this.f129g;
            cVar.c0(eVar, cVar.H0());
        }
        this.f129g.W0(iH0);
    }

    boolean L1(int i2) {
        if (this.f127e.f153a != i2) {
            return false;
        }
        g1();
        return true;
    }

    String M1(int i2) {
        h.a aVar;
        String strValueOf;
        if (i2 >= 257) {
            String str = t[i2 - 257];
            switch (i2) {
                case 289:
                case 290:
                case 291:
                case 292:
                case 293:
                    return str;
                default:
                    return '\'' + str + '\'';
            }
        }
        if (N0(i2)) {
            aVar = this.h;
            strValueOf = "'<\\" + i2 + ">' (symbol with decimal code " + i2 + " or 0x" + Integer.toHexString(i2) + ")";
        } else {
            aVar = this.h;
            strValueOf = String.valueOf((char) i2);
        }
        return aVar.e(strValueOf);
    }

    String N1(int i2) {
        switch (i2) {
            case 290:
            case 291:
            case 292:
            case 293:
                return '\'' + new String(this.j, 0, this.k) + '\'';
            default:
                return M1(i2);
        }
    }

    luaj.h O() {
        g.c cVar = this.f129g;
        luaj.h hVar = cVar.f109b;
        luaj.h[] hVarArr = hVar.f426c;
        if (hVarArr == null || cVar.k >= hVarArr.length) {
            hVar.f426c = g.a.L(hVarArr, Math.max(1, cVar.k * 2));
        }
        luaj.h[] hVarArr2 = hVar.f426c;
        g.c cVar2 = this.f129g;
        int i2 = cVar2.k;
        cVar2.k = i2 + 1;
        luaj.h hVar2 = new luaj.h();
        hVarArr2[i2] = hVar2;
        return hVar2;
    }

    void O1(f fVar, g.c cVar, c.a aVar) {
        StringBuilder sb;
        LuaString luaString;
        this.f125c = fVar.f147c;
        String strG0 = fVar.f145a.g0();
        boolean zK0 = K0(strG0);
        h.a aVar2 = this.h;
        if (zK0) {
            sb = new StringBuilder();
            sb.append("<");
            sb.append(fVar.f145a);
            sb.append("> at line ");
            sb.append(fVar.f147c);
            sb.append(" not inside a loop");
        } else {
            sb = new StringBuilder();
            sb.append("no visible label '");
            sb.append(fVar.f145a);
            sb.append("' for <goto> at line ");
            sb.append(fVar.f147c);
        }
        String strE = aVar2.e(sb.toString());
        if (!zK0) {
            d dVar = this.l;
            for (int i2 = aVar.f116b; i2 < dVar.f142f; i2++) {
                f fVar2 = dVar.f141e[i2];
                if (fVar2 != null && (luaString = fVar2.f145a) != null) {
                    String strG02 = luaString.g0();
                    if (strG02.equalsIgnoreCase(strG0)) {
                        strE = strE + "\ndid you mean label '" + strG02 + "' at line " + fVar2.f147c + '?';
                    }
                }
            }
        }
        x1(strE);
    }

    void P(int i2, int i3, k kVar) {
        g.c cVar = this.f129g;
        int i4 = i2 - i3;
        if (G0(kVar.f156a)) {
            int i5 = i4 + 1;
            if (i5 < 0) {
                i5 = 0;
            }
            cVar.j1(kVar, i5);
            if (i5 > 1) {
                cVar.b1(i5 - 1);
                return;
            }
            return;
        }
        if (kVar.f156a != 0) {
            cVar.o0(kVar);
        }
        if (i4 > 0) {
            short s2 = cVar.p;
            cVar.b1(i4);
            cVar.P0(s2, i4);
        }
    }

    void P1(int i2) {
        g.c cVar = this.f129g;
        c.a aVar = new c.a();
        g1();
        int iZ0 = cVar.z0();
        int iH0 = h0();
        cVar.j0(aVar, true);
        c0(259);
        S();
        cVar.T0(cVar.H0(), iZ0);
        Z(262, 278, i2);
        cVar.K0();
        cVar.W0(iH0);
    }

    void Q(int i2) {
        g.c cVar = this.f129g;
        cVar.n = (short) (cVar.n + i2);
        while (i2 > 0) {
            cVar.A0(cVar.n - i2).f93b = cVar.f114g;
            i2--;
        }
    }

    void Q1(k kVar) {
        g1();
        r0(kVar);
        this.f129g.q0(kVar);
        c0(93);
    }

    void R(e eVar, int i2) {
        k kVar = new k();
        int i3 = eVar.f144b.f156a;
        X(7 <= i3 && i3 <= 9, "syntax error");
        if (L1(44)) {
            e eVar2 = new e();
            eVar2.f143a = eVar;
            I1(eVar2.f144b);
            k kVar2 = eVar2.f144b;
            if (kVar2.f156a != 9) {
                Y(eVar, kVar2);
            }
            R(eVar2, i2 + 1);
        } else {
            c0(61);
            int iQ0 = q0(kVar);
            if (iQ0 == i2) {
                this.f129g.i1(kVar);
                this.f129g.l1(eVar.f144b, kVar);
            } else {
                P(i2, iQ0, kVar);
                if (iQ0 > i2) {
                    g.c cVar = this.f129g;
                    cVar.p = (short) (cVar.p - (iQ0 - i2));
                }
            }
        }
        kVar.b(6, this.f129g.p - 1);
        this.f129g.l1(eVar.f144b, kVar);
    }

    void R0(LuaString luaString, int i2) {
        g.c cVar = this.f129g;
        d dVar = this.l;
        cVar.P(dVar.f141e, dVar.f142f, luaString);
        c0(288);
        d dVar2 = this.l;
        f[] fVarArrD = g.a.D(dVar2.f141e, dVar2.f142f + 1);
        dVar2.f141e = fVarArrD;
        d dVar3 = this.l;
        int i3 = dVar3.f142f;
        dVar3.f142f = i3 + 1;
        int iD1 = d1(fVarArrD, i3, luaString, i2, this.f129g.z0());
        D1();
        if (T(false)) {
            this.l.f141e[iD1].f148d = this.f129g.f113f.f118d;
        }
        u0(this.l.f141e[iD1]);
    }

    void S() {
        g.c cVar = this.f129g;
        cVar.j0(new c.a(), false);
        F1();
        cVar.K0();
    }

    void S0() {
        h.a aVar = this.h;
        aVar.f166a--;
    }

    boolean T(boolean z) {
        int i2 = this.f127e.f153a;
        if (i2 == 277) {
            return z;
        }
        if (i2 != 289) {
            switch (i2) {
                case 260:
                case 261:
                case 262:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    void T0(String str, int i2) {
        String strM = luaj.b.m(this.m.g0());
        this.h.e(strM + ':' + this.f125c + ": " + str);
        if (i2 != 0) {
            str = str + " near " + N1(i2);
            this.h.e("syntax error: " + str);
        }
        throw new luaj.d(strM, this.f125c, str);
    }

    void U(k kVar, boolean z, int i2) {
        g.c cVar = new g.c();
        c.a aVar = new c.a();
        luaj.h hVarO = O();
        cVar.f109b = hVarO;
        hVarO.h = i2;
        i1(cVar, aVar);
        c0(40);
        if (z) {
            c1("self");
            Q(1);
        }
        j1();
        c0(41);
        F1();
        cVar.f109b.i = this.f125c;
        Z(262, 265, i2);
        f0(kVar);
        d0();
    }

    void U0(c cVar) {
        r0(cVar.f132a);
        this.f129g.O(cVar.f135d, 2147483645, "items in a constructor");
        cVar.f135d++;
        cVar.f136e++;
    }

    void V() {
        LuaString luaStringK2 = LuaString.K2("break");
        d dVar = this.l;
        f[] fVarArrD = g.a.D(dVar.f141e, dVar.f142f + 1);
        dVar.f141e = fVarArrD;
        d dVar2 = this.l;
        int i2 = dVar2.f142f;
        dVar2.f142f = i2 + 1;
        u0(this.l.f141e[d1(fVarArrD, i2, luaStringK2, 0, this.f129g.f114g)]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0130, code lost:
    
        h1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0135, code lost:
    
        if (r6.f124b == 61) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0137, code lost:
    
        return 61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0138, code lost:
    
        h1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x013d, code lost:
    
        return 282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x013e, code lost:
    
        n1(r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0141, code lost:
    
        return 293;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int V0(g.g.h r7) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.g.V0(g.g$h):int");
    }

    void W(int i2) {
        if (this.f127e.f153a != i2) {
            l0(i2);
        }
    }

    void W0() {
        k kVar = new k();
        g.c cVar = this.f129g;
        b1(G1());
        Q(1);
        U(kVar, false, this.f125c);
        cVar.A0(cVar.n - 1).f93b = cVar.f114g;
    }

    void X(boolean z, String str) {
        if (z) {
            return;
        }
        J1(str);
    }

    void X0() {
        k kVar = new k();
        int iQ0 = 0;
        int i2 = 0;
        do {
            b1(G1());
            i2++;
        } while (L1(44));
        if (L1(61)) {
            iQ0 = q0(kVar);
        } else {
            kVar.f156a = 0;
        }
        P(i2, iQ0, kVar);
        Q(i2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class g9.g
    	at g9.j.l(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:17)
    	at k4.a.y(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:78)
    	at ga.d.o(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:186)
    	at ga.c.apply(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:1776)
    	at ga.d.c(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:30)
     */
    void Y(e eVar, k kVar) {
        g.c cVar = this.f129g;
        short s2 = cVar.p;
        boolean z = false;
        while (eVar != null) {
            k kVar2 = eVar.f144b;
            if (kVar2.f156a == 9) {
                k.a aVar = kVar2.f157b;
                short s3 = aVar.f162c;
                int i2 = kVar.f156a;
                if (s3 == i2 && aVar.f161b == kVar.f157b.f164e) {
                    aVar.f162c = (short) 7;
                    aVar.f161b = s2;
                    z = true;
                }
                if (i2 == 7 && aVar.f160a == kVar.f157b.f164e) {
                    aVar.f160a = s2;
                    z = true;
                }
            }
            eVar = eVar.f143a;
        }
        if (z) {
            cVar.T(kVar.f156a == 7 ? 0 : 5, s2, kVar.f157b.f164e, 0);
            cVar.b1(1);
        }
    }

    void Y0() {
        g.a.C(this.f128f.f153a == 289);
        i iVar = this.f128f;
        iVar.f153a = V0(iVar.f154b);
    }

    void Z(int i2, int i3, int i4) {
        if (L1(i2)) {
            return;
        }
        if (i4 == this.f125c) {
            l0(i2);
            return;
        }
        J1(this.h.e(N(M1(i2)) + " expected (to close " + N(M1(i3)) + " at line " + i4 + ')'));
    }

    boolean a0(String str) {
        if (str.indexOf(this.f124b) < 0) {
            return false;
        }
        w1();
        return true;
    }

    public void a1(g.c cVar) {
        i1(cVar, new c.a());
        this.f129g.f109b.k = 1;
        k kVar = new k();
        kVar.b(7, 0);
        this.f129g.O0(this.n, kVar);
        g1();
        F1();
        W(289);
        d0();
    }

    void b0(k kVar) {
        g0(kVar, G1());
    }

    void b1(LuaString luaString) {
        int iS1 = s1(luaString);
        this.f129g.O(this.l.f138b + 1, 200, "local variables");
        d dVar = this.l;
        j[] jVarArr = dVar.f137a;
        if (jVarArr == null || dVar.f138b + 1 > jVarArr.length) {
            dVar.f137a = g.a.J(jVarArr, Math.max(1, dVar.f138b * 2));
        }
        d dVar2 = this.l;
        j[] jVarArr2 = dVar2.f137a;
        int i2 = dVar2.f138b;
        dVar2.f138b = i2 + 1;
        jVarArr2[i2] = new j(iS1);
    }

    void c0(int i2) {
        W(i2);
        g1();
    }

    void c1(String str) {
        b1(e1(str));
    }

    void d0() {
        g.c cVar = this.f129g;
        luaj.h hVar = cVar.f109b;
        cVar.c1(0, 0);
        cVar.K0();
        hVar.f425b = g.a.F(hVar.f425b, cVar.f114g);
        hVar.f427d = g.a.F(hVar.f427d, cVar.f114g);
        hVar.f424a = g.a.K(hVar.f424a, cVar.j);
        hVar.f426c = g.a.L(hVar.f426c, cVar.k);
        hVar.f428e = g.a.G(hVar.f428e, cVar.m);
        hVar.f429f = g.a.H(hVar.f429f, cVar.o);
        g.a.C(cVar.f113f == null);
        this.f129g = cVar.f111d;
    }

    int d1(f[] fVarArr, int i2, LuaString luaString, int i3, int i4) {
        fVarArr[i2] = new f(luaString, i4, i3, this.f129g.n);
        return i2;
    }

    void e0(int i2, f fVar) {
        g.c cVar = this.f129g;
        f[] fVarArr = this.l.f139c;
        f fVar2 = fVarArr[i2];
        g.a.C(fVar2.f145a.P0(fVar.f145a));
        short s2 = fVar2.f148d;
        if (s2 < fVar.f148d) {
            LuaString luaString = cVar.A0(s2).f92a;
            x1(this.h.e("<goto " + fVar2.f145a + "> at line " + fVar2.f147c + " jumps into the scope of local '" + luaString.g0() + '\''));
        }
        cVar.T0(fVar2.f146b, fVar.f146b);
        System.arraycopy(fVarArr, i2 + 1, fVarArr, i2, (this.l.f140d - i2) - 1);
        d dVar = this.l;
        int i3 = dVar.f140d - 1;
        dVar.f140d = i3;
        fVarArr[i3] = null;
    }

    LuaString e1(String str) {
        return this.h.c(str);
    }

    void f0(k kVar) {
        g.c cVar = this.f129g.f111d;
        kVar.b(11, cVar.U(37, 0, cVar.k - 1));
        cVar.o0(kVar);
    }

    LuaString f1(char[] cArr, int i2, int i3) {
        return this.h.c(new String(cArr, i2, i3));
    }

    void g0(k kVar, LuaString luaString) {
        kVar.b(4, this.f129g.m1(luaString));
    }

    void g1() {
        this.f126d = this.f125c;
        i iVar = this.f128f;
        if (iVar.f153a != 289) {
            this.f127e.a(iVar);
            this.f128f.f153a = 289;
        } else {
            i iVar2 = this.f127e;
            iVar2.f153a = V0(iVar2.f154b);
        }
    }

    int h0() {
        k kVar = new k();
        r0(kVar);
        if (kVar.f156a == 1) {
            kVar.f156a = 3;
        }
        this.f129g.C0(kVar);
        return kVar.f159d.f123a;
    }

    void h1() {
        try {
            this.f124b = this.i.read();
        } catch (IOException e2) {
            e2.printStackTrace();
            this.f124b = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0028 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void i0(g.g.k r9) {
        /*
            r8 = this;
            g.c r0 = r8.f129g
            int r1 = r8.f125c
            r2 = 11
            r3 = 0
            int r4 = r0.T(r2, r3, r3, r3)
            g.g$c r5 = new g.g$c
            r5.<init>()
            r5.f136e = r3
            r5.f134c = r3
            r5.f135d = r3
            r5.f133b = r9
            r9.b(r2, r4)
            g.g$k r2 = r5.f132a
            r2.b(r3, r3)
            r0.o0(r9)
            r9 = 123(0x7b, float:1.72E-43)
            r8.c0(r9)
        L28:
            g.g$k r2 = r5.f132a
            int r2 = r2.f156a
            if (r2 == 0) goto L35
            int r2 = r5.f136e
            if (r2 <= 0) goto L33
            goto L35
        L33:
            r2 = 0
            goto L36
        L35:
            r2 = 1
        L36:
            g.a.C(r2)
            g.g$i r2 = r8.f127e
            int r2 = r2.f153a
            r6 = 125(0x7d, float:1.75E-43)
            if (r2 != r6) goto L42
            goto L74
        L42:
            r0.R(r5)
            g.g$i r2 = r8.f127e
            int r2 = r2.f153a
            r7 = 91
            if (r2 == r7) goto L61
            r7 = 292(0x124, float:4.09E-43)
            if (r2 == r7) goto L55
        L51:
            r8.U0(r5)
            goto L64
        L55:
            r8.Y0()
            g.g$i r2 = r8.f128f
            int r2 = r2.f153a
            r7 = 61
            if (r2 == r7) goto L61
            goto L51
        L61:
            r8.r1(r5)
        L64:
            r2 = 44
            boolean r2 = r8.L1(r2)
            if (r2 != 0) goto L28
            r2 = 59
            boolean r2 = r8.L1(r2)
            if (r2 != 0) goto L28
        L74:
            r8.Z(r6, r9, r1)
            r0.J0(r5)
            g.d r9 = new g.d
            luaj.h r0 = r0.f109b
            int[] r0 = r0.f425b
            r9.<init>(r0, r4)
            int r0 = r5.f135d
            int r0 = Z0(r0)
            g.a.x(r9, r0)
            int r0 = r5.f134c
            int r0 = Z0(r0)
            g.a.z(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.g.i0(g.g$k):void");
    }

    void i1(g.c cVar, c.a aVar) {
        cVar.f111d = this.f129g;
        cVar.f112e = this;
        this.f129g = cVar;
        cVar.f114g = 0;
        cVar.h = -1;
        cVar.i = new g.e(-1);
        cVar.p = (short) 0;
        cVar.j = 0;
        cVar.k = 0;
        cVar.o = (short) 0;
        cVar.m = (short) 0;
        cVar.n = (short) 0;
        cVar.l = this.l.f138b;
        cVar.f113f = null;
        luaj.h hVar = cVar.f109b;
        hVar.f430g = this.m;
        hVar.l = 2;
        cVar.j0(aVar, false);
    }

    boolean j0() {
        int i2 = this.f124b;
        return i2 == 10 || i2 == 13;
    }

    void j1() {
        g.c cVar = this.f129g;
        luaj.h hVar = cVar.f109b;
        int i2 = 0;
        hVar.k = 0;
        if (this.f127e.f153a != 41) {
            do {
                int i3 = this.f127e.f153a;
                if (i3 == 281) {
                    g1();
                    hVar.k = 1;
                } else if (i3 != 292) {
                    J1("<name> or " + M("...") + " expected");
                } else {
                    b1(G1());
                    i2++;
                }
                if (hVar.k != 0) {
                    break;
                }
            } while (L1(44));
        }
        Q(i2);
        short s2 = cVar.n;
        hVar.j = s2;
        cVar.b1(s2);
    }

    void k0() {
        h.a aVar = this.h;
        int i2 = aVar.f166a + 1;
        aVar.f166a = i2;
        if (i2 > 200) {
            T0("chunk has too many syntax levels", 0);
        }
    }

    void k1(k kVar) {
        int i2 = this.f127e.f153a;
        if (i2 != 40) {
            if (i2 != 292) {
                J1("unexpected symbol");
                return;
            } else {
                A1(kVar);
                return;
            }
        }
        int i3 = this.f125c;
        g1();
        r0(kVar);
        Z(41, 40, i3);
        this.f129g.i0(kVar);
    }

    void l0(int i2) {
        J1(this.h.e(N(M1(i2)) + " expected"));
    }

    void l1(h hVar, int i2) {
        String str;
        int i3;
        w1();
        if (j0()) {
            J0();
        }
        boolean z = false;
        while (!z) {
            int i4 = this.f124b;
            if (i4 == -1) {
                str = hVar != null ? "unfinished long string" : "unfinished long comment";
                i3 = 289;
            } else if (i4 == 10 || i4 == 13) {
                v1(10);
                J0();
                if (hVar == null) {
                    this.k = 0;
                }
            } else {
                i3 = 91;
                if (i4 != 91) {
                    if (i4 != 93) {
                        if (hVar != null) {
                            w1();
                        } else {
                            h1();
                        }
                    } else if (C1() == i2) {
                        w1();
                        z = true;
                    }
                } else if (C1() == i2) {
                    w1();
                    if (i2 == 0) {
                        str = "nesting of [[...]] is deprecated";
                    }
                }
            }
            T0(str, i3);
        }
        if (hVar != null) {
            int i5 = i2 + 2;
            hVar.f152b = this.h.d(LuaString.n3(this.j, i5, this.k - (i5 * 2)));
        }
    }

    void m0(int i2, String str) {
        v1(92);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.q[i3];
            if (i4 == -1) {
                break;
            }
            v1(i4);
        }
        T0(str, 293);
    }

    void m1(h hVar, boolean z) {
        double d2;
        LuaValue luaValueJ2;
        int i2 = this.f124b;
        w1();
        boolean z2 = i2 == 48 && a0("Xx");
        String str = z2 ? "Pp" : "Ee";
        while (true) {
            if (a0(str)) {
                a0("+-");
                z = false;
            }
            int i3 = this.f124b;
            if ((i3 >= 48 && i3 <= 57) || (z2 && ((i3 >= 97 && i3 <= 102) || (i3 >= 65 && i3 <= 70)))) {
                w1();
            } else {
                if (i3 != 46) {
                    break;
                }
                w1();
                z = false;
            }
        }
        if (!z2 && z && this.k > 19) {
            z = false;
        }
        try {
            if (z2) {
                b bVar = this.p;
                bVar.f130a = this.j;
                bVar.f131b = this.k;
                luaValueJ2 = LuaValue.N1(bVar);
            } else {
                if (z) {
                    char[] cArr = this.j;
                    int i4 = this.k;
                    long j2 = 0;
                    if (i4 != 19) {
                        for (int i5 = 0; i5 < i4; i5++) {
                            j2 = (j2 * 10) + ((long) (cArr[i5] - '0'));
                        }
                        luaValueJ2 = LuaLong.I2(j2);
                    } else {
                        for (int i6 = 0; i6 < 18; i6++) {
                            j2 = (j2 * 10) + ((long) (cArr[i6] - '0'));
                        }
                        long j3 = (10 * j2) + ((long) (cArr[18] - '0'));
                        if (j3 < j2) {
                            d2 = Double.parseDouble(new String(cArr, 0, i4));
                        } else {
                            luaValueJ2 = LuaLong.I2(j3);
                        }
                    }
                } else {
                    d2 = Double.parseDouble(new String(this.j, 0, this.k));
                }
                luaValueJ2 = LuaDouble.J2(d2);
            }
            hVar.f151a = luaValueJ2;
        } catch (NumberFormatException e2) {
            T0("malformed number (" + e2.getMessage() + ")", 290);
        }
    }

    void n0(int i2, int i3, String str) {
        int[] iArr = this.q;
        iArr[0] = 117;
        iArr[1] = i2;
        m0(i3, str);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x001f. Please report as an issue. */
    /*  JADX ERROR: JadxRuntimeException in pass: o
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at ba.k.h(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:720)
        	at ba.d.a(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:540)
        	at ba.d.a(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:692)
        */
    void n1(int r6, g.g.h r7) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.g.n1(int, g.g$h):void");
    }

    void o0(int i2, String str) {
        n0(123, i2, str);
    }

    int o1() {
        int i2 = 0;
        int i3 = 0;
        while (i2 < 3 && O0(this.f124b)) {
            int[] iArr = this.q;
            int i4 = this.f124b;
            iArr[i2] = i4;
            i3 = ((i3 * 10) + i4) - 48;
            h1();
            i2++;
        }
        if (i3 > 255) {
            this.q[i2] = this.f124b;
            m0(i2 + 1, "decimal escape too large");
        }
        return i3;
    }

    int p0() {
        k kVar = new k();
        r0(kVar);
        int i2 = kVar.f156a;
        this.f129g.o0(kVar);
        return i2;
    }

    int p1() {
        int iH0 = 0;
        for (int i2 = 1; i2 < 3; i2++) {
            h1();
            int[] iArr = this.q;
            int i3 = this.f124b;
            iArr[i2] = i3;
            if (!Q0(i3)) {
                this.q[0] = 120;
                m0(i2 + 1, "hexadecimal digit expected");
            }
            iH0 = (iH0 << 4) + H0(i3);
        }
        return iH0;
    }

    int q0(k kVar) {
        r0(kVar);
        int i2 = 1;
        while (L1(44)) {
            this.f129g.o0(kVar);
            r0(kVar);
            i2++;
        }
        return i2;
    }

    void q1() {
        int i2;
        h1();
        int i3 = this.f124b;
        if (i3 != 123) {
            n0(i3, 2, "missing '{', got '" + ((char) i3) + "'");
        }
        int i4 = 2;
        int iH0 = 0;
        while (true) {
            h1();
            if (i4 == 23) {
                o0(i4, "unicode escape too long");
            }
            int[] iArr = this.q;
            i2 = this.f124b;
            iArr[i4] = i2;
            if (!Q0(i2)) {
                break;
            }
            iH0 = (iH0 << 4) + H0(i2);
            if (iH0 > 1114111) {
                o0(i4 + 1, "UTF-8 value too large: 0x" + Integer.toHexString(iH0) + " (max allowed = 0x" + Integer.toHexString(1114111) + ")");
            }
            i4++;
        }
        if (i4 == 2) {
            o0(3, "hexadecimal digit expected, got '" + ((char) i2) + "'");
        }
        if (i2 != 125) {
            o0(i4 + 1, "missing '}', got '" + ((char) i2) + "'");
        }
        for (byte b2 : new String(Character.toChars(iH0)).getBytes()) {
            v1(b2);
        }
        h1();
    }

    void r0(k kVar) {
        H1(kVar, 0);
    }

    void r1(c cVar) {
        g.c cVar2 = this.f129g;
        short s2 = cVar2.p;
        k kVar = new k();
        k kVar2 = new k();
        if (this.f127e.f153a == 292) {
            cVar2.O(cVar.f134c, 2147483645, "items in a constructor");
            b0(kVar);
        } else {
            Q1(kVar);
        }
        cVar.f134c++;
        c0(61);
        int iL0 = cVar2.l0(kVar);
        r0(kVar2);
        cVar2.T(10, cVar.f133b.f157b.f164e, iL0, cVar2.l0(kVar2));
        cVar2.p = s2;
    }

    void s0() {
        g.c cVar = this.f129g;
        e eVar = new e();
        I1(eVar.f144b);
        int i2 = this.f127e.f153a;
        if (i2 == 61 || i2 == 44) {
            eVar.f143a = null;
            R(eVar, 1);
        } else {
            X(eVar.f144b.f156a == 12, "syntax error");
            g.a.z(cVar.w0(eVar.f144b), 1);
        }
    }

    int s1(LuaString luaString) {
        g.c cVar = this.f129g;
        luaj.h hVar = cVar.f109b;
        f.b[] bVarArr = hVar.f428e;
        if (bVarArr == null || cVar.m + 1 > bVarArr.length) {
            hVar.f428e = g.a.G(bVarArr, (cVar.m * 2) + 1);
        }
        hVar.f428e[cVar.m] = new f.b(luaString, 0, 0);
        short s2 = cVar.m;
        cVar.m = (short) (s2 + 1);
        return s2;
    }

    void t0(k kVar) {
        g.c cVar = this.f129g;
        k kVar2 = new k();
        cVar.n0(kVar);
        g1();
        b0(kVar2);
        cVar.E0(kVar, kVar2);
    }

    void t1(int i2) {
        g.c cVar = this.f129g;
        int iZ0 = cVar.z0();
        c.a aVar = new c.a();
        c.a aVar2 = new c.a();
        cVar.j0(aVar, true);
        cVar.j0(aVar2, false);
        g1();
        F1();
        Z(277, 273, i2);
        int iH0 = h0();
        if (aVar2.f119e) {
            cVar.S0(iH0, aVar2.f118d);
        }
        cVar.K0();
        cVar.T0(iH0, iZ0);
        cVar.K0();
    }

    void u0(f fVar) {
        f[] fVarArr = this.l.f139c;
        int i2 = this.f129g.f113f.f117c;
        while (i2 < this.l.f140d) {
            if (fVarArr[i2].f145a.P0(fVar.f145a)) {
                e0(i2, fVar);
            } else {
                i2++;
            }
        }
    }

    void u1() {
        int iQ0;
        g.c cVar = this.f129g;
        k kVar = new k();
        int iM0 = 0;
        if (T(true) || this.f127e.f153a == 59) {
            iQ0 = 0;
        } else {
            iQ0 = q0(kVar);
            if (G0(kVar.f156a)) {
                cVar.h1(kVar);
                if (kVar.f156a == 12 && iQ0 == 1) {
                    g.a.B(cVar.w0(kVar), 30);
                    g.a.C(luaj.b.c(cVar.v0(kVar)) == cVar.n);
                }
                iM0 = cVar.n;
                iQ0 = -1;
            } else if (iQ0 == 1) {
                iM0 = cVar.m0(kVar);
            } else {
                cVar.o0(kVar);
                short s2 = cVar.n;
                g.a.C(iQ0 == cVar.p - s2);
                iM0 = s2;
            }
        }
        cVar.c1(iM0, iQ0);
        L1(59);
    }

    boolean v0(int i2) {
        c.a aVar = this.f129g.f113f;
        d dVar = this.l;
        f fVar = dVar.f139c[i2];
        for (int i3 = aVar.f116b; i3 < dVar.f142f; i3++) {
            f fVar2 = dVar.f141e[i3];
            if (fVar2.f145a.P0(fVar.f145a)) {
                short s2 = fVar.f148d;
                short s3 = fVar2.f148d;
                if (s2 > s3 && (aVar.f119e || dVar.f142f > aVar.f116b)) {
                    this.f129g.S0(fVar.f146b, s3);
                }
                e0(i2, fVar2);
                return true;
            }
        }
        return false;
    }

    void v1(int i2) {
        char[] cArrE = this.j;
        int i3 = this.k;
        if (cArrE == null || i3 + 1 > cArrE.length) {
            cArrE = g.a.E(cArrE, (i3 * 2) + 1);
            this.j = cArrE;
        }
        cArrE[i3] = (char) i2;
        this.k = i3 + 1;
    }

    void w0(int i2, int i3, int i4, boolean z) {
        int i5;
        c.a aVar = new c.a();
        g.c cVar = this.f129g;
        Q(3);
        c0(259);
        int iV = z ? cVar.V(33, i2, -1) : cVar.H0();
        cVar.j0(aVar, false);
        Q(i4);
        cVar.b1(i4);
        S();
        cVar.K0();
        cVar.W0(iV);
        if (z) {
            i5 = 32;
        } else {
            cVar.T(34, i2, 0, i4);
            cVar.s0(i3);
            i2 += 2;
            i5 = 35;
        }
        cVar.T0(cVar.V(i5, i2, -1), iV + 1);
        cVar.s0(i3);
    }

    void w1() {
        v1(this.f124b);
        h1();
    }

    void x0(LuaString luaString) {
        g.c cVar = this.f129g;
        k kVar = new k();
        short s2 = cVar.p;
        c1("(for generator)");
        c1("(for state)");
        c1("(for control)");
        b1(luaString);
        int i2 = 4;
        while (L1(44)) {
            b1(G1());
            i2++;
        }
        c0(268);
        int i3 = this.f125c;
        P(3, q0(kVar), kVar);
        cVar.Q(3);
        w0(s2, i3, i2 - 3, false);
    }

    void x1(String str) {
        this.f127e.f153a = 0;
        J1(str);
    }

    void y0(LuaString luaString, int i2) {
        g.c cVar = this.f129g;
        short s2 = cVar.p;
        c1("(for index)");
        c1("(for limit)");
        c1("(for step)");
        b1(luaString);
        c0(61);
        p0();
        c0(44);
        p0();
        if (L1(44)) {
            p0();
        } else {
            cVar.W(cVar.p, cVar.R0(LuaLong.I2(1L)));
            cVar.b1(1);
        }
        w0(s2, i2, 1, true);
    }

    void y1(h.a aVar, int i2, InputStream inputStream, LuaString luaString) {
        this.o = (byte) 46;
        this.h = aVar;
        this.f128f.f153a = 289;
        this.i = inputStream;
        this.f129g = null;
        this.f125c = 1;
        this.f126d = 1;
        this.m = luaString;
        this.n = LuaValue.k;
        this.k = 0;
        this.f124b = i2;
        B1();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void z0(int r5) {
        /*
            r4 = this;
            g.c r0 = r4.f129g
            g.c$a r1 = new g.c$a
            r1.<init>()
            r2 = 1
            r0.j0(r1, r2)
            r4.g1()
            luaj.LuaString r1 = r4.G1()
            g.g$i r2 = r4.f127e
            int r2 = r2.f153a
            r3 = 44
            if (r2 == r3) goto L4f
            r3 = 61
            if (r2 == r3) goto L4b
            r3 = 268(0x10c, float:3.76E-43)
            if (r2 == r3) goto L4f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "="
            java.lang.String r2 = M(r2)
            r1.append(r2)
            java.lang.String r2 = " or "
            r1.append(r2)
            java.lang.String r2 = "in"
            java.lang.String r2 = M(r2)
            r1.append(r2)
            java.lang.String r2 = " expected"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r4.J1(r1)
            goto L52
        L4b:
            r4.y0(r1, r5)
            goto L52
        L4f:
            r4.x0(r1)
        L52:
            r1 = 262(0x106, float:3.67E-43)
            r2 = 264(0x108, float:3.7E-43)
            r4.Z(r1, r2, r5)
            r0.K0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.g.z0(int):void");
    }

    void z1(k kVar) {
        int i2;
        i iVar = this.f127e;
        int i3 = iVar.f153a;
        if (i3 == 123) {
            i0(kVar);
            return;
        }
        if (i3 != 263) {
            if (i3 == 265) {
                g1();
                U(kVar, false, this.f125c);
                return;
            }
            if (i3 == 270) {
                kVar.b(1, 0);
            } else if (i3 == 276) {
                i2 = 2;
            } else if (i3 == 281) {
                g.c cVar = this.f129g;
                X(cVar.f109b.k != 0, "cannot use " + M("...") + " outside a vararg function");
                kVar.b(13, cVar.T(38, 0, 1, 0));
            } else if (i3 == 290) {
                kVar.b(5, 0);
                kVar.f157b.b(this.f127e.f154b.f151a);
            } else {
                if (i3 != 293) {
                    I1(kVar);
                    return;
                }
                g0(kVar, iVar.f154b.f152b);
            }
            g1();
        }
        i2 = 3;
        kVar.b(i2, 0);
        g1();
    }
}
