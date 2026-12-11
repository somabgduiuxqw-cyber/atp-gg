package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class aq extends Varargs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LuaValue[] f396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Varargs f398d;

    public aq(LuaValue[] luaValueArr, int i, int i2, Varargs varargs) {
        this.f396b = luaValueArr;
        this.f395a = i;
        this.f397c = i2;
        this.f398d = varargs;
    }

    public LuaValue c(int i) {
        return i < 1 ? LuaValue.f255c : i <= this.f397c ? this.f396b[(this.f395a + i) - 1] : this.f398d.v(i - this.f397c);
    }

    @Override // luaj.Varargs
    public int U() {
        return this.f397c + this.f398d.U();
    }

    @Override // luaj.Varargs
    public LuaValue w() {
        return this.f397c > 0 ? this.f396b[this.f395a] : this.f398d.w();
    }

    @Override // luaj.Varargs
    public Varargs e0(int i) {
        if (i <= 0) {
            LuaValue.k0(1, "start must be > 0");
        }
        if (i != 1) {
            if (i > this.f397c) {
                return this.f398d.e0(i - this.f397c);
            }
            return LuaValue.Q2(this.f396b, (this.f395a + i) - 1, this.f397c - (i - 1), this.f398d);
        }
        return this;
    }

    void b(LuaValue[] luaValueArr, int i, int i2) {
        int iMin = Math.min(this.f397c, i2);
        System.arraycopy(this.f396b, this.f395a, luaValueArr, i, iMin);
        this.f398d.L(luaValueArr, i + iMin, i2 - iMin);
    }
}
