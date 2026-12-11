package lasm;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import lasm.LasmBase;
import luaj.LuaString;
import luaj.LuaValue;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class b extends luaj.h {
    a[] A;
    g.f B;
    HashMap C;
    HashMap D;
    HashMap E;
    a[] w;
    a[] y;
    int p = 0;
    int q = 0;
    int r = 0;
    int s = 0;
    int t = 0;
    int u = 0;
    int v = 0;
    int x = 0;
    int z = 0;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e.f f174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f175b;

        a(e.f fVar, int i) {
            this.f174a = fVar;
            this.f175b = i;
        }
    }

    b() {
        this.f424a = new LuaValue[8];
        this.f425b = new int[8];
        this.f426c = new luaj.h[8];
        this.f427d = new int[8];
        this.f428e = new f.b[8];
        this.f429f = new f.d[8];
        this.w = new a[8];
        this.y = new a[8];
        this.C = new HashMap();
        this.D = new HashMap();
        this.E = new HashMap();
        this.B = new g.f(this);
    }

    int c(LuaValue luaValue) {
        return luaValue instanceof LasmBase.Internal ? luaValue.C2() : luaj.b.l(m(luaValue));
    }

    void d(e.f fVar, b bVar) {
        String lowerCase = fVar.f85f.toLowerCase(Locale.ENGLISH);
        a aVar = (a) this.E.get(lowerCase);
        if (aVar == null) {
            this.E.put(lowerCase, new a(fVar, this.s));
            luaj.h[] hVarArr = this.f426c;
            int i = this.s;
            this.s = i + 1;
            this.f426c = (luaj.h[]) d.d.b(hVarArr, i, bVar);
            return;
        }
        throw new e.b(fVar, "Duplicate function name '" + fVar.f85f + "' (used at line " + aVar.f174a.f81b + ")");
    }

    void e(e.f fVar) {
        String lowerCase = fVar.f85f.toLowerCase(Locale.ENGLISH);
        a aVar = (a) this.D.get(lowerCase);
        if (aVar == null) {
            this.D.put(lowerCase, new a(fVar, this.q));
            return;
        }
        throw new e.b(fVar, "Try redefine label '" + fVar.f85f + "' (already defined at line " + aVar.f174a.f81b + ")");
    }

    void f(e.f fVar) {
        this.r = LasmBase.e(fVar);
    }

    public int g(int i) {
        if (this.r != 0) {
            int[] iArr = this.f427d;
            int length = iArr.length;
            int i2 = this.q;
            if (length <= i2) {
                this.f427d = Arrays.copyOf(iArr, d.d.c(i2 + 1));
            }
            int[] iArr2 = this.f427d;
            int i3 = this.q;
            iArr2[i3] = this.r;
            this.t = i3 + 1;
        }
        int[] iArr3 = this.f425b;
        int i4 = this.q;
        this.q = i4 + 1;
        this.f425b = d.d.a(iArr3, i4, i);
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:3:0x000b, B:6:0x0016, B:7:0x0019, B:8:0x0034, B:11:0x0038, B:14:0x004c, B:15:0x0064, B:17:0x007e, B:24:0x0096, B:23:0x008b, B:28:0x00a5, B:32:0x00b9, B:31:0x00af, B:41:0x00de, B:40:0x00d3, B:35:0x00c2, B:45:0x00f1, B:49:0x00fe, B:48:0x00fa, B:55:0x0111, B:63:0x0132, B:65:0x0136, B:69:0x0144, B:68:0x013e, B:70:0x014d, B:106:0x01a6, B:118:0x01ce, B:119:0x01e2, B:123:0x01f0, B:124:0x01f5, B:127:0x0206, B:128:0x0214), top: B:135:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:3:0x000b, B:6:0x0016, B:7:0x0019, B:8:0x0034, B:11:0x0038, B:14:0x004c, B:15:0x0064, B:17:0x007e, B:24:0x0096, B:23:0x008b, B:28:0x00a5, B:32:0x00b9, B:31:0x00af, B:41:0x00de, B:40:0x00d3, B:35:0x00c2, B:45:0x00f1, B:49:0x00fe, B:48:0x00fa, B:55:0x0111, B:63:0x0132, B:65:0x0136, B:69:0x0144, B:68:0x013e, B:70:0x014d, B:106:0x01a6, B:118:0x01ce, B:119:0x01e2, B:123:0x01f0, B:124:0x01f5, B:127:0x0206, B:128:0x0214), top: B:135:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0136 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:3:0x000b, B:6:0x0016, B:7:0x0019, B:8:0x0034, B:11:0x0038, B:14:0x004c, B:15:0x0064, B:17:0x007e, B:24:0x0096, B:23:0x008b, B:28:0x00a5, B:32:0x00b9, B:31:0x00af, B:41:0x00de, B:40:0x00d3, B:35:0x00c2, B:45:0x00f1, B:49:0x00fe, B:48:0x00fa, B:55:0x0111, B:63:0x0132, B:65:0x0136, B:69:0x0144, B:68:0x013e, B:70:0x014d, B:106:0x01a6, B:118:0x01ce, B:119:0x01e2, B:123:0x01f0, B:124:0x01f5, B:127:0x0206, B:128:0x0214), top: B:135:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void h(e.f r7, luaj.LuaValue r8, luaj.LuaValue r9, luaj.LuaValue r10, e.f r11, e.f r12) {
        /*
            Method dump skipped, instruction units count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lasm.b.h(e.f, luaj.LuaValue, luaj.LuaValue, luaj.LuaValue, e.f, e.f):void");
    }

    void i(LasmBase.Internal internal, e.f fVar) {
        f.d[] dVarArr = this.f429f;
        int i = this.v;
        this.v = i + 1;
        this.f429f = (f.d[]) d.d.b(dVarArr, i, new f.d(LasmBase.j(fVar), internal instanceof LasmBase.V, internal.P));
    }

    b j() throws e.b {
        LuaValue[] luaValueArr = this.f424a;
        int length = luaValueArr.length;
        int i = this.p;
        if (length != i) {
            this.f424a = (LuaValue[]) Arrays.copyOf(luaValueArr, i);
        }
        int[] iArr = this.f425b;
        int length2 = iArr.length;
        int i2 = this.q;
        if (length2 != i2) {
            this.f425b = Arrays.copyOf(iArr, i2);
        }
        luaj.h[] hVarArr = this.f426c;
        int length3 = hVarArr.length;
        int i3 = this.s;
        if (length3 != i3) {
            this.f426c = (luaj.h[]) Arrays.copyOf(hVarArr, i3);
        }
        int[] iArr2 = this.f427d;
        int length4 = iArr2.length;
        int i4 = this.t;
        if (length4 != i4) {
            this.f427d = Arrays.copyOf(iArr2, i4);
        }
        f.b[] bVarArr = this.f428e;
        int length5 = bVarArr.length;
        int i5 = this.u;
        if (length5 != i5) {
            this.f428e = (f.b[]) Arrays.copyOf(bVarArr, i5);
        }
        f.d[] dVarArr = this.f429f;
        int length6 = dVarArr.length;
        int i6 = this.v;
        if (length6 != i6) {
            this.f429f = (f.d[]) Arrays.copyOf(dVarArr, i6);
        }
        int i7 = this.x;
        for (int i8 = 0; i8 < i7; i8++) {
            a aVar = this.w[i8];
            if (((a) this.D.get(aVar.f174a.f85f.toLowerCase(Locale.ENGLISH))) == null) {
                throw new e.b(aVar.f174a, "The label " + aVar.f174a.f85f + " is missing");
            }
            g.a.A(new g.d(this.f425b, aVar.f175b), (r5.f175b - aVar.f175b) - 1);
        }
        int i9 = this.z;
        for (int i10 = 0; i10 < i9; i10++) {
            a aVar2 = this.y[i10];
            a aVar3 = (a) this.E.get(aVar2.f174a.f85f.toLowerCase(Locale.ENGLISH));
            if (aVar3 == null) {
                throw new e.b(aVar2.f174a, "The function " + aVar2.f174a.f85f + " is missing");
            }
            g.a.y(new g.d(this.f425b, aVar2.f175b), aVar3.f175b);
        }
        int length7 = this.A.length;
        for (int i11 = 0; i11 < length7; i11++) {
            a aVar4 = this.A[i11];
            if (aVar4 != null) {
                throw new e.b(aVar4.f174a, "No '.end local' for local variable v" + i11);
            }
        }
        this.w = null;
        this.y = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.B = null;
        this.A = null;
        return this;
    }

    void k(LuaValue luaValue) {
    }

    void l(LasmBase.V v, e.f fVar, int i) {
        k(v);
        int iC2 = v.C2();
        a aVar = this.A[iC2];
        if (aVar == null) {
            throw new e.b(v.Q, "Try end not defined local variable v" + iC2);
        }
        if (aVar.f174a.f85f.equals(fVar.f85f)) {
            f.b[] bVarArr = this.f428e;
            a[] aVarArr = this.A;
            bVarArr[aVarArr[iC2].f175b].f94c = this.q + i;
            aVarArr[iC2] = null;
            return;
        }
        throw new e.b(v.Q, "Try end local variable v" + iC2 + " with different name (v" + iC2 + " defined at line " + this.A[iC2].f174a.f81b + " as '" + this.A[iC2].f174a.f85f + "')");
    }

    int m(LuaValue luaValue) {
        if (luaValue instanceof LasmBase.Const) {
            return luaValue.C2();
        }
        Integer numValueOf = (Integer) this.C.get(luaValue);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(this.p);
            this.C.put(luaValue, numValueOf);
            LuaValue[] luaValueArr = this.f424a;
            int i = this.p;
            this.p = i + 1;
            this.f424a = (LuaValue[]) d.d.b(luaValueArr, i, luaValue);
        }
        return numValueOf.intValue();
    }

    int n(e.f fVar) {
        int iE = fVar.f80a == 60 ? LasmBase.e(fVar) : -1;
        if (fVar.f80a == 60) {
            return iE;
        }
        if (((a) this.D.get(fVar.f85f.toLowerCase(Locale.ENGLISH))) != null) {
            return (r1.f175b - this.q) - 1;
        }
        a[] aVarArr = this.w;
        int i = this.x;
        this.x = i + 1;
        this.w = (a[]) d.d.b(aVarArr, i, new a(fVar, this.q));
        return iE;
    }

    int o(e.f fVar) {
        if (fVar.f80a == 79) {
            return LasmBase.e(fVar);
        }
        a[] aVarArr = this.y;
        int i = this.z;
        this.z = i + 1;
        this.y = (a[]) d.d.b(aVarArr, i, new a(fVar, this.q));
        return 262143;
    }

    void p(e.f fVar) {
        int iMax = Math.max(2, LasmBase.g(fVar, 255));
        this.l = iMax;
        if (iMax >= this.j) {
            this.A = new a[iMax];
            return;
        }
        throw new e.b(fVar, ".maxstacksize (" + this.l + ") must be not less .numparams (" + this.j + ")");
    }

    void q(LasmBase.V v, e.f fVar) {
        k(v);
        int iC2 = v.C2();
        a[] aVarArr = this.A;
        if (aVarArr[iC2] == null) {
            aVarArr[iC2] = new a(fVar, this.u);
            f.b[] bVarArr = this.f428e;
            int i = this.u;
            this.u = i + 1;
            LuaString luaStringJ = LasmBase.j(fVar);
            int i2 = this.q;
            this.f428e = (f.b[]) d.d.b(bVarArr, i, new f.b(luaStringJ, i2, i2 + 1));
            return;
        }
        throw new e.b(v.Q, "Try redefine not ended local variable v" + iC2 + " (v" + iC2 + " defined at line " + this.A[iC2].f174a.f81b + " as '" + this.A[iC2].f174a.f85f + "')");
    }
}
