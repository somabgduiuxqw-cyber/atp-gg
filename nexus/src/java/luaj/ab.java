package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class ab extends af {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f366b;

    ab(LuaValue luaValue, long j) {
        super(luaValue);
        this.f366b = j;
    }

    @Override // luaj.v, luaj.ae
    public LuaValue t_() {
        return LuaTable.I2(this.f366b);
    }

    long h() {
        return this.f366b;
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
                return new y(this.f368a, i);
            }
            this.f366b = jC0;
            return this;
        }
        double dX2 = luaValueB2.x2();
        float f2 = (float) dX2;
        return ((double) f2) == dX2 ? new w(this.f368a, f2) : new u(this.f368a, dX2);
    }
}
