package luaj.lib.jse;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.d;
import luaj.lib.VarArgFunction;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class JavaConstructor extends JavaMember {
    static final Map constructors = Collections.synchronizedMap(new HashMap());
    final Constructor constructor;

    static class Overload extends VarArgFunction {
        final JavaConstructor[] constructors;

        public Overload(JavaConstructor[] javaConstructorArr) {
            this.constructors = javaConstructorArr;
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            JavaConstructor javaConstructor = null;
            int i = CoerceLuaToJava.SCORE_UNCOERCIBLE;
            int i2 = 0;
            while (true) {
                JavaConstructor[] javaConstructorArr = this.constructors;
                if (i2 >= javaConstructorArr.length) {
                    break;
                }
                int iScore = javaConstructorArr[i2].score(varargs);
                if (iScore < i) {
                    i = iScore;
                    javaConstructor = this.constructors[i2];
                    if (i == 0) {
                        break;
                    }
                }
                i2++;
            }
            if (javaConstructor == null) {
                LuaValue.R0("no coercible public method");
            }
            return javaConstructor.invoke(varargs);
        }
    }

    private JavaConstructor(Constructor constructor) {
        super(constructor.getParameterTypes(), constructor.getModifiers());
        this.constructor = constructor;
    }

    static JavaConstructor forConstructor(Constructor constructor) {
        Map map = constructors;
        JavaConstructor javaConstructor = (JavaConstructor) map.get(constructor);
        if (javaConstructor != null) {
            return javaConstructor;
        }
        JavaConstructor javaConstructor2 = new JavaConstructor(constructor);
        map.put(constructor, javaConstructor2);
        return javaConstructor2;
    }

    public static LuaValue forConstructors(JavaConstructor[] javaConstructorArr) {
        return new Overload(javaConstructorArr);
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call() {
        return invoke(LuaValue.f258f).w();
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue) {
        return invoke(luaValue).w();
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        return invoke(LuaValue.N2(luaValue, luaValue2)).w();
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
        return invoke(LuaValue.M2(luaValue, luaValue2, luaValue3)).w();
    }

    @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public Varargs invoke(Varargs varargs) {
        try {
            return new JavaInstance(this.constructor.newInstance(convertArgs(varargs)));
        } catch (InvocationTargetException e2) {
            throw new d(e2.getTargetException());
        } catch (Exception e3) {
            return LuaValue.R0("coercion error " + e3);
        }
    }
}
