package luaj;

import android.ext.e1;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class d extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Throwable f414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LuaValue f415g;
    protected String h;
    public String i;

    public static class a extends d {
        public a(Throwable th) {
            super(th);
        }
    }

    public static class b extends d {
        public b(String str, Throwable th) {
            super(str, th);
        }
    }

    public d(String str) {
        super(str);
        this.i = null;
        this.f409a = 1;
    }

    private String a() {
        String strC;
        String strSubstring = this.f411c;
        if (strSubstring == null || this.f412d < 0) {
            return this.f410b + '\n';
        }
        try {
            int i = 1;
            if (strSubstring.length() > 0 && strSubstring.charAt(0) == '@') {
                strSubstring = strSubstring.substring(1);
            }
            File file = new File(strSubstring);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(file.exists() ? new BufferedInputStream(new FileInputStream(file)) : new ByteArrayInputStream(strSubstring.getBytes())));
            while (i < this.f412d && bufferedReader.readLine() != null) {
                i++;
            }
            strC = i == this.f412d ? c(bufferedReader.readLine()) : "failed read line";
        } catch (Throwable th) {
            e1.l("Failed read source", th);
            strC = "failed read source";
        }
        return this.f410b + "\n`" + strC + '`';
    }

    private String c(String str) {
        if (str == null || str.length() <= 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public LuaValue b() {
        LuaValue luaValue = this.f415g;
        if (luaValue != null) {
            return luaValue;
        }
        String message = getMessage();
        if (message != null) {
            return LuaValue.K2(message);
        }
        return null;
    }

    public void d() {
        this.f410b = c(this.f411c) + ":" + this.f412d;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f414f;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str = this.f413e;
        if (str != null) {
            String str2 = this.i;
            if (str2 == null || str.startsWith(str2)) {
                return this.f413e;
            }
            return this.i + this.f413e;
        }
        String message = this.h;
        if (message == null) {
            message = super.getMessage();
        }
        if (message == null) {
            return null;
        }
        if (this.f410b != null) {
            StringBuilder sb = new StringBuilder();
            String str3 = this.i;
            sb.append((str3 == null || message.startsWith(str3)) ? "" : this.i);
            sb.append(a());
            sb.append('\n');
            sb.append(message);
            return sb.toString();
        }
        String str4 = this.i;
        if (str4 == null || message.startsWith(str4)) {
            return message;
        }
        return this.i + message;
    }

    public d(String str, int i) {
        super(str);
        this.i = null;
        this.f409a = i;
    }

    public d(String str, int i, String str2) {
        super(str2);
        this.i = null;
        this.f409a = 1;
        this.f411c = str;
        this.f412d = i;
        d();
    }

    public d(String str, Throwable th) {
        super(str);
        this.i = null;
        this.f414f = th;
        this.f409a = 1;
    }

    public d(Throwable th) {
        super("vm error: " + th);
        this.i = null;
        this.f414f = th;
        this.f409a = 1;
    }

    public d(LuaValue luaValue) {
        super(luaValue.g0());
        this.i = null;
        this.f415g = luaValue;
        this.f409a = 1;
    }
}
