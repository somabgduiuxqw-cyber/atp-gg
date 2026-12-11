package luaj.lib.jse;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import luaj.Hlp;
import luaj.LuaTable;
import luaj.LuaUserdata;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.d;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class JavaInstance extends LuaUserdata {
    private static final int TYPE_CLASS = 3;
    private static final int TYPE_GETFILED = 1;
    private static final int TYPE_GETTER = 4;
    private static final int TYPE_GETVALUE = 5;
    private static final int TYPE_METHOD = 2;
    private static final int TYPE_SETFIELD = 6;
    private static final int TYPE_SETLISTENER = 9;
    private static final int TYPE_SETTER = 7;
    private static final int TYPE_SETVALUE = 8;
    JavaClass jclass;
    private HashMap<LuaValue, LuaValue> vs;
    private static HashMap<JavaInstance, HashMap<LuaValue, LuaValue>> values = new HashMap<>();
    static final LuaValue CLASS = LuaValue.K2("class");

    JavaInstance(Object obj) {
        super(obj);
    }

    private boolean javaSetListener(String str, LuaValue luaValue) {
        JavaMethod javaMethod = (JavaMethod) this.jclass.getMethod(CoerceJavaToLua.coerce("setOn" + str.substring(2) + "Listener"));
        if (javaMethod == null) {
            return false;
        }
        LuaTable luaTable = new LuaTable();
        luaTable.i2(str, luaValue);
        Class<?>[] parameterTypes = javaMethod.method.getParameterTypes();
        javaMethod.setuservalue(this);
        javaMethod.call(LuajavaLib.createProxy(parameterTypes[0], luaTable));
        return true;
    }

    @Override // luaj.LuaUserdata
    public Varargs A(LuaValue luaValue) {
        if (this.m_instance instanceof Map) {
            Map map = (Map) this.m_instance;
            Set setKeySet = map.keySet();
            Object objCoerce = CoerceLuaToJava.coerce(luaValue, Object.class);
            for (Object obj : setKeySet) {
                if (objCoerce == null || objCoerce.equals(obj)) {
                    return LuaValue.O2(new LuaValue[]{CoerceJavaToLua.coerce(obj), CoerceJavaToLua.coerce(map.get(obj))});
                }
            }
        } else if (this.m_instance instanceof List) {
            List list = (List) this.m_instance;
            int iY2 = luaValue.l1() ? 0 : luaValue.y2() + 1;
            return iY2 >= list.size() ? LuaValue.f255c : LuaValue.O2(new LuaValue[]{CoerceJavaToLua.coerce(Integer.valueOf(iY2)), CoerceJavaToLua.coerce(list.get(iY2))});
        }
        return super.A(luaValue);
    }

    @Override // luaj.LuaUserdata, luaj.LuaValue
    public LuaValue U0(LuaValue luaValue) {
        LuaValue method;
        Field field;
        Class innerClass;
        if (this.jclass == null) {
            this.jclass = JavaClass.forClass(this.m_instance.getClass());
        }
        LuaValue luaValue2 = this.jclass.finalValueCache.get(luaValue);
        if (luaValue2 != null) {
            return luaValue2;
        }
        Integer num = this.jclass.typeCache.get(luaValue);
        int iIntValue = num != null ? num.intValue() : 0;
        if ((iIntValue == 0 || iIntValue == 2) && (method = this.jclass.getMethod(luaValue)) != null) {
            if (iIntValue == 0) {
                this.jclass.typeCache.put(luaValue, 2);
            }
            method.setuservalue(this);
            return method;
        }
        if ((iIntValue == 0 || iIntValue == 1) && (field = this.jclass.getField(luaValue)) != null) {
            try {
                return CoerceJavaToLua.coerce(field.get(this.m_instance));
            } catch (Exception e2) {
                throw new d(e2);
            }
        }
        if ((iIntValue == 0 || iIntValue == 3) && (this.m_instance instanceof Class) && (innerClass = this.jclass.getInnerClass(luaValue)) != null) {
            if (iIntValue == 0) {
                this.jclass.typeCache.put(luaValue, 3);
            }
            JavaClass javaClassForClass = JavaClass.forClass(innerClass);
            if (Modifier.isStatic(innerClass.getModifiers())) {
                this.jclass.finalValueCache.put(luaValue, javaClassForClass);
            }
            return javaClassForClass;
        }
        if (iIntValue == 0 || iIntValue == 4) {
            LuaValue method2 = this.jclass.getterCache.get(luaValue);
            if (method2 == null) {
                String strG0 = luaValue.g0();
                if (strG0.equals("class")) {
                    return CoerceJavaToLua.coerce(this.m_instance.getClass());
                }
                if (Character.isLowerCase(strG0.charAt(0))) {
                    strG0 = Character.toUpperCase(strG0.charAt(0)) + strG0.substring(1);
                }
                method2 = this.jclass.getMethod(CoerceJavaToLua.coerce("get" + strG0));
                if (method2 == null) {
                    method2 = this.jclass.getMethod(CoerceJavaToLua.coerce("is" + strG0));
                }
            }
            if (method2 != null) {
                if (iIntValue == 0) {
                    this.jclass.getterCache.put(luaValue, method2);
                    this.jclass.typeCache.put(luaValue, 4);
                }
                method2.setuservalue(this);
                return method2.call();
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_GETVALUE) {
            if (this.m_instance instanceof Map) {
                Map map = (Map) this.m_instance;
                if (iIntValue == 0) {
                    this.jclass.typeCache.put(luaValue, Integer.valueOf(TYPE_GETVALUE));
                }
                return CoerceJavaToLua.coerce(map.get(CoerceLuaToJava.coerce(luaValue, Object.class)));
            }
            if (this.m_instance instanceof List) {
                if (iIntValue == 0) {
                    this.jclass.typeCache.put(luaValue, Integer.valueOf(TYPE_GETVALUE));
                }
                return CoerceJavaToLua.coerce(((List) this.m_instance).get(luaValue.A0()));
            }
        }
        HashMap<LuaValue, LuaValue> map2 = this.vs;
        if (map2 == null) {
            HashMap<JavaInstance, HashMap<LuaValue, LuaValue>> map3 = values;
            if (map3.containsKey(this)) {
                HashMap<LuaValue, LuaValue> map4 = map3.get(this);
                this.vs = map4;
                if (map4 != null && map4.containsKey(luaValue)) {
                    return this.vs.get(luaValue);
                }
            }
        } else if (map2.containsKey(luaValue)) {
            return this.vs.get(luaValue);
        }
        HashMap<JavaInstance, HashMap<LuaValue, LuaValue>> map5 = values;
        if (map5.containsKey(this.jclass)) {
            JavaClass javaClass = this.jclass;
            HashMap<LuaValue, LuaValue> map6 = map5.get(javaClass);
            if (javaClass != null && map6.containsKey(luaValue)) {
                return map6.get(luaValue);
            }
        }
        if (!luaValue.X0(CLASS)) {
            return super.U0(luaValue);
        }
        this.jclass.finalValueCache.put(luaValue, this.jclass);
        return this.jclass;
    }

    public LuaValue _getField(LuaValue luaValue) {
        if (this.jclass == null) {
            this.jclass = JavaClass.forClass(this.m_instance.getClass());
        }
        Field field = this.jclass.getField(luaValue);
        if (field == null) {
            return U0(luaValue);
        }
        try {
            return CoerceJavaToLua.coerce(field.get(this.m_instance));
        } catch (Exception e2) {
            throw new d(e2);
        }
    }

    @Override // luaj.LuaValue
    public LuaValue call(LuaValue luaValue) {
        if (!luaValue.o1()) {
            return super.call(luaValue);
        }
        LuaValue luaValueW = LuaValue.f255c;
        while (true) {
            Varargs varargsInvoke1 = Hlp.invoke1(luaValue, luaValueW);
            if (varargsInvoke1.f0(1)) {
                return this;
            }
            luaValueW = varargsInvoke1.w();
            j2(luaValueW, varargsInvoke1.v(2));
        }
    }

    @Override // luaj.LuaValue
    public Varargs invoke(Varargs varargs) {
        if (varargs.U() == 1) {
            LuaValue luaValueW = varargs.w();
            if (luaValueW.o1()) {
                LuaValue luaValueW2 = LuaValue.f255c;
                while (true) {
                    Varargs varargsInvoke1 = Hlp.invoke1(luaValueW, luaValueW2);
                    if (varargsInvoke1.f0(1)) {
                        return this;
                    }
                    luaValueW2 = varargsInvoke1.w();
                    j2(luaValueW2, varargsInvoke1.v(2));
                }
            }
        }
        return super.invoke(varargs);
    }

    @Override // luaj.LuaUserdata, luaj.LuaValue
    public void j2(LuaValue luaValue, LuaValue luaValue2) {
        Field field;
        if (this.jclass == null) {
            this.jclass = JavaClass.forClass(this.m_instance.getClass());
        }
        Integer num = this.jclass.setTypeCache.get(luaValue);
        int iIntValue = num != null ? num.intValue() : 0;
        if ((iIntValue == 0 || iIntValue == TYPE_SETFIELD) && (field = this.jclass.getField(luaValue)) != null) {
            if (iIntValue == 0) {
                this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETFIELD));
            }
            try {
                field.set(this.m_instance, CoerceLuaToJava.coerce(luaValue2, field.getType()));
                return;
            } catch (Exception e2) {
                throw new d(e2);
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_SETTER) {
            LuaValue method = this.jclass.setterCache.get(luaValue);
            if (method == null) {
                String strG0 = luaValue.g0();
                if (Character.isLowerCase(strG0.charAt(0))) {
                    strG0 = Character.toUpperCase(strG0.charAt(0)) + strG0.substring(1);
                }
                method = this.jclass.getMethod(CoerceJavaToLua.coerce("set" + strG0));
            }
            if (method != null) {
                if (iIntValue == 0) {
                    this.jclass.setterCache.put(luaValue, method);
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETTER));
                }
                method.setuservalue(this);
                method.call(luaValue2);
                return;
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_SETLISTENER) {
            String strG02 = luaValue.g0();
            if (strG02.length() > 2 && strG02.substring(0, 2).equals("on") && luaValue2.g1() && javaSetListener(strG02, luaValue2)) {
                if (iIntValue == 0) {
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETLISTENER));
                    return;
                }
                return;
            }
        }
        if (iIntValue == 0 || iIntValue == TYPE_SETVALUE) {
            if (this.m_instance instanceof Map) {
                Map map = (Map) this.m_instance;
                if (iIntValue == 0) {
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETVALUE));
                }
                CoerceJavaToLua.coerce(map.put(CoerceLuaToJava.coerce(luaValue, Object.class), CoerceLuaToJava.coerce(luaValue2, Object.class)));
                return;
            }
            if (this.m_instance instanceof List) {
                if (iIntValue == 0) {
                    this.jclass.setTypeCache.put(luaValue, Integer.valueOf(TYPE_SETVALUE));
                }
                CoerceJavaToLua.coerce(((List) this.m_instance).set(luaValue.A0(), CoerceLuaToJava.coerce(luaValue2, Object.class)));
                return;
            }
        }
        if (this.vs == null) {
            if (values.containsKey(this)) {
                this.vs = values.get(this);
            } else {
                HashMap<LuaValue, LuaValue> map2 = new HashMap<>();
                this.vs = map2;
                values.put(this, map2);
            }
        }
        this.vs.put(luaValue, luaValue2);
    }

    @Override // luaj.LuaValue
    public LuaValue r1() {
        return this.m_instance instanceof Map ? CoerceJavaToLua.coerce(Integer.valueOf(((Map) this.m_instance).size())) : this.m_instance instanceof List ? CoerceJavaToLua.coerce(Integer.valueOf(((List) this.m_instance).size())) : super.r1();
    }
}
