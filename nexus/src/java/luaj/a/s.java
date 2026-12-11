package luaj.a;

import luaj.LuaLong;
import luaj.LuaValue;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    short f356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    short f357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    short f358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    LuaValue f359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f360e;

    s() {
    }

    public void call(LuaValue luaValue) {
        this.f359d = luaValue;
    }

    public LuaValue a() {
        return this.f359d == null ? LuaLong.I2(this.f360e) : this.f359d;
    }
}
