package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.q1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1363q1 {
    public static final java.lang.String p = "fsck";
    public static final e60.r.b<org.eclipse.jgit.transport.C1363q1> q = new e60.r.b() { // from class: org.eclipse.jgit.transport.p1
        @Override // e60.r.b
        public final java.lang.Object a(e60.r rVar) {
            return new org.eclipse.jgit.transport.C1363q1(rVar);
        }
    };
    public static volatile /* synthetic */ int[] r;
    public final boolean a;
    public final boolean b;
    public final java.lang.String c;
    public final java.util.EnumSet<e60.K.a> d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;

    @A50.b
    public final org.eclipse.jgit.transport.C1363q1.d n;
    public final java.lang.String[] o;

    /* renamed from: org.eclipse.jgit.transport.q1$a */
    public class a implements org.eclipse.jgit.transport.T0 {
        public a() {
        }

        @Override // org.eclipse.jgit.transport.T0
        public java.util.Map<java.lang.String, e60.InterfaceC0783b0> a(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
            java.util.HashMap map2 = new java.util.HashMap();
            for (java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0> entry : map.entrySet()) {
                java.lang.String[] strArr = org.eclipse.jgit.transport.C1363q1.this.o;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        map2.put(entry.getKey(), entry.getValue());
                        break;
                    }
                    java.lang.String str = strArr[i];
                    if (entry.getKey().equals(str) || d(str, entry.getKey())) {
                        break;
                    }
                    i++;
                }
            }
            return map2;
        }

        public final boolean d(java.lang.String str, java.lang.String str2) {
            return str.charAt(str.length() - 1) == '/' && str2.startsWith(str);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.q1$b */
    public static class b {
        public static final java.util.Map<java.lang.String, e60.K.a> a = new java.util.HashMap();

        static {
            for (e60.K.a aVar : e60.K.a.valuesCustom()) {
                a.put(a(aVar.name()), aVar);
            }
        }

        public static java.lang.String a(java.lang.String str) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '_') {
                    sb.append(cCharAt);
                }
            }
            return v60.e0.l(sb.toString());
        }

        @A50.b
        public static e60.K.a b(java.lang.String str) {
            return a.get(v60.e0.l(str));
        }
    }

    /* renamed from: org.eclipse.jgit.transport.q1$c */
    public enum c {
        ERROR,
        WARN,
        IGNORE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.C1363q1.c[] valuesCustom() {
            org.eclipse.jgit.transport.C1363q1.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            org.eclipse.jgit.transport.C1363q1.c[] cVarArr = new org.eclipse.jgit.transport.C1363q1.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.q1$d */
    public enum d {
        V0("0"),
        V2("2");

        final java.lang.String name;

        d(java.lang.String str) {
            this.name = str;
        }

        @A50.b
        public static org.eclipse.jgit.transport.C1363q1.d parse(@A50.b java.lang.String str) {
            if (str == null) {
                return null;
            }
            for (org.eclipse.jgit.transport.C1363q1.d dVar : valuesCustom()) {
                if (dVar.name.equals(str)) {
                    return dVar;
                }
            }
            return null;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.C1363q1.d[] valuesCustom() {
            org.eclipse.jgit.transport.C1363q1.d[] dVarArrValuesCustom = values();
            int length = dVarArrValuesCustom.length;
            org.eclipse.jgit.transport.C1363q1.d[] dVarArr = new org.eclipse.jgit.transport.C1363q1.d[length];
            java.lang.System.arraycopy(dVarArrValuesCustom, 0, dVarArr, 0, length);
            return dVarArr;
        }

        public java.lang.String version() {
            return this.name;
        }
    }

    public C1363q1(e60.n0 n0Var) {
        this(n0Var.z());
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = r;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.C1363q1.c.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.C1363q1.c.ERROR.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1363q1.c.IGNORE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1363q1.c.WARN.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        r = iArr2;
        return iArr2;
    }

    public org.eclipse.jgit.transport.T0 b() {
        return this.o.length == 0 ? org.eclipse.jgit.transport.T0.a : new org.eclipse.jgit.transport.C1363q1.a();
    }

    public boolean c() {
        return this.o.length == 0;
    }

    public boolean d() {
        return this.m && this.l;
    }

    public boolean e() {
        return this.k;
    }

    public boolean f() {
        return this.j;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.l;
    }

    public boolean i() {
        return this.i;
    }

    @A50.b
    public e60.K j() {
        return k(this.a);
    }

    public final e60.K k(boolean z) {
        if (z) {
            return new e60.K().O(this.d).L(this.e).Q(this.f).P(this.g).R(m());
        }
        return null;
    }

    @A50.b
    public e60.K l() {
        return k(this.b);
    }

    public final e60.Q m() {
        java.lang.String str = this.c;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new U50.Z(new java.io.File(this.c));
    }

    public C1363q1(e60.r rVar) {
        e60.K.a aVarB;
        boolean zP = rVar.p("transfer", "fsckobjects", false);
        this.a = rVar.p("fetch", "fsckobjects", zP);
        this.b = rVar.p(e60.C0802s.f, "fsckobjects", zP);
        this.c = rVar.G(p, null, "skipList");
        this.e = rVar.p(p, "allowInvalidPersonIdent", false);
        this.f = rVar.p(p, "safeForWindows", v60.g0.i().w());
        this.g = rVar.p(p, "safeForMacOS", v60.g0.i().v());
        this.d = java.util.EnumSet.noneOf(e60.K.a.class);
        java.util.EnumSet enumSetNoneOf = java.util.EnumSet.noneOf(e60.K.a.class);
        for (java.lang.String str : rVar.w(p)) {
            if (!v60.e0.d(str, "skipList") && !v60.e0.d(str, "allowLeadingZeroFileMode") && !v60.e0.d(str, "allowInvalidPersonIdent") && !v60.e0.d(str, "safeForWindows") && !v60.e0.d(str, "safeForMacOS") && (aVarB = org.eclipse.jgit.transport.C1363q1.b.b(str)) != null) {
                int i = a()[((org.eclipse.jgit.transport.C1363q1.c) rVar.q(p, null, str, org.eclipse.jgit.transport.C1363q1.c.ERROR)).ordinal()];
                if (i == 1) {
                    this.d.remove(aVarB);
                } else if (i == 2 || i == 3) {
                    this.d.add(aVarB);
                }
                enumSetNoneOf.add(aVarB);
            }
        }
        e60.K.a aVar = e60.K.a.ZERO_PADDED_FILEMODE;
        if (!enumSetNoneOf.contains(aVar) && rVar.p(p, "allowLeadingZeroFileMode", false)) {
            this.d.add(aVar);
        }
        this.h = rVar.p(org.eclipse.jgit.transport.W0.q, "allowrefinwant", false);
        this.i = rVar.p(org.eclipse.jgit.transport.W0.q, "allowtipsha1inwant", false);
        this.j = rVar.p(org.eclipse.jgit.transport.W0.q, "allowreachablesha1inwant", false);
        this.k = rVar.p(org.eclipse.jgit.transport.W0.q, "allowfilter", false);
        this.n = org.eclipse.jgit.transport.C1363q1.d.parse(rVar.G(e60.C0802s.s, null, "version"));
        this.o = rVar.H(org.eclipse.jgit.transport.W0.q, null, "hiderefs");
        this.l = rVar.p(org.eclipse.jgit.transport.W0.q, "allowsidebandall", false);
        this.m = rVar.p(org.eclipse.jgit.transport.W0.q, "advertisesidebandall", false);
    }
}
