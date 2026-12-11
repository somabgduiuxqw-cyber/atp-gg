package f;

import luaj.Globals;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.lib.DebugLib;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class c extends Varargs {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LuaValue f95b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Varargs f96c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Varargs f97d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Globals f98e;

    public c(Globals globals, LuaValue luaValue, Varargs varargs) {
        this.f98e = globals;
        this.f95b = luaValue;
        this.f96c = varargs;
    }

    @Override // luaj.Varargs
    public Varargs N() {
        Varargs varargs = this.f97d;
        if (varargs == null) {
            Globals globals = this.f98e;
            DebugLib debugLib = globals != null ? globals.i0 : null;
            LuaValue luaValue = this.f95b;
            Varargs varargs2 = this.f96c;
            while (varargs == null) {
                if (debugLib != null && !luaValue.f1() && luaValue.g1()) {
                    debugLib.j3(luaValue.y0(), true);
                }
                Varargs varargsD1 = luaValue.D1(varargs2, true);
                if (varargsD1.O()) {
                    c cVar = (c) varargsD1;
                    luaValue = cVar.f95b;
                    this.f95b = luaValue;
                    varargs2 = cVar.f96c;
                    this.f96c = varargs2;
                } else {
                    this.f97d = varargsD1;
                    this.f95b = null;
                    this.f96c = null;
                    varargs = varargsD1;
                }
            }
        }
        return varargs;
    }

    @Override // luaj.Varargs
    public boolean O() {
        return true;
    }

    @Override // luaj.Varargs
    public int U() {
        if (this.f97d == null) {
            N();
        }
        return this.f97d.U();
    }

    @Override // luaj.Varargs
    public Varargs e0(int i) {
        if (this.f97d == null) {
            N();
        }
        return this.f97d.e0(i);
    }

    @Override // luaj.Varargs
    public LuaValue v(int i) {
        if (this.f97d == null) {
            N();
        }
        return this.f97d.v(i);
    }

    @Override // luaj.Varargs
    public LuaValue w() {
        if (this.f97d == null) {
            N();
        }
        return this.f97d.w();
    }
}
