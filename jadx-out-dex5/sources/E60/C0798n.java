package e60;

/* renamed from: e60.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0798n {
    public static final java.lang.String c = ".";
    public final e60.r a;
    public final java.lang.String b;

    /* renamed from: e60.n$a */
    public enum a implements e60.r.a {
        REBASE("true"),
        PRESERVE("preserve"),
        INTERACTIVE(B50.S.y),
        NONE("false");

        private final java.lang.String configValue;

        a(java.lang.String str) {
            this.configValue = str;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0798n.a[] valuesCustom() {
            e60.C0798n.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            e60.C0798n.a[] aVarArr = new e60.C0798n.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }

        @Override // e60.r.a
        public boolean matchConfigValue(java.lang.String str) {
            return this.configValue.equals(str);
        }

        @Override // e60.r.a
        public java.lang.String toConfigValue() {
            return this.configValue;
        }
    }

    public C0798n(e60.r rVar, java.lang.String str) {
        this.a = rVar;
        this.b = str;
    }

    public final java.lang.String a(java.lang.String str, java.lang.String str2) {
        try {
            for (org.eclipse.jgit.transport.V0 v0 : new org.eclipse.jgit.transport.W0(this.a, str).f()) {
                if (v0.t(str2)) {
                    return v0.g(str2).j();
                }
            }
            return null;
        } catch (java.net.URISyntaxException unused) {
            return null;
        }
    }

    public java.lang.String b() {
        return this.a.G(e60.C0802s.b, this.b, "merge");
    }

    public e60.C0798n.a c() {
        return (e60.C0798n.a) this.a.r(e60.C0798n.a.valuesCustom(), e60.C0802s.b, this.b, "rebase", e60.C0798n.a.NONE);
    }

    public java.lang.String d() {
        return this.a.G(e60.C0802s.b, this.b, "remote");
    }

    public final java.lang.String e() {
        java.lang.String strD = d();
        return strD == null ? e60.C0805v.j0 : strD;
    }

    public java.lang.String f() {
        java.lang.String strE = e();
        java.lang.String strB = b();
        if (strE == null || strB == null) {
            return null;
        }
        return a(strE, strB);
    }

    public java.lang.String g() {
        java.lang.String strE = e();
        java.lang.String strB = b();
        if (strE == null || strB == null) {
            return null;
        }
        return i() ? strB : a(strE, strB);
    }

    public boolean h() {
        return c() != e60.C0798n.a.NONE;
    }

    public boolean i() {
        return ".".equals(d());
    }
}
