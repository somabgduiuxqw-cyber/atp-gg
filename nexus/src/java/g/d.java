package g;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f122b;

    public d(int[] iArr, int i) {
        this.f121a = iArr;
        this.f122b = i;
    }

    int a() {
        return this.f121a[this.f122b];
    }

    void b(int i) {
        this.f121a[this.f122b] = i;
    }
}
