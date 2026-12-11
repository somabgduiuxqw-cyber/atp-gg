package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class n extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f533c;

    private String c() {
        if (this.f533c == null) {
            return String.valueOf(this.f531a == 0 ? "calling method on bad self" : "bad argument #" + this.f531a + ": ") + this.f532b;
        }
        return String.valueOf(this.f531a == 0 ? "calling '" + this.f533c + "' on bad self" : "bad argument #" + this.f531a + " to '" + this.f533c + "'") + " (" + this.f532b + ")";
    }

    private String a(String str) {
        StackTraceElement[] stackTrace;
        if (str == null && (stackTrace = getStackTrace()) != null) {
            int length = stackTrace.length;
            for (int i = 1; i < length; i++) {
                String className = stackTrace[i].getClassName();
                if (className != null) {
                    if (!className.endsWith("LuaClosure")) {
                        if (className.contains("Lib$")) {
                            return LuaFunction.U2(className);
                        }
                    } else {
                        return str;
                    }
                }
            }
            return str;
        }
        return str;
    }

    public n(int i, String str, String str2) {
        super((String) null);
        this.f531a = i;
        this.f532b = str2;
        this.f533c = a(str);
        this.h = c();
    }

    n(n nVar) {
        super((String) null, nVar);
        this.f531a = nVar.f531a - 1;
        this.f532b = nVar.f532b;
        this.f533c = nVar.f533c;
        this.h = c();
    }
}
