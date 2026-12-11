package luaj;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LuaValue[] f431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f432b;

    public i(LuaValue[] luaValueArr, int i) {
        this.f431a = luaValueArr;
        this.f432b = i;
    }

    public final void a() {
        LuaValue[] luaValueArr = this.f431a;
        int i = this.f432b;
        this.f431a = new LuaValue[]{luaValueArr[i]};
        luaValueArr[i] = null;
        this.f432b = 0;
    }

    public final LuaValue b() {
        return this.f431a[this.f432b];
    }

    public final void c(LuaValue luaValue) {
        this.f431a[this.f432b] = luaValue;
    }

    public String toString() {
        return "" + this.f432b + '/' + this.f431a.length + ' ' + this.f431a[this.f432b];
    }
}
