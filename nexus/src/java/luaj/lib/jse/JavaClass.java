package luaj.lib.jse;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.lib.jse.CoerceJavaToLua;
import luaj.lib.jse.CoerceLuaToJava;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class JavaClass extends JavaInstance implements CoerceJavaToLua.Coercion {
    Map fields;
    final HashMap<LuaValue, LuaValue> finalValueCache;
    final HashMap<LuaValue, LuaValue> getterCache;
    Map innerclasses;
    Map methods;
    final HashMap<LuaValue, Integer> setTypeCache;
    final HashMap<LuaValue, LuaValue> setterCache;
    final HashMap<LuaValue, Integer> typeCache;
    static final HashMap<LuaValue, LuaValue> classMethods = new HashMap<>();
    static final Map classes = Collections.synchronizedMap(new HashMap());
    static final LuaValue NEW = LuaValue.K2("new");

    static {
        for (Method method : Class.class.getMethods()) {
            classMethods.put(LuaValue.K2(method.getName()), JavaMethod.forMethod(method));
        }
    }

    JavaClass(Class cls) {
        super(cls);
        this.typeCache = new HashMap<>();
        this.setTypeCache = new HashMap<>();
        this.finalValueCache = new HashMap<>();
        this.getterCache = new HashMap<>();
        this.setterCache = new HashMap<>();
        this.jclass = this;
    }

    static JavaClass forClass(Class cls) {
        Map map = classes;
        JavaClass javaClass = (JavaClass) map.get(cls);
        if (javaClass != null) {
            return javaClass;
        }
        JavaClass javaClass2 = new JavaClass(cls);
        map.put(cls, javaClass2);
        return javaClass2;
    }

    @Override // luaj.lib.jse.JavaInstance, luaj.LuaUserdata, luaj.LuaValue
    public LuaValue U0(LuaValue luaValue) {
        return luaValue.m1() ? CoerceJavaToLua.coerce(Array.newInstance((Class<?>) touserdata(), luaValue.y2())) : super.U0(luaValue);
    }

    @Override // luaj.LuaValue
    public LuaValue call() {
        return U0(NEW).call();
    }

    @Override // luaj.lib.jse.JavaInstance, luaj.LuaValue
    public LuaValue call(LuaValue luaValue) {
        Class cls = (Class) touserdata();
        return cls.isPrimitive() ? CoerceJavaToLua.coerce(CoerceLuaToJava.coerce(luaValue, cls)) : luaValue.o1() ? cls.isInterface() ? LuajavaLib.createProxy(cls, luaValue) : Map.class.isAssignableFrom(cls) ? CoerceJavaToLua.coerce(new CoerceLuaToJava.MapCoercion(cls).coerce(luaValue)) : List.class.isAssignableFrom(cls) ? CoerceJavaToLua.coerce(new CoerceLuaToJava.ListCoercion(cls).coerce(luaValue)) : CoerceJavaToLua.coerce(new CoerceLuaToJava.ArrayCoercion(cls).coerce(luaValue)) : U0(NEW).call(luaValue);
    }

    @Override // luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        return U0(NEW).call(luaValue, luaValue2);
    }

    @Override // luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
        return U0(NEW).call(luaValue, luaValue2, luaValue3);
    }

    @Override // luaj.lib.jse.CoerceJavaToLua.Coercion
    public LuaValue coerce(Object obj) {
        return this;
    }

    public LuaValue getConstructor() {
        return getMethod(NEW);
    }

    Field getField(LuaValue luaValue) {
        if (this.fields == null) {
            HashMap map = new HashMap();
            for (Field field : ((Class) this.m_instance).getFields()) {
                if (Modifier.isPublic(field.getModifiers())) {
                    map.put(LuaValue.K2(field.getName()), field);
                    try {
                        if (!field.isAccessible()) {
                            field.setAccessible(true);
                        }
                    } catch (SecurityException e2) {
                    }
                }
            }
            this.fields = map;
        }
        return (Field) this.fields.get(luaValue);
    }

    Class getInnerClass(LuaValue luaValue) {
        if (this.innerclasses == null) {
            HashMap map = new HashMap();
            for (Class<?> cls : ((Class) this.m_instance).getClasses()) {
                String name = cls.getName();
                map.put(LuaValue.K2(name.substring(Math.max(name.lastIndexOf(36), name.lastIndexOf(46)) + 1)), cls);
            }
            this.innerclasses = map;
        }
        return (Class) this.innerclasses.get(luaValue);
    }

    LuaValue getMethod(LuaValue luaValue) {
        if (this.methods == null) {
            HashMap map = new HashMap();
            for (Method method : ((Class) this.m_instance).getMethods()) {
                if (Modifier.isPublic(method.getModifiers())) {
                    String name = method.getName();
                    List list = (List) map.get(name);
                    if (list == null) {
                        ArrayList arrayList = new ArrayList();
                        list = arrayList;
                        map.put(name, arrayList);
                    }
                    list.add(JavaMethod.forMethod(method));
                }
            }
            HashMap map2 = new HashMap();
            Constructor<?>[] constructors = ((Class) this.m_instance).getConstructors();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < constructors.length; i++) {
                if (Modifier.isPublic(constructors[i].getModifiers())) {
                    arrayList2.add(JavaConstructor.forConstructor(constructors[i]));
                }
            }
            switch (arrayList2.size()) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    break;
                case 1:
                    map2.put(NEW, arrayList2.get(0));
                    break;
                default:
                    map2.put(NEW, JavaConstructor.forConstructors((JavaConstructor[]) arrayList2.toArray(new JavaConstructor[arrayList2.size()])));
                    break;
            }
            map2.putAll(classMethods);
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                map2.put(LuaValue.K2(str), list2.size() == 1 ? list2.get(0) : JavaMethod.forMethods((JavaMethod[]) list2.toArray(new JavaMethod[list2.size()])));
            }
            this.methods = map2;
        }
        return (LuaValue) this.methods.get(luaValue);
    }

    @Override // luaj.lib.jse.JavaInstance, luaj.LuaValue
    public Varargs invoke(Varargs varargs) {
        if (varargs.U() == 1) {
            Class cls = (Class) touserdata();
            LuaValue luaValueW = varargs.w();
            if (cls.isPrimitive()) {
                return CoerceJavaToLua.coerce(CoerceLuaToJava.coerce(luaValueW, cls));
            }
            if (luaValueW.o1()) {
                return cls.isInterface() ? LuajavaLib.createProxy(cls, luaValueW) : Map.class.isAssignableFrom(cls) ? CoerceJavaToLua.coerce(new CoerceLuaToJava.MapCoercion(cls).coerce(luaValueW)) : List.class.isAssignableFrom(cls) ? CoerceJavaToLua.coerce(new CoerceLuaToJava.ListCoercion(cls).coerce(luaValueW)) : CoerceJavaToLua.coerce(new CoerceLuaToJava.ArrayCoercion(cls).coerce(luaValueW));
            }
        }
        return U0(NEW).invoke(varargs);
    }
}
