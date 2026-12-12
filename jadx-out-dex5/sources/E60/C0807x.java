package e60;

/* renamed from: e60.x, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0807x {
    public static final e60.r.b<e60.C0807x> f = new e60.r.b() { // from class: e60.w
        @Override // e60.r.b
        public final java.lang.Object a(e60.r rVar) {
            return e60.C0807x.a(rVar);
        }
    };
    public final int a;
    public final int b;
    public final e60.C0807x.f c;
    public final java.lang.String d;
    public final java.lang.String e;

    /* renamed from: e60.x$a */
    public enum a {
        FALSE,
        TRUE,
        INPUT;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0807x.a[] valuesCustom() {
            e60.C0807x.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            e60.C0807x.a[] aVarArr = new e60.C0807x.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    /* renamed from: e60.x$b */
    public enum b {
        MINIMAL,
        DEFAULT;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0807x.b[] valuesCustom() {
            e60.C0807x.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            e60.C0807x.b[] bVarArr = new e60.C0807x.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    /* renamed from: e60.x$c */
    public enum c {
        CRLF,
        LF,
        NATIVE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0807x.c[] valuesCustom() {
            e60.C0807x.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            e60.C0807x.c[] cVarArr = new e60.C0807x.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    /* renamed from: e60.x$d */
    public enum d {
        TEXT_CRLF,
        TEXT_LF,
        AUTO_CRLF,
        AUTO_LF,
        DIRECT;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0807x.d[] valuesCustom() {
            e60.C0807x.d[] dVarArrValuesCustom = values();
            int length = dVarArrValuesCustom.length;
            e60.C0807x.d[] dVarArr = new e60.C0807x.d[length];
            java.lang.System.arraycopy(dVarArrValuesCustom, 0, dVarArr, 0, length);
            return dVarArr;
        }
    }

    /* renamed from: e60.x$e */
    public enum e {
        FALSE,
        TRUE,
        DOTGITONLY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0807x.e[] valuesCustom() {
            e60.C0807x.e[] eVarArrValuesCustom = values();
            int length = eVarArrValuesCustom.length;
            e60.C0807x.e[] eVarArr = new e60.C0807x.e[length];
            java.lang.System.arraycopy(eVarArrValuesCustom, 0, eVarArr, 0, length);
            return eVarArr;
        }
    }

    /* renamed from: e60.x$f */
    public enum f {
        FALSE,
        TRUE,
        ALWAYS;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0807x.f[] valuesCustom() {
            e60.C0807x.f[] fVarArrValuesCustom = values();
            int length = fVarArrValuesCustom.length;
            e60.C0807x.f[] fVarArr = new e60.C0807x.f[length];
            java.lang.System.arraycopy(fVarArrValuesCustom, 0, fVarArr, 0, length);
            return fVarArr;
        }
    }

    /* renamed from: e60.x$g */
    public enum g {
        FALSE,
        TRUE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0807x.g[] valuesCustom() {
            e60.C0807x.g[] gVarArrValuesCustom = values();
            int length = gVarArrValuesCustom.length;
            e60.C0807x.g[] gVarArr = new e60.C0807x.g[length];
            java.lang.System.arraycopy(gVarArrValuesCustom, 0, gVarArr, 0, length);
            return gVarArr;
        }
    }

    public C0807x(e60.r rVar) {
        this.a = rVar.s(e60.C0802s.a, e60.C0802s.q0, -1);
        this.b = rVar.s(e60.C0802s.m, e60.C0802s.r0, 2);
        this.c = (e60.C0807x.f) rVar.q(e60.C0802s.a, null, e60.C0802s.J, e60.C0807x.f.TRUE);
        this.d = rVar.G(e60.C0802s.a, null, e60.C0802s.G);
        this.e = rVar.G(e60.C0802s.a, null, e60.C0802s.H);
    }

    public static /* synthetic */ e60.C0807x a(e60.r rVar) {
        return new e60.C0807x(rVar);
    }

    public java.lang.String b() {
        return this.e;
    }

    public int c() {
        return this.a;
    }

    public java.lang.String d() {
        return this.d;
    }

    public int e() {
        return this.b;
    }

    @java.lang.Deprecated
    public boolean f() {
        return !e60.C0807x.f.FALSE.equals(this.c);
    }
}
