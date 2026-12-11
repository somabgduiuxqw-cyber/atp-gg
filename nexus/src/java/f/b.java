package f;

import luaj.LuaString;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LuaString f92a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f93b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f94c;

    public b(LuaString luaString, int i, int i2) {
        this.f92a = luaString;
        this.f93b = i;
        this.f94c = i2;
    }

    public String a() {
        return "" + this.f92a + ' ' + this.f93b + '-' + this.f94c;
    }

    public String toString() {
        return a();
    }
}
