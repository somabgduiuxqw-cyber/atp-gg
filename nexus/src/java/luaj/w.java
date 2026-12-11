package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class w extends af {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f539b;

    w(LuaValue luaValue, float f2) {
        super(luaValue);
        this.f539b = f2;
    }

    @Override // luaj.v, luaj.ae
    public LuaValue t_() {
        return LuaTable.J2(this.f539b);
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
            return ((long) i) == jC0 ? new y(this.f368a, i) : new ab(this.f368a, jC0);
        }
        double dX2 = luaValueB2.x2();
        float f2 = (float) dX2;
        if (f2 == dX2) {
            this.f539b = f2;
            return this;
        }
        return new u(this.f368a, dX2);
    }
}
