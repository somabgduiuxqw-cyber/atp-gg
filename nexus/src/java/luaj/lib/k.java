package luaj.lib;

import android.ext.e1;
import java.util.Locale;
import luaj.Buffer;
import luaj.LuaString;
import luaj.LuaValue;
import luaj.Varargs;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f515g;
    private boolean h;
    private boolean i;
    private int j;

    public k(Varargs varargs, LuaString luaString, int i) {
        int i2;
        int iS1 = luaString.s1();
        boolean z = true;
        int iG3 = 0;
        int i3 = i;
        while (z) {
            if (i3 < iS1) {
                iG3 = luaString.g3(i3);
                i3++;
            } else {
                iG3 = 0;
            }
            switch (iG3) {
                case 32:
                    this.h = true;
                    break;
                case 35:
                    this.i = true;
                    break;
                case 43:
                    this.f515g = true;
                    break;
                case 45:
                    this.f513e = true;
                    break;
                case 48:
                    this.f514f = true;
                    break;
                default:
                    z = false;
                    break;
            }
        }
        if (i3 - i > 5) {
            LuaValue.R0("invalid format (repeated flags)");
        }
        this.j = -1;
        if (Character.isDigit((char) iG3)) {
            this.j = iG3 - 48;
            if (i3 < iS1) {
                i2 = i3 + 1;
                iG3 = luaString.g3(i3);
            } else {
                iG3 = 0;
                i2 = i3;
            }
            if (Character.isDigit((char) iG3)) {
                this.j = (iG3 - 48) + (this.j * 10);
                if (i2 < iS1) {
                    iG3 = luaString.g3(i2);
                    i2++;
                } else {
                    iG3 = 0;
                }
            }
        } else {
            i2 = i3;
        }
        this.f509a = -1;
        if (iG3 == 46) {
            if (i2 < iS1) {
                iG3 = luaString.g3(i2);
                i2++;
            } else {
                iG3 = 0;
            }
            if (Character.isDigit((char) iG3)) {
                this.f509a = iG3 - 48;
                if (i2 < iS1) {
                    iG3 = luaString.g3(i2);
                    i2++;
                } else {
                    iG3 = 0;
                }
                if (Character.isDigit((char) iG3)) {
                    this.f509a = (iG3 - 48) + (this.f509a * 10);
                    if (i2 < iS1) {
                        iG3 = luaString.g3(i2);
                        i2++;
                    } else {
                        iG3 = 0;
                    }
                }
            }
        }
        if (Character.isDigit((char) iG3)) {
            LuaValue.R0("invalid format (width or precision too long) at pos " + i2);
        }
        this.f514f = (this.f513e ? false : true) & this.f514f;
        this.f510b = iG3;
        this.f511c = i2 - i;
        this.f512d = luaString.j3(i - 1, i2).g0();
    }

    public void a(Buffer buffer, byte b2) {
        buffer.a(b2);
    }

    public void a(Buffer buffer, long j) {
        String string;
        int i;
        int i2;
        int i3;
        if (j == 0 && this.f509a == 0) {
            string = "";
        } else {
            switch (this.f510b) {
                case 88:
                case 120:
                    string = Long.toHexString(j);
                    break;
                case 111:
                    string = Long.toOctalString(j);
                    break;
                case 117:
                    if (j >= 0) {
                        string = Long.toString(j);
                    } else {
                        long j2 = (j >>> 1) / 5;
                        string = String.valueOf(Long.toString(j2)) + (j - (10 * j2));
                    }
                    break;
                default:
                    string = Long.toString(j);
                    break;
            }
            if (this.f510b == 88) {
                string = string.toUpperCase(Locale.US);
            }
        }
        int length = string.length();
        if (j < 0) {
            i2 = length - 1;
            i = length;
        } else if (this.f515g || this.h) {
            i = length + 1;
            i2 = length;
        } else {
            i2 = length;
            i = length;
        }
        if (this.f509a > i2) {
            i3 = this.f509a - i2;
        } else {
            i3 = (this.f509a == -1 && this.f514f && this.j > i) ? this.j - i : 0;
        }
        int i4 = i + i3;
        int i5 = this.j > i4 ? this.j - i4 : 0;
        if (!this.f513e) {
            a(buffer, ' ', i5);
        }
        if (j < 0) {
            if (i3 > 0) {
                buffer.a((byte) 45);
                string = string.substring(1);
            }
        } else if (this.f515g) {
            buffer.a((byte) 43);
        } else if (this.h) {
            buffer.a((byte) 32);
        }
        if (i3 > 0) {
            a(buffer, '0', i3);
        }
        buffer.a(string);
        if (this.f513e) {
            a(buffer, ' ', i5);
        }
    }

    public void a(Buffer buffer, double d2) {
        String strValueOf = null;
        if (Double.isNaN(d2)) {
            strValueOf = "nan";
        } else if (Double.isInfinite(d2)) {
            strValueOf = d2 < 0.0d ? "-inf" : "inf";
        }
        if (strValueOf != null) {
            if (this.f510b < 97) {
                strValueOf = strValueOf.toUpperCase(Locale.US);
            }
        } else {
            try {
                strValueOf = String.format(Locale.US, this.f512d, Double.valueOf(d2));
            } catch (Throwable th) {
                e1.g("Failed format double " + d2 + " with '" + this.f512d + '\'', th);
                strValueOf = String.valueOf(d2);
            }
        }
        buffer.a(strValueOf);
    }

    public void a(Buffer buffer, LuaString luaString) {
        int iS1 = luaString.s1();
        int i = this.j;
        int i2 = this.f509a;
        if (i2 == -1) {
            i2 = iS1;
        }
        if (iS1 > i2) {
            iS1 = i2;
        }
        if (iS1 < i && !this.f513e) {
            byte b2 = (byte) (this.f514f ? 48 : 32);
            for (int i3 = i - iS1; i3 > 0; i3--) {
                buffer.a(b2);
            }
        }
        buffer.a(luaString.P, luaString.Q, iS1);
        if (iS1 < i && this.f513e) {
            byte b3 = (byte) (this.f514f ? 48 : 32);
            for (int i4 = i - iS1; i4 > 0; i4--) {
                buffer.a(b3);
            }
        }
    }

    public static final void a(Buffer buffer, char c2, int i) {
        byte b2 = (byte) c2;
        while (true) {
            int i2 = i - 1;
            if (i > 0) {
                buffer.a(b2);
                i = i2;
            } else {
                return;
            }
        }
    }
}
