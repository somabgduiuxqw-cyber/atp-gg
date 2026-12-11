package luaj.a;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final s f353b = new s();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f f354c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final f f355d = new f();

    r() {
    }

    void a(int i, int i2) {
        this.f355d.f319a = -1;
        this.f354c.f319a = -1;
        this.f352a = i;
        this.f353b.f360e = i2;
    }

    boolean a() {
        return this.f354c.f319a != this.f355d.f319a;
    }

    boolean b() {
        return this.f352a == 5 && this.f354c.f319a == -1 && this.f355d.f319a == -1;
    }

    public void a(r rVar) {
        this.f355d.f319a = rVar.f355d.f319a;
        this.f352a = rVar.f352a;
        this.f354c.f319a = rVar.f354c.f319a;
        this.f353b.f359d = rVar.f353b.f359d;
        this.f353b.f356a = rVar.f353b.f356a;
        this.f353b.f357b = rVar.f353b.f357b;
        this.f353b.f358c = rVar.f353b.f358c;
        this.f353b.f360e = rVar.f353b.f360e;
    }
}
