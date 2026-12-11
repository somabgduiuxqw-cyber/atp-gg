package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class aa implements ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v f364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ad f365b;

    aa(v vVar, ad adVar) {
        this.f364a = vVar;
        this.f365b = adVar;
    }

    @Override // luaj.ae
    public LuaValue c() {
        return this.f364a.c();
    }

    @Override // luaj.ad
    public int a(int i) {
        return this.f364a.a(i);
    }

    @Override // luaj.ae
    public LuaValue t_() {
        return this.f364a.t_();
    }

    @Override // luaj.ae
    public Varargs f() {
        return this.f364a.f();
    }

    @Override // luaj.ad
    public ae a() {
        return this.f364a;
    }

    @Override // luaj.ae, luaj.ad
    public ae call(LuaValue luaValue) {
        if (this.f364a.b(luaValue)) {
            return this;
        }
        return null;
    }

    @Override // luaj.ae, luaj.ad
    public boolean b(LuaValue luaValue) {
        return this.f364a.b(luaValue);
    }

    @Override // luaj.ad
    public ad u_() {
        return this.f365b;
    }

    @Override // luaj.ad
    public int b(int i) {
        return this.f364a.b(i);
    }

    @Override // luaj.ad
    public ad a(ae aeVar, LuaValue luaValue) {
        if (aeVar != this) {
            return c(this.f365b.a(aeVar, luaValue));
        }
        this.f364a = this.f364a.a_(luaValue);
        return this;
    }

    @Override // luaj.ad
    public ad a(ad adVar) {
        return c(this.f365b.a(adVar));
    }

    @Override // luaj.ad
    public ad a(ae aeVar) {
        if (this == aeVar) {
            return new t(c(), this.f365b, null);
        }
        this.f365b = this.f365b.a(aeVar);
        return this;
    }

    @Override // luaj.ad
    public ad b(ad adVar) {
        return adVar != null ? new aa(this.f364a, adVar) : this.f364a;
    }

    private ad c(ad adVar) {
        if (adVar == null) {
            return this.f364a;
        }
        this.f365b = adVar;
        return this;
    }

    public String toString() {
        return this.f364a + "; " + this.f365b;
    }
}
