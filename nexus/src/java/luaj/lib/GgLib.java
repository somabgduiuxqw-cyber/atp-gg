package luaj.lib;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import luaj.Globals;
import luaj.LuaString;
import luaj.LuaTable;
import luaj.LuaValue;
import luaj.Varargs;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class GgLib {

    public final class saveVariable extends VarArgFunction {
        static final String[] Y = {"address", "value", "flags", "name", "freeze", "freezeType", "freezeFrom", "freezeTo"};
        final Globals T;
        Writer U;
        Map V;
        List W;
        final Integer X = 0;

        private final class a extends OutputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final RandomAccessFile f473a;

            a(RandomAccessFile randomAccessFile) {
                this.f473a = randomAccessFile;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f473a.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                saveVariable.this.T.M3(1L);
                this.f473a.write(i);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                saveVariable.this.T.M3(bArr.length);
                this.f473a.write(bArr);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                saveVariable.this.T.M3(i2);
                this.f473a.write(bArr, i, i2);
            }
        }

        public saveVariable(Globals globals) {
            this.T = globals;
        }

        private void X2(LuaTable luaTable) {
            if (((Integer) this.V.put(luaTable, this.X)) == null && (luaTable instanceof LuaTable)) {
                LuaTable.i iVarS3 = luaTable.s3();
                while (iVarS3.c()) {
                    int i = 0;
                    while (i < 2) {
                        LuaValue luaValueB = i == 0 ? iVarS3.b() : iVarS3.d();
                        if (luaValueB instanceof LuaTable) {
                            X2((LuaTable) luaValueB);
                        }
                        i++;
                    }
                }
            }
        }

        private void Y2() throws IOException {
            LuaValue luaValueB;
            String[] strArr = Y;
            Writer writer = this.U;
            List list = this.W;
            Map map = this.V;
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                boolean z = true;
                i++;
                LuaTable.i iVarS3 = ((LuaTable) it.next()).s3();
                while (iVarS3.c()) {
                    int iA = iVarS3.a();
                    LuaValue luaValueD = iVarS3.d();
                    if (luaValueD instanceof LuaTable) {
                        luaValueB = iA != 0 ? null : iVarS3.b();
                    } else if (iA == 0) {
                        luaValueB = iVarS3.b();
                        if (!(luaValueB instanceof LuaTable)) {
                        }
                    }
                    if (z) {
                        writer.write("\nt=v[");
                        writer.write(Integer.toString(i));
                        writer.write(93);
                        z = false;
                    }
                    writer.write("\nt[");
                    if (luaValueB == null) {
                        writer.write(Integer.toString(iA));
                    } else {
                        a3(writer, strArr, map, luaValueB);
                    }
                    writer.write("]=");
                    a3(writer, strArr, map, luaValueD);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void Z2() throws java.io.IOException {
            /*
                r11 = this;
                java.lang.String[] r0 = luaj.lib.GgLib.saveVariable.Y
                java.io.Writer r1 = r11.U
                java.lang.String r2 = "local "
                r1.write(r2)
                int r1 = r0.length
                r2 = 0
                r3 = 0
            Lc:
                if (r3 >= r1) goto L20
                java.io.Writer r4 = r11.U
                int r5 = r3 + 97
                char r5 = (char) r5
                r4.write(r5)
                java.io.Writer r4 = r11.U
                r5 = 44
                r4.write(r5)
                int r3 = r3 + 1
                goto Lc
            L20:
                java.io.Writer r1 = r11.U
                java.lang.String r3 = "v,t="
                r1.write(r3)
                int r1 = r0.length
                r3 = 0
            L29:
                if (r3 >= r1) goto L43
                java.io.Writer r4 = r11.U
                r5 = 39
                r4.write(r5)
                java.io.Writer r4 = r11.U
                r5 = r0[r3]
                r4.write(r5)
                java.io.Writer r4 = r11.U
                java.lang.String r5 = "',"
                r4.write(r5)
                int r3 = r3 + 1
                goto L29
            L43:
                java.io.Writer r1 = r11.U
                java.lang.String r3 = "nil\nv={"
                r1.write(r3)
                java.io.Writer r1 = r11.U
                java.util.Map r3 = r11.V
                java.util.List r4 = r11.W
                java.util.Iterator r4 = r4.iterator()
            L54:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto Lc1
                java.lang.Object r5 = r4.next()
                luaj.LuaTable r5 = (luaj.LuaTable) r5
                r6 = 1
                int r2 = r2 + r6
                java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
                r3.put(r5, r7)
                java.lang.String r7 = "{"
                r1.write(r7)
                luaj.LuaTable$i r5 = r5.s3()
            L72:
                boolean r7 = r5.c()
                if (r7 == 0) goto Lbb
                int r7 = r5.a()
                java.lang.String r8 = "]="
                java.lang.String r9 = "["
                if (r7 != 0) goto L95
                luaj.LuaValue r7 = r5.b()
                boolean r10 = r7 instanceof luaj.LuaTable
                if (r10 == 0) goto L8b
                goto L72
            L8b:
                r1.write(r9)
                r11.a3(r1, r0, r3, r7)
            L91:
                r1.write(r8)
                goto La4
            L95:
                if (r7 == r6) goto La2
                r1.write(r9)
                java.lang.String r7 = java.lang.Integer.toString(r7)
                r1.write(r7)
                goto L91
            La2:
                int r6 = r6 + 1
            La4:
                luaj.LuaValue r7 = r5.d()
                boolean r8 = r7 instanceof luaj.LuaTable
                if (r8 == 0) goto Lb2
                java.lang.String r7 = "nil"
                r1.write(r7)
                goto Lb5
            Lb2:
                r11.a3(r1, r0, r3, r7)
            Lb5:
                java.lang.String r7 = ";"
                r1.write(r7)
                goto L72
            Lbb:
                java.lang.String r5 = "};"
                r1.write(r5)
                goto L54
            Lc1:
                java.lang.String r0 = "}"
                r1.write(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: luaj.lib.GgLib.saveVariable.Z2():void");
        }

        private void a3(Writer writer, String[] strArr, Map map, LuaValue luaValue) throws IOException {
            if (luaValue instanceof LuaTable) {
                writer.write("v[");
                writer.write(Integer.toString(((Integer) map.get(luaValue)).intValue()));
                writer.write(93);
            } else {
                if (!(luaValue instanceof LuaString)) {
                    writer.write(luaValue.g0());
                    return;
                }
                String strG0 = luaValue.g0();
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    if (strG0.equals(strArr[i])) {
                        writer.write(i + 97);
                        return;
                    }
                }
                b3(writer, strG0);
            }
        }

        /*  JADX ERROR: JadxRuntimeException in pass: o
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
            	at ba.k.h(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:720)
            	at ba.d.a(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:540)
            	at ba.d.a(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:692)
            	at ba.c.g(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:1093)
            	at ba.d.a(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:224)
            	at aa.o.c(r8-map-id-5336d296fbf3284427aba3c9406dc63d81d5d24d9edcf157bc560c004a742559:44)
            */
        private java.lang.Appendable b3(java.lang.Appendable r6, java.lang.String r7) throws java.io.IOException {
            /*
                r5 = this;
                if (r6 != 0) goto L7
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
            L7:
                r0 = 39
                r6.append(r0)
                int r1 = r7.length()
                r2 = 0
            L11:
                if (r2 >= r1) goto L3f
                char r3 = r7.charAt(r2)
                r4 = 92
                if (r3 == r0) goto L38
                if (r3 == r4) goto L38
                switch(r3) {
                    case 7: goto L36;
                    case 8: goto L33;
                    case 9: goto L30;
                    case 10: goto L2d;
                    case 11: goto L2a;
                    case 12: goto L27;
                    case 13: goto L24;
                    default: goto L20;
                }
            L20:
                r6.append(r3)
                goto L3c
            L24:
                r3 = 114(0x72, float:1.6E-43)
                goto L38
            L27:
                r3 = 102(0x66, float:1.43E-43)
                goto L38
            L2a:
                r3 = 118(0x76, float:1.65E-43)
                goto L38
            L2d:
                r3 = 110(0x6e, float:1.54E-43)
                goto L38
            L30:
                r3 = 116(0x74, float:1.63E-43)
                goto L38
            L33:
                r3 = 98
                goto L38
            L36:
                r3 = 97
            L38:
                r6.append(r4)
                goto L20
            L3c:
                int r2 = r2 + 1
                goto L11
            L3f:
                r6.append(r0)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: luaj.lib.GgLib.saveVariable.b3(java.lang.Appendable, java.lang.String):java.lang.Appendable");
        }

        private void c3(LuaValue luaValue, RandomAccessFile randomAccessFile) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new a(randomAccessFile)), 65536);
                this.U = bufferedWriter;
                if (luaValue instanceof LuaTable) {
                    this.V = new HashMap();
                    X2((LuaTable) luaValue);
                    this.W = new ArrayList(this.V.keySet());
                    Z2();
                    Y2();
                    bufferedWriter.write("\nreturn v[" + this.V.get(luaValue) + "]\n");
                    this.V = null;
                } else {
                    if (luaValue instanceof LuaString) {
                        bufferedWriter.write("return ");
                        b3(bufferedWriter, luaValue.g0());
                    } else {
                        bufferedWriter.write("return ");
                        bufferedWriter.write(luaValue.g0());
                    }
                    bufferedWriter.write(10);
                }
                bufferedWriter.close();
                this.U = null;
                this.V = null;
                this.W = null;
            } catch (Throwable th) {
                this.U = null;
                this.V = null;
                this.W = null;
                throw th;
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public Varargs invoke(Varargs varargs) {
            LuaValue luaValueV = varargs.v(1);
            String strE = varargs.E(2);
            this.T.L3(strE);
            try {
                RandomAccessFile randomAccessFileF = d.f(new File(strE), this.T.Z);
                if (randomAccessFileF == null) {
                    this.T.S3();
                    return LuaValue.K2("File '" + strE + "' can not be written");
                }
                try {
                    c3(luaValueV, randomAccessFileF);
                    try {
                        randomAccessFileF.close();
                    } catch (IOException unused) {
                    }
                    this.T.S3();
                    return LuaValue.f255c;
                } catch (Throwable th) {
                    try {
                        LuaString luaStringK2 = LuaValue.K2(th.toString());
                        try {
                            randomAccessFileF.close();
                        } catch (IOException unused2) {
                        }
                        this.T.S3();
                        return luaStringK2;
                    } catch (Throwable th2) {
                        try {
                            randomAccessFileF.close();
                        } catch (IOException unused3) {
                        }
                        this.T.S3();
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                this.T.S3();
                return LuaValue.K2(e2.toString());
            }
        }
    }
}
