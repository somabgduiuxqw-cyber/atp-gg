package luaj;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class Buffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f222a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LuaValue f226e;

    public Buffer() {
        this(64);
    }

    public Buffer(int i) {
        this.f223b = new byte[i];
        this.f224c = 0;
        this.f225d = 0;
        this.f226e = null;
    }

    public Buffer(LuaValue luaValue) {
        this.f223b = f222a;
        this.f225d = 0;
        this.f224c = 0;
        this.f226e = luaValue;
    }

    public LuaValue a() {
        return this.f226e != null ? this.f226e : b();
    }

    public Buffer call(LuaValue luaValue) {
        this.f223b = f222a;
        this.f224c = 0;
        this.f225d = 0;
        this.f226e = luaValue;
        return this;
    }

    public final LuaString b() {
        b(this.f224c, 0);
        return LuaValue.L2(this.f223b, this.f225d, this.f224c);
    }

    public String c() {
        return a().g0();
    }

    public String toString() {
        return c();
    }

    public final Buffer a(byte b2) {
        a(0, 1);
        byte[] bArr = this.f223b;
        int i = this.f225d;
        int i2 = this.f224c;
        this.f224c = i2 + 1;
        bArr[i + i2] = b2;
        return this;
    }

    public final Buffer a(int i) {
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
        a(0, i2);
        int i4 = this.f224c + this.f225d;
        byte[] bArr = this.f223b;
        for (int i5 = i2 - 1; i5 > 0; i5--) {
            bArr[i4 + i5] = (byte) ((i & 63) | 128);
            i >>= 6;
        }
        bArr[i4] = (byte) (i3 | i);
        this.f224c += i2;
        return this;
    }

    public final Buffer b(LuaValue luaValue) {
        a(luaValue.q2());
        return this;
    }

    public final Buffer a(LuaString luaString) {
        int i = luaString.R;
        a(0, i);
        luaString.U2(0, this.f223b, this.f225d + this.f224c, i);
        this.f224c = i + this.f224c;
        return this;
    }

    public final Buffer a(String str) {
        byte[] bytes = str.getBytes();
        return a(bytes, 0, bytes.length);
    }

    public final Buffer a(byte[] bArr, int i, int i2) {
        a(0, i2);
        System.arraycopy(bArr, i, this.f223b, this.f225d + this.f224c, i2);
        this.f224c += i2;
        return this;
    }

    public Buffer c(LuaValue luaValue) {
        return call(luaValue.K0(a()));
    }

    public final void a(int i, int i2) {
        if (this.f226e != null) {
            LuaString luaStringQ2 = this.f226e.q2();
            this.f226e = null;
            this.f224c = luaStringQ2.R;
            this.f225d = i;
            this.f223b = new byte[this.f224c + i + i2];
            System.arraycopy(luaStringQ2.P, luaStringQ2.Q, this.f223b, this.f225d, this.f224c);
            return;
        }
        if (this.f225d + this.f224c + i2 > this.f223b.length || this.f225d < i) {
            int i3 = this.f224c + i + i2;
            if (i3 < 32) {
                i3 = 32;
            } else if (i3 < this.f224c * 2) {
                i3 = this.f224c * 2;
            }
            b(i3, i == 0 ? 0 : (i3 - this.f224c) - i2);
        }
    }

    private final void b(int i, int i2) {
        if (i != this.f223b.length) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.f223b, this.f225d, bArr, i2, this.f224c);
            this.f223b = bArr;
            this.f225d = i2;
        }
    }
}
