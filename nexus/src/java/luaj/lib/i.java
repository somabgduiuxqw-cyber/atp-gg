package luaj.lib;

import java.io.FileOutputStream;
import java.io.IOException;
import luaj.lib.GgLib;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
class i extends FileOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GgLib.saveVariable f508a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(GgLib.saveVariable savevariable, String str) {
        super(str);
        this.f508a = savevariable;
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        this.f508a.T.M3(1L);
        super.write(i);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f508a.T.M3(bArr.length);
        super.write(bArr);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f508a.T.M3(i2);
        super.write(bArr, i, i2);
    }
}
