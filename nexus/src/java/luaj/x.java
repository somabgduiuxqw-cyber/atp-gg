package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class x extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LuaValue f541b;

    x(int i, LuaValue luaValue) {
        this.f540a = i;
        this.f541b = luaValue;
    }

    @Override // luaj.v, luaj.ae
    public LuaValue c() {
        return LuaTable.I2(this.f540a);
    }

    @Override // luaj.v, luaj.ad
    public int b(int i) {
        if (this.f540a < 1 || this.f540a > i) {
            return 0;
        }
        return this.f540a;
    }

    @Override // luaj.v, luaj.ae
    public LuaValue t_() {
        return this.f541b;
    }

    @Override // luaj.v
    public v a_(LuaValue luaValue) {
        this.f541b = luaValue;
        return this;
    }

    @Override // luaj.v, luaj.ad
    public int a(int i) {
        return LuaTable.l3(LuaLong.V2(this.f540a), i);
    }

    @Override // luaj.v, luaj.ae, luaj.ad
    public boolean b(LuaValue luaValue) {
        return luaValue.m1() && this.f540a == luaValue.y2();
    }
}
