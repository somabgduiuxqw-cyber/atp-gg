package e;

import java.io.IOException;
import java.io.PrintStream;
import org.vekendian.nexus.api.ModuleInfo;

/* JADX INFO: loaded from: /storage/emulated/0/Documents/jadec/sources/org.vekendian.nexus/dex-files/0.dex */
public class c implements a {
    static final long[] m = {-2, -1, -1, -1};
    static final long[] n = {0, 0, -1, -1};
    static final int[] o = {3, 0, 5, 49, 33, 34, 39, 40, 44, 45, 1, 2, 1, 2, 0, 5, 46, 3, 0, 5, 27, 32, 22, 24, 25, 17, 19, 20, 33, 34, 39, 40, 30, 31, 37, 38, 41, 42, 50, 31, 32, 37, 38, 42, 43, 1, 2, 44, 3, 0, 5, 25, 30, 20, 22, 23, 15, 17, 18, 31, 32, 37, 38, 47, 48, 28, 29, 35, 36, 39, 40, 37, 50, 39, 40, 45, 46, 32, 33, 1, 2, 37, 26, 38, 34, 3, 0, 5, 39, 40, 45, 46, 29, 30, 43, 44, 51, 35, 36, 41, 42, 46, 47, 3, 4, 3, 4, 2, 7, 48, 5, 2, 7, 29, 34, 24, 26, 27, 19, 21, 22, 5, 2, 7, 35, 36, 41, 42, 32, 33};
    public static final String[] p = {"", null, null, null, null, "MOVE", "LOADK", "LOADBOOL", "LOADNIL", "GETUPVAL", "GETTABUP", "GETTABLE", "SETTABUP", "SETUPVAL", "SETTABLE", "NEWTABLE", "SELF", "ADD", "SUB", "MUL", "DIV", "MOD", "POW", "UNM", "NOT", "LEN", "CONCAT", "JMP", "EQ", "LT", "LE", "TEST", "TESTSET", "CALL", "TAILCALL", "RETURN", "FORLOOP", "FORPREP", "TFORCALL", "TFORLOOP", "SETLIST", "CLOSURE", "VARARG", "IDIV", "BNOT", "BAND", "BOR", "BXOR", "SHL", "SHR", "CONST", "FUNC[", "GOTO[", "OP", "SET_TOP", "SKIP_NEXT", "nil", "true", "false", null, null, null, ".source", ".linedefined", ".lastlinedefined", ".numparams", ".is_vararg", ".maxstacksize", ".upval", ".line", ".local", ".end local", ".func", ".end", null, "..", null, null, null, null, null, null, null, null, null, null, null, null, "[", "]"};
    public static final String[] q = {"STATE_NAME", "STATE_SINT", "STATE_V_NAME", "DEFAULT"};
    public static final int[] r = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1, -1, 0, 3, 3, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, -1, 3, -1, -1, -1, -1, 3, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    static final long[] s = {-31, 51642367};
    static final long[] t = {30, 0};
    static final long[] u = {16, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f64c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected char f67f;
    int i;
    int j;
    int k;
    int l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PrintStream f63b = System.out;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f65d = new int[52];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f66e = new int[104];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f68g = 3;
    int h = 3;

    public c(e eVar) {
        this.f64c = eVar;
    }

    private int A(long j, long j2, long j3, long j4) {
        long j5 = j4 & j3;
        if (((j2 & j) | j5) == 0) {
            return E0(10, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'e') {
                if (cK == 'i') {
                    return E(j5, 1L);
                }
            } else if ((8 & j5) != 0) {
                return G0(12, 67);
            }
            return E0(11, 0L, j5);
        } catch (IOException unused) {
            J0(11, 0L, j5);
            return 12;
        }
    }

    private int A0(int i, int i2, int i3) {
        this.l = i2;
        this.k = i;
        try {
            this.f67f = this.f64c.k();
            return k(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private int B(long j, long j2, long j3, long j4) {
        long j5 = j4 & j3;
        if (((j2 & j) | j5) == 0) {
            return F0(10, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'e') {
                if (cK == 'i') {
                    return F(j5, 1L);
                }
            } else if ((8 & j5) != 0) {
                return G0(12, 67);
            }
            return F0(11, 0L, j5);
        } catch (IOException unused) {
            K0(11, 0L, j5);
            return 12;
        }
    }

    private int B0(int i, int i2, int i3) {
        this.l = i2;
        this.k = i;
        try {
            this.f67f = this.f64c.k();
            return l(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private int C(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return C0(11, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'n' ? C0(12, 0L, j3) : G(j3, 1L);
        } catch (IOException unused) {
            H0(12, 0L, j3);
            return 13;
        }
    }

    private final int C0(int i, long j, long j2) {
        return i(H0(i, j, j2), i + 1);
    }

    private int D(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return D0(11, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'n' ? D0(12, 0L, j3) : H(j3, 1L);
        } catch (IOException unused) {
            I0(12, 0L, j3);
            return 13;
        }
    }

    private final int D0(int i, long j, long j2) {
        return j(I0(i, j, j2), i + 1);
    }

    private int E(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return E0(11, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'n' ? E0(12, 0L, j3) : I(j3, 1L);
        } catch (IOException unused) {
            J0(12, 0L, j3);
            return 13;
        }
    }

    private final int E0(int i, long j, long j2) {
        return k(J0(i, j, j2), i + 1);
    }

    private int F(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return F0(11, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'n' ? F0(12, 0L, j3) : J(j3, 1L);
        } catch (IOException unused) {
            K0(12, 0L, j3);
            return 13;
        }
    }

    private final int F0(int i, long j, long j2) {
        return l(K0(i, j, j2), i + 1);
    }

    private int G(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return C0(12, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? C0(13, 0L, j3) : K(j3, 1L);
        } catch (IOException unused) {
            H0(13, 0L, j3);
            return 14;
        }
    }

    private int G0(int i, int i2) {
        this.l = i2;
        this.k = i;
        return i + 1;
    }

    private int H(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return D0(12, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? D0(13, 0L, j3) : L(j3, 1L);
        } catch (IOException unused) {
            I0(13, 0L, j3);
            return 14;
        }
    }

    private final int H0(int i, long j, long j2) {
        int i2;
        switch (i) {
            case ModuleInfo.STATE_IDLE /* 0 */:
                if ((576460752303423456L & j) != 0) {
                    this.l = 61;
                    return 1;
                }
                if ((14 & j) != 0) {
                    return 52;
                }
                return ((j & (-4611686018427387904L)) == 0 && (3071 & j2) == 0) ? -1 : 30;
            case 1:
                if ((9007201167343616L & j) != 0) {
                    return 1;
                }
                if ((j & 567453551136079840L) == 0) {
                    return -1;
                }
                if (this.k != 1) {
                    this.l = 61;
                    this.k = 1;
                }
                return 1;
            case ModuleInfo.STATE_FINISHED /* 2 */:
                if ((72972387913433088L & j) != 0) {
                    return 1;
                }
                if ((j & 494481163256201184L) == 0) {
                    return -1;
                }
                this.l = 61;
                i2 = 2;
                break;
                break;
            case ModuleInfo.STATE_STOPPED /* 3 */:
                if ((144317513247817760L & j) != 0) {
                    return 1;
                }
                if ((j & 350163650008383424L) == 0) {
                    return -1;
                }
                if (this.k != 3) {
                    this.l = 61;
                    this.k = 3;
                }
                return 1;
            case ModuleInfo.STATE_ERROR /* 4 */:
                if ((289356276058554432L & j) != 0) {
                    return 1;
                }
                if ((j & 54051978803740544L) == 0) {
                    return -1;
                }
                if (this.k != 4) {
                    this.l = 61;
                    this.k = 4;
                }
                return 1;
            case 5:
                if ((4432473358336L & j) != 0) {
                    return 1;
                }
                if ((j & 54047546330382208L) == 0) {
                    return -1;
                }
                this.l = 61;
                i2 = 5;
                break;
                break;
            case 6:
                if ((36029638832619136L & j) == 0) {
                    return (j & 18017907497763072L) != 0 ? 1 : -1;
                }
                this.l = 61;
                i2 = 6;
                break;
                break;
            case 7:
                if ((j & 36028797018963968L) == 0) {
                    return (j & 841813655168L) != 0 ? 1 : -1;
                }
                this.l = 61;
                i2 = 7;
                break;
                break;
            case 8:
                return (j & 36028797018963968L) != 0 ? 1 : -1;
            default:
                return -1;
        }
        this.k = i2;
        return 1;
    }

    private int I(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return E0(12, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? E0(13, 0L, j3) : M(j3, 1L);
        } catch (IOException unused) {
            J0(13, 0L, j3);
            return 14;
        }
    }

    private final int I0(int i, long j, long j2) {
        if (i != 0) {
            return -1;
        }
        if ((14 & j) != 0) {
            return 51;
        }
        return ((j & (-4611686018427387904L)) == 0 && (3071 & j2) == 0) ? -1 : 27;
    }

    private int J(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return F0(12, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? F0(13, 0L, j3) : N(j3, 1L);
        } catch (IOException unused) {
            K0(13, 0L, j3);
            return 14;
        }
    }

    private final int J0(int i, long j, long j2) {
        if (i != 0) {
            return -1;
        }
        if (((-4611686018427387904L) & j) == 0 && (j2 & 3071) == 0) {
            return (j & 14) != 0 ? 51 : -1;
        }
        return 26;
    }

    private int K(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return C0(13, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return (cK == 'd' && (1 & j3) != 0) ? G0(15, 64) : C0(14, 0L, j3);
        } catch (IOException unused) {
            H0(14, 0L, j3);
            return 15;
        }
    }

    private final int K0(int i, long j, long j2) {
        if (i != 0) {
            return -1;
        }
        if (((-4611686018427387904L) & j) == 0 && (j2 & 3071) == 0) {
            return (j & 14) != 0 ? 50 : -1;
        }
        return 28;
    }

    private int L(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return D0(13, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return (cK == 'd' && (1 & j3) != 0) ? G0(15, 64) : D0(14, 0L, j3);
        } catch (IOException unused) {
            I0(14, 0L, j3);
            return 15;
        }
    }

    private int M(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return E0(13, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return (cK == 'd' && (1 & j3) != 0) ? G0(15, 64) : E0(14, 0L, j3);
        } catch (IOException unused) {
            J0(14, 0L, j3);
            return 15;
        }
    }

    private int N(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return F0(13, 0L, j);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return (cK == 'd' && (1 & j3) != 0) ? G0(15, 64) : F0(14, 0L, j3);
        } catch (IOException unused) {
            K0(14, 0L, j3);
            return 15;
        }
    }

    private int O(long j, long j2) {
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != '.') {
                if (cK == 'A') {
                    return S(j, 39608188403712L, j2, 0L);
                }
                if (cK == 'X') {
                    return S(j, 140737488355328L, j2, 0L);
                }
                if (cK == 'a') {
                    return S(j, 288230376151711744L, j2, 0L);
                }
                if (cK == 'i') {
                    return S(j, 72057594037927936L, j2, 4L);
                }
                if (cK == 'u') {
                    return S(j, 0L, j2, 16L);
                }
                if (cK == 'H') {
                    return S(j, 844424930131968L, j2, 0L);
                }
                if (cK == 'I') {
                    return S(j, 1048576L, j2, 0L);
                }
                if (cK != 'T') {
                    if (cK == 'U') {
                        return S(j, 2251799814471680L, j2, 0L);
                    }
                    if (cK == 'e') {
                        return S(j, 0L, j2, 640L);
                    }
                    if (cK == 'f') {
                        return S(j, 0L, j2, 256L);
                    }
                    if (cK == 'r') {
                        return S(j, 144115188075855872L, j2, 0L);
                    }
                    if (cK == 's') {
                        return S(j, 4611686018427387904L, j2, 0L);
                    }
                    switch (cK) {
                        case 'D':
                            return S(j, 8796093153280L, j2, 0L);
                        case 'E':
                            if ((1073741824 & j) != 0) {
                                this.l = 30;
                                this.k = 1;
                            }
                            return S(j, 18015538856984064L, j2, 0L);
                        case 'F':
                            return S(j, 824633720832L, j2, 0L);
                        default:
                            switch (cK) {
                                case 'K':
                                    return S(j, 36028797018963968L, j2, 0L);
                                case 'L':
                                    return S(j, 2199023255552L, j2, 0L);
                                case 'M':
                                    return S(j, 134217728L, j2, 0L);
                                case 'N':
                                    return S(j, 17592194433024L, j2, 0L);
                                case 'O':
                                    return S(j, 5700074526999008L, j2, 0L);
                                case 'P':
                                    if ((9007199254740992L & j) != 0) {
                                        return y0(1, 53, 1);
                                    }
                                    break;
                                case 'Q':
                                    if ((268435456 & j) != 0) {
                                        return y0(1, 28, 1);
                                    }
                                    break;
                                default:
                                    switch (cK) {
                                        case 'l':
                                            return S(j, Long.MIN_VALUE, j2, 97L);
                                        case 'm':
                                            return S(j, 0L, j2, 8L);
                                        case 'n':
                                            return S(j, 0L, j2, 2L);
                                    }
                            }
                            break;
                    }
                } else if ((536870912 & j) != 0) {
                    return y0(1, 29, 1);
                }
            } else if ((2048 & j2) != 0) {
                return G0(1, 75);
            }
            return C0(0, j, j2);
        } catch (IOException unused) {
            H0(0, j, j2);
            return 1;
        }
    }

    private int P(long j, long j2) {
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != '.') {
                if (cK == 'A') {
                    return T(j, 39608188403712L, j2, 0L);
                }
                if (cK == 'X') {
                    return T(j, 140737488355328L, j2, 0L);
                }
                if (cK == 'a') {
                    return T(j, 288230376151711744L, j2, 0L);
                }
                if (cK == 'i') {
                    return T(j, 72057594037927936L, j2, 4L);
                }
                if (cK == 'u') {
                    return T(j, 0L, j2, 16L);
                }
                if (cK == 'H') {
                    return T(j, 844424930131968L, j2, 0L);
                }
                if (cK == 'I') {
                    return T(j, 1048576L, j2, 0L);
                }
                if (cK != 'T') {
                    if (cK == 'U') {
                        return T(j, 2251799814471680L, j2, 0L);
                    }
                    if (cK == 'e') {
                        return T(j, 0L, j2, 640L);
                    }
                    if (cK == 'f') {
                        return T(j, 0L, j2, 256L);
                    }
                    if (cK == 'r') {
                        return T(j, 144115188075855872L, j2, 0L);
                    }
                    if (cK == 's') {
                        return T(j, 4611686018427387904L, j2, 0L);
                    }
                    switch (cK) {
                        case 'D':
                            return T(j, 8796093153280L, j2, 0L);
                        case 'E':
                            if ((1073741824 & j) != 0) {
                                this.l = 30;
                                this.k = 1;
                            }
                            return T(j, 18015538856984064L, j2, 0L);
                        case 'F':
                            return T(j, 824633720832L, j2, 0L);
                        default:
                            switch (cK) {
                                case 'K':
                                    return T(j, 36028797018963968L, j2, 0L);
                                case 'L':
                                    return T(j, 2199023255552L, j2, 0L);
                                case 'M':
                                    return T(j, 134217728L, j2, 0L);
                                case 'N':
                                    return T(j, 17592194433024L, j2, 0L);
                                case 'O':
                                    return T(j, 5700074526999008L, j2, 0L);
                                case 'P':
                                    if ((9007199254740992L & j) != 0) {
                                        return G0(1, 53);
                                    }
                                    break;
                                case 'Q':
                                    if ((268435456 & j) != 0) {
                                        return G0(1, 28);
                                    }
                                    break;
                                default:
                                    switch (cK) {
                                        case 'l':
                                            return T(j, Long.MIN_VALUE, j2, 97L);
                                        case 'm':
                                            return T(j, 0L, j2, 8L);
                                        case 'n':
                                            return T(j, 0L, j2, 2L);
                                    }
                            }
                            break;
                    }
                } else if ((536870912 & j) != 0) {
                    return G0(1, 29);
                }
            } else if ((2048 & j2) != 0) {
                return G0(1, 75);
            }
            return D0(0, j, j2);
        } catch (IOException unused) {
            I0(0, j, j2);
            return 1;
        }
    }

    private int Q(long j, long j2) {
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != '.') {
                if (cK == 'A') {
                    return U(j, 39608188403712L, j2, 0L);
                }
                if (cK == 'X') {
                    return U(j, 140737488355328L, j2, 0L);
                }
                if (cK == 'a') {
                    return U(j, 288230376151711744L, j2, 0L);
                }
                if (cK == 'i') {
                    return U(j, 72057594037927936L, j2, 4L);
                }
                if (cK == 'u') {
                    return U(j, 0L, j2, 16L);
                }
                if (cK == 'H') {
                    return U(j, 844424930131968L, j2, 0L);
                }
                if (cK == 'I') {
                    return U(j, 1048576L, j2, 0L);
                }
                if (cK != 'T') {
                    if (cK == 'U') {
                        return U(j, 2251799814471680L, j2, 0L);
                    }
                    if (cK == 'e') {
                        return U(j, 0L, j2, 640L);
                    }
                    if (cK == 'f') {
                        return U(j, 0L, j2, 256L);
                    }
                    if (cK == 'r') {
                        return U(j, 144115188075855872L, j2, 0L);
                    }
                    if (cK == 's') {
                        return U(j, 4611686018427387904L, j2, 0L);
                    }
                    switch (cK) {
                        case 'D':
                            return U(j, 8796093153280L, j2, 0L);
                        case 'E':
                            if ((1073741824 & j) != 0) {
                                this.l = 30;
                                this.k = 1;
                            }
                            return U(j, 18015538856984064L, j2, 0L);
                        case 'F':
                            return U(j, 824633720832L, j2, 0L);
                        default:
                            switch (cK) {
                                case 'K':
                                    return U(j, 36028797018963968L, j2, 0L);
                                case 'L':
                                    return U(j, 2199023255552L, j2, 0L);
                                case 'M':
                                    return U(j, 134217728L, j2, 0L);
                                case 'N':
                                    return U(j, 17592194433024L, j2, 0L);
                                case 'O':
                                    return U(j, 5700074526999008L, j2, 0L);
                                case 'P':
                                    if ((9007199254740992L & j) != 0) {
                                        return G0(1, 53);
                                    }
                                    break;
                                case 'Q':
                                    if ((268435456 & j) != 0) {
                                        return G0(1, 28);
                                    }
                                    break;
                                default:
                                    switch (cK) {
                                        case 'l':
                                            return U(j, Long.MIN_VALUE, j2, 97L);
                                        case 'm':
                                            return U(j, 0L, j2, 8L);
                                        case 'n':
                                            return U(j, 0L, j2, 2L);
                                    }
                            }
                            break;
                    }
                } else if ((536870912 & j) != 0) {
                    return G0(1, 29);
                }
            } else if ((2048 & j2) != 0) {
                return G0(1, 75);
            }
            return E0(0, j, j2);
        } catch (IOException unused) {
            J0(0, j, j2);
            return 1;
        }
    }

    private int R(long j, long j2) {
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != '.') {
                if (cK == 'A') {
                    return V(j, 39608188403712L, j2, 0L);
                }
                if (cK == 'X') {
                    return V(j, 140737488355328L, j2, 0L);
                }
                if (cK == 'a') {
                    return V(j, 288230376151711744L, j2, 0L);
                }
                if (cK == 'i') {
                    return V(j, 72057594037927936L, j2, 4L);
                }
                if (cK == 'u') {
                    return V(j, 0L, j2, 16L);
                }
                if (cK == 'H') {
                    return V(j, 844424930131968L, j2, 0L);
                }
                if (cK == 'I') {
                    return V(j, 1048576L, j2, 0L);
                }
                if (cK != 'T') {
                    if (cK == 'U') {
                        return V(j, 2251799814471680L, j2, 0L);
                    }
                    if (cK == 'e') {
                        return V(j, 0L, j2, 640L);
                    }
                    if (cK == 'f') {
                        return V(j, 0L, j2, 256L);
                    }
                    if (cK == 'r') {
                        return V(j, 144115188075855872L, j2, 0L);
                    }
                    if (cK == 's') {
                        return V(j, 4611686018427387904L, j2, 0L);
                    }
                    switch (cK) {
                        case 'D':
                            return V(j, 8796093153280L, j2, 0L);
                        case 'E':
                            if ((1073741824 & j) != 0) {
                                this.l = 30;
                                this.k = 1;
                            }
                            return V(j, 18015538856984064L, j2, 0L);
                        case 'F':
                            return V(j, 824633720832L, j2, 0L);
                        default:
                            switch (cK) {
                                case 'K':
                                    return V(j, 36028797018963968L, j2, 0L);
                                case 'L':
                                    return V(j, 2199023255552L, j2, 0L);
                                case 'M':
                                    return V(j, 134217728L, j2, 0L);
                                case 'N':
                                    return V(j, 17592194433024L, j2, 0L);
                                case 'O':
                                    return V(j, 5700074526999008L, j2, 0L);
                                case 'P':
                                    if ((9007199254740992L & j) != 0) {
                                        return G0(1, 53);
                                    }
                                    break;
                                case 'Q':
                                    if ((268435456 & j) != 0) {
                                        return G0(1, 28);
                                    }
                                    break;
                                default:
                                    switch (cK) {
                                        case 'l':
                                            return V(j, Long.MIN_VALUE, j2, 97L);
                                        case 'm':
                                            return V(j, 0L, j2, 8L);
                                        case 'n':
                                            return V(j, 0L, j2, 2L);
                                    }
                            }
                            break;
                    }
                } else if ((536870912 & j) != 0) {
                    return G0(1, 29);
                }
            } else if ((2048 & j2) != 0) {
                return G0(1, 75);
            }
            return F0(0, j, j2);
        } catch (IOException unused) {
            K0(0, j, j2);
            return 1;
        }
    }

    private int S(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(0, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return W(j5, 448L, j6, 0L);
            }
            if (cK != 'B') {
                if (cK != 'D') {
                    if (cK == 'I') {
                        return W(j5, 36037610291855360L, j6, 0L);
                    }
                    if (cK == 'a') {
                        return W(j5, 0L, j6, 9L);
                    }
                    if (cK == 'i') {
                        return W(j5, Long.MIN_VALUE, j6, 32L);
                    }
                    if (cK == 'l') {
                        return (72057594037927936L & j5) != 0 ? y0(2, 56, 1) : W(j5, 288230376151711744L, j6, 0L);
                    }
                    if (cK == 's') {
                        return W(j5, 0L, j6, 4L);
                    }
                    if (cK == 'u') {
                        return W(j5, 144115188075855872L, j6, 258L);
                    }
                    if (cK == 'V') {
                        return (1048576 & j5) != 0 ? y0(2, 20, 1) : W(j5, 32L, j6, 0L);
                    }
                    if (cK == 'W') {
                        return (4194304 & j5) != 0 ? y0(2, 22, 1) : W(j5, 32768L, j6, 0L);
                    }
                    switch (cK) {
                        case 'L':
                            return (524288 & j5) != 0 ? y0(2, 19, 1) : (281474976710656L & j5) != 0 ? y0(2, 48, 1) : W(j5, 8590000128L, j6, 0L);
                        case 'M':
                            if ((8388608 & j5) != 0) {
                                return y0(2, 23, 1);
                            }
                            break;
                        case 'N':
                            return (33554432 & j5) != 0 ? y0(2, 25, 1) : W(j5, 3412884159725568L, j6, 0L);
                        case 'O':
                            return W(j5, 161353331376128L, j6, 0L);
                        case 'P':
                            if ((134217728 & j5) != 0) {
                                return y0(2, 27, 1);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'R':
                                    return (70368744177664L & j5) != 0 ? y0(2, 46, 1) : (562949953421312L & j5) != 0 ? y0(2, 49, 1) : W(j5, 4604204941312L, j6, 0L);
                                case 'S':
                                    return W(j5, 6442450944L, j6, 0L);
                                case 'T':
                                    return (16777216 & j5) != 0 ? y0(2, 24, 1) : W(j5, 22519132008250880L, j6, 0L);
                                default:
                                    switch (cK) {
                                        case 'n':
                                            return W(j5, 0L, j6, 640L);
                                        case 'o':
                                            return W(j5, 4611686018427387904L, j6, 64L);
                                        case 'p':
                                            return W(j5, 0L, j6, 16L);
                                    }
                            }
                    }
                } else {
                    if ((131072 & j5) != 0) {
                        return y0(2, 17, 1);
                    }
                    if ((2097152 & j5) != 0) {
                        return y0(2, 21, 1);
                    }
                }
            } else if ((262144 & j5) != 0) {
                return y0(2, 18, 1);
            }
            return C0(1, j5, j6);
        } catch (IOException unused) {
            H0(1, j5, j6);
            return 2;
        }
    }

    private int T(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(0, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return X(j5, 448L, j6, 0L);
            }
            if (cK != 'B') {
                if (cK != 'D') {
                    if (cK == 'I') {
                        return X(j5, 36037610291855360L, j6, 0L);
                    }
                    if (cK == 'a') {
                        return X(j5, 0L, j6, 9L);
                    }
                    if (cK == 'i') {
                        return X(j5, Long.MIN_VALUE, j6, 32L);
                    }
                    if (cK == 'l') {
                        return (72057594037927936L & j5) != 0 ? G0(2, 56) : X(j5, 288230376151711744L, j6, 0L);
                    }
                    if (cK == 's') {
                        return X(j5, 0L, j6, 4L);
                    }
                    if (cK == 'u') {
                        return X(j5, 144115188075855872L, j6, 258L);
                    }
                    if (cK == 'V') {
                        return (1048576 & j5) != 0 ? G0(2, 20) : X(j5, 32L, j6, 0L);
                    }
                    if (cK == 'W') {
                        return (4194304 & j5) != 0 ? G0(2, 22) : X(j5, 32768L, j6, 0L);
                    }
                    switch (cK) {
                        case 'L':
                            return (524288 & j5) != 0 ? G0(2, 19) : (281474976710656L & j5) != 0 ? G0(2, 48) : X(j5, 8590000128L, j6, 0L);
                        case 'M':
                            if ((8388608 & j5) != 0) {
                                return G0(2, 23);
                            }
                            break;
                        case 'N':
                            return (33554432 & j5) != 0 ? G0(2, 25) : X(j5, 3412884159725568L, j6, 0L);
                        case 'O':
                            return X(j5, 161353331376128L, j6, 0L);
                        case 'P':
                            if ((134217728 & j5) != 0) {
                                return G0(2, 27);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'R':
                                    return (70368744177664L & j5) != 0 ? G0(2, 46) : (562949953421312L & j5) != 0 ? G0(2, 49) : X(j5, 4604204941312L, j6, 0L);
                                case 'S':
                                    return X(j5, 6442450944L, j6, 0L);
                                case 'T':
                                    return (16777216 & j5) != 0 ? G0(2, 24) : X(j5, 22519132008250880L, j6, 0L);
                                default:
                                    switch (cK) {
                                        case 'n':
                                            return X(j5, 0L, j6, 640L);
                                        case 'o':
                                            return X(j5, 4611686018427387904L, j6, 64L);
                                        case 'p':
                                            return X(j5, 0L, j6, 16L);
                                    }
                            }
                    }
                } else {
                    if ((131072 & j5) != 0) {
                        return G0(2, 17);
                    }
                    if ((2097152 & j5) != 0) {
                        return G0(2, 21);
                    }
                }
            } else if ((262144 & j5) != 0) {
                return G0(2, 18);
            }
            return D0(1, j5, j6);
        } catch (IOException unused) {
            I0(1, j5, j6);
            return 2;
        }
    }

    private int U(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(0, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return Y(j5, 448L, j6, 0L);
            }
            if (cK != 'B') {
                if (cK != 'D') {
                    if (cK == 'I') {
                        return Y(j5, 36037610291855360L, j6, 0L);
                    }
                    if (cK == 'a') {
                        return Y(j5, 0L, j6, 9L);
                    }
                    if (cK == 'i') {
                        return Y(j5, Long.MIN_VALUE, j6, 32L);
                    }
                    if (cK == 'l') {
                        return (72057594037927936L & j5) != 0 ? G0(2, 56) : Y(j5, 288230376151711744L, j6, 0L);
                    }
                    if (cK == 's') {
                        return Y(j5, 0L, j6, 4L);
                    }
                    if (cK == 'u') {
                        return Y(j5, 144115188075855872L, j6, 258L);
                    }
                    if (cK == 'V') {
                        return (1048576 & j5) != 0 ? G0(2, 20) : Y(j5, 32L, j6, 0L);
                    }
                    if (cK == 'W') {
                        return (4194304 & j5) != 0 ? G0(2, 22) : Y(j5, 32768L, j6, 0L);
                    }
                    switch (cK) {
                        case 'L':
                            return (524288 & j5) != 0 ? G0(2, 19) : (281474976710656L & j5) != 0 ? G0(2, 48) : Y(j5, 8590000128L, j6, 0L);
                        case 'M':
                            if ((8388608 & j5) != 0) {
                                return G0(2, 23);
                            }
                            break;
                        case 'N':
                            return (33554432 & j5) != 0 ? G0(2, 25) : Y(j5, 3412884159725568L, j6, 0L);
                        case 'O':
                            return Y(j5, 161353331376128L, j6, 0L);
                        case 'P':
                            if ((134217728 & j5) != 0) {
                                return G0(2, 27);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'R':
                                    return (70368744177664L & j5) != 0 ? G0(2, 46) : (562949953421312L & j5) != 0 ? G0(2, 49) : Y(j5, 4604204941312L, j6, 0L);
                                case 'S':
                                    return Y(j5, 6442450944L, j6, 0L);
                                case 'T':
                                    return (16777216 & j5) != 0 ? G0(2, 24) : Y(j5, 22519132008250880L, j6, 0L);
                                default:
                                    switch (cK) {
                                        case 'n':
                                            return Y(j5, 0L, j6, 640L);
                                        case 'o':
                                            return Y(j5, 4611686018427387904L, j6, 64L);
                                        case 'p':
                                            return Y(j5, 0L, j6, 16L);
                                    }
                            }
                    }
                } else {
                    if ((131072 & j5) != 0) {
                        return G0(2, 17);
                    }
                    if ((2097152 & j5) != 0) {
                        return G0(2, 21);
                    }
                }
            } else if ((262144 & j5) != 0) {
                return G0(2, 18);
            }
            return E0(1, j5, j6);
        } catch (IOException unused) {
            J0(1, j5, j6);
            return 2;
        }
    }

    private int V(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(0, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return Z(j5, 448L, j6, 0L);
            }
            if (cK != 'B') {
                if (cK != 'D') {
                    if (cK == 'I') {
                        return Z(j5, 36037610291855360L, j6, 0L);
                    }
                    if (cK == 'a') {
                        return Z(j5, 0L, j6, 9L);
                    }
                    if (cK == 'i') {
                        return Z(j5, Long.MIN_VALUE, j6, 32L);
                    }
                    if (cK == 'l') {
                        return (72057594037927936L & j5) != 0 ? G0(2, 56) : Z(j5, 288230376151711744L, j6, 0L);
                    }
                    if (cK == 's') {
                        return Z(j5, 0L, j6, 4L);
                    }
                    if (cK == 'u') {
                        return Z(j5, 144115188075855872L, j6, 258L);
                    }
                    if (cK == 'V') {
                        return (1048576 & j5) != 0 ? G0(2, 20) : Z(j5, 32L, j6, 0L);
                    }
                    if (cK == 'W') {
                        return (4194304 & j5) != 0 ? G0(2, 22) : Z(j5, 32768L, j6, 0L);
                    }
                    switch (cK) {
                        case 'L':
                            return (524288 & j5) != 0 ? G0(2, 19) : (281474976710656L & j5) != 0 ? G0(2, 48) : Z(j5, 8590000128L, j6, 0L);
                        case 'M':
                            if ((8388608 & j5) != 0) {
                                return G0(2, 23);
                            }
                            break;
                        case 'N':
                            return (33554432 & j5) != 0 ? G0(2, 25) : Z(j5, 3412884159725568L, j6, 0L);
                        case 'O':
                            return Z(j5, 161353331376128L, j6, 0L);
                        case 'P':
                            if ((134217728 & j5) != 0) {
                                return G0(2, 27);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'R':
                                    return (70368744177664L & j5) != 0 ? G0(2, 46) : (562949953421312L & j5) != 0 ? G0(2, 49) : Z(j5, 4604204941312L, j6, 0L);
                                case 'S':
                                    return Z(j5, 6442450944L, j6, 0L);
                                case 'T':
                                    return (16777216 & j5) != 0 ? G0(2, 24) : Z(j5, 22519132008250880L, j6, 0L);
                                default:
                                    switch (cK) {
                                        case 'n':
                                            return Z(j5, 0L, j6, 640L);
                                        case 'o':
                                            return Z(j5, 4611686018427387904L, j6, 64L);
                                        case 'p':
                                            return Z(j5, 0L, j6, 16L);
                                    }
                            }
                    }
                } else {
                    if ((131072 & j5) != 0) {
                        return G0(2, 17);
                    }
                    if ((2097152 & j5) != 0) {
                        return G0(2, 21);
                    }
                }
            } else if ((262144 & j5) != 0) {
                return G0(2, 18);
            }
            return F0(1, j5, j6);
        } catch (IOException unused) {
            K0(1, j5, j6);
            return 2;
        }
    }

    private int W(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(1, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return a0(j5, 4398046511104L, j6, 0L);
            }
            if (cK == 'L') {
                return (8589934592L & j5) != 0 ? y0(3, 33, 1) : a0(j5, 1185410973696L, j6, 0L);
            }
            if (cK == '_') {
                return a0(j5, 18014398509481984L, j6, 4L);
            }
            if (cK == 's') {
                return a0(j5, 288230376151711744L, j6, 1L);
            }
            if (cK == 'x') {
                return a0(j5, 0L, j6, 8L);
            }
            if (cK == 'O') {
                return a0(j5, 4503599627370496L, j6, 0L);
            }
            if (cK == 'P') {
                return a0(j5, 36028934457917440L, j6, 0L);
            }
            if (cK == 'm') {
                return a0(j5, 0L, j6, 2L);
            }
            if (cK == 'n') {
                return a0(j5, Long.MIN_VALUE, j6, 288L);
            }
            if (cK == 'u') {
                return a0(j5, 4611686018427387904L, j6, 0L);
            }
            if (cK == 'v') {
                return a0(j5, 0L, j6, 16L);
            }
            switch (cK) {
                case 'C':
                    return a0(j5, 2251799880794112L, j6, 0L);
                case 'D':
                    return (35184372088832L & j5) != 0 ? y0(3, 45, 1) : a0(j5, 448L, j6, 0L);
                case 'E':
                    if ((32 & j5) != 0) {
                        return y0(3, 5, 1);
                    }
                    break;
                case 'F':
                    if ((65536 & j5) != 0) {
                        return y0(3, 16, 1);
                    }
                    break;
                default:
                    switch (cK) {
                        case 'R':
                            return (140737488355328L & j5) != 0 ? y0(3, 47, 1) : a0(j5, 824633720832L, j6, 0L);
                        case 'S':
                            return a0(j5, 1128098930098176L, j6, 0L);
                        case 'T':
                            if ((2147483648L & j5) != 0) {
                                this.l = 31;
                                this.k = 3;
                            } else if ((17592186044416L & j5) != 0) {
                                return y0(3, 44, 1);
                            }
                            return a0(j5, 4295023616L, j6, 0L);
                        case 'U':
                            return a0(j5, 34359747072L, j6, 0L);
                        case 'V':
                            if ((8796093022208L & j5) != 0) {
                                return y0(3, 43, 1);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'c':
                                    return a0(j5, 0L, j6, 64L);
                                case 'd':
                                    if ((512 & j6) != 0) {
                                        this.l = 73;
                                        this.k = 3;
                                    }
                                    return a0(j5, 0L, j6, 128L);
                                case 'e':
                                    if ((144115188075855872L & j5) != 0) {
                                        return y0(3, 57, 1);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return C0(2, j5, j6);
        } catch (IOException unused) {
            H0(2, j5, j6);
            return 3;
        }
    }

    private int X(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(1, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return b0(j5, 4398046511104L, j6, 0L);
            }
            if (cK == 'L') {
                return (8589934592L & j5) != 0 ? G0(3, 33) : b0(j5, 1185410973696L, j6, 0L);
            }
            if (cK == '_') {
                return b0(j5, 18014398509481984L, j6, 4L);
            }
            if (cK == 's') {
                return b0(j5, 288230376151711744L, j6, 1L);
            }
            if (cK == 'x') {
                return b0(j5, 0L, j6, 8L);
            }
            if (cK == 'O') {
                return b0(j5, 4503599627370496L, j6, 0L);
            }
            if (cK == 'P') {
                return b0(j5, 36028934457917440L, j6, 0L);
            }
            if (cK == 'm') {
                return b0(j5, 0L, j6, 2L);
            }
            if (cK == 'n') {
                return b0(j5, Long.MIN_VALUE, j6, 288L);
            }
            if (cK == 'u') {
                return b0(j5, 4611686018427387904L, j6, 0L);
            }
            if (cK == 'v') {
                return b0(j5, 0L, j6, 16L);
            }
            switch (cK) {
                case 'C':
                    return b0(j5, 2251799880794112L, j6, 0L);
                case 'D':
                    return (35184372088832L & j5) != 0 ? G0(3, 45) : b0(j5, 448L, j6, 0L);
                case 'E':
                    if ((32 & j5) != 0) {
                        return G0(3, 5);
                    }
                    break;
                case 'F':
                    if ((65536 & j5) != 0) {
                        return G0(3, 16);
                    }
                    break;
                default:
                    switch (cK) {
                        case 'R':
                            return (140737488355328L & j5) != 0 ? G0(3, 47) : b0(j5, 824633720832L, j6, 0L);
                        case 'S':
                            return b0(j5, 1128098930098176L, j6, 0L);
                        case 'T':
                            if ((2147483648L & j5) != 0) {
                                this.l = 31;
                                this.k = 3;
                            } else if ((17592186044416L & j5) != 0) {
                                return G0(3, 44);
                            }
                            return b0(j5, 4295023616L, j6, 0L);
                        case 'U':
                            return b0(j5, 34359747072L, j6, 0L);
                        case 'V':
                            if ((8796093022208L & j5) != 0) {
                                return G0(3, 43);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'c':
                                    return b0(j5, 0L, j6, 64L);
                                case 'd':
                                    if ((512 & j6) != 0) {
                                        this.l = 73;
                                        this.k = 3;
                                    }
                                    return b0(j5, 0L, j6, 128L);
                                case 'e':
                                    if ((144115188075855872L & j5) != 0) {
                                        return G0(3, 57);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return D0(2, j5, j6);
        } catch (IOException unused) {
            I0(2, j5, j6);
            return 3;
        }
    }

    private int Y(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(1, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return c0(j5, 4398046511104L, j6, 0L);
            }
            if (cK == 'L') {
                return (8589934592L & j5) != 0 ? G0(3, 33) : c0(j5, 1185410973696L, j6, 0L);
            }
            if (cK == '_') {
                return c0(j5, 18014398509481984L, j6, 4L);
            }
            if (cK == 's') {
                return c0(j5, 288230376151711744L, j6, 1L);
            }
            if (cK == 'x') {
                return c0(j5, 0L, j6, 8L);
            }
            if (cK == 'O') {
                return c0(j5, 4503599627370496L, j6, 0L);
            }
            if (cK == 'P') {
                return c0(j5, 36028934457917440L, j6, 0L);
            }
            if (cK == 'm') {
                return c0(j5, 0L, j6, 2L);
            }
            if (cK == 'n') {
                return c0(j5, Long.MIN_VALUE, j6, 288L);
            }
            if (cK == 'u') {
                return c0(j5, 4611686018427387904L, j6, 0L);
            }
            if (cK == 'v') {
                return c0(j5, 0L, j6, 16L);
            }
            switch (cK) {
                case 'C':
                    return c0(j5, 2251799880794112L, j6, 0L);
                case 'D':
                    return (35184372088832L & j5) != 0 ? G0(3, 45) : c0(j5, 448L, j6, 0L);
                case 'E':
                    if ((32 & j5) != 0) {
                        return G0(3, 5);
                    }
                    break;
                case 'F':
                    if ((65536 & j5) != 0) {
                        return G0(3, 16);
                    }
                    break;
                default:
                    switch (cK) {
                        case 'R':
                            return (140737488355328L & j5) != 0 ? G0(3, 47) : c0(j5, 824633720832L, j6, 0L);
                        case 'S':
                            return c0(j5, 1128098930098176L, j6, 0L);
                        case 'T':
                            if ((2147483648L & j5) != 0) {
                                this.l = 31;
                                this.k = 3;
                            } else if ((17592186044416L & j5) != 0) {
                                return G0(3, 44);
                            }
                            return c0(j5, 4295023616L, j6, 0L);
                        case 'U':
                            return c0(j5, 34359747072L, j6, 0L);
                        case 'V':
                            if ((8796093022208L & j5) != 0) {
                                return G0(3, 43);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'c':
                                    return c0(j5, 0L, j6, 64L);
                                case 'd':
                                    if ((512 & j6) != 0) {
                                        this.l = 73;
                                        this.k = 3;
                                    }
                                    return c0(j5, 0L, j6, 128L);
                                case 'e':
                                    if ((144115188075855872L & j5) != 0) {
                                        return G0(3, 57);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return E0(2, j5, j6);
        } catch (IOException unused) {
            J0(2, j5, j6);
            return 3;
        }
    }

    private int Z(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(1, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return d0(j5, 4398046511104L, j6, 0L);
            }
            if (cK == 'L') {
                return (8589934592L & j5) != 0 ? G0(3, 33) : d0(j5, 1185410973696L, j6, 0L);
            }
            if (cK == '_') {
                return d0(j5, 18014398509481984L, j6, 4L);
            }
            if (cK == 's') {
                return d0(j5, 288230376151711744L, j6, 1L);
            }
            if (cK == 'x') {
                return d0(j5, 0L, j6, 8L);
            }
            if (cK == 'O') {
                return d0(j5, 4503599627370496L, j6, 0L);
            }
            if (cK == 'P') {
                return d0(j5, 36028934457917440L, j6, 0L);
            }
            if (cK == 'm') {
                return d0(j5, 0L, j6, 2L);
            }
            if (cK == 'n') {
                return d0(j5, Long.MIN_VALUE, j6, 288L);
            }
            if (cK == 'u') {
                return d0(j5, 4611686018427387904L, j6, 0L);
            }
            if (cK == 'v') {
                return d0(j5, 0L, j6, 16L);
            }
            switch (cK) {
                case 'C':
                    return d0(j5, 2251799880794112L, j6, 0L);
                case 'D':
                    return (35184372088832L & j5) != 0 ? G0(3, 45) : d0(j5, 448L, j6, 0L);
                case 'E':
                    if ((32 & j5) != 0) {
                        return G0(3, 5);
                    }
                    break;
                case 'F':
                    if ((65536 & j5) != 0) {
                        return G0(3, 16);
                    }
                    break;
                default:
                    switch (cK) {
                        case 'R':
                            return (140737488355328L & j5) != 0 ? G0(3, 47) : d0(j5, 824633720832L, j6, 0L);
                        case 'S':
                            return d0(j5, 1128098930098176L, j6, 0L);
                        case 'T':
                            if ((2147483648L & j5) != 0) {
                                this.l = 31;
                                this.k = 3;
                            } else if ((17592186044416L & j5) != 0) {
                                return G0(3, 44);
                            }
                            return d0(j5, 4295023616L, j6, 0L);
                        case 'U':
                            return d0(j5, 34359747072L, j6, 0L);
                        case 'V':
                            if ((8796093022208L & j5) != 0) {
                                return G0(3, 43);
                            }
                            break;
                        default:
                            switch (cK) {
                                case 'c':
                                    return d0(j5, 0L, j6, 64L);
                                case 'd':
                                    if ((512 & j6) != 0) {
                                        this.l = 73;
                                        this.k = 3;
                                    }
                                    return d0(j5, 0L, j6, 128L);
                                case 'e':
                                    if ((144115188075855872L & j5) != 0) {
                                        return G0(3, 57);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return F0(2, j5, j6);
        } catch (IOException unused) {
            K0(2, j5, j6);
            return 3;
        }
    }

    private void a() {
        this.j = -2147483647;
        int i = 52;
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            this.f65d[i2] = Integer.MIN_VALUE;
            i = i2;
        }
    }

    private int a0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(2, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == ' ') {
                return e0(j5, 0L, j6, 128L);
            }
            if (cK == 'I') {
                return e0(j5, 1099511627776L, j6, 0L);
            }
            if (cK != '[') {
                if (cK == '_') {
                    return e0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'a') {
                    return e0(j5, 0L, j6, 80L);
                }
                if (cK != 'c') {
                    if (cK == 'e') {
                        if ((288230376151711744L & j5) != 0) {
                            return y0(4, 58, 1);
                        }
                        if ((32 & j6) != 0) {
                            this.l = 69;
                            this.k = 4;
                        }
                        return e0(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 'p') {
                        return e0(j5, 0L, j6, 2L);
                    }
                    if (cK == 'v') {
                        return e0(j5, 0L, j6, 4L);
                    }
                    if (cK != 'K') {
                        if (cK == 'L') {
                            return e0(j5, 549755813888L, j6, 0L);
                        }
                        switch (cK) {
                            case 'A':
                                return e0(j5, 67165184L, j6, 0L);
                            case 'B':
                                return e0(j5, 128L, j6, 0L);
                            case 'C':
                                return e0(j5, 292057776128L, j6, 0L);
                            default:
                                switch (cK) {
                                    case 'N':
                                        return e0(j5, 256L, j6, 0L);
                                    case 'O':
                                        return e0(j5, 68719476736L, j6, 0L);
                                    case 'P':
                                        return e0(j5, 8704L, j6, 0L);
                                    default:
                                        switch (cK) {
                                            case 'R':
                                                return e0(j5, 4569845202944L, j6, 0L);
                                            case 'S':
                                                return e0(j5, 4294967296L, j6, 0L);
                                            case 'T':
                                                return (1125899906842624L & j5) != 0 ? y0(4, 50, 1) : e0(j5, 18014398509481984L, j6, 0L);
                                            case 'U':
                                                return e0(j5, 2199023255552L, j6, 0L);
                                            default:
                                                switch (cK) {
                                                    case 'r':
                                                        return e0(j5, 4611686018427387904L, j6, 0L);
                                                    case 's':
                                                        return e0(j5, 0L, j6, 8L);
                                                    case 't':
                                                        return e0(j5, 0L, j6, 1L);
                                                }
                                        }
                                }
                        }
                    }
                    if ((64 & j5) != 0) {
                        return y0(4, 6, 1);
                    }
                } else if ((256 & j6) != 0) {
                    return G0(4, 72);
                }
            } else {
                if ((2251799813685248L & j5) != 0) {
                    return G0(4, 51);
                }
                if ((4503599627370496L & j5) != 0) {
                    return G0(4, 52);
                }
            }
            return C0(3, j5, j6);
        } catch (IOException unused) {
            H0(3, j5, j6);
            return 4;
        }
    }

    private int b0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(2, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == ' ') {
                return f0(j5, 0L, j6, 128L);
            }
            if (cK == 'I') {
                return f0(j5, 1099511627776L, j6, 0L);
            }
            if (cK != '[') {
                if (cK == '_') {
                    return f0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'a') {
                    return f0(j5, 0L, j6, 80L);
                }
                if (cK != 'c') {
                    if (cK == 'e') {
                        if ((288230376151711744L & j5) != 0) {
                            return G0(4, 58);
                        }
                        if ((32 & j6) != 0) {
                            this.l = 69;
                            this.k = 4;
                        }
                        return f0(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 'p') {
                        return f0(j5, 0L, j6, 2L);
                    }
                    if (cK == 'v') {
                        return f0(j5, 0L, j6, 4L);
                    }
                    if (cK != 'K') {
                        if (cK == 'L') {
                            return f0(j5, 549755813888L, j6, 0L);
                        }
                        switch (cK) {
                            case 'A':
                                return f0(j5, 67165184L, j6, 0L);
                            case 'B':
                                return f0(j5, 128L, j6, 0L);
                            case 'C':
                                return f0(j5, 292057776128L, j6, 0L);
                            default:
                                switch (cK) {
                                    case 'N':
                                        return f0(j5, 256L, j6, 0L);
                                    case 'O':
                                        return f0(j5, 68719476736L, j6, 0L);
                                    case 'P':
                                        return f0(j5, 8704L, j6, 0L);
                                    default:
                                        switch (cK) {
                                            case 'R':
                                                return f0(j5, 4569845202944L, j6, 0L);
                                            case 'S':
                                                return f0(j5, 4294967296L, j6, 0L);
                                            case 'T':
                                                return (1125899906842624L & j5) != 0 ? G0(4, 50) : f0(j5, 18014398509481984L, j6, 0L);
                                            case 'U':
                                                return f0(j5, 2199023255552L, j6, 0L);
                                            default:
                                                switch (cK) {
                                                    case 'r':
                                                        return f0(j5, 4611686018427387904L, j6, 0L);
                                                    case 's':
                                                        return f0(j5, 0L, j6, 8L);
                                                    case 't':
                                                        return f0(j5, 0L, j6, 1L);
                                                }
                                        }
                                }
                        }
                    }
                    if ((64 & j5) != 0) {
                        return G0(4, 6);
                    }
                } else if ((256 & j6) != 0) {
                    return G0(4, 72);
                }
            } else {
                if ((2251799813685248L & j5) != 0) {
                    return G0(4, 51);
                }
                if ((4503599627370496L & j5) != 0) {
                    return G0(4, 52);
                }
            }
            return D0(3, j5, j6);
        } catch (IOException unused) {
            I0(3, j5, j6);
            return 4;
        }
    }

    private void c(int i, int i2) {
        while (true) {
            int[] iArr = this.f66e;
            int i3 = this.i;
            this.i = i3 + 1;
            iArr[i3] = o[i];
            int i4 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i4;
            }
        }
    }

    private int c0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(2, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == ' ') {
                return g0(j5, 0L, j6, 128L);
            }
            if (cK == 'I') {
                return g0(j5, 1099511627776L, j6, 0L);
            }
            if (cK != '[') {
                if (cK == '_') {
                    return g0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'a') {
                    return g0(j5, 0L, j6, 80L);
                }
                if (cK != 'c') {
                    if (cK == 'e') {
                        if ((288230376151711744L & j5) != 0) {
                            return G0(4, 58);
                        }
                        if ((32 & j6) != 0) {
                            this.l = 69;
                            this.k = 4;
                        }
                        return g0(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 'p') {
                        return g0(j5, 0L, j6, 2L);
                    }
                    if (cK == 'v') {
                        return g0(j5, 0L, j6, 4L);
                    }
                    if (cK != 'K') {
                        if (cK == 'L') {
                            return g0(j5, 549755813888L, j6, 0L);
                        }
                        switch (cK) {
                            case 'A':
                                return g0(j5, 67165184L, j6, 0L);
                            case 'B':
                                return g0(j5, 128L, j6, 0L);
                            case 'C':
                                return g0(j5, 292057776128L, j6, 0L);
                            default:
                                switch (cK) {
                                    case 'N':
                                        return g0(j5, 256L, j6, 0L);
                                    case 'O':
                                        return g0(j5, 68719476736L, j6, 0L);
                                    case 'P':
                                        return g0(j5, 8704L, j6, 0L);
                                    default:
                                        switch (cK) {
                                            case 'R':
                                                return g0(j5, 4569845202944L, j6, 0L);
                                            case 'S':
                                                return g0(j5, 4294967296L, j6, 0L);
                                            case 'T':
                                                return (1125899906842624L & j5) != 0 ? G0(4, 50) : g0(j5, 18014398509481984L, j6, 0L);
                                            case 'U':
                                                return g0(j5, 2199023255552L, j6, 0L);
                                            default:
                                                switch (cK) {
                                                    case 'r':
                                                        return g0(j5, 4611686018427387904L, j6, 0L);
                                                    case 's':
                                                        return g0(j5, 0L, j6, 8L);
                                                    case 't':
                                                        return g0(j5, 0L, j6, 1L);
                                                }
                                        }
                                }
                        }
                    }
                    if ((64 & j5) != 0) {
                        return G0(4, 6);
                    }
                } else if ((256 & j6) != 0) {
                    return G0(4, 72);
                }
            } else {
                if ((2251799813685248L & j5) != 0) {
                    return G0(4, 51);
                }
                if ((4503599627370496L & j5) != 0) {
                    return G0(4, 52);
                }
            }
            return E0(3, j5, j6);
        } catch (IOException unused) {
            J0(3, j5, j6);
            return 4;
        }
    }

    private static final boolean d(int i, int i2, int i3, long j, long j2) {
        return i != 0 ? (m[i2] & j) != 0 : (n[i3] & j2) != 0;
    }

    private int d0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(2, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == ' ') {
                return h0(j5, 0L, j6, 128L);
            }
            if (cK == 'I') {
                return h0(j5, 1099511627776L, j6, 0L);
            }
            if (cK != '[') {
                if (cK == '_') {
                    return h0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'a') {
                    return h0(j5, 0L, j6, 80L);
                }
                if (cK != 'c') {
                    if (cK == 'e') {
                        if ((288230376151711744L & j5) != 0) {
                            return G0(4, 58);
                        }
                        if ((32 & j6) != 0) {
                            this.l = 69;
                            this.k = 4;
                        }
                        return h0(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 'p') {
                        return h0(j5, 0L, j6, 2L);
                    }
                    if (cK == 'v') {
                        return h0(j5, 0L, j6, 4L);
                    }
                    if (cK != 'K') {
                        if (cK == 'L') {
                            return h0(j5, 549755813888L, j6, 0L);
                        }
                        switch (cK) {
                            case 'A':
                                return h0(j5, 67165184L, j6, 0L);
                            case 'B':
                                return h0(j5, 128L, j6, 0L);
                            case 'C':
                                return h0(j5, 292057776128L, j6, 0L);
                            default:
                                switch (cK) {
                                    case 'N':
                                        return h0(j5, 256L, j6, 0L);
                                    case 'O':
                                        return h0(j5, 68719476736L, j6, 0L);
                                    case 'P':
                                        return h0(j5, 8704L, j6, 0L);
                                    default:
                                        switch (cK) {
                                            case 'R':
                                                return h0(j5, 4569845202944L, j6, 0L);
                                            case 'S':
                                                return h0(j5, 4294967296L, j6, 0L);
                                            case 'T':
                                                return (1125899906842624L & j5) != 0 ? G0(4, 50) : h0(j5, 18014398509481984L, j6, 0L);
                                            case 'U':
                                                return h0(j5, 2199023255552L, j6, 0L);
                                            default:
                                                switch (cK) {
                                                    case 'r':
                                                        return h0(j5, 4611686018427387904L, j6, 0L);
                                                    case 's':
                                                        return h0(j5, 0L, j6, 8L);
                                                    case 't':
                                                        return h0(j5, 0L, j6, 1L);
                                                }
                                        }
                                }
                        }
                    }
                    if ((64 & j5) != 0) {
                        return G0(4, 6);
                    }
                } else if ((256 & j6) != 0) {
                    return G0(4, 72);
                }
            } else {
                if ((2251799813685248L & j5) != 0) {
                    return G0(4, 51);
                }
                if ((4503599627370496L & j5) != 0) {
                    return G0(4, 52);
                }
            }
            return F0(3, j5, j6);
        } catch (IOException unused) {
            K0(3, j5, j6);
            return 4;
        }
    }

    private void e(int i) {
        int[] iArr = this.f65d;
        int i2 = iArr[i];
        int i3 = this.j;
        if (i2 != i3) {
            int[] iArr2 = this.f66e;
            int i4 = this.i;
            this.i = i4 + 1;
            iArr2[i4] = i;
            iArr[i] = i3;
        }
    }

    private int e0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(3, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return i0(j5, 292057776128L, j6, 0L);
            }
            if (cK == 'B') {
                return i0(j5, 56320L, j6, 0L);
            }
            if (cK == 'E') {
                return i0(j5, 141733920768L, j6, 0L);
            }
            if (cK != 'G') {
                if (cK == 'I') {
                    return i0(j5, 256L, j6, 0L);
                }
                if (cK == 'V') {
                    return i0(j5, 8704L, j6, 0L);
                }
                if (cK == 'a') {
                    return i0(j5, 0L, j6, 6L);
                }
                if (cK == 'l') {
                    return (16 & j6) != 0 ? G0(5, 68) : (64 & j6) != 0 ? G0(5, 70) : i0(j5, 0L, j6, 129L);
                }
                if (cK == 't') {
                    return i0(j5, 0L, j6, 8L);
                }
                if (cK == 'N') {
                    return (34359738368L & j5) != 0 ? y0(5, 35, 1) : i0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'O') {
                    return i0(j5, 18015016984772736L, j6, 0L);
                }
                if (cK == 'c') {
                    return i0(j5, 4611686018427387904L, j6, 0L);
                }
                if (cK == 'd') {
                    return i0(j5, Long.MIN_VALUE, j6, 0L);
                }
                switch (cK) {
                    case 'R':
                        return i0(j5, 2199023255552L, j6, 0L);
                    case 'S':
                        return i0(j5, 1099511627776L, j6, 0L);
                    case 'T':
                        if ((67108864 & j5) != 0) {
                            return y0(5, 26, 1);
                        }
                        break;
                }
            } else if ((4398046511104L & j5) != 0) {
                return y0(5, 42, 1);
            }
            return C0(4, j5, j6);
        } catch (IOException unused) {
            H0(4, j5, j6);
            return 5;
        }
    }

    private void f(int i, int i2) {
        while (true) {
            e(o[i]);
            int i3 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i3;
            }
        }
    }

    private int f0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(3, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return j0(j5, 292057776128L, j6, 0L);
            }
            if (cK == 'B') {
                return j0(j5, 56320L, j6, 0L);
            }
            if (cK == 'E') {
                return j0(j5, 141733920768L, j6, 0L);
            }
            if (cK != 'G') {
                if (cK == 'I') {
                    return j0(j5, 256L, j6, 0L);
                }
                if (cK == 'V') {
                    return j0(j5, 8704L, j6, 0L);
                }
                if (cK == 'a') {
                    return j0(j5, 0L, j6, 6L);
                }
                if (cK == 'l') {
                    return (16 & j6) != 0 ? G0(5, 68) : (64 & j6) != 0 ? G0(5, 70) : j0(j5, 0L, j6, 129L);
                }
                if (cK == 't') {
                    return j0(j5, 0L, j6, 8L);
                }
                if (cK == 'N') {
                    return (34359738368L & j5) != 0 ? G0(5, 35) : j0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'O') {
                    return j0(j5, 18015016984772736L, j6, 0L);
                }
                if (cK == 'c') {
                    return j0(j5, 4611686018427387904L, j6, 0L);
                }
                if (cK == 'd') {
                    return j0(j5, Long.MIN_VALUE, j6, 0L);
                }
                switch (cK) {
                    case 'R':
                        return j0(j5, 2199023255552L, j6, 0L);
                    case 'S':
                        return j0(j5, 1099511627776L, j6, 0L);
                    case 'T':
                        if ((67108864 & j5) != 0) {
                            return G0(5, 26);
                        }
                        break;
                }
            } else if ((4398046511104L & j5) != 0) {
                return G0(5, 42);
            }
            return D0(4, j5, j6);
        } catch (IOException unused) {
            I0(4, j5, j6);
            return 5;
        }
    }

    private void g(int i, int i2) {
        e(i);
        e(i2);
    }

    private int g0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(3, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return k0(j5, 292057776128L, j6, 0L);
            }
            if (cK == 'B') {
                return k0(j5, 56320L, j6, 0L);
            }
            if (cK == 'E') {
                return k0(j5, 141733920768L, j6, 0L);
            }
            if (cK != 'G') {
                if (cK == 'I') {
                    return k0(j5, 256L, j6, 0L);
                }
                if (cK == 'V') {
                    return k0(j5, 8704L, j6, 0L);
                }
                if (cK == 'a') {
                    return k0(j5, 0L, j6, 6L);
                }
                if (cK == 'l') {
                    return (16 & j6) != 0 ? G0(5, 68) : (64 & j6) != 0 ? G0(5, 70) : k0(j5, 0L, j6, 129L);
                }
                if (cK == 't') {
                    return k0(j5, 0L, j6, 8L);
                }
                if (cK == 'N') {
                    return (34359738368L & j5) != 0 ? G0(5, 35) : k0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'O') {
                    return k0(j5, 18015016984772736L, j6, 0L);
                }
                if (cK == 'c') {
                    return k0(j5, 4611686018427387904L, j6, 0L);
                }
                if (cK == 'd') {
                    return k0(j5, Long.MIN_VALUE, j6, 0L);
                }
                switch (cK) {
                    case 'R':
                        return k0(j5, 2199023255552L, j6, 0L);
                    case 'S':
                        return k0(j5, 1099511627776L, j6, 0L);
                    case 'T':
                        if ((67108864 & j5) != 0) {
                            return G0(5, 26);
                        }
                        break;
                }
            } else if ((4398046511104L & j5) != 0) {
                return G0(5, 42);
            }
            return E0(4, j5, j6);
        } catch (IOException unused) {
            J0(4, j5, j6);
            return 5;
        }
    }

    private int h0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(3, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return l0(j5, 292057776128L, j6, 0L);
            }
            if (cK == 'B') {
                return l0(j5, 56320L, j6, 0L);
            }
            if (cK == 'E') {
                return l0(j5, 141733920768L, j6, 0L);
            }
            if (cK != 'G') {
                if (cK == 'I') {
                    return l0(j5, 256L, j6, 0L);
                }
                if (cK == 'V') {
                    return l0(j5, 8704L, j6, 0L);
                }
                if (cK == 'a') {
                    return l0(j5, 0L, j6, 6L);
                }
                if (cK == 'l') {
                    return (16 & j6) != 0 ? G0(5, 68) : (64 & j6) != 0 ? G0(5, 70) : l0(j5, 0L, j6, 129L);
                }
                if (cK == 't') {
                    return l0(j5, 0L, j6, 8L);
                }
                if (cK == 'N') {
                    return (34359738368L & j5) != 0 ? G0(5, 35) : l0(j5, 36028797018963968L, j6, 0L);
                }
                if (cK == 'O') {
                    return l0(j5, 18015016984772736L, j6, 0L);
                }
                if (cK == 'c') {
                    return l0(j5, 4611686018427387904L, j6, 0L);
                }
                if (cK == 'd') {
                    return l0(j5, Long.MIN_VALUE, j6, 0L);
                }
                switch (cK) {
                    case 'R':
                        return l0(j5, 2199023255552L, j6, 0L);
                    case 'S':
                        return l0(j5, 1099511627776L, j6, 0L);
                    case 'T':
                        if ((67108864 & j5) != 0) {
                            return G0(5, 26);
                        }
                        break;
                }
            } else if ((4398046511104L & j5) != 0) {
                return G0(5, 42);
            }
            return F0(4, j5, j6);
        } catch (IOException unused) {
            K0(4, j5, j6);
            return 5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x05cc A[LOOP:3: B:355:0x051b->B:393:0x05cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:472:0x037b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int i(int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 1630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.c.i(int, int):int");
    }

    private int i0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(4, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return m0(j5, 8704L, j6, 0L);
            }
            if (cK == 'E') {
                return (2199023255552L & j5) != 0 ? y0(6, 41, 1) : m0(j5, 36028797018963968L, j6, 0L);
            }
            if (cK == 'L') {
                return (256 & j5) != 0 ? y0(6, 8, 1) : m0(j5, 292057827328L, j6, 0L);
            }
            if (cK == 'a') {
                return m0(j5, 0L, j6, 8L);
            }
            if (cK == 'e') {
                return (4611686018427387904L & j5) != 0 ? G0(6, 62) : m0(j5, Long.MIN_VALUE, j6, 0L);
            }
            if (cK == 'i') {
                return m0(j5, 0L, j6, 1L);
            }
            if (cK == 'o') {
                return m0(j5, 0L, j6, 128L);
            }
            if (cK == 'r') {
                return m0(j5, 0L, j6, 6L);
            }
            if (cK == 'O') {
                return m0(j5, 549755814016L, j6, 0L);
            }
            if (cK != 'P') {
                if (cK != 'T') {
                    if (cK == 'U') {
                        return m0(j5, 5120L, j6, 0L);
                    }
                } else {
                    if ((4294967296L & j5) != 0) {
                        return y0(6, 32, 1);
                    }
                    if ((1099511627776L & j5) != 0) {
                        return y0(6, 40, 1);
                    }
                }
            } else {
                if ((68719476736L & j5) != 0) {
                    return y0(6, 36, 1);
                }
                if ((137438953472L & j5) != 0) {
                    return y0(6, 37, 1);
                }
                if ((18014398509481984L & j5) != 0) {
                    return y0(6, 54, 1);
                }
            }
            return C0(5, j5, j6);
        } catch (IOException unused) {
            H0(5, j5, j6);
            return 6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:275:0x03a7, code lost:
    
        if ((r8 & (-268435457)) != 0) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x03c9, code lost:
    
        if ((r8 & (-268435457)) != 0) goto L283;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011b A[PHI: r4 r7 r8
      0x011b: PHI (r4v48 int) = (r4v21 int), (r4v19 int), (r4v19 int), (r4v19 int), (r4v19 int), (r4v19 int), (r4v49 int) binds: [B:234:0x0335, B:154:0x0203, B:152:0x01f7, B:143:0x01df, B:141:0x01d1, B:115:0x0175, B:83:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r7v76 int) = (r7v33 int), (r7v45 int), (r7v46 int), (r7v51 int), (r7v52 int), (r7v65 int), (r7v78 int) binds: [B:234:0x0335, B:154:0x0203, B:152:0x01f7, B:143:0x01df, B:141:0x01d1, B:115:0x0175, B:83:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r8v48 int) = (r8v7 int), (r8v38 int), (r8v39 int), (r8v40 int), (r8v41 int), (r8v45 int), (r8v49 int) binds: [B:234:0x0335, B:154:0x0203, B:152:0x01f7, B:143:0x01df, B:141:0x01d1, B:115:0x0175, B:83:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int j(int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 1558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.c.j(int, int):int");
    }

    private int j0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(4, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return n0(j5, 8704L, j6, 0L);
            }
            if (cK == 'E') {
                return (2199023255552L & j5) != 0 ? G0(6, 41) : n0(j5, 36028797018963968L, j6, 0L);
            }
            if (cK == 'L') {
                return (256 & j5) != 0 ? G0(6, 8) : n0(j5, 292057827328L, j6, 0L);
            }
            if (cK == 'a') {
                return n0(j5, 0L, j6, 8L);
            }
            if (cK == 'e') {
                return (4611686018427387904L & j5) != 0 ? G0(6, 62) : n0(j5, Long.MIN_VALUE, j6, 0L);
            }
            if (cK == 'i') {
                return n0(j5, 0L, j6, 1L);
            }
            if (cK == 'o') {
                return n0(j5, 0L, j6, 128L);
            }
            if (cK == 'r') {
                return n0(j5, 0L, j6, 6L);
            }
            if (cK == 'O') {
                return n0(j5, 549755814016L, j6, 0L);
            }
            if (cK != 'P') {
                if (cK != 'T') {
                    if (cK == 'U') {
                        return n0(j5, 5120L, j6, 0L);
                    }
                } else {
                    if ((4294967296L & j5) != 0) {
                        return G0(6, 32);
                    }
                    if ((1099511627776L & j5) != 0) {
                        return G0(6, 40);
                    }
                }
            } else {
                if ((68719476736L & j5) != 0) {
                    return G0(6, 36);
                }
                if ((137438953472L & j5) != 0) {
                    return G0(6, 37);
                }
                if ((18014398509481984L & j5) != 0) {
                    return G0(6, 54);
                }
            }
            return D0(5, j5, j6);
        } catch (IOException unused) {
            I0(5, j5, j6);
            return 6;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x019e, code lost:
    
        if ((r19 & 43980465111040L) != 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01e3, code lost:
    
        if ((r19 & (-549755813889L)) != 0) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x020d, code lost:
    
        if ((r19 & (-17179869185L)) != 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ec, code lost:
    
        if ((r19 & 4294971904L) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0116, code lost:
    
        if ((r19 & 43980465111040L) != 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0147, code lost:
    
        if ((r19 & 43980465111040L) != 0) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0356  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int k(int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 1592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.c.k(int, int):int");
    }

    private int k0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(4, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return o0(j5, 8704L, j6, 0L);
            }
            if (cK == 'E') {
                return (2199023255552L & j5) != 0 ? G0(6, 41) : o0(j5, 36028797018963968L, j6, 0L);
            }
            if (cK == 'L') {
                return (256 & j5) != 0 ? G0(6, 8) : o0(j5, 292057827328L, j6, 0L);
            }
            if (cK == 'a') {
                return o0(j5, 0L, j6, 8L);
            }
            if (cK == 'e') {
                return (4611686018427387904L & j5) != 0 ? G0(6, 62) : o0(j5, Long.MIN_VALUE, j6, 0L);
            }
            if (cK == 'i') {
                return o0(j5, 0L, j6, 1L);
            }
            if (cK == 'o') {
                return o0(j5, 0L, j6, 128L);
            }
            if (cK == 'r') {
                return o0(j5, 0L, j6, 6L);
            }
            if (cK == 'O') {
                return o0(j5, 549755814016L, j6, 0L);
            }
            if (cK != 'P') {
                if (cK != 'T') {
                    if (cK == 'U') {
                        return o0(j5, 5120L, j6, 0L);
                    }
                } else {
                    if ((4294967296L & j5) != 0) {
                        return G0(6, 32);
                    }
                    if ((1099511627776L & j5) != 0) {
                        return G0(6, 40);
                    }
                }
            } else {
                if ((68719476736L & j5) != 0) {
                    return G0(6, 36);
                }
                if ((137438953472L & j5) != 0) {
                    return G0(6, 37);
                }
                if ((18014398509481984L & j5) != 0) {
                    return G0(6, 54);
                }
            }
            return E0(5, j5, j6);
        } catch (IOException unused) {
            J0(5, j5, j6);
            return 6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0589 A[LOOP:3: B:338:0x04da->B:378:0x0589, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0579 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0578 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:445:0x034f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int l(int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 1560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.c.l(int, int):int");
    }

    private int l0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(4, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'A') {
                return p0(j5, 8704L, j6, 0L);
            }
            if (cK == 'E') {
                return (2199023255552L & j5) != 0 ? G0(6, 41) : p0(j5, 36028797018963968L, j6, 0L);
            }
            if (cK == 'L') {
                return (256 & j5) != 0 ? G0(6, 8) : p0(j5, 292057827328L, j6, 0L);
            }
            if (cK == 'a') {
                return p0(j5, 0L, j6, 8L);
            }
            if (cK == 'e') {
                return (4611686018427387904L & j5) != 0 ? G0(6, 62) : p0(j5, Long.MIN_VALUE, j6, 0L);
            }
            if (cK == 'i') {
                return p0(j5, 0L, j6, 1L);
            }
            if (cK == 'o') {
                return p0(j5, 0L, j6, 128L);
            }
            if (cK == 'r') {
                return p0(j5, 0L, j6, 6L);
            }
            if (cK == 'O') {
                return p0(j5, 549755814016L, j6, 0L);
            }
            if (cK != 'P') {
                if (cK != 'T') {
                    if (cK == 'U') {
                        return p0(j5, 5120L, j6, 0L);
                    }
                } else {
                    if ((4294967296L & j5) != 0) {
                        return G0(6, 32);
                    }
                    if ((1099511627776L & j5) != 0) {
                        return G0(6, 40);
                    }
                }
            } else {
                if ((68719476736L & j5) != 0) {
                    return G0(6, 36);
                }
                if ((137438953472L & j5) != 0) {
                    return G0(6, 37);
                }
                if ((18014398509481984L & j5) != 0) {
                    return G0(6, 54);
                }
            }
            return F0(5, j5, j6);
        } catch (IOException unused) {
            K0(5, j5, j6);
            return 6;
        }
    }

    private int m() {
        char c2 = this.f67f;
        if (c2 == '\t') {
            return y0(0, 2, 52);
        }
        if (c2 == '\f') {
            return y0(0, 3, 52);
        }
        if (c2 == ' ') {
            return y0(0, 1, 52);
        }
        if (c2 == '.') {
            return O(-4611686018427387904L, 3071L);
        }
        if (c2 == 'f') {
            return O(288230376151711744L, 0L);
        }
        if (c2 == 'n') {
            return O(72057594037927936L, 0L);
        }
        if (c2 == 't') {
            return O(144115188075855872L, 0L);
        }
        if (c2 == 'I') {
            return O(8796093022208L, 0L);
        }
        if (c2 == 'J') {
            return O(134217728L, 0L);
        }
        switch (c2) {
            case 'A':
                return O(131072L, 0L);
            case 'B':
                return O(263882790666240L, 0L);
            case 'C':
                return O(1128107587141632L, 0L);
            case 'D':
                return O(1048576L, 0L);
            case 'E':
                return O(268435456L, 0L);
            case 'F':
                return O(2252005972115456L, 0L);
            case 'G':
                return O(4503599627374080L, 0L);
            default:
                switch (c2) {
                    case 'L':
                        return O(1644167616L, 0L);
                    case 'M':
                        return O(2621472L, 0L);
                    case 'N':
                        return O(16809984L, 0L);
                    case 'O':
                        return O(9007199254740992L, 0L);
                    case 'P':
                        return O(4194304L, 0L);
                    default:
                        switch (c2) {
                            case 'R':
                                return O(34359738368L, 0L);
                            case 'S':
                                return O(54888719970562048L, 0L);
                            case 'T':
                                return O(848256040960L, 0L);
                            case 'U':
                                return O(8388608L, 0L);
                            case 'V':
                                return O(4398046511104L, 0L);
                            default:
                                return i(0, 0);
                        }
                }
        }
    }

    private int m0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(5, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'E') {
                if (cK != 'L') {
                    if (cK != 'P') {
                        if (cK == 'X') {
                            return q0(j5, 36028797018963968L, j6, 0L);
                        }
                        if (cK == 'a') {
                            return q0(j5, 0L, j6, 6L);
                        }
                        if (cK == 'c') {
                            return q0(j5, 0L, j6, 136L);
                        }
                        if (cK == 'f') {
                            return q0(j5, Long.MIN_VALUE, j6, 0L);
                        }
                        if (cK == 'n') {
                            return q0(j5, 0L, j6, 1L);
                        }
                    } else {
                        if ((1024 & j5) != 0) {
                            return y0(7, 10, 1);
                        }
                        if ((4096 & j5) != 0) {
                            return y0(7, 12, 1);
                        }
                        if ((549755813888L & j5) != 0) {
                            return y0(7, 39, 1);
                        }
                    }
                } else {
                    if ((128 & j5) != 0) {
                        return y0(7, 7, 1);
                    }
                    if ((512 & j5) != 0) {
                        return y0(7, 9, 1);
                    }
                    if ((8192 & j5) != 0) {
                        return y0(7, 13, 1);
                    }
                    if ((17179869184L & j5) != 0) {
                        return y0(7, 34, 1);
                    }
                    if ((274877906944L & j5) != 0) {
                        return y0(7, 38, 1);
                    }
                }
            } else {
                if ((2048 & j5) != 0) {
                    return y0(7, 11, 1);
                }
                if ((16384 & j5) != 0) {
                    return y0(7, 14, 1);
                }
                if ((32768 & j5) != 0) {
                    return y0(7, 15, 1);
                }
            }
            return C0(6, j5, j6);
        } catch (IOException unused) {
            H0(6, j5, j6);
            return 7;
        }
    }

    private int n() {
        char c2 = this.f67f;
        if (c2 == '\t') {
            return z0(0, 2, 51);
        }
        if (c2 == '\f') {
            return z0(0, 3, 51);
        }
        if (c2 == ' ') {
            return z0(0, 1, 51);
        }
        if (c2 == '.') {
            return P(-4611686018427387904L, 3071L);
        }
        if (c2 == 'f') {
            return P(288230376151711744L, 0L);
        }
        if (c2 == 'n') {
            return P(72057594037927936L, 0L);
        }
        if (c2 == 't') {
            return P(144115188075855872L, 0L);
        }
        if (c2 == 'I') {
            return P(8796093022208L, 0L);
        }
        if (c2 == 'J') {
            return P(134217728L, 0L);
        }
        switch (c2) {
            case 'A':
                return P(131072L, 0L);
            case 'B':
                return P(263882790666240L, 0L);
            case 'C':
                return P(1128107587141632L, 0L);
            case 'D':
                return P(1048576L, 0L);
            case 'E':
                return P(268435456L, 0L);
            case 'F':
                return P(2252005972115456L, 0L);
            case 'G':
                return P(4503599627374080L, 0L);
            default:
                switch (c2) {
                    case 'L':
                        return P(1644167616L, 0L);
                    case 'M':
                        return P(2621472L, 0L);
                    case 'N':
                        return P(16809984L, 0L);
                    case 'O':
                        return P(9007199254740992L, 0L);
                    case 'P':
                        return P(4194304L, 0L);
                    default:
                        switch (c2) {
                            case 'R':
                                return P(34359738368L, 0L);
                            case 'S':
                                return P(54888719970562048L, 0L);
                            case 'T':
                                return P(848256040960L, 0L);
                            case 'U':
                                return P(8388608L, 0L);
                            case 'V':
                                return P(4398046511104L, 0L);
                            default:
                                return j(6, 0);
                        }
                }
        }
    }

    private int n0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(5, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'E') {
                if (cK != 'L') {
                    if (cK != 'P') {
                        if (cK == 'X') {
                            return r0(j5, 36028797018963968L, j6, 0L);
                        }
                        if (cK == 'a') {
                            return r0(j5, 0L, j6, 6L);
                        }
                        if (cK == 'c') {
                            return r0(j5, 0L, j6, 136L);
                        }
                        if (cK == 'f') {
                            return r0(j5, Long.MIN_VALUE, j6, 0L);
                        }
                        if (cK == 'n') {
                            return r0(j5, 0L, j6, 1L);
                        }
                    } else {
                        if ((1024 & j5) != 0) {
                            return G0(7, 10);
                        }
                        if ((4096 & j5) != 0) {
                            return G0(7, 12);
                        }
                        if ((549755813888L & j5) != 0) {
                            return G0(7, 39);
                        }
                    }
                } else {
                    if ((128 & j5) != 0) {
                        return G0(7, 7);
                    }
                    if ((512 & j5) != 0) {
                        return G0(7, 9);
                    }
                    if ((8192 & j5) != 0) {
                        return G0(7, 13);
                    }
                    if ((17179869184L & j5) != 0) {
                        return G0(7, 34);
                    }
                    if ((274877906944L & j5) != 0) {
                        return G0(7, 38);
                    }
                }
            } else {
                if ((2048 & j5) != 0) {
                    return G0(7, 11);
                }
                if ((16384 & j5) != 0) {
                    return G0(7, 14);
                }
                if ((32768 & j5) != 0) {
                    return G0(7, 15);
                }
            }
            return D0(6, j5, j6);
        } catch (IOException unused) {
            I0(6, j5, j6);
            return 7;
        }
    }

    private int o() {
        char c2 = this.f67f;
        if (c2 == '\t') {
            return A0(0, 2, 51);
        }
        if (c2 == '\f') {
            return A0(0, 3, 51);
        }
        if (c2 == ' ') {
            return A0(0, 1, 51);
        }
        if (c2 == '.') {
            return Q(-4611686018427387904L, 3071L);
        }
        if (c2 == 'f') {
            return Q(288230376151711744L, 0L);
        }
        if (c2 == 'n') {
            return Q(72057594037927936L, 0L);
        }
        if (c2 == 't') {
            return Q(144115188075855872L, 0L);
        }
        if (c2 == 'I') {
            return Q(8796093022208L, 0L);
        }
        if (c2 == 'J') {
            return Q(134217728L, 0L);
        }
        switch (c2) {
            case 'A':
                return Q(131072L, 0L);
            case 'B':
                return Q(263882790666240L, 0L);
            case 'C':
                return Q(1128107587141632L, 0L);
            case 'D':
                return Q(1048576L, 0L);
            case 'E':
                return Q(268435456L, 0L);
            case 'F':
                return Q(2252005972115456L, 0L);
            case 'G':
                return Q(4503599627374080L, 0L);
            default:
                switch (c2) {
                    case 'L':
                        return Q(1644167616L, 0L);
                    case 'M':
                        return Q(2621472L, 0L);
                    case 'N':
                        return Q(16809984L, 0L);
                    case 'O':
                        return Q(9007199254740992L, 0L);
                    case 'P':
                        return Q(4194304L, 0L);
                    default:
                        switch (c2) {
                            case 'R':
                                return Q(34359738368L, 0L);
                            case 'S':
                                return Q(54888719970562048L, 0L);
                            case 'T':
                                return Q(848256040960L, 0L);
                            case 'U':
                                return Q(8388608L, 0L);
                            case 'V':
                                return Q(4398046511104L, 0L);
                            default:
                                return k(6, 0);
                        }
                }
        }
    }

    private int o0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(5, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'E') {
                if (cK != 'L') {
                    if (cK != 'P') {
                        if (cK == 'X') {
                            return s0(j5, 36028797018963968L, j6, 0L);
                        }
                        if (cK == 'a') {
                            return s0(j5, 0L, j6, 6L);
                        }
                        if (cK == 'c') {
                            return s0(j5, 0L, j6, 136L);
                        }
                        if (cK == 'f') {
                            return s0(j5, Long.MIN_VALUE, j6, 0L);
                        }
                        if (cK == 'n') {
                            return s0(j5, 0L, j6, 1L);
                        }
                    } else {
                        if ((1024 & j5) != 0) {
                            return G0(7, 10);
                        }
                        if ((4096 & j5) != 0) {
                            return G0(7, 12);
                        }
                        if ((549755813888L & j5) != 0) {
                            return G0(7, 39);
                        }
                    }
                } else {
                    if ((128 & j5) != 0) {
                        return G0(7, 7);
                    }
                    if ((512 & j5) != 0) {
                        return G0(7, 9);
                    }
                    if ((8192 & j5) != 0) {
                        return G0(7, 13);
                    }
                    if ((17179869184L & j5) != 0) {
                        return G0(7, 34);
                    }
                    if ((274877906944L & j5) != 0) {
                        return G0(7, 38);
                    }
                }
            } else {
                if ((2048 & j5) != 0) {
                    return G0(7, 11);
                }
                if ((16384 & j5) != 0) {
                    return G0(7, 14);
                }
                if ((32768 & j5) != 0) {
                    return G0(7, 15);
                }
            }
            return E0(6, j5, j6);
        } catch (IOException unused) {
            J0(6, j5, j6);
            return 7;
        }
    }

    private int p() {
        char c2 = this.f67f;
        if (c2 == '\t') {
            return B0(0, 2, 50);
        }
        if (c2 == '\f') {
            return B0(0, 3, 50);
        }
        if (c2 == ' ') {
            return B0(0, 1, 50);
        }
        if (c2 == '.') {
            return R(-4611686018427387904L, 3071L);
        }
        if (c2 == '[') {
            return G0(0, 88);
        }
        if (c2 == ']') {
            return G0(0, 89);
        }
        if (c2 == 'f') {
            return R(288230376151711744L, 0L);
        }
        if (c2 == 'n') {
            return R(72057594037927936L, 0L);
        }
        if (c2 == 't') {
            return R(144115188075855872L, 0L);
        }
        if (c2 == 'I') {
            return R(8796093022208L, 0L);
        }
        if (c2 == 'J') {
            return R(134217728L, 0L);
        }
        switch (c2) {
            case 'A':
                return R(131072L, 0L);
            case 'B':
                return R(263882790666240L, 0L);
            case 'C':
                return R(1128107587141632L, 0L);
            case 'D':
                return R(1048576L, 0L);
            case 'E':
                return R(268435456L, 0L);
            case 'F':
                return R(2252005972115456L, 0L);
            case 'G':
                return R(4503599627374080L, 0L);
            default:
                switch (c2) {
                    case 'L':
                        return R(1644167616L, 0L);
                    case 'M':
                        return R(2621472L, 0L);
                    case 'N':
                        return R(16809984L, 0L);
                    case 'O':
                        return R(9007199254740992L, 0L);
                    case 'P':
                        return R(4194304L, 0L);
                    default:
                        switch (c2) {
                            case 'R':
                                return R(34359738368L, 0L);
                            case 'S':
                                return R(54888719970562048L, 0L);
                            case 'T':
                                return R(848256040960L, 0L);
                            case 'U':
                                return R(8388608L, 0L);
                            case 'V':
                                return R(4398046511104L, 0L);
                            default:
                                return l(6, 0);
                        }
                }
        }
    }

    private int p0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(5, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'E') {
                if (cK != 'L') {
                    if (cK != 'P') {
                        if (cK == 'X') {
                            return t0(j5, 36028797018963968L, j6, 0L);
                        }
                        if (cK == 'a') {
                            return t0(j5, 0L, j6, 6L);
                        }
                        if (cK == 'c') {
                            return t0(j5, 0L, j6, 136L);
                        }
                        if (cK == 'f') {
                            return t0(j5, Long.MIN_VALUE, j6, 0L);
                        }
                        if (cK == 'n') {
                            return t0(j5, 0L, j6, 1L);
                        }
                    } else {
                        if ((1024 & j5) != 0) {
                            return G0(7, 10);
                        }
                        if ((4096 & j5) != 0) {
                            return G0(7, 12);
                        }
                        if ((549755813888L & j5) != 0) {
                            return G0(7, 39);
                        }
                    }
                } else {
                    if ((128 & j5) != 0) {
                        return G0(7, 7);
                    }
                    if ((512 & j5) != 0) {
                        return G0(7, 9);
                    }
                    if ((8192 & j5) != 0) {
                        return G0(7, 13);
                    }
                    if ((17179869184L & j5) != 0) {
                        return G0(7, 34);
                    }
                    if ((274877906944L & j5) != 0) {
                        return G0(7, 38);
                    }
                }
            } else {
                if ((2048 & j5) != 0) {
                    return G0(7, 11);
                }
                if ((16384 & j5) != 0) {
                    return G0(7, 14);
                }
                if ((32768 & j5) != 0) {
                    return G0(7, 15);
                }
            }
            return F0(6, j5, j6);
        } catch (IOException unused) {
            K0(6, j5, j6);
            return 7;
        }
    }

    private int q(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(8, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? cK != 'i' ? C0(9, j5, j6) : u(j5, 0L, j6, 8L) : u(j5, Long.MIN_VALUE, j6, 1L);
        } catch (IOException unused) {
            H0(9, j5, j6);
            return 10;
        }
    }

    private int q0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(6, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'T') {
                if (cK == 'a') {
                    return u0(j5, 0L, j6, 128L);
                }
                if (cK == 'e') {
                    return u0(j5, 0L, j6, 1L);
                }
                if (cK == 'i') {
                    return u0(j5, Long.MIN_VALUE, j6, 0L);
                }
                if (cK == 'k') {
                    return u0(j5, 0L, j6, 8L);
                }
                if (cK == 'm') {
                    return u0(j5, 0L, j6, 2L);
                }
                if (cK == 'r') {
                    return u0(j5, 0L, j6, 4L);
                }
            } else if ((36028797018963968L & j5) != 0) {
                return y0(8, 55, 1);
            }
            return C0(7, j5, j6);
        } catch (IOException unused) {
            H0(7, j5, j6);
            return 8;
        }
    }

    private int r(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(8, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? cK != 'i' ? D0(9, j5, j6) : v(j5, 0L, j6, 8L) : v(j5, Long.MIN_VALUE, j6, 1L);
        } catch (IOException unused) {
            I0(9, j5, j6);
            return 10;
        }
    }

    private int r0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(6, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'T') {
                if (cK == 'a') {
                    return v0(j5, 0L, j6, 128L);
                }
                if (cK == 'e') {
                    return v0(j5, 0L, j6, 1L);
                }
                if (cK == 'i') {
                    return v0(j5, Long.MIN_VALUE, j6, 0L);
                }
                if (cK == 'k') {
                    return v0(j5, 0L, j6, 8L);
                }
                if (cK == 'm') {
                    return v0(j5, 0L, j6, 2L);
                }
                if (cK == 'r') {
                    return v0(j5, 0L, j6, 4L);
                }
            } else if ((36028797018963968L & j5) != 0) {
                return G0(8, 55);
            }
            return D0(7, j5, j6);
        } catch (IOException unused) {
            I0(7, j5, j6);
            return 8;
        }
    }

    private int s(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(8, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? cK != 'i' ? E0(9, j5, j6) : w(j5, 0L, j6, 8L) : w(j5, Long.MIN_VALUE, j6, 1L);
        } catch (IOException unused) {
            J0(9, j5, j6);
            return 10;
        }
    }

    private int s0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(6, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'T') {
                if (cK == 'a') {
                    return w0(j5, 0L, j6, 128L);
                }
                if (cK == 'e') {
                    return w0(j5, 0L, j6, 1L);
                }
                if (cK == 'i') {
                    return w0(j5, Long.MIN_VALUE, j6, 0L);
                }
                if (cK == 'k') {
                    return w0(j5, 0L, j6, 8L);
                }
                if (cK == 'm') {
                    return w0(j5, 0L, j6, 2L);
                }
                if (cK == 'r') {
                    return w0(j5, 0L, j6, 4L);
                }
            } else if ((36028797018963968L & j5) != 0) {
                return G0(8, 55);
            }
            return E0(7, j5, j6);
        } catch (IOException unused) {
            J0(7, j5, j6);
            return 8;
        }
    }

    private int t(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(8, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            return cK != 'e' ? cK != 'i' ? F0(9, j5, j6) : x(j5, 0L, j6, 8L) : x(j5, Long.MIN_VALUE, j6, 1L);
        } catch (IOException unused) {
            K0(9, j5, j6);
            return 10;
        }
    }

    private int t0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(6, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'T') {
                if (cK == 'a') {
                    return x0(j5, 0L, j6, 128L);
                }
                if (cK == 'e') {
                    return x0(j5, 0L, j6, 1L);
                }
                if (cK == 'i') {
                    return x0(j5, Long.MIN_VALUE, j6, 0L);
                }
                if (cK == 'k') {
                    return x0(j5, 0L, j6, 8L);
                }
                if (cK == 'm') {
                    return x0(j5, 0L, j6, 2L);
                }
                if (cK == 'r') {
                    return x0(j5, 0L, j6, 4L);
                }
            } else if ((36028797018963968L & j5) != 0) {
                return G0(8, 55);
            }
            return F0(7, j5, j6);
        } catch (IOException unused) {
            K0(7, j5, j6);
            return 8;
        }
    }

    private int u(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(9, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'd') {
                if (cK == 'f') {
                    return y(j5, 0L, j6, 1L);
                }
                if (cK == 'z') {
                    return y(j5, 0L, j6, 8L);
                }
            } else if ((Long.MIN_VALUE & j5) != 0) {
                return G0(11, 63);
            }
            return C0(10, j5, j6);
        } catch (IOException unused) {
            H0(10, j5, j6);
            return 11;
        }
    }

    private int u0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return C0(7, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'd') {
                return q(j5, 0L, j6, 1L);
            }
            if (cK != 'g') {
                if (cK != 'l') {
                    if (cK == 'n') {
                        return q(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 's') {
                        return (2 & j6) != 0 ? G0(9, 65) : q(j5, 0L, j6, 8L);
                    }
                } else if ((128 & j6) != 0) {
                    return G0(9, 71);
                }
            } else if ((4 & j6) != 0) {
                return G0(9, 66);
            }
            return C0(8, j5, j6);
        } catch (IOException unused) {
            H0(8, j5, j6);
            return 9;
        }
    }

    private int v(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(9, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'd') {
                if (cK == 'f') {
                    return z(j5, 0L, j6, 1L);
                }
                if (cK == 'z') {
                    return z(j5, 0L, j6, 8L);
                }
            } else if ((Long.MIN_VALUE & j5) != 0) {
                return G0(11, 63);
            }
            return D0(10, j5, j6);
        } catch (IOException unused) {
            I0(10, j5, j6);
            return 11;
        }
    }

    private int v0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return D0(7, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'd') {
                return r(j5, 0L, j6, 1L);
            }
            if (cK != 'g') {
                if (cK != 'l') {
                    if (cK == 'n') {
                        return r(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 's') {
                        return (2 & j6) != 0 ? G0(9, 65) : r(j5, 0L, j6, 8L);
                    }
                } else if ((128 & j6) != 0) {
                    return G0(9, 71);
                }
            } else if ((4 & j6) != 0) {
                return G0(9, 66);
            }
            return D0(8, j5, j6);
        } catch (IOException unused) {
            I0(8, j5, j6);
            return 9;
        }
    }

    private int w(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(9, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'd') {
                if (cK == 'f') {
                    return A(j5, 0L, j6, 1L);
                }
                if (cK == 'z') {
                    return A(j5, 0L, j6, 8L);
                }
            } else if ((Long.MIN_VALUE & j5) != 0) {
                return G0(11, 63);
            }
            return E0(10, j5, j6);
        } catch (IOException unused) {
            J0(10, j5, j6);
            return 11;
        }
    }

    private int w0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return E0(7, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'd') {
                return s(j5, 0L, j6, 1L);
            }
            if (cK != 'g') {
                if (cK != 'l') {
                    if (cK == 'n') {
                        return s(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 's') {
                        return (2 & j6) != 0 ? G0(9, 65) : s(j5, 0L, j6, 8L);
                    }
                } else if ((128 & j6) != 0) {
                    return G0(9, 71);
                }
            } else if ((4 & j6) != 0) {
                return G0(9, 66);
            }
            return E0(8, j5, j6);
        } catch (IOException unused) {
            J0(8, j5, j6);
            return 9;
        }
    }

    private int x(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(9, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'd') {
                if (cK == 'f') {
                    return B(j5, 0L, j6, 1L);
                }
                if (cK == 'z') {
                    return B(j5, 0L, j6, 8L);
                }
            } else if ((Long.MIN_VALUE & j5) != 0) {
                return G0(11, 63);
            }
            return F0(10, j5, j6);
        } catch (IOException unused) {
            K0(10, j5, j6);
            return 11;
        }
    }

    private int x0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return F0(7, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK == 'd') {
                return t(j5, 0L, j6, 1L);
            }
            if (cK != 'g') {
                if (cK != 'l') {
                    if (cK == 'n') {
                        return t(j5, Long.MIN_VALUE, j6, 0L);
                    }
                    if (cK == 's') {
                        return (2 & j6) != 0 ? G0(9, 65) : t(j5, 0L, j6, 8L);
                    }
                } else if ((128 & j6) != 0) {
                    return G0(9, 71);
                }
            } else if ((4 & j6) != 0) {
                return G0(9, 66);
            }
            return F0(8, j5, j6);
        } catch (IOException unused) {
            K0(8, j5, j6);
            return 9;
        }
    }

    private int y(long j, long j2, long j3, long j4) {
        long j5 = j4 & j3;
        if (((j2 & j) | j5) == 0) {
            return C0(10, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'e') {
                if (cK == 'i') {
                    return C(j5, 1L);
                }
            } else if ((8 & j5) != 0) {
                return G0(12, 67);
            }
            return C0(11, 0L, j5);
        } catch (IOException unused) {
            H0(11, 0L, j5);
            return 12;
        }
    }

    private int y0(int i, int i2, int i3) {
        this.l = i2;
        this.k = i;
        try {
            this.f67f = this.f64c.k();
            return i(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private int z(long j, long j2, long j3, long j4) {
        long j5 = j4 & j3;
        if (((j2 & j) | j5) == 0) {
            return D0(10, j, j3);
        }
        try {
            char cK = this.f64c.k();
            this.f67f = cK;
            if (cK != 'e') {
                if (cK == 'i') {
                    return D(j5, 1L);
                }
            } else if ((8 & j5) != 0) {
                return G0(12, 67);
            }
            return D0(11, 0L, j5);
        } catch (IOException unused) {
            I0(11, 0L, j5);
            return 12;
        }
    }

    private int z0(int i, int i2, int i3) {
        this.l = i2;
        this.k = i;
        try {
            this.f67f = this.f64c.k();
            return j(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    public f b() {
        int i;
        boolean z;
        int i2;
        String strD;
        String strD2 = null;
        f fVar = null;
        int iM = 0;
        while (true) {
            try {
                this.f67f = this.f64c.a();
                int i3 = this.f68g;
                if (i3 == 0) {
                    this.l = Integer.MAX_VALUE;
                    this.k = 0;
                    iM = m();
                } else if (i3 == 1) {
                    this.l = Integer.MAX_VALUE;
                    this.k = 0;
                    iM = n();
                } else if (i3 == 2) {
                    this.l = Integer.MAX_VALUE;
                    this.k = 0;
                    iM = o();
                } else if (i3 == 3) {
                    this.l = Integer.MAX_VALUE;
                    this.k = 0;
                    iM = p();
                }
                if (this.l == Integer.MAX_VALUE) {
                    int iJ = this.f64c.j();
                    int i4 = this.f64c.i();
                    try {
                        this.f64c.k();
                        this.f64c.f(1);
                        i = iJ;
                        i2 = i4;
                        z = false;
                    } catch (IOException unused) {
                        strD2 = iM <= 1 ? "" : this.f64c.d();
                        char c2 = this.f67f;
                        if (c2 == '\n' || c2 == '\r') {
                            i = iJ + 1;
                            z = true;
                            i2 = 0;
                        } else {
                            i2 = i4 + 1;
                            i = iJ;
                            z = true;
                        }
                    }
                    if (z) {
                        strD = strD2;
                    } else {
                        this.f64c.f(1);
                        strD = iM > 1 ? this.f64c.d() : "";
                    }
                    throw new lasm.c(z, this.f68g, i, i2, strD, this.f67f, 0);
                }
                int i5 = this.k;
                if (i5 + 1 < iM) {
                    this.f64c.f((iM - i5) - 1);
                }
                long[] jArr = s;
                int i6 = this.l;
                if ((jArr[i6 >> 6] & (1 << (i6 & 63))) != 0) {
                    f fVarH = h();
                    fVarH.h = fVar;
                    int i7 = r[this.l];
                    if (i7 != -1) {
                        this.f68g = i7;
                    }
                    return fVarH;
                }
                if (((1 << (i6 & 63)) & u[i6 >> 6]) != 0) {
                    f fVarH2 = h();
                    if (fVar != null) {
                        fVarH2.h = fVar;
                        fVar.f86g = fVarH2;
                    }
                    fVar = fVarH2;
                }
                int i8 = r[this.l];
                if (i8 != -1) {
                    this.f68g = i8;
                }
            } catch (IOException unused2) {
                this.l = 0;
                f fVarH3 = h();
                fVarH3.h = fVar;
                return fVarH3;
            }
        }
    }

    protected f h() {
        String strD = p[this.l];
        if (strD == null) {
            strD = this.f64c.d();
        }
        int iH = this.f64c.h();
        int iG = this.f64c.g();
        int iJ = this.f64c.j();
        int i = this.f64c.i();
        f fVarA = f.a(this.l, strD);
        fVarA.f81b = iH;
        fVarA.f83d = iJ;
        fVarA.f82c = iG;
        fVarA.f84e = i;
        return fVarA;
    }
}
