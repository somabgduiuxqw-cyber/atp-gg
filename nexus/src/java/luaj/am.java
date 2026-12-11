package luaj;

import luaj.lib.DebugLib;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class am extends Varargs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LuaValue f386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Varargs f387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Varargs f388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Globals f389d;

    public am(Globals globals, LuaValue luaValue, Varargs varargs) {
        this.f389d = globals;
        this.f386a = luaValue;
        this.f387b = varargs;
    }

    public boolean l_() {
        return true;
    }

    public Varargs b() {
        Varargs varargs = this.f388c;
        if (varargs == null) {
            Globals globals = this.f389d;
            DebugLib debugLib = globals != null ? globals.i0 : null;
            LuaValue luaValue = this.f386a;
            Varargs varargs2 = this.f387b;
            while (varargs == null) {
                if (debugLib != null && !luaValue.f1() && luaValue.g1()) {
                    debugLib.j3(luaValue.y0(), true);
                }
                Varargs varargsInvoke = luaValue.invoke(varargs2);
                if (varargsInvoke.O()) {
                    am amVar = (am) varargsInvoke;
                    luaValue = amVar.f386a;
                    this.f386a = luaValue;
                    Varargs varargs3 = amVar.f387b;
                    this.f387b = varargs3;
                    varargs2 = varargs3;
                } else {
                    this.f388c = varargsInvoke;
                    this.f386a = null;
                    this.f387b = null;
                    varargs = varargsInvoke;
                }
            }
        }
        return varargs;
    }

    public LuaValue c(int i) {
        if (this.f388c == null) {
            b();
        }
        return this.f388c.v(i);
    }

    @Override // luaj.Varargs
    public LuaValue w() {
        if (this.f388c == null) {
            b();
        }
        return this.f388c.w();
    }

    @Override // luaj.Varargs
    public int U() {
        if (this.f388c == null) {
            b();
        }
        return this.f388c.U();
    }

    @Override // luaj.Varargs
    public Varargs e0(int i) {
        if (this.f388c == null) {
            b();
        }
        return this.f388c.e0(i);
    }
}
