package luaj.a;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class i implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    char[] f326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f327b;

    i() {
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return null;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f327b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f326a[i];
    }
}
