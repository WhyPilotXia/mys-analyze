package h60;

/* renamed from: h60.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0992d {
    public final B50.L.a a;
    public final boolean b;
    public final boolean c;

    /* renamed from: h60.d$a */
    public static class a implements e60.r.b<h60.C0992d> {
        public final java.lang.String a;

        public a(java.lang.String str) {
            this.a = str;
        }

        @Override // e60.r.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public h60.C0992d a(e60.r rVar) {
            return new h60.C0992d(this.a, rVar, null);
        }

        public boolean equals(java.lang.Object obj) {
            if (obj instanceof h60.C0992d.a) {
                return this.a.equals(((h60.C0992d.a) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public C0992d(java.lang.String str, e60.r rVar) {
        java.lang.String[] strArrD = d(str, rVar);
        this.a = c(rVar, strArrD);
        this.b = g("--squash", strArrD);
        this.c = !g("--no-commit", strArrD);
    }

    public static h60.C0992d a(e60.n0 n0Var) {
        try {
            java.lang.String strX = n0Var.x();
            if (strX != null) {
                return (h60.C0992d) n0Var.z().l(e(strX));
            }
        } catch (java.io.IOException unused) {
        }
        return new h60.C0992d();
    }

    public static B50.L.a c(e60.r rVar, java.lang.String[] strArr) {
        for (java.lang.String str : strArr) {
            for (B50.L.a aVar : B50.L.a.valuesCustom()) {
                if (aVar.matchConfigValue(str)) {
                    return aVar;
                }
            }
        }
        return B50.L.a.valueOf((B50.L.a.EnumC0004a) rVar.q("merge", null, e60.C0802s.C0, B50.L.a.EnumC0004a.TRUE));
    }

    public static java.lang.String[] d(java.lang.String str, e60.r rVar) {
        java.lang.String strG = rVar.G(e60.C0802s.b, str, e60.C0802s.B0);
        return strG != null ? strG.split("\\s") : new java.lang.String[0];
    }

    public static final e60.r.b<h60.C0992d> e(java.lang.String str) {
        return new h60.C0992d.a(str);
    }

    public static boolean g(java.lang.String str, java.lang.String[] strArr) {
        for (java.lang.String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public B50.L.a b() {
        return this.a;
    }

    public boolean f() {
        return this.c;
    }

    public boolean h() {
        return this.b;
    }

    public /* synthetic */ C0992d(java.lang.String str, e60.r rVar, h60.C0992d c0992d) {
        this(str, rVar);
    }

    public C0992d() {
        this.a = B50.L.a.FF;
        this.b = false;
        this.c = true;
    }
}
