package luaj.lib.jse;

import java.util.HashMap;
import java.util.Map;
import luaj.LuaDouble;
import luaj.LuaLong;
import luaj.LuaString;
import luaj.LuaValue;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class CoerceJavaToLua {
    static final Map COERCIONS;
    static final Coercion arrayCoercion;
    static final Coercion instanceCoercion;
    static final Coercion luaCoercion;

    private static final class ArrayCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return new JavaArray(obj);
        }
    }

    private static final class BoolCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return ((Boolean) obj).booleanValue() ? LuaValue.f256d : LuaValue.f257e;
        }
    }

    private static final class CharCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaLong.I2(((Character) obj).charValue());
        }
    }

    private static final class ClassCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return JavaClass.forClass((Class) obj);
        }
    }

    interface Coercion {
        LuaValue coerce(Object obj);
    }

    private static final class DoubleCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaDouble.J2(((Number) obj).doubleValue());
        }
    }

    private static final class InstanceCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return new JavaInstance(obj);
        }
    }

    private static final class IntCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaLong.I2(((Number) obj).intValue());
        }
    }

    private static final class LuaCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return (LuaValue) obj;
        }
    }

    private static final class StringCoercion implements Coercion {
        @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
        public LuaValue coerce(Object obj) {
            return LuaString.K2(obj.toString());
        }
    }

    static {
        HashMap map = new HashMap();
        COERCIONS = map;
        BoolCoercion boolCoercion = new BoolCoercion();
        IntCoercion intCoercion = new IntCoercion();
        CharCoercion charCoercion = new CharCoercion();
        DoubleCoercion doubleCoercion = new DoubleCoercion();
        StringCoercion stringCoercion = new StringCoercion();
        ClassCoercion classCoercion = new ClassCoercion();
        map.put(Boolean.class, boolCoercion);
        map.put(Byte.class, intCoercion);
        map.put(Character.class, charCoercion);
        map.put(Short.class, intCoercion);
        map.put(Integer.class, intCoercion);
        map.put(Long.class, doubleCoercion);
        map.put(Float.class, doubleCoercion);
        map.put(Double.class, doubleCoercion);
        map.put(String.class, stringCoercion);
        map.put(Class.class, classCoercion);
        instanceCoercion = new InstanceCoercion();
        arrayCoercion = new ArrayCoercion();
        luaCoercion = new LuaCoercion();
    }

    public static LuaValue coerce(Object obj) {
        if (obj == null) {
            return LuaValue.f255c;
        }
        Class<?> cls = obj.getClass();
        Map map = COERCIONS;
        Coercion coercion = (Coercion) map.get(cls);
        if (coercion == null) {
            coercion = cls.isArray() ? arrayCoercion : obj instanceof LuaValue ? luaCoercion : instanceCoercion;
            map.put(cls, coercion);
        }
        return coercion.coerce(obj);
    }
}
