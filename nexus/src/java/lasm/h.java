package lasm;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int[] f202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int[] f203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f204g;
    protected int h;
    protected boolean i;
    protected boolean j;
    protected Reader k;
    protected char[] l;
    protected int m;
    protected int n;
    protected int o;

    protected void a(boolean z) {
        char[] cArr = new char[this.f198a + 2048];
        int[] iArr = new int[this.f198a + 2048];
        int[] iArr2 = new int[this.f198a + 2048];
        try {
            if (z) {
                System.arraycopy(this.l, this.f200c, cArr, 0, this.f198a - this.f200c);
                System.arraycopy(this.l, 0, cArr, this.f198a - this.f200c, this.f201d);
                this.l = cArr;
                System.arraycopy(this.f202e, this.f200c, iArr, 0, this.f198a - this.f200c);
                System.arraycopy(this.f202e, 0, iArr, this.f198a - this.f200c, this.f201d);
                this.f202e = iArr;
                System.arraycopy(this.f203f, this.f200c, iArr2, 0, this.f198a - this.f200c);
                System.arraycopy(this.f203f, 0, iArr2, this.f198a - this.f200c, this.f201d);
                this.f203f = iArr2;
                int i = this.f201d + (this.f198a - this.f200c);
                this.f201d = i;
                this.m = i;
            } else {
                System.arraycopy(this.l, this.f200c, cArr, 0, this.f198a - this.f200c);
                this.l = cArr;
                System.arraycopy(this.f202e, this.f200c, iArr, 0, this.f198a - this.f200c);
                this.f202e = iArr;
                System.arraycopy(this.f203f, this.f200c, iArr2, 0, this.f198a - this.f200c);
                this.f203f = iArr2;
                int i2 = this.f201d - this.f200c;
                this.f201d = i2;
                this.m = i2;
            }
            this.f198a += 2048;
            this.f199b = this.f198a;
            this.f200c = 0;
        } catch (Throwable th) {
            throw new Error(th.getMessage());
        }
    }

    protected void a() throws IOException {
        if (this.m == this.f199b) {
            if (this.f199b == this.f198a) {
                if (this.f200c > 2048) {
                    this.m = 0;
                    this.f201d = 0;
                    this.f199b = this.f200c;
                } else if (this.f200c < 0) {
                    this.m = 0;
                    this.f201d = 0;
                } else {
                    a(false);
                }
            } else if (this.f199b > this.f200c) {
                this.f199b = this.f198a;
            } else if (this.f200c - this.f199b < 2048) {
                a(true);
            } else {
                this.f199b = this.f200c;
            }
        }
        try {
            int i = this.k.read(this.l, this.m, this.f199b - this.m);
            if (i == -1) {
                this.k.close();
                throw new IOException();
            }
            this.m = i + this.m;
        } catch (IOException e2) {
            this.f201d--;
            a(0);
            if (this.f200c == -1) {
                this.f200c = this.f201d;
            }
            throw e2;
        }
    }

    public char b() throws IOException {
        this.f200c = -1;
        char c2 = c();
        this.f200c = this.f201d;
        return c2;
    }

    protected void a(char c2) {
        this.f204g++;
        if (this.j) {
            this.j = false;
            int i = this.h;
            this.f204g = 1;
            this.h = i + 1;
        } else if (this.i) {
            this.i = false;
            if (c2 == '\n') {
                this.j = true;
            } else {
                int i2 = this.h;
                this.f204g = 1;
                this.h = i2 + 1;
            }
        }
        switch (c2) {
            case '\t':
                this.f204g--;
                this.f204g += this.o - (this.f204g % this.o);
                break;
            case '\n':
                this.j = true;
                break;
            case '\r':
                this.i = true;
                break;
        }
        this.f202e[this.f201d] = this.h;
        this.f203f[this.f201d] = this.f204g;
    }

    public char c() throws IOException {
        if (this.n > 0) {
            this.n--;
            int i = this.f201d + 1;
            this.f201d = i;
            if (i == this.f198a) {
                this.f201d = 0;
            }
            return this.l[this.f201d];
        }
        int i2 = this.f201d + 1;
        this.f201d = i2;
        if (i2 >= this.m) {
            a();
        }
        char c2 = this.l[this.f201d];
        a(c2);
        return c2;
    }

    public int d() {
        return this.f203f[this.f201d];
    }

    public int e() {
        return this.f202e[this.f201d];
    }

    public int f() {
        return this.f203f[this.f200c];
    }

    public int g() {
        return this.f202e[this.f200c];
    }

    public void a(int i) {
        this.n += i;
        int i2 = this.f201d - i;
        this.f201d = i2;
        if (i2 < 0) {
            this.f201d += this.f198a;
        }
    }

    public h(Reader reader, int i, int i2, int i3) {
        this.f201d = -1;
        this.f204g = 0;
        this.h = 1;
        this.i = false;
        this.j = false;
        this.m = 0;
        this.n = 0;
        this.o = 8;
        this.k = reader;
        this.h = i;
        this.f204g = i2 - 1;
        this.f198a = i3;
        this.f199b = i3;
        this.l = new char[i3];
        this.f202e = new int[i3];
        this.f203f = new int[i3];
    }

    public h(InputStream inputStream, String str, int i, int i2, int i3) {
        this(str == null ? new InputStreamReader(inputStream) : new InputStreamReader(inputStream, str), i, i2, i3);
    }

    public h(InputStream inputStream, String str, int i, int i2) {
        this(inputStream, str, i, i2, 4096);
    }

    public String h() {
        if (this.f201d >= this.f200c) {
            return new String(this.l, this.f200c, (this.f201d - this.f200c) + 1);
        }
        return String.valueOf(new String(this.l, this.f200c, this.f198a - this.f200c)) + new String(this.l, 0, this.f201d + 1);
    }
}
