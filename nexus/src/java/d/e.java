package d;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class e implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f53f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f55b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f56c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean[] f57d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f58e;

    public e() {
        this(16);
    }

    private void d() {
        int i = this.f58e;
        long[] jArr = this.f55b;
        Object[] objArr = this.f56c;
        boolean[] zArr = this.f57d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f53f) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    zArr[i2] = zArr[i3];
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f54a = false;
        this.f58e = i2;
    }

    public boolean a(int i) {
        if (this.f54a) {
            d();
        }
        return this.f57d[i];
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e clone() {
        e eVar = null;
        try {
            e eVar2 = (e) super.clone();
            try {
                eVar2.f55b = (long[]) this.f55b.clone();
                eVar2.f56c = (Object[]) this.f56c.clone();
                eVar2.f57d = (boolean[]) this.f57d.clone();
                return eVar2;
            } catch (CloneNotSupportedException unused) {
                eVar = eVar2;
                return eVar;
            }
        } catch (CloneNotSupportedException unused2) {
        }
    }

    public Object c(long j) {
        Object[] objArr;
        Object obj;
        Object obj2;
        int iA = b.a(this.f55b, this.f58e, j);
        if (iA < 0 || (obj = (objArr = this.f56c)[iA]) == (obj2 = f53f)) {
            return null;
        }
        objArr[iA] = obj2;
        this.f54a = true;
        return obj;
    }

    public Object e(long j) {
        return f(j, null);
    }

    public Object f(long j, Object obj) {
        Object obj2;
        int iA = b.a(this.f55b, this.f58e, j);
        return (iA < 0 || (obj2 = this.f56c[iA]) == f53f) ? obj : obj2;
    }

    public int g(long j) {
        if (this.f54a) {
            d();
        }
        return b.a(this.f55b, this.f58e, j);
    }

    public long h(int i) {
        if (this.f54a) {
            d();
        }
        return this.f55b[i];
    }

    public Object i(long j, Object obj, byte b2) {
        int iA = b.a(this.f55b, this.f58e, j);
        if (iA >= 0) {
            Object[] objArr = this.f56c;
            Object obj2 = objArr[iA];
            objArr[iA] = obj;
            if (b2 != 0) {
                this.f57d[iA] = b2 == 1;
            }
            return obj2;
        }
        int i = ~iA;
        int i2 = this.f58e;
        if (i < i2) {
            Object[] objArr2 = this.f56c;
            if (objArr2[i] == f53f) {
                this.f55b[i] = j;
                objArr2[i] = obj;
                if (b2 != 0) {
                    this.f57d[i] = b2 == 1;
                }
                return null;
            }
        }
        if (this.f54a && i2 >= this.f55b.length) {
            d();
            i = ~b.a(this.f55b, this.f58e, j);
        }
        this.f55b = d.d(this.f55b, this.f58e, i, j);
        this.f56c = d.e(this.f56c, this.f58e, i, obj);
        this.f57d = d.f(this.f57d, this.f58e, i, b2 == 1);
        this.f58e++;
        return null;
    }

    public Object j(int i) {
        Object[] objArr = this.f56c;
        Object obj = objArr[i];
        Object obj2 = f53f;
        if (obj == obj2) {
            return null;
        }
        objArr[i] = obj2;
        this.f54a = true;
        return obj;
    }

    public void k(int i, boolean z) {
        if (this.f54a) {
            d();
        }
        this.f57d[i] = z;
    }

    public int l() {
        if (this.f54a) {
            d();
        }
        return this.f58e;
    }

    public void m() {
        this.f55b = new long[16];
        this.f56c = new Object[16];
        this.f57d = new boolean[16];
        this.f58e = 0;
        this.f54a = false;
    }

    public Object n(int i) {
        if (this.f54a) {
            d();
        }
        return this.f56c[i];
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f58e * 28);
        sb.append('{');
        for (int i = 0; i < this.f58e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(h(i));
            sb.append('=');
            Object objN = n(i);
            if (objN != this) {
                sb.append(objN);
            } else {
                sb.append("(this Map)");
            }
            sb.append(" [");
            sb.append(a(i));
            sb.append("]");
        }
        sb.append('}');
        return sb.toString();
    }

    public e(int i) {
        this.f54a = false;
        if (i == 0) {
            this.f55b = b.f49e;
            this.f56c = b.f50f;
            this.f57d = b.f51g;
        } else {
            int iC = b.c(i);
            this.f55b = new long[iC];
            this.f56c = new Object[iC];
            this.f57d = new boolean[iC];
        }
        this.f58e = 0;
    }
}
