package luaj.a;

import luaj.LuaString;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LuaString f341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    short f344d;

    public m(LuaString luaString, int i, int i2, short s) {
        this.f341a = luaString;
        this.f342b = i;
        this.f343c = i2;
        this.f344d = s;
    }

    public String toString() {
        return "Labeldesc [name=" + this.f341a + ", pc=" + this.f342b + ", line=" + this.f343c + ", nactvar=" + ((int) this.f344d) + ']';
    }
}
