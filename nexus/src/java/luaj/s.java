package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class s extends af {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f535b;

    s(LuaValue luaValue, boolean z) {
        super(luaValue);
        this.f535b = z;
    }

    @Override // luaj.v, luaj.ae
    public LuaValue t_() {
        return LuaTable.H2(this.f535b);
    }

    @Override // luaj.v
    public v a_(LuaValue luaValue) {
        if (luaValue instanceof LuaBoolean) {
            this.f535b = luaValue == LuaValue.f256d;
            return this;
        }
        if (luaValue instanceof LuaLong) {
            long jC0 = luaValue.C0();
            int i = (int) jC0;
            return ((long) i) == jC0 ? new y(this.f368a, i) : new ab(this.f368a, jC0);
        }
        if (luaValue instanceof LuaDouble) {
            double dX2 = luaValue.x2();
            float f2 = (float) dX2;
            return ((double) f2) == dX2 ? new w(this.f368a, f2) : new u(this.f368a, dX2);
        }
        return new ac(this.f368a, luaValue);
    }
}
