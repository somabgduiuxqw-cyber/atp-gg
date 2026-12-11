package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LuaString f392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f394c;

    public ao(LuaString luaString, boolean z, int i) {
        this.f392a = luaString;
        this.f393b = z;
        this.f394c = (short) i;
    }

    public String toString() {
        return String.valueOf(String.valueOf(this.f393b ? 'v' : 'u')) + ((int) this.f394c) + " \"" + String.valueOf(this.f392a) + "\"";
    }
}
