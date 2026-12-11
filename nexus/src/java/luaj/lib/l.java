package luaj.lib;

import luaj.Buffer;
import luaj.LuaString;
import luaj.LuaValue;
import luaj.Varargs;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final LuaString f517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LuaString f518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Varargs f519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f520e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f521f = new int[32];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f522g = new int[32];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f516a = 200;

    l(Varargs varargs, LuaString luaString, LuaString luaString2) {
        this.f517b = luaString;
        this.f518c = luaString2;
        this.f519d = varargs;
    }

    void a() {
        this.f520e = 0;
        this.f516a = 200;
    }

    private void a(Buffer buffer, LuaString luaString, int i, int i2) {
        String str;
        int iS1 = luaString.s1();
        int i3 = 0;
        while (i3 < iS1) {
            byte bG3 = (byte) luaString.g3(i3);
            if (bG3 != 37) {
                buffer.a(bG3);
            } else {
                int i4 = i3 + 1;
                byte bG32 = (byte) (i4 < iS1 ? luaString.g3(i4) : 0);
                if (!Character.isDigit((char) bG32)) {
                    if (bG32 != 37) {
                        StringBuilder sb = new StringBuilder("invalid use of '%' in replacement string: after '%' must be '0'-'9' or '%', but found ");
                        if (i4 < iS1) {
                            str = "symbol '" + ((char) bG32) + "' with code " + ((int) bG32) + " at pos " + (i4 + 1);
                        } else {
                            str = "end of string";
                        }
                        LuaValue.R0(sb.append(str).toString());
                    }
                    buffer.a(bG32);
                    i3 = i4;
                } else if (bG32 == 48) {
                    buffer.a(this.f517b.j3(i, i2));
                    i3 = i4;
                } else {
                    buffer.a(f(bG32 - 49, i, i2).q2());
                    i3 = i4;
                }
            }
            i3++;
        }
    }

    public void a(Buffer buffer, int i, int i2, LuaValue luaValue) {
        LuaValue luaValueU0;
        switch (luaValue.C2()) {
            case ModuleInfo.STATE_STOPPED /* 3 */:
            case ModuleInfo.STATE_ERROR /* 4 */:
                a(buffer, luaValue.q2(), i, i2);
                return;
            case 5:
                luaValueU0 = luaValue.U0(f(0, i, i2));
                break;
            case 6:
                luaValueU0 = luaValue.invoke(a(true, i, i2)).w();
                break;
            default:
                LuaValue.R0("bad argument: string/function/table expected");
                return;
        }
        if (!luaValueU0.w2()) {
            luaValueU0 = this.f517b.j3(i, i2);
        } else if (!luaValueU0.n1()) {
            LuaValue.R0("invalid replacement value (a " + luaValueU0.D2() + ')');
        }
        buffer.a(luaValueU0.q2());
    }

    Varargs a(boolean z, int i, int i2) {
        int i3 = (this.f520e == 0 && z) ? 1 : this.f520e;
        switch (i3) {
            case ModuleInfo.STATE_IDLE /* 0 */:
                return null;
            case 1:
                return f(0, i, i2);
            default:
                LuaValue[] luaValueArr = new LuaValue[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    luaValueArr[i4] = f(i4, i, i2);
                }
                return LuaValue.O2(luaValueArr);
        }
    }

    private LuaValue f(int i, int i2, int i3) {
        if (i >= this.f520e) {
            if (i == 0) {
                return this.f517b.j3(i2, i3);
            }
            return LuaValue.R0("invalid capture index %" + (i + 1));
        }
        int i4 = this.f522g[i];
        if (i4 == -1) {
            return LuaValue.R0("unfinished capture");
        }
        if (i4 == -2) {
            return StringLib.I2(this.f521f[i] + 1);
        }
        int i5 = this.f521f[i];
        return this.f517b.j3(i5, i4 + i5);
    }

    private int b(int i) {
        int i2 = i - 49;
        if (i2 < 0 || i2 >= this.f520e || this.f522g[i2] == -1) {
            LuaValue.R0("invalid capture index %" + (i2 + 1));
        }
        return i2;
    }

    private int b() {
        for (int i = this.f520e - 1; i >= 0; i--) {
            if (this.f522g[i] == -1) {
                return i;
            }
        }
        LuaValue.R0("invalid pattern capture");
        return 0;
    }

    int a(int i) {
        int i2 = i + 1;
        switch (this.f518c.g3(i)) {
            case 37:
                if (i2 == this.f518c.s1()) {
                    LuaValue.R0("malformed pattern (ends with '%')");
                }
                return i2 + 1;
            case 91:
                if (i2 != this.f518c.s1() && this.f518c.g3(i2) == 94) {
                    i2++;
                }
                while (true) {
                    if (i2 == this.f518c.s1()) {
                        LuaValue.R0("malformed pattern (missing ']')");
                    }
                    int i3 = i2 + 1;
                    i2 = (this.f518c.g3(i2) != 37 || i3 >= this.f518c.s1()) ? i3 : i3 + 1;
                    if (i2 != this.f518c.s1() && this.f518c.g3(i2) == 93) {
                        return i2 + 1;
                    }
                }
                break;
            default:
                return i2;
        }
    }

    static boolean a(int i, int i2) {
        boolean z;
        char lowerCase = Character.toLowerCase((char) i2);
        byte b2 = StringLib.U[i];
        switch (lowerCase) {
            case 'a':
                z = (b2 & 1) != 0;
                break;
            case 'b':
            case 'e':
            case 'f':
            case 'h':
            case 'i':
            case 'j':
            case 'k':
            case 'm':
            case 'n':
            case 'o':
            case 'q':
            case 'r':
            case 't':
            case 'v':
            case 'y':
            default:
                return i2 == i;
            case 'c':
                z = (b2 & 64) != 0;
                break;
            case 'd':
                z = (b2 & 8) != 0;
                break;
            case 'g':
                z = (b2 & 25) != 0;
                break;
            case 'l':
                z = (b2 & 2) != 0;
                break;
            case 'p':
                z = (b2 & 16) != 0;
                break;
            case 's':
                z = (b2 & 32) != 0;
                break;
            case 'u':
                z = (b2 & 4) != 0;
                break;
            case 'w':
                z = (b2 & 9) != 0;
                break;
            case 'x':
                z = (b2 & (-128)) != 0;
                break;
            case 'z':
                z = i == 0;
                break;
        }
        return lowerCase == i2 ? z : !z;
    }

    boolean a(int i, int i2, int i3) {
        boolean z;
        if (this.f518c.g3(i2 + 1) == 94) {
            i2++;
            z = false;
        } else {
            z = true;
        }
        while (true) {
            i2++;
            if (i2 >= i3) {
                return !z;
            }
            if (this.f518c.g3(i2) == 37) {
                i2++;
                if (a(i, this.f518c.g3(i2))) {
                    return z;
                }
            } else if (this.f518c.g3(i2 + 1) == 45 && i2 + 2 < i3) {
                i2 += 2;
                if (this.f518c.g3(i2 - 2) <= i && i <= this.f518c.g3(i2)) {
                    return z;
                }
            } else if (this.f518c.g3(i2) == i) {
                return z;
            }
        }
    }

    boolean b(int i, int i2, int i3) {
        switch (this.f518c.g3(i2)) {
            case 37:
                break;
            case 46:
                break;
            case 91:
                break;
            default:
                if (this.f518c.g3(i2) == i) {
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x014d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x018b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035 A[Catch: all -> 0x01ac, TryCatch #0 {all -> 0x01ac, blocks: (B:6:0x0010, B:10:0x0020, B:11:0x0026, B:12:0x0029, B:14:0x0035, B:17:0x0043, B:19:0x004b, B:84:0x016c, B:88:0x017f, B:92:0x018f, B:94:0x019b, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:31:0x0080, B:34:0x008d, B:37:0x009a, B:39:0x00a2, B:40:0x00a7, B:41:0x00af, B:42:0x00b2, B:44:0x00c1, B:71:0x0135, B:48:0x00d1, B:53:0x00e5, B:55:0x00ed, B:58:0x00fc, B:61:0x0103, B:64:0x010c, B:66:0x0114, B:70:0x012e, B:69:0x0124, B:57:0x00f7, B:74:0x0145, B:76:0x014d), top: B:100:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[Catch: all -> 0x01ac, TRY_LEAVE, TryCatch #0 {all -> 0x01ac, blocks: (B:6:0x0010, B:10:0x0020, B:11:0x0026, B:12:0x0029, B:14:0x0035, B:17:0x0043, B:19:0x004b, B:84:0x016c, B:88:0x017f, B:92:0x018f, B:94:0x019b, B:24:0x005f, B:26:0x0067, B:28:0x0071, B:31:0x0080, B:34:0x008d, B:37:0x009a, B:39:0x00a2, B:40:0x00a7, B:41:0x00af, B:42:0x00b2, B:44:0x00c1, B:71:0x0135, B:48:0x00d1, B:53:0x00e5, B:55:0x00ed, B:58:0x00fc, B:61:0x0103, B:64:0x010c, B:66:0x0114, B:70:0x012e, B:69:0x0124, B:57:0x00f7, B:74:0x0145, B:76:0x014d), top: B:100:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int b(int r8, int r9) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: luaj.lib.l.b(int, int):int");
    }

    int c(int i, int i2, int i3) {
        int i4;
        int i5 = 0;
        while (true) {
            if (i + i5 >= this.f517b.s1()) {
                i4 = i5;
                break;
            }
            if (!b(this.f517b.g3(i + i5), i2, i3)) {
                i4 = i5;
                break;
            }
            i5++;
        }
        while (i4 >= 0) {
            int iB = b(i + i4, i3 + 1);
            if (iB == -1) {
                i4--;
            } else {
                return iB;
            }
        }
        return -1;
    }

    int d(int i, int i2, int i3) {
        while (true) {
            int iB = b(i, i3 + 1);
            if (iB == -1) {
                if (i >= this.f517b.s1() || !b(this.f517b.g3(i), i2, i3)) {
                    break;
                }
                i++;
            } else {
                return iB;
            }
        }
        return -1;
    }

    int e(int i, int i2, int i3) {
        int i4 = this.f520e;
        if (i4 >= 32) {
            LuaValue.R0("too many captures");
        }
        this.f521f[i4] = i;
        this.f522g[i4] = i3;
        this.f520e = i4 + 1;
        int iB = b(i, i2);
        if (iB == -1) {
            this.f520e--;
        }
        return iB;
    }

    int c(int i, int i2) {
        int iB = b();
        this.f522g[iB] = i - this.f521f[iB];
        int iB2 = b(i, i2);
        if (iB2 == -1) {
            this.f522g[iB] = -1;
        }
        return iB2;
    }

    int d(int i, int i2) {
        int iB = b(i2);
        int i3 = this.f522g[iB];
        if (this.f517b.s1() - i < i3 || !LuaString.W2(this.f517b, this.f521f[iB], this.f517b, i, i3)) {
            return -1;
        }
        return i + i3;
    }

    int e(int i, int i2) {
        int iG3;
        int iS1 = this.f518c.s1();
        if (i2 == iS1 || i2 + 1 == iS1) {
            LuaValue.R0("malformed pattern (missing arguments to '%b')");
        }
        int iS12 = this.f517b.s1();
        if (i >= iS12 || this.f517b.g3(i) != (iG3 = this.f518c.g3(i2))) {
            return -1;
        }
        int iG32 = this.f518c.g3(i2 + 1);
        int i3 = 1;
        while (true) {
            i++;
            if (i >= iS12) {
                return -1;
            }
            if (this.f517b.g3(i) == iG32) {
                i3--;
                if (i3 == 0) {
                    return i + 1;
                }
            } else if (this.f517b.g3(i) == iG3) {
                i3++;
            }
        }
    }
}
