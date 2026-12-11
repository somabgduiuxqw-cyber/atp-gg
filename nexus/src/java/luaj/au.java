package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class au extends av {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f404d;

    protected au(LuaValue luaValue, LuaValue luaValue2, ad adVar) {
        super(WeakTable.b(luaValue), luaValue2, adVar);
        this.f404d = luaValue.hashCode();
    }

    protected au(au auVar, ad adVar) {
        super(auVar.f405a, auVar.f406b, adVar);
        this.f404d = auVar.f404d;
    }

    @Override // luaj.ad
    public int a(int i) {
        return LuaTable.l3(this.f404d, i);
    }

    @Override // luaj.av
    public ad c(LuaValue luaValue) {
        this.f406b = luaValue;
        return this;
    }

    @Override // luaj.av
    public LuaValue c() {
        return WeakTable.a(this.f405a);
    }

    @Override // luaj.av
    protected av c(ad adVar) {
        return new au(this, adVar);
    }
}
