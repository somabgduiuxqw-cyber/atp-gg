package luaj;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.ext.Tools;
import android.ext.b2;
import android.ext.e1;
import android.ext.n2;
import android.ext.r;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import luaj.Globals;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class a {
    public static final Globals.d l = new c(null);
    public static String m = null;
    public static final byte[] n = {27, 76, 117, 97};
    public static final byte[] o = {25, -109, 13, 10, 26, 10};
    private static final LuaValue[] p = new LuaValue[0];
    private static final h[] q = new h[0];
    private static final f.b[] r = new f.b[0];
    private static final f.d[] s = new f.d[0];
    private static final int[] t = new int[0];
    public static volatile boolean u = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f292g;
    private int h;
    public final DataInputStream i;
    String j;
    private byte[] k = new byte[512];

    /* JADX INFO: renamed from: luaj.a$a, reason: collision with other inner class name */
    class RunnableC0004a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f293a;

        /* JADX INFO: renamed from: luaj.a$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0005a implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0005a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                RunnableC0004a.this.f293a.f297a = null;
            }
        }

        /* JADX INFO: renamed from: luaj.a$a$b */
        class b implements DialogInterface.OnDismissListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                synchronized (RunnableC0004a.this.f293a) {
                    RunnableC0004a.this.f293a.notify();
                }
            }
        }

        RunnableC0004a(b bVar) {
            this.f293a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder neutralButton = android.ext.f.c(Tools.f0()).setMessage(a.this.j + "\n\n" + Tools.L1(b2.f(2131296713), new Object[]{this.f293a.f297a})).setNeutralButton((CharSequence) b2.f(2131296455), (DialogInterface.OnClickListener) new r.n("kwws=22jdphjxdugldq1qhw2iruxp2wrslf2594440elqdu|0vfulswv0zlwk0fruuxswhg0ru0lqydolg0khdghuv2"));
            DialogInterfaceOnClickListenerC0005a dialogInterfaceOnClickListenerC0005a = new DialogInterfaceOnClickListenerC0005a();
            if (Tools.a.nextBoolean()) {
                neutralButton.setPositiveButton(b2.f(2131297115), dialogInterfaceOnClickListenerC0005a).setNegativeButton(b2.f(2131296805), (DialogInterface.OnClickListener) null);
            } else {
                neutralButton.setNegativeButton(b2.f(2131297115), dialogInterfaceOnClickListenerC0005a).setPositiveButton(b2.f(2131296805), (DialogInterface.OnClickListener) null);
            }
            AlertDialog alertDialogCreate = neutralButton.create();
            android.ext.f.k(alertDialogCreate, new b());
            android.ext.f.m(alertDialogCreate);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f297a;
    }

    private static final class c implements Globals.d {
        private c() {
        }

        /* synthetic */ c(RunnableC0004a runnableC0004a) {
            this();
        }

        @Override // luaj.Globals.d
        public h a(InputStream inputStream, String str) {
            return a.o(inputStream, str);
        }
    }

    private a(InputStream inputStream, String str) {
        this.j = str;
        this.i = new DataInputStream(inputStream);
    }

    private static h a(h hVar, LuaString luaString) {
        if (hVar.f430g == null) {
            hVar.f430g = luaString;
        }
        int i = 0;
        while (true) {
            h[] hVarArr = hVar.f426c;
            if (i >= hVarArr.length) {
                return hVar;
            }
            a(hVarArr[i], hVar.f430g);
            i++;
        }
    }

    public static String b(String str) {
        return (str.startsWith("@") || str.startsWith("=")) ? str.substring(1) : str.startsWith("\u001b") ? "=?" : str;
    }

    public static void c(Globals globals) {
        globals.l0 = l;
    }

    public static LuaValue n(long j) {
        if ((Long.MAX_VALUE & j) == 0) {
            return LuaValue.f259g;
        }
        int i = ((int) ((j >> 52) & 2047)) - 1023;
        if (i >= 0 && i < 31) {
            long j2 = 4503599627370495L & j;
            int i2 = 52 - i;
            if ((j2 & ((1 << i2) - 1)) == 0) {
                return LuaLong.I2((j >> 63) != 0 ? -r0 : ((int) (j2 >> i2)) | (1 << i));
            }
        }
        return LuaValue.J2(Double.longBitsToDouble(j));
    }

    public static h o(InputStream inputStream, String str) throws IOException {
        String strB = str == null ? null : b(str);
        a aVar = new a(inputStream, strB);
        aVar.g();
        if (str == null) {
            return null;
        }
        int i = aVar.h;
        if (i == 0 || i == 1 || i == 4) {
            return a(aVar.f(), LuaString.K2(strB));
        }
        throw new d("unsupported int size: " + aVar.h);
    }

    void d(h hVar) throws IOException {
        int iH = h();
        LuaValue[] luaValueArr = iH > 0 ? new LuaValue[iH] : p;
        for (int i = 0; i < iH; i++) {
            byte b2 = this.i.readByte();
            if (b2 == -2) {
                luaValueArr[i] = LuaLong.I2(h());
            } else if (b2 == 0) {
                luaValueArr[i] = LuaValue.f255c;
            } else if (b2 == 1) {
                luaValueArr[i] = this.i.readUnsignedByte() != 0 ? LuaValue.f256d : LuaValue.f257e;
            } else if (b2 == 3) {
                luaValueArr[i] = k();
            } else {
                if (b2 != 4) {
                    throw new IllegalStateException("bad constant");
                }
                luaValueArr[i] = l();
            }
        }
        hVar.f424a = luaValueArr;
        int iH2 = h();
        h[] hVarArr = iH2 > 0 ? new h[iH2] : q;
        for (int i2 = 0; i2 < iH2; i2++) {
            hVarArr[i2] = f();
        }
        hVar.f426c = hVarArr;
    }

    void e(h hVar) throws IOException {
        LuaString luaStringL = l();
        if (luaStringL != null) {
            hVar.f430g = luaStringL;
        }
        hVar.f427d = j();
        int iH = h();
        hVar.f428e = iH > 0 ? new f.b[iH] : r;
        for (int i = 0; i < iH; i++) {
            hVar.f428e[i] = new f.b(l(), h(), h());
        }
        int iH2 = h();
        for (int i2 = 0; i2 < iH2; i2++) {
            hVar.f429f[i2].f99a = l();
        }
    }

    public h f() throws IOException {
        h hVar = new h();
        hVar.h = h();
        hVar.i = h();
        hVar.j = this.i.readUnsignedByte();
        hVar.k = this.i.readUnsignedByte();
        int unsignedByte = this.i.readUnsignedByte();
        hVar.l = unsignedByte;
        if (unsignedByte >= hVar.j) {
            hVar.f425b = j();
            d(hVar);
            m(hVar);
            e(hVar);
            return hVar;
        }
        throw new d("Damaged script 2: .maxstacksize (" + hVar.l + ") < .numparams (" + hVar.j + ")");
    }

    public void g() throws IOException {
        this.f286a = this.i.readByte() & 255;
        this.f287b = this.i.readByte() & 255;
        byte b2 = this.i.readByte();
        int i = 0;
        this.f288c = b2 != 0;
        this.f289d = this.i.readByte() & 255;
        this.f290e = this.i.readByte() & 255;
        this.f291f = this.i.readByte() & 255;
        this.f292g = this.i.readByte() & 255;
        this.h = this.i.readByte() & 255;
        String string = "";
        if (this.f286a != 82) {
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append(b2.f(2131297063));
            sb.append(" ");
            sb.append(Tools.L1(b2.f(2131296426), new Object[]{"'" + Integer.toHexString(82) + "'", "'" + Integer.toHexString(this.f286a) + "'"}));
            sb.append("\n");
            string = sb.toString();
        }
        if (this.f287b != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(b2.f(2131297059));
            sb2.append(" ");
            sb2.append(Tools.L1(b2.f(2131296426), new Object[]{"'0'", "'" + this.f287b + "'"}));
            sb2.append("\n");
            string = sb2.toString();
        }
        if (b2 != 0 && b2 != 1) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(b2.f(2131297057));
            sb3.append(" ");
            sb3.append(Tools.L1(b2.f(2131296426), new Object[]{"'0' " + b2.f(2131296840) + " '1'", "'" + (b2 & 255) + "'"}));
            sb3.append("\n");
            string = sb3.toString();
        }
        if (this.f289d != 4) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string);
            sb4.append(Tools.L1(b2.f(2131297062), new Object[]{"int"}));
            sb4.append(" ");
            sb4.append(Tools.L1(b2.f(2131296426), new Object[]{"'4'", "'" + this.f289d + "'"}));
            sb4.append("\n");
            string = sb4.toString();
        }
        if (this.f290e != 4) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string);
            sb5.append(Tools.L1(b2.f(2131297062), new Object[]{"size_t"}));
            sb5.append(" ");
            sb5.append(Tools.L1(b2.f(2131296426), new Object[]{"'4'", "'" + this.f290e + "'"}));
            sb5.append("\n");
            string = sb5.toString();
        }
        if (this.f291f != 4) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(b2.f(2131297060));
            sb6.append(" ");
            sb6.append(Tools.L1(b2.f(2131296426), new Object[]{"'4'", "'" + this.f291f + "'"}));
            sb6.append("\n");
            string = sb6.toString();
        }
        int i2 = this.f292g;
        if (i2 != 4 && i2 != 8) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append(b2.f(2131297061));
            sb7.append(" ");
            sb7.append(Tools.L1(b2.f(2131296426), new Object[]{"'4' " + b2.f(2131296840) + " '8'", "'" + this.f292g + "'"}));
            sb7.append("\n");
            string = sb7.toString();
        }
        if (string.length() > 0) {
            if (u || n2.e()) {
                String str = "-------------------\n" + b2.f(2131296714).trim() + "\n\n" + string + "\n" + b2.f(2131296716).trim() + "\n-------------------\n";
                Tools.K1(str.trim(), 1);
                g.f417b.println(str);
            } else {
                u = true;
                b bVar = new b();
                bVar.f297a = string.trim();
                synchronized (bVar) {
                    try {
                        n2.i(new RunnableC0004a(bVar));
                        try {
                            bVar.wait();
                            if (bVar.f297a != null) {
                                throw new d(b2.f(2131296714).trim() + "\n\n" + string + "\n" + b2.f(2131296716).trim());
                            }
                        } catch (InterruptedException e2) {
                            e1.s("Interrupted wait", e2);
                            Thread.currentThread().interrupt();
                            throw new d(e2);
                        }
                    } finally {
                    }
                }
            }
        }
        while (true) {
            byte[] bArr = o;
            if (i >= bArr.length) {
                return;
            }
            byte b3 = this.i.readByte();
            if (b3 != bArr[i]) {
                throw new d("Unexpected byte in luac tail of header, index = " + i + " (" + (b3 & 255) + ", not " + (bArr[i] & 255) + ")");
            }
            i++;
        }
    }

    int h() throws IOException {
        int i;
        byte b2;
        this.i.readFully(this.k, 0, 4);
        if (this.f288c) {
            byte[] bArr = this.k;
            i = ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16) | (bArr[3] << 24);
            b2 = bArr[0];
        } else {
            byte[] bArr2 = this.k;
            i = ((bArr2[1] & 255) << 16) | (bArr2[0] << 24) | ((bArr2[2] & 255) << 8);
            b2 = bArr2[3];
        }
        return (b2 & 255) | i;
    }

    long i() throws IOException {
        int iH;
        int iH2;
        if (this.f288c) {
            iH2 = h();
            iH = h();
        } else {
            iH = h();
            iH2 = h();
        }
        return (((long) iH) << 32) | (((long) iH2) & 4294967295L);
    }

    int[] j() throws IOException {
        int i;
        byte b2;
        int iH = h();
        if (iH == 0) {
            return t;
        }
        int i2 = iH << 2;
        if (this.k.length < i2) {
            this.k = new byte[i2];
        }
        int i3 = 0;
        this.i.readFully(this.k, 0, i2);
        int[] iArr = new int[iH];
        int i4 = 0;
        while (i3 < iH) {
            if (this.f288c) {
                byte[] bArr = this.k;
                i = (bArr[i4 + 3] << 24) | ((bArr[i4 + 2] & 255) << 16) | ((bArr[i4 + 1] & 255) << 8);
                b2 = bArr[i4];
            } else {
                byte[] bArr2 = this.k;
                i = (bArr2[i4] << 24) | ((bArr2[i4 + 1] & 255) << 16) | ((bArr2[i4 + 2] & 255) << 8);
                b2 = bArr2[i4 + 3];
            }
            iArr[i3] = (b2 & 255) | i;
            i3++;
            i4 += 4;
        }
        return iArr;
    }

    LuaValue k() {
        return this.h == 1 ? LuaLong.I2(h()) : n(i());
    }

    LuaString l() throws IOException {
        int i = this.f290e == 8 ? (int) i() : h();
        if (i == 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.i.readFully(bArr, 0, i);
        return LuaString.p3(bArr, 0, i - 1);
    }

    void m(h hVar) throws IOException {
        int iH = h();
        hVar.f429f = iH > 0 ? new f.d[iH] : s;
        for (int i = 0; i < iH; i++) {
            hVar.f429f[i] = new f.d(null, this.i.readByte() != 0, this.i.readByte() & 255);
        }
    }
}
