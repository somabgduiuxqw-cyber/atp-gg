package luaj.lib.jse;

import android.content.Context;
import dalvik.system.DexClassLoader;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import luaj.Hlp;
import luaj.LuaTable;
import luaj.LuaUserdata;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.d;
import luaj.lib.VarArgFunction;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class LuajavaLib extends VarArgFunction {
    static final int ASTABLE = 7;
    static final int BINDCLASS = 1;
    static final int CASTOF = 12;
    static final int CREATEPROXY = 4;
    static final int GETMETHODS = 10;
    static final int INIT = 0;
    static final int INSTANCEOF = 11;
    static final int LOADDEX = 6;
    static final int LOADLIB = 5;
    static final int METHODS = 9;
    static final int METHOD_MODIFIERS_VARARGS = 128;
    static final String[] NAMES = {"bindClass", "newInstance", "new", "createProxy", "loadLib", "loadDex", "astable", "toArray", "methods", "getMethods", "instanceOf", "castOf"};
    static final int NEW = 3;
    static final int NEWINSTANCE = 2;
    static final int TOARRAY = 8;
    private int aj;

    private static final class ProxyInvocationHandler implements InvocationHandler {
        private final LuaValue lobj;

        public ProxyInvocationHandler(LuaValue luaValue) {
            this.lobj = luaValue;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            LuaValue luaValueU1 = this.lobj.g1() ? this.lobj : this.lobj.U1(method.getName());
            if (luaValueU1 == null || luaValueU1.l1()) {
                return String.valueOf(obj.getClass());
            }
            boolean z = (method.getModifiers() & LuajavaLib.METHOD_MODIFIERS_VARARGS) != 0;
            int length = objArr != null ? objArr.length : 0;
            LuaValue[] luaValueArr = {LuaValue.f258f};
            if (!z) {
                luaValueArr = new LuaValue[length];
                for (int i = 0; i < length; i++) {
                    luaValueArr[i] = CoerceJavaToLua.coerce(objArr[i]);
                }
            } else if (objArr != null) {
                int i2 = length - 1;
                Object obj2 = objArr[i2];
                int length2 = Array.getLength(obj2);
                luaValueArr = new LuaValue[i2 + length2];
                for (int i3 = 0; i3 < i2; i3++) {
                    luaValueArr[i3] = CoerceJavaToLua.coerce(objArr[i3]);
                }
                for (int i4 = 0; i4 < length2; i4++) {
                    luaValueArr[i4 + i2] = CoerceJavaToLua.coerce(Array.get(obj2, i4));
                }
            }
            try {
                return CoerceLuaToJava.coerce(luaValueU1.invoke(luaValueArr).w(), method.getReturnType());
            } catch (Exception e2) {
                return CoerceLuaToJava.coerce(LuaValue.f255c, method.getReturnType());
            }
        }
    }

    public LuajavaLib() {
    }

    public LuajavaLib(int i) {
        this.aj = i;
    }

    public static Class VgetClass(Varargs varargs, int i) {
        try {
            Class<?> cls = Class.forName("java.lang.Class");
            if (Hlp.isuserdataV(varargs, i)) {
                return Hlp.checkuserdataV(varargs, i).getClass();
            }
            if (!varargs.f0(i)) {
                return cls;
            }
            try {
                return Class.forName(varargs.E(i));
            } catch (Exception e2) {
                return cls;
            }
        } catch (ClassNotFoundException e3) {
            throw new NoClassDefFoundError(e3.getMessage());
        }
    }

    public static LuaValue asTable(Object obj) {
        LuaTable luaTable = new LuaTable();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i <= length - 1; i++) {
                luaTable.e2(i + 1, asTable(Array.get(obj, i)));
            }
        } else if (obj instanceof Collection) {
            int i2 = 1;
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                luaTable.e2(i2, asTable(it.next()));
                i2++;
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                luaTable.j2(CoerceJavaToLua.coerce(entry.getKey()), asTable(entry.getValue()));
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    luaTable.i2(next, asTable(jSONObject.get(next)));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            if (!(obj instanceof JSONArray)) {
                return CoerceJavaToLua.coerce(obj);
            }
            JSONArray jSONArray = (JSONArray) obj;
            int length2 = jSONArray.length();
            for (int i3 = 0; i3 < length2; i3++) {
                try {
                    luaTable.e2(i3, asTable(jSONArray.get(i3)));
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return luaTable;
    }

    public static LuaValue asTable(boolean z, Object obj) {
        if (z) {
            return asTable(obj);
        }
        LuaTable luaTable = new LuaTable();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i <= length - 1; i++) {
                luaTable.e2(i + 1, CoerceJavaToLua.coerce(Array.get(obj, i)));
            }
        } else if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                luaTable.e2(1 + 1, CoerceJavaToLua.coerce(it.next()));
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                luaTable.j2(CoerceJavaToLua.coerce(entry.getKey()), CoerceJavaToLua.coerce(entry.getValue()));
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    luaTable.i2(next, CoerceJavaToLua.coerce(jSONObject.get(next)));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            if (!(obj instanceof JSONArray)) {
                return CoerceJavaToLua.coerce(obj);
            }
            JSONArray jSONArray = (JSONArray) obj;
            int length2 = jSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                try {
                    luaTable.e2(i2, CoerceJavaToLua.coerce(jSONArray.get(i2)));
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return luaTable;
    }

    public static JavaClass bindClassForName(String str) throws ClassNotFoundException {
        return JavaClass.forClass(Class.forName(str));
    }

    public static Varargs castOf(Varargs varargs) {
        try {
            return CoerceJavaToLua.coerce(VgetClass(varargs, 1).cast(VgetClass(varargs, 2)));
        } catch (Exception e2) {
            return LuaValue.f255c;
        }
    }

    public static LuaUserdata createProxy(Class cls, LuaValue luaValue) {
        return Hlp.userdataOf(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ProxyInvocationHandler(luaValue)));
    }

    public static Varargs instanceOf(Varargs varargs) {
        Class<?> clsVgetClass = VgetClass(varargs, 1);
        Class<?> clsVgetClass2 = VgetClass(varargs, 2);
        boolean zIsAssignableFrom = clsVgetClass.isAssignableFrom(clsVgetClass2);
        if (zIsAssignableFrom) {
            return LuaValue.N2(LuaValue.H2(zIsAssignableFrom), LuaValue.K2(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(clsVgetClass.toString()).append("是").toString()).append(clsVgetClass2.toString()).toString()).append("的父类").toString()));
        }
        boolean zIsAssignableFrom2 = clsVgetClass2.isAssignableFrom(clsVgetClass);
        return zIsAssignableFrom2 ? LuaValue.N2(LuaValue.H2(zIsAssignableFrom2), LuaValue.K2(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(clsVgetClass2.toString()).append("是").toString()).append(clsVgetClass.toString()).toString()).append("的父类").toString())) : LuaValue.N2(LuaValue.H2(zIsAssignableFrom2), LuaValue.K2(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(clsVgetClass2.toString()).append("与").toString()).append(clsVgetClass.toString()).toString()).append("没有继承与被继承关系").toString()));
    }

    public static LuaValue toArray(LuaTable luaTable, String str) {
        int i = 0;
        int iS1 = luaTable.s1();
        if (str.equals("int")) {
            int[] iArr = new int[iS1];
            while (i < iS1) {
                iArr[i] = luaTable.c3(i + 1).A0();
                i++;
            }
            return CoerceJavaToLua.coerce(iArr);
        }
        if (str.equals("boolean")) {
            boolean[] zArr = new boolean[iS1];
            while (i < iS1) {
                zArr[i] = luaTable.c3(i + 1).v0();
                i++;
            }
            return CoerceJavaToLua.coerce(zArr);
        }
        if (str.equals("long")) {
            long[] jArr = new long[iS1];
            while (i < iS1) {
                jArr[i] = luaTable.c3(i + 1).C0();
                i++;
            }
            return CoerceJavaToLua.coerce(jArr);
        }
        if (str.equals("double")) {
            double[] dArr = new double[iS1];
            while (i < iS1) {
                dArr[i] = luaTable.c3(i + 1).x0();
                i++;
            }
            return CoerceJavaToLua.coerce(dArr);
        }
        if (str.equals("float")) {
            float[] fArr = new float[iS1];
            while (i < iS1) {
                fArr[i] = (float) luaTable.c3(i + 1).x0();
                i++;
            }
            return CoerceJavaToLua.coerce(fArr);
        }
        if (str.equals("char")) {
            char[] cArr = new char[iS1];
            while (i < iS1) {
                cArr[i] = (char) luaTable.c3(i + 1).A0();
                i++;
            }
            return CoerceJavaToLua.coerce(cArr);
        }
        if (str.equals("byte")) {
            byte[] bArr = new byte[iS1];
            while (i < iS1) {
                bArr[i] = (byte) luaTable.c3(i + 1).A0();
                i++;
            }
            return CoerceJavaToLua.coerce(bArr);
        }
        if (str.equals("string")) {
            String[] strArr = new String[iS1];
            while (i < iS1) {
                strArr[i] = luaTable.c3(i + 1).B0();
                i++;
            }
            return CoerceJavaToLua.coerce(strArr);
        }
        if (str.equals("short")) {
            short[] sArr = new short[iS1];
            while (i < iS1) {
                sArr[i] = (short) luaTable.c3(i + 1).A0();
                i++;
            }
            return CoerceJavaToLua.coerce(sArr);
        }
        if (str.equals("object")) {
            Object[] objArr = new Object[iS1];
            while (i < iS1) {
                objArr[i] = CoerceLuaToJava.coerce(luaTable.c3(i + 1), Object.class);
                i++;
            }
            return CoerceJavaToLua.coerce(objArr);
        }
        LuaValue[] luaValueArr = new LuaValue[iS1];
        while (i < iS1) {
            luaValueArr[i] = luaTable.c3(i + 1);
            i++;
        }
        return CoerceJavaToLua.coerce(luaValueArr);
    }

    protected void a(LuaValue luaValue, Class cls, String[] strArr, int i) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            luaValue.i2(strArr[i2], new LuajavaLib(i + i2));
        }
    }

    protected Class<?> classForName(String str) throws ClassNotFoundException {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            Class<?> clsClassForNameInDexes = Hlp.classForNameInDexes(str);
            if (clsClassForNameInDexes != null) {
                return clsClassForNameInDexes;
            }
            throw e2;
        }
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public Varargs invoke(Varargs varargs) {
        try {
            try {
                int i = this.aj;
                switch (i) {
                    case 0:
                        LuaValue luaValueV = varargs.v(2);
                        LuaTable luaTable = new LuaTable();
                        a(luaTable, getClass(), NAMES, 1);
                        luaValueV.i2("luajava", luaTable);
                        luaValueV.U1("package").U1("loaded").i2("luajava", luaTable);
                        luaValueV.i2("byte", JavaClass.forClass(Byte.TYPE));
                        luaValueV.i2("char", JavaClass.forClass(Character.TYPE));
                        luaValueV.i2("short", JavaClass.forClass(Short.TYPE));
                        luaValueV.i2("int", JavaClass.forClass(Integer.TYPE));
                        luaValueV.i2("long", JavaClass.forClass(Long.TYPE));
                        luaValueV.i2("float", JavaClass.forClass(Float.TYPE));
                        luaValueV.i2("double", JavaClass.forClass(Double.TYPE));
                        return luaTable;
                    case 1:
                        return JavaClass.forClass(classForName(varargs.E(1)));
                    case 2:
                    case 3:
                        LuaValue luaValueV2 = varargs.v(1);
                        return JavaClass.forClass(this.aj == 2 ? classForName(luaValueV2.g0()) : (Class) Hlp.checkuserdata(luaValueV2, Class.class)).getConstructor().invoke(varargs.e0(2));
                    case 4:
                        int iU = varargs.U() - 1;
                        if (iU <= 0) {
                            throw new d("no interfaces");
                        }
                        LuaTable luaTableI = varargs.I(iU + 1);
                        Class[] clsArr = new Class[iU];
                        for (int i2 = 0; i2 < iU; i2++) {
                            clsArr[i2] = classForName(varargs.E(i2 + 1));
                        }
                        return Hlp.userdataOf(Proxy.newProxyInstance(clsArr[0].getClassLoader(), clsArr, new ProxyInvocationHandler(luaTableI)));
                    case LOADLIB /* 5 */:
                        String strE = varargs.E(1);
                        String strE2 = varargs.E(2);
                        Class<?> clsClassForName = classForName(strE);
                        Object objInvoke = clsClassForName.getMethod(strE2, new Class[0]).invoke(clsClassForName, new Object[0]);
                        return objInvoke instanceof LuaValue ? (LuaValue) objInvoke : LuaValue.f255c;
                    case LOADDEX /* 6 */:
                        try {
                            return CoerceJavaToLua.coerce(new DexClassLoader(varargs.E(1), varargs.E(2), (String) null, ((Context) Hlp.checkuserdataV(varargs, 3)).getClassLoader()));
                        } catch (Exception e2) {
                            return LuaValue.f255c;
                        }
                    case ASTABLE /* 7 */:
                        return asTable(Hlp.checkuserdataV(varargs, 1));
                    case TOARRAY /* 8 */:
                        return toArray(varargs.I(1), varargs.E(2));
                    case METHODS /* 9 */:
                    case GETMETHODS /* 10 */:
                        LuaTable luaTable2 = new LuaTable();
                        Method[] methods = Class.forName(varargs.E(1)).getMethods();
                        while (i < methods.length) {
                            luaTable2.Y1(i + 1, LuaValue.K2(methods[i].toString()));
                            i++;
                        }
                        return luaTable2;
                    case INSTANCEOF /* 11 */:
                        return instanceOf(varargs);
                    case CASTOF /* 12 */:
                        return castOf(varargs);
                    default:
                        throw new d("not yet supported: " + this);
                }
            } catch (Exception e3) {
                throw new d(e3);
            }
        } catch (InvocationTargetException e4) {
            throw new d(e4.getTargetException());
        } catch (d e5) {
            throw e5;
        }
    }
}
