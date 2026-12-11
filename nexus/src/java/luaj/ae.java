package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
interface ae extends ad {
    @Override // luaj.ad
    boolean b(LuaValue luaValue);

    LuaValue c();

    @Override // luaj.ad
    ae call(LuaValue luaValue);

    Varargs f();

    LuaValue t_();
}
