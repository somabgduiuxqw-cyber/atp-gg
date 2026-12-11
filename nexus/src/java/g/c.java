package g;

import g.g;
import g.h;
import java.util.Hashtable;
import luaj.LuaString;
import luaj.LuaValue;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class c extends g.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    luaj.h f109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Hashtable f110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    a f113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f114g;
    int h;
    e i;
    int j;
    int k;
    int l;
    short m;
    short n;
    short o;
    short p;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        short f116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        short f117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        short f118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f120f;

        a() {
        }

        public String toString() {
            return "BlockCnt [firstlabel=" + ((int) this.f116b) + ", firstgoto=" + ((int) this.f117c) + ", nactvar=" + ((int) this.f118d) + ", upval=" + this.f119e + ", isloop=" + this.f120f + ']';
        }
    }

    c() {
    }

    static int k1(c cVar, LuaString luaString, g.k kVar, int i) {
        if (cVar == null) {
            return 0;
        }
        int iE1 = cVar.e1(luaString);
        if (iE1 >= 0) {
            kVar.b(7, iE1);
            if (i == 0) {
                cVar.L0(iE1);
            }
            return 7;
        }
        int iD1 = cVar.d1(luaString);
        if (iD1 < 0) {
            if (k1(cVar.f111d, luaString, kVar, 0) == 0) {
                return 0;
            }
            iD1 = cVar.O0(luaString, kVar);
        }
        kVar.b(8, iD1);
        return 8;
    }

    static boolean n1(int i) {
        return i == 6 || i == 7;
    }

    f.b A0(int i) {
        short s = this.f112e.l.f137a[this.l + i].f155a;
        g.a.C(s < this.m);
        return this.f109b.f428e[s];
    }

    void B0(g.k kVar) {
        i0(kVar);
        int i = kVar.f156a;
        c0(kVar.f158c, (i == 1 || i == 3) ? -1 : i != 10 ? I0(kVar, 1) : kVar.f157b.f164e);
        W0(kVar.f159d.f123a);
        kVar.f159d.f123a = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void C0(g.g.k r4) {
        /*
            r3 = this;
            r3.i0(r4)
            int r0 = r4.f156a
            r1 = 2
            r2 = -1
            if (r0 == r1) goto L21
            r1 = 10
            if (r0 == r1) goto L19
            r1 = 4
            if (r0 == r1) goto L21
            r1 = 5
            if (r0 == r1) goto L21
            r0 = 0
            int r0 = r3.I0(r4, r0)
            goto L22
        L19:
            r3.G0(r4)
            g.g$k$a r0 = r4.f157b
            int r0 = r0.f164e
            goto L22
        L21:
            r0 = -1
        L22:
            g.e r1 = r4.f159d
            r3.c0(r1, r0)
            g.e r0 = r4.f158c
            int r0 = r0.f123a
            r3.W0(r0)
            g.e r4 = r4.f158c
            r4.f123a = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.c.C0(g.g$k):void");
    }

    boolean D0(int i) {
        return i == 12 || i == 13;
    }

    void E0(g.k kVar, g.k kVar2) {
        g.k.a aVar = kVar.f157b;
        aVar.f161b = (short) aVar.f164e;
        aVar.f160a = (short) l0(kVar2);
        int i = kVar.f156a;
        g.a.C(i == 8 || n1(i));
        kVar.f157b.f162c = (short) (kVar.f156a != 8 ? 7 : 8);
        kVar.f156a = 9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void F0(int r1, g.g.k r2) {
        /*
            r0 = this;
            switch(r1) {
                case 0: goto L16;
                case 1: goto L16;
                case 2: goto L16;
                case 3: goto L16;
                case 4: goto L16;
                case 5: goto L16;
                case 6: goto L12;
                default: goto L3;
            }
        L3:
            switch(r1) {
                case 13: goto Le;
                case 14: goto La;
                case 15: goto L16;
                case 16: goto L16;
                case 17: goto L16;
                case 18: goto L16;
                case 19: goto L16;
                case 20: goto L16;
                default: goto L6;
            }
        L6:
            r0.l0(r2)
            goto L1d
        La:
            r0.B0(r2)
            goto L1d
        Le:
            r0.C0(r2)
            goto L1d
        L12:
            r0.o0(r2)
            goto L1d
        L16:
            boolean r1 = r2.c()
            if (r1 != 0) goto L1d
            goto L6
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.c.F0(int, g.g$k):void");
    }

    void G0(g.k kVar) {
        d dVarY0 = y0(kVar.f157b.f164e);
        g.a.C((!luaj.b.r(luaj.b.i(dVarY0.a())) || luaj.b.i(dVarY0.a()) == 28 || luaj.b.i(dVarY0.a()) == 27) ? false : true);
        g.a.v(dVarY0, luaj.b.c(dVarY0.a()) == 0 ? 1 : 0);
    }

    int H0() {
        e eVar = this.i;
        int i = eVar.f123a;
        eVar.f123a = -1;
        e eVar2 = new e(V(23, 0, -1));
        c0(eVar2, i);
        return eVar2.f123a;
    }

    int I0(g.k kVar, int i) {
        if (kVar.f156a == 11) {
            int iV0 = v0(kVar);
            if (luaj.b.i(iV0) == 20) {
                this.f114g--;
                return d0(27, luaj.b.e(iV0), 0, i != 0 ? 0 : 1);
            }
        }
        f0(kVar);
        t0(kVar);
        return d0(28, 255, kVar.f157b.f164e, i);
    }

    void J0(g.c cVar) {
        if (cVar.f136e == 0) {
            return;
        }
        if (D0(cVar.f132a.f156a)) {
            h1(cVar.f132a);
            g1(cVar.f133b.f157b.f164e, cVar.f135d, -1);
            cVar.f135d--;
        } else {
            g.k kVar = cVar.f132a;
            if (kVar.f156a != 0) {
                o0(kVar);
            }
            g1(cVar.f133b.f157b.f164e, cVar.f135d, cVar.f136e);
        }
    }

    void K0() {
        a aVar = this.f113f;
        if (aVar.f115a != null && aVar.f119e) {
            int iH0 = H0();
            S0(iH0, aVar.f118d);
            W0(iH0);
        }
        if (aVar.f120f) {
            this.f112e.V();
        }
        this.f113f = aVar.f115a;
        a1(aVar.f118d);
        g.a.C(aVar.f118d == this.n);
        this.p = this.n;
        g gVar = this.f112e;
        g.d dVar = gVar.l;
        dVar.f142f = aVar.f116b;
        if (aVar.f115a != null) {
            M0(aVar);
            return;
        }
        short s = aVar.f117c;
        if (s < dVar.f140d) {
            gVar.O1(dVar.f139c[s], this, aVar);
        }
    }

    void L0(int i) {
        a aVar = this.f113f;
        while (aVar.f118d > i) {
            aVar = aVar.f115a;
        }
        aVar.f119e = true;
    }

    int M(LuaValue luaValue) {
        Hashtable hashtable = this.f110c;
        if (hashtable == null) {
            hashtable = new Hashtable();
            this.f110c = hashtable;
        } else {
            Integer num = (Integer) hashtable.get(luaValue);
            if (num != null) {
                return num.intValue();
            }
        }
        int i = this.j;
        hashtable.put(luaValue, Integer.valueOf(i));
        luaj.h hVar = this.f109b;
        LuaValue[] luaValueArr = hVar.f424a;
        if (luaValueArr == null || this.j + 1 >= luaValueArr.length) {
            hVar.f424a = g.a.K(luaValueArr, (this.j * 2) + 1);
        }
        LuaValue[] luaValueArr2 = hVar.f424a;
        int i2 = this.j;
        this.j = i2 + 1;
        luaValueArr2[i2] = luaValue;
        return i;
    }

    void M0(a aVar) {
        int i = aVar.f117c;
        g.f[] fVarArr = this.f112e.l.f139c;
        while (i < this.f112e.l.f140d) {
            g.f fVar = fVarArr[i];
            short s = fVar.f148d;
            short s2 = aVar.f118d;
            if (s > s2) {
                if (aVar.f119e) {
                    S0(fVar.f146b, s2);
                }
                fVar.f148d = aVar.f118d;
            }
            if (!this.f112e.v0(i)) {
                i++;
            }
        }
    }

    int N(boolean z) {
        return M(z ? LuaValue.f256d : LuaValue.f257e);
    }

    boolean N0(int i) {
        while (i != -1) {
            if (luaj.b.i(y0(i).a()) != 28) {
                return true;
            }
            i = x0(i);
        }
        return false;
    }

    void O(int i, int i2, String str) {
        if (i > i2) {
            k0(i2, str);
        }
    }

    int O0(LuaString luaString, g.k kVar) {
        O(this.o + 1, 255, "upvalues");
        luaj.h hVar = this.f109b;
        f.d[] dVarArr = hVar.f429f;
        if (dVarArr == null || this.o + 1 > dVarArr.length) {
            short s = this.o;
            hVar.f429f = g.a.H(dVarArr, s > 0 ? s * 2 : 1);
        }
        this.f109b.f429f[this.o] = new f.d(luaString, kVar.f156a == 7, kVar.f157b.f164e);
        short s2 = this.o;
        this.o = (short) (s2 + 1);
        return s2;
    }

    void P(g.f[] fVarArr, int i, LuaString luaString) {
        for (int i2 = this.f113f.f116b; i2 < i; i2++) {
            if (luaString.P0(fVarArr[i2].f145a)) {
                this.f112e.x1(this.f112e.h.e("label '" + luaString + "' already defined on line " + fVarArr[i2].f147c));
            }
        }
    }

    void P0(int i, int i2) {
        int i3 = i + i2;
        int i4 = i3 - 1;
        int i5 = this.f114g;
        if (i5 > this.h && i5 > 0) {
            int i6 = this.f109b.f425b[i5 - 1];
            if (luaj.b.i(i6) == 4) {
                int iC = luaj.b.c(i6);
                int iE = luaj.b.e(i6) + iC;
                if ((iC <= i && i <= iE + 1) || (i <= iC && iC <= i3)) {
                    if (iC < i) {
                        i = iC;
                    }
                    if (iE > i4) {
                        i4 = iE;
                    }
                    d dVar = new d(this.f109b.f425b, this.f114g - 1);
                    g.a.v(dVar, i);
                    g.a.x(dVar, i4 - i);
                    return;
                }
            }
        }
        T(4, i, i2 - 1, 0);
    }

    void Q(int i) {
        int i2 = this.p + i;
        if (i2 > this.f109b.l) {
            if (i2 >= 250) {
                this.f112e.J1("function or expression needs too many registers");
            }
            this.f109b.l = i2;
        }
    }

    int Q0() {
        return M(LuaValue.f255c);
    }

    void R(g.c cVar) {
        g.k kVar = cVar.f132a;
        if (kVar.f156a == 0) {
            return;
        }
        o0(kVar);
        cVar.f132a.f156a = 0;
        int i = cVar.f136e;
        if (i == 50) {
            g1(cVar.f133b.f157b.f164e, cVar.f135d, i);
            cVar.f136e = 0;
        }
    }

    int R0(LuaValue luaValue) {
        return M(luaValue);
    }

    int S(int i, int i2) {
        luaj.h hVar = this.f109b;
        h0();
        int[] iArr = hVar.f425b;
        if (iArr == null || this.f114g + 1 > iArr.length) {
            hVar.f425b = g.a.F(iArr, (this.f114g * 2) + 1);
        }
        int[] iArr2 = hVar.f425b;
        int i3 = this.f114g;
        iArr2[i3] = i;
        int[] iArr3 = hVar.f427d;
        if (iArr3 == null || i3 + 1 > iArr3.length) {
            hVar.f427d = g.a.F(iArr3, (i3 * 2) + 1);
        }
        int[] iArr4 = hVar.f427d;
        int i4 = this.f114g;
        iArr4[i4] = i2;
        this.f114g = i4 + 1;
        return i4;
    }

    void S0(int i, int i2) {
        int i3 = i2 + 1;
        while (i != -1) {
            int iX0 = x0(i);
            g.a.C(luaj.b.i(this.f109b.f425b[i]) == 23 && (luaj.b.c(this.f109b.f425b[i]) == 0 || luaj.b.c(this.f109b.f425b[i]) >= i3));
            g.a.w(this.f109b.f425b, i, i3);
            i = iX0;
        }
    }

    int T(int i, int i2, int i3, int i4) {
        g.a.C(luaj.b.p(i) == 0);
        g.a.C(luaj.b.n(i) != 0 || i3 == 0);
        g.a.C(luaj.b.o(i) != 0 || i4 == 0);
        return S(g.a.s(i, i2, i3, i4), this.f112e.f126d);
    }

    void T0(int i, int i2) {
        int i3 = this.f114g;
        if (i2 == i3) {
            W0(i);
        } else {
            g.a.C(i2 < i3);
            U0(i, i2, 255, i2);
        }
    }

    int U(int i, int i2, int i3) {
        boolean z = false;
        g.a.C(luaj.b.p(i) == 1 || luaj.b.p(i) == 2);
        g.a.C(luaj.b.o(i) == 0);
        if (i3 >= 0 && i3 <= 262143) {
            z = true;
        }
        g.a.C(z);
        return S(g.a.t(i, i2, i3), this.f112e.f126d);
    }

    void U0(int i, int i2, int i3, int i4) {
        while (i != -1) {
            int iX0 = x0(i);
            if (V0(i, i3)) {
                r0(i, i2);
            } else {
                r0(i, i4);
            }
            i = iX0;
        }
    }

    int V(int i, int i2, int i3) {
        return U(i, i2, i3 + 131071);
    }

    boolean V0(int i, int i2) {
        d dVarY0 = y0(i);
        if (luaj.b.i(dVarY0.a()) != 28) {
            return false;
        }
        if (i2 == 255 || i2 == luaj.b.e(dVarY0.a())) {
            dVarY0.b(g.a.s(27, luaj.b.e(dVarY0.a()), 0, luaj.b.g(dVarY0.a())));
            return true;
        }
        g.a.v(dVarY0, i2);
        return true;
    }

    int W(int i, int i2) {
        if (i2 <= 262143) {
            return U(1, i, i2);
        }
        int iU = U(2, i, 0);
        a0(i2);
        return iU;
    }

    void W0(int i) {
        z0();
        c0(this.i, i);
    }

    int X(int i, int i2, int i3) {
        z0();
        return T(3, i, i2, i3);
    }

    void X0(int i, g.k kVar, g.k kVar2, int i2) {
        int i3;
        e eVar;
        e eVar2;
        switch (i) {
            case ModuleInfo.STATE_IDLE /* 0 */:
                i3 = 13;
                Y(i3, kVar, kVar2, i2);
                break;
            case 1:
                i3 = 14;
                Y(i3, kVar, kVar2, i2);
                break;
            case ModuleInfo.STATE_FINISHED /* 2 */:
                i3 = 15;
                Y(i3, kVar, kVar2, i2);
                break;
            case ModuleInfo.STATE_STOPPED /* 3 */:
                i3 = 16;
                Y(i3, kVar, kVar2, i2);
                break;
            case ModuleInfo.STATE_ERROR /* 4 */:
                i3 = 17;
                Y(i3, kVar, kVar2, i2);
                break;
            case 5:
                i3 = 18;
                Y(i3, kVar, kVar2, i2);
                break;
            case 6:
                q0(kVar2);
                if (kVar2.f156a == 11 && luaj.b.i(v0(kVar2)) == 22) {
                    g.a.C(kVar.f157b.f164e == luaj.b.e(v0(kVar2)) - 1);
                    t0(kVar);
                    g.a.x(w0(kVar2), kVar.f157b.f164e);
                    kVar.f156a = 11;
                    kVar.f157b.f164e = kVar2.f157b.f164e;
                } else {
                    o0(kVar2);
                    Y(22, kVar, kVar2, i2);
                }
                break;
            case 7:
                Z(24, 0, kVar, kVar2);
                break;
            case 8:
                Z(24, 1, kVar, kVar2);
                break;
            case 9:
                Z(25, 1, kVar, kVar2);
                break;
            case 10:
                Z(26, 1, kVar, kVar2);
                break;
            case 11:
                Z(25, 0, kVar, kVar2);
                break;
            case 12:
                Z(26, 0, kVar, kVar2);
                break;
            case 13:
                g.a.C(kVar.f158c.f123a == -1);
                i0(kVar2);
                eVar = kVar2.f159d;
                eVar2 = kVar.f159d;
                c0(eVar, eVar2.f123a);
                kVar.d(kVar2);
                break;
            case 14:
                g.a.C(kVar.f159d.f123a == -1);
                i0(kVar2);
                eVar = kVar2.f158c;
                eVar2 = kVar.f158c;
                c0(eVar, eVar2.f123a);
                kVar.d(kVar2);
                break;
            case 15:
                i3 = 40;
                Y(i3, kVar, kVar2, i2);
                break;
            case 16:
                i3 = 42;
                Y(i3, kVar, kVar2, i2);
                break;
            case 17:
                i3 = 43;
                Y(i3, kVar, kVar2, i2);
                break;
            case 18:
                i3 = 44;
                Y(i3, kVar, kVar2, i2);
                break;
            case 19:
                i3 = 45;
                Y(i3, kVar, kVar2, i2);
                break;
            case 20:
                i3 = 46;
                Y(i3, kVar, kVar2, i2);
                break;
            default:
                g.a.C(false);
                break;
        }
    }

    void Y(int i, g.k kVar, g.k kVar2, int i2) {
        if (e0(i, kVar, kVar2)) {
            return;
        }
        int iL0 = (i == 19 || i == 21 || i == 41) ? 0 : l0(kVar2);
        int iL02 = l0(kVar);
        if (iL02 > iL0) {
            t0(kVar);
            t0(kVar2);
        } else {
            t0(kVar2);
            t0(kVar);
        }
        kVar.f157b.f164e = T(i, 0, iL02, iL0);
        kVar.f156a = 11;
        s0(i2);
    }

    void Y0(int i, g.k kVar, int i2) {
        int i3;
        g.k.a aVar;
        LuaValue luaValueA1;
        g.k kVar2 = new g.k();
        kVar2.b(5, 0);
        if (i == 0) {
            if (kVar.c()) {
                aVar = kVar.f157b;
                luaValueA1 = aVar.a().A1();
                aVar.b(luaValueA1);
                return;
            } else {
                m0(kVar);
                i3 = 19;
                Y(i3, kVar, kVar2, i2);
            }
        }
        if (i == 1) {
            b0(kVar);
            return;
        }
        if (i == 2) {
            m0(kVar);
            i3 = 21;
        } else if (i != 4) {
            g.a.C(false);
            return;
        } else {
            if (kVar.c()) {
                aVar = kVar.f157b;
                luaValueA1 = aVar.a().q0();
                aVar.b(luaValueA1);
                return;
            }
            m0(kVar);
            i3 = 41;
        }
        Y(i3, kVar, kVar2, i2);
    }

    void Z(int i, int i2, g.k kVar, g.k kVar2) {
        int iL0 = l0(kVar);
        int iL02 = l0(kVar2);
        t0(kVar2);
        t0(kVar);
        if (i2 == 0 && i != 24) {
            i2 = 1;
            iL02 = iL0;
            iL0 = iL02;
        }
        kVar.f157b.f164e = d0(i, i2, iL0, iL02);
        kVar.f156a = 10;
    }

    void Z0(int i) {
        while (i != -1) {
            V0(i, 255);
            i = x0(i);
        }
    }

    int a0(int i) {
        g.a.C(i <= 67108863);
        return S(g.a.u(39, i), this.f112e.f126d);
    }

    void a1(int i) {
        this.f112e.l.f138b -= this.n - i;
        while (true) {
            short s = this.n;
            if (s <= i) {
                return;
            }
            short s2 = (short) (s - 1);
            this.n = s2;
            A0(s2).f94c = this.f114g;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void b0(g.g.k r6) {
        /*
            r5 = this;
            r5.i0(r6)
            int r0 = r6.f156a
            r1 = 10
            if (r0 == r1) goto L30
            r1 = 11
            r2 = 0
            if (r0 == r1) goto L1b
            switch(r0) {
                case 1: goto L19;
                case 2: goto L15;
                case 3: goto L19;
                case 4: goto L15;
                case 5: goto L15;
                case 6: goto L1b;
                default: goto L11;
            }
        L11:
            g.a.C(r2)
            goto L33
        L15:
            r0 = 3
        L16:
            r6.f156a = r0
            goto L33
        L19:
            r0 = 2
            goto L16
        L1b:
            r5.f0(r6)
            r5.t0(r6)
            g.g$k$a r0 = r6.f157b
            r3 = 20
            int r4 = r0.f164e
            int r2 = r5.T(r3, r2, r4, r2)
            r0.f164e = r2
            r6.f156a = r1
            goto L33
        L30:
            r5.G0(r6)
        L33:
            g.e r0 = r6.f159d
            int r1 = r0.f123a
            g.e r2 = r6.f158c
            int r3 = r2.f123a
            r0.f123a = r3
            r2.f123a = r1
            int r0 = r0.f123a
            r5.Z0(r0)
            g.e r6 = r6.f158c
            int r6 = r6.f123a
            r5.Z0(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.c.b0(g.g$k):void");
    }

    void b1(int i) {
        Q(i);
        this.p = (short) (this.p + i);
    }

    void c0(e eVar, int i) {
        if (i == -1) {
            return;
        }
        int i2 = eVar.f123a;
        if (i2 == -1) {
            eVar.f123a = i;
            return;
        }
        while (true) {
            int iX0 = x0(i2);
            if (iX0 == -1) {
                r0(i2, i);
                return;
            }
            i2 = iX0;
        }
    }

    void c1(int i, int i2) {
        T(31, i, i2 + 1, 0);
    }

    int d0(int i, int i2, int i3, int i4) {
        T(i, i2, i3, i4);
        return H0();
    }

    int d1(LuaString luaString) {
        f.d[] dVarArr = this.f109b.f429f;
        for (int i = 0; i < this.o; i++) {
            if (dVarArr[i].f99a.P0(luaString)) {
                return i;
            }
        }
        return -1;
    }

    boolean e0(int i, g.k kVar, g.k kVar2) {
        LuaValue luaValueJ0;
        if (!kVar.c() || !kVar2.c() || ((i == 16 || i == 40 || i == 17) && kVar2.f157b.a().P0(LuaValue.f259g))) {
            return false;
        }
        LuaValue luaValueA = kVar.f157b.a();
        LuaValue luaValueA2 = kVar2.f157b.a();
        if (i != 21) {
            switch (i) {
                case 13:
                    luaValueJ0 = luaValueA.j0(luaValueA2);
                    break;
                case 14:
                    luaValueJ0 = luaValueA.r2(luaValueA2);
                    break;
                case 15:
                    luaValueJ0 = luaValueA.z1(luaValueA2);
                    break;
                case 16:
                    luaValueJ0 = luaValueA.O0(luaValueA2);
                    break;
                case 17:
                    luaValueJ0 = luaValueA.y1(luaValueA2);
                    break;
                case 18:
                    luaValueJ0 = luaValueA.Q1(luaValueA2);
                    break;
                case 19:
                    luaValueJ0 = luaValueA.A1();
                    break;
                default:
                    switch (i) {
                        case 40:
                            luaValueJ0 = luaValueA.Z0(luaValueA2);
                            break;
                        case 41:
                            if (!luaValueA.k1()) {
                                return false;
                            }
                            luaValueJ0 = luaValueA.q0();
                            break;
                            break;
                        case 42:
                            if (!luaValueA.k1() || !luaValueA2.k1()) {
                                return false;
                            }
                            luaValueJ0 = luaValueA.o0(luaValueA2);
                            break;
                            break;
                        case 43:
                            if (!luaValueA.k1() || !luaValueA2.k1()) {
                                return false;
                            }
                            luaValueJ0 = luaValueA.r0(luaValueA2);
                            break;
                            break;
                        case 44:
                            if (!luaValueA.k1() || !luaValueA2.k1()) {
                                return false;
                            }
                            luaValueJ0 = luaValueA.t0(luaValueA2);
                            break;
                            break;
                        case 45:
                            if (!luaValueA.k1() || !luaValueA2.k1()) {
                                return false;
                            }
                            luaValueJ0 = luaValueA.m2(luaValueA2);
                            break;
                            break;
                        case 46:
                            if (!luaValueA.k1() || !luaValueA2.k1()) {
                                return false;
                            }
                            luaValueJ0 = luaValueA.n2(luaValueA2);
                            break;
                            break;
                        default:
                            g.a.C(false);
                            luaValueJ0 = null;
                            break;
                    }
                    break;
            }
            if (luaValueJ0 != null && !Double.isNaN(luaValueJ0.x2())) {
                kVar.f157b.b(luaValueJ0);
                return true;
            }
        }
        return false;
    }

    int e1(LuaString luaString) {
        for (int i = this.n - 1; i >= 0; i--) {
            if (luaString.P0(A0(i).f92a)) {
                return i;
            }
        }
        return -1;
    }

    void f0(g.k kVar) {
        if (kVar.f156a != 6) {
            b1(1);
            g0(kVar, this.p - 1);
        }
    }

    void f1(g.k kVar, g.k kVar2) {
        m0(kVar);
        t0(kVar);
        short s = this.p;
        b1(2);
        T(12, s, kVar.f157b.f164e, l0(kVar2));
        t0(kVar2);
        kVar.f157b.f164e = s;
        kVar.f156a = 6;
    }

    void g0(g.k kVar, int i) {
        int iR0;
        i0(kVar);
        int i2 = kVar.f156a;
        if (i2 != 11) {
            z = true;
            boolean z = true;
            switch (i2) {
                case 1:
                    P0(i, 1);
                    break;
                case ModuleInfo.STATE_FINISHED /* 2 */:
                case ModuleInfo.STATE_STOPPED /* 3 */:
                    T(3, i, i2 != 2 ? 0 : 1, 0);
                    break;
                case ModuleInfo.STATE_ERROR /* 4 */:
                    iR0 = kVar.f157b.f164e;
                    W(i, iR0);
                    break;
                case 5:
                    iR0 = R0(kVar.f157b.a());
                    W(i, iR0);
                    break;
                case 6:
                    int i3 = kVar.f157b.f164e;
                    if (i != i3) {
                        T(0, i, i3, 0);
                    }
                    break;
                default:
                    if (i2 != 0 && i2 != 10) {
                        z = false;
                    }
                    g.a.C(z);
                    break;
            }
            return;
        }
        g.a.v(w0(kVar), i);
        kVar.f157b.f164e = i;
        kVar.f156a = 6;
    }

    void g1(int i, int i2, int i3) {
        int i4 = ((i2 - 1) / 50) + 1;
        if (i3 == -1) {
            i3 = 0;
        }
        if (i4 <= 511) {
            T(36, i, i3, i4);
        } else {
            T(36, i, i3, 0);
            S(i4, this.f112e.f126d);
        }
        this.p = (short) (i + 1);
    }

    void h0() {
        int i = this.i.f123a;
        int i2 = this.f114g;
        U0(i, i2, 255, i2);
        this.i.f123a = -1;
    }

    void h1(g.k kVar) {
        j1(kVar, -1);
    }

    void i0(g.k kVar) {
        g.k.a aVar;
        int iT;
        int i = kVar.f156a;
        int i2 = 6;
        if (i == 7) {
            kVar.f156a = 6;
            return;
        }
        if (i == 8) {
            aVar = kVar.f157b;
            iT = T(5, 0, aVar.f164e, 0);
        } else {
            if (i != 9) {
                if (i == 12 || i == 13) {
                    i1(kVar);
                    return;
                }
                return;
            }
            u0(kVar.f157b.f160a);
            g.k.a aVar2 = kVar.f157b;
            if (aVar2.f162c == 7) {
                u0(aVar2.f161b);
                i2 = 7;
            }
            aVar = kVar.f157b;
            iT = T(i2, 0, aVar.f161b, aVar.f160a);
        }
        aVar.f164e = iT;
        kVar.f156a = 11;
    }

    void i1(g.k kVar) {
        int i = kVar.f156a;
        if (i == 12) {
            kVar.f156a = 6;
            kVar.f157b.f164e = luaj.b.c(v0(kVar));
        } else if (i == 13) {
            g.a.x(w0(kVar), 2);
            kVar.f156a = 11;
        }
    }

    void j0(a aVar, boolean z) {
        aVar.f120f = z;
        short s = this.n;
        aVar.f118d = s;
        g.d dVar = this.f112e.l;
        aVar.f116b = (short) dVar.f142f;
        aVar.f117c = (short) dVar.f140d;
        aVar.f119e = false;
        aVar.f115a = this.f113f;
        this.f113f = aVar;
        g.a.C(this.p == s);
    }

    void j1(g.k kVar, int i) {
        int i2 = kVar.f156a;
        if (i2 == 12) {
            g.a.z(w0(kVar), i + 1);
        } else if (i2 == 13) {
            g.a.x(w0(kVar), i + 1);
            g.a.v(w0(kVar), this.p);
            b1(1);
        }
    }

    void k0(int i, String str) {
        h.a aVar;
        StringBuilder sb;
        String str2;
        if (this.f109b.h == 0) {
            aVar = this.f112e.h;
            sb = new StringBuilder();
            str2 = "main function has more than ";
        } else {
            aVar = this.f112e.h;
            sb = new StringBuilder();
            sb.append("function at line ");
            sb.append(this.f109b.h);
            str2 = " has more than ";
        }
        sb.append(str2);
        sb.append(i);
        sb.append(' ');
        sb.append(str);
        this.f112e.T0(aVar.e(sb.toString()), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int l0(g.g.k r7) {
        /*
            r6 = this;
            r6.q0(r7)
            int r0 = r7.f156a
            r1 = 255(0xff, float:3.57E-43)
            r2 = 2
            r3 = 4
            r4 = 1
            if (r0 == r4) goto L30
            if (r0 == r2) goto L30
            r5 = 3
            if (r0 == r5) goto L30
            if (r0 == r3) goto L25
            r2 = 5
            if (r0 == r2) goto L17
            goto L52
        L17:
            g.g$k$a r0 = r7.f157b
            luaj.LuaValue r2 = r0.a()
            int r2 = r6.R0(r2)
            r0.f164e = r2
            r7.f156a = r3
        L25:
            g.g$k$a r0 = r7.f157b
            int r0 = r0.f164e
            if (r0 > r1) goto L52
            int r7 = luaj.b.l(r0)
            return r7
        L30:
            int r5 = r6.j
            if (r5 > r1) goto L52
            g.g$k$a r1 = r7.f157b
            if (r0 != r4) goto L3d
            int r0 = r6.Q0()
            goto L45
        L3d:
            if (r0 != r2) goto L40
            goto L41
        L40:
            r4 = 0
        L41:
            int r0 = r6.N(r4)
        L45:
            r1.f164e = r0
            r7.f156a = r3
            g.g$k$a r7 = r7.f157b
            int r7 = r7.f164e
            int r7 = luaj.b.l(r7)
            return r7
        L52:
            int r7 = r6.m0(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: g.c.l0(g.g$k):int");
    }

    void l1(g.k kVar, g.k kVar2) {
        int i = kVar.f156a;
        if (i == 7) {
            t0(kVar2);
            p0(kVar2, kVar.f157b.f164e);
            return;
        }
        if (i == 8) {
            T(9, m0(kVar2), kVar.f157b.f164e, 0);
        } else if (i != 9) {
            g.a.C(false);
        } else {
            int i2 = kVar.f157b.f162c == 7 ? 10 : 8;
            int iL0 = l0(kVar2);
            g.k.a aVar = kVar.f157b;
            T(i2, aVar.f161b, aVar.f160a, iL0);
        }
        t0(kVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int m0(g.g.k r3) {
        /*
            r2 = this;
            r2.i0(r3)
            int r0 = r3.f156a
            r1 = 6
            if (r0 != r1) goto L1f
            boolean r0 = r3.a()
            if (r0 != 0) goto L13
        Le:
            g.g$k$a r3 = r3.f157b
            int r3 = r3.f164e
            return r3
        L13:
            g.g$k$a r0 = r3.f157b
            int r0 = r0.f164e
            short r1 = r2.n
            if (r0 < r1) goto L1f
            r2.p0(r3, r0)
            goto Le
        L1f:
            r2.o0(r3)
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: g.c.m0(g.g$k):int");
    }

    int m1(LuaString luaString) {
        return M(luaString);
    }

    void n0(g.k kVar) {
        if (kVar.f156a != 8 || kVar.a()) {
            m0(kVar);
        }
    }

    void o0(g.k kVar) {
        i0(kVar);
        t0(kVar);
        b1(1);
        p0(kVar, this.p - 1);
    }

    void p0(g.k kVar, int i) {
        int iX;
        int iX2;
        g0(kVar, i);
        if (kVar.f156a == 10) {
            c0(kVar.f158c, kVar.f157b.f164e);
        }
        if (kVar.a()) {
            if (N0(kVar.f158c.f123a) || N0(kVar.f159d.f123a)) {
                int iH0 = kVar.f156a == 10 ? -1 : H0();
                iX = X(i, 0, 1);
                iX2 = X(i, 1, 0);
                W0(iH0);
            } else {
                iX2 = -1;
                iX = -1;
            }
            int iZ0 = z0();
            U0(kVar.f159d.f123a, iZ0, i, iX);
            U0(kVar.f158c.f123a, iZ0, i, iX2);
        }
        e eVar = kVar.f159d;
        kVar.f158c.f123a = -1;
        eVar.f123a = -1;
        kVar.f157b.f164e = i;
        kVar.f156a = 6;
    }

    void q0(g.k kVar) {
        if (kVar.a()) {
            m0(kVar);
        } else {
            i0(kVar);
        }
    }

    void r0(int i, int i2) {
        d dVar = new d(this.f109b.f425b, i);
        int i3 = i2 - (i + 1);
        g.a.C(i2 != -1);
        if (Math.abs(i3) > 131071) {
            this.f112e.J1("control structure too long");
        }
        g.a.A(dVar, i3);
    }

    void s0(int i) {
        this.f109b.f427d[this.f114g - 1] = i;
    }

    void t0(g.k kVar) {
        if (kVar.f156a == 6) {
            u0(kVar.f157b.f164e);
        }
    }

    public String toString() {
        return "FuncState [pc=" + this.f114g + ", lasttarget=" + this.h + ", nk=" + this.j + ", np=" + this.k + ", firstlocal=" + this.l + ", nlocvars=" + ((int) this.m) + ", nactvar=" + ((int) this.n) + ", nups=" + ((int) this.o) + ", freereg=" + ((int) this.p) + ']';
    }

    void u0(int i) {
        if (luaj.b.k(i) || i < this.n) {
            return;
        }
        short s = (short) (this.p - 1);
        this.p = s;
        g.a.C(i == s);
    }

    int v0(g.k kVar) {
        return this.f109b.f425b[kVar.f157b.f164e];
    }

    d w0(g.k kVar) {
        return new d(this.f109b.f425b, kVar.f157b.f164e);
    }

    int x0(int i) {
        int iH = luaj.b.h(this.f109b.f425b[i]);
        if (iH == -1) {
            return -1;
        }
        return i + 1 + iH;
    }

    d y0(int i) {
        d dVar = new d(this.f109b.f425b, i);
        return (i < 1 || !luaj.b.r(luaj.b.i(dVar.f121a[dVar.f122b - 1]))) ? dVar : new d(dVar.f121a, dVar.f122b - 1);
    }

    int z0() {
        int i = this.f114g;
        this.h = i;
        return i;
    }
}
