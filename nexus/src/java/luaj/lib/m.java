package luaj.lib;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f526d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f524b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f525c = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f527e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    char f528f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f529g = 0;
    int h = 0;
    int i = 0;
    final byte[] j = new byte[8];
    final ByteBuffer k = ByteBuffer.wrap(this.j);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte f523a = 8;

    public m(String str) {
        this.f526d = str;
    }

    public String toString() {
        return "PackState [size_t=" + ((int) this.f523a) + ", islittle=" + this.f524b + ", maxalign=" + this.f525c + ", fmt=" + this.f526d + ", pos=" + this.f527e + ", last=" + this.f528f + ", align=" + this.f529g + ", ntoalign=" + this.h + ", size=" + this.i + "]";
    }
}
