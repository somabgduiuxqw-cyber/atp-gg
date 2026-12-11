package luaj.lib.jse;

import android.ext.Tools;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import luaj.LuaValue;
import luaj.Varargs;
import luaj.lib.OsLib;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class JseOsLib extends OsLib {
    public static final int EXEC_ERROR = -3;
    public static final int EXEC_INTERRUPTED = -2;
    public static final int EXEC_IOEXCEPTION = 1;
    private static long cnt;

    protected String T() {
        try {
            return File.createTempFile(".gg.", ".tmp").getAbsolutePath();
        } catch (IOException unused) {
            synchronized (JseOsLib.class) {
                long j = cnt;
                cnt = 1 + j;
                return Tools.b0() + "/" + (".gg." + j + ".tmp");
            }
        }
    }

    protected void a(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            throw new IOException("No such file or directory");
        }
        if (!file.delete()) {
            throw new IOException("Failed to delete");
        }
    }

    protected void a(String str, String str2) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            throw new IOException("No such file or directory");
        }
        if (!file.renameTo(new File(str2))) {
            throw new IOException("Failed to rename");
        }
    }

    protected Varargs c(String str) {
        int iWaitFor;
        try {
            iWaitFor = new JseProcess(str, (InputStream) null, this.T.c0, this.T.d0).waitFor();
        } catch (IOException unused) {
            iWaitFor = 1;
        } catch (InterruptedException unused2) {
            iWaitFor = -2;
        } catch (Throwable unused3) {
            iWaitFor = -3;
        }
        return iWaitFor == 0 ? LuaValue.M2(LuaValue.f256d, LuaValue.K2("exit"), LuaValue.f259g) : LuaValue.M2(LuaValue.f255c, LuaValue.K2("signal"), LuaValue.I2(iWaitFor));
    }

    protected String d(String str) {
        String str2 = System.getenv(str);
        return str2 != null ? str2 : System.getProperty(str);
    }
}
