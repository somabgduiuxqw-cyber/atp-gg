package luaj;

import android.ext.e1;
import android.ext.iu;
import android.ext.t2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class aj extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static PrintStream f377b = System.out;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f379d;

    static {
        String[] strArr = new String[48];
        strArr[0] = "MOVE";
        strArr[1] = "LOADK";
        strArr[2] = "LOADKX";
        strArr[3] = "LOADBOOL";
        strArr[4] = "LOADNIL";
        strArr[5] = "GETUPVAL";
        strArr[6] = "GETTABUP";
        strArr[7] = "GETTABLE";
        strArr[8] = "SETTABUP";
        strArr[9] = "SETUPVAL";
        strArr[10] = "SETTABLE";
        strArr[11] = "NEWTABLE";
        strArr[12] = "SELF";
        strArr[13] = "ADD";
        strArr[14] = "SUB";
        strArr[15] = "MUL";
        strArr[16] = "DIV";
        strArr[17] = "MOD";
        strArr[18] = "POW";
        strArr[19] = "UNM";
        strArr[20] = "NOT";
        strArr[21] = "LEN";
        strArr[22] = "CONCAT";
        strArr[23] = "JMP";
        strArr[24] = "EQ";
        strArr[25] = "LT";
        strArr[26] = "LE";
        strArr[27] = "TEST";
        strArr[28] = "TESTSET";
        strArr[29] = "CALL";
        strArr[30] = "TAILCALL";
        strArr[31] = "RETURN";
        strArr[32] = "FORLOOP";
        strArr[33] = "FORPREP";
        strArr[34] = "TFORCALL";
        strArr[35] = "TFORLOOP";
        strArr[36] = "SETLIST";
        strArr[37] = "CLOSURE";
        strArr[38] = "VARARG";
        strArr[39] = "EXTRAARG";
        strArr[40] = "IDIV";
        strArr[41] = "BNOT";
        strArr[42] = "BAND";
        strArr[43] = "BOR";
        strArr[44] = "BXOR";
        strArr[45] = "SHL";
        strArr[46] = "SHR";
        f378c = strArr;
        f379d = luaj.a.a.a(31, 0, 1, 0);
    }

    public static void a(StringBuilder sb, LuaString luaString) {
        byte[] bArr;
        int length;
        int i;
        String strG0;
        if (luaString == null) {
            sb.append("nil");
            return;
        }
        sb.append('\"');
        char[] cArr = iu.a;
        boolean zF3 = luaString.f3();
        if (zF3) {
            strG0 = luaString.g0();
            length = strG0.length();
            i = 0;
            bArr = null;
        } else {
            bArr = luaString.P;
            length = luaString.R;
            i = luaString.Q;
            strG0 = null;
        }
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = zF3 ? strG0.charAt(i2) : (char) bArr[i + i2];
            if (cCharAt >= ' ' && cCharAt <= '~' && cCharAt != '\"' && cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                switch (cCharAt) {
                    case 7:
                        sb.append('\\');
                        sb.append('a');
                        break;
                    case '\b':
                        sb.append('\\');
                        sb.append('b');
                        break;
                    case '\t':
                        sb.append('\\');
                        sb.append('t');
                        break;
                    case '\n':
                        sb.append('\\');
                        sb.append('n');
                        break;
                    case 11:
                        sb.append('\\');
                        sb.append('v');
                        break;
                    case '\f':
                        sb.append('\\');
                        sb.append('f');
                        break;
                    case '\r':
                        sb.append('\\');
                        sb.append('r');
                        break;
                    case '\"':
                    case '\\':
                        sb.append('\\');
                        sb.append(cCharAt);
                        break;
                    default:
                        if (zF3 && cCharAt >= ' ') {
                            sb.append(cCharAt);
                        } else {
                            sb.append("\\x");
                            sb.append(cArr[(cCharAt & 240) >> 4]);
                            sb.append(cArr[cCharAt & 15]);
                        }
                        break;
                }
            }
        }
        sb.append('\"');
    }

    static void a(StringBuilder sb, LuaValue luaValue) {
        if (luaValue == null) {
            sb.append("null");
        }
        if (luaValue instanceof LuaLong) {
            sb.append(luaValue.C0());
            return;
        }
        if (luaValue instanceof LuaDouble) {
            String string = Double.toString(luaValue.x0());
            sb.append(string);
            if (string.indexOf(46) < 0) {
                sb.append(".0");
                return;
            }
            return;
        }
        switch (luaValue.C2()) {
            case ModuleInfo.STATE_ERROR /* 4 */:
                a(sb, (LuaString) luaValue);
                break;
            default:
                sb.append(luaValue.g0());
                break;
        }
    }

    static void a(StringBuilder sb, al alVar, int i) {
        if (i < alVar.q.length) {
            a(sb, alVar.q[i]);
            return;
        }
        sb.append("CONST[");
        sb.append(i);
        sb.append("]");
    }

    public static void a(al alVar, String str, ak akVar) {
        akVar.f382c = str;
        PrintStream printStream = f377b;
        int length = alVar.r.length;
        byte[] bArrA = a(alVar, (int[]) null);
        akVar.f383d = bArrA;
        StringBuilder[] sbArr = new StringBuilder[length * 2];
        if (alVar.u != null && alVar.u.length > 0) {
            l[] lVarArr = alVar.u;
            int[] iArr = new int[lVarArr.length];
            int i = 0;
            for (l lVar : lVarArr) {
                int i2 = lVar.f436c - 1;
                if (i2 >= lVar.f435b) {
                    int i3 = i;
                    for (int iMin = Math.min(i - 1, iArr.length - 1); iMin >= 0 && iArr[iMin] < lVar.f435b; iMin--) {
                        i3 = iMin;
                    }
                    iArr[i3] = i2;
                    int i4 = 0;
                    while (true) {
                        int i5 = i4;
                        if (i5 >= 2) {
                            break;
                        }
                        int i6 = i5 == 0 ? lVar.f435b : i2;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        if (i6 >= length) {
                            i6 = length - 1;
                        }
                        int i7 = (i6 * 2) + i5;
                        StringBuilder sb = sbArr[i7];
                        if (sb == null) {
                            sb = new StringBuilder();
                            sbArr[i7] = sb;
                        }
                        sb.append(str);
                        sb.append(i5 == 0 ? ".local v" : ".end local v");
                        sb.append(i3);
                        sb.append(' ');
                        a(sb, lVar.f434a);
                        sb.append('\n');
                        i4 = i5 + 1;
                    }
                    i = i3 + 1;
                }
            }
        }
        int i8 = length * 44;
        if (i8 < 8192) {
            i8 = 8192;
        }
        if (i8 > 65536) {
            i8 = 65536;
        }
        StringBuilder sb2 = new StringBuilder(i8);
        int i9 = 0;
        while (i9 < length) {
            sb2.append('\n');
            byte b2 = bArrA[i9];
            if ((b2 & 32) != 0) {
                sb2.append(str);
                sb2.append(":goto_");
                sb2.append(i9);
                sb2.append('\n');
            }
            StringBuilder sb3 = sbArr[(i9 * 2) + 0];
            if (sb3 != null) {
                sb2.append((CharSequence) sb3);
                sbArr[(i9 * 2) + 0] = null;
            }
            sb2.append(str);
            int iA = a(sb2, alVar, i9, akVar);
            switch (b2 & 31) {
                case ModuleInfo.STATE_IDLE /* 0 */:
                    sb2.append(" ; garbage");
                    break;
                case ModuleInfo.STATE_STOPPED /* 3 */:
                    sb2.append(" ; unused");
                    break;
            }
            sb2.append('\n');
            for (int i10 = i9; i10 <= iA; i10++) {
                for (int i11 = 0; i11 < 2; i11++) {
                    StringBuilder sb4 = sbArr[(i10 * 2) + i11];
                    if (sb4 != null) {
                        sb2.append((CharSequence) sb4);
                        sbArr[(i10 * 2) + i11] = null;
                    }
                }
            }
            if (sb2.length() > i8) {
                printStream.print(sb2.toString());
                sb2.setLength(0);
            }
            i9 = iA + 1;
        }
        if (sb2.length() > 0) {
            printStream.print(sb2.toString());
        }
    }

    static void a(StringBuilder sb, int i, int i2) {
        int iA = a(i2);
        int iB = b(i2);
        int iD = d(i2);
        int iE = e(i2);
        int iF = f(i2);
        int iG = g(i2);
        sb.append(" ; PC ");
        sb.append(i);
        sb.append(" CODE ");
        t2.c(sb, 8, i2);
        sb.append(" OP ");
        sb.append(iA);
        sb.append(" A ");
        sb.append(iB);
        sb.append(" B ");
        sb.append(iD);
        sb.append(" C ");
        sb.append(iE);
        sb.append(" Bx ");
        sb.append(iF);
        sb.append(" sBx ");
        sb.append(iG);
    }

    public static byte[] a(al alVar, int[] iArr) {
        boolean z = iArr == null;
        int[] iArr2 = alVar.r;
        int length = iArr2.length;
        if (z) {
            iArr = new int[length];
        }
        byte[] bArr = new byte[length + 2];
        int[] iArr3 = iArr2;
        for (int i = 0; i < 100 && a(bArr, alVar, iArr3, iArr); i++) {
            if (i == 0) {
                iArr3 = new int[length];
            }
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i2 = 0; i2 < length; i2++) {
                bArr[i2] = (byte) (bArr[i2] & (-32));
            }
        }
        return bArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ad A[PHI: r3
      0x02ad: PHI (r3v77 int) = (r3v69 int), (r3v69 int), (r3v69 int), (r3v79 int), (r3v79 int) binds: [B:92:0x011b, B:87:0x010a, B:63:0x00cd, B:115:0x015e, B:117:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0026 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(byte[] r18, luaj.al r19, int[] r20, int[] r21) {
        /*
            Method dump skipped, instruction units count: 814
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: luaj.aj.a(byte[], luaj.al, int[], int[]):boolean");
    }

    public static int a(al alVar, int i) {
        StringBuilder sb = new StringBuilder();
        int iA = a(sb, alVar, i, (ak) null);
        f377b.print(sb.toString());
        return iA;
    }

    private static StringBuilder a(StringBuilder sb, String str) {
        if (sb == null) {
            sb = new StringBuilder(str.length() + 2);
        }
        sb.append("; ");
        sb.append(str);
        return sb;
    }

    private static StringBuilder b(StringBuilder sb, int i, int i2) {
        if (i2 < 0) {
            return a(sb, "impossible (negative) variable v" + i2);
        }
        if (i2 >= i) {
            return a(sb, "variable v" + i2 + " out of stack (.maxstacksize = " + i + " for this func)");
        }
        return sb;
    }

    private static StringBuilder c(StringBuilder sb, int i, int i2) {
        if (i2 >= i) {
            return a(sb, "upvalue u" + i2 + " out of upvalues list (" + i + " upvalues for this func)");
        }
        return sb;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(java.lang.StringBuilder r14, luaj.al r15, int r16, luaj.ak r17) {
        /*
            Method dump skipped, instruction units count: 1186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: luaj.aj.a(java.lang.StringBuilder, luaj.al, int, luaj.ak):int");
    }

    private static int b(al alVar, int i) {
        if (i < 0) {
            return 0;
        }
        int[] iArr = alVar.t;
        int i2 = (iArr == null || i >= iArr.length) ? 0 : iArr[i];
        if (i2 >= 0) {
            return i2;
        }
        return 0;
    }

    static void a(al alVar, String str) {
        StringBuilder sb = new StringBuilder(alVar.w.s1() + 2);
        a(sb, alVar.w);
        f377b.print("; " + alVar.v.length + " upvalues, " + alVar.u.length + " locals, " + alVar.q.length + " constants, " + alVar.s.length + " funcs\n" + str + ".source " + ((Object) sb) + "\n" + str + ".linedefined " + alVar.x + "\n" + str + ".lastlinedefined " + alVar.y + "\n" + str + ".numparams " + alVar.z + "\n" + str + ".is_vararg " + alVar.A + "\n" + str + ".maxstacksize " + alVar.B + "\n");
    }

    static void b(al alVar, String str) {
        ao[] aoVarArr = alVar.v;
        if (aoVarArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append('\n');
            int length = aoVarArr.length;
            for (int i = 0; i < length; i++) {
                ao aoVar = aoVarArr[i];
                sb.append(str);
                sb.append(".upval ");
                sb.append(aoVar.f393b ? 'v' : 'u');
                sb.append((int) aoVar.f394c);
                sb.append(' ');
                a(sb, aoVar.f392a);
                sb.append(" ; u");
                sb.append(i);
                sb.append('\n');
            }
            f377b.print(sb.toString());
        }
    }

    public static void a(al alVar) {
        f377b.print("; --[=========[ Lua assembler file generated by GameGuardian " + ((109.9f * 1) - 8.8f) + " (" + ((int) (((17000.5f * 1) - 858.5f) + 0.5f)) + ")\n");
        b(alVar, "", new ak());
        f377b.print("; ]=========] gg.require('" + ((109.5f * 1) - 8.4f) + "', " + ((int) (((16797.6f * 1) - 655.6f) + 0.5f)) + ")\n");
    }

    public static void a(LuaClosure luaClosure, String str) {
        int i = luaClosure.a.C;
        if (i >= 0 && luaClosure.U != null) {
            File file = new File(luaClosure.U);
            if (file.exists()) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.skip(i);
                    FileOutputStream fileOutputStream = new FileOutputStream(str);
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 > 0) {
                            fileOutputStream.write(bArr, 0, i2);
                        } else {
                            fileOutputStream.close();
                            fileInputStream.close();
                            return;
                        }
                    }
                } catch (IOException e2) {
                    e1.g("Fail save tail to " + str, e2);
                }
            }
        }
    }

    public static void b(al alVar, String str, ak akVar) {
        al[] alVarArr = alVar.s;
        int length = alVarArr.length;
        a(alVar, str);
        b(alVar, str);
        a(alVar, str, akVar);
        String str2 = String.valueOf(str) + "\t";
        int i = akVar.f380a;
        akVar.f380a = i + length;
        for (int i2 = 0; i2 < length; i2++) {
            f377b.print("\n");
            f377b.print(str);
            f377b.print(".func F" + (i + i2) + ' ');
            b(alVarArr[i2], str2, akVar);
            f377b.print(str);
            f377b.print(".end ; F" + (i + i2) + "\n");
        }
    }

    private static void a(String str, int i) {
        int length = str.length();
        if (length > i) {
            f377b.print(str.substring(0, i));
            return;
        }
        f377b.print(str);
        int i2 = i - length;
        while (true) {
            i2--;
            if (i2 >= 0) {
                f377b.print(' ');
            } else {
                return;
            }
        }
    }

    public static void a(LuaClosure luaClosure, int i, LuaValue[] luaValueArr, int i2, Varargs varargs) {
        PrintStream printStream = f377b;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        f377b = new PrintStream(byteArrayOutputStream);
        a(luaClosure.a, i);
        f377b.flush();
        f377b.close();
        f377b = printStream;
        a(byteArrayOutputStream.toString(), 50);
        a(luaValueArr, i2, varargs);
        f377b.println();
    }

    public static void a(LuaValue[] luaValueArr, int i, Varargs varargs) {
        String strG0;
        f377b.print('[');
        for (int i2 = 0; i2 < luaValueArr.length; i2++) {
            LuaValue luaValue = luaValueArr[i2];
            if (luaValue == null) {
                f377b.print("null");
            } else {
                switch (luaValue.C2()) {
                    case ModuleInfo.STATE_ERROR /* 4 */:
                        LuaString luaStringG0 = luaValue.G0();
                        PrintStream printStream = f377b;
                        if (luaStringG0.s1() < 48) {
                            strG0 = luaStringG0.g0();
                        } else {
                            strG0 = String.valueOf(luaStringG0.j3(0, 32).g0()) + "...+" + (luaStringG0.s1() - 32) + 'b';
                        }
                        printStream.print(strG0);
                        break;
                    default:
                        f377b.print(luaValue.g0());
                        break;
                }
            }
            if (i2 + 1 == i) {
                f377b.print(']');
            }
            f377b.print(" | ");
        }
        f377b.print(varargs);
    }
}
