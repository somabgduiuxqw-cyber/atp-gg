package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LuaString f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f436c;

    public l(LuaString luaString, int i, int i2) {
        this.f434a = luaString;
        this.f435b = i;
        this.f436c = i2;
    }

    public String a() {
        return new StringBuilder().append(this.f434a).append(' ').append(this.f435b).append('-').append(this.f436c).toString();
    }

    public String toString() {
        return a();
    }
}
