package luaj.lib;

import android.ext.MainService;
import android.ext.e1;
import android.ext.t2;
import android.ext.z1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Locale;
import luaj.LuaClosure;
import luaj.LuaDouble;
import luaj.LuaFunction;
import luaj.LuaLong;
import luaj.LuaNumber;
import luaj.LuaString;
import luaj.LuaTable;
import luaj.LuaValue;
import luaj.Varargs;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class StringLib extends TwoArgFunction {
    private static final LuaString T = LuaValue.K2("^$*+?.([%-");
    static final byte[] U = new byte[256];

    static class GMatchAux extends VarArgFunction {
        private final int T;
        private final b U;
        private int V = 0;
        private int W = -1;

        public GMatchAux(Varargs varargs, LuaString luaString, LuaString luaString2) {
            this.T = luaString.s1();
            this.U = new b(varargs, luaString, luaString2);
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            while (this.V <= this.T) {
                this.U.p();
                int iG = this.U.g(this.V, 0);
                if (iG >= 0 && iG != this.W) {
                    int i = this.V;
                    this.V = iG;
                    this.W = iG;
                    return this.U.n(true, i, iG);
                }
                this.V++;
            }
            return LuaValue.f255c;
        }
    }

    static final class _byte extends VarArgFunction {
        _byte() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            int i = varargs.H(1).R;
            int iC3 = StringLib.c3(varargs.Y(2, 1), i);
            int iC32 = StringLib.c3(varargs.Y(3, iC3), i);
            if (iC3 <= 0) {
                iC3 = 1;
            }
            if (iC32 <= i) {
                i = iC32;
            }
            if (iC3 > i) {
                return LuaValue.f258f;
            }
            int i2 = (i - iC3) + 1;
            if (iC3 + i2 <= i) {
                LuaValue.R0("string slice too long");
            }
            LuaValue[] luaValueArr = new LuaValue[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                luaValueArr[i3] = LuaValue.I2(r1.g3((iC3 + i3) - 1));
            }
            return LuaValue.O2(luaValueArr);
        }
    }

    static final class _char extends VarArgFunction {
        _char() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            int iU = varargs.U();
            byte[] bArr = new byte[iU];
            int i = 0;
            int i2 = 1;
            while (i < iU) {
                int iD = varargs.D(i2);
                if (iD < 0 || iD >= 256) {
                    LuaValue.k0(i2, "invalid value for string.char [0; 255]: " + iD);
                }
                bArr[i] = (byte) iD;
                i++;
                i2++;
            }
            return LuaString.o3(bArr);
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f480d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f481e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f482f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f483g;
        public final int h;
        public final int i;
        public final String j;

        public a(Varargs varargs, LuaString luaString, int i) {
            int iS1 = luaString.s1();
            int iG3 = 0;
            int i2 = i;
            boolean z = true;
            int iG32 = 0;
            while (z) {
                if (i2 < iS1) {
                    iG32 = luaString.g3(i2);
                    i2++;
                } else {
                    iG32 = 0;
                }
                if (iG32 == 32) {
                    this.f480d = true;
                } else if (iG32 == 35) {
                    this.f481e = true;
                } else if (iG32 == 43) {
                    this.f479c = true;
                } else if (iG32 == 45) {
                    this.f477a = true;
                } else if (iG32 != 48) {
                    z = false;
                } else {
                    this.f478b = true;
                }
            }
            if (i2 - i > 5) {
                LuaValue.R0("invalid format (repeated flags)");
            }
            this.f482f = -1;
            if (Character.isDigit((char) iG32)) {
                this.f482f = iG32 - 48;
                if (i2 < iS1) {
                    iG32 = luaString.g3(i2);
                    i2++;
                } else {
                    iG32 = 0;
                }
                if (Character.isDigit((char) iG32)) {
                    this.f482f = (this.f482f * 10) + (iG32 - 48);
                    if (i2 < iS1) {
                        iG32 = luaString.g3(i2);
                        i2++;
                    } else {
                        iG32 = 0;
                    }
                }
            }
            this.f483g = -1;
            if (iG32 == 46) {
                if (i2 < iS1) {
                    iG32 = luaString.g3(i2);
                    i2++;
                } else {
                    iG32 = 0;
                }
                if (Character.isDigit((char) iG32)) {
                    this.f483g = iG32 - 48;
                    if (i2 < iS1) {
                        iG32 = luaString.g3(i2);
                        i2++;
                    } else {
                        iG32 = 0;
                    }
                    if (Character.isDigit((char) iG32)) {
                        this.f483g = (this.f483g * 10) + (iG32 - 48);
                        if (i2 < iS1) {
                            iG3 = luaString.g3(i2);
                            i2++;
                        }
                        iG32 = iG3;
                    }
                }
            }
            if (Character.isDigit((char) iG32)) {
                LuaValue.R0("invalid format (width or precision too long) at pos " + i2);
            }
            this.f478b &= !this.f477a;
            this.h = iG32;
            this.i = i2 - i;
            this.j = luaString.j3(i - 1, i2).g0();
        }

        public static final void e(f.a aVar, char c2, int i) {
            byte b2 = (byte) c2;
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    return;
                }
                aVar.a(b2);
                i = i2;
            }
        }

        public void a(f.a aVar, byte b2) {
            aVar.a(b2);
        }

        public void b(f.a aVar, double d2) {
            String strValueOf = Double.isNaN(d2) ? "nan" : Double.isInfinite(d2) ? d2 < 0.0d ? "-inf" : "inf" : null;
            if (strValueOf == null) {
                try {
                    strValueOf = String.format(Locale.US, this.j, Double.valueOf(d2));
                } catch (Throwable th) {
                    e1.s("Failed format double " + d2 + " with '" + this.j + '\'', th);
                    strValueOf = String.valueOf(d2);
                }
            } else if (this.h < 97) {
                strValueOf = strValueOf.toUpperCase(Locale.US);
            }
            aVar.b(strValueOf);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void c(f.a r10, long r11) {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: luaj.lib.StringLib.a.c(f.a, long):void");
        }

        public void d(f.a aVar, LuaString luaString) {
            int iS1 = luaString.s1();
            int i = this.f482f;
            int i2 = this.f483g;
            if (i2 == -1) {
                i2 = iS1;
            }
            if (iS1 > i2) {
                iS1 = i2;
            }
            if (iS1 < i && !this.f477a) {
                byte b2 = (byte) (this.f478b ? 48 : 32);
                for (int i3 = i - iS1; i3 > 0; i3--) {
                    aVar.a(b2);
                }
            }
            aVar.e(luaString.P, luaString.Q, iS1);
            if (iS1 >= i || !this.f477a) {
                return;
            }
            byte b3 = (byte) (this.f478b ? 48 : 32);
            for (int i4 = i - iS1; i4 > 0; i4--) {
                aVar.a(b3);
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final LuaString f485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final LuaString f486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Varargs f487d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f488e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f489f = new int[32];

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int[] f490g = new int[32];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f484a = 200;

        b(Varargs varargs, LuaString luaString, LuaString luaString2) {
            this.f485b = luaString;
            this.f486c = luaString2;
            this.f487d = varargs;
        }

        private void a(f.a aVar, LuaString luaString, int i, int i2) {
            String str;
            int iS1 = luaString.s1();
            int i3 = 0;
            while (i3 < iS1) {
                byte bG3 = (byte) luaString.g3(i3);
                if (bG3 != 37) {
                    aVar.a(bG3);
                } else {
                    int i4 = i3 + 1;
                    byte bG32 = (byte) (i4 < iS1 ? luaString.g3(i4) : 0);
                    char c2 = (char) bG32;
                    if (Character.isDigit(c2)) {
                        aVar.c(bG32 == 48 ? this.f485b.j3(i, i2) : o(bG32 - 49, i, i2).q2());
                    } else {
                        if (bG32 != 37) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("invalid use of '%' in replacement string: after '%' must be '0'-'9' or '%', but found ");
                            if (i4 < iS1) {
                                str = "symbol '" + c2 + "' with code " + ((int) bG32) + " at pos " + (i3 + 2);
                            } else {
                                str = "end of string";
                            }
                            sb.append(str);
                            LuaValue.R0(sb.toString());
                        }
                        aVar.a(bG32);
                    }
                    i3 = i4;
                }
                i3++;
            }
        }

        private int c() {
            for (int i = this.f488e - 1; i >= 0; i--) {
                if (this.f490g[i] == -1) {
                    return i;
                }
            }
            LuaValue.R0("invalid pattern capture");
            return 0;
        }

        private int d(int i) {
            int i2 = i - 49;
            if (i2 < 0 || i2 >= this.f488e || this.f490g[i2] == -1) {
                StringBuilder sb = new StringBuilder();
                sb.append("invalid capture index %");
                sb.append(i - 48);
                LuaValue.R0(sb.toString());
            }
            return i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static boolean i(int r5, int r6) {
            /*
                char r0 = (char) r6
                char r0 = java.lang.Character.toLowerCase(r0)
                byte[] r1 = luaj.lib.StringLib.U
                r1 = r1[r5]
                r2 = 97
                r3 = 0
                r4 = 1
                if (r0 == r2) goto L6e
                r2 = 103(0x67, float:1.44E-43)
                if (r0 == r2) goto L69
                r2 = 108(0x6c, float:1.51E-43)
                if (r0 == r2) goto L64
                r2 = 112(0x70, float:1.57E-43)
                if (r0 == r2) goto L5f
                r2 = 115(0x73, float:1.61E-43)
                if (r0 == r2) goto L5a
                r2 = 117(0x75, float:1.64E-43)
                if (r0 == r2) goto L55
                r2 = 122(0x7a, float:1.71E-43)
                if (r0 == r2) goto L52
                r2 = 99
                if (r0 == r2) goto L4d
                r2 = 100
                if (r0 == r2) goto L48
                r2 = 119(0x77, float:1.67E-43)
                if (r0 == r2) goto L43
                r2 = 120(0x78, float:1.68E-43)
                if (r0 == r2) goto L3b
                if (r6 != r5) goto L3a
                r3 = 1
            L3a:
                return r3
            L3b:
                r5 = r1 & (-128(0xffffffffffffff80, float:NaN))
                if (r5 == 0) goto L41
            L3f:
                r5 = 1
                goto L73
            L41:
                r5 = 0
                goto L73
            L43:
                r5 = r1 & 9
                if (r5 == 0) goto L41
                goto L3f
            L48:
                r5 = r1 & 8
                if (r5 == 0) goto L41
                goto L3f
            L4d:
                r5 = r1 & 64
                if (r5 == 0) goto L41
                goto L3f
            L52:
                if (r5 != 0) goto L41
                goto L3f
            L55:
                r5 = r1 & 4
                if (r5 == 0) goto L41
                goto L3f
            L5a:
                r5 = r1 & 32
                if (r5 == 0) goto L41
                goto L3f
            L5f:
                r5 = r1 & 16
                if (r5 == 0) goto L41
                goto L3f
            L64:
                r5 = r1 & 2
                if (r5 == 0) goto L41
                goto L3f
            L69:
                r5 = r1 & 25
                if (r5 == 0) goto L41
                goto L3f
            L6e:
                r5 = r1 & 1
                if (r5 == 0) goto L41
                goto L3f
            L73:
                if (r0 != r6) goto L77
                r3 = r5
                goto L7a
            L77:
                if (r5 != 0) goto L7a
                r3 = 1
            L7a:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: luaj.lib.StringLib.b.i(int, int):boolean");
        }

        private LuaValue o(int i, int i2, int i3) {
            if (i >= this.f488e) {
                if (i == 0) {
                    return this.f485b.j3(i2, i3);
                }
                return LuaValue.R0("invalid capture index %" + (i + 1));
            }
            int i4 = this.f490g[i];
            if (i4 == -1) {
                return LuaValue.R0("unfinished capture");
            }
            if (i4 == -2) {
                return LuaValue.I2(this.f489f[i] + 1);
            }
            int i5 = this.f489f[i];
            return this.f485b.j3(i5, i4 + i5);
        }

        public void b(f.a aVar, int i, int i2, LuaValue luaValue) {
            LuaValue luaValueU0;
            int iC2 = luaValue.C2();
            if (iC2 == 3 || iC2 == 4) {
                a(aVar, luaValue.q2(), i, i2);
                return;
            }
            if (iC2 == 5) {
                luaValueU0 = luaValue.U0(o(0, i, i2));
            } else {
                if (iC2 != 6) {
                    LuaValue.R0("bad argument: string/function/table expected");
                    return;
                }
                luaValueU0 = luaValue.invoke(n(true, i, i2)).w();
            }
            if (!luaValueU0.w2()) {
                luaValueU0 = this.f485b.j3(i, i2);
            } else if (!luaValueU0.n1()) {
                LuaValue.R0("invalid replacement value (a " + luaValueU0.D2() + ')');
            }
            aVar.c(luaValueU0.q2());
        }

        int e(int i) {
            int i2 = i + 1;
            int iG3 = this.f486c.g3(i);
            if (iG3 == 37) {
                if (i2 == this.f486c.s1()) {
                    LuaValue.R0("malformed pattern (ends with '%')");
                }
                return i + 2;
            }
            if (iG3 != 91) {
                return i2;
            }
            if (i2 != this.f486c.s1() && this.f486c.g3(i2) == 94) {
                i2 = i + 2;
            }
            while (true) {
                if (i2 == this.f486c.s1()) {
                    LuaValue.R0("malformed pattern (missing ']')");
                }
                int i3 = i2 + 1;
                i2 = (this.f486c.g3(i2) != 37 || i3 >= this.f486c.s1()) ? i3 : i2 + 2;
                if (i2 != this.f486c.s1() && this.f486c.g3(i2) == 93) {
                    return i2 + 1;
                }
            }
        }

        int f(int i, int i2) {
            int iC = c();
            this.f490g[iC] = i - this.f489f[iC];
            int iG = g(i, i2);
            if (iG == -1) {
                this.f490g[iC] = -1;
            }
            return iG;
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
        
            r6.f484a++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0093, code lost:
        
            return r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
        
            return r7;
         */
        /* JADX WARN: Removed duplicated region for block: B:113:0x016f A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x012d A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:6:0x000e, B:10:0x001c, B:71:0x010a, B:73:0x0116, B:77:0x0125, B:79:0x012d, B:90:0x0147, B:92:0x014c, B:97:0x0160, B:99:0x0168, B:100:0x016f, B:18:0x0036, B:21:0x003f, B:23:0x0049, B:25:0x0051, B:26:0x0059, B:27:0x005e, B:29:0x0068, B:30:0x006d, B:34:0x007b, B:36:0x0088, B:41:0x0096, B:42:0x009c, B:44:0x00a6, B:47:0x00b5, B:51:0x00c5, B:55:0x00d4, B:57:0x00dc, B:54:0x00ce, B:50:0x00bd, B:46:0x00b0, B:61:0x00e6, B:64:0x00ef, B:65:0x00f3, B:67:0x00fd), top: B:104:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0137  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        int g(int r7, int r8) {
            /*
                Method dump skipped, instruction units count: 379
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: luaj.lib.StringLib.b.g(int, int):int");
        }

        int h(int i, int i2) {
            int iD = d(i2);
            int i3 = this.f490g[iD];
            if (this.f485b.s1() - i < i3) {
                return -1;
            }
            LuaString luaString = this.f485b;
            if (LuaString.W2(luaString, this.f489f[iD], luaString, i, i3)) {
                return i + i3;
            }
            return -1;
        }

        int j(int i, int i2) {
            int iG3;
            int iS1 = this.f486c.s1();
            if (i2 == iS1 || i2 + 1 == iS1) {
                LuaValue.R0("malformed pattern (missing arguments to '%b')");
            }
            int iS12 = this.f485b.s1();
            if (i >= iS12 || this.f485b.g3(i) != (iG3 = this.f486c.g3(i2))) {
                return -1;
            }
            int i3 = 1;
            int iG32 = this.f486c.g3(i2 + 1);
            while (true) {
                int i4 = i + 1;
                if (i4 >= iS12) {
                    return -1;
                }
                if (this.f485b.g3(i4) == iG32) {
                    i3--;
                    if (i3 == 0) {
                        return i + 2;
                    }
                } else if (this.f485b.g3(i4) == iG3) {
                    i3++;
                }
                i = i4;
            }
        }

        boolean k(int i, int i2, int i3) {
            boolean z;
            int i4;
            int i5 = i2 + 1;
            if (this.f486c.g3(i5) == 94) {
                i2 = i5;
                z = false;
            } else {
                z = true;
            }
            while (true) {
                int i6 = i2 + 1;
                if (i6 >= i3) {
                    return !z;
                }
                if (this.f486c.g3(i6) == 37) {
                    i2 += 2;
                    if (i(i, this.f486c.g3(i2))) {
                        return z;
                    }
                } else if (this.f486c.g3(i2 + 2) != 45 || (i4 = i2 + 3) >= i3) {
                    if (this.f486c.g3(i6) == i) {
                        return z;
                    }
                    i2 = i6;
                } else {
                    if (this.f486c.g3(i2 + 1) <= i && i <= this.f486c.g3(i4)) {
                        return z;
                    }
                    i2 = i4;
                }
            }
        }

        int l(int i, int i2, int i3) {
            int i4 = 0;
            while (true) {
                int i5 = i + i4;
                if (i5 >= this.f485b.s1() || !q(this.f485b.g3(i5), i2, i3)) {
                    break;
                }
                i4++;
            }
            while (i4 >= 0) {
                int iG = g(i + i4, i3 + 1);
                if (iG != -1) {
                    return iG;
                }
                i4--;
            }
            return -1;
        }

        int m(int i, int i2, int i3) {
            while (true) {
                int iG = g(i, i3 + 1);
                if (iG != -1) {
                    return iG;
                }
                if (i >= this.f485b.s1() || !q(this.f485b.g3(i), i2, i3)) {
                    break;
                }
                i++;
            }
            return -1;
        }

        Varargs n(boolean z, int i, int i2) {
            int i3 = this.f488e;
            if (i3 == 0 && z) {
                i3 = 1;
            }
            if (i3 == 0) {
                return LuaValue.f258f;
            }
            if (i3 == 1) {
                return o(0, i, i2);
            }
            LuaValue[] luaValueArr = new LuaValue[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                luaValueArr[i4] = o(i4, i, i2);
            }
            return LuaValue.O2(luaValueArr);
        }

        void p() {
            this.f488e = 0;
            this.f484a = 200;
        }

        boolean q(int i, int i2, int i3) {
            int iG3 = this.f486c.g3(i2);
            if (iG3 == 37) {
                return i(i, this.f486c.g3(i2 + 1));
            }
            if (iG3 != 46) {
                return iG3 != 91 ? this.f486c.g3(i2) == i : k(i, i2, i3 - 1);
            }
            return true;
        }

        int r(int i, int i2, int i3) {
            int i4 = this.f488e;
            if (i4 >= 32) {
                LuaValue.R0("too many captures");
            }
            this.f489f[i4] = i;
            this.f490g[i4] = i3;
            this.f488e = i4 + 1;
            int iG = g(i, i2);
            if (iG == -1) {
                this.f488e--;
            }
            return iG;
        }
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte f491a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final String f494d;
        final byte[] j;
        final ByteBuffer k;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f492b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f493c = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f495e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        char f496f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f497g = 0;
        int h = 0;
        int i = 0;

        public c(String str) {
            byte[] bArr = new byte[8];
            this.j = bArr;
            this.k = ByteBuffer.wrap(bArr);
            this.f494d = str;
            z1.d dVar = MainService.instance.v0;
            this.f491a = (dVar == null || !dVar.n) ? (byte) 4 : (byte) 8;
        }

        public String toString() {
            return "PackState [size_t=" + ((int) this.f491a) + ", islittle=" + this.f492b + ", maxalign=" + this.f493c + ", fmt=" + this.f494d + ", pos=" + this.f495e + ", last=" + this.f496f + ", align=" + this.f497g + ", ntoalign=" + this.h + ", size=" + this.i + "]";
        }
    }

    static final class dump extends VarArgFunction {
        dump() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            LuaFunction luaFunctionC = varargs.C(1);
            if (!(luaFunctionC instanceof LuaClosure)) {
                throw new luaj.d("unable to dump given function");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                g.b.a(((LuaClosure) luaFunctionC).R, byteArrayOutputStream, varargs.V(2, false), varargs.V(3, false));
                return LuaString.o3(byteArrayOutputStream.toByteArray());
            } catch (IOException e2) {
                return LuaValue.R0(e2.getMessage());
            }
        }
    }

    static final class find extends VarArgFunction {
        find() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            return StringLib.d3(varargs, true);
        }
    }

    static final class format extends VarArgFunction {
        format() {
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public luaj.Varargs invoke(luaj.Varargs r14) {
            /*
                Method dump skipped, instruction units count: 340
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: luaj.lib.StringLib.format.invoke(luaj.Varargs):luaj.Varargs");
        }
    }

    static final class gmatch extends VarArgFunction {
        gmatch() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            return new GMatchAux(varargs, varargs.H(1), varargs.H(2));
        }
    }

    static final class gsub extends VarArgFunction {
        gsub() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            LuaString luaStringH = varargs.H(1);
            int iS1 = luaStringH.s1();
            LuaString luaStringH2 = varargs.H(2);
            LuaValue luaValueV = varargs.v(3);
            int iY = varargs.Y(4, iS1 + 1);
            int i = 0;
            int i2 = (luaStringH2.s1() <= 0 || luaStringH2.T2(0) != 94) ? 0 : 1;
            f.a aVar = new f.a(iS1);
            b bVar = new b(varargs, luaStringH, luaStringH2);
            int i3 = 0;
            int i4 = -1;
            while (i < iY) {
                bVar.p();
                int iG = bVar.g(i3, i2);
                if (iG != -1 && iG != i4) {
                    i++;
                    bVar.b(aVar, i3, iG, luaValueV);
                    i3 = iG;
                    i4 = i3;
                } else {
                    if (i3 >= iS1) {
                        break;
                    }
                    aVar.a((byte) luaStringH.g3(i3));
                    i3++;
                }
                if (i2 != 0) {
                    break;
                }
            }
            aVar.c(luaStringH.j3(i3, iS1));
            return LuaValue.N2(aVar.l(), LuaValue.I2(i));
        }
    }

    static final class len extends OneArgFunction {
        len() {
        }

        @Override // luaj.lib.OneArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public LuaValue call(LuaValue luaValue) {
            return luaValue.G0().r1();
        }
    }

    static final class lower extends OneArgFunction {
        lower() {
        }

        @Override // luaj.lib.OneArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public LuaValue call(LuaValue luaValue) {
            return LuaValue.K2(luaValue.B0().toLowerCase(Locale.US));
        }
    }

    static final class match extends VarArgFunction {
        match() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            return StringLib.d3(varargs, false);
        }
    }

    static final class pack extends VarArgFunction {
        pack() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0036. Please report as an issue. */
        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            int i;
            boolean z;
            String str;
            long jFloatToRawIntBits;
            int iS1;
            String strE = varargs.E(1);
            c cVar = new c(strE);
            f.a aVar = new f.a();
            int length = strE.length();
            byte b2 = 0;
            int i2 = 0;
            int i3 = 1;
            while (cVar.f495e < length) {
                byte bY2 = StringLib.Y2(cVar, i2);
                int i4 = cVar.h;
                int i5 = cVar.i;
                int i6 = i2 + i4 + i5;
                if (i4 > 0) {
                    aVar.e(new byte[i4], b2, i4);
                }
                int i7 = i3 + 1;
                switch (bY2) {
                    case ModuleInfo.STATE_IDLE /* 0 */:
                    case 8:
                        i = i6;
                        i2 = i;
                        break;
                    case 1:
                    case ModuleInfo.STATE_FINISHED /* 2 */:
                        i = i6;
                        long jF = varargs.F(i7);
                        if (i5 < 8) {
                            int i8 = i5 * 8;
                            if (bY2 == 1) {
                                long j = 1 << (i8 - 1);
                                z = (-j) <= jF && jF < j;
                                str = "integer overflow";
                            } else {
                                z = ((~((1 << i8) - 1)) & jF) == 0;
                                str = "unsigned overflow";
                            }
                            x(z, i7, str);
                        }
                        StringLib.b3(cVar, aVar, jF);
                        i3 = i7;
                        i2 = i;
                        break;
                    case ModuleInfo.STATE_STOPPED /* 3 */:
                        jFloatToRawIntBits = Float.floatToRawIntBits((float) varargs.B(i7));
                        StringLib.b3(cVar, aVar, jFloatToRawIntBits);
                        i = i6;
                        i3 = i7;
                        i2 = i;
                        break;
                    case ModuleInfo.STATE_ERROR /* 4 */:
                        LuaString luaStringH = varargs.H(i7);
                        int iS12 = luaStringH.s1();
                        x(iS12 <= i5, i7, "string longer (" + iS12 + ") than given size (" + i5 + ")");
                        aVar.c(luaStringH);
                        int i9 = i5 - iS12;
                        if (i9 > 0) {
                            aVar.e(new byte[i9], b2, i9);
                        }
                        i = i6;
                        i3 = i7;
                        i2 = i;
                        break;
                    case 5:
                        LuaString luaStringH2 = varargs.H(i7);
                        iS1 = luaStringH2.s1();
                        x(i5 >= cVar.f491a || ((long) iS1) < (1 << (i5 * 8)), i7, "string length (" + iS1 + ") does not fit in given size (" + i5 + " bytes)");
                        StringLib.b3(cVar, aVar, (long) iS1);
                        aVar.c(luaStringH2);
                        i2 = i6 + iS1;
                        i3 = i7;
                        break;
                    case 6:
                        LuaString luaStringH3 = varargs.H(i7);
                        int iS13 = luaStringH3.s1();
                        x(luaStringH3.g0().indexOf(b2) == -1, i7, "string contains zeros");
                        aVar.c(luaStringH3);
                        aVar.a(b2);
                        iS1 = iS13 + 1;
                        i2 = i6 + iS1;
                        i3 = i7;
                        break;
                    case 7:
                        aVar.a(b2);
                        i = i6;
                        i2 = i;
                        break;
                    case 9:
                        jFloatToRawIntBits = Double.doubleToRawLongBits(varargs.B(i7));
                        StringLib.b3(cVar, aVar, jFloatToRawIntBits);
                        i = i6;
                        i3 = i7;
                        i2 = i;
                        break;
                    case 10:
                        LuaNumber luaNumberG = varargs.G(i7);
                        cVar.i = 8;
                        boolean z2 = luaNumberG instanceof LuaLong;
                        StringLib.b3(cVar, aVar, z2 ? luaNumberG.z2() : Double.doubleToRawLongBits(luaNumberG.x2()));
                        cVar.i = 1;
                        StringLib.b3(cVar, aVar, z2 ? 1L : 0L);
                        i = i6;
                        i3 = i7;
                        i2 = i;
                        break;
                    default:
                        i = i6;
                        i3 = i7;
                        i2 = i;
                        break;
                }
                b2 = 0;
            }
            return aVar.l();
        }
    }

    static final class packsize extends VarArgFunction {
        packsize() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            String strE = varargs.E(1);
            c cVar = new c(strE);
            int length = strE.length();
            int i = 0;
            while (cVar.f495e < length) {
                byte bY2 = StringLib.Y2(cVar, i);
                int i2 = cVar.i + cVar.h;
                x(i <= Integer.MAX_VALUE - i2, 1, "format result too large at pos " + cVar.f495e);
                i += i2;
                if (bY2 == 5 || bY2 == 6) {
                    LuaValue.k0(1, t2.f("variable-length format option '%c' at pos %d", new Object[]{Character.valueOf(cVar.f496f), Integer.valueOf(cVar.f495e)}));
                }
            }
            return LuaValue.I2(i);
        }
    }

    static final class rep extends VarArgFunction {
        rep() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            LuaString luaStringH = varargs.H(1);
            int iD = varargs.D(2);
            if (iD <= 0) {
                return LuaValue.L;
            }
            LuaString luaStringB0 = varargs.b0(3, LuaValue.L);
            int iS1 = luaStringH.s1();
            int iS12 = luaStringB0.s1();
            int i = iS1 + iS12;
            if (i < iS1 || i > Integer.MAX_VALUE / iD) {
                throw new luaj.d("resulting string too large");
            }
            byte[] bArr = new byte[(i * (iD - 1)) + iS1];
            byte[] bArr2 = luaStringH.P;
            int i2 = luaStringH.Q;
            byte[] bArr3 = luaStringB0.P;
            int i3 = luaStringB0.Q;
            int i4 = 0;
            while (true) {
                int i5 = iD - 1;
                System.arraycopy(bArr2, i2, bArr, i4, iS1);
                if (iD <= 1) {
                    return LuaString.o3(bArr);
                }
                i4 += iS1;
                if (iS12 > 0) {
                    System.arraycopy(bArr3, i3, bArr, i4, iS12);
                    i4 += iS12;
                }
                iD = i5;
            }
        }
    }

    static final class reverse extends OneArgFunction {
        reverse() {
        }

        @Override // luaj.lib.OneArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public LuaValue call(LuaValue luaValue) {
            LuaString luaStringG0 = luaValue.G0();
            int iS1 = luaStringG0.s1();
            if (iS1 == 0) {
                return LuaValue.L;
            }
            byte[] bArr = new byte[iS1];
            byte[] bArr2 = luaStringG0.P;
            int i = iS1 - 1;
            int i2 = luaStringG0.Q;
            int i3 = iS1 + i2;
            while (i2 < i3) {
                bArr[i] = bArr2[i2];
                i2++;
                i--;
            }
            return LuaString.o3(bArr);
        }
    }

    static final class sub extends VarArgFunction {
        sub() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            LuaString luaStringH = varargs.H(1);
            int iS1 = luaStringH.s1();
            int iC3 = StringLib.c3(varargs.D(2), iS1);
            int iC32 = StringLib.c3(varargs.Y(3, -1), iS1);
            if (iC3 < 1) {
                iC3 = 1;
            }
            if (iC32 <= iS1) {
                iS1 = iC32;
            }
            return iC3 <= iS1 ? luaStringH.j3(iC3 - 1, iS1) : LuaValue.L;
        }
    }

    static final class unpack extends VarArgFunction {
        unpack() {
        }

        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            LuaValue luaValueJ2;
            long jE3;
            byte b2 = 1;
            String strE = varargs.E(1);
            LuaString luaStringH = varargs.H(2);
            int iS1 = luaStringH.s1();
            char c2 = 3;
            int iC3 = StringLib.c3(varargs.Y(3, 1), iS1);
            int i = iC3 - 1;
            x(i >= 0 && i <= iS1, 3, "initial position (" + iC3 + ") out of string (length = " + iS1 + ")");
            c cVar = new c(strE);
            int length = strE.length();
            ArrayList arrayList = new ArrayList();
            while (cVar.f495e < length) {
                byte bY2 = StringLib.Y2(cVar, i);
                int i2 = cVar.h;
                int i3 = cVar.i;
                int i4 = i + i2;
                int i5 = i4 + i3;
                if (i5 > iS1) {
                    Object[] objArr = new Object[4];
                    objArr[0] = Integer.valueOf(iS1);
                    objArr[b2] = Character.valueOf(cVar.f496f);
                    objArr[2] = Integer.valueOf(i5);
                    objArr[c2] = Integer.valueOf(cVar.f495e);
                    LuaValue.k0(2, t2.f("data string too short (%d) for option '%c' (need %d) at pos %d", objArr));
                }
                switch (bY2) {
                    case 1:
                    case ModuleInfo.STATE_FINISHED /* 2 */:
                        arrayList.add(LuaLong.I2(StringLib.e3(cVar, luaStringH, i4, bY2 == b2)));
                        break;
                    case ModuleInfo.STATE_STOPPED /* 3 */:
                        luaValueJ2 = LuaDouble.J2(Float.intBitsToFloat((int) StringLib.e3(cVar, luaStringH, i4, false)));
                        arrayList.add(luaValueJ2);
                        b2 = 1;
                        break;
                    case ModuleInfo.STATE_ERROR /* 4 */:
                        luaValueJ2 = luaStringH.j3(i4, i5);
                        arrayList.add(luaValueJ2);
                        b2 = 1;
                        break;
                    case 5:
                        int iE3 = (int) StringLib.e3(cVar, luaStringH, i4, false);
                        i4 += iE3;
                        int i6 = i4 + i3;
                        x(i6 <= iS1, 2, "data string too short (" + iS1 + " but need " + i6 + ") at pos " + cVar.f495e);
                        luaValueJ2 = luaStringH.j3(i5, iE3 + i5);
                        arrayList.add(luaValueJ2);
                        b2 = 1;
                        break;
                    case 6:
                        int iC32 = luaStringH.c3((byte) 0, i4);
                        boolean z = iC32 != -1;
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = Character.valueOf(cVar.f496f);
                        objArr2[b2] = Integer.valueOf(cVar.f495e);
                        x(z, 2, t2.f("zero char not found for option '%c' at pos %d", objArr2));
                        arrayList.add(luaStringH.j3(i4, iC32));
                        i4 = iC32 + 1;
                        break;
                    case 9:
                        jE3 = StringLib.e3(cVar, luaStringH, i4, false);
                        arrayList.add(luaValueI2);
                        break;
                    case 10:
                        cVar.i = 8;
                        jE3 = StringLib.e3(cVar, luaStringH, i4, false);
                        cVar.i = b2;
                        LuaValue luaValueI2 = StringLib.e3(cVar, luaStringH, i4 + 8, false) == 1 ? LuaLong.I2(jE3) : LuaDouble.J2(Double.longBitsToDouble(jE3));
                        arrayList.add(luaValueI2);
                        break;
                }
                i = i4 + i3;
                c2 = 3;
            }
            arrayList.add(LuaValue.I2(i + b2));
            return LuaValue.O2((LuaValue[]) arrayList.toArray(new LuaValue[arrayList.size()]));
        }
    }

    static final class upper extends OneArgFunction {
        upper() {
        }

        @Override // luaj.lib.OneArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public LuaValue call(LuaValue luaValue) {
            return LuaValue.K2(luaValue.B0().toUpperCase(Locale.US));
        }
    }

    static {
        for (int i = 0; i < 128; i++) {
            char c2 = (char) i;
            byte[] bArr = U;
            byte b2 = (byte) (((c2 < ' ' || c2 == 127) ? 64 : 0) | (Character.isDigit(c2) ? 8 : 0) | (Character.isLowerCase(c2) ? 2 : 0) | (Character.isUpperCase(c2) ? 4 : 0));
            bArr[i] = b2;
            if ((c2 >= 'a' && c2 <= 'f') || ((c2 >= 'A' && c2 <= 'F') || (c2 >= '0' && c2 <= '9'))) {
                bArr[i] = (byte) (b2 | (-128));
            }
            if ((c2 >= '!' && c2 <= '/') || ((c2 >= ':' && c2 <= '@') || ((c2 >= '[' && c2 <= '`') || (c2 >= '{' && c2 <= '~')))) {
                bArr[i] = (byte) (bArr[i] | 16);
            }
            byte b3 = bArr[i];
            if ((b3 & 6) != 0) {
                bArr[i] = (byte) (b3 | 1);
            }
        }
        byte[] bArr2 = U;
        bArr2[32] = 32;
        bArr2[13] = (byte) (bArr2[13] | 32);
        bArr2[10] = (byte) (bArr2[10] | 32);
        bArr2[9] = (byte) (bArr2[9] | 32);
        bArr2[11] = (byte) (bArr2[11] | 32);
        bArr2[12] = (byte) (bArr2[12] | 32);
    }

    static void X2(f.a aVar, LuaString luaString) {
        aVar.a((byte) 34);
        int iS1 = luaString.s1();
        for (int i = 0; i < iS1; i++) {
            int iG3 = luaString.g3(i);
            if (iG3 == 10 || iG3 == 34 || iG3 == 92) {
                aVar.a((byte) 92);
            } else {
                if (iG3 <= 31 || iG3 == 127) {
                    aVar.a((byte) 92);
                    int i2 = i + 1;
                    if (i2 == iS1 || luaString.g3(i2) < 48 || luaString.g3(i2) > 57) {
                        aVar.b(Integer.toString(iG3));
                    } else {
                        aVar.a((byte) 48);
                        aVar.a((byte) ((char) ((iG3 / 10) + 48)));
                        iG3 = (char) ((iG3 % 10) + 48);
                    }
                }
            }
            aVar.a((byte) iG3);
        }
        aVar.a((byte) 34);
    }

    static byte Y2(c cVar, int i) {
        byte bA3 = a3(cVar);
        int i2 = cVar.f497g;
        if (bA3 == 8) {
            if (cVar.f494d.length() <= cVar.f495e) {
                LuaValue.k0(1, "no next option for option 'X' at pos " + cVar.f495e);
            }
            if (a3(cVar) == 4 || (i2 = cVar.f497g) == 0) {
                LuaValue.k0(1, t2.f("invalid next option '%c' for option 'X' at pos %d", new Object[]{Character.valueOf(cVar.f496f), Integer.valueOf(cVar.f495e)}));
            }
            cVar.i = 0;
        }
        if (i2 <= 1 || bA3 == 4) {
            cVar.h = 0;
        } else {
            int i3 = cVar.f493c;
            if (i2 > i3) {
                cVar.f497g = i3;
                i2 = i3;
            }
            int i4 = i2 - 1;
            if ((i2 & i4) != 0) {
                LuaValue.k0(1, t2.f("format option '%c' asks for alignment not power of 2 at pos %d", new Object[]{Character.valueOf(cVar.f496f), Integer.valueOf(cVar.f495e)}));
            }
            cVar.h = (i2 - (i & i4)) & i4;
        }
        return bA3;
    }

    static int Z2(c cVar, int i, boolean z) {
        char cCharAt;
        String str = cVar.f494d;
        int length = str.length();
        int i2 = cVar.f495e;
        if (i2 < length && (cCharAt = str.charAt(i2)) <= '9' && cCharAt >= '0') {
            i = 0;
            do {
                i = (i * 10) + (cCharAt - '0');
                i2++;
                if (i2 >= length || (cCharAt = str.charAt(i2)) > '9' || cCharAt < '0') {
                    break;
                }
            } while (i <= 214748363);
            cVar.f495e = i2;
        }
        if (z && (i > 8 || i <= 0)) {
            LuaValue.R0(t2.f("integral size (%d) out of limits [1,%d] at pos %d", new Object[]{Integer.valueOf(i), 8, Integer.valueOf(cVar.f495e)}));
        }
        return i;
    }

    static byte a3(c cVar) {
        String str = cVar.f494d;
        int i = cVar.f495e;
        cVar.f495e = i + 1;
        char cCharAt = str.charAt(i);
        cVar.f496f = cCharAt;
        try {
            switch (cCharAt) {
                case ' ':
                    break;
                case '!':
                    cVar.f493c = Z2(cVar, cVar.f491a, true);
                    break;
                case '<':
                case '=':
                    cVar.f492b = true;
                    break;
                case '>':
                    cVar.f492b = false;
                    break;
                case 'B':
                    cVar.i = 1;
                    cVar.f497g = 1;
                    return (byte) 2;
                case 'H':
                    cVar.i = 2;
                    cVar.f497g = cCharAt != 'c' ? 2 : 1;
                    return (byte) 2;
                case 'I':
                    int iZ2 = Z2(cVar, 4, true);
                    cVar.i = iZ2;
                    if (cCharAt == 'c') {
                        i = 1;
                    } else if (iZ2 < 8) {
                        i = iZ2;
                    }
                    cVar.f497g = i;
                    return (byte) 2;
                case 'J':
                    cVar.i = 8;
                    cVar.f497g = cCharAt == 'c' ? 1 : 4;
                    return (byte) 2;
                case 'L':
                    cVar.i = 8;
                    cVar.f497g = cCharAt == 'c' ? 1 : 4;
                    return (byte) 2;
                case 'T':
                    byte b2 = cVar.f491a;
                    cVar.i = b2;
                    if (cCharAt == 'c') {
                        i = 1;
                    } else if (b2 < 8) {
                        i = b2;
                    }
                    cVar.f497g = i;
                    return (byte) 2;
                case 'X':
                    cVar.i = 0;
                    cVar.f497g = cCharAt != 'c' ? 0 : 1;
                    return (byte) 8;
                case 'b':
                    cVar.i = 1;
                    cVar.f497g = 1;
                    return (byte) 1;
                case 'c':
                    int iZ22 = Z2(cVar, -1, false);
                    if (iZ22 == -1) {
                        LuaValue.R0("missing size for format option 'c' at pos " + cVar.f495e);
                    }
                    cVar.i = iZ22;
                    cVar.f497g = cCharAt != 'c' ? iZ22 >= 8 ? 4 : iZ22 : 1;
                    return (byte) 4;
                case 'd':
                    cVar.i = 8;
                    cVar.f497g = cCharAt == 'c' ? 1 : 4;
                    return (byte) 9;
                case 'f':
                    cVar.i = 4;
                    cVar.f497g = cCharAt == 'c' ? 1 : 4;
                    return (byte) 3;
                case 'h':
                    cVar.i = 2;
                    cVar.f497g = cCharAt == 'c' ? 1 : 2;
                    return (byte) 1;
                case 'i':
                    int iZ23 = Z2(cVar, 4, true);
                    cVar.i = iZ23;
                    if (cCharAt == 'c') {
                        i = 1;
                    } else if (iZ23 < 8) {
                        i = iZ23;
                    }
                    cVar.f497g = i;
                    return (byte) 1;
                case 'j':
                    cVar.i = 8;
                    cVar.f497g = cCharAt == 'c' ? 1 : 4;
                    return (byte) 1;
                case 'l':
                    cVar.i = 8;
                    cVar.f497g = cCharAt == 'c' ? 1 : 4;
                    return (byte) 1;
                case 'n':
                    cVar.i = 9;
                    cVar.f497g = cCharAt == 'c' ? 1 : 4;
                    return (byte) 10;
                case 's':
                    int iZ24 = Z2(cVar, cVar.f491a, true);
                    cVar.i = iZ24;
                    if (cCharAt == 'c') {
                        i = 1;
                    } else if (iZ24 < 8) {
                        i = iZ24;
                    }
                    cVar.f497g = i;
                    return (byte) 5;
                case 'x':
                    cVar.i = 1;
                    cVar.f497g = 1;
                    return (byte) 7;
                case 'z':
                    cVar.i = 0;
                    cVar.f497g = cCharAt != 'c' ? 0 : 1;
                    return (byte) 6;
                default:
                    LuaValue.R0(t2.f("invalid format option '%c' at pos %d", new Object[]{Character.valueOf(cCharAt), Integer.valueOf(cVar.f495e)}));
                    break;
            }
            cVar.i = 0;
            cVar.f497g = cCharAt != 'c' ? 0 : 1;
            return (byte) 0;
        } catch (Throwable th) {
            cVar.i = 0;
            if (cCharAt == 'c') {
                i = 1;
            } else if (0 < 8) {
                i = 0;
            }
            cVar.f497g = i;
            throw th;
        }
    }

    static void b3(c cVar, f.a aVar, long j) {
        cVar.k.order(cVar.f492b ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN).putLong(0, j);
        aVar.e(cVar.j, cVar.f492b ? 0 : 8 - cVar.i, cVar.i);
    }

    static int c3(int i, int i2) {
        return i >= 0 ? i : i2 + i + 1;
    }

    static Varargs d3(Varargs varargs, boolean z) {
        boolean z2;
        int i;
        LuaString luaStringH = varargs.H(1);
        LuaString luaStringH2 = varargs.H(2);
        int iS1 = luaStringH.s1();
        int iC3 = c3(varargs.Y(3, 1), iS1);
        if (iC3 < 1) {
            iC3 = 1;
        } else if (iC3 > iS1 + 1) {
            return LuaValue.f255c;
        }
        int i2 = iC3 - 1;
        if (z && (varargs.v(4).w2() || luaStringH2.e3(T) == -1)) {
            if (luaStringH.d3(luaStringH2, i2) != -1) {
                return LuaValue.N2(LuaValue.I2(r8 + 1), LuaValue.I2(r8 + luaStringH2.s1()));
            }
        } else {
            b bVar = new b(varargs, luaStringH, luaStringH2);
            if (luaStringH2.s1() <= 0 || luaStringH2.g3(0) != 94) {
                z2 = false;
                i = 0;
            } else {
                z2 = true;
                i = 1;
            }
            while (true) {
                bVar.p();
                int iG = bVar.g(i2, i);
                if (iG != -1) {
                    return z ? LuaValue.M2(LuaValue.I2(i2 + 1), LuaValue.I2(iG), bVar.n(false, i2, iG)) : bVar.n(true, i2, iG);
                }
                int i3 = i2 + 1;
                if (i2 >= iS1 || z2) {
                    break;
                }
                i2 = i3;
            }
        }
        return LuaValue.f255c;
    }

    static long e3(c cVar, LuaString luaString, int i, boolean z) {
        int i2;
        int i3 = cVar.i;
        if (i3 == 1) {
            long j = luaString.P[luaString.Q + i];
            return !z ? j & 255 : j;
        }
        byte[] bArr = cVar.j;
        if (i3 < 8) {
            if (!cVar.f492b) {
                i2 = 8 - i3;
                int i4 = i2;
                while (true) {
                    i4--;
                    if (i4 < 0) {
                        break;
                    }
                    bArr[i4] = 0;
                }
            } else {
                int i5 = i3 - 1;
                while (true) {
                    i5++;
                    if (i5 >= 8) {
                        break;
                    }
                    bArr[i5] = 0;
                }
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        luaString.U2(i, bArr, i2, i3);
        long j2 = cVar.k.order(cVar.f492b ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN).getLong(0);
        if (i3 >= 8 || !z) {
            return j2;
        }
        long j3 = 1 << ((i3 * 8) - 1);
        return (j2 ^ j3) - j3;
    }

    @Override // luaj.lib.TwoArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        LuaTable luaTable = new LuaTable();
        luaTable.i2("byte", new _byte());
        luaTable.i2("char", new _char());
        luaTable.i2("dump", new dump());
        luaTable.i2("find", new find());
        luaTable.i2("format", new format());
        luaTable.i2("gmatch", new gmatch());
        luaTable.i2("gsub", new gsub());
        luaTable.i2("len", new len());
        luaTable.i2("lower", new lower());
        luaTable.i2("match", new match());
        luaTable.i2("pack", new pack());
        luaTable.i2("packsize", new packsize());
        luaTable.i2("rep", new rep());
        luaTable.i2("reverse", new reverse());
        luaTable.i2("sub", new sub());
        luaTable.i2("unpack", new unpack());
        luaTable.i2("upper", new upper());
        luaValue2.i2("string", luaTable);
        if (!luaValue2.T0("package").l1()) {
            luaValue2.T0("package").T0("loaded").i2("string", luaTable);
        }
        if (LuaString.U == null) {
            LuaString.U = LuaValue.u2(new LuaValue[]{LuaValue.l, luaTable});
        }
        return luaTable;
    }
}
