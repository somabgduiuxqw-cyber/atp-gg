package luaj.lib;

import luaj.LuaFunction;
import luaj.LuaValue;
import luaj.Varargs;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public abstract class LibFunction extends LuaFunction {
    protected int R;
    protected String S;

    protected interface a {
        LibFunction a();
    }

    protected LibFunction() {
    }

    protected void V2(LuaValue luaValue, a aVar, String[] strArr) {
        W2(luaValue, aVar, strArr, 0);
    }

    protected void W2(LuaValue luaValue, a aVar, String[] strArr, int i) {
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            LibFunction libFunctionA = aVar.a();
            libFunctionA.R = i + i2;
            String str = strArr[i2];
            libFunctionA.S = str;
            luaValue.i2(str, libFunctionA);
        }
    }

    @Override // luaj.LuaValue
    public LuaValue call() {
        return LuaValue.k0(1, "value expected");
    }

    @Override // luaj.LuaValue
    public abstract LuaValue call(LuaValue luaValue);

    @Override // luaj.LuaFunction, luaj.LuaValue, luaj.Varargs
    public String g0() {
        if (this.S == null) {
            return super.g0();
        }
        return "function: " + this.S;
    }

    @Override // luaj.LuaValue
    public Varargs invoke(Varargs varargs) {
        int iU = varargs.U();
        return iU != 0 ? iU != 1 ? iU != 2 ? iU != 3 ? call(varargs.w(), varargs.v(2), varargs.v(3), varargs.v(4)) : call(varargs.w(), varargs.v(2), varargs.v(3)) : call(varargs.w(), varargs.v(2)) : call(varargs.w()) : call();
    }

    @Override // luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        return call(luaValue);
    }

    @Override // luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
        return call(luaValue, luaValue2);
    }

    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3, LuaValue luaValue4) {
        return call(luaValue, luaValue2, luaValue3);
    }
}
