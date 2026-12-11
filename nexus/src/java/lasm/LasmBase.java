package lasm;

import luaj.LuaValue;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public abstract class LasmBase {

    static class Const extends Internal {
        Const(e.f fVar) {
            super(fVar, LasmBase.e(fVar));
        }
    }

    static class Internal extends LuaValue {
        int P;
        e.f Q;

        Internal(e.f fVar, int i) {
            this.Q = fVar;
            this.P = i;
        }

        @Override // luaj.LuaValue
        public int C2() {
            return this.P;
        }

        @Override // luaj.LuaValue
        public String D2() {
            return null;
        }
    }

    static class U extends Internal {
        U(e.f fVar) {
            super(fVar, LasmBase.f(fVar, 1));
        }
    }

    static class V extends Internal {
        V(e.f fVar) {
            super(fVar, LasmBase.f(fVar, 1));
        }
    }

    static void a(V v, V v2, int i) {
    }

    static void b(V v, V v2) {
        if (v.P == v2.P) {
            return;
        }
        throw new e.b(v2.Q, "Register must be " + v.Q.f85f);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(java.lang.Throwable r6, java.lang.String r7, boolean r8) throws java.io.IOException {
        /*
            boolean r0 = r6 instanceof e.b
            r1 = 0
            if (r0 == 0) goto Le
            e.b r6 = (e.b) r6
            e.f r6 = r6.f69a
        L9:
            int r0 = r6.f81b
            int r6 = r6.f82c
            goto L26
        Le:
            boolean r0 = r6 instanceof e.d
            if (r0 == 0) goto L19
            e.d r6 = (e.d) r6
            e.f r6 = r6.f69a
            e.f r6 = r6.f86g
            goto L9
        L19:
            boolean r0 = r6 instanceof lasm.c
            if (r0 == 0) goto L24
            lasm.c r6 = (lasm.c) r6
            int r0 = r6.f177b
            int r6 = r6.f178c
            goto L26
        L24:
            r6 = 0
            r0 = 0
        L26:
            java.lang.String r2 = ""
            if (r0 <= 0) goto L99
            java.io.BufferedReader r3 = new java.io.BufferedReader
            java.io.InputStreamReader r4 = new java.io.InputStreamReader
            java.io.FileInputStream r5 = new java.io.FileInputStream
            r5.<init>(r7)
            r4.<init>(r5)
            r3.<init>(r4)
            r7 = 0
        L3a:
            java.lang.String r4 = r3.readLine()
            if (r4 == 0) goto L96
            int r7 = r7 + 1
            if (r7 != r0) goto L3a
            java.lang.String r7 = "\n"
            if (r8 == 0) goto L6e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            int r6 = r6 + (-1)
            java.lang.String r0 = r4.substring(r1, r6)
            r8.append(r0)
            r0 = 8291(0x2063, float:1.1618E-41)
            r8.append(r0)
            java.lang.String r6 = r4.substring(r6)
            r8.append(r6)
            r8.append(r7)
        L68:
            java.lang.String r6 = r8.toString()
            r2 = r6
            goto L96
        L6e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            r8.append(r4)
            r8.append(r7)
            java.lang.String r7 = new java.lang.String
            int r6 = r6 + (-1)
            char[] r6 = new char[r6]
            r7.<init>(r6)
            java.lang.String r6 = "\u0000"
            java.lang.String r0 = "_"
            java.lang.String r6 = r7.replace(r6, r0)
            r8.append(r6)
            java.lang.String r6 = "^\n"
            r8.append(r6)
            goto L68
        L96:
            r3.close()
        L99:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: lasm.LasmBase.c(java.lang.Throwable, java.lang.String, boolean):java.lang.String");
    }

    static int d(e.f fVar) throws e.b {
        try {
            return (int) Long.parseLong(fVar.f85f.substring(2), 16);
        } catch (NumberFormatException e2) {
            throw new e.b(fVar, "Failed parse '" + fVar.f85f + "' as hex", e2);
        }
    }

    static int e(e.f fVar) {
        return f(fVar, 0);
    }

    static int f(e.f fVar, int i) throws e.b {
        try {
            return Integer.parseInt(fVar.f85f.substring(i));
        } catch (NumberFormatException e2) {
            throw new e.b(fVar, "Failed parse '" + fVar.f85f + "' as integer", e2);
        }
    }

    static int g(e.f fVar, int i) throws e.b {
        int iF = f(fVar, 0);
        if (iF <= i) {
            return iF;
        }
        throw new e.b(fVar, "'" + fVar.f85f + "' parsed as " + iF + " out of possible range [0; " + i + "]");
    }

    static long h(e.f fVar) throws e.b {
        try {
            return Long.parseLong(fVar.f85f);
        } catch (NumberFormatException e2) {
            throw new e.b(fVar, "Failed parse '" + fVar.f85f + "' as long", e2);
        }
    }

    static LuaValue i(e.f fVar) throws e.b {
        try {
            return LuaValue.P1(fVar.f85f, LuaValue.f259g);
        } catch (NumberFormatException e2) {
            throw new e.b(fVar, "Failed parse '" + fVar.f85f + "' as Lua number", e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static luaj.LuaString j(e.f r16) throws e.b {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lasm.LasmBase.j(e.f):luaj.LuaString");
    }
}
