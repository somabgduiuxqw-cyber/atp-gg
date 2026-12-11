package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class y extends af {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f542b;

    y(LuaValue luaValue, int i) {
        super(luaValue);
        this.f542b = i;
    }

    @Override // luaj.v, luaj.ae
    public LuaValue t_() {
        return LuaTable.I2(this.f542b);
    }

    int h() {
        return this.f542b;
    }

    @Override // luaj.v
    public v a_(LuaValue luaValue) {
        if (luaValue instanceof LuaBoolean) {
            return new s(this.f368a, luaValue.w2());
        }
        LuaValue luaValueB2 = luaValue.B2();
        if (luaValueB2.l1()) {
            return new ac(this.f368a, luaValue);
        }
        if (luaValueB2 instanceof LuaLong) {
            long jC0 = luaValueB2.C0();
            int i = (int) jC0;
            if (i == jC0) {
                this.f542b = i;
                return this;
            }
            return new ab(this.f368a, jC0);
        }
        double dX2 = luaValueB2.x2();
        float f2 = (float) dX2;
        return ((double) f2) == dX2 ? new w(this.f368a, f2) : new u(this.f368a, dX2);
    }
}
