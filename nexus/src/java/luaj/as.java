package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class as extends Varargs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LuaValue f401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Varargs f402b;

    as(LuaValue luaValue, Varargs varargs) {
        this.f401a = luaValue;
        this.f402b = varargs;
    }

    public LuaValue c(int i) {
        return i == 1 ? this.f401a : this.f402b.v(i - 1);
    }

    @Override // luaj.Varargs
    public int U() {
        return this.f402b.U() + 1;
    }

    @Override // luaj.Varargs
    public LuaValue w() {
        return this.f401a;
    }

    @Override // luaj.Varargs
    public Varargs e0(int i) {
        if (i != 1) {
            if (i == 2) {
                return this.f402b;
            }
            if (i > 2) {
                return this.f402b.e0(i - 1);
            }
            return LuaValue.k0(1, "start must be > 0");
        }
        return this;
    }
}
