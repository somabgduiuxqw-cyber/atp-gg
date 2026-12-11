package luaj.lib.jse;

import java.lang.reflect.Array;
import luaj.LuaString;
import luaj.LuaTable;
import luaj.LuaUserdata;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.lib.OneArgFunction;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class JavaArray extends LuaUserdata {
    static final LuaString E;
    static final LuaTable array_metatable;
    static final LuaValue LENGTH = LuaValue.K2("length");
    static final LuaValue CLASS = LuaValue.K2("class");

    private static final class LenFunction extends OneArgFunction {
        @Override // luaj.lib.OneArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public LuaValue call(LuaValue luaValue) {
            return LuaValue.I2(Array.getLength(((LuaUserdata) luaValue).m_instance));
        }
    }

    static {
        LuaTable luaTable = new LuaTable();
        array_metatable = luaTable;
        luaTable.d2(LuaValue.x, new LenFunction());
        E = LuaValue.K2("__newindex");
    }

    JavaArray(Object obj) {
        super(obj);
        k2(array_metatable);
    }

    @Override // luaj.LuaUserdata
    public Varargs A(LuaValue luaValue) {
        int length = Array.getLength(this.m_instance);
        int iY2 = luaValue.l1() ? 0 : luaValue.y2() + 1;
        return iY2 >= length ? LuaValue.f255c : LuaValue.O2(new LuaValue[]{CoerceJavaToLua.coerce(Integer.valueOf(iY2)), CoerceJavaToLua.coerce(Array.get(this.m_instance, iY2))});
    }

    @Override // luaj.LuaUserdata, luaj.LuaValue
    public LuaValue U0(LuaValue luaValue) {
        if (luaValue.equals(LENGTH)) {
            return LuaValue.I2(Array.getLength(this.m_instance));
        }
        if (luaValue.equals(CLASS)) {
            return CoerceJavaToLua.coerce(this.m_instance.getClass());
        }
        if (!luaValue.j1()) {
            return super.U0(luaValue);
        }
        int iY2 = luaValue.y2() - 1;
        return (iY2 < 0 || iY2 >= Array.getLength(this.m_instance)) ? LuaValue.f255c : CoerceJavaToLua.coerce(Array.get(this.m_instance, luaValue.y2() - 1));
    }

    @Override // luaj.LuaUserdata, luaj.LuaValue
    public void j2(LuaValue luaValue, LuaValue luaValue2) {
        if (!luaValue.j1()) {
            super.j2(luaValue, luaValue2);
            return;
        }
        int iY2 = luaValue.y2() - 1;
        if (iY2 >= 0 && iY2 < Array.getLength(this.m_instance)) {
            Array.set(this.m_instance, iY2, CoerceLuaToJava.coerce(luaValue2, this.m_instance.getClass().getComponentType()));
            return;
        }
        if (this.m_metatable != null) {
            if (!this.m_metatable.V1(E).l1() || LuaValue.l2(this, luaValue, luaValue2)) {
                return;
            }
        }
        LuaValue.R0("array index out of bounds");
    }
}
