package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class at extends av {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f403d;

    protected at(LuaValue luaValue, LuaValue luaValue2, ad adVar) {
        super(WeakTable.b(luaValue), WeakTable.b(luaValue2), adVar);
        this.f403d = luaValue.hashCode();
    }

    protected at(at atVar, ad adVar) {
        super(atVar.f405a, atVar.f406b, adVar);
        this.f403d = atVar.f403d;
    }

    @Override // luaj.ad
    public int a(int i) {
        return LuaTable.l3(this.f403d, i);
    }

    @Override // luaj.av
    public ad c(LuaValue luaValue) {
        this.f406b = WeakTable.b(luaValue);
        return this;
    }

    @Override // luaj.av
    public LuaValue c() {
        return WeakTable.a(this.f405a);
    }

    @Override // luaj.av
    public LuaValue d() {
        return WeakTable.a(this.f406b);
    }

    @Override // luaj.av
    protected av c(ad adVar) {
        return new at(this, adVar);
    }
}
