package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LuaValue[] f390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f391b;

    public an(LuaValue[] luaValueArr, int i) {
        this.f390a = luaValueArr;
        this.f391b = i;
    }

    public String toString() {
        return new StringBuilder().append(this.f391b).append('/').append(this.f390a.length).append(' ').append(this.f390a[this.f391b]).toString();
    }

    public final LuaValue a() {
        return this.f390a[this.f391b];
    }

    public final void call(LuaValue luaValue) {
        this.f390a[this.f391b] = luaValue;
    }

    public final void b() {
        LuaValue[] luaValueArr = this.f390a;
        this.f390a = new LuaValue[]{luaValueArr[this.f391b]};
        luaValueArr[this.f391b] = null;
        this.f391b = 0;
    }
}
