package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class ar extends Varargs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LuaValue[] f399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Varargs f400b;

    ar(LuaValue[] luaValueArr, Varargs varargs) {
        this.f399a = luaValueArr;
        this.f400b = varargs;
    }

    public LuaValue c(int i) {
        return i < 1 ? LuaValue.f255c : i <= this.f399a.length ? this.f399a[i - 1] : this.f400b.v(i - this.f399a.length);
    }

    @Override // luaj.Varargs
    public int U() {
        return this.f399a.length + this.f400b.U();
    }

    @Override // luaj.Varargs
    public LuaValue w() {
        return this.f399a.length > 0 ? this.f399a[0] : this.f400b.w();
    }

    @Override // luaj.Varargs
    public Varargs e0(int i) {
        if (i <= 0) {
            LuaValue.k0(1, "start must be > 0");
        }
        if (i != 1) {
            if (i > this.f399a.length) {
                return this.f400b.e0(i - this.f399a.length);
            }
            return LuaValue.Q2(this.f399a, i - 1, this.f399a.length - (i - 1), this.f400b);
        }
        return this;
    }

    void b(LuaValue[] luaValueArr, int i, int i2) {
        int iMin = Math.min(this.f399a.length, i2);
        System.arraycopy(this.f399a, 0, luaValueArr, i, iMin);
        this.f400b.L(luaValueArr, i + iMin, i2 - iMin);
    }
}
