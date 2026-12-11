package luaj.lib;

import luaj.LuaFunction;
import luaj.al;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f505g;
    short h;
    short i;
    boolean j;
    boolean k;
    String l;
    e m;

    g() {
    }

    public void a(LuaFunction luaFunction) {
        if (luaFunction.g1()) {
            al alVar = luaFunction.w0().a;
            this.f502d = alVar.w != null ? alVar.w.g0() : "=?";
            this.f504f = alVar.x;
            this.f505g = alVar.y;
            this.f501c = this.f504f == 0 ? "main" : "Lua";
            this.l = alVar.b();
            return;
        }
        this.f502d = "=[Java]";
        this.f504f = -1;
        this.f505g = -1;
        this.f501c = "Java";
        this.l = "[Java]";
    }

    public String toString() {
        return "DebugInfo [\n\tname=" + this.f499a + "\n\tnamewhat=" + this.f500b + "\n\twhat=" + this.f501c + "\n\tsource=" + this.f502d + "\n\tcurrentline=" + this.f503e + "\n\tlinedefined=" + this.f504f + "\n\tlastlinedefined=" + this.f505g + "\n\tnups=" + ((int) this.h) + "\n\tnparams=" + ((int) this.i) + "\n\tisvararg=" + this.j + "\n\tistailcall=" + this.k + "\n\tshort_src=" + this.l + "\n\tcf=" + this.m + "\n]";
    }
}
