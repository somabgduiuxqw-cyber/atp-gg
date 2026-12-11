package lasm;

import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import lasm.LasmBase;
import luaj.LuaLong;
import luaj.LuaValue;
import luaj.al;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class k extends LasmBase implements l {
    private static int[] i;
    private static int[] j;
    private static int[] k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    h f216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f218d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f220g;
    private final int[] h;
    private List l;
    private int[] m;
    private int n;

    public final al a() throws g {
        switch (this.f219f == -1 ? m() : this.f219f) {
            case 74:
                a(74);
                break;
            default:
                this.h[0] = this.f220g;
                break;
        }
        d dVarB = b();
        a(0);
        return dVarB;
    }

    public final d b() throws g {
        d dVar = new d();
        a(62);
        a(81);
        dVar.w = e(this.f217c);
        a(74);
        a(63);
        a(79);
        dVar.x = a(this.f217c);
        a(74);
        a(64);
        a(79);
        dVar.y = a(this.f217c);
        a(74);
        a(65);
        a(79);
        dVar.z = a(this.f217c, 255);
        a(74);
        a(66);
        a(79);
        dVar.A = a(this.f217c, 255);
        a(74);
        a(67);
        a(79);
        dVar.a(this.f217c);
        a(74);
        while (true) {
            switch (this.f219f == -1 ? m() : this.f219f) {
                case 68:
                    b(dVar);
                    break;
                default:
                    this.h[1] = this.f220g;
                    while (true) {
                        c(dVar);
                        switch (this.f219f == -1 ? m() : this.f219f) {
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                            case 53:
                            case 69:
                            case 70:
                            case 76:
                                break;
                            case 50:
                            case 51:
                            case 52:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                            case 58:
                            case 59:
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                            case 64:
                            case 65:
                            case 66:
                            case 67:
                            case 68:
                            case 71:
                            case 72:
                            case 73:
                            case 74:
                            case 75:
                            default:
                                this.h[2] = this.f220g;
                                while (true) {
                                    switch (this.f219f == -1 ? m() : this.f219f) {
                                        case 72:
                                            a(dVar);
                                            break;
                                        default:
                                            this.h[3] = this.f220g;
                                            return dVar.a();
                                    }
                                }
                                break;
                        }
                    }
                    break;
            }
        }
    }

    public final void a(d dVar) throws g {
        a(72);
        i iVarA = a(61);
        a(74);
        dVar.a(iVarA, b());
        a(73);
        a(74);
    }

    public final LuaValue c() throws g {
        switch (this.f219f == -1 ? m() : this.f219f) {
            case 50:
            case 56:
            case 57:
            case 58:
            case 79:
            case 80:
            case 81:
            case 84:
                return d();
            case 59:
            case 77:
                return g();
            default:
                this.h[4] = this.f220g;
                a(-1);
                throw new g();
        }
    }

    public final LuaValue d() throws g {
        switch (this.f219f == -1 ? m() : this.f219f) {
            case 50:
                a(50);
                a(88);
                a(79);
                LasmBase.Const r0 = new LasmBase.Const(this.f217c);
                a(89);
                return r0;
            case 56:
                a(56);
                return LuaValue.f255c;
            case 57:
                a(57);
                return LuaValue.f256d;
            case 58:
                a(58);
                return LuaValue.f257e;
            case 79:
                a(79);
                return LuaLong.I2(c(this.f217c));
            case 80:
                a(80);
                return d(this.f217c);
            case 81:
                a(81);
                return e(this.f217c);
            case 84:
                a(84);
                return d(this.f217c);
            default:
                this.h[5] = this.f220g;
                a(-1);
                throw new g();
        }
    }

    public final LasmBase.Internal e() throws g {
        switch (this.f219f == -1 ? m() : this.f219f) {
            case 59:
            case 77:
                return g();
            case 78:
                return f();
            default:
                this.h[6] = this.f220g;
                a(-1);
                throw new g();
        }
    }

    public final LasmBase.U f() throws g {
        a(78);
        return new LasmBase.U(this.f217c);
    }

    public final LasmBase.V g() throws g {
        switch (this.f219f == -1 ? m() : this.f219f) {
            case 59:
                a(59);
                break;
            case 77:
                a(77);
                break;
            default:
                this.h[7] = this.f220g;
                a(-1);
                throw new g();
        }
        return new LasmBase.V(this.f217c);
    }

    public final i h() throws g {
        switch (this.f219f == -1 ? m() : this.f219f) {
            case 52:
                a(52);
                i iVarA = a(60);
                a(89);
                return iVarA;
            case 76:
                return a(76);
            default:
                this.h[8] = this.f220g;
                a(-1);
                throw new g();
        }
    }

    public final void b(d dVar) throws g {
        i iVarA;
        a(68);
        LasmBase.Internal internalE = e();
        switch (this.f219f == -1 ? m() : this.f219f) {
            case 56:
                iVarA = a(56);
                break;
            case 81:
                iVarA = a(81);
                break;
            default:
                this.h[9] = this.f220g;
                a(-1);
                throw new g();
        }
        a(74);
        dVar.a(internalE, iVarA);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: o
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at ba.k.h(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:720)
        	at ba.d.a(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:540)
        	at ba.c.g(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:758)
        	at ba.d.a(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:224)
        	at aa.o.c(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:44)
        */
    public final void c(lasm.d r14) throws lasm.g {
        /*
            Method dump skipped, instruction units count: 1932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lasm.k.c(lasm.d):void");
    }

    static {
        j();
        k();
        l();
    }

    private static void j() {
        int[] iArr = new int[34];
        iArr[2] = -32;
        iArr[16] = 256;
        iArr[17] = 67584;
        iArr[19] = 8273920;
        iArr[20] = 58720288;
        iArr[23] = 1879048192;
        iArr[32] = -32;
        i = iArr;
    }

    private static void k() {
        j = new int[]{0, 0, 2359295, 0, 251920384, 117702656, 134217728, 134217728, 1048576, 16777216, 0, 0, 0, 0, 0, 8388608, 64, 0, 0, 256000, 4096, 134217728, 176, 0, 0, 138412032, 138412032, 1028, 0, 0, 134217728, 537395200, 2359295, 0};
    }

    private static void l() {
        k = new int[]{1024, 16, 4192, 256, 1286144, 1277952, 24576, 8192, 4096, 131072, 4192, 128, 128, 128, 4192, 0, 0, 0, 2048, 0, 0, 8192, 0, 0, 2048, 8192, 8192, 0, 2048, 2048, 8192, 0, 0, 128};
    }

    public k(InputStream inputStream) {
        this(inputStream, null);
    }

    public k(InputStream inputStream, String str) {
        this.h = new int[34];
        this.l = new ArrayList();
        this.n = -1;
        try {
            this.f216b = new h(inputStream, str, 1, 1);
            this.f215a = new f(this.f216b);
            this.f217c = new i();
            this.f219f = -1;
            this.f220g = 0;
            for (int i2 = 0; i2 < 34; i2++) {
                this.h[i2] = -1;
            }
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    private i a(int i2) throws g {
        i iVar = this.f217c;
        if (iVar.f211g != null) {
            this.f217c = this.f217c.f211g;
        } else {
            i iVar2 = this.f217c;
            i iVarB = this.f215a.b();
            iVar2.f211g = iVarB;
            this.f217c = iVarB;
        }
        this.f219f = -1;
        if (this.f217c.f205a == i2) {
            this.f220g++;
            return this.f217c;
        }
        this.f217c = iVar;
        this.n = i2;
        throw i();
    }

    private int m() {
        i iVar = this.f217c.f211g;
        this.f218d = iVar;
        if (iVar == null) {
            i iVar2 = this.f217c;
            i iVarB = this.f215a.b();
            iVar2.f211g = iVarB;
            int i2 = iVarB.f205a;
            this.f219f = i2;
            return i2;
        }
        int i3 = this.f218d.f205a;
        this.f219f = i3;
        return i3;
    }

    public g i() {
        int i2 = 0;
        this.l.clear();
        boolean[] zArr = new boolean[90];
        if (this.n >= 0) {
            zArr[this.n] = true;
            this.n = -1;
        }
        for (int i3 = 0; i3 < 34; i3++) {
            if (this.h[i3] == this.f220g) {
                for (int i4 = 0; i4 < 32; i4++) {
                    if ((i[i3] & (1 << i4)) != 0) {
                        zArr[i4] = true;
                    }
                    if ((j[i3] & (1 << i4)) != 0) {
                        zArr[i4 + 32] = true;
                    }
                    if ((k[i3] & (1 << i4)) != 0) {
                        zArr[i4 + 64] = true;
                    }
                }
            }
        }
        for (int i5 = 0; i5 < 90; i5++) {
            if (zArr[i5]) {
                this.m = new int[1];
                this.m[0] = i5;
                this.l.add(this.m);
            }
        }
        int[][] iArr = new int[this.l.size()][];
        while (true) {
            int i6 = i2;
            if (i6 < this.l.size()) {
                iArr[i6] = (int[]) this.l.get(i6);
                i2 = i6 + 1;
            } else {
                return new g(this.f217c, iArr, f221e);
            }
        }
    }
}
