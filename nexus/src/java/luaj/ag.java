package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class ag implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LuaValue f369a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LuaFunction f373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f375g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    private final Globals o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Varargs f370b = LuaValue.f258f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Varargs f371c = LuaValue.f258f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f372d = null;
    public int n = 0;

    ag(Globals globals, LuaThread luaThread, LuaValue luaValue) {
        this.o = globals;
        this.f369a = luaValue;
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        try {
            try {
                Varargs varargs = this.f370b;
                this.f370b = LuaValue.f258f;
                this.f371c = this.f369a.invoke(varargs);
            } catch (Throwable th) {
                this.f372d = th.getMessage();
                this.n = 4;
                notify();
            }
        } finally {
            this.n = 4;
            notify();
        }
    }
}
