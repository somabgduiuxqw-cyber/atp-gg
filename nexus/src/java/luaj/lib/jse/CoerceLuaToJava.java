package luaj.lib.jse;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import luaj.Hlp;
import luaj.LuaFunction;
import luaj.LuaString;
import luaj.LuaTable;
import luaj.LuaValue;
import luaj.Varargs;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class CoerceLuaToJava {
    static final Map COERCIONS;
    static int SCORE_NULL_VALUE = 16;
    static int SCORE_WRONG_TYPE = 256;
    static int SCORE_UNCOERCIBLE = 65536;

    static final class ArrayCoercion implements Coercion {
        final Coercion componentCoercion;
        final Class componentType;

        public ArrayCoercion(Class cls) {
            this.componentType = cls;
            this.componentCoercion = CoerceLuaToJava.getCoercion(cls);
        }

        private int check(LuaValue luaValue) {
            int i = 0;
            int iS1 = luaValue.s1();
            int i2 = iS1 > 10 ? iS1 / 10 : 1;
            for (int i3 = 0; i3 < iS1; i3 += i2) {
                int iScore = this.componentCoercion.score(luaValue.v(i3));
                if (iScore > i) {
                    i = iScore;
                }
                if (iScore == CoerceLuaToJava.SCORE_WRONG_TYPE) {
                    break;
                }
            }
            return i;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return null;
                case 5:
                    int iS1 = luaValue.s1();
                    Object objNewInstance = Array.newInstance((Class<?>) this.componentType, iS1);
                    for (int i = 0; i < iS1; i++) {
                        Array.set(objNewInstance, i, this.componentCoercion.coerce(luaValue.v(i + 1)));
                    }
                    return objNewInstance;
                case 7:
                    return Hlp.touserdata(luaValue);
                default:
                    return null;
            }
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                    if (luaValue.s1() == 0) {
                        return 0;
                    }
                    return check(luaValue);
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, Hlp.touserdata(luaValue).getClass().getComponentType());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "ArrayCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class BoolCoercion implements Coercion {
        BoolCoercion() {
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            return luaValue.w2() ? Boolean.TRUE : Boolean.FALSE;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case 1:
                    return 0;
                default:
                    return 32;
            }
        }

        public String toString() {
            return "BoolCoercion()";
        }
    }

    interface Coercion {
        Object coerce(LuaValue luaValue);

        int score(LuaValue luaValue);
    }

    static final class InterFaceCoercion implements Coercion {
        final Coercion componentCoercion;
        final Class componentType;

        public InterFaceCoercion(Class cls) {
            this.componentType = cls;
            this.componentCoercion = new ObjectCoercion(cls);
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return null;
                case 5:
                    return LuajavaLib.createProxy(this.componentType, luaValue);
                case 7:
                    return Hlp.touserdata(luaValue);
                default:
                    return null;
            }
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                case 6:
                    return 0;
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, Hlp.touserdata(luaValue).getClass());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "InterFaceCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class ListCoercion implements Coercion {
        final Coercion componentCoercion = new ObjectCoercion(Object.class);
        final Class componentType;

        public ListCoercion(Class cls) {
            this.componentType = cls;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return null;
                case 5:
                    try {
                        List arrayList = this.componentType.equals(Map.class) ? new ArrayList() : (List) this.componentType.newInstance();
                        int iS1 = luaValue.s1();
                        for (int i = 0; i < iS1; i++) {
                            arrayList.add(this.componentCoercion.coerce(luaValue.v(i + 1)));
                        }
                        return arrayList;
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                    } catch (InstantiationException e3) {
                        e3.printStackTrace();
                    }
                    break;
                case 7:
                    break;
                default:
                    return null;
            }
            return Hlp.touserdata(luaValue);
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                    return 0;
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, Hlp.touserdata(luaValue).getClass());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "ListCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class MapCoercion implements Coercion {
        final Coercion componentCoercion = new ObjectCoercion(Object.class);
        final Class componentType;

        public MapCoercion(Class cls) {
            this.componentType = cls;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return null;
                case 5:
                    try {
                        Map map = this.componentType.equals(Map.class) ? new HashMap() : (Map) this.componentType.newInstance();
                        Varargs varargsInvoke1 = Hlp.invoke1(luaValue, LuaValue.f255c);
                        while (varargsInvoke1 != LuaValue.f255c) {
                            LuaValue luaValueW = varargsInvoke1.w();
                            map.put(this.componentCoercion.coerce(luaValueW), this.componentCoercion.coerce(varargsInvoke1.v(2)));
                            varargsInvoke1 = Hlp.invoke1(luaValue, luaValueW);
                            break;
                        }
                        return map;
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                    } catch (InstantiationException e3) {
                        e3.printStackTrace();
                    }
                    break;
                case 7:
                    break;
                default:
                    return null;
            }
            return Hlp.touserdata(luaValue);
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 5:
                    return 0;
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.componentType, Hlp.touserdata(luaValue).getClass());
                default:
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "MapCoercion(" + this.componentType.getName() + ")";
        }
    }

    static final class NumericCoercion implements Coercion {
        static final int TARGET_TYPE_BYTE = 0;
        static final int TARGET_TYPE_CHAR = 1;
        static final int TARGET_TYPE_DOUBLE = 6;
        static final int TARGET_TYPE_FLOAT = 5;
        static final int TARGET_TYPE_INT = 3;
        static final int TARGET_TYPE_LONG = 4;
        static final int TARGET_TYPE_SHORT = 2;
        static final String[] TYPE_NAMES = {"byte", "char", "short", "int", "long", "float", "double"};
        final int targetType;

        NumericCoercion(int i) {
            this.targetType = i;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (this.targetType) {
                case 0:
                    return new Byte((byte) luaValue.y2());
                case 1:
                    return new Character((char) luaValue.y2());
                case 2:
                    return new Short((short) luaValue.y2());
                case 3:
                    return new Integer(luaValue.y2());
                case 4:
                    return new Long(luaValue.C0());
                case TARGET_TYPE_FLOAT /* 5 */:
                    return new Float((float) luaValue.x2());
                case TARGET_TYPE_DOUBLE /* 6 */:
                    return new Double(luaValue.x2());
                default:
                    return null;
            }
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            int i = 0;
            if (luaValue.C2() == 4) {
                luaValue = luaValue.B2();
                if (luaValue.l1()) {
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
                }
                i = 4;
            }
            if (!luaValue.j1()) {
                if (!luaValue.m1()) {
                    return CoerceLuaToJava.SCORE_UNCOERCIBLE;
                }
                switch (this.targetType) {
                    case 0:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case 1:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case 2:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case 3:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                    case 4:
                        double dX2 = luaValue.x2();
                        return (dX2 != ((double) ((long) dX2)) ? CoerceLuaToJava.SCORE_WRONG_TYPE : 0) + i;
                    case TARGET_TYPE_FLOAT /* 5 */:
                        double dX22 = luaValue.x2();
                        return (dX22 != ((double) ((float) dX22)) ? CoerceLuaToJava.SCORE_WRONG_TYPE : 0) + i;
                    case TARGET_TYPE_DOUBLE /* 6 */:
                        double dX23 = luaValue.x2();
                        if (dX23 != ((long) dX23) && dX23 != ((float) dX23)) {
                            i = 0;
                        }
                        return i + i;
                    default:
                        return CoerceLuaToJava.SCORE_WRONG_TYPE;
                }
            }
            switch (this.targetType) {
                case 0:
                    int iY2 = luaValue.y2();
                    return (iY2 != ((byte) iY2) ? CoerceLuaToJava.SCORE_WRONG_TYPE : 0) + i;
                case 1:
                    int iY22 = luaValue.y2();
                    return (iY22 != ((byte) iY22) ? iY22 == ((char) iY22) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE : 1) + i;
                case 2:
                    int iY23 = luaValue.y2();
                    return (iY23 != ((byte) iY23) ? iY23 == ((short) iY23) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE : 1) + i;
                case 3:
                    long jC0 = luaValue.C0();
                    if (jC0 == ((byte) jC0)) {
                        i = 2;
                    } else if (jC0 != ((char) jC0) && jC0 != ((short) jC0)) {
                        i = jC0 == ((long) ((int) jC0)) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE;
                    }
                    return i + i;
                case 4:
                    long jC02 = luaValue.C0();
                    if (jC02 == ((byte) jC02)) {
                        i = 3;
                    } else if (jC02 == ((char) jC02) || jC02 == ((short) jC02)) {
                        i = 2;
                    } else if (jC02 != ((int) jC02)) {
                        i = 0;
                    }
                    return i + i;
                case TARGET_TYPE_FLOAT /* 5 */:
                    return i + 1;
                case TARGET_TYPE_DOUBLE /* 6 */:
                    return i + 2;
                default:
                    return CoerceLuaToJava.SCORE_WRONG_TYPE;
            }
        }

        public String toString() {
            return "NumericCoercion(" + TYPE_NAMES[this.targetType] + ")";
        }
    }

    static final class ObjectCoercion implements Coercion {
        final Class targetType;

        ObjectCoercion(Class cls) {
            this.targetType = cls;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return null;
                case 1:
                    return luaValue.w2() ? Boolean.TRUE : Boolean.FALSE;
                case ModuleInfo.STATE_FINISHED /* 2 */:
                default:
                    return luaValue;
                case ModuleInfo.STATE_STOPPED /* 3 */:
                    return luaValue.j1() ? new Integer(luaValue.y2()) : new Double(luaValue.x2());
                case ModuleInfo.STATE_ERROR /* 4 */:
                    return luaValue.g0();
                case 5:
                case 6:
                    return this.targetType.isInterface() ? LuajavaLib.createProxy(this.targetType, luaValue).touserdata() : luaValue;
                case 7:
                    return Hlp.optuserdata(luaValue, this.targetType, null);
            }
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case 1:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, Boolean.class);
                case ModuleInfo.STATE_FINISHED /* 2 */:
                default:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, luaValue.getClass());
                case ModuleInfo.STATE_STOPPED /* 3 */:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, luaValue.j1() ? Integer.class : Double.class);
                case ModuleInfo.STATE_ERROR /* 4 */:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, String.class);
                case 5:
                    if (this.targetType.isInterface()) {
                        return 10;
                    }
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, LuaTable.class);
                case 6:
                    if (this.targetType.isInterface()) {
                        return 10;
                    }
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, LuaFunction.class);
                case 7:
                    return CoerceLuaToJava.inheritanceLevels(this.targetType, Hlp.touserdata(luaValue).getClass());
            }
        }

        public String toString() {
            return "ObjectCoercion(" + this.targetType.getName() + ")";
        }
    }

    static final class StringCoercion implements Coercion {
        public static final int TARGET_TYPE_BYTES = 1;
        public static final int TARGET_TYPE_STRING = 0;
        final int targetType;

        public StringCoercion(int i) {
            this.targetType = i;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public Object coerce(LuaValue luaValue) {
            if (luaValue.l1()) {
                return null;
            }
            if (this.targetType == 0) {
                return luaValue.g0();
            }
            LuaString luaStringG0 = luaValue.G0();
            byte[] bArr = new byte[luaStringG0.R];
            luaStringG0.U2(0, bArr, 0, bArr.length);
            return bArr;
        }

        @Override // luaj.lib.jse.CoerceLuaToJava.Coercion
        public int score(LuaValue luaValue) {
            switch (luaValue.C2()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    return CoerceLuaToJava.SCORE_NULL_VALUE;
                case ModuleInfo.STATE_ERROR /* 4 */:
                    if (luaValue.G0().f3()) {
                        return this.targetType == 0 ? 0 : 1;
                    }
                    if (this.targetType == 1) {
                        return 0;
                    }
                    return CoerceLuaToJava.SCORE_WRONG_TYPE;
                default:
                    return this.targetType == 0 ? CoerceLuaToJava.SCORE_WRONG_TYPE : CoerceLuaToJava.SCORE_UNCOERCIBLE;
            }
        }

        public String toString() {
            return "StringCoercion(" + (this.targetType == 0 ? "String" : "byte[]") + ")";
        }
    }

    static {
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        COERCIONS = mapSynchronizedMap;
        BoolCoercion boolCoercion = new BoolCoercion();
        NumericCoercion numericCoercion = new NumericCoercion(0);
        NumericCoercion numericCoercion2 = new NumericCoercion(1);
        NumericCoercion numericCoercion3 = new NumericCoercion(2);
        NumericCoercion numericCoercion4 = new NumericCoercion(3);
        NumericCoercion numericCoercion5 = new NumericCoercion(4);
        NumericCoercion numericCoercion6 = new NumericCoercion(5);
        NumericCoercion numericCoercion7 = new NumericCoercion(6);
        StringCoercion stringCoercion = new StringCoercion(0);
        new StringCoercion(1);
        mapSynchronizedMap.put(Boolean.TYPE, boolCoercion);
        mapSynchronizedMap.put(Boolean.class, boolCoercion);
        mapSynchronizedMap.put(Byte.TYPE, numericCoercion);
        mapSynchronizedMap.put(Byte.class, numericCoercion);
        mapSynchronizedMap.put(Character.TYPE, numericCoercion2);
        mapSynchronizedMap.put(Character.class, numericCoercion2);
        mapSynchronizedMap.put(Short.TYPE, numericCoercion3);
        mapSynchronizedMap.put(Short.class, numericCoercion3);
        mapSynchronizedMap.put(Integer.TYPE, numericCoercion4);
        mapSynchronizedMap.put(Integer.class, numericCoercion4);
        mapSynchronizedMap.put(Long.TYPE, numericCoercion5);
        mapSynchronizedMap.put(Long.class, numericCoercion5);
        mapSynchronizedMap.put(Float.TYPE, numericCoercion6);
        mapSynchronizedMap.put(Float.class, numericCoercion6);
        mapSynchronizedMap.put(Double.TYPE, numericCoercion7);
        mapSynchronizedMap.put(Double.class, numericCoercion7);
        mapSynchronizedMap.put(String.class, stringCoercion);
    }

    public static Object coerce(LuaValue luaValue, Class cls) {
        return getCoercion(cls).coerce(luaValue);
    }

    static Coercion getCoercion(Class cls) {
        Map map = COERCIONS;
        Coercion coercion = (Coercion) map.get(cls);
        if (coercion != null) {
            return coercion;
        }
        Coercion arrayCoercion = cls.isArray() ? new ArrayCoercion(cls.getComponentType()) : Map.class.isAssignableFrom(cls) ? new MapCoercion(cls) : List.class.isAssignableFrom(cls) ? new ListCoercion(cls) : new ObjectCoercion(cls);
        map.put(cls, arrayCoercion);
        return arrayCoercion;
    }

    static final int inheritanceLevels(Class cls, Class cls2) {
        if (cls2 == null) {
            return SCORE_UNCOERCIBLE;
        }
        if (cls == cls2) {
            return 0;
        }
        int iMin = Math.min(SCORE_UNCOERCIBLE, inheritanceLevels(cls, cls2.getSuperclass()) + 1);
        for (Class<?> cls3 : cls2.getInterfaces()) {
            iMin = Math.min(iMin, inheritanceLevels(cls, cls3) + 1);
        }
        return iMin;
    }
}
