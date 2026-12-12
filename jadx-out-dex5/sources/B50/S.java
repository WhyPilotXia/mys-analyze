package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class S extends B50.C<B50.T> {
    public static final java.lang.String A = "message";
    public static final java.lang.String B = "onto";
    public static final java.lang.String C = "onto_name";
    public static final java.lang.String D = "patch";
    public static final java.lang.String E = "orig-head";
    public static final java.lang.String F = "head";
    public static final java.lang.String G = "amend";
    public static final java.lang.String H = "message-fixup";
    public static final java.lang.String I = "message-squash";
    public static final java.lang.String J = "autostash";
    public static final java.lang.String K = "On {0}: autostash";
    public static final java.lang.String L = "rewritten";
    public static final java.lang.String M = "current-commit";
    public static final java.lang.String N = "rebase:";
    public static volatile /* synthetic */ int[] O = null;
    public static volatile /* synthetic */ int[] P = null;
    public static volatile /* synthetic */ int[] Q = null;
    public static final /* synthetic */ boolean R = false;
    public static volatile /* synthetic */ int[] S = null;
    public static volatile /* synthetic */ int[] T = null;
    public static final java.lang.String o = "rebase-merge";
    public static final java.lang.String p = "rebase-apply";
    public static final java.lang.String q = "stopped-sha";
    public static final java.lang.String r = "author-script";
    public static final java.lang.String s = "done";
    public static final java.lang.String t = "GIT_AUTHOR_DATE";
    public static final java.lang.String u = "GIT_AUTHOR_EMAIL";
    public static final java.lang.String v = "GIT_AUTHOR_NAME";
    public static final java.lang.String w = "git-rebase-todo";
    public static final java.lang.String x = "head-name";
    public static final java.lang.String y = "interactive";
    public static final java.lang.String z = "quiet";
    public B50.S.b c;
    public m60.F d;
    public java.lang.String e;
    public e60.Y f;
    public final m60.O g;
    public final B50.S.c h;
    public B50.S.a i;
    public boolean j;
    public m60.F k;
    public boolean l;
    public h60.AbstractC0997i m;
    public boolean n;

    public interface a {
        java.lang.String a(java.lang.String str);

        void b(java.util.List<e60.C0781a0> list);
    }

    public enum b {
        BEGIN,
        CONTINUE,
        SKIP,
        ABORT,
        PROCESS_STEPS;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.S.b[] valuesCustom() {
            B50.S.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            B50.S.b[] bVarArr = new B50.S.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public static class c {
        public final java.io.File a;
        public java.io.File b;

        public c(java.io.File file) {
            this.a = file;
        }

        public static void d(java.io.File file, java.lang.String str) throws java.io.IOException {
            try {
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file, true);
                try {
                    fileOutputStream.write(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                    fileOutputStream.write(10);
                } finally {
                    fileOutputStream.close();
                }
            } finally {
            }
        }

        public static void e(java.io.File file, java.lang.String str, java.lang.String str2) throws java.io.IOException {
            java.io.File file2 = new java.io.File(file, str);
            java.lang.Throwable th = null;
            try {
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file2);
                try {
                    fileOutputStream.write(str2.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                    fileOutputStream.write(10);
                } finally {
                    fileOutputStream.close();
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null == th2) {
                    throw null;
                }
                th.addSuppressed(th2);
            }
        }

        public static java.lang.String k(java.io.File file) throws java.io.IOException {
            byte[] bArrD = v60.A.d(file);
            return v60.O.i(bArrD, 0, v60.O.N(bArrD, bArrD.length) + 1);
        }

        public static java.lang.String l(java.io.File file, java.lang.String str) throws java.io.IOException {
            return k(new java.io.File(file, str));
        }

        public void f(java.lang.String str, java.lang.String str2) throws java.io.IOException {
            e(g(), str, str2);
        }

        public java.io.File g() {
            if (this.b == null) {
                java.io.File file = new java.io.File(this.a, B50.S.p);
                if (file.exists()) {
                    this.b = file;
                } else {
                    this.b = new java.io.File(this.a, B50.S.o);
                }
            }
            return this.b;
        }

        public java.io.File h(java.lang.String str) {
            return new java.io.File(g(), str);
        }

        public java.lang.String i(java.lang.String str) {
            return java.lang.String.valueOf(g().getName()) + K50.c.r + str;
        }

        public java.io.File j() {
            return new java.io.File(g(), B50.S.L);
        }

        public java.lang.String m(java.lang.String str) throws java.io.IOException {
            try {
                return l(g(), str);
            } catch (java.io.FileNotFoundException e) {
                if (B50.S.C.equals(str)) {
                    java.io.File fileH = h(B50.S.C.replace('_', Y30.f.h));
                    if (fileH.exists()) {
                        return k(fileH);
                    }
                }
                throw e;
            }
        }
    }

    public S(e60.n0 n0Var) {
        super(n0Var);
        this.c = B50.S.b.BEGIN;
        this.f = e60.J.b;
        this.j = false;
        this.m = h60.AbstractC0997i.e;
        this.n = false;
        this.g = new m60.O(n0Var);
        this.h = new B50.S.c(n0Var.B());
    }

    public static java.lang.String A(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.i() ? interfaceC0783b0.getTarget().getName() : interfaceC0783b0.a().getName();
    }

    public static java.lang.String C(int i) {
        int i2 = i % 10;
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? "th" : "rd" : "nd" : "st";
    }

    public static int K(java.lang.String str) {
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("This is a combination of (.*) commits").matcher(str.substring(0, str.indexOf(10)));
        if (matcher.find()) {
            return java.lang.Integer.parseInt(matcher.group(1));
        }
        throw new java.lang.IllegalArgumentException();
    }

    public static java.lang.String a0(java.lang.String str) {
        int length;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.lang.String str2 : str.split(b60.C0535b.h)) {
            if (!str2.trim().startsWith("#")) {
                sb.append(str2);
                sb.append(b60.C0535b.h);
            }
        }
        if (!str.endsWith(b60.C0535b.h) && (length = sb.length()) > 0) {
            int i = length - 1;
            if (sb.charAt(i) == '\n') {
                sb.deleteCharAt(i);
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = Q;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[B50.C0204j.a.values().length];
        try {
            iArr2[B50.C0204j.a.CONFLICTING.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[B50.C0204j.a.FAILED.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[B50.C0204j.a.OK.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        Q = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] f() {
        int[] iArr = O;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[B50.S.b.valuesCustom().length];
        try {
            iArr2[B50.S.b.ABORT.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[B50.S.b.BEGIN.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[B50.S.b.CONTINUE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[B50.S.b.PROCESS_STEPS.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[B50.S.b.SKIP.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        O = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] g() {
        int[] iArr = P;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.C0781a0.a.valuesCustom().length];
        try {
            iArr2[e60.C0781a0.a.COMMENT.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.C0781a0.a.EDIT.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.C0781a0.a.FIXUP.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.C0781a0.a.PICK.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.C0781a0.a.REWORD.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[e60.C0781a0.a.SQUASH.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        P = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] h() {
        int[] iArr = S;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.i0.c.valuesCustom().length];
        try {
            iArr2[e60.i0.c.FAST_FORWARD.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.i0.c.FORCED.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.i0.c.IO_FAILURE.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.i0.c.LOCK_FAILURE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.i0.c.NEW.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[e60.i0.c.NOT_ATTEMPTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[e60.i0.c.NO_CHANGE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[e60.i0.c.REJECTED.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_CURRENT_BRANCH.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_MISSING_OBJECT.ordinal()] = 11;
        } catch (java.lang.NoSuchFieldError unused10) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_OTHER_REASON.ordinal()] = 12;
        } catch (java.lang.NoSuchFieldError unused11) {
        }
        try {
            iArr2[e60.i0.c.RENAMED.ordinal()] = 10;
        } catch (java.lang.NoSuchFieldError unused12) {
        }
        S = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] i() {
        int[] iArr = T;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.t0.valuesCustom().length];
        try {
            iArr2[e60.t0.APPLY.ordinal()] = 11;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.t0.BARE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.t0.BISECTING.ordinal()] = 14;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.t0.CHERRY_PICKING.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.t0.CHERRY_PICKING_RESOLVED.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[e60.t0.MERGING.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[e60.t0.MERGING_RESOLVED.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[e60.t0.REBASING.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[e60.t0.REBASING_INTERACTIVE.ordinal()] = 13;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        try {
            iArr2[e60.t0.REBASING_MERGE.ordinal()] = 12;
        } catch (java.lang.NoSuchFieldError unused10) {
        }
        try {
            iArr2[e60.t0.REBASING_REBASING.ordinal()] = 10;
        } catch (java.lang.NoSuchFieldError unused11) {
        }
        try {
            iArr2[e60.t0.REVERTING.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused12) {
        }
        try {
            iArr2[e60.t0.REVERTING_RESOLVED.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused13) {
        }
        try {
            iArr2[e60.t0.SAFE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused14) {
        }
        T = iArr2;
        return iArr2;
    }

    private void o() throws C50.H {
        if (this.c == B50.S.b.PROCESS_STEPS && this.h.h(s).exists()) {
            throw new C50.H(java.text.MessageFormat.format(P50.a.d().Rd, this.a.w0().name()));
        }
        if (this.c != B50.S.b.BEGIN) {
            switch (i()[this.a.w0().ordinal()]) {
                case 9:
                case 10:
                case 12:
                case 13:
                    return;
                case 11:
                default:
                    throw new C50.H(java.text.MessageFormat.format(P50.a.d().Rd, this.a.w0().name()));
            }
        } else {
            if (i()[this.a.w0().ordinal()] != 2) {
                throw new C50.H(java.text.MessageFormat.format(P50.a.d().Rd, this.a.w0().name()));
            }
            if (this.d == null) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().v7, "upstream"));
            }
        }
    }

    public static java.lang.String v(boolean z2, m60.F f, java.lang.String str, int i) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String strC = C(i);
        sb.setLength(0);
        sb.append("# This is a combination of ");
        sb.append(i);
        sb.append(" commits.\n");
        sb.append(str.substring(str.indexOf(10) + 1));
        sb.append(b60.C0535b.h);
        if (z2) {
            sb.append("# This is the ");
            sb.append(i);
            sb.append(strC);
            sb.append(" commit message:\n");
            sb.append(f.s1());
        } else {
            sb.append("# The ");
            sb.append(i);
            sb.append(strC);
            sb.append(" commit message will be skipped:\n# ");
            sb.append(f.s1().replaceAll("([\n\r])", "$1# "));
        }
        return sb.toString();
    }

    public final java.util.List<m60.F> B(m60.F f) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < f.u1(); i++) {
            java.lang.String name = f.t1(i).getName();
            if (new java.io.File(this.h.j(), name).exists()) {
                java.lang.String strL = B50.S.c.l(this.h.j(), name);
                if (strL.length() == 0) {
                    arrayList.add(this.g.D2(this.a.A2("HEAD")));
                } else {
                    arrayList.add(this.g.D2(e60.M.J0(strL)));
                }
            } else {
                arrayList.add(f.t1(i));
            }
        }
        return arrayList;
    }

    public final e60.M D() throws java.io.IOException {
        try {
            try {
                return e60.M.J0(this.h.m(E));
            } catch (java.io.FileNotFoundException unused) {
                return e60.M.J0(this.h.m(F));
            }
        } catch (java.io.FileNotFoundException unused2) {
            return this.a.v2();
        }
    }

    public final java.lang.String E() {
        return "Upstream, based on " + e60.n0.I2(this.e);
    }

    public final B50.T F() throws C50.AbstractC0228i, java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0Z = z();
        e60.M mA = interfaceC0783b0Z.a();
        if (mA == null) {
            throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, "HEAD"));
        }
        java.lang.String strA = A(interfaceC0783b0Z);
        m60.F fB2 = this.g.b2(mA);
        m60.F fB22 = this.g.b2(this.d.U0());
        if (!H() && this.g.F1(fB22, fB2)) {
            return B50.T.h;
        }
        if (!H() && this.g.F1(fB2, fB22)) {
            this.f.b(java.text.MessageFormat.format(P50.a.d().xa, this.d.y1()), 0);
            q(strA, this.d);
            this.f.c();
            e0(strA, this.d, fB22);
            return B50.T.i;
        }
        this.f.b(P50.a.d().q8, 0);
        v60.C1758t.x(this.h.g(), true);
        this.a.U2(mA);
        this.h.f(E, mA.Q());
        this.h.f(F, mA.Q());
        this.h.f(x, strA);
        this.h.f(B, this.d.Q());
        this.h.f(C, this.e);
        if (H() || this.n) {
            this.h.f(y, "");
        }
        this.h.f("quiet", "");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(new e60.C0781a0("# Created by EGit: rebasing " + mA.Q() + " onto " + this.d.Q()));
        java.util.List<m60.F> listM = m(fB2);
        e60.V vC1 = this.g.c1();
        for (m60.F f : listM) {
            arrayList.add(new e60.C0781a0(e60.C0781a0.a.PICK, vC1.g(f), f.y1()));
        }
        this.a.V2(this.h.i(w), arrayList, false);
        this.f.c();
        this.f.b(java.text.MessageFormat.format(P50.a.d().Aa, this.d.y1()), 0);
        try {
            if (!q(strA, this.d)) {
            }
            this.f.c();
            return null;
        } finally {
            v60.C1758t.h(this.h.g(), 1);
        }
    }

    public final void G(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        this.h.f(str, "# This is a combination of 1 commits.\n# The first commit's message is:\n" + str2);
    }

    public final boolean H() {
        return this.i != null;
    }

    public final e60.X I() throws java.io.IOException {
        java.io.File fileH = this.h.h(r);
        try {
            return J(v60.A.d(fileH));
        } catch (java.io.FileNotFoundException e) {
            if (fileH.exists()) {
                throw e;
            }
            return null;
        }
    }

    public e60.X J(byte[] bArr) {
        int iX;
        int iW;
        if (bArr.length == 0) {
            return null;
        }
        java.util.HashMap map = new java.util.HashMap();
        int i = 0;
        while (i < bArr.length && (iX = v60.O.x(bArr, i)) != i && (iW = v60.O.w(bArr, i, '=')) != iX) {
            map.put(v60.O.i(bArr, i, iW - 1), v60.O.i(bArr, iW + 1, iX - 2));
            i = iX;
        }
        java.lang.String str = (java.lang.String) map.get("GIT_AUTHOR_NAME");
        java.lang.String str2 = (java.lang.String) map.get("GIT_AUTHOR_EMAIL");
        java.lang.String str3 = (java.lang.String) map.get(t);
        long j = java.lang.Long.parseLong(str3.substring(str3.startsWith("@") ? 1 : 0, str3.indexOf(32))) * 1000;
        java.lang.String strSubstring = str3.substring(str3.indexOf(32) + 1);
        int i2 = ((java.lang.Integer.parseInt(strSubstring.substring(1, 3)) * 60) + java.lang.Integer.parseInt(strSubstring.substring(3, 5))) * (strSubstring.charAt(0) == '+' ? 1 : -1);
        if (str == null || str2 == null) {
            return null;
        }
        return new e60.X(str, str2, j, i2);
    }

    public final void L(int i) throws java.io.IOException {
        if (i == 0) {
            return;
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.util.LinkedList linkedList2 = new java.util.LinkedList();
        for (e60.C0781a0 c0781a0 : this.a.w2(this.h.i(w), true)) {
            if (linkedList2.size() >= i || e60.C0781a0.a.COMMENT.equals(c0781a0.b())) {
                linkedList.add(c0781a0);
            } else {
                linkedList2.add(c0781a0);
            }
        }
        this.a.V2(this.h.i(w), linkedList, false);
        if (linkedList2.isEmpty()) {
            return;
        }
        this.a.V2(this.h.i(s), linkedList2, true);
    }

    public final B50.T M(e60.C0781a0 c0781a0, boolean z2) throws H50.J, C50.AbstractC0228i, java.io.IOException {
        boolean z3;
        if (e60.C0781a0.a.COMMENT.equals(c0781a0.b())) {
            return null;
        }
        if (this.n && z2 && (e60.C0781a0.a.EDIT.equals(c0781a0.b()) || e60.C0781a0.a.PICK.equals(c0781a0.b()))) {
            i0();
        }
        java.util.Collection<e60.M> collectionA0 = this.a.m1().a0(c0781a0.d());
        if (collectionA0.size() != 1) {
            throw new C50.p(P50.a.d().a1);
        }
        m60.F fD2 = this.g.D2(collectionA0.iterator().next());
        if (z2) {
            if (this.f.isCancelled()) {
                return B50.T.h(B50.T.a.STOPPED, fD2);
            }
            B50.T tS = s(fD2);
            if (tS != null) {
                return tS;
            }
        }
        int i = g()[c0781a0.b().ordinal()];
        if (i != 2) {
            if (i == 3) {
                this.h.f(G, fD2.Q());
                return Z(fD2, B50.T.a.EDIT);
            }
            if (i != 4) {
                if (i == 5) {
                    z3 = false;
                }
                return null;
            }
            z3 = true;
            N();
            java.util.List<e60.C0781a0> listW2 = this.a.w2(this.h.i(w), false);
            e60.C0781a0 c0781a02 = listW2.isEmpty() ? null : listW2.get(0);
            java.io.File fileH = this.h.h(H);
            java.io.File fileH2 = this.h.h(I);
            if (z3 && fileH.exists()) {
                fileH.delete();
            }
            this.k = x(z3, fD2, c0781a02, fileH, fileH2);
            return null;
        }
        java.lang.String strA = this.i.a(fD2.s1());
        try {
            B50.B b2 = new B50.B(this.a);
            try {
                this.k = b2.x().B(strA).q(true).C(true).call();
                return null;
            } finally {
                b2.close();
            }
        } finally {
        }
    }

    public final void N() throws C50.AbstractC0228i, java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g(e60.C0805v.H0);
        java.lang.Throwable th = null;
        e60.M mA = interfaceC0783b0G == null ? null : interfaceC0783b0G.a();
        try {
            B50.B bW2 = B50.B.w2(this.a);
            try {
                bW2.k1().s(B50.b0.a.SOFT).u("HEAD~1").call();
                bW2.close();
                this.a.U2(mA);
            } catch (java.lang.Throwable th2) {
                if (bW2 != null) {
                    bW2.close();
                }
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (java.lang.Throwable th4) {
                this.a.U2(mA);
                throw th4;
            }
            this.a.U2(mA);
            throw th4;
        }
    }

    public B50.S O(B50.S.a aVar) {
        return P(aVar, false);
    }

    public B50.S P(B50.S.a aVar, boolean z2) {
        this.j = z2;
        this.i = aVar;
        return this;
    }

    public B50.S Q(B50.S.b bVar) {
        this.c = bVar;
        return this;
    }

    public B50.S R(boolean z2) {
        this.n = z2;
        return this;
    }

    public B50.S S(e60.Y y2) {
        if (y2 == null) {
            y2 = e60.J.b;
        }
        this.f = y2;
        return this;
    }

    public B50.S T(h60.AbstractC0997i abstractC0997i) {
        this.m = abstractC0997i;
        return this;
    }

    public B50.S U(e60.AbstractC0782b abstractC0782b) {
        try {
            this.d = this.g.D2(abstractC0782b);
            this.e = abstractC0782b.Q();
            return this;
        } catch (java.io.IOException e) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().P2, abstractC0782b.Q()), e);
        }
    }

    public B50.S V(java.lang.String str) throws C50.z {
        try {
            if (this.a.A2(str) == null) {
                throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, str));
            }
            this.d = this.g.D2(this.a.A2(str));
            this.e = str;
            return this;
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.S W(m60.F f) {
        this.d = f;
        this.e = f.Q();
        return this;
    }

    public B50.S X(java.lang.String str) {
        if (this.d == null) {
            throw new java.lang.IllegalStateException("setUpstreamName must be called after setUpstream.");
        }
        this.e = str;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:6:0x0013, B:8:0x001b, B:13:0x0027, B:15:0x003e, B:16:0x0044), top: B:28:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m60.F Y(boolean z2, e60.C0781a0 c0781a0) throws C50.AbstractC0228i, java.io.IOException {
        m60.F fCall;
        java.lang.String strM = this.h.m(I);
        try {
            B50.B b2 = new B50.B(this.a);
            if (c0781a0 != null) {
                try {
                    if (c0781a0.b() == e60.C0781a0.a.FIXUP || c0781a0.b() == e60.C0781a0.a.SQUASH) {
                        fCall = b2.x().B(strM).q(true).C(true).call();
                    } else {
                        if (z2) {
                            strM = this.i.a(strM);
                        }
                        fCall = b2.x().B(a0(strM)).q(true).C(true).call();
                        this.h.h(I).delete();
                        this.h.h(H).delete();
                    }
                } catch (java.lang.Throwable th) {
                    b2.close();
                    throw th;
                }
            } else {
                if (z2) {
                }
                fCall = b2.x().B(a0(strM)).q(true).C(true).call();
                this.h.h(I).delete();
                this.h.h(H).delete();
            }
            b2.close();
            return fCall;
        } finally {
        }
    }

    public final B50.T Z(m60.F f, B50.T.a aVar) throws java.io.IOException {
        this.h.f(r, b0(f.k1()));
        this.h.f("message", f.s1());
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            F50.f fVar = new F50.f(byteArrayOutputStream);
            try {
                fVar.i2(this.a);
                fVar.z(f.t1(0), f);
                fVar.close();
                this.h.f(D, new java.lang.String(byteArrayOutputStream.toByteArray(), java.nio.charset.StandardCharsets.UTF_8));
                this.h.f(q, this.a.m1().g(f).l());
                this.a.O2(null);
                return B50.T.h(aVar, f);
            } catch (java.lang.Throwable th) {
                fVar.close();
                throw th;
            }
        } finally {
        }
    }

    public java.lang.String b0(e60.X x2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(100);
        sb.append("GIT_AUTHOR_NAME");
        sb.append("='");
        sb.append(x2.getName());
        sb.append("'\n");
        sb.append("GIT_AUTHOR_EMAIL");
        sb.append("='");
        sb.append(x2.c());
        sb.append("'\n");
        sb.append(t);
        sb.append("='");
        sb.append("@");
        java.lang.String strH = x2.h();
        sb.append(strH.substring(strH.lastIndexOf(62) + 2));
        sb.append("'\n");
        return sb.toString();
    }

    public final m60.F c0(java.lang.String str, m60.F f, m60.F f2) throws C50.AbstractC0228i, java.io.IOException {
        boolean z2 = false;
        for (m60.F f3 : f2.v1()) {
            if (f3.w(f)) {
                z2 = true;
            }
        }
        if (!z2) {
            return null;
        }
        B50.C0201g c0201g = new B50.C0201g(this.a);
        try {
            c0201g.D(this.f);
            c0201g.B(f2.Q()).call();
            if (str.startsWith(e60.C0805v.B)) {
                e60.i0 i0VarM2 = this.a.M2(str);
                i0VarM2.C(f);
                i0VarM2.F(f2);
                i0VarM2.J("Fast-forward from " + f.Q() + " to " + f2.Q(), false);
                int i = h()[i0VarM2.N(this.g).ordinal()];
                if (i != 3 && i != 5 && i != 6) {
                    throw new java.io.IOException("Could not fast-forward");
                }
            }
            return f2;
        } catch (C50.C0223d | C50.m | C50.x | C50.z e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public m60.F d0(m60.F f) throws C50.AbstractC0228i, java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0Z = z();
        e60.M mA = interfaceC0783b0Z.a();
        if (mA == null) {
            throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, "HEAD"));
        }
        m60.F fB2 = this.g.b2(mA);
        return this.g.F1(f, fB2) ? f : c0(A(interfaceC0783b0Z), fB2, f);
    }

    public final void e0(java.lang.String str, m60.F f, m60.F f2) throws java.io.IOException {
        if (str.startsWith(e60.C0805v.G)) {
            e60.i0 i0VarM2 = this.a.M2(str);
            i0VarM2.F(f);
            i0VarM2.J("rebase finished: " + str + " onto " + f2.getName(), false);
            int i = h()[i0VarM2.g().ordinal()];
            if (i != 3 && i != 5 && i != 6) {
                throw new C50.p(P50.a.d().vd);
            }
            e60.i0 i0VarM22 = this.a.M2("HEAD");
            i0VarM22.J("rebase finished: returning to " + str, false);
            int i2 = h()[i0VarM22.w(str).ordinal()];
            if (i2 != 3 && i2 != 5 && i2 != 6) {
                throw new C50.p(P50.a.d().vd);
            }
        }
    }

    public final void f0(e60.M m, e60.X x2, java.lang.String str) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g(e60.C0805v.H);
        e60.i0 i0VarM2 = this.a.M2(e60.C0805v.H);
        i0VarM2.F(m);
        i0VarM2.I(x2);
        i0VarM2.J(str, false);
        i0VarM2.D(true);
        if (interfaceC0783b0G != null) {
            i0VarM2.C(interfaceC0783b0G.a());
        } else {
            i0VarM2.C(e60.M.P0());
        }
        i0VarM2.g();
    }

    public final void g0(m60.F f) throws java.io.IOException {
        B50.S.c.d(this.h.h(M), f.Q());
    }

    public final void h0(m60.F f, java.util.List<m60.F> list) throws java.io.IOException {
        this.a.T2(list.subList(1, list.size()));
        this.a.S2(f.s1());
    }

    public final void i0() throws H50.J, C50.z, java.io.IOException {
        java.io.File fileH = this.h.h(M);
        if (fileH.exists()) {
            java.lang.String name = z().a().getName();
            for (java.lang.String str : this.h.m(M).split(b60.C0535b.h)) {
                B50.S.c.e(this.h.j(), str, name);
            }
            v60.C1758t.g(fileH);
        }
    }

    public final B50.T j(B50.T t2) throws C50.AbstractC0228i, java.io.IOException {
        java.lang.String strQ;
        G50.g gVar;
        e60.i0.c cVarG;
        e60.M mD = D();
        if (mD != null) {
            try {
                strQ = mD.Q();
            } finally {
            }
        } else {
            strQ = null;
        }
        this.f.b(java.text.MessageFormat.format(P50.a.d().d, strQ), 0);
        if (strQ == null) {
            throw new C50.p(P50.a.d().f);
        }
        m60.F fD2 = this.g.D2(this.a.A2(strQ));
        if (t2.f().equals(B50.T.a.FAILED)) {
            gVar = new G50.g(this.a, this.g.D2(this.a.A2("HEAD")).z1(), this.a.g1(), fD2.z1());
        } else {
            e60.n0 n0Var = this.a;
            gVar = new G50.g(n0Var, n0Var.g1(), fD2.z1());
        }
        gVar.F(false);
        gVar.d();
        this.g.close();
        this.f.c();
        try {
            java.lang.String strM = this.h.m(x);
            this.f.b(java.text.MessageFormat.format(P50.a.d().xa, strM), 0);
            e60.i0 i0VarN2 = this.a.N2("HEAD", false);
            i0VarN2.J("rebase: aborting", false);
            if (strM.startsWith(e60.C0805v.G)) {
                cVarG = i0VarN2.w(strM);
            } else {
                i0VarN2.F(mD);
                cVarG = i0VarN2.g();
            }
            int i = h()[cVarG.ordinal()];
            if (i != 3 && i != 5 && i != 6) {
                throw new C50.p(P50.a.d().e);
            }
            boolean zL = l();
            v60.C1758t.h(this.h.g(), 1);
            this.a.O2(null);
            this.a.T2(null);
            if (zL) {
                t2 = B50.T.l;
            }
            this.f.c();
            return t2;
        } finally {
        }
    }

    public final void k() throws C50.AbstractC0228i, java.io.IOException {
        if (this.a.z().p("rebase", "autostash", false)) {
            m60.F fE = B50.B.w2(this.a).B1().l(null).m(java.text.MessageFormat.format(K, e60.n0.I2(A(z())))).call();
            if (fE != null) {
                v60.C1758t.w(this.h.g());
                this.h.f("autostash", fE.getName());
            }
        }
    }

    public final boolean l() throws java.lang.Throwable {
        java.lang.Throwable th;
        if (this.h.h("autostash").exists()) {
            java.lang.String strM = this.h.m("autostash");
            try {
                B50.B bW2 = B50.B.w2(this.a);
                try {
                    bW2.w1().o(strM).h(true).p(this.m).call();
                    bW2.close();
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    if (bW2 != null) {
                        try {
                            bW2.close();
                        } catch (java.lang.Throwable th3) {
                            th = th3;
                            if (th == null) {
                                throw th;
                            }
                            if (th != th) {
                                try {
                                    try {
                                        th.addSuppressed(th);
                                    } finally {
                                    }
                                } catch (C50.B unused) {
                                    m60.O o2 = new m60.O(this.a);
                                    try {
                                        m60.F fD2 = o2.D2(this.a.A2(strM));
                                        f0(fD2, fD2.k1(), fD2.y1());
                                        o2.close();
                                        return true;
                                    } catch (java.lang.Throwable th4) {
                                        o2.close();
                                        throw th4;
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (java.lang.Throwable th5) {
                th = th5;
                th = null;
            }
        }
        return false;
    }

    public final java.util.List<m60.F> m(m60.F f) throws C50.AbstractC0228i, java.io.IOException {
        try {
            B50.B b2 = new B50.B(this.a);
            try {
                java.lang.Iterable<m60.F> iterableCall = b2.X().h(this.d, f).call();
                b2.close();
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (m60.F f2 : iterableCall) {
                    if (this.n || f2.u1() == 1) {
                        arrayList.add(f2);
                    }
                }
                java.util.Collections.reverse(arrayList);
                if (this.n) {
                    java.io.File fileJ = this.h.j();
                    v60.C1758t.x(fileJ, false);
                    this.g.J2();
                    this.g.R2(n60.k.e);
                    this.g.v2(this.d);
                    this.g.v2(f);
                    while (true) {
                        m60.F fY2 = this.g.y2();
                        if (fY2 == null) {
                            break;
                        }
                        B50.S.c.e(fileJ, fY2.getName(), this.d.getName());
                    }
                    java.util.Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        m60.F f3 = (m60.F) it.next();
                        int i = 0;
                        while (true) {
                            if (i >= f3.u1()) {
                                it.remove();
                                break;
                            }
                            if (new java.io.File(fileJ, f3.t1(i).getName()).exists()) {
                                new java.io.File(fileJ, f3.getName()).createNewFile();
                                break;
                            }
                            i++;
                        }
                    }
                }
                return arrayList;
            } catch (java.lang.Throwable th) {
                b2.close();
                throw th;
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[Catch: d -> 0x0034, IOException -> 0x0042, TRY_LEAVE, TryCatch #1 {d -> 0x0034, blocks: (B:3:0x000e, B:46:0x00e1, B:48:0x00e9, B:50:0x00f0, B:52:0x00f6, B:54:0x0119, B:56:0x0121, B:59:0x013b, B:61:0x0149, B:62:0x014c, B:65:0x0152, B:67:0x0155, B:69:0x015b, B:70:0x0161, B:72:0x0173, B:74:0x0184, B:76:0x018a, B:77:0x019a, B:78:0x01a1, B:80:0x01a7, B:82:0x01b0, B:15:0x002d, B:20:0x0038, B:21:0x0041, B:24:0x0045, B:25:0x004d, B:28:0x005a, B:27:0x0058, B:29:0x0075, B:31:0x007c, B:37:0x00bb, B:39:0x00c3, B:42:0x00c8, B:44:0x00d7, B:33:0x0090, B:35:0x00aa), top: B:91:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[Catch: d -> 0x0034, IOException -> 0x0042, TryCatch #1 {d -> 0x0034, blocks: (B:3:0x000e, B:46:0x00e1, B:48:0x00e9, B:50:0x00f0, B:52:0x00f6, B:54:0x0119, B:56:0x0121, B:59:0x013b, B:61:0x0149, B:62:0x014c, B:65:0x0152, B:67:0x0155, B:69:0x015b, B:70:0x0161, B:72:0x0173, B:74:0x0184, B:76:0x018a, B:77:0x019a, B:78:0x01a1, B:80:0x01a7, B:82:0x01b0, B:15:0x002d, B:20:0x0038, B:21:0x0041, B:24:0x0045, B:25:0x004d, B:28:0x005a, B:27:0x0058, B:29:0x0075, B:31:0x007c, B:37:0x00bb, B:39:0x00c3, B:42:0x00c8, B:44:0x00d7, B:33:0x0090, B:35:0x00aa), top: B:91:0x000e }] */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B50.T call() throws java.lang.Throwable {
        B50.T tM;
        this.k = null;
        this.l = false;
        a();
        o();
        try {
            try {
                int i = f()[this.c.ordinal()];
                if (i == 1) {
                    k();
                    if (!this.j) {
                        m60.O o2 = this.g;
                        if (!o2.F1(o2.D2(this.a.A2("HEAD")), this.d)) {
                            B50.j0 j0VarCall = B50.B.w2(this.a).H1().h(q60.C1462d.a.ALL).call();
                            if (j0VarCall.l()) {
                                java.util.ArrayList arrayList = new java.util.ArrayList();
                                arrayList.addAll(j0VarCall.i());
                                return B50.T.i(arrayList);
                            }
                        }
                        B50.T tF = F();
                        if (this.j) {
                            return B50.T.k;
                        }
                        if (tF != null) {
                            l();
                            if (this.h.g().exists()) {
                                v60.C1758t.h(this.h.g(), 1);
                            }
                            return tF;
                        }
                    }
                } else if (i == 2 || i == 3) {
                    java.lang.String strM = this.h.m(B);
                    try {
                        this.e = this.h.m(C);
                    } catch (java.io.FileNotFoundException unused) {
                        this.e = strM;
                    }
                    this.d = this.g.D2(this.a.A2(strM));
                    this.n = this.h.j().isDirectory();
                } else {
                    if (i == 4) {
                        try {
                            return j(B50.T.g);
                        } catch (java.io.IOException e) {
                            throw new C50.p(e.getMessage(), e);
                        }
                    }
                    if (i == 5) {
                    }
                }
                if (this.f.isCancelled()) {
                    return j(B50.T.g);
                }
                if (this.c == B50.S.b.CONTINUE) {
                    this.k = w();
                    java.util.List<e60.C0781a0> listW2 = this.a.w2(this.h.i(s), true);
                    e60.C0781a0 c0781a0 = listW2.get(listW2.size() - 1);
                    if (this.k != null && c0781a0.b() != e60.C0781a0.a.PICK && (tM = M(new e60.C0781a0(c0781a0.b(), e60.C0780a.b(this.k), c0781a0.e()), false)) != null) {
                        return tM;
                    }
                    java.io.File fileH = this.h.h(G);
                    boolean zExists = fileH.exists();
                    if (zExists) {
                        v60.C1758t.g(fileH);
                    }
                    if (this.k == null && !zExists) {
                        return B50.T.j;
                    }
                }
                if (this.c == B50.S.b.SKIP) {
                    this.k = r();
                }
                java.util.List<e60.C0781a0> listW22 = this.a.w2(this.h.i(w), false);
                if (listW22.isEmpty()) {
                    return y(this.g.D2(this.a.A2("HEAD")), false);
                }
                if (H()) {
                    this.i.b(listW22);
                    this.a.V2(this.h.i(w), listW22, false);
                }
                p(listW22);
                for (e60.C0781a0 c0781a02 : listW22) {
                    L(1);
                    B50.T tM2 = M(c0781a02, true);
                    if (tM2 != null) {
                        return tM2;
                    }
                }
                return y(this.k, this.l);
            } catch (C50.C0223d e2) {
                return B50.T.a(e2.b());
            }
        } catch (java.io.IOException e3) {
            throw new C50.p(e3.getMessage(), e3);
        }
    }

    public final void p(java.util.List<e60.C0781a0> list) throws C50.l, java.io.IOException {
        if (list.isEmpty()) {
            return;
        }
        if (e60.C0781a0.a.SQUASH.equals(list.get(0).b()) || e60.C0781a0.a.FIXUP.equals(list.get(0).b())) {
            if (!this.h.h(s).exists() || this.h.m(s).trim().length() == 0) {
                throw new C50.l(java.text.MessageFormat.format(P50.a.d().Y0, list.get(0).b().name()));
            }
        }
    }

    public final boolean q(java.lang.String str, m60.F f) throws java.io.IOException, C50.C0223d {
        try {
            m60.F fD2 = this.g.D2(this.a.A2("HEAD"));
            G50.g gVar = new G50.g(this.a, fD2.z1(), this.a.g1(), f.z1());
            gVar.F(true);
            gVar.H(this.f);
            try {
                gVar.d();
                e60.i0 i0VarN2 = this.a.N2("HEAD", true);
                i0VarN2.C(fD2);
                i0VarN2.F(f);
                i0VarN2.J(U50.C0391h.c + e60.n0.I2(str) + " to " + f.getName(), false);
                int i = h()[i0VarN2.g().ordinal()];
                if (i != 3 && i != 5 && i != 6) {
                    throw new java.io.IOException(P50.a.d().Q2);
                }
                return true;
            } catch (H50.C0243d e) {
                throw new C50.C0223d(gVar.m(), e);
            }
        } finally {
            this.g.close();
            this.f.c();
        }
    }

    public final m60.F r() throws H50.J, H50.A, java.io.IOException, C50.s {
        e60.M mA2 = this.a.A2("HEAD^{tree}");
        if (mA2 == null) {
            throw new C50.s(P50.a.d().W0);
        }
        G50.d dVarG1 = this.a.g1();
        try {
            G50.g gVar = new G50.g(this.a, dVarG1, mA2);
            gVar.F(false);
            gVar.H(this.f);
            if (gVar.d()) {
                java.util.Iterator<java.lang.String> it = gVar.p().iterator();
                while (it.hasNext()) {
                    java.io.File file = new java.io.File(this.a.I0(), it.next());
                    if (this.a.P().o(file)) {
                        v60.C1758t.h(file, 3);
                    }
                }
            }
            dVarG1.O();
            java.lang.Throwable th = null;
            try {
                m60.O o2 = new m60.O(this.a);
                try {
                    return o2.D2(this.a.A2("HEAD"));
                } finally {
                    o2.close();
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null == th2) {
                    throw null;
                }
                th.addSuppressed(th2);
                throw null;
            }
        } catch (java.lang.Throwable th3) {
            dVarG1.O();
            throw th3;
        }
    }

    public final B50.T s(m60.F f) throws C50.AbstractC0228i, java.io.IOException {
        try {
            this.f.b(java.text.MessageFormat.format(P50.a.d().o, f.y1()), 0);
            return this.n ? u(f) : t(f);
        } finally {
            this.f.c();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final B50.T t(m60.F f) throws C50.AbstractC0228i, java.io.IOException {
        m60.F fD0 = d0(f);
        this.k = fD0;
        boolean z2 = fD0 != null;
        this.l = z2;
        if (!z2) {
            java.lang.String strE = E();
            try {
                B50.B b2 = new B50.B(this.a);
                try {
                    B50.C0204j c0204jF = b2.r().h(f).m(strE).o(N).p(this.m).call();
                    int i = e()[c0204jF.d().ordinal()];
                    if (i == 1) {
                        this.k = c0204jF.c();
                    } else {
                        if (i == 2) {
                            if (this.c == B50.S.b.BEGIN) {
                                B50.T tJ = j(B50.T.b(c0204jF.b()));
                                b2.close();
                                return tJ;
                            }
                            B50.T tZ = Z(f, B50.T.a.STOPPED);
                            b2.close();
                            return tZ;
                        }
                        if (i == 3) {
                            B50.T tZ2 = Z(f, B50.T.a.STOPPED);
                            b2.close();
                            return tZ2;
                        }
                    }
                    b2.close();
                } catch (java.lang.Throwable th) {
                    b2.close();
                    throw th;
                }
            } finally {
            }
        }
        return null;
    }

    public final B50.T u(m60.F f) throws C50.AbstractC0228i, java.io.IOException {
        g0(f);
        java.util.List<m60.F> listB = B(f);
        boolean zW = true;
        for (int i = 1; i < f.u1(); i++) {
            zW &= listB.get(i).w(f.t1(i));
        }
        m60.F fD0 = zW ? d0(f) : null;
        this.k = fD0;
        boolean z2 = fD0 != null;
        this.l = z2;
        if (!z2) {
            e60.M mA = z().a();
            if (!e60.AbstractC0782b.C(mA, listB.get(0))) {
                q(mA.getName(), listB.get(0));
            }
            try {
                B50.B b2 = new B50.B(this.a);
                try {
                    if (zW) {
                        boolean z3 = f.u1() > 1;
                        B50.C0203i c0203iP = b2.r().h(f).m(E()).o(N).p(this.m);
                        if (z3) {
                            c0203iP.k(1);
                            c0203iP.l(true);
                            h0(f, listB);
                        }
                        B50.C0204j c0204jF = c0203iP.call();
                        int i2 = e()[c0204jF.d().ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                if (this.c == B50.S.b.BEGIN) {
                                    B50.T tJ = j(B50.T.b(c0204jF.b()));
                                    b2.close();
                                    return tJ;
                                }
                                B50.T tZ = Z(f, B50.T.a.STOPPED);
                                b2.close();
                                return tZ;
                            }
                            if (i2 == 3) {
                                B50.T tZ2 = Z(f, B50.T.a.STOPPED);
                                b2.close();
                                return tZ2;
                            }
                        } else if (z3) {
                            B50.C0208n c0208nX = b2.x();
                            c0208nX.r(f.k1());
                            c0208nX.E("rebase: " + f.y1());
                            this.k = c0208nX.call();
                        } else {
                            this.k = c0204jF.c();
                        }
                    } else {
                        B50.L l = b2.l0().m(B50.L.a.NO_FF).p(this.f).l(false);
                        for (int i3 = 1; i3 < f.u1(); i3++) {
                            l.i(listB.get(i3));
                        }
                        B50.M mCall = l.call();
                        if (!mCall.g().isSuccessful()) {
                            if (this.c == B50.S.b.BEGIN && mCall.g() == B50.M.a.FAILED) {
                                B50.T tJ2 = j(B50.T.b(mCall.f()));
                                b2.close();
                                return tJ2;
                            }
                            B50.T tZ3 = Z(f, B50.T.a.STOPPED);
                            b2.close();
                            return tZ3;
                        }
                        B50.C0208n c0208nX2 = b2.x();
                        c0208nX2.r(f.k1());
                        c0208nX2.B(f.s1());
                        c0208nX2.E("rebase: " + f.y1());
                        this.k = c0208nX2.call();
                    }
                } finally {
                    b2.close();
                }
            } finally {
            }
        }
        return null;
    }

    public final m60.F w() throws C50.AbstractC0228i, H50.A, java.io.IOException {
        G50.d dVarF2 = this.a.f2();
        if (dVarF2.t()) {
            throw new C50.F();
        }
        java.lang.Throwable th = null;
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                c1601g.E1();
                c1601g.f2(true);
                c1601g.b(new G50.k(dVarF2));
                e60.M mA2 = this.a.A2("HEAD^{tree}");
                if (mA2 == null) {
                    throw new C50.s(P50.a.d().W0);
                }
                c1601g.a(mA2);
                c1601g.Q1(u60.l.b);
                boolean zK1 = c1601g.k1();
                c1601g.close();
                if (!zK1) {
                    return null;
                }
                try {
                    B50.B b2 = new B50.B(this.a);
                    try {
                        B50.C0208n c0208nX = b2.x();
                        c0208nX.B(this.h.m("message"));
                        c0208nX.r(I());
                        return c0208nX.call();
                    } finally {
                        b2.close();
                    }
                } finally {
                }
            } catch (java.lang.Throwable th2) {
                c1601g.close();
                throw th2;
            }
        } finally {
            if (0 == 0) {
                throw th;
            }
            if (null != th) {
                th.addSuppressed(th);
            }
        }
    }

    public final m60.F x(boolean z2, m60.F f, e60.C0781a0 c0781a0, java.io.File file, java.io.File file2) throws H50.J, C50.AbstractC0228i, java.io.IOException {
        if (!file2.exists()) {
            m60.F fD2 = this.g.D2(this.a.A2("HEAD"));
            G(I, fD2.s1());
            if (!z2) {
                G(H, fD2.s1());
            }
        }
        java.lang.String strM = this.h.m(I);
        java.lang.String strV = v(z2, f, strM, K(strM) + 1);
        this.h.f(I, strV);
        if (file.exists()) {
            this.h.f(H, strV);
        }
        return Y(!file.exists(), c0781a0);
    }

    public final B50.T y(m60.F f, boolean z2) throws java.lang.Throwable {
        e0(this.h.m(x), f, this.d);
        boolean zL = l();
        b().b(this.f);
        v60.C1758t.h(this.h.g(), 1);
        return zL ? B50.T.l : (z2 || f == null) ? B50.T.i : B50.T.f;
    }

    public final e60.InterfaceC0783b0 z() throws C50.z, java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
        if (interfaceC0783b0G == null || interfaceC0783b0G.a() == null) {
            throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, "HEAD"));
        }
        return interfaceC0783b0G;
    }
}
