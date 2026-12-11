package luaj.a;

import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import luaj.LuaDouble;
import luaj.LuaLong;
import luaj.LuaString;
import luaj.LuaValue;
import luaj.al;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class h extends a {
    static final String[] q;
    static final Hashtable r;
    static n[] s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f323e;
    c h;
    u i;
    InputStream j;
    int l;
    LuaString n;
    LuaString o;
    byte p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final String[] f320b = {"(for control)", "(for generator)", "(for index)", "(for limit)", "(for state)", "(for step)", "break"};
    private static final Hashtable t = new Hashtable();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p f324f = new p(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final p f325g = new p(null);
    k m = new k();
    private i u = new i();
    private final int[] v = new int[24];
    char[] k = new char[32];

    static {
        for (int i = 0; i < f320b.length; i++) {
            t.put(f320b[i], Boolean.TRUE);
        }
        q = new String[]{"and", "break", "do", "else", "elseif", "end", "false", "for", "function", "goto", "if", "in", "local", "nil", "not", "or", "repeat", "return", "then", "true", "until", "while", "//", "..", "...", "==", ">=", "<=", "~=", "<<", ">>", "::", "<eof>", "<number>", "<integer>", "<name>", "<string>"};
        r = new Hashtable();
        for (int i2 = 0; i2 < 22; i2++) {
            r.put(LuaValue.K2(q[i2]), Integer.valueOf(i2 + 257));
        }
        s = new n[]{new n(60, 60), new n(60, 60), new n(70, 70), new n(70, 70), new n(70, 70), new n(100, 90), new n(50, 40), new n(30, 30), new n(30, 30), new n(30, 30), new n(30, 30), new n(30, 30), new n(30, 30), new n(20, 20), new n(10, 10), new n(70, 70), new n(36, 36), new n(32, 32), new n(34, 34), new n(38, 38), new n(38, 38)};
    }

    private static final String h(String str) {
        return String.valueOf('\'') + str + '\'';
    }

    private static final String a(Object obj) {
        return h(String.valueOf(obj));
    }

    public static boolean b(String str) {
        return t.containsKey(str);
    }

    public static boolean p(int i) {
        return (i >= 48 && i <= 57) || (i >= 97 && i <= 122) || ((i >= 65 && i <= 90) || i == 95);
    }

    public static boolean q(int i) {
        return (i >= 97 && i <= 122) || (i >= 65 && i <= 90);
    }

    public static boolean r(int i) {
        return i >= 48 && i <= 57;
    }

    public static boolean s(int i) {
        return (i >= 48 && i <= 57) || (i >= 97 && i <= 102) || (i >= 65 && i <= 70);
    }

    public static boolean t(int i) {
        return i >= 0 && i <= 32;
    }

    public h(u uVar, InputStream inputStream) {
        this.j = inputStream;
        this.i = uVar;
    }

    void a() {
        try {
            this.f321c = this.j.read();
        } catch (IOException e2) {
            e2.printStackTrace();
            this.f321c = -1;
        }
    }

    boolean b() {
        return this.f321c == 10 || this.f321c == 13;
    }

    void c() {
        u(this.f321c);
        a();
    }

    void u(int i) {
        char[] cArrA = this.k;
        int i2 = this.l;
        if (cArrA == null || i2 + 1 > cArrA.length) {
            cArrA = a(cArrA, (i2 * 2) + 1);
            this.k = cArrA;
        }
        cArrA[i2] = (char) i;
        this.l = i2 + 1;
    }

    String v(int i) {
        if (i < 257) {
            if (O(i)) {
                return this.i.b("'<\\" + i + ">' (symbol with decimal code " + i + " or 0x" + Integer.toHexString(i) + ")");
            }
            return this.i.b(String.valueOf((char) i));
        }
        String str = q[i - 257];
        switch (i) {
            case 289:
            case 290:
            case 291:
            case 292:
            case 293:
                return str;
            default:
                return String.valueOf('\'') + str + '\'';
        }
    }

    private static boolean O(int i) {
        return i < 32 || i == 255;
    }

    String w(int i) {
        switch (i) {
            case 290:
            case 291:
            case 292:
            case 293:
                return String.valueOf('\'') + new String(this.k, 0, this.l) + '\'';
            default:
                return v(i);
        }
    }

    void a(String str, int i) {
        String strA = luaj.m.a(this.n.g0());
        this.i.b(String.valueOf(strA) + ':' + this.f322d + ": " + str);
        if (i != 0) {
            str = String.valueOf(str) + " near " + w(i);
            this.i.b("syntax error: " + str);
        }
        throw new luaj.d(strA, this.f322d, str);
    }

    void c(String str) {
        a(str, this.f324f.f349a);
    }

    LuaString d(String str) {
        return this.i.a(str);
    }

    LuaString a(char[] cArr, int i, int i2) {
        return this.i.a(new String(cArr, i, i2));
    }

    void d() {
        int i = this.f321c;
        a(b());
        a();
        if (b() && this.f321c != i) {
            a();
        }
        int i2 = this.f322d + 1;
        this.f322d = i2;
        if (i2 >= 2147483645) {
            c("chunk has too many lines (> 2147483645)");
        }
    }

    void a(u uVar, int i, InputStream inputStream, LuaString luaString) {
        this.p = (byte) 46;
        this.i = uVar;
        this.f325g.f349a = 289;
        this.j = inputStream;
        this.h = null;
        this.f322d = 1;
        this.f323e = 1;
        this.n = luaString;
        this.o = LuaValue.C;
        this.l = 0;
        this.f321c = i;
        B();
    }

    private void B() {
        if (this.f321c == 35) {
            while (!b() && this.f321c != -1) {
                a();
            }
        }
    }

    boolean e(String str) {
        if (str.indexOf(this.f321c) < 0) {
            return false;
        }
        c();
        return true;
    }

    void a(o oVar, boolean z) {
        LuaValue luaValueJ2;
        int i = 0;
        int i2 = this.f321c;
        c();
        boolean z2 = i2 == 48 && e("Xx");
        String str = z2 ? "Pp" : "Ee";
        while (true) {
            if (e(str)) {
                e("+-");
                z = false;
            }
            int i3 = this.f321c;
            if ((i3 >= 48 && i3 <= 57) || (z2 && ((i3 >= 97 && i3 <= 102) || (i3 >= 65 && i3 <= 70)))) {
                c();
            } else {
                if (i3 != 46) {
                    break;
                }
                c();
                z = false;
            }
        }
        if (!z2 && z && this.l > 19) {
            z = false;
        }
        try {
            if (z2) {
                i iVar = this.u;
                iVar.f326a = this.k;
                iVar.f327b = this.l;
                luaValueJ2 = LuaValue.N1(iVar);
            } else if (z) {
                long j = 0;
                char[] cArr = this.k;
                int i4 = this.l;
                if (i4 != 19) {
                    while (i < i4) {
                        j = (j * 10) + ((long) (cArr[i] - '0'));
                        i++;
                    }
                    luaValueJ2 = LuaLong.I2(j);
                } else {
                    while (i < 18) {
                        j = (j * 10) + ((long) (cArr[i] - '0'));
                        i++;
                    }
                    long j2 = (j * 10) + ((long) (cArr[18] - '0'));
                    if (j2 < j) {
                        luaValueJ2 = LuaDouble.J2(Double.parseDouble(new String(cArr, 0, i4)));
                    } else {
                        luaValueJ2 = LuaLong.I2(j2);
                    }
                }
            } else {
                luaValueJ2 = LuaDouble.J2(Double.parseDouble(new String(this.k, 0, this.l)));
            }
            oVar.f347a = luaValueJ2;
        } catch (NumberFormatException e2) {
            a("malformed number (" + e2.getMessage() + ")", 290);
        }
    }

    int e() {
        int i = 0;
        int i2 = this.f321c;
        c();
        while (this.f321c == 61) {
            c();
            i++;
        }
        return this.f321c == i2 ? i : (-i) - 1;
    }

    void a(o oVar, int i) {
        c();
        if (b()) {
            d();
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            switch (this.f321c) {
                case -1:
                    a(oVar != null ? "unfinished long string" : "unfinished long comment", 289);
                    break;
                case 10:
                case 13:
                    u(10);
                    d();
                    if (oVar == null) {
                        this.l = 0;
                    }
                    break;
                case 91:
                    if (e() == i) {
                        c();
                        int i3 = i2 + 1;
                        if (i != 0) {
                            i2 = i3;
                        } else {
                            a("nesting of [[...]] is deprecated", 91);
                            i2 = i3;
                        }
                    }
                    break;
                case 93:
                    if (e() == i) {
                        c();
                        z = true;
                    }
                    break;
                default:
                    if (oVar != null) {
                        c();
                    } else {
                        a();
                    }
                    break;
            }
        }
        if (oVar != null) {
            oVar.f348b = this.i.a(LuaString.n3(this.k, i + 2, this.l - ((i + 2) * 2)));
        }
    }

    public static int x(int i) {
        return i <= 57 ? i - 48 : i <= 70 ? (i + 10) - 65 : (i + 10) - 97;
    }

    void a(int i, String str) {
        u(92);
        for (int i2 = 0; i2 < i && this.v[i2] != -1; i2++) {
            u(this.v[i2]);
        }
        a(str, 293);
    }

    int f() {
        int iX = 0;
        for (int i = 1; i < 3; i++) {
            a();
            int[] iArr = this.v;
            int i2 = this.f321c;
            iArr[i] = i2;
            if (!s(i2)) {
                this.v[0] = 120;
                a(i + 1, "hexadecimal digit expected");
            }
            iX = (iX << 4) + x(i2);
        }
        return iX;
    }

    int g() {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = i2;
            if (i3 >= 3 || !r(this.f321c)) {
                break;
            }
            int[] iArr = this.v;
            int i4 = this.f321c;
            iArr[i3] = i4;
            i2 = ((i * 10) + i4) - 48;
            a();
            i3++;
        }
        if (i > 255) {
            this.v[i3] = this.f321c;
            a(i3 + 1, "decimal escape too large");
        }
        return i;
    }

    void a(int i, int i2, String str) {
        this.v[0] = 117;
        this.v[1] = i;
        a(i2, str);
    }

    void b(int i, String str) {
        a(123, i, str);
    }

    void h() {
        int i;
        a();
        int i2 = this.f321c;
        if (i2 != 123) {
            a(i2, 2, "missing '{', got '" + ((char) i2) + "'");
        }
        int i3 = 2;
        int iX = 0;
        while (true) {
            a();
            if (i3 == 23) {
                b(i3, "unicode escape too long");
            }
            int[] iArr = this.v;
            i = this.f321c;
            iArr[i3] = i;
            if (!s(i)) {
                break;
            }
            iX = (iX << 4) + x(i);
            if (iX > 1114111) {
                b(i3 + 1, "UTF-8 value too large: 0x" + Integer.toHexString(iX) + " (max allowed = 0x" + Integer.toHexString(1114111) + ")");
            }
            i3++;
        }
        if (i3 == 2) {
            b(3, "hexadecimal digit expected, got '" + ((char) i) + "'");
        }
        if (i != 125) {
            b(i3 + 1, "missing '}', got '" + ((char) i) + "'");
        }
        for (byte b2 : new String(Character.toChars(iX)).getBytes()) {
            u(b2);
        }
        a();
    }

    void a(int i, o oVar) {
        int iF;
        c();
        while (this.f321c != i) {
            switch (this.f321c) {
                case -1:
                    a("unfinished string", 289);
                    break;
                case 10:
                case 13:
                    a("unfinished string", 293);
                    break;
                case 92:
                    a();
                    switch (this.f321c) {
                        case -1:
                            break;
                        case 10:
                        case 13:
                            u(10);
                            d();
                            continue;
                        case 34:
                        case 39:
                        case 92:
                            c();
                            continue;
                        case 97:
                            iF = 7;
                            break;
                        case 98:
                            iF = 8;
                            break;
                        case 102:
                            iF = 12;
                            break;
                        case 110:
                            iF = 10;
                            break;
                        case 114:
                            iF = 13;
                            break;
                        case 116:
                            iF = 9;
                            break;
                        case 117:
                            h();
                            continue;
                        case 118:
                            iF = 11;
                            break;
                        case 120:
                            iF = f();
                            break;
                        case 122:
                            a();
                            while (t(this.f321c)) {
                                if (b()) {
                                    d();
                                } else {
                                    a();
                                }
                            }
                            continue;
                        default:
                            if (!r(this.f321c)) {
                                this.v[0] = this.f321c;
                                a(1, "invalid escape sequence");
                            } else {
                                u(g());
                                continue;
                            }
                            break;
                    }
                    u(iF);
                    a();
                    break;
                default:
                    c();
                    break;
            }
        }
        c();
        oVar.f348b = this.i.a(LuaString.n3(this.k, 1, this.l - 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:?, code lost:
    
        return 61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:?, code lost:
    
        return 282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008e, code lost:
    
        if (r7.f321c == 61) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0092, code lost:
    
        a();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int a(luaj.a.o r8) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: luaj.a.h.a(luaj.a.o):int");
    }

    void i() {
        this.f323e = this.f322d;
        if (this.f325g.f349a != 289) {
            this.f324f.a(this.f325g);
            this.f325g.f349a = 289;
        } else {
            this.f324f.f349a = a(this.f324f.f350b);
        }
    }

    void j() {
        a(this.f325g.f349a == 289);
        this.f325g.f349a = a(this.f325g.f350b);
    }

    boolean y(int i) {
        return i == 12 || i == 13;
    }

    void f(String str) {
        this.f324f.f349a = 0;
        c(str);
    }

    void z(int i) {
        c(this.i.b(String.valueOf(h(v(i))) + " expected"));
    }

    boolean A(int i) {
        if (this.f324f.f349a != i) {
            return false;
        }
        i();
        return true;
    }

    void B(int i) {
        if (this.f324f.f349a != i) {
            z(i);
        }
    }

    void C(int i) {
        B(i);
        i();
    }

    void a(boolean z, String str) {
        if (!z) {
            c(str);
        }
    }

    void b(int i, int i2, int i3) {
        if (!A(i)) {
            if (i3 == this.f322d) {
                z(i);
            } else {
                c(this.i.b(String.valueOf(h(v(i))) + " expected (to close " + h(v(i2)) + " at line " + i3 + ')'));
            }
        }
    }

    LuaString k() {
        B(292);
        LuaString luaString = this.f324f.f350b.f348b;
        i();
        return luaString;
    }

    void a(r rVar, LuaString luaString) {
        rVar.a(4, this.h.c(luaString));
    }

    void a(r rVar) {
        a(rVar, k());
    }

    int a(LuaString luaString) {
        c cVar = this.h;
        al alVar = cVar.f305b;
        if (alVar.u == null || cVar.m + 1 > alVar.u.length) {
            alVar.u = a(alVar.u, (cVar.m * 2) + 1);
        }
        alVar.u[cVar.m] = new luaj.l(luaString, 0, 0);
        short s2 = cVar.m;
        cVar.m = (short) (s2 + 1);
        return s2;
    }

    void b(LuaString luaString) {
        int iA = a(luaString);
        this.h.a(this.m.f334b + 1, 200, "local variables");
        if (this.m.f333a == null || this.m.f334b + 1 > this.m.f333a.length) {
            this.m.f333a = a(this.m.f333a, Math.max(1, this.m.f334b * 2));
        }
        q[] qVarArr = this.m.f333a;
        k kVar = this.m;
        int i = kVar.f334b;
        kVar.f334b = i + 1;
        qVarArr[i] = new q(iA);
    }

    void g(String str) {
        b(d(str));
    }

    void D(int i) {
        c cVar = this.h;
        cVar.n = (short) (cVar.n + i);
        while (i > 0) {
            cVar.p(cVar.n - i).f435b = cVar.f310g;
            i--;
        }
    }

    void b(r rVar) {
        boolean z = true;
        LuaString luaStringK = k();
        c cVar = this.h;
        if (c.a(cVar, luaStringK, rVar, 1) == 0) {
            r rVar2 = new r();
            c.a(cVar, this.o, rVar, 1);
            if (rVar.f352a != 7 && rVar.f352a != 8) {
                z = false;
            }
            a(z);
            a(rVar2, luaStringK);
            cVar.c(rVar, rVar2);
        }
    }

    void a(int i, int i2, r rVar) {
        c cVar = this.h;
        int i3 = i - i2;
        if (y(rVar.f352a)) {
            int i4 = i3 + 1;
            if (i4 < 0) {
                i4 = 0;
            }
            cVar.a(rVar, i4);
            if (i4 > 1) {
                cVar.z(i4 - 1);
                return;
            }
            return;
        }
        if (rVar.f352a != 0) {
            cVar.h(rVar);
        }
        if (i3 > 0) {
            short s2 = cVar.p;
            cVar.z(i3);
            cVar.b(s2, i3);
        }
    }

    void l() {
        u uVar = this.i;
        int i = uVar.f362a + 1;
        uVar.f362a = i;
        if (i > 200) {
            a("chunk has too many syntax levels", 0);
        }
    }

    void m() {
        u uVar = this.i;
        uVar.f362a--;
    }

    void a(int i, m mVar) {
        c cVar = this.h;
        m[] mVarArr = this.m.f335c;
        m mVar2 = mVarArr[i];
        a(mVar2.f341a.T1(mVar.f341a));
        if (mVar2.f344d < mVar.f344d) {
            f(this.i.b("<goto " + mVar2.f341a + "> at line " + mVar2.f343c + " jumps into the scope of local '" + cVar.p(mVar2.f344d).f434a.g0() + '\''));
        }
        cVar.f(mVar2.f342b, mVar.f342b);
        System.arraycopy(mVarArr, i + 1, mVarArr, i, (this.m.f336d - i) - 1);
        k kVar = this.m;
        int i2 = kVar.f336d - 1;
        kVar.f336d = i2;
        mVarArr[i2] = null;
    }

    boolean E(int i) {
        d dVar = this.h.f309f;
        k kVar = this.m;
        m mVar = kVar.f335c[i];
        for (int i2 = dVar.f312b; i2 < kVar.f338f; i2++) {
            m mVar2 = kVar.f337e[i2];
            if (mVar2.f341a.T1(mVar.f341a)) {
                if (mVar.f344d > mVar2.f344d && (dVar.f315e || kVar.f338f > dVar.f312b)) {
                    this.h.g(mVar.f342b, mVar2.f344d);
                }
                a(i, mVar2);
                return true;
            }
        }
        return false;
    }

    int a(m[] mVarArr, int i, LuaString luaString, int i2, int i3) {
        mVarArr[i] = new m(luaString, i3, i2, this.h.n);
        return i;
    }

    void a(m mVar) {
        m[] mVarArr = this.m.f335c;
        int i = this.h.f309f.f313c;
        while (i < this.m.f336d) {
            if (mVarArr[i].f341a.T1(mVar.f341a)) {
                a(i, mVar);
            } else {
                i++;
            }
        }
    }

    void n() {
        LuaString luaStringK2 = LuaString.K2("break");
        k kVar = this.m;
        m[] mVarArrA = a(this.m.f337e, this.m.f338f + 1);
        kVar.f337e = mVarArrA;
        k kVar2 = this.m;
        int i = kVar2.f338f;
        kVar2.f338f = i + 1;
        a(this.m.f337e[a(mVarArrA, i, luaStringK2, 0, this.h.f310g)]);
    }

    void a(m mVar, c cVar, d dVar) {
        String str;
        this.f322d = mVar.f343c;
        String strG0 = mVar.f341a.g0();
        boolean zB = b(strG0);
        u uVar = this.i;
        if (zB) {
            str = "<" + mVar.f341a + "> at line " + mVar.f343c + " not inside a loop";
        } else {
            str = "no visible label '" + mVar.f341a + "' for <goto> at line " + mVar.f343c;
        }
        String strB = uVar.b(str);
        if (!zB) {
            k kVar = this.m;
            for (int i = dVar.f312b; i < kVar.f338f; i++) {
                m mVar2 = kVar.f337e[i];
                if (mVar2 != null && mVar2.f341a != null) {
                    String strG02 = mVar2.f341a.g0();
                    if (strG02.equalsIgnoreCase(strG0)) {
                        strB = String.valueOf(strB) + "\ndid you mean label '" + strG02 + "' at line " + mVar2.f343c + '?';
                    }
                }
            }
        }
        f(strB);
    }

    al o() {
        al alVar = this.h.f305b;
        if (alVar.s == null || this.h.k >= alVar.s.length) {
            alVar.s = a(alVar.s, Math.max(1, this.h.k * 2));
        }
        al[] alVarArr = alVar.s;
        c cVar = this.h;
        int i = cVar.k;
        cVar.k = i + 1;
        al alVar2 = new al();
        alVarArr[i] = alVar2;
        return alVar2;
    }

    void c(r rVar) {
        c cVar = this.h.f307d;
        rVar.a(11, cVar.d(37, 0, cVar.k - 1));
        cVar.h(rVar);
    }

    void a(c cVar, d dVar) {
        cVar.f307d = this.h;
        cVar.f308e = this;
        this.h = cVar;
        cVar.f310g = 0;
        cVar.h = -1;
        cVar.i = new f(-1);
        cVar.p = (short) 0;
        cVar.j = 0;
        cVar.k = 0;
        cVar.o = (short) 0;
        cVar.m = (short) 0;
        cVar.n = (short) 0;
        cVar.l = this.m.f334b;
        cVar.f309f = null;
        cVar.f305b.w = this.n;
        cVar.f305b.B = 2;
        cVar.a(dVar, false);
    }

    void p() {
        c cVar = this.h;
        al alVar = cVar.f305b;
        cVar.c(0, 0);
        cVar.a();
        alVar.r = a(alVar.r, cVar.f310g);
        alVar.t = a(alVar.t, cVar.f310g);
        alVar.q = a(alVar.q, cVar.j);
        alVar.s = a(alVar.s, cVar.k);
        alVar.u = a(alVar.u, cVar.m);
        alVar.v = a(alVar.v, cVar.o);
        a(cVar.f309f == null);
        this.h = cVar.f307d;
    }

    void d(r rVar) {
        c cVar = this.h;
        r rVar2 = new r();
        cVar.j(rVar);
        i();
        a(rVar2);
        cVar.c(rVar, rVar2);
    }

    void e(r rVar) {
        i();
        k(rVar);
        this.h.k(rVar);
        C(93);
    }

    void a(j jVar) {
        c cVar = this.h;
        short s2 = this.h.p;
        r rVar = new r();
        r rVar2 = new r();
        if (this.f324f.f349a == 292) {
            cVar.a(jVar.f330c, 2147483645, "items in a constructor");
            a(rVar);
        } else {
            e(rVar);
        }
        jVar.f330c++;
        C(61);
        int iL = cVar.l(rVar);
        k(rVar2);
        cVar.d(10, jVar.f329b.f353b.f360e, iL, cVar.l(rVar2));
        cVar.p = s2;
    }

    void b(j jVar) {
        k(jVar.f328a);
        this.h.a(jVar.f331d, 2147483645, "items in a constructor");
        jVar.f331d++;
        jVar.f332e++;
    }

    void f(r rVar) {
        c cVar = this.h;
        int i = this.f322d;
        int iD = cVar.d(11, 0, 0, 0);
        j jVar = new j();
        jVar.f332e = 0;
        jVar.f330c = 0;
        jVar.f331d = 0;
        jVar.f329b = rVar;
        rVar.a(11, iD);
        jVar.f328a.a(0, 0);
        cVar.h(rVar);
        C(123);
        while (true) {
            a(jVar.f328a.f352a == 0 || jVar.f332e > 0);
            if (this.f324f.f349a != 125) {
                cVar.a(jVar);
                switch (this.f324f.f349a) {
                    case 91:
                        a(jVar);
                        break;
                    case 292:
                        j();
                        if (this.f325g.f349a != 61) {
                            b(jVar);
                        } else {
                            a(jVar);
                        }
                        break;
                    default:
                        b(jVar);
                        break;
                }
                if (A(44) || A(59)) {
                }
            }
        }
        b(125, 123, i);
        cVar.b(jVar);
        e eVar = new e(cVar.f305b.r, iD);
        c(eVar, F(jVar.f331d));
        d(eVar, F(jVar.f330c));
    }

    static int F(int i) {
        int i2 = 0;
        int i3 = i;
        while (i3 >= 16) {
            i3 = (i3 + 1) >> 1;
            i2++;
        }
        if (i3 < 8) {
            return i3;
        }
        return (i3 - 8) | ((i2 + 1) << 3);
    }

    void q() {
        int i = 0;
        c cVar = this.h;
        al alVar = cVar.f305b;
        alVar.A = 0;
        if (this.f324f.f349a != 41) {
            do {
                switch (this.f324f.f349a) {
                    case 281:
                        i();
                        alVar.A = 1;
                        break;
                    case 292:
                        b(k());
                        i++;
                        break;
                    default:
                        c("<name> or " + a((Object) "...") + " expected");
                        break;
                }
                if (alVar.A == 0) {
                }
            } while (A(44));
        }
        D(i);
        alVar.z = cVar.n;
        cVar.z(cVar.n);
    }

    void a(r rVar, boolean z, int i) {
        c cVar = new c();
        d dVar = new d();
        cVar.f305b = o();
        cVar.f305b.x = i;
        a(cVar, dVar);
        C(40);
        if (z) {
            g("self");
            D(1);
        }
        q();
        C(41);
        A();
        cVar.f305b.y = this.f322d;
        b(262, 265, i);
        c(rVar);
        p();
    }

    int g(r rVar) {
        int i = 1;
        k(rVar);
        while (A(44)) {
            this.h.h(rVar);
            k(rVar);
            i++;
        }
        return i;
    }

    void a(r rVar, int i) {
        int i2;
        c cVar = this.h;
        r rVar2 = new r();
        switch (this.f324f.f349a) {
            case 40:
                i();
                if (this.f324f.f349a == 41) {
                    rVar2.f352a = 0;
                } else {
                    g(rVar2);
                    cVar.c(rVar2);
                }
                b(41, 40, i);
                break;
            case 123:
                f(rVar2);
                break;
            case 293:
                a(rVar2, this.f324f.f350b.f348b);
                i();
                break;
            default:
                c("function arguments expected");
                return;
        }
        a(rVar.f352a == 6);
        int i3 = rVar.f353b.f360e;
        if (y(rVar2.f352a)) {
            i2 = -1;
        } else {
            if (rVar2.f352a != 0) {
                cVar.h(rVar2);
            }
            i2 = cVar.p - (i3 + 1);
        }
        rVar.a(12, cVar.d(29, i3, i2 + 1, 2));
        cVar.C(i);
        cVar.p = (short) (i3 + 1);
    }

    void h(r rVar) {
        switch (this.f324f.f349a) {
            case 40:
                int i = this.f322d;
                i();
                k(rVar);
                b(41, 40, i);
                this.h.f(rVar);
                break;
            case 292:
                b(rVar);
                break;
            default:
                c("unexpected symbol");
                break;
        }
    }

    void i(r rVar) {
        int i = this.f322d;
        h(rVar);
        while (true) {
            switch (this.f324f.f349a) {
                case 40:
                case 123:
                case 293:
                    this.h.h(rVar);
                    a(rVar, i);
                    break;
                case 46:
                    d(rVar);
                    break;
                case 58:
                    r rVar2 = new r();
                    i();
                    a(rVar2);
                    this.h.b(rVar, rVar2);
                    a(rVar, i);
                    break;
                case 91:
                    r rVar3 = new r();
                    this.h.j(rVar);
                    e(rVar3);
                    this.h.c(rVar, rVar3);
                    break;
                default:
                    return;
            }
        }
    }

    void j(r rVar) {
        switch (this.f324f.f349a) {
            case 123:
                f(rVar);
                return;
            case 263:
                rVar.a(3, 0);
                break;
            case 265:
                i();
                a(rVar, false, this.f322d);
                return;
            case 270:
                rVar.a(1, 0);
                break;
            case 276:
                rVar.a(2, 0);
                break;
            case 281:
                c cVar = this.h;
                a(cVar.f305b.A != 0, "cannot use " + a((Object) "...") + " outside a vararg function");
                rVar.a(13, cVar.d(38, 0, 1, 0));
                break;
            case 290:
                rVar.a(5, 0);
                rVar.f353b.call(this.f324f.f350b.f347a);
                break;
            case 293:
                a(rVar, this.f324f.f350b.f348b);
                break;
            default:
                i(rVar);
                return;
        }
        i();
    }

    int G(int i) {
        switch (i) {
            case 35:
                return 2;
            case 45:
                return 0;
            case 126:
                return 4;
            case 271:
                return 1;
            default:
                return 3;
        }
    }

    int H(int i) {
        switch (i) {
            case 37:
                return 4;
            case 38:
                return 16;
            case 42:
                return 2;
            case 43:
                return 0;
            case 45:
                return 1;
            case 47:
                return 3;
            case 60:
                return 9;
            case 62:
                return 11;
            case 94:
                return 5;
            case 124:
                return 17;
            case 126:
                return 18;
            case 257:
                return 13;
            case 272:
                return 14;
            case 279:
                return 15;
            case 280:
                return 6;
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

    int b(r rVar, int i) {
        l();
        int iG = G(this.f324f.f349a);
        if (iG != 3) {
            int i2 = this.f322d;
            i();
            b(rVar, 80);
            this.h.a(iG, rVar, i2);
        } else {
            j(rVar);
        }
        int iH = H(this.f324f.f349a);
        while (iH != 21 && s[iH].f345a > i) {
            r rVar2 = new r();
            int i3 = this.f322d;
            i();
            this.h.a(iH, rVar);
            int iB = b(rVar2, s[iH].f346b);
            this.h.b(iH, rVar, rVar2, i3);
            iH = iB;
        }
        m();
        return iH;
    }

    void k(r rVar) {
        b(rVar, 0);
    }

    boolean b(boolean z) {
        switch (this.f324f.f349a) {
            case 260:
            case 261:
            case 262:
            case 289:
                return true;
            case 277:
                return z;
            default:
                return false;
        }
    }

    void r() {
        c cVar = this.h;
        cVar.a(new d(), false);
        A();
        cVar.a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class g9.g
    	at g9.j.l(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:17)
    	at k4.a.y(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:78)
    	at ga.d.o(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:186)
    	at ga.c.apply(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:1776)
    	at ga.d.c(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:30)
     */
    void a(l lVar, r rVar) {
        c cVar = this.h;
        short s2 = cVar.p;
        boolean z = false;
        while (lVar != null) {
            if (lVar.f340b.f352a == 9) {
                if (lVar.f340b.f353b.f358c == rVar.f352a && lVar.f340b.f353b.f357b == rVar.f353b.f360e) {
                    lVar.f340b.f353b.f358c = (short) 7;
                    lVar.f340b.f353b.f357b = s2;
                    z = true;
                }
                if (rVar.f352a == 7 && lVar.f340b.f353b.f356a == rVar.f353b.f360e) {
                    lVar.f340b.f353b.f356a = s2;
                    z = true;
                }
            }
            lVar = lVar.f339a;
        }
        if (z) {
            cVar.d(rVar.f352a == 7 ? 0 : 5, s2, rVar.f353b.f360e, 0);
            cVar.z(1);
        }
    }

    void a(l lVar, int i) {
        r rVar = new r();
        a(7 <= lVar.f340b.f352a && lVar.f340b.f352a <= 9, "syntax error");
        if (A(44)) {
            l lVar2 = new l();
            lVar2.f339a = lVar;
            i(lVar2.f340b);
            if (lVar2.f340b.f352a != 9) {
                a(lVar, lVar2.f340b);
            }
            a(lVar2, i + 1);
        } else {
            C(61);
            int iG = g(rVar);
            if (iG != i) {
                a(i, iG, rVar);
                if (iG > i) {
                    c cVar = this.h;
                    cVar.p = (short) (cVar.p - (iG - i));
                }
            } else {
                this.h.e(rVar);
                this.h.a(lVar.f340b, rVar);
                return;
            }
        }
        rVar.a(6, this.h.p - 1);
        this.h.a(lVar.f340b, rVar);
    }

    int s() {
        r rVar = new r();
        k(rVar);
        if (rVar.f352a == 1) {
            rVar.f352a = 3;
        }
        this.h.n(rVar);
        return rVar.f355d.f319a;
    }

    void I(int i) {
        LuaString luaStringK2;
        int i2 = this.f322d;
        if (A(266)) {
            luaStringK2 = k();
        } else {
            i();
            luaStringK2 = LuaString.K2("break");
        }
        k kVar = this.m;
        m[] mVarArrA = a(this.m.f335c, this.m.f336d + 1);
        kVar.f335c = mVarArrA;
        k kVar2 = this.m;
        int i3 = kVar2.f336d;
        kVar2.f336d = i3 + 1;
        E(a(mVarArrA, i3, luaStringK2, i2, i));
    }

    void t() {
        while (true) {
            if (this.f324f.f349a == 59 || this.f324f.f349a == 288) {
                z();
            } else {
                return;
            }
        }
    }

    void a(LuaString luaString, int i) {
        this.h.a(this.m.f337e, this.m.f338f, luaString);
        C(288);
        k kVar = this.m;
        m[] mVarArrA = a(this.m.f337e, this.m.f338f + 1);
        kVar.f337e = mVarArrA;
        k kVar2 = this.m;
        int i2 = kVar2.f338f;
        kVar2.f338f = i2 + 1;
        int iA = a(mVarArrA, i2, luaString, i, this.h.c());
        t();
        if (b(false)) {
            this.m.f337e[iA].f344d = this.h.f309f.f314d;
        }
        a(this.m.f337e[iA]);
    }

    void J(int i) {
        c cVar = this.h;
        d dVar = new d();
        i();
        int iC = cVar.c();
        int iS = s();
        cVar.a(dVar, true);
        C(259);
        r();
        cVar.f(cVar.b(), iC);
        b(262, 278, i);
        cVar.a();
        cVar.x(iS);
    }

    void K(int i) {
        c cVar = this.h;
        int iC = cVar.c();
        d dVar = new d();
        d dVar2 = new d();
        cVar.a(dVar, true);
        cVar.a(dVar2, false);
        i();
        A();
        b(277, 273, i);
        int iS = s();
        if (dVar2.f315e) {
            cVar.g(iS, dVar2.f314d);
        }
        cVar.a();
        cVar.f(iS, iC);
        cVar.a();
    }

    int u() {
        r rVar = new r();
        k(rVar);
        int i = rVar.f352a;
        this.h.h(rVar);
        return i;
    }

    void a(int i, int i2, int i3, boolean z) {
        int iB;
        d dVar = new d();
        c cVar = this.h;
        D(3);
        C(259);
        int iB2 = z ? cVar.b(33, i, -1) : cVar.b();
        cVar.a(dVar, false);
        D(i3);
        cVar.z(i3);
        r();
        cVar.a();
        cVar.x(iB2);
        if (z) {
            iB = cVar.b(32, i, -1);
        } else {
            cVar.d(34, i, 0, i3);
            cVar.C(i2);
            iB = cVar.b(35, i + 2, -1);
        }
        cVar.f(iB, iB2 + 1);
        cVar.C(i2);
    }

    void b(LuaString luaString, int i) {
        c cVar = this.h;
        short s2 = cVar.p;
        g("(for index)");
        g("(for limit)");
        g("(for step)");
        b(luaString);
        C(61);
        u();
        C(44);
        u();
        if (A(44)) {
            u();
        } else {
            cVar.i(cVar.p, cVar.b(LuaLong.I2(1L)));
            cVar.z(1);
        }
        a((int) s2, i, 1, true);
    }

    void c(LuaString luaString) {
        c cVar = this.h;
        r rVar = new r();
        int i = 4;
        short s2 = cVar.p;
        g("(for generator)");
        g("(for state)");
        g("(for control)");
        b(luaString);
        while (A(44)) {
            b(k());
            i++;
        }
        C(268);
        int i2 = this.f322d;
        a(3, g(rVar), rVar);
        cVar.y(3);
        a((int) s2, i2, i - 3, false);
    }

    void L(int i) {
        c cVar = this.h;
        cVar.a(new d(), true);
        i();
        LuaString luaStringK = k();
        switch (this.f324f.f349a) {
            case 44:
            case 268:
                c(luaStringK);
                break;
            case 61:
                b(luaStringK, i);
                break;
            default:
                c(String.valueOf(a((Object) "=")) + " or " + a((Object) "in") + " expected");
                break;
        }
        b(262, 264, i);
        cVar.a();
    }

    void a(f fVar) {
        int iB;
        r rVar = new r();
        d dVar = new d();
        i();
        k(rVar);
        C(275);
        if (this.f324f.f349a == 266 || this.f324f.f349a == 258) {
            this.h.o(rVar);
            this.h.a(dVar, false);
            I(rVar.f354c.f319a);
            t();
            if (b(false)) {
                this.h.a();
                return;
            }
            iB = this.h.b();
        } else {
            this.h.n(rVar);
            this.h.a(dVar, false);
            iB = rVar.f355d.f319a;
        }
        A();
        this.h.a();
        if (this.f324f.f349a == 260 || this.f324f.f349a == 261) {
            this.h.a(fVar, this.h.b());
        }
        this.h.x(iB);
    }

    void M(int i) {
        f fVar = new f(-1);
        a(fVar);
        while (this.f324f.f349a == 261) {
            a(fVar);
        }
        if (A(260)) {
            r();
        }
        b(262, 267, i);
        this.h.x(fVar.f319a);
    }

    void v() {
        r rVar = new r();
        c cVar = this.h;
        b(k());
        D(1);
        a(rVar, false, this.f322d);
        cVar.p(cVar.n - 1).f435b = cVar.f310g;
    }

    void w() {
        int iG = 0;
        r rVar = new r();
        int i = 0;
        do {
            b(k());
            i++;
        } while (A(44));
        if (A(61)) {
            iG = g(rVar);
        } else {
            rVar.f352a = 0;
        }
        a(i, iG, rVar);
        D(i);
    }

    boolean l(r rVar) {
        b(rVar);
        while (this.f324f.f349a == 46) {
            d(rVar);
        }
        if (this.f324f.f349a != 58) {
            return false;
        }
        d(rVar);
        return true;
    }

    void N(int i) {
        r rVar = new r();
        r rVar2 = new r();
        i();
        a(rVar2, l(rVar), i);
        this.h.a(rVar, rVar2);
        this.h.C(i);
    }

    void x() {
        c cVar = this.h;
        l lVar = new l();
        i(lVar.f340b);
        if (this.f324f.f349a == 61 || this.f324f.f349a == 44) {
            lVar.f339a = null;
            a(lVar, 1);
        } else {
            a(lVar.f340b.f352a == 12, "syntax error");
            d(cVar.a(lVar.f340b), 1);
        }
    }

    void y() {
        int i;
        int i2;
        c cVar = this.h;
        r rVar = new r();
        if (b(true) || this.f324f.f349a == 59) {
            i = 0;
            i2 = 0;
        } else {
            int iG = g(rVar);
            if (y(rVar.f352a)) {
                cVar.c(rVar);
                if (rVar.f352a == 12 && iG == 1) {
                    a(cVar.a(rVar), 30);
                    a(luaj.m.b(cVar.b(rVar)) == cVar.n);
                }
                i = -1;
                i2 = cVar.n;
            } else if (iG == 1) {
                i = iG;
                i2 = cVar.i(rVar);
            } else {
                cVar.h(rVar);
                i2 = cVar.n;
                a(iG == cVar.p - i2);
                i = iG;
            }
        }
        cVar.c(i2, i);
        A(59);
    }

    void z() {
        int i = this.f322d;
        l();
        switch (this.f324f.f349a) {
            case 59:
                i();
                break;
            case 258:
            case 266:
                I(this.h.b());
                break;
            case 259:
                i();
                r();
                b(262, 259, i);
                break;
            case 264:
                L(i);
                break;
            case 265:
                N(i);
                break;
            case 267:
                M(i);
                break;
            case 269:
                i();
                if (A(265)) {
                    v();
                } else {
                    w();
                }
                break;
            case 273:
                K(i);
                break;
            case 274:
                i();
                y();
                break;
            case 278:
                J(i);
                break;
            case 288:
                i();
                a(k(), i);
                break;
            default:
                x();
                break;
        }
        a(this.h.f305b.B >= this.h.p && this.h.p >= this.h.n);
        this.h.p = this.h.n;
        m();
    }

    void A() {
        while (!b(true)) {
            if (this.f324f.f349a == 274) {
                z();
                return;
            }
            z();
        }
    }

    public void a(c cVar) {
        a(cVar, new d());
        this.h.f305b.A = 1;
        r rVar = new r();
        rVar.a(7, 0);
        this.h.a(this.o, rVar);
        i();
        A();
        B(289);
        p();
    }
}
