package luaj.lib.jse;

import luaj.d;
import luaj.lib.StringLib;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class JseStringLib extends StringLib {
    protected String format(String str, double d2) {
        try {
            return String.format(str, Double.valueOf(d2));
        } catch (Throwable th) {
            throw new d(th);
        }
    }
}
