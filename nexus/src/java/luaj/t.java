package luaj;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class t implements ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ad f537b;

    private t(LuaValue luaValue, ad adVar) {
        this.f536a = LuaTable.r3(luaValue) ? new WeakReference(luaValue) : luaValue;
        this.f537b = adVar;
    }

    /* synthetic */ t(LuaValue luaValue, ad adVar, t tVar) {
        this(luaValue, adVar);
    }

    private LuaValue c() {
        return (LuaValue) (this.f536a instanceof WeakReference ? ((WeakReference) this.f536a).get() : this.f536a);
    }

    @Override // luaj.ad
    public int a(int i) {
        return 0;
    }

    @Override // luaj.ad
    public ae a() {
        return null;
    }

    @Override // luaj.ad
    public ae call(LuaValue luaValue) {
        return null;
    }

    @Override // luaj.ad
    public boolean b(LuaValue luaValue) {
        LuaValue luaValueC = c();
        return luaValueC != null && luaValue.T1(luaValueC);
    }

    @Override // luaj.ad
    public ad u_() {
        return this.f537b;
    }

    @Override // luaj.ad
    public int b(int i) {
        return -1;
    }

    @Override // luaj.ad
    public ad a(ae aeVar, LuaValue luaValue) {
        ad adVarA = this.f537b != null ? this.f537b.a(aeVar, luaValue) : null;
        if (c() == null) {
            return adVarA;
        }
        this.f537b = adVarA;
        return this;
    }

    @Override // luaj.ad
    public ad a(ad adVar) {
        return this.f537b != null ? this.f537b.a(adVar) : adVar;
    }

    @Override // luaj.ad
    public ad a(ae aeVar) {
        if (c() == null) {
            return this.f537b;
        }
        this.f537b = this.f537b.a(aeVar);
        return this;
    }

    @Override // luaj.ad
    public ad b(ad adVar) {
        return adVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<dead");
        LuaValue luaValueC = c();
        if (luaValueC != null) {
            sb.append(": ");
            sb.append(luaValueC.toString());
        }
        sb.append('>');
        if (this.f537b != null) {
            sb.append("; ");
            sb.append(this.f537b.toString());
        }
        return sb.toString();
    }
}
