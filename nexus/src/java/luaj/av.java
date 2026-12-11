package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public abstract class av implements ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ad f407c;

    public abstract ad c(LuaValue luaValue);

    protected abstract av c(ad adVar);

    protected av(Object obj, Object obj2, ad adVar) {
        this.f405a = obj;
        this.f406b = obj2;
        this.f407c = adVar;
    }

    @Override // luaj.ad
    public ae a() {
        LuaValue luaValueC = c();
        LuaValue luaValueD = d();
        if (luaValueC != null && luaValueD != null) {
            return new ac(luaValueC, luaValueD);
        }
        this.f405a = null;
        this.f406b = null;
        return null;
    }

    @Override // luaj.ad
    public ae call(LuaValue luaValue) {
        ae aeVarA = a();
        if (aeVarA != null) {
            return aeVarA.call(luaValue);
        }
        return null;
    }

    @Override // luaj.ad
    public boolean b(LuaValue luaValue) {
        ae aeVarA = a();
        return aeVarA != null && aeVarA.b(luaValue);
    }

    @Override // luaj.ad
    public ad u_() {
        return this.f407c;
    }

    @Override // luaj.ad
    public int b(int i) {
        return 0;
    }

    @Override // luaj.ad
    public ad a(ae aeVar, LuaValue luaValue) {
        LuaValue luaValueC = c();
        if (luaValueC != null && aeVar.call(luaValueC) != null) {
            return c(luaValue);
        }
        if (luaValueC != null) {
            this.f407c = this.f407c.a(aeVar, luaValue);
            return this;
        }
        return this.f407c.a(aeVar, luaValue);
    }

    @Override // luaj.ad
    public ad a(ad adVar) {
        if (this.f407c != null) {
            adVar = this.f407c.a(adVar);
        }
        this.f407c = adVar;
        return (c() == null || d() == null) ? this.f407c : this;
    }

    @Override // luaj.ad
    public ad a(ae aeVar) {
        LuaValue luaValueC = c();
        if (luaValueC == null) {
            return this.f407c.a(aeVar);
        }
        if (aeVar.b(luaValueC)) {
            this.f406b = null;
            return this;
        }
        this.f407c = this.f407c.a(aeVar);
        return this;
    }

    @Override // luaj.ad
    public ad b(ad adVar) {
        if (c() == null || d() == null) {
            return adVar;
        }
        if (adVar != null || this.f407c != null) {
            return c(adVar);
        }
        return this;
    }

    public LuaValue c() {
        return (LuaValue) this.f405a;
    }

    public LuaValue d() {
        return (LuaValue) this.f406b;
    }
}
