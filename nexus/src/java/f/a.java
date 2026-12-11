package f;

import luaj.LuaString;
import luaj.LuaValue;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f87e = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f88a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f89b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LuaValue f91d;

    public a() {
        this(64);
    }

    private final void i(int i, int i2) {
        byte[] bArr = this.f88a;
        if (i != bArr.length) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, this.f90c, bArr2, i2, this.f89b);
            this.f88a = bArr2;
            this.f90c = i2;
        }
    }

    public final a a(byte b2) {
        h(0, 1);
        byte[] bArr = this.f88a;
        int i = this.f90c;
        int i2 = this.f89b;
        this.f89b = i2 + 1;
        bArr[i + i2] = b2;
        return this;
    }

    public final a b(String str) {
        byte[] bytes = str.getBytes();
        return e(bytes, 0, bytes.length);
    }

    public final a c(LuaString luaString) {
        int i = luaString.R;
        h(0, i);
        luaString.U2(0, this.f88a, this.f90c + this.f89b, i);
        this.f89b += i;
        return this;
    }

    public final a d(LuaValue luaValue) {
        c(luaValue.q2());
        return this;
    }

    public final a e(byte[] bArr, int i, int i2) {
        h(0, i2);
        System.arraycopy(bArr, i, this.f88a, this.f90c + this.f89b, i2);
        this.f89b += i2;
        return this;
    }

    public final a f(int i) {
        int i2;
        int i3;
        if (i < 0 || i > 1114111) {
            throw new IllegalArgumentException("Code point (" + i + ") out of range [0; 1114111]");
        }
        if (i <= 127) {
            i2 = 1;
            i3 = 0;
        } else if (i <= 2047) {
            i2 = 2;
            i3 = 192;
        } else if (i <= 65535) {
            i2 = 3;
            i3 = 224;
        } else {
            i2 = 4;
            i3 = 240;
        }
        h(0, i2);
        int i4 = this.f90c + this.f89b;
        byte[] bArr = this.f88a;
        for (int i5 = i2 - 1; i5 > 0; i5--) {
            bArr[i4 + i5] = (byte) ((i & 63) | 128);
            i >>= 6;
        }
        bArr[i4] = (byte) (i | i3);
        this.f89b += i2;
        return this;
    }

    public a g(LuaValue luaValue) {
        return j(luaValue.K0(m()));
    }

    public final void h(int i, int i2) {
        LuaValue luaValue = this.f91d;
        if (luaValue != null) {
            LuaString luaStringQ2 = luaValue.q2();
            this.f91d = null;
            int i3 = luaStringQ2.R;
            this.f89b = i3;
            this.f90c = i;
            byte[] bArr = new byte[i + i3 + i2];
            this.f88a = bArr;
            System.arraycopy(luaStringQ2.P, luaStringQ2.Q, bArr, i, i3);
            return;
        }
        int i4 = this.f90c;
        int i5 = this.f89b;
        if (i4 + i5 + i2 > this.f88a.length || i4 < i) {
            int i6 = i + i5 + i2;
            if (i6 < 32) {
                i6 = 32;
            } else if (i6 < i5 * 2) {
                i6 = i5 * 2;
            }
            i(i6, i == 0 ? 0 : (i6 - i5) - i2);
        }
    }

    public a j(LuaValue luaValue) {
        this.f88a = f87e;
        this.f89b = 0;
        this.f90c = 0;
        this.f91d = luaValue;
        return this;
    }

    public String k() {
        return m().g0();
    }

    public final LuaString l() {
        i(this.f89b, 0);
        return LuaString.L2(this.f88a, this.f90c, this.f89b);
    }

    public LuaValue m() {
        LuaValue luaValue = this.f91d;
        return luaValue != null ? luaValue : l();
    }

    public String toString() {
        return k();
    }

    public a(int i) {
        this.f88a = new byte[i];
        this.f89b = 0;
        this.f90c = 0;
        this.f91d = null;
    }

    public a(LuaValue luaValue) {
        this.f88a = f87e;
        this.f90c = 0;
        this.f89b = 0;
        this.f91d = luaValue;
    }
}
