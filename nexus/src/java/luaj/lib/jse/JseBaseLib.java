package luaj.lib.jse;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import luaj.LuaValue;
import luaj.lib.BaseLib;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class JseBaseLib extends BaseLib {
    public InputStream c(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return super.u(str);
        }
        try {
            return new BufferedInputStream(new FileInputStream(file));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // luaj.lib.BaseLib, luaj.lib.TwoArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        super.call(luaValue, luaValue2);
        luaValue2.z0().STDIN = System.in;
        return luaValue2;
    }
}
