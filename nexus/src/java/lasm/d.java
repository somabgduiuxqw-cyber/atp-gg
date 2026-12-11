package lasm;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import lasm.LasmBase;
import luaj.LuaValue;
import luaj.al;
import luaj.ao;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class d extends al {
    e[] h;
    e[] j;
    e[] l;
    luaj.a.g m;
    HashMap n;
    HashMap o;
    HashMap p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f179a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f180b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f181c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f182d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f183e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f184f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f185g = 0;
    int i = 0;
    int k = 0;

    d() {
        this.q = new LuaValue[8];
        this.r = new int[8];
        this.s = new al[8];
        this.t = new int[8];
        this.u = new luaj.l[8];
        this.v = new ao[8];
        this.h = new e[8];
        this.j = new e[8];
        this.n = new HashMap();
        this.o = new HashMap();
        this.p = new HashMap();
        this.m = new luaj.a.g(this);
    }

    void a(i iVar) throws m {
        this.B = Math.max(2, LasmBase.a(iVar, 255));
        if (this.B < this.z) {
            throw new m(iVar, ".maxstacksize (" + this.B + ") must be not less .numparams (" + this.z + ")");
        }
        this.l = new e[this.B];
    }

    d a() throws m {
        if (this.q.length != this.f179a) {
            this.q = (LuaValue[]) Arrays.copyOf(this.q, this.f179a);
        }
        if (this.r.length != this.f180b) {
            this.r = Arrays.copyOf(this.r, this.f180b);
        }
        if (this.s.length != this.f182d) {
            this.s = (al[]) Arrays.copyOf(this.s, this.f182d);
        }
        if (this.t.length != this.f183e) {
            this.t = Arrays.copyOf(this.t, this.f183e);
        }
        if (this.u.length != this.f184f) {
            this.u = (luaj.l[]) Arrays.copyOf(this.u, this.f184f);
        }
        if (this.v.length != this.f185g) {
            this.v = (ao[]) Arrays.copyOf(this.v, this.f185g);
        }
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = this.h[i2];
            if (((e) this.o.get(eVar.f186a.f210f.toLowerCase(Locale.ENGLISH))) == null) {
                throw new m(eVar.f186a, "The label " + eVar.f186a.f210f + " is missing");
            }
            luaj.a.a.f(new luaj.a.e(this.r, eVar.f187b), (r0.f187b - eVar.f187b) - 1);
        }
        int i3 = this.k;
        for (int i4 = 0; i4 < i3; i4++) {
            e eVar2 = this.j[i4];
            e eVar3 = (e) this.p.get(eVar2.f186a.f210f.toLowerCase(Locale.ENGLISH));
            if (eVar3 == null) {
                throw new m(eVar2.f186a, "The function " + eVar2.f186a.f210f + " is missing");
            }
            luaj.a.a.e(new luaj.a.e(this.r, eVar2.f187b), eVar3.f187b);
        }
        int length = this.l.length;
        for (int i5 = 0; i5 < length; i5++) {
            e eVar4 = this.l[i5];
            if (eVar4 != null) {
                throw new m(eVar4.f186a, "No '.end local' for local variable v" + i5);
            }
        }
        this.h = null;
        this.j = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.m = null;
        this.l = null;
        return this;
    }

    void a(i iVar, d dVar) throws m {
        String lowerCase = iVar.f210f.toLowerCase(Locale.ENGLISH);
        e eVar = (e) this.p.get(lowerCase);
        if (eVar != null) {
            throw new m(iVar, "Duplicate function name '" + iVar.f210f + "' (used at line " + eVar.f186a.f206b + ")");
        }
        this.p.put(lowerCase, new e(iVar, this.f182d));
        al[] alVarArr = this.s;
        int i = this.f182d;
        this.f182d = i + 1;
        this.s = (al[]) android.c.d.a(alVarArr, i, dVar);
    }

    void a(LasmBase.Internal internal, i iVar) {
        ao[] aoVarArr = this.v;
        int i = this.f185g;
        this.f185g = i + 1;
        this.v = (ao[]) android.c.d.a(aoVarArr, i, new ao(k.e(iVar), internal instanceof LasmBase.V, internal.P));
    }

    void call(LuaValue luaValue) {
    }

    void b(i iVar) throws m {
        String lowerCase = iVar.f210f.toLowerCase(Locale.ENGLISH);
        e eVar = (e) this.o.get(lowerCase);
        if (eVar != null) {
            throw new m(iVar, "Try redefine label '" + iVar.f210f + "' (already defined at line " + eVar.f186a.f206b + ")");
        }
        this.o.put(lowerCase, new e(iVar, this.f180b));
    }

    void c(i iVar) {
        this.f181c = k.a(iVar);
    }

    void a(LasmBase.V v, i iVar) throws m {
        call(v);
        int iE_ = v.e_();
        if (this.l[iE_] != null) {
            throw new m(v.b, "Try redefine not ended local variable v" + iE_ + " (v" + iE_ + " defined at line " + this.l[iE_].f186a.f206b + " as '" + this.l[iE_].f186a.f210f + "')");
        }
        this.l[iE_] = new e(iVar, this.f184f);
        luaj.l[] lVarArr = this.u;
        int i = this.f184f;
        this.f184f = i + 1;
        this.u = (luaj.l[]) android.c.d.a(lVarArr, i, new luaj.l(k.e(iVar), this.f180b, this.f180b + 1));
    }

    void a(LasmBase.V v, i iVar, int i) throws m {
        call(v);
        int iE_ = v.e_();
        if (this.l[iE_] == null) {
            throw new m(v.b, "Try end not defined local variable v" + iE_);
        }
        if (!this.l[iE_].f186a.f210f.equals(iVar.f210f)) {
            throw new m(v.b, "Try end local variable v" + iE_ + " with different name (v" + iE_ + " defined at line " + this.l[iE_].f186a.f206b + " as '" + this.l[iE_].f186a.f210f + "')");
        }
        this.u[this.l[iE_].f187b].f436c = this.f180b + i;
        this.l[iE_] = null;
    }

    int b(LuaValue luaValue) {
        if (luaValue instanceof LasmBase.Const) {
            return luaValue.C2();
        }
        Integer num = (Integer) this.n.get(luaValue);
        if (num == null) {
            Integer numValueOf = Integer.valueOf(this.f179a);
            this.n.put(luaValue, numValueOf);
            LuaValue[] luaValueArr = this.q;
            int i = this.f179a;
            this.f179a = i + 1;
            this.q = (LuaValue[]) android.c.d.a(luaValueArr, i, luaValue);
            num = numValueOf;
        }
        return num.intValue();
    }

    int d(i iVar) {
        int iA = iVar.f205a == 60 ? k.a(iVar) : -1;
        if (iVar.f205a != 60) {
            if (((e) this.o.get(iVar.f210f.toLowerCase(Locale.ENGLISH))) != null) {
                return (r0.f187b - this.f180b) - 1;
            }
            e[] eVarArr = this.h;
            int i = this.i;
            this.i = i + 1;
            this.h = (e[]) android.c.d.a(eVarArr, i, new e(iVar, this.f180b));
            return iA;
        }
        return iA;
    }

    int e(i iVar) {
        if (iVar.f205a == 79) {
            return k.a(iVar);
        }
        e[] eVarArr = this.j;
        int i = this.k;
        this.k = i + 1;
        this.j = (e[]) android.c.d.a(eVarArr, i, new e(iVar, this.f180b));
        return 262143;
    }

    int c(LuaValue luaValue) {
        return luaValue instanceof LasmBase.Internal ? luaValue.C2() : luaj.m.j(b(luaValue));
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01df A[Catch: Throwable -> 0x0030, TryCatch #0 {Throwable -> 0x0030, blocks: (B:3:0x000e, B:4:0x0010, B:5:0x0013, B:6:0x002f, B:11:0x0036, B:13:0x003e, B:14:0x004c, B:16:0x0059, B:18:0x005f, B:19:0x0074, B:32:0x00a4, B:68:0x00f8, B:71:0x010e, B:72:0x0126, B:80:0x0148, B:82:0x014c, B:83:0x0150, B:85:0x015b, B:91:0x016d, B:95:0x0187, B:97:0x018f, B:98:0x0198, B:102:0x01a2, B:106:0x01bf, B:103:0x01af, B:110:0x01d1, B:112:0x01d9, B:113:0x01df, B:115:0x01ed, B:117:0x01f3, B:121:0x0203, B:122:0x020f), top: B:157:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014c A[Catch: Throwable -> 0x0030, TryCatch #0 {Throwable -> 0x0030, blocks: (B:3:0x000e, B:4:0x0010, B:5:0x0013, B:6:0x002f, B:11:0x0036, B:13:0x003e, B:14:0x004c, B:16:0x0059, B:18:0x005f, B:19:0x0074, B:32:0x00a4, B:68:0x00f8, B:71:0x010e, B:72:0x0126, B:80:0x0148, B:82:0x014c, B:83:0x0150, B:85:0x015b, B:91:0x016d, B:95:0x0187, B:97:0x018f, B:98:0x0198, B:102:0x01a2, B:106:0x01bf, B:103:0x01af, B:110:0x01d1, B:112:0x01d9, B:113:0x01df, B:115:0x01ed, B:117:0x01f3, B:121:0x0203, B:122:0x020f), top: B:157:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0198 A[Catch: Throwable -> 0x0030, TryCatch #0 {Throwable -> 0x0030, blocks: (B:3:0x000e, B:4:0x0010, B:5:0x0013, B:6:0x002f, B:11:0x0036, B:13:0x003e, B:14:0x004c, B:16:0x0059, B:18:0x005f, B:19:0x0074, B:32:0x00a4, B:68:0x00f8, B:71:0x010e, B:72:0x0126, B:80:0x0148, B:82:0x014c, B:83:0x0150, B:85:0x015b, B:91:0x016d, B:95:0x0187, B:97:0x018f, B:98:0x0198, B:102:0x01a2, B:106:0x01bf, B:103:0x01af, B:110:0x01d1, B:112:0x01d9, B:113:0x01df, B:115:0x01ed, B:117:0x01f3, B:121:0x0203, B:122:0x020f), top: B:157:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(lasm.i r7, luaj.LuaValue r8, luaj.LuaValue r9, luaj.LuaValue r10, lasm.i r11, lasm.i r12) throws lasm.m {
        /*
            Method dump skipped, instruction units count: 820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lasm.d.a(lasm.i, luaj.LuaValue, luaj.LuaValue, luaj.LuaValue, lasm.i, lasm.i):void");
    }

    public int a(int i) {
        if (this.f181c != 0) {
            if (this.t.length <= this.f180b) {
                this.t = Arrays.copyOf(this.t, android.c.d.a(this.f180b + 1));
            }
            this.t[this.f180b] = this.f181c;
            this.f183e = this.f180b + 1;
        }
        int[] iArr = this.r;
        int i2 = this.f180b;
        this.f180b = i2 + 1;
        this.r = android.c.d.a(iArr, i2, i);
        return 0;
    }
}
