package luaj.a;

import java.util.Hashtable;
import luaj.LuaString;
import luaj.LuaValue;
import luaj.al;
import luaj.ao;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    al f305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Hashtable f306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    h f308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f310g;
    int h;
    f i;
    int j;
    int k;
    int l;
    short m;
    short n;
    short o;
    short p;

    public String toString() {
        return "FuncState [pc=" + this.f310g + ", lasttarget=" + this.h + ", nk=" + this.j + ", np=" + this.k + ", firstlocal=" + this.l + ", nlocvars=" + ((int) this.m) + ", nactvar=" + ((int) this.n) + ", nups=" + ((int) this.o) + ", freereg=" + ((int) this.p) + ']';
    }

    c() {
    }

    e a(r rVar) {
        return new e(this.f305b.r, rVar.f353b.f360e);
    }

    int b(r rVar) {
        return this.f305b.r[rVar.f353b.f360e];
    }

    int b(int i, int i2, int i3) {
        return d(i, i2, 131071 + i3);
    }

    void c(r rVar) {
        a(rVar, -1);
    }

    void a(m[] mVarArr, int i, LuaString luaString) {
        for (int i2 = this.f309f.f312b; i2 < i; i2++) {
            if (luaString.T1(mVarArr[i2].f341a)) {
                this.f308e.f(this.f308e.i.b("label '" + luaString + "' already defined on line " + mVarArr[i2].f343c));
            }
        }
    }

    void a(int i, int i2, String str) {
        if (i > i2) {
            a(i2, str);
        }
    }

    void a(int i, String str) {
        String strB;
        if (this.f305b.x == 0) {
            strB = this.f308e.i.b("main function has more than " + i + ' ' + str);
        } else {
            strB = this.f308e.i.b("function at line " + this.f305b.x + " has more than " + i + ' ' + str);
        }
        this.f308e.a(strB, 0);
    }

    luaj.l p(int i) {
        short s = this.f308e.m.f333a[this.l + i].f351a;
        a(s < this.m);
        return this.f305b.u[s];
    }

    void q(int i) {
        this.f308e.m.f334b -= this.n - i;
        while (this.n > i) {
            short s = (short) (this.n - 1);
            this.n = s;
            p(s).f436c = this.f310g;
        }
    }

    int a(LuaString luaString) {
        ao[] aoVarArr = this.f305b.v;
        for (int i = 0; i < this.o; i++) {
            if (aoVarArr[i].f392a.T1(luaString)) {
                return i;
            }
        }
        return -1;
    }

    int a(LuaString luaString, r rVar) {
        a(this.o + 1, 255, "upvalues");
        if (this.f305b.v == null || this.o + 1 > this.f305b.v.length) {
            this.f305b.v = a(this.f305b.v, this.o > 0 ? this.o * 2 : 1);
        }
        this.f305b.v[this.o] = new ao(luaString, rVar.f352a == 7, rVar.f353b.f360e);
        short s = this.o;
        this.o = (short) (s + 1);
        return s;
    }

    int b(LuaString luaString) {
        for (int i = this.n - 1; i >= 0; i--) {
            if (luaString.T1(p(i).f434a)) {
                return i;
            }
        }
        return -1;
    }

    void r(int i) {
        d dVar = this.f309f;
        while (dVar.f314d > i) {
            dVar = dVar.f311a;
        }
        dVar.f315e = true;
    }

    static int a(c cVar, LuaString luaString, r rVar, int i) {
        if (cVar == null) {
            return 0;
        }
        int iB = cVar.b(luaString);
        if (iB >= 0) {
            rVar.a(7, iB);
            if (i != 0) {
                return 7;
            }
            cVar.r(iB);
            return 7;
        }
        int iA = cVar.a(luaString);
        if (iA < 0) {
            if (a(cVar.f307d, luaString, rVar, 0) == 0) {
                return 0;
            }
            iA = cVar.a(luaString, rVar);
        }
        rVar.a(8, iA);
        return 8;
    }

    void a(d dVar) {
        int i = dVar.f313c;
        m[] mVarArr = this.f308e.m.f335c;
        while (i < this.f308e.m.f336d) {
            m mVar = mVarArr[i];
            if (mVar.f344d > dVar.f314d) {
                if (dVar.f315e) {
                    g(mVar.f342b, dVar.f314d);
                }
                mVar.f344d = dVar.f314d;
            }
            if (!this.f308e.E(i)) {
                i++;
            }
        }
    }

    void a(d dVar, boolean z) {
        dVar.f316f = z;
        dVar.f314d = this.n;
        dVar.f312b = (short) this.f308e.m.f338f;
        dVar.f313c = (short) this.f308e.m.f336d;
        dVar.f315e = false;
        dVar.f311a = this.f309f;
        this.f309f = dVar;
        a(this.p == this.n);
    }

    void a() {
        d dVar = this.f309f;
        if (dVar.f311a != null && dVar.f315e) {
            int iB = b();
            g(iB, dVar.f314d);
            x(iB);
        }
        if (dVar.f316f) {
            this.f308e.n();
        }
        this.f309f = dVar.f311a;
        q(dVar.f314d);
        a(dVar.f314d == this.n);
        this.p = this.n;
        this.f308e.m.f338f = dVar.f312b;
        if (dVar.f311a != null) {
            a(dVar);
        } else if (dVar.f313c < this.f308e.m.f336d) {
            this.f308e.a(this.f308e.m.f335c[dVar.f313c], this, dVar);
        }
    }

    void a(j jVar) {
        if (jVar.f328a.f352a != 0) {
            h(jVar.f328a);
            jVar.f328a.f352a = 0;
            if (jVar.f332e == 50) {
                e(jVar.f329b.f353b.f360e, jVar.f331d, jVar.f332e);
                jVar.f332e = 0;
            }
        }
    }

    boolean s(int i) {
        return i == 12 || i == 13;
    }

    void b(j jVar) {
        if (jVar.f332e != 0) {
            if (s(jVar.f328a.f352a)) {
                c(jVar.f328a);
                e(jVar.f329b.f353b.f360e, jVar.f331d, -1);
                jVar.f331d--;
            } else {
                if (jVar.f328a.f352a != 0) {
                    h(jVar.f328a);
                }
                e(jVar.f329b.f353b.f360e, jVar.f331d, jVar.f332e);
            }
        }
    }

    void b(int i, int i2) {
        int i3 = (i + i2) - 1;
        if (this.f310g > this.h && this.f310g > 0) {
            int i4 = this.f305b.r[this.f310g - 1];
            if (a(i4) == 4) {
                int iB = b(i4);
                int iD = d(i4) + iB;
                if ((iB <= i && i <= iD + 1) || (i <= iB && iB <= i3 + 1)) {
                    if (iB < i) {
                        i = iB;
                    }
                    if (iD <= i3) {
                        iD = i3;
                    }
                    e eVar = new e(this.f305b.r, this.f310g - 1);
                    b(eVar, i);
                    c(eVar, iD - i);
                    return;
                }
            }
        }
        d(4, i, i2 - 1, 0);
    }

    int b() {
        int i = this.i.f319a;
        this.i.f319a = -1;
        f fVar = new f(b(23, 0, -1));
        a(fVar, i);
        return fVar.f319a;
    }

    void c(int i, int i2) {
        d(31, i, i2 + 1, 0);
    }

    int b(int i, int i2, int i3, int i4) {
        d(i, i2, i3, i4);
        return b();
    }

    void d(int i, int i2) {
        e eVar = new e(this.f305b.r, i);
        int i3 = i2 - (i + 1);
        a(i2 != -1);
        if (Math.abs(i3) > 131071) {
            this.f308e.c("control structure too long");
        }
        f(eVar, i3);
    }

    int c() {
        this.h = this.f310g;
        return this.f310g;
    }

    int t(int i) {
        int iG = g(this.f305b.r[i]);
        if (iG == -1) {
            return -1;
        }
        return i + 1 + iG;
    }

    e u(int i) {
        e eVar = new e(this.f305b.r, i);
        return (i < 1 || !o(a(eVar.f317a[eVar.f318b + (-1)]))) ? eVar : new e(eVar.f317a, eVar.f318b - 1);
    }

    boolean v(int i) {
        while (i != -1) {
            if (a(u(i).a()) == 28) {
                i = t(i);
            } else {
                return true;
            }
        }
        return false;
    }

    boolean e(int i, int i2) {
        e eVarU = u(i);
        if (a(eVarU.a()) != 28) {
            return false;
        }
        if (i2 != 255 && i2 != d(eVarU.a())) {
            b(eVarU, i2);
        } else {
            eVarU.a(a(27, d(eVarU.a()), 0, luaj.m.e(eVarU.a())));
        }
        return true;
    }

    void w(int i) {
        while (i != -1) {
            e(i, 255);
            i = t(i);
        }
    }

    void c(int i, int i2, int i3, int i4) {
        while (i != -1) {
            int iT = t(i);
            if (e(i, i3)) {
                d(i, i2);
            } else {
                d(i, i4);
            }
            i = iT;
        }
    }

    void d() {
        c(this.i.f319a, this.f310g, 255, this.f310g);
        this.i.f319a = -1;
    }

    void f(int i, int i2) {
        if (i2 == this.f310g) {
            x(i);
        } else {
            a(i2 < this.f310g);
            c(i, i2, 255, i2);
        }
    }

    void g(int i, int i2) {
        int i3 = i2 + 1;
        while (i != -1) {
            int iT = t(i);
            a(a(this.f305b.r[i]) == 23 && (b(this.f305b.r[i]) == 0 || b(this.f305b.r[i]) >= i3));
            a(this.f305b.r, i, i3);
            i = iT;
        }
    }

    void x(int i) {
        c();
        a(this.i, i);
    }

    void a(f fVar, int i) {
        if (i != -1) {
            if (fVar.f319a == -1) {
                fVar.f319a = i;
                return;
            }
            int i2 = fVar.f319a;
            while (true) {
                int iT = t(i2);
                if (iT == -1) {
                    d(i2, i);
                    return;
                }
                i2 = iT;
            }
        }
    }

    void y(int i) {
        int i2 = this.p + i;
        if (i2 > this.f305b.B) {
            if (i2 >= 250) {
                this.f308e.c("function or expression needs too many registers");
            }
            this.f305b.B = i2;
        }
    }

    void z(int i) {
        y(i);
        this.p = (short) (this.p + i);
    }

    void A(int i) {
        if (!h(i) && i >= this.n) {
            this.p = (short) (this.p - 1);
            a(i == this.p);
        }
    }

    void d(r rVar) {
        if (rVar.f352a == 6) {
            A(rVar.f353b.f360e);
        }
    }

    int call(LuaValue luaValue) {
        Hashtable hashtable;
        Hashtable hashtable2 = this.f306c;
        if (hashtable2 == null) {
            hashtable = new Hashtable();
            this.f306c = hashtable;
        } else {
            Integer num = (Integer) hashtable2.get(luaValue);
            if (num != null) {
                return num.intValue();
            }
            hashtable = hashtable2;
        }
        int i = this.j;
        hashtable.put(luaValue, Integer.valueOf(i));
        al alVar = this.f305b;
        if (alVar.q == null || this.j + 1 >= alVar.q.length) {
            alVar.q = a(alVar.q, (this.j * 2) + 1);
        }
        LuaValue[] luaValueArr = alVar.q;
        int i2 = this.j;
        this.j = i2 + 1;
        luaValueArr[i2] = luaValue;
        return i;
    }

    int c(LuaString luaString) {
        return call(luaString);
    }

    int b(LuaValue luaValue) {
        return call(luaValue);
    }

    int b(boolean z) {
        return call(z ? LuaValue.f256d : LuaValue.f257e);
    }

    int e() {
        return call(LuaValue.f255c);
    }

    void a(r rVar, int i) {
        if (rVar.f352a == 12) {
            d(a(rVar), i + 1);
        } else if (rVar.f352a == 13) {
            c(a(rVar), i + 1);
            b(a(rVar), this.p);
            z(1);
        }
    }

    void e(r rVar) {
        if (rVar.f352a == 12) {
            rVar.f352a = 6;
            rVar.f353b.f360e = b(b(rVar));
        } else if (rVar.f352a == 13) {
            c(a(rVar), 2);
            rVar.f352a = 11;
        }
    }

    void f(r rVar) {
        int i = 7;
        switch (rVar.f352a) {
            case 7:
                rVar.f352a = 6;
                break;
            case 8:
                rVar.f353b.f360e = d(5, 0, rVar.f353b.f360e, 0);
                rVar.f352a = 11;
                break;
            case 9:
                A(rVar.f353b.f356a);
                if (rVar.f353b.f358c == 7) {
                    A(rVar.f353b.f357b);
                } else {
                    i = 6;
                }
                rVar.f353b.f360e = d(i, 0, rVar.f353b.f357b, rVar.f353b.f356a);
                rVar.f352a = 11;
                break;
            case 12:
            case 13:
                e(rVar);
                break;
        }
    }

    int c(int i, int i2, int i3) {
        c();
        return d(3, i, i2, i3);
    }

    void b(r rVar, int i) {
        f(rVar);
        switch (rVar.f352a) {
            case 1:
                b(i, 1);
                break;
            case ModuleInfo.STATE_FINISHED /* 2 */:
            case ModuleInfo.STATE_STOPPED /* 3 */:
                d(3, i, rVar.f352a != 2 ? 0 : 1, 0);
                break;
            case ModuleInfo.STATE_ERROR /* 4 */:
                i(i, rVar.f353b.f360e);
                break;
            case 5:
                i(i, b(rVar.f353b.a()));
                break;
            case 6:
                if (i != rVar.f353b.f360e) {
                    d(0, i, rVar.f353b.f360e, 0);
                }
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            default:
                a(rVar.f352a == 0 || rVar.f352a == 10);
                return;
            case 11:
                b(a(rVar), i);
                break;
        }
        rVar.f353b.f360e = i;
        rVar.f352a = 6;
    }

    void g(r rVar) {
        if (rVar.f352a != 6) {
            z(1);
            b(rVar, this.p - 1);
        }
    }

    void c(r rVar, int i) {
        int iC;
        int i2;
        b(rVar, i);
        if (rVar.f352a == 10) {
            a(rVar.f354c, rVar.f353b.f360e);
        }
        if (rVar.a()) {
            if (v(rVar.f354c.f319a) || v(rVar.f355d.f319a)) {
                int iB = rVar.f352a == 10 ? -1 : b();
                iC = c(i, 0, 1);
                int iC2 = c(i, 1, 0);
                x(iB);
                i2 = iC2;
            } else {
                i2 = -1;
                iC = -1;
            }
            int iC3 = c();
            c(rVar.f355d.f319a, iC3, i, iC);
            c(rVar.f354c.f319a, iC3, i, i2);
        }
        f fVar = rVar.f355d;
        rVar.f354c.f319a = -1;
        fVar.f319a = -1;
        rVar.f353b.f360e = i;
        rVar.f352a = 6;
    }

    void h(r rVar) {
        f(rVar);
        d(rVar);
        z(1);
        c(rVar, this.p - 1);
    }

    int i(r rVar) {
        f(rVar);
        if (rVar.f352a == 6) {
            if (!rVar.a()) {
                return rVar.f353b.f360e;
            }
            if (rVar.f353b.f360e >= this.n) {
                c(rVar, rVar.f353b.f360e);
                return rVar.f353b.f360e;
            }
        }
        h(rVar);
        return rVar.f353b.f360e;
    }

    void j(r rVar) {
        if (rVar.f352a != 8 || rVar.a()) {
            i(rVar);
        }
    }

    void k(r rVar) {
        if (rVar.a()) {
            i(rVar);
        } else {
            f(rVar);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    int l(r rVar) {
        int iB;
        k(rVar);
        switch (rVar.f352a) {
            case 1:
            case ModuleInfo.STATE_FINISHED /* 2 */:
            case ModuleInfo.STATE_STOPPED /* 3 */:
                if (this.j <= 255) {
                    s sVar = rVar.f353b;
                    if (rVar.f352a == 1) {
                        iB = e();
                    } else {
                        iB = b(rVar.f352a == 2);
                    }
                    sVar.f360e = iB;
                    rVar.f352a = 4;
                    return j(rVar.f353b.f360e);
                }
                return i(rVar);
            case ModuleInfo.STATE_ERROR /* 4 */:
                break;
            case 5:
                rVar.f353b.f360e = b(rVar.f353b.a());
                rVar.f352a = 4;
                break;
            default:
                return i(rVar);
        }
        if (rVar.f353b.f360e <= 255) {
            return j(rVar.f353b.f360e);
        }
        return i(rVar);
    }

    void a(r rVar, r rVar2) {
        switch (rVar.f352a) {
            case 7:
                d(rVar2);
                c(rVar2, rVar.f353b.f360e);
                return;
            case 8:
                d(9, i(rVar2), rVar.f353b.f360e, 0);
                break;
            case 9:
                d(rVar.f353b.f358c == 7 ? 10 : 8, rVar.f353b.f357b, rVar.f353b.f356a, l(rVar2));
                break;
            default:
                a(false);
                break;
        }
        d(rVar2);
    }

    void b(r rVar, r rVar2) {
        i(rVar);
        d(rVar);
        short s = this.p;
        z(2);
        d(12, s, rVar.f353b.f360e, l(rVar2));
        d(rVar2);
        rVar.f353b.f360e = s;
        rVar.f352a = 6;
    }

    void m(r rVar) {
        e eVarU = u(rVar.f353b.f360e);
        a((!o(a(eVarU.a())) || a(eVarU.a()) == 28 || luaj.m.a(eVarU.a()) == 27) ? false : true);
        b(eVarU, b(eVarU.a()) == 0 ? 1 : 0);
    }

    int d(r rVar, int i) {
        if (rVar.f352a == 11) {
            int iB = b(rVar);
            if (a(iB) == 20) {
                this.f310g--;
                return b(27, d(iB), 0, i != 0 ? 0 : 1);
            }
        }
        g(rVar);
        d(rVar);
        return b(28, 255, rVar.f353b.f360e, i);
    }

    void n(r rVar) {
        int iD;
        f(rVar);
        switch (rVar.f352a) {
            case ModuleInfo.STATE_FINISHED /* 2 */:
            case ModuleInfo.STATE_ERROR /* 4 */:
            case 5:
                iD = -1;
                break;
            case ModuleInfo.STATE_STOPPED /* 3 */:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                iD = d(rVar, 0);
                break;
            case 10:
                m(rVar);
                iD = rVar.f353b.f360e;
                break;
        }
        a(rVar.f355d, iD);
        x(rVar.f354c.f319a);
        rVar.f354c.f319a = -1;
    }

    void o(r rVar) {
        int iD;
        f(rVar);
        switch (rVar.f352a) {
            case 1:
            case ModuleInfo.STATE_STOPPED /* 3 */:
                iD = -1;
                break;
            case 10:
                iD = rVar.f353b.f360e;
                break;
            default:
                iD = d(rVar, 1);
                break;
        }
        a(rVar.f354c, iD);
        x(rVar.f355d.f319a);
        rVar.f355d.f319a = -1;
    }

    void p(r rVar) {
        f(rVar);
        switch (rVar.f352a) {
            case 1:
            case ModuleInfo.STATE_STOPPED /* 3 */:
                rVar.f352a = 2;
                break;
            case ModuleInfo.STATE_FINISHED /* 2 */:
            case ModuleInfo.STATE_ERROR /* 4 */:
            case 5:
                rVar.f352a = 3;
                break;
            case 6:
            case 11:
                g(rVar);
                d(rVar);
                rVar.f353b.f360e = d(20, 0, rVar.f353b.f360e, 0);
                rVar.f352a = 11;
                break;
            case 7:
            case 8:
            case 9:
            default:
                a(false);
                break;
            case 10:
                m(rVar);
                break;
        }
        int i = rVar.f355d.f319a;
        rVar.f355d.f319a = rVar.f354c.f319a;
        rVar.f354c.f319a = i;
        w(rVar.f355d.f319a);
        w(rVar.f354c.f319a);
    }

    static boolean B(int i) {
        return i == 6 || i == 7;
    }

    void c(r rVar, r rVar2) {
        rVar.f353b.f357b = (short) rVar.f353b.f360e;
        rVar.f353b.f356a = (short) l(rVar2);
        t.a(rVar.f352a == 8 || B(rVar.f352a));
        rVar.f353b.f358c = (short) (rVar.f352a == 8 ? 8 : 7);
        rVar.f352a = 9;
    }

    boolean a(int i, r rVar, r rVar2) {
        LuaValue luaValueQ0;
        if (!rVar.b() || !rVar2.b()) {
            return false;
        }
        if ((i == 16 || i == 40 || i == 17) && rVar2.f353b.a().X0(LuaValue.f259g)) {
            return false;
        }
        LuaValue luaValueA = rVar.f353b.a();
        LuaValue luaValueA2 = rVar2.f353b.a();
        switch (i) {
            case 13:
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
            case 14:
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
            case 15:
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
            case 16:
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
            case 17:
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
            case 18:
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
            case 19:
                luaValueQ0 = luaValueA.A1();
                break;
            case 20:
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
            default:
                a(false);
                luaValueQ0 = null;
                break;
            case 21:
                return false;
            case 40:
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
            case 41:
                if (!luaValueA.k1()) {
                    return false;
                }
                luaValueQ0 = luaValueA.q0();
                break;
                break;
            case 42:
                if (!luaValueA.k1() || !luaValueA2.k1()) {
                    return false;
                }
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
                break;
            case 43:
                if (!luaValueA.k1() || !luaValueA2.k1()) {
                    return false;
                }
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
                break;
            case 44:
                if (!luaValueA.k1() || !luaValueA2.k1()) {
                    return false;
                }
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
                break;
            case 45:
                if (!luaValueA.k1() || !luaValueA2.k1()) {
                    return false;
                }
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
                break;
            case 46:
                if (!luaValueA.k1() || !luaValueA2.k1()) {
                    return false;
                }
                luaValueQ0 = luaValueA.z1(luaValueA2);
                break;
                break;
        }
        if (luaValueQ0 == null || Double.isNaN(luaValueQ0.x2())) {
            return false;
        }
        rVar.f353b.call(luaValueQ0);
        return true;
    }

    void a(int i, r rVar, r rVar2, int i2) {
        if (!a(i, rVar, rVar2)) {
            int iL = (i == 19 || i == 21 || i == 41) ? 0 : l(rVar2);
            int iL2 = l(rVar);
            if (iL2 > iL) {
                d(rVar);
                d(rVar2);
            } else {
                d(rVar2);
                d(rVar);
            }
            rVar.f353b.f360e = d(i, 0, iL2, iL);
            rVar.f352a = 11;
            C(i2);
        }
    }

    void a(int i, int i2, r rVar, r rVar2) {
        int i3;
        int i4;
        int iL = l(rVar);
        int iL2 = l(rVar2);
        d(rVar2);
        d(rVar);
        if (i2 != 0 || i == 24) {
            i3 = iL2;
            i4 = iL;
        } else {
            i2 = 1;
            i3 = iL;
            i4 = iL2;
        }
        rVar.f353b.f360e = b(i, i2, i4, i3);
        rVar.f352a = 10;
    }

    void a(int i, r rVar, int i2) {
        r rVar2 = new r();
        rVar2.a(5, 0);
        switch (i) {
            case ModuleInfo.STATE_IDLE /* 0 */:
                if (rVar.b()) {
                    rVar.f353b.call(rVar.f353b.a().A1());
                } else {
                    i(rVar);
                    a(19, rVar, rVar2, i2);
                }
                break;
            case 1:
                p(rVar);
                break;
            case ModuleInfo.STATE_FINISHED /* 2 */:
                i(rVar);
                a(21, rVar, rVar2, i2);
                break;
            case ModuleInfo.STATE_STOPPED /* 3 */:
            default:
                a(false);
                break;
            case ModuleInfo.STATE_ERROR /* 4 */:
                if (rVar.b()) {
                    rVar.f353b.call(rVar.f353b.a().q0());
                } else {
                    i(rVar);
                    a(41, rVar, rVar2, i2);
                }
                break;
        }
    }

    void a(int i, r rVar) {
        switch (i) {
            case ModuleInfo.STATE_IDLE /* 0 */:
            case 1:
            case ModuleInfo.STATE_FINISHED /* 2 */:
            case ModuleInfo.STATE_STOPPED /* 3 */:
            case ModuleInfo.STATE_ERROR /* 4 */:
            case 5:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                if (!rVar.b()) {
                    l(rVar);
                }
                break;
            case 6:
                h(rVar);
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                l(rVar);
                break;
            case 13:
                n(rVar);
                break;
            case 14:
                o(rVar);
                break;
        }
    }

    void b(int i, r rVar, r rVar2, int i2) {
        switch (i) {
            case ModuleInfo.STATE_IDLE /* 0 */:
                a(13, rVar, rVar2, i2);
                break;
            case 1:
                a(14, rVar, rVar2, i2);
                break;
            case ModuleInfo.STATE_FINISHED /* 2 */:
                a(15, rVar, rVar2, i2);
                break;
            case ModuleInfo.STATE_STOPPED /* 3 */:
                a(16, rVar, rVar2, i2);
                break;
            case ModuleInfo.STATE_ERROR /* 4 */:
                a(17, rVar, rVar2, i2);
                break;
            case 5:
                a(18, rVar, rVar2, i2);
                break;
            case 6:
                k(rVar2);
                if (rVar2.f352a == 11 && a(b(rVar2)) == 22) {
                    a(rVar.f353b.f360e == d(b(rVar2)) + (-1));
                    d(rVar);
                    c(a(rVar2), rVar.f353b.f360e);
                    rVar.f352a = 11;
                    rVar.f353b.f360e = rVar2.f353b.f360e;
                } else {
                    h(rVar2);
                    a(22, rVar, rVar2, i2);
                }
                break;
            case 7:
                a(24, 0, rVar, rVar2);
                break;
            case 8:
                a(24, 1, rVar, rVar2);
                break;
            case 9:
                a(25, 1, rVar, rVar2);
                break;
            case 10:
                a(26, 1, rVar, rVar2);
                break;
            case 11:
                a(25, 0, rVar, rVar2);
                break;
            case 12:
                a(26, 0, rVar, rVar2);
                break;
            case 13:
                a(rVar.f354c.f319a == -1);
                f(rVar2);
                a(rVar2.f355d, rVar.f355d.f319a);
                rVar.a(rVar2);
                break;
            case 14:
                a(rVar.f355d.f319a == -1);
                f(rVar2);
                a(rVar2.f354c, rVar.f354c.f319a);
                rVar.a(rVar2);
                break;
            case 15:
                a(40, rVar, rVar2, i2);
                break;
            case 16:
                a(42, rVar, rVar2, i2);
                break;
            case 17:
                a(43, rVar, rVar2, i2);
                break;
            case 18:
                a(44, rVar, rVar2, i2);
                break;
            case 19:
                a(45, rVar, rVar2, i2);
                break;
            case 20:
                a(46, rVar, rVar2, i2);
                break;
            default:
                a(false);
                break;
        }
    }

    void C(int i) {
        this.f305b.t[this.f310g - 1] = i;
    }

    int h(int i, int i2) {
        al alVar = this.f305b;
        d();
        if (alVar.r == null || this.f310g + 1 > alVar.r.length) {
            alVar.r = t.a(alVar.r, (this.f310g * 2) + 1);
        }
        alVar.r[this.f310g] = i;
        if (alVar.t == null || this.f310g + 1 > alVar.t.length) {
            alVar.t = t.a(alVar.t, (this.f310g * 2) + 1);
        }
        alVar.t[this.f310g] = i2;
        int i3 = this.f310g;
        this.f310g = i3 + 1;
        return i3;
    }

    int d(int i, int i2, int i3, int i4) {
        a(k(i) == 0);
        a(l(i) != 0 || i3 == 0);
        a(m(i) != 0 || i4 == 0);
        return h(a(i, i2, i3, i4), this.f308e.f323e);
    }

    int d(int i, int i2, int i3) {
        a(k(i) == 1 || k(i) == 2);
        a(m(i) == 0);
        a(i3 >= 0 && i3 <= 262143);
        return h(a(i, i2, i3), this.f308e.f323e);
    }

    int D(int i) {
        a(i <= 67108863);
        return h(a(39, i), this.f308e.f323e);
    }

    int i(int i, int i2) {
        if (i2 <= 262143) {
            return d(1, i, i2);
        }
        int iD = d(2, i, 0);
        D(i2);
        return iD;
    }

    void e(int i, int i2, int i3) {
        int i4 = ((i2 - 1) / 50) + 1;
        if (i3 == -1) {
            i3 = 0;
        }
        if (i4 <= 511) {
            d(36, i, i3, i4);
        } else {
            d(36, i, i3, 0);
            h(i4, this.f308e.f323e);
        }
        this.p = (short) (i + 1);
    }
}
