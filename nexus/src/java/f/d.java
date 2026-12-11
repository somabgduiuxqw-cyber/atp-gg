package f;

import luaj.LuaString;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LuaString f99a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f101c;

    public d(LuaString luaString, boolean z, int i) {
        this.f99a = luaString;
        this.f100b = z;
        this.f101c = (short) i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.f100b ? 'v' : 'u'));
        sb.append((int) this.f101c);
        sb.append(" \"");
        sb.append(String.valueOf(this.f99a));
        sb.append("\"");
        return sb.toString();
    }
}
