package luaj;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class LuaBoolean extends LuaValue {
    public static LuaValue Q;
    public final boolean P;

    LuaBoolean(boolean z) {
        this.P = z;
    }

    @Override // luaj.LuaValue
    public LuaValue B1() {
        return this.P ? LuaValue.f257e : LuaValue.f256d;
    }

    @Override // luaj.LuaValue
    public int C2() {
        return 1;
    }

    @Override // luaj.LuaValue
    public String D2() {
        return "boolean";
    }

    @Override // luaj.LuaValue
    public boolean E1(boolean z) {
        return this.P;
    }

    @Override // luaj.LuaValue
    public LuaValue V0() {
        return Q;
    }

    @Override // luaj.LuaValue
    public boolean e1() {
        return true;
    }

    @Override // luaj.LuaValue, luaj.Varargs
    public String g0() {
        return this.P ? "true" : "false";
    }

    @Override // luaj.LuaValue
    public boolean v0() {
        return this.P;
    }

    @Override // luaj.LuaValue
    public boolean w2() {
        return this.P;
    }
}
