package e60;

/* renamed from: e60.C, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0775C {
    public final e60.r a;

    /* renamed from: e60.C$a */
    public enum a implements e60.r.a {
        OPENPGP("openpgp"),
        X509("x509");

        private final java.lang.String configValue;

        a(java.lang.String str) {
            this.configValue = str;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0775C.a[] valuesCustom() {
            e60.C0775C.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            e60.C0775C.a[] aVarArr = new e60.C0775C.a[length];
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

    public C0775C(e60.r rVar) {
        this.a = rVar;
    }

    public e60.C0775C.a a() {
        return (e60.C0775C.a) this.a.r(e60.C0775C.a.valuesCustom(), e60.C0802s.r, null, e60.C0802s.t, e60.C0775C.a.OPENPGP);
    }

    public java.lang.String b() {
        return this.a.G(e60.C0802s.g, null, e60.C0802s.u);
    }

    public boolean c() {
        return this.a.p("commit", e60.C0802s.w, false);
    }
}
