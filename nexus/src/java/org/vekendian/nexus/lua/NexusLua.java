package org.vekendian.nexus.lua;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.ext.Tools;
import android.ext.b2;
import android.ext.f;
import android.ext.n2;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import luaj.Globals;
import luaj.Hlp;
import luaj.LuaDouble;
import luaj.LuaString;
import luaj.LuaTable;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.lib.VarArgFunction;
import luaj.lib.jse.CoerceJavaToLua;
import org.vekendian.nexus.modules.LuaBridge;
import org.vekendian.nexus.modules.NexusHost;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public final class NexusLua {

    public final class Modules {

        public final class Cls extends VarArgFunction {
            private final String id;

            public Cls(String str) {
                this.id = str;
            }

            @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
            public Varargs invoke(Varargs varargs) {
                LuaValue luaValueD0 = varargs.d0(2, LuaValue.f255c);
                if (luaValueD0.n1()) {
                    String strB0 = luaValueD0.B0();
                    Class clsClassForNameInDexes = Hlp.classForNameInDexes(this.id + "." + strB0);
                    if (clsClassForNameInDexes != null || (clsClassForNameInDexes = Hlp.classForNameInDexes(strB0)) != null) {
                        return CoerceJavaToLua.coerce(clsClassForNameInDexes);
                    }
                }
                return LuaValue.f255c;
            }
        }

        public final class Fn extends VarArgFunction {
            private final String op;
            private final String script;

            public Fn(String str, String str2) {
                this.script = str;
                this.op = str2;
            }

            private static byte[] contentBytes(LuaTable luaTable) {
                LuaValue luaValueU0 = luaTable.U0(LuaValue.K2("content"));
                if (!(luaValueU0 instanceof LuaString)) {
                    return null;
                }
                LuaString luaString = (LuaString) luaValueU0;
                byte[] bArr = luaString.P;
                int i = luaString.Q;
                return Arrays.copyOfRange(bArr, i, i + luaString.R);
            }

            private static Varargs error(String str) {
                return LuaValue.O2(new LuaValue[]{LuaValue.f255c, LuaValue.K2(str)});
            }

            private static Varargs result(Object obj) {
                return obj == null ? LuaValue.f256d : obj instanceof String[] ? table((String[]) obj) : error((String) obj);
            }

            private static String stringField(LuaTable luaTable, String str) {
                LuaValue luaValueU0 = luaTable.U0(LuaValue.K2(str));
                if (luaValueU0.l1()) {
                    return luaValueU0.g0();
                }
                return null;
            }

            private static LuaTable table(String[] strArr) {
                LuaTable luaTable = new LuaTable();
                for (int i = 0; i < strArr.length; i++) {
                    String[] strArrSplit = strArr[i].split("\t", -1);
                    LuaTable luaTable2 = new LuaTable();
                    luaTable2.i2("path", LuaValue.K2(strArrSplit[0]));
                    luaTable2.i2("name", LuaValue.K2(strArrSplit[1]));
                    luaTable2.i2("id", LuaValue.K2(strArrSplit[2]));
                    luaTable2.i2("state", LuaValue.K2(strArrSplit[3]));
                    luaTable2.i2("version", LuaValue.K2(strArrSplit[4]));
                    luaTable2.i2("autostart", strArrSplit[5].equals("true") ? LuaValue.f256d : LuaValue.f255c);
                    luaTable2.i2("type", LuaValue.K2(strArrSplit[6]));
                    luaTable2.i2("description", LuaValue.K2(strArrSplit[7]));
                    luaTable2.i2("message", LuaValue.K2(strArrSplit[8]));
                    luaTable.Y1(i + 1, luaTable2);
                }
                return luaTable;
            }

            private static Varargs tableInstall(LuaTable luaTable, String str) {
                Object objInstallPath;
                byte[] bArrContentBytes = contentBytes(luaTable);
                String strStringField = stringField(luaTable, "path");
                if (str != null) {
                    strStringField = str;
                }
                String strStringField2 = stringField(luaTable, "name");
                String strStringField3 = stringField(luaTable, "description");
                String strStringField4 = stringField(luaTable, "version");
                String strStringField5 = stringField(luaTable, "type");
                if (bArrContentBytes != null) {
                    objInstallPath = LuaBridge.installBytes(bArrContentBytes, strStringField2, strStringField3, strStringField4, strStringField5);
                } else {
                    if (strStringField == null) {
                        return error("missing module path");
                    }
                    objInstallPath = LuaBridge.installPath(strStringField, strStringField2, strStringField3, strStringField4, strStringField5);
                }
                return result(objInstallPath);
            }

            @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
            public Varargs invoke(Varargs varargs) {
                if (!LuaBridge.ready()) {
                    return error("module system is not running");
                }
                if (!Perm.check(this.script, this.op)) {
                    return error("permission denied");
                }
                LuaValue luaValueD0 = varargs.U() > 0 ? varargs.d0(1, LuaValue.f255c) : LuaValue.K2("");
                if (this.op.equals("modules.install")) {
                    if (luaValueD0 instanceof LuaTable) {
                        return tableInstall((LuaTable) luaValueD0, null);
                    }
                    if (varargs.U() >= 2) {
                        LuaValue luaValueD02 = varargs.d0(2, LuaValue.f255c);
                        if (luaValueD02 instanceof LuaTable) {
                            return tableInstall((LuaTable) luaValueD02, luaValueD0.B0());
                        }
                    }
                }
                return result(LuaBridge.call(this.script, this.op, luaValueD0.B0()));
            }
        }

        public final class Import extends VarArgFunction {
            final LuaValue env;
            private final String script;

            public Import(String str, LuaValue luaValue) {
                this.script = str;
                this.env = luaValue;
            }

            private static LuaTable classTable(String str) {
                LuaTable luaTable = new LuaTable();
                LuaTable luaTable2 = new LuaTable();
                luaTable2.i2("__index", new Cls(str));
                luaTable.k2(luaTable2);
                return luaTable;
            }

            private static Varargs error(String str) {
                return LuaValue.O2(new LuaValue[]{LuaValue.f255c, LuaValue.K2(str)});
            }

            private boolean registerLoader(String str) {
                Object objCall = LuaBridge.call(this.script, "modules.loader", str);
                if (!(objCall instanceof ClassLoader)) {
                    return false;
                }
                Hlp.registerDex((ClassLoader) objCall);
                return true;
            }

            @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
            public Varargs invoke(Varargs varargs) {
                if (!LuaBridge.ready()) {
                    return error("module system is not running");
                }
                String strB0 = varargs.d0(1, LuaValue.f255c).B0();
                if (!Perm.check(this.script, "modules.import")) {
                    return error("permission denied");
                }
                Object objCall = LuaBridge.call(this.script, "modules.spec", strB0);
                if (objCall != null) {
                    if (objCall instanceof String) {
                        return error((String) objCall);
                    }
                    String[] strArr = (String[]) objCall;
                    if (strArr.length > 0) {
                        LuaTable luaTable = new LuaTable();
                        for (String str : strArr) {
                            String[] strArrSplit = str.split("\t");
                            if (strArrSplit.length >= 3) {
                                luaTable.i2(strArrSplit[0], new Jfn(this.script, strB0, strArrSplit));
                            }
                        }
                        registerLoader(strB0);
                        luaTable.k2(classTable(strB0));
                        return luaTable;
                    }
                    if (registerLoader(strB0)) {
                        return classTable(strB0);
                    }
                }
                Object objCall2 = LuaBridge.call(this.script, "modules.source", strB0);
                if (objCall2 != null) {
                    if (objCall2 instanceof String) {
                        return error((String) objCall2);
                    }
                    String[] strArr2 = (String[]) objCall2;
                    if (strArr2.length == 2) {
                        String str2 = strArr2[0];
                        if (str2.equals("r")) {
                            try {
                                InputStream byteArrayInputStream = new ByteArrayInputStream(strArr2[1].getBytes());
                                String str3 = "nexus.modules.import:" + strB0;
                                Globals globals = (Globals) this.env;
                                return globals.O3(byteArrayInputStream, str3, "t", globals).call();
                            } catch (Throwable th) {
                                return error(th.toString());
                            }
                        }
                        if (str2.equals("e")) {
                            return error(strArr2[1]);
                        }
                    }
                }
                return error("nothing importable at " + strB0);
            }
        }

        public final class Jfn extends VarArgFunction {
            private final String jar;
            private final String method;
            private final String pspec;
            private final String ret;
            private final String script;

            public Jfn(String str, String str2, String[] strArr) {
                this.script = str;
                this.jar = str2;
                String str3 = "";
                String str4 = "";
                String str5 = "";
                if (strArr.length >= 3) {
                    str3 = strArr[0];
                    str4 = strArr[1];
                    str5 = strArr[2];
                }
                this.method = str3;
                this.pspec = str4;
                this.ret = str5;
            }

            private static Varargs error(String str) {
                return LuaValue.O2(new LuaValue[]{LuaValue.f255c, LuaValue.K2(str)});
            }

            /* JADX WARN: Not initialized variable reg: 0, insn: 0x0006: INVOKE (r4 I:int) = (r0 I:java.lang.String) VIRTUAL call: java.lang.String.length():int A[MD:():int (c)], block:B:2:0x0000 */
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
            private static String escape(String str) {
                ?? length;
                String str2;
                StringBuilder sb = new StringBuilder();
                int length2 = length.length();
                for (int i = 0; i < length2; i++) {
                    char cCharAt = length.charAt(i);
                    if (cCharAt == '\\') {
                        str2 = "\\\\";
                    } else if (cCharAt == '\t') {
                        str2 = "\\t";
                    } else if (cCharAt != '\n') {
                        sb.append(cCharAt);
                    } else {
                        str2 = "\\n";
                    }
                    sb.append(str2);
                }
                return sb.toString();
            }

            @Override // luaj.lib.VarArgFunction, luaj.lib.LibFunction, luaj.LuaValue
            public Varargs invoke(Varargs varargs) {
                if (!LuaBridge.ready()) {
                    return error("module system is not running");
                }
                if (!Perm.check(this.script, "modules.import")) {
                    return error("permission denied");
                }
                int iU = varargs.U();
                StringBuilder sb = new StringBuilder();
                sb.append(this.jar);
                sb.append('\t');
                sb.append(this.method);
                sb.append('\t');
                sb.append(this.pspec);
                sb.append('\t');
                for (int i = 1; i <= iU; i++) {
                    if (i != 1) {
                        sb.append('\t');
                    }
                    LuaValue luaValueD0 = varargs.d0(i, LuaValue.f255c);
                    if (luaValueD0 != LuaValue.f255c) {
                        sb.append(escape(luaValueD0.B0()));
                    }
                }
                Object objCall = LuaBridge.call(this.script, "modules.invoke", sb.toString());
                if (objCall == null) {
                    return LuaValue.f256d;
                }
                if (!(objCall instanceof String[])) {
                    return error((String) objCall);
                }
                String[] strArr = (String[]) objCall;
                if (strArr.length == 2) {
                    String str = strArr[0];
                    if (str.equals("e")) {
                        return error(strArr[1]);
                    }
                    if (str.equals("r")) {
                        String str2 = strArr[1];
                        char cCharAt = this.ret.charAt(0);
                        if (cCharAt != 'v') {
                            if (cCharAt != 's') {
                                if (cCharAt == 'n') {
                                    try {
                                        return LuaDouble.J2(Double.parseDouble(str2));
                                    } catch (NumberFormatException e2) {
                                        return error("not a number returned by module: ".concat(e2.toString()));
                                    }
                                }
                                if (cCharAt == 'b') {
                                    if (!str2.equals("true")) {
                                        return LuaValue.f257e;
                                    }
                                }
                            }
                            return LuaValue.K2(str2);
                        }
                        return LuaValue.f256d;
                    }
                }
                return error("malformed result from module");
            }
        }

        public static void install(String str, LuaValue luaValue, LuaValue luaValue2) {
            if (luaValue != null) {
                LuaTable luaTable = new LuaTable();
                luaTable.i2("install", new Fn(str, "modules.install"));
                luaTable.i2("uninstall", new Fn(str, "modules.uninstall"));
                luaTable.i2("list", new Fn(str, "modules.list"));
                luaTable.i2("import", new Import(str, luaValue2));
                luaValue.i2("modules", luaTable);
            }
        }
    }

    public final class Perm {

        public final class Ask implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, Runnable {
            private volatile byte decision;
            private final CountDownLatch latch;
            private final String op;
            private volatile boolean remember;
            private final String script;

            public Ask(String str, String str2, CountDownLatch countDownLatch) {
                this.script = str;
                this.op = str2;
                this.latch = countDownLatch;
            }

            public boolean allowed() {
                return this.decision == 1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i == -1) {
                    this.decision = (byte) 1;
                    this.remember = false;
                } else if (i != -3) {
                    this.decision = (byte) 2;
                } else {
                    this.decision = (byte) 1;
                    this.remember = true;
                }
                this.latch.countDown();
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                this.latch.countDown();
            }

            public boolean remember() {
                return this.remember;
            }

            @Override // java.lang.Runnable
            public void run() {
                AlertDialog.Builder builderDialogBuilder = NexusHost.dialogBuilder();
                if (builderDialogBuilder != null) {
                    AlertDialog alertDialogCreate = builderDialogBuilder.setCustomTitle(Tools.h0(b2.f(2131297138))).setMessage(LuaBridge.permMessage(2131297139, this.script, this.op)).setPositiveButton(b2.f(2131297140), this).setNeutralButton(b2.f(2131297141), this).setNegativeButton(b2.f(2131297142), this).create();
                    f.k(alertDialogCreate, this);
                    f.m(alertDialogCreate);
                }
            }
        }

        public static boolean check(String str, String str2) {
            if (LuaBridge.policy(str, str2) == 1) {
                return true;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ask ask = new Ask(str, str2, countDownLatch);
            n2.i(ask);
            try {
                countDownLatch.await(600000L, TimeUnit.MILLISECONDS);
                if (!ask.allowed()) {
                    return false;
                }
                if (!ask.remember()) {
                    return true;
                }
                LuaBridge.remember(str, str2);
                return true;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
    }

    public static void install(String str, LuaValue luaValue) {
        if (luaValue != null) {
            LuaTable luaTable = new LuaTable();
            luaTable.i2("version", LuaValue.K2("1.0.0"));
            luaValue.i2("nexus", luaTable);
            Modules.install(str, luaTable, luaValue);
        }
    }
}
