package luaj.a;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f318b;

    public e(int[] iArr, int i) {
        this.f317a = iArr;
        this.f318b = i;
    }

    int a() {
        return this.f317a[this.f318b];
    }

    void a(int i) {
        this.f317a[this.f318b] = i;
    }
}
