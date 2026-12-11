package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class aw extends av {
    protected aw(LuaValue luaValue, LuaValue luaValue2, ad adVar) {
        super(luaValue, WeakTable.b(luaValue2), adVar);
    }

    protected aw(aw awVar, ad adVar) {
        super(awVar.f405a, awVar.f406b, adVar);
    }

    @Override // luaj.ad
    public int a(int i) {
        return LuaTable.j3(c(), i);
    }

    @Override // luaj.av
    public ad c(LuaValue luaValue) {
        this.f406b = WeakTable.b(luaValue);
        return this;
    }

    @Override // luaj.av
    public LuaValue d() {
        return WeakTable.a(this.f406b);
    }

    @Override // luaj.av
    protected av c(ad adVar) {
        return new aw(this, adVar);
    }
}
