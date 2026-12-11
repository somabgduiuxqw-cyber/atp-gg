package lasm;

import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class g extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[][] f195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f197d;

    public g(i iVar, int[][] iArr, String[] strArr) {
        super(a(iVar, iArr, strArr));
        this.f197d = System.getProperty("line.separator", "\n");
        this.f194a = iVar;
        this.f195b = iArr;
        this.f196c = strArr;
    }

    public g() {
        this.f197d = System.getProperty("line.separator", "\n");
    }

    public g(String str) {
        super(str);
        this.f197d = System.getProperty("line.separator", "\n");
    }

    public g(String str, Throwable th) {
        super(str, th);
        this.f197d = System.getProperty("line.separator", "\n");
    }

    private static String a(i iVar, int[][] iArr, String[] strArr) {
        String str;
        String property = System.getProperty("line.separator", "\n");
        StringBuffer stringBuffer = new StringBuffer();
        int length = 0;
        for (int i = 0; i < iArr.length; i++) {
            if (length < iArr[i].length) {
                length = iArr[i].length;
            }
            for (int i2 = 0; i2 < iArr[i].length; i2++) {
                stringBuffer.append(strArr[iArr[i][i2]]).append(' ');
            }
            if (iArr[i][iArr[i].length - 1] != 0) {
                stringBuffer.append("...");
            }
            stringBuffer.append(property).append("    ");
        }
        String str2 = "Encountered \"";
        i iVar2 = iVar.f211g;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            if (i3 != 0) {
                str2 = String.valueOf(str2) + " ";
            }
            if (iVar2.f205a == 0) {
                str2 = String.valueOf(str2) + strArr[0];
                break;
            }
            str2 = String.valueOf(String.valueOf(String.valueOf(String.valueOf(str2) + " " + strArr[iVar2.f205a]) + " \"") + a(iVar2.f210f)) + " \"";
            iVar2 = iVar2.f211g;
            i3++;
        }
        String str3 = String.valueOf(String.valueOf(str2) + "\" at line " + iVar.f211g.f206b + ", column " + iVar.f211g.f207c) + "." + property;
        if (iArr.length == 1) {
            str = String.valueOf(str3) + "Was expecting:" + property + "    ";
        } else {
            str = String.valueOf(str3) + "Was expecting one of:" + property + "    ";
        }
        return String.valueOf(str) + stringBuffer.toString();
    }

    static String a(String str) {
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
}
