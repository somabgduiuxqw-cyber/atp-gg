package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class ai implements ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LuaValue f376a;

    public ai(LuaValue luaValue) {
        this.f376a = luaValue;
    }

    @Override // luaj.ah
    public boolean U() {
        return false;
    }

    @Override // luaj.ah
    public boolean V() {
        return false;
    }

    @Override // luaj.ah
    public LuaValue W() {
        return this.f376a;
    }

    @Override // luaj.ah
    public ad e(LuaValue luaValue, LuaValue luaValue2) {
        return Hlp.f(luaValue, luaValue2);
    }

    @Override // luaj.ah
    public LuaValue E(LuaValue luaValue) {
        return luaValue;
    }

    @Override // luaj.ah
    public LuaValue a(LuaValue[] luaValueArr, int i) {
        return luaValueArr[i];
    }
}
