package d;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f41a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f42b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean[] f43c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f44d;

    public a() {
        this(0);
    }

    private void g() {
        int i = this.f44d;
        h(i + (i < 6 ? 12 : i >> 1));
    }

    private void h(int i) {
        boolean[] zArr;
        long[] jArr;
        int[] iArr;
        if (i == 0) {
            jArr = b.f49e;
            iArr = b.f48d;
            zArr = b.f51g;
        } else {
            int[] iArr2 = new int[i];
            zArr = new boolean[i];
            jArr = new long[i * 2];
            iArr = iArr2;
        }
        int i2 = this.f44d;
        if (i2 != 0) {
            System.arraycopy(this.f41a, 0, jArr, 0, i2 * 2);
            System.arraycopy(this.f42b, 0, iArr, 0, i2);
            System.arraycopy(this.f43c, 0, zArr, 0, i2);
        }
        this.f41a = jArr;
        this.f42b = iArr;
        this.f43c = zArr;
    }

    static IndexOutOfBoundsException j(int i, int i2) {
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + i2);
    }

    public void a(long j, long j2, int i, boolean z) {
        int i2 = this.f44d;
        if (i2 == this.f42b.length) {
            g();
        }
        long[] jArr = this.f41a;
        int i3 = i2 * 2;
        jArr[i3] = j;
        jArr[i3 + 1] = j2;
        this.f42b[i2] = i;
        this.f43c[i2] = z;
        this.f44d = i2 + 1;
    }

    public void b(int i, boolean z) {
        this.f43c[i] = z;
    }

    public boolean c(int i) {
        return this.f43c[i];
    }

    public void d() {
        this.f44d = 0;
    }

    public void e(int i) {
        if (this.f42b.length < i) {
            h(i);
        }
    }

    public android.ext.c f(int i, android.ext.c cVar) {
        int i2 = this.f44d;
        if (i >= i2) {
            j(i, i2);
        }
        if (cVar == null) {
            long[] jArr = this.f41a;
            int i3 = i * 2;
            return new android.ext.c(jArr[i3], jArr[i3 + 1], this.f42b[i]);
        }
        long[] jArr2 = this.f41a;
        int i4 = i * 2;
        cVar.a = jArr2[i4];
        cVar.b = jArr2[i4 + 1];
        cVar.c = this.f42b[i];
        return cVar;
    }

    public int i() {
        return this.f44d;
    }

    public void k() {
        int i = this.f44d;
        if (i == this.f43c.length) {
            return;
        }
        h(i);
    }

    public a(int i) {
        h(b.c(i));
    }
}
