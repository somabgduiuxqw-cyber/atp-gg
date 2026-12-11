package luaj.lib.jse;

import luaj.Globals;
import luaj.Hlp;
import luaj.LuaTable;
import luaj.LuaValue;
import luaj.Pf;
import luaj.Varargs;
import luaj.a.t;
import luaj.lib.Bit32Lib;
import luaj.lib.DebugLib;
import luaj.lib.PackageLib;
import luaj.lib.TableLib;
import luaj.lib.Utf8Lib;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class JsePlatform {
    public static Globals debugGlobals() {
        Globals globalsStandardGlobals = standardGlobals();
        globalsStandardGlobals.t1(new DebugLib());
        return globalsStandardGlobals;
    }

    public static Varargs luaMain(LuaValue luaValue, String[] strArr) {
        Globals globalsStandardGlobals = standardGlobals();
        int length = strArr.length;
        LuaValue[] luaValueArr = new LuaValue[strArr.length];
        for (int i = 0; i < length; i++) {
            luaValueArr[i] = LuaValue.K2(strArr[i]);
        }
        LuaTable luaTableU2 = LuaValue.u2(luaValueArr);
        luaTableU2.g2("n", length);
        globalsStandardGlobals.j2(LuaValue.K2("arg"), luaTableU2);
        luaValue.setuservalue(globalsStandardGlobals);
        return luaValue.invoke(LuaValue.O2(luaValueArr));
    }

    public static Globals standardGlobals() {
        Globals globals = new Globals();
        Hlp.G = globals;
        globals.t1(new JseBaseLib());
        globals.t1(new PackageLib());
        globals.t1(new Bit32Lib());
        globals.t1(new TableLib());
        globals.t1(new JseStringLib());
        globals.t1(new JseMathLib());
        globals.t1(new JseIoLib());
        globals.t1(new JseOsLib());
        globals.t1(new LuajavaLib());
        globals.t1(new DebugLib());
        globals.t1(new Utf8Lib());
        Pf.a(globals);
        t.a(globals);
        return globals;
    }
}
