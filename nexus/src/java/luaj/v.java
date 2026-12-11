package luaj;

import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: compiled from: src */
/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
abstract class v extends Varargs implements ae {
    public abstract int a(int i);

    abstract v a_(LuaValue luaValue);

    public abstract boolean b(LuaValue luaValue);

    public abstract LuaValue c();

    public abstract LuaValue t_();

    v() {
    }

    @Override // luaj.ad
    public int b(int i) {
        return 0;
    }

    public LuaValue c(int i) {
        switch (i) {
            case 1:
                return c();
            case ModuleInfo.STATE_FINISHED /* 2 */:
                return t_();
            default:
                return LuaValue.f255c;
        }
    }

    @Override // luaj.Varargs
    public int U() {
        return 2;
    }

    public Varargs f() {
        return this;
    }

    @Override // luaj.Varargs
    public LuaValue w() {
        return c();
    }

    @Override // luaj.Varargs
    public Varargs e0(int i) {
        switch (i) {
            case 1:
            default:
                return this;
            case ModuleInfo.STATE_FINISHED /* 2 */:
                return t_();
        }
    }

    @Override // luaj.ad
    public ae a() {
        return this;
    }

    @Override // luaj.ad
    public ad u_() {
        return null;
    }

    @Override // luaj.ae, luaj.ad
    public ae call(LuaValue luaValue) {
        if (b(luaValue)) {
            return this;
        }
        return null;
    }

    @Override // luaj.ad
    public ad a(ae aeVar, LuaValue luaValue) {
        return a_(luaValue);
    }

    @Override // luaj.ad
    public ad a(ad adVar) {
        return new aa(this, adVar);
    }

    @Override // luaj.ad
    public ad a(ae aeVar) {
        return new t(c(), null, null);
    }

    @Override // luaj.ad
    public ad b(ad adVar) {
        return adVar != null ? new aa(this, adVar) : this;
    }
}
