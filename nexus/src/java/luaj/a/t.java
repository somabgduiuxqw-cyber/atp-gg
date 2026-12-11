package luaj.a;

import java.io.InputStream;
import luaj.Globals;
import luaj.Hlp;
import luaj.LuaClosure;
import luaj.LuaFunction;
import luaj.LuaValue;
import luaj.Pb;
import luaj.Pc;
import luaj.al;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class t extends a implements Pb, Pc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f361b = new t();

    public static void a(Globals globals) {
        globals.m = f361b;
        globals.l = f361b;
    }

    protected t() {
    }

    @Override // luaj.Pb
    public al a(InputStream inputStream, String str) {
        return new u().a(inputStream, str);
    }

    @Override // luaj.Pc
    public LuaFunction a(al alVar, String str, LuaValue luaValue) {
        return new LuaClosure(Hlp.proto(alVar), luaValue, true);
    }
}
