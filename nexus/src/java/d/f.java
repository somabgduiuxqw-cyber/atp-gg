package d;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f59a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f60b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61c;

    public f(int i) {
        if (i == 0) {
            long[] jArr = b.f49e;
            this.f59a = jArr;
            this.f60b = jArr;
        } else {
            int iC = b.c(i);
            this.f59a = new long[iC];
            this.f60b = new long[iC];
        }
        this.f61c = 0;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f clone() {
        f fVar = null;
        try {
            f fVar2 = (f) super.clone();
            try {
                fVar2.f59a = (long[]) this.f59a.clone();
                fVar2.f60b = (long[]) this.f60b.clone();
                return fVar2;
            } catch (CloneNotSupportedException unused) {
                fVar = fVar2;
                return fVar;
            }
        } catch (CloneNotSupportedException unused2) {
        }
    }

    public int b(long j) {
        return b.a(this.f59a, this.f61c, j);
    }

    public long c(int i) {
        return this.f59a[i];
    }

    public boolean d(long j, long j2) {
        int iA = b.a(this.f59a, this.f61c, j);
        if (iA >= 0) {
            long[] jArr = this.f60b;
            if (jArr[iA] == j2) {
                return false;
            }
            jArr[iA] = j2;
        } else {
            int i = ~iA;
            this.f59a = d.d(this.f59a, this.f61c, i, j);
            this.f60b = d.d(this.f60b, this.f61c, i, j2);
            this.f61c++;
        }
        return true;
    }

    public int e() {
        return this.f61c;
    }

    public void f() {
        this.f59a = new long[16];
        this.f60b = new long[16];
        this.f61c = 0;
    }

    public long g(int i) {
        return this.f60b[i];
    }

    public String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f61c * 28);
        sb.append('{');
        for (int i = 0; i < this.f61c; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(c(i));
            sb.append('=');
            sb.append(g(i));
        }
        sb.append('}');
        return sb.toString();
    }
}
