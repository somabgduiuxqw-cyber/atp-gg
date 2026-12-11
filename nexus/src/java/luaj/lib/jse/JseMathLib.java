package luaj.lib.jse;

import luaj.LuaValue;
import luaj.lib.MathLib;
import luaj.lib.TwoArgFunction;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class JseMathLib extends MathLib {

    static final class acos extends MathLib.UnaryOp {
        acos() {
        }

        protected double a(double d2) {
            return Math.acos(d2);
        }
    }

    static final class asin extends MathLib.UnaryOp {
        asin() {
        }

        protected double a(double d2) {
            return Math.asin(d2);
        }
    }

    static final class atan2 extends TwoArgFunction {
        atan2() {
        }

        @Override // luaj.lib.TwoArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            return LuaValue.J2(Math.atan2(luaValue.x0(), luaValue2.F1(1.0d)));
        }
    }

    static final class cosh extends MathLib.UnaryOp {
        cosh() {
        }

        protected double a(double d2) {
            return Math.cosh(d2);
        }
    }

    static final class exp extends MathLib.UnaryOp {
        exp() {
        }

        protected double a(double d2) {
            return Math.exp(d2);
        }
    }

    static final class log extends TwoArgFunction {
        log() {
        }

        @Override // luaj.lib.TwoArgFunction, luaj.lib.LibFunction, luaj.LuaValue
        public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            double dLog = Math.log(luaValue.x0());
            double dF1 = luaValue2.F1(2.718281828459045d);
            if (dF1 != 2.718281828459045d) {
                dLog /= Math.log(dF1);
            }
            return LuaValue.J2(dLog);
        }
    }

    static final class pow extends MathLib.BinaryOp {
        pow() {
        }

        protected double a(double d2, double d3) {
            return Math.pow(d2, d3);
        }
    }

    static final class sinh extends MathLib.UnaryOp {
        sinh() {
        }

        protected double a(double d2) {
            return Math.sinh(d2);
        }
    }

    static final class tanh extends MathLib.UnaryOp {
        tanh() {
        }

        protected double a(double d2) {
            return Math.tanh(d2);
        }
    }

    @Override // luaj.lib.MathLib, luaj.lib.TwoArgFunction, luaj.lib.LibFunction, luaj.LuaValue
    public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
        super.call(luaValue, luaValue2);
        LuaValue luaValueU1 = luaValue2.U1("math");
        luaValueU1.i2("acos", new acos());
        luaValueU1.i2("asin", new asin());
        atan2 atan2Var = new atan2();
        luaValueU1.i2("atan", atan2Var);
        luaValueU1.i2("atan2", atan2Var);
        luaValueU1.i2("cosh", new cosh());
        luaValueU1.i2("exp", new exp());
        luaValueU1.i2("log", new log());
        luaValueU1.i2("pow", new pow());
        luaValueU1.i2("sinh", new sinh());
        luaValueU1.i2("tanh", new tanh());
        return luaValueU1;
    }

    public double dpow_lib(double d2, double d3) {
        return Math.pow(d2, d3);
    }
}
