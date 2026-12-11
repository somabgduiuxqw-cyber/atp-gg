package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
abstract class af extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final LuaValue f368a;

    af(LuaValue luaValue) {
        this.f368a = luaValue;
    }

    @Override // luaj.v, luaj.ae
    public final LuaValue c() {
        return this.f368a;
    }

    @Override // luaj.v, luaj.ad
    public final int a(int i) {
        return LuaTable.j3(this.f368a, i);
    }

    @Override // luaj.v, luaj.ae, luaj.ad
    public final boolean b(LuaValue luaValue) {
        return luaValue.T1(this.f368a);
    }
}
