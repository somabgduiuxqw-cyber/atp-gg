package luaj.lib.jse;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import luaj.Hlp;
import luaj.LuaFunction;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.d;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class JavaMethod extends JavaMember {
    static final Map methods = Collections.synchronizedMap(new HashMap());
    final Method method;
    private final Class<?> returnType;
    public LuaValue uservalue;

    static class Overload extends LuaFunction {
        final JavaMethod[] methods;
        public LuaValue uservalue;

        Overload(JavaMethod[] javaMethodArr) {
            this.methods = javaMethodArr;
        }

        private LuaValue invokeBestMethod(Object obj, Varargs varargs) {
            JavaMethod javaMethod = null;
            int i = CoerceLuaToJava.SCORE_UNCOERCIBLE;
            int i2 = 0;
            while (true) {
                JavaMethod[] javaMethodArr = this.methods;
                if (i2 >= javaMethodArr.length) {
                    break;
                }
                int iScore = javaMethodArr[i2].score(varargs);
                if (iScore < i) {
                    i = iScore;
                    javaMethod = this.methods[i2];
                    if (i == 0) {
                        break;
                    }
                }
                i2++;
            }
            if (javaMethod == null) {
                LuaValue.R0("no coercible public method");
            }
            javaMethod.setuservalue(this.uservalue);
            return javaMethod.invokeMethod(obj, varargs);
        }

        public Varargs a(LuaValue[] luaValueArr) {
            return invoke(LuaValue.O2(luaValueArr));
        }

        @Override // luaj.LuaValue
        public LuaValue call() {
            return invokeBestMethod(Hlp.touserdata(this.uservalue), LuaValue.f258f);
        }

        @Override // luaj.LuaValue
        public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = this.uservalue;
            return luaValue != luaValue2 ? invokeBestMethod(Hlp.touserdata(luaValue2), luaValue) : invokeBestMethod(Hlp.touserdata(luaValue2), LuaValue.f258f);
        }

        @Override // luaj.LuaValue
        public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            LuaValue luaValue3 = this.uservalue;
            return invokeBestMethod(Hlp.touserdata(luaValue3), luaValue != luaValue3 ? LuaValue.N2(luaValue, luaValue2) : luaValue2);
        }

        @Override // luaj.LuaValue
        public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
            LuaValue luaValue4 = this.uservalue;
            return invokeBestMethod(Hlp.touserdata(luaValue4), luaValue != luaValue4 ? LuaValue.M2(luaValue, luaValue2, luaValue3) : LuaValue.N2(luaValue2, luaValue3));
        }

        @Override // luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = this.uservalue;
            if (varargs.U() > 0 && varargs.v(1) == luaValue) {
                varargs = varargs.e0(2);
            }
            return invokeBestMethod(Hlp.touserdata(luaValue), varargs);
        }

        @Override // luaj.LuaValue
        public void setuservalue(LuaValue luaValue) {
            this.uservalue = luaValue;
        }
    }

    private JavaMethod(Method method) {
        super(method.getParameterTypes(), method.getModifiers());
        this.method = method;
        this.returnType = method.getReturnType();
        try {
            if (method.isAccessible()) {
                return;
            }
            method.setAccessible(true);
        } catch (SecurityException e2) {
        }
    }

    static JavaMethod forMethod(Method method) {
        Map map = methods;
        JavaMethod javaMethod = (JavaMethod) map.get(method);
        if (javaMethod != null) {
            return javaMethod;
        }
        JavaMethod javaMethod2 = new JavaMethod(method);
        map.put(method, javaMethod2);
        return javaMethod2;
    }

    static LuaFunction forMethods(JavaMethod[] javaMethodArr) {
        return new Overload(javaMethodArr);
    }

    public Varargs a(LuaValue[] luaValueArr) {
        return invoke(LuaValue.O2(luaValueArr));
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call() {
        return invokeMethod(Hlp.touserdata(this.uservalue), LuaValue.f258f);
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue) {
        LuaValue luaValue2 = this.uservalue;
        return luaValue != luaValue2 ? invokeMethod(Hlp.touserdata(luaValue2), luaValue) : invokeMethod(Hlp.touserdata(luaValue2), LuaValue.f258f);
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        LuaValue luaValue3 = this.uservalue;
        return invokeMethod(Hlp.touserdata(luaValue3), luaValue != luaValue3 ? LuaValue.N2(luaValue, luaValue2) : luaValue2);
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
        LuaValue luaValue4 = this.uservalue;
        return invokeMethod(Hlp.touserdata(luaValue4), luaValue != luaValue4 ? LuaValue.M2(luaValue, luaValue2, luaValue3) : LuaValue.N2(luaValue2, luaValue3));
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public Varargs invoke(Varargs varargs) {
        LuaValue luaValue = this.uservalue;
        if (varargs.U() > 0 && varargs.v(1) == luaValue) {
            varargs = varargs.e0(2);
        }
        return invokeMethod(Hlp.touserdata(luaValue), varargs);
    }

    LuaValue invokeMethod(Object obj, Varargs varargs) {
        Object[] objArrConvertArgs = convertArgs(varargs);
        try {
            if (this.returnType != Void.TYPE) {
                return CoerceJavaToLua.coerce(this.method.invoke(obj, objArrConvertArgs));
            }
            this.method.invoke(obj, objArrConvertArgs);
            return this.uservalue;
        } catch (InvocationTargetException e2) {
            throw new d(e2.getTargetException());
        } catch (Exception e3) {
            e3.printStackTrace();
            return LuaValue.R0("coercion error " + e3);
        }
    }

    @Override // luaj.LuaValue
    public void setuservalue(LuaValue luaValue) {
        this.uservalue = luaValue;
    }
}
