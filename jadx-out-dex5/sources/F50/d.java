package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public static final e60.r.b<F50.d> d = new e60.r.b() { // from class: F50.c
        @Override // e60.r.b
        public final java.lang.Object a(e60.r rVar) {
            return F50.d.a(rVar);
        }
    };
    public final boolean a;
    public final F50.d.a b;
    public final int c;

    public enum a {
        FALSE,
        TRUE,
        COPY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static F50.d.a[] valuesCustom() {
            F50.d.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            F50.d.a[] aVarArr = new F50.d.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public d(e60.r rVar) {
        this.a = rVar.p("diff", e60.C0802s.H0, false);
        this.b = f(rVar.G("diff", null, e60.C0802s.K0));
        this.c = rVar.s("diff", e60.C0802s.E0, P30.A.s);
    }

    public static /* synthetic */ F50.d a(e60.r rVar) {
        return new F50.d(rVar);
    }

    public static F50.d.a f(java.lang.String str) {
        if (str == null) {
            return F50.d.a.FALSE;
        }
        if (v60.e0.d(e60.C0802s.I0, str) || v60.e0.d(e60.C0802s.J0, str)) {
            return F50.d.a.COPY;
        }
        java.lang.Boolean boolJ = v60.e0.j(str);
        if (boolJ != null) {
            return boolJ.booleanValue() ? F50.d.a.TRUE : F50.d.a.FALSE;
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().L3, "diff", e60.C0802s.K0, str));
    }

    public F50.d.a b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public boolean d() {
        return this.a;
    }

    public boolean e() {
        return this.b != F50.d.a.FALSE;
    }
}
