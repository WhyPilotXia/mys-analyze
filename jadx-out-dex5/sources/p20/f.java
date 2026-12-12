package p20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements m20.i {
    public static final java.lang.String b = "AEIOUY";
    public static final java.lang.String[] c = {"GN", "KN", "PN", "WR", "PS"};
    public static final java.lang.String[] d = {"L", "R", "N", "M", "B", "H", "F", A30.i.s, "W", org.eclipse.jgit.transport.M.c};
    public static final java.lang.String[] e = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};
    public static final java.lang.String[] f = {"L", "T", "K", "S", "N", "M", "B", "Z"};
    public int a = 4;

    public class a {
        public final java.lang.StringBuffer a;
        public final java.lang.StringBuffer b;
        public final int c;

        public a(int i) {
            this.a = new java.lang.StringBuffer(p20.f.this.r());
            this.b = new java.lang.StringBuffer(p20.f.this.r());
            this.c = i;
        }

        public void a(char c) {
            g(c);
            e(c);
        }

        public void b(char c, char c2) {
            g(c);
            e(c2);
        }

        public void c(java.lang.String str) {
            h(str);
            f(str);
        }

        public void d(java.lang.String str, java.lang.String str2) {
            h(str);
            f(str2);
        }

        public void e(char c) {
            if (this.b.length() < this.c) {
                this.b.append(c);
            }
        }

        public void f(java.lang.String str) {
            int length = this.c - this.b.length();
            if (str.length() <= length) {
                this.b.append(str);
            } else {
                this.b.append(str.substring(0, length));
            }
        }

        public void g(char c) {
            if (this.a.length() < this.c) {
                this.a.append(c);
            }
        }

        public void h(java.lang.String str) {
            int length = this.c - this.a.length();
            if (str.length() <= length) {
                this.a.append(str);
            } else {
                this.a.append(str.substring(0, length));
            }
        }

        public java.lang.String i() {
            return this.b.toString();
        }

        public java.lang.String j() {
            return this.a.toString();
        }

        public boolean k() {
            return this.a.length() >= this.c && this.b.length() >= this.c;
        }
    }

    public static boolean i(java.lang.String str, int i, int i2, java.lang.String str2) {
        return o(str, i, i2, new java.lang.String[]{str2});
    }

    public static boolean j(java.lang.String str, int i, int i2, java.lang.String str2, java.lang.String str3) {
        return o(str, i, i2, new java.lang.String[]{str2, str3});
    }

    public static boolean k(java.lang.String str, int i, int i2, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        return o(str, i, i2, new java.lang.String[]{str2, str3, str4});
    }

    public static boolean l(java.lang.String str, int i, int i2, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        return o(str, i, i2, new java.lang.String[]{str2, str3, str4, str5});
    }

    public static boolean m(java.lang.String str, int i, int i2, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6) {
        return o(str, i, i2, new java.lang.String[]{str2, str3, str4, str5, str6});
    }

    public static boolean n(java.lang.String str, int i, int i2, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
        return o(str, i, i2, new java.lang.String[]{str2, str3, str4, str5, str6, str7});
    }

    public static boolean o(java.lang.String str, int i, int i2, java.lang.String[] strArr) {
        int i3;
        if (i < 0 || (i3 = i2 + i) > str.length()) {
            return false;
        }
        java.lang.String strSubstring = str.substring(i, i3);
        for (java.lang.String str2 : strArr) {
            if (strSubstring.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A(java.lang.String str, p20.f.a aVar, int i, boolean z) {
        if (i(str, i, 4, "JOSE") || i(str, 0, 4, "SAN ")) {
            if ((i == 0 && a(str, i + 4) == ' ') || str.length() == 4 || i(str, 0, 4, "SAN ")) {
                aVar.a('H');
            } else {
                aVar.b('J', 'H');
            }
            return i + 1;
        }
        if (i != 0 || i(str, i, 4, "JOSE")) {
            int i2 = i - 1;
            if (O(a(str, i2)) && !z) {
                int i3 = i + 1;
                if (a(str, i3) == 'A' || a(str, i3) == 'O') {
                    aVar.b('J', 'H');
                }
            } else if (i == str.length() - 1) {
                aVar.b('J', ' ');
            } else if (!o(str, i + 1, 1, f) && !k(str, i2, 1, "S", "K", "L")) {
                aVar.a('J');
            }
        } else {
            aVar.b('J', 'A');
        }
        int i4 = i + 1;
        return a(str, i4) == 'J' ? i + 2 : i4;
    }

    public final int B(java.lang.String str, p20.f.a aVar, int i) {
        int i2 = i + 1;
        if (a(str, i2) != 'L') {
            aVar.a('L');
            return i2;
        }
        if (g(str, i)) {
            aVar.g('L');
        } else {
            aVar.a('L');
        }
        return i + 2;
    }

    public final int C(java.lang.String str, p20.f.a aVar, int i) {
        int i2 = i + 1;
        if (a(str, i2) == 'H') {
            aVar.a('F');
            return i + 2;
        }
        aVar.a('P');
        if (j(str, i2, 1, "P", "B")) {
            i2 = i + 2;
        }
        return i2;
    }

    public final int D(java.lang.String str, p20.f.a aVar, int i, boolean z) {
        if (i != str.length() - 1 || z || !i(str, i - 2, 2, "IE") || j(str, i - 4, 2, "ME", "MA")) {
            aVar.a('R');
        } else {
            aVar.e('R');
        }
        int i2 = i + 1;
        return a(str, i2) == 'R' ? i + 2 : i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int E(java.lang.String str, p20.f.a aVar, int i, boolean z) {
        if (!j(str, i - 1, 3, "ISL", "YSL")) {
            if (i != 0 || !i(str, i, 5, "SUGAR")) {
                if (i(str, i, 2, "SH")) {
                    if (l(str, i + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                        aVar.a('S');
                    } else {
                        aVar.a('X');
                    }
                } else {
                    if (j(str, i, 3, "SIO", "SIA") || i(str, i, 4, "SIAN")) {
                        if (z) {
                            aVar.a('S');
                        } else {
                            aVar.b('S', 'X');
                        }
                        return i + 3;
                    }
                    if (i != 0 || !l(str, i + 1, 1, "M", "N", "L", "W")) {
                        int i2 = i + 1;
                        if (i(str, i2, 1, "Z")) {
                            aVar.b('S', 'X');
                            int i3 = i + 1;
                            if (!i(str, i3, 1, "Z")) {
                                return i3;
                            }
                        } else {
                            if (i(str, i, 2, "SC")) {
                                return F(str, aVar, i);
                            }
                            if (i == str.length() - 1 && j(str, i - 2, 2, "AI", "OI")) {
                                aVar.e('S');
                            } else {
                                aVar.a('S');
                            }
                            if (!j(str, i2, 1, "S", "Z")) {
                                return i2;
                            }
                        }
                    }
                }
                return i + 2;
            }
            aVar.b('X', 'S');
        }
        return i + 1;
    }

    public final int F(java.lang.String str, p20.f.a aVar, int i) {
        int i2 = i + 2;
        if (a(str, i2) == 'H') {
            int i3 = i + 3;
            if (n(str, i3, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (j(str, i3, 2, "ER", "EN")) {
                    aVar.d("X", "SK");
                } else {
                    aVar.c("SK");
                }
            } else if (i != 0 || O(a(str, 3)) || a(str, 3) == 'W') {
                aVar.a('X');
            } else {
                aVar.b('X', 'S');
            }
        } else if (k(str, i2, 1, "I", "E", "Y")) {
            aVar.a('S');
        } else {
            aVar.c("SK");
        }
        return i + 3;
    }

    public final int G(java.lang.String str, p20.f.a aVar, int i) {
        if (i(str, i, 4, "TION") || j(str, i, 3, "TIA", "TCH")) {
            aVar.a('X');
            return i + 3;
        }
        if (!i(str, i, 2, "TH") && !i(str, i, 3, "TTH")) {
            aVar.a('T');
            int i2 = i + 1;
            return j(str, i2, 1, "T", "D") ? i + 2 : i2;
        }
        int i3 = i + 2;
        if (j(str, i3, 2, "OM", "AM") || j(str, 0, 4, "VAN ", "VON ") || i(str, 0, 3, "SCH")) {
            aVar.a('T');
            return i3;
        }
        aVar.b('0', 'T');
        return i3;
    }

    public final int H(java.lang.String str, p20.f.a aVar, int i) {
        if (i(str, i, 2, "WR")) {
            aVar.a('R');
            return i + 2;
        }
        if (i == 0) {
            int i2 = i + 1;
            if (O(a(str, i2)) || i(str, i, 2, "WH")) {
                if (O(a(str, i2))) {
                    aVar.b('A', 'F');
                } else {
                    aVar.a('A');
                }
                return i2;
            }
        }
        if ((i == str.length() - 1 && O(a(str, i - 1))) || l(str, i - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") || i(str, 0, 3, "SCH")) {
            aVar.e('F');
        } else if (j(str, i, 4, "WICZ", "WITZ")) {
            aVar.d("TS", "FX");
            return i + 4;
        }
        return i + 1;
    }

    public final int I(java.lang.String str, p20.f.a aVar, int i) {
        if (i == 0) {
            aVar.a('S');
            return i + 1;
        }
        if (i != str.length() - 1 || (!j(str, i - 3, 3, "IAU", "EAU") && !j(str, i - 2, 2, "AU", "OU"))) {
            aVar.c("KS");
        }
        int i2 = i + 1;
        return j(str, i2, 1, "C", "X") ? i + 2 : i2;
    }

    public final int J(java.lang.String str, p20.f.a aVar, int i, boolean z) {
        int i2 = i + 1;
        if (a(str, i2) == 'H') {
            aVar.a('J');
            return i + 2;
        }
        if (k(str, i2, 2, "ZO", "ZI", "ZA") || (z && i > 0 && a(str, i - 1) != 'T')) {
            aVar.d("S", "TS");
        } else {
            aVar.a('S');
        }
        if (a(str, i2) == 'Z') {
            i2 = i + 2;
        }
        return i2;
    }

    public boolean K(java.lang.String str, java.lang.String str2) {
        return L(str, str2, false);
    }

    public boolean L(java.lang.String str, java.lang.String str2, boolean z) {
        return q(str, z).equals(q(str2, z));
    }

    public final boolean M(java.lang.String str) {
        for (java.lang.String str2 : c) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean N(java.lang.String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    public final boolean O(char c2) {
        return b.indexOf(c2) != -1;
    }

    public void P(int i) {
        this.a = i;
    }

    public char a(java.lang.String str, int i) {
        if (i < 0 || i >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i);
    }

    public final java.lang.String b(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.lang.String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        return strTrim.toUpperCase(java.util.Locale.ENGLISH);
    }

    public final boolean c(java.lang.String str, int i) {
        if (i(str, i, 4, "CHIA")) {
            return true;
        }
        if (i <= 1) {
            return false;
        }
        int i2 = i - 2;
        if (O(a(str, i2)) || !i(str, i - 1, 3, "ACH")) {
            return false;
        }
        char cA = a(str, i + 2);
        return !(cA == 'I' || cA == 'E') || j(str, i2, 6, "BACHER", "MACHER");
    }

    public final boolean d(java.lang.String str, int i) {
        if (i != 0) {
            return false;
        }
        int i2 = i + 1;
        return (j(str, i2, 5, "HARAC", "HARIS") || l(str, i2, 3, "HOR", "HYM", "HIA", "HEM")) && !i(str, 0, 5, "CHORE");
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) {
        return p(str);
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return p((java.lang.String) obj);
        }
        throw new m20.C1123g("DoubleMetaphone encode parameter is not of type String");
    }

    public final boolean f(java.lang.String str, int i) {
        if (!j(str, 0, 4, "VAN ", "VON ") && !i(str, 0, 3, "SCH") && !k(str, i - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i2 = i + 2;
            if (!j(str, i2, 1, "T", "S")) {
                if (!l(str, i - 1, 1, A30.i.r, "O", "U", "E") && i != 0) {
                    return false;
                }
                if (!o(str, i2, 1, d) && i + 1 != str.length() - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean g(java.lang.String str, int i) {
        if (i == str.length() - 3 && k(str, i - 1, 4, "ILLO", "ILLA", "ALLE")) {
            return true;
        }
        return (j(str, str.length() - 2, 2, "AS", "OS") || j(str, str.length() - 1, 1, A30.i.r, "O")) && i(str, i - 1, 4, "ALLE");
    }

    public final boolean h(java.lang.String str, int i) {
        int i2 = i + 1;
        if (a(str, i2) == 'M') {
            return true;
        }
        return i(str, i + (-1), 3, "UMB") && (i2 == str.length() - 1 || i(str, i + 2, 2, "ER"));
    }

    public java.lang.String p(java.lang.String str) {
        return q(str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [p20.f] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    public java.lang.String q(java.lang.String str, boolean z) {
        int i;
        ?? B = b(str);
        if (B == 0) {
            return null;
        }
        boolean zN = N(B);
        ?? M = M(B);
        p20.f.a aVar = new p20.f.a(r());
        while (!aVar.k() && M <= B.length() - 1) {
            char cCharAt = B.charAt(M);
            if (cCharAt == 199) {
                aVar.a('S');
            } else if (cCharAt != 209) {
                switch (cCharAt) {
                    case 'A':
                    case A30.f.r1 /* 69 */:
                    case A30.f.t1 /* 73 */:
                    case A30.f.v1 /* 79 */:
                    case 'U':
                    case A30.f.y1 /* 89 */:
                        M = s(aVar, M);
                        break;
                    case M60.a.h /* 66 */:
                        aVar.a('P');
                        i = M + 1;
                        if (a(B, i) != 'B') {
                            M = i;
                            break;
                        } else {
                            M += 2;
                            break;
                        }
                    case M60.a.i /* 67 */:
                        M = t(B, aVar, M);
                        break;
                    case 'D':
                        M = w(B, aVar, M);
                        break;
                    case 'F':
                        aVar.a('F');
                        i = M + 1;
                        if (a(B, i) != 'F') {
                            M = i;
                            break;
                        } else {
                            M += 2;
                            break;
                        }
                    case A30.f.s1 /* 71 */:
                        M = x(B, aVar, M, zN);
                        break;
                    case 'H':
                        M = z(B, aVar, M);
                        break;
                    case 'J':
                        M = A(B, aVar, M, zN);
                        break;
                    case 'K':
                        aVar.a('K');
                        i = M + 1;
                        if (a(B, i) != 'K') {
                            M = i;
                            break;
                        } else {
                            M += 2;
                            break;
                        }
                    case n20.AbstractC1172g.l /* 76 */:
                        M = B(B, aVar, M);
                        break;
                    case A30.f.u1 /* 77 */:
                        aVar.a('M');
                        if (!h(B, M)) {
                            break;
                        } else {
                            M += 2;
                            break;
                        }
                    case 'N':
                        aVar.a('N');
                        i = M + 1;
                        if (a(B, i) != 'N') {
                            M = i;
                            break;
                        } else {
                            M += 2;
                            break;
                        }
                    case A30.f.w1 /* 80 */:
                        M = C(B, aVar, M);
                        break;
                    case 'Q':
                        aVar.a('K');
                        i = M + 1;
                        if (a(B, i) != 'Q') {
                            M = i;
                            break;
                        } else {
                            M += 2;
                            break;
                        }
                    case 'R':
                        M = D(B, aVar, M, zN);
                        break;
                    case 'S':
                        M = E(B, aVar, M, zN);
                        break;
                    case 'T':
                        M = G(B, aVar, M);
                        break;
                    case 'V':
                        aVar.a('F');
                        i = M + 1;
                        if (a(B, i) != 'V') {
                            M = i;
                            break;
                        } else {
                            M += 2;
                            break;
                        }
                    case 'W':
                        M = H(B, aVar, M);
                        break;
                    case A30.f.x1 /* 88 */:
                        M = I(B, aVar, M);
                        break;
                    case 'Z':
                        M = J(B, aVar, M, zN);
                        break;
                }
            } else {
                aVar.a('N');
            }
            M++;
        }
        return z ? aVar.i() : aVar.j();
    }

    public int r() {
        return this.a;
    }

    public final int s(p20.f.a aVar, int i) {
        if (i == 0) {
            aVar.a('A');
        }
        return i + 1;
    }

    public final int t(java.lang.String str, p20.f.a aVar, int i) {
        if (c(str, i)) {
            aVar.a('K');
        } else if (i == 0 && i(str, i, 6, "CAESAR")) {
            aVar.a('S');
        } else {
            if (i(str, i, 2, "CH")) {
                return v(str, aVar, i);
            }
            if (!i(str, i, 2, "CZ") || i(str, i - 2, 4, "WICZ")) {
                int i2 = i + 1;
                if (i(str, i2, 3, "CIA")) {
                    aVar.a('X');
                } else {
                    if (i(str, i, 2, "CC") && (i != 1 || a(str, 0) != 'M')) {
                        return u(str, aVar, i);
                    }
                    if (k(str, i, 2, "CK", "CG", "CQ")) {
                        aVar.a('K');
                    } else if (!k(str, i, 2, "CI", "CE", "CY")) {
                        aVar.a('K');
                        if (!k(str, i2, 2, " C", " Q", " G")) {
                            if (!k(str, i2, 1, "C", "K", "Q") || j(str, i2, 2, "CE", "CI")) {
                                return i2;
                            }
                        }
                    } else if (k(str, i, 3, "CIO", "CIE", "CIA")) {
                        aVar.b('S', 'X');
                    } else {
                        aVar.a('S');
                    }
                }
                return i + 3;
            }
            aVar.b('S', 'X');
        }
        return i + 2;
    }

    public final int u(java.lang.String str, p20.f.a aVar, int i) {
        int i2 = i + 2;
        if (!k(str, i2, 1, "I", "E", "H") || i(str, i2, 2, "HU")) {
            aVar.a('K');
            return i2;
        }
        if ((i == 1 && a(str, i - 1) == 'A') || j(str, i - 1, 5, "UCCEE", "UCCES")) {
            aVar.c("KS");
        } else {
            aVar.a('X');
        }
        return i + 3;
    }

    public final int v(java.lang.String str, p20.f.a aVar, int i) {
        if (i > 0 && i(str, i, 4, "CHAE")) {
            aVar.b('K', 'X');
        } else {
            if (!d(str, i) && !f(str, i)) {
                if (i <= 0) {
                    aVar.a('X');
                } else if (i(str, 0, 2, "MC")) {
                    aVar.a('K');
                } else {
                    aVar.b('X', 'K');
                }
                return i + 2;
            }
            aVar.a('K');
        }
        return i + 2;
    }

    public final int w(java.lang.String str, p20.f.a aVar, int i) {
        if (!i(str, i, 2, "DG")) {
            if (j(str, i, 2, "DT", "DD")) {
                aVar.a('T');
                return i + 2;
            }
            aVar.a('T');
            return i + 1;
        }
        int i2 = i + 2;
        if (k(str, i2, 1, "I", "E", "Y")) {
            aVar.a('J');
            return i + 3;
        }
        aVar.c("TK");
        return i2;
    }

    public final int x(java.lang.String str, p20.f.a aVar, int i, boolean z) {
        int i2;
        int i3 = i + 1;
        if (a(str, i3) == 'H') {
            return y(str, aVar, i);
        }
        if (a(str, i3) == 'N') {
            if (i == 1 && O(a(str, 0)) && !z) {
                aVar.d("KN", "N");
            } else if (i(str, i + 2, 2, "EY") || a(str, i3) == 'Y' || z) {
                aVar.c("KN");
            } else {
                aVar.d("N", "KN");
            }
        } else if (i(str, i3, 2, "LI") && !z) {
            aVar.d("KL", "L");
        } else if (i == 0 && (a(str, i3) == 'Y' || o(str, i3, 2, e))) {
            aVar.b('K', 'J');
        } else {
            if (i(str, i3, 2, "ER") || a(str, i3) == 'Y') {
                i2 = 3;
                if (!k(str, 0, 6, "DANGER", "RANGER", "MANGER")) {
                    int i4 = i - 1;
                    if (!j(str, i4, 1, "E", "I") && !j(str, i4, 3, "RGY", "OGY")) {
                        aVar.b('K', 'J');
                    }
                }
            } else {
                i2 = 3;
            }
            if (!k(str, i3, 1, "E", "I", "Y") && !j(str, i - 1, 4, "AGGI", "OGGI")) {
                if (a(str, i3) != 'G') {
                    aVar.a('K');
                    return i3;
                }
                int i5 = i + 2;
                aVar.a('K');
                return i5;
            }
            if (j(str, 0, 4, "VAN ", "VON ") || i(str, 0, i2, "SCH") || i(str, i3, 2, "ET")) {
                aVar.a('K');
            } else if (i(str, i3, i2, "IER")) {
                aVar.a('J');
            } else {
                aVar.b('J', 'K');
            }
        }
        return i + 2;
    }

    public final int y(java.lang.String str, p20.f.a aVar, int i) {
        if (i > 0 && !O(a(str, i - 1))) {
            aVar.a('K');
        } else {
            if (i == 0) {
                int i2 = i + 2;
                if (a(str, i2) == 'I') {
                    aVar.a('J');
                    return i2;
                }
                aVar.a('K');
                return i2;
            }
            if ((i <= 1 || !k(str, i - 2, 1, "B", "H", "D")) && ((i <= 2 || !k(str, i - 3, 1, "B", "H", "D")) && (i <= 3 || !j(str, i - 4, 1, "B", "H")))) {
                if (i > 2 && a(str, i - 1) == 'U' && m(str, i - 3, 1, "C", "G", "L", "R", "T")) {
                    aVar.a('F');
                } else if (i > 0 && a(str, i - 1) != 'I') {
                    aVar.a('K');
                }
            }
        }
        return i + 2;
    }

    public final int z(java.lang.String str, p20.f.a aVar, int i) {
        if ((i != 0 && !O(a(str, i - 1))) || !O(a(str, i + 1))) {
            return i + 1;
        }
        aVar.a('H');
        return i + 2;
    }
}
