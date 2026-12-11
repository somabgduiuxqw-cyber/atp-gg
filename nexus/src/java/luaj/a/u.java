package luaj.a;

import java.io.InputStream;
import java.util.Hashtable;
import luaj.LuaString;
import luaj.LuaValue;
import luaj.al;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f362a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Hashtable f363b = new Hashtable();

    protected u() {
    }

    al a(InputStream inputStream, String str) {
        boolean z = false;
        h hVar = new h(this, inputStream);
        c cVar = new c();
        hVar.h = cVar;
        hVar.a(this, inputStream.read(), inputStream, LuaValue.K2(str));
        cVar.f305b = new al();
        cVar.f305b.w = LuaValue.K2(str);
        hVar.a(cVar);
        t.a(cVar.f307d == null);
        if (hVar.m == null || (hVar.m.f334b == 0 && hVar.m.f336d == 0 && hVar.m.f338f == 0)) {
            z = true;
        }
        t.a(z);
        return cVar.f305b;
    }

    public LuaString a(String str) {
        return b(LuaString.K2(str));
    }

    public LuaString a(LuaString luaString) {
        return b(luaString);
    }

    public LuaString b(LuaString luaString) {
        LuaString luaString2 = (LuaString) this.f363b.get(luaString);
        if (luaString2 == null) {
            this.f363b.put(luaString, luaString);
            return luaString;
        }
        return luaString2;
    }

    public String b(String str) {
        return str;
    }
}
