package H50;

/* renamed from: H50.x, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0262x extends java.io.IOException {
    public static final long b = 1;
    public H50.C0262x.a a;

    /* renamed from: H50.x$a */
    public enum a {
        MULTIPLE_MERGE_BASES_NOT_SUPPORTED,
        TOO_MANY_MERGE_BASES,
        CONFLICTS_DURING_MERGE_BASE_CALCULATION;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static H50.C0262x.a[] valuesCustom() {
            H50.C0262x.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            H50.C0262x.a[] aVarArr = new H50.C0262x.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C0262x(H50.C0262x.a aVar, java.lang.String str) {
        super(java.text.MessageFormat.format(P50.a.d().O7, aVar.toString(), str));
        this.a = aVar;
    }

    public H50.C0262x.a a() {
        return this.a;
    }

    public C0262x(H50.C0262x.a aVar, java.lang.String str, java.lang.Throwable th) {
        super(java.text.MessageFormat.format(P50.a.d().O7, aVar.toString(), str));
        this.a = aVar;
        initCause(th);
    }
}
