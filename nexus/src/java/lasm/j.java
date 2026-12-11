package lasm;

import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class j extends Error {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f214c;

    protected static final String a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            switch (str.charAt(i)) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    break;
                case '\b':
                    stringBuffer.append("\\b");
                    break;
                case '\t':
                    stringBuffer.append("\\t");
                    break;
                case '\n':
                    stringBuffer.append("\\n");
                    break;
                case '\f':
                    stringBuffer.append("\\f");
                    break;
                case '\r':
                    stringBuffer.append("\\r");
                    break;
                case '\"':
                    stringBuffer.append("\\\"");
                    break;
                case '\'':
                    stringBuffer.append("\\'");
                    break;
                case '\\':
                    stringBuffer.append("\\\\");
                    break;
                default:
                    char cCharAt = str.charAt(i);
                    if (cCharAt < ' ' || cCharAt > '~') {
                        String str2 = "0000" + Integer.toString(cCharAt, 16);
                        stringBuffer.append("\\u" + str2.substring(str2.length() - 4, str2.length()));
                    } else {
                        stringBuffer.append(cCharAt);
                    }
                    break;
            }
        }
        return stringBuffer.toString();
    }

    protected static String a(boolean z, int i, int i2, int i3, String str, char c2) {
        return "Lexical error at line " + i2 + ", column " + i3 + ".  Encountered: " + (z ? "<EOF> " : "\"" + a(String.valueOf(c2)) + "\" (" + ((int) c2) + "), ") + "after : \"" + a(str) + "\"";
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    public j() {
    }

    public j(String str, int i) {
        super(str);
        this.f212a = i;
    }

    public j(boolean z, int i, int i2, int i3, String str, char c2, int i4) {
        this(a(z, i, i2, i3, str, c2), i4);
        this.f213b = i2;
        this.f214c = i3;
    }
}
