package luaj;

import android.ext.Tools;
import dalvik.system.DexClassLoader;
import java.util.ArrayList;
import java.util.HashMap;
import luaj.lib.jse.CoerceJavaToLua;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class Hlp {
    public static Globals G;
    public static LuaTable mt = new LuaTable();
    public static ArrayList dexes = new ArrayList();
    public static HashMap imported = new HashMap();

    public static void At(String str, LuaValue luaValue) {
        String[] strArrSplit = str.split("[.]");
        int length = strArrSplit.length;
        if (length != 0) {
            if (length == 1) {
                G.j2(LuaValue.K2(strArrSplit[0]), luaValue);
                return;
            }
            LuaValue[] luaValueArr = new LuaValue[length];
            luaValueArr[0] = G;
            for (int i = 1; i < length; i++) {
                LuaValue luaValue2 = luaValueArr[i - 1];
                LuaString luaStringK2 = LuaValue.K2(strArrSplit[i - 1]);
                LuaValue luaValueU0 = luaValue2.U0(luaStringK2);
                if (luaValueU0 == LuaValue.f255c) {
                    luaValueU0 = new LuaTable();
                    luaValue2.j2(luaStringK2, luaValueU0);
                }
                luaValueArr[i] = luaValueU0;
            }
            luaValueArr[length - 1].j2(LuaValue.K2(strArrSplit[length - 1]), luaValue);
        }
    }

    public static LuaValue ImportExecute(String str) {
        if (!dexes.isEmpty()) {
            for (int size = dexes.size() - 1; size >= 0; size--) {
                try {
                    Class clsLoadClass = ((DexClassLoader) dexes.get(size)).loadClass(str);
                    imported.put(str, clsLoadClass);
                    LuaValue luaValueCoerce = CoerceJavaToLua.coerce(clsLoadClass);
                    At(clsLoadClass.getName(), luaValueCoerce);
                    return luaValueCoerce;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (imported.isEmpty() || !imported.containsKey(str)) {
            try {
                Class<?> cls = Class.forName(str);
                imported.put(str, cls);
                LuaValue luaValueCoerce2 = CoerceJavaToLua.coerce(cls);
                At(cls.getName(), luaValueCoerce2);
                return luaValueCoerce2;
            } catch (ClassNotFoundException e3) {
                e3.printStackTrace();
            }
        } else {
            Class cls2 = (Class) imported.get(str);
            if (cls2 != null) {
                LuaValue luaValueCoerce3 = CoerceJavaToLua.coerce(cls2);
                At(cls2.getName(), luaValueCoerce3);
                return luaValueCoerce3;
            }
            try {
                Class<?> cls3 = Class.forName(str);
                imported.put(str, cls3);
                LuaValue luaValueCoerce4 = CoerceJavaToLua.coerce(cls3);
                At(cls3.getName(), luaValueCoerce4);
                return luaValueCoerce4;
            } catch (ClassNotFoundException e4) {
                e4.printStackTrace();
            }
        }
        return LuaValue.f255c;
    }

    public static Object checkuserdata(LuaValue luaValue) {
        if (luaValue instanceof LuaUserdata) {
            return ((LuaUserdata) luaValue).m_instance;
        }
        LuaValue.R0("userdata expected");
        return null;
    }

    public static Object checkuserdata(LuaValue luaValue, Class cls) {
        if (luaValue instanceof LuaUserdata) {
            LuaUserdata luaUserdata = (LuaUserdata) luaValue;
            if (cls.isAssignableFrom(luaUserdata.m_instance.getClass())) {
                return luaUserdata.m_instance;
            }
        }
        LuaValue.R0(cls.getName());
        return null;
    }

    public static Object checkuserdataV(Varargs varargs, int i) {
        return checkuserdata(varargs.v(i));
    }

    public static Class classForNameInDexes(String str) {
        for (int size = dexes.size() - 1; size >= 0; size--) {
            try {
                return ((ClassLoader) dexes.get(size)).loadClass(str);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static boolean eqmtcall(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3, LuaValue luaValue4) {
        LuaValue luaValueV1 = luaValue2.V1(LuaValue.y);
        if (luaValueV1.l1()) {
            luaValueV1 = luaValue4.V1(LuaValue.y);
        }
        if (luaValueV1.l1()) {
            return false;
        }
        return luaValueV1.call(luaValue, luaValue3).w2();
    }

    public static Varargs invoke1(LuaValue luaValue, LuaValue luaValue2) {
        return luaValue.invoke(luaValue2, LuaValue.f258f);
    }

    public static boolean isuserdata(LuaValue luaValue) {
        return luaValue instanceof LuaUserdata;
    }

    public static boolean isuserdataV(Varargs varargs, int i) {
        return varargs.v(i) instanceof LuaUserdata;
    }

    public static Object optuserdata(LuaValue luaValue, Class cls, Object obj) {
        if (luaValue instanceof LuaUserdata) {
            LuaUserdata luaUserdata = (LuaUserdata) luaValue;
            if (cls.isAssignableFrom(luaUserdata.m_instance.getClass())) {
                return luaUserdata.m_instance;
            }
        }
        LuaValue.R0(cls.getName());
        return null;
    }

    public static h proto(al alVar) {
        h hVar = new h();
        hVar.f424a = alVar.q;
        hVar.f425b = alVar.r;
        hVar.f427d = alVar.t;
        hVar.f430g = alVar.w;
        hVar.h = alVar.x;
        hVar.i = alVar.y;
        hVar.j = alVar.z;
        hVar.k = alVar.A;
        hVar.l = alVar.B;
        hVar.m = alVar.C;
        l[] lVarArr = alVar.u;
        if (lVarArr != null) {
            int length = lVarArr.length;
            f.b[] bVarArr = new f.b[length];
            for (int i = 0; i < length; i++) {
                l lVar = lVarArr[i];
                bVarArr[i] = new f.b(lVar.f434a, lVar.f435b, lVar.f436c);
            }
            hVar.f428e = bVarArr;
        }
        ao[] aoVarArr = alVar.v;
        if (aoVarArr != null) {
            int length2 = aoVarArr.length;
            f.d[] dVarArr = new f.d[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                ao aoVar = aoVarArr[i2];
                dVarArr[i2] = new f.d(aoVar.f392a, aoVar.f393b, aoVar.f394c);
            }
            hVar.f429f = dVarArr;
        }
        al[] alVarArr = alVar.s;
        if (alVarArr != null) {
            int length3 = alVarArr.length;
            h[] hVarArr = new h[length3];
            for (int i3 = 0; i3 < length3; i3++) {
                hVarArr[i3] = proto(alVarArr[i3]);
            }
            hVar.f426c = hVarArr;
        }
        return hVar;
    }

    public static boolean raweq(LuaValue luaValue, LuaUserdata luaUserdata) {
        if (!(luaValue instanceof LuaUserdata)) {
            return false;
        }
        if (luaValue == luaUserdata) {
            return true;
        }
        LuaUserdata luaUserdata2 = (LuaUserdata) luaValue;
        return luaUserdata2.m_metatable == luaUserdata.m_metatable && luaUserdata2.m_instance.equals(luaUserdata.m_instance);
    }

    public static void registerDex(ClassLoader classLoader) {
        if (classLoader == null || dexes.contains(classLoader)) {
            return;
        }
        dexes.add(classLoader);
    }

    public static Object touserdata(LuaValue luaValue) {
        if (luaValue instanceof LuaUserdata) {
            return ((LuaUserdata) luaValue).m_instance;
        }
        return null;
    }

    public static LuaUserdata userdataOf(Object obj) {
        return new LuaUserdata(obj);
    }

    public static String zq(int i) {
        try {
            return Tools.l1(android.ext.r.o).getString(i);
        } catch (Throwable th) {
            return "(Invalid resource id " + i + ")";
        }
    }

    public static v f(LuaValue luaValue, LuaValue luaValue2) {
        if (luaValue.i1()) {
            return new x(luaValue.A0(), luaValue2);
        }
        if (luaValue2 instanceof LuaBoolean) {
            return new s(luaValue, luaValue2.w2());
        }
        if (luaValue2 instanceof LuaLong) {
            long jC0 = luaValue2.C0();
            int i = (int) jC0;
            return ((long) i) == jC0 ? new y(luaValue, i) : new ab(luaValue, jC0);
        }
        if (luaValue2 instanceof LuaDouble) {
            double dX2 = luaValue2.x2();
            float f2 = (float) dX2;
            return ((double) f2) == dX2 ? new w(luaValue, f2) : new u(luaValue, dX2);
        }
        return new ac(luaValue, luaValue2);
    }
}
