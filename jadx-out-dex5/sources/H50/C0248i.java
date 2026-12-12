package H50;

/* renamed from: H50.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0248i extends java.lang.Exception {
    public static final long b = 1;
    public H50.C0248i.a a;

    /* renamed from: H50.i$a */
    public enum a {
        MISMATCH_OFFSET,
        MISMATCH_CRC,
        MISSING_CRC,
        MISSING_OBJ,
        UNKNOWN_OBJ;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static H50.C0248i.a[] valuesCustom() {
            H50.C0248i.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            H50.C0248i.a[] aVarArr = new H50.C0248i.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C0248i(java.lang.String str, H50.C0248i.a aVar) {
        super(str);
        this.a = aVar;
    }

    @A50.b
    public H50.C0248i.a a() {
        return this.a;
    }
}
