package e;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f73a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f74b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f75c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int[] f77e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int[] f78f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f79g;
    protected int h;
    protected boolean i;
    protected boolean j;
    protected Reader k;
    protected char[] l;
    protected int m;
    protected int n;
    protected int o;

    public e(InputStream inputStream, String str, int i, int i2) {
        this(inputStream, str, i, i2, 4096);
    }

    public char a() throws IOException {
        this.f75c = -1;
        char cK = k();
        this.f75c = this.f76d;
        return cK;
    }

    protected void b(boolean z) {
        int i;
        int i2 = this.f73a;
        char[] cArr = new char[i2 + 2048];
        int[] iArr = new int[i2 + 2048];
        int[] iArr2 = new int[i2 + 2048];
        try {
            if (z) {
                char[] cArr2 = this.l;
                int i3 = this.f75c;
                System.arraycopy(cArr2, i3, cArr, 0, i2 - i3);
                System.arraycopy(this.l, 0, cArr, this.f73a - this.f75c, this.f76d);
                this.l = cArr;
                int[] iArr3 = this.f77e;
                int i4 = this.f75c;
                System.arraycopy(iArr3, i4, iArr, 0, this.f73a - i4);
                System.arraycopy(this.f77e, 0, iArr, this.f73a - this.f75c, this.f76d);
                this.f77e = iArr;
                int[] iArr4 = this.f78f;
                int i5 = this.f75c;
                System.arraycopy(iArr4, i5, iArr2, 0, this.f73a - i5);
                System.arraycopy(this.f78f, 0, iArr2, this.f73a - this.f75c, this.f76d);
                this.f78f = iArr2;
                i = this.f76d + (this.f73a - this.f75c);
                this.f76d = i;
            } else {
                char[] cArr3 = this.l;
                int i6 = this.f75c;
                System.arraycopy(cArr3, i6, cArr, 0, i2 - i6);
                this.l = cArr;
                int[] iArr5 = this.f77e;
                int i7 = this.f75c;
                System.arraycopy(iArr5, i7, iArr, 0, this.f73a - i7);
                this.f77e = iArr;
                int[] iArr6 = this.f78f;
                int i8 = this.f75c;
                System.arraycopy(iArr6, i8, iArr2, 0, this.f73a - i8);
                this.f78f = iArr2;
                i = this.f76d - this.f75c;
                this.f76d = i;
            }
            this.m = i;
            int i9 = this.f73a + 2048;
            this.f73a = i9;
            this.f74b = i9;
            this.f75c = 0;
        } catch (Throwable th) {
            throw new Error(th.getMessage());
        }
    }

    protected void c() throws IOException {
        int i = this.m;
        int i2 = this.f74b;
        if (i == i2) {
            int i3 = this.f73a;
            if (i2 == i3) {
                i3 = this.f75c;
                if (i3 > 2048) {
                    this.m = 0;
                    this.f76d = 0;
                    this.f74b = i3;
                } else if (i3 < 0) {
                    this.m = 0;
                    this.f76d = 0;
                } else {
                    b(false);
                }
            } else {
                int i4 = this.f75c;
                if (i2 > i4) {
                    this.f74b = i3;
                } else if (i4 - i2 < 2048) {
                    b(true);
                } else {
                    this.f74b = i4;
                }
            }
        }
        try {
            Reader reader = this.k;
            char[] cArr = this.l;
            int i5 = this.m;
            int i6 = reader.read(cArr, i5, this.f74b - i5);
            if (i6 != -1) {
                this.m += i6;
            } else {
                this.k.close();
                throw new IOException();
            }
        } catch (IOException e2) {
            this.f76d--;
            f(0);
            if (this.f75c == -1) {
                this.f75c = this.f76d;
            }
            throw e2;
        }
    }

    public String d() {
        int i = this.f76d;
        int i2 = this.f75c;
        if (i >= i2) {
            return new String(this.l, i2, (i - i2) + 1);
        }
        StringBuilder sb = new StringBuilder();
        char[] cArr = this.l;
        int i3 = this.f75c;
        sb.append(new String(cArr, i3, this.f73a - i3));
        sb.append(new String(this.l, 0, this.f76d + 1));
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void e(char r5) {
        /*
            r4 = this;
            int r0 = r4.f79g
            r1 = 1
            int r0 = r0 + r1
            r4.f79g = r0
            boolean r0 = r4.j
            r2 = 10
            r3 = 0
            if (r0 == 0) goto L17
            r4.j = r3
        Lf:
            int r0 = r4.h
            r4.f79g = r1
            int r0 = r0 + r1
            r4.h = r0
            goto L21
        L17:
            boolean r0 = r4.i
            if (r0 == 0) goto L21
            r4.i = r3
            if (r5 != r2) goto Lf
            r4.j = r1
        L21:
            r0 = 9
            if (r5 == r0) goto L32
            if (r5 == r2) goto L2f
            r0 = 13
            if (r5 == r0) goto L2c
            goto L3f
        L2c:
            r4.i = r1
            goto L3f
        L2f:
            r4.j = r1
            goto L3f
        L32:
            int r5 = r4.f79g
            int r5 = r5 - r1
            r4.f79g = r5
            int r0 = r4.o
            int r1 = r5 % r0
            int r0 = r0 - r1
            int r5 = r5 + r0
            r4.f79g = r5
        L3f:
            int[] r5 = r4.f77e
            int r0 = r4.f76d
            int r1 = r4.h
            r5[r0] = r1
            int[] r5 = r4.f78f
            int r1 = r4.f79g
            r5[r0] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.e.e(char):void");
    }

    public void f(int i) {
        this.n += i;
        int i2 = this.f76d - i;
        this.f76d = i2;
        if (i2 < 0) {
            this.f76d = i2 + this.f73a;
        }
    }

    public int g() {
        return this.f78f[this.f75c];
    }

    public int h() {
        return this.f77e[this.f75c];
    }

    public int i() {
        return this.f78f[this.f76d];
    }

    public int j() {
        return this.f77e[this.f76d];
    }

    public char k() throws IOException {
        int i = this.n;
        if (i > 0) {
            this.n = i - 1;
            int i2 = this.f76d + 1;
            this.f76d = i2;
            if (i2 == this.f73a) {
                this.f76d = 0;
            }
            return this.l[this.f76d];
        }
        int i3 = this.f76d + 1;
        this.f76d = i3;
        if (i3 >= this.m) {
            c();
        }
        char c2 = this.l[this.f76d];
        e(c2);
        return c2;
    }

    public e(InputStream inputStream, String str, int i, int i2, int i3) {
        this(str == null ? new InputStreamReader(inputStream) : new InputStreamReader(inputStream, str), i, i2, i3);
    }

    public e(Reader reader, int i, int i2, int i3) {
        this.f76d = -1;
        this.i = false;
        this.j = false;
        this.m = 0;
        this.n = 0;
        this.o = 8;
        this.k = reader;
        this.h = i;
        this.f79g = i2 - 1;
        this.f73a = i3;
        this.f74b = i3;
        this.l = new char[i3];
        this.f77e = new int[i3];
        this.f78f = new int[i3];
    }
}
