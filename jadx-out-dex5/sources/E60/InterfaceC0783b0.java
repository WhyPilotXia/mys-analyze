package e60;

/* renamed from: e60.b0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC0783b0 {
    public static final long a = -1;

    /* renamed from: e60.b0$a */
    public enum a {
        NEW(true, false),
        LOOSE(true, false),
        PACKED(false, true),
        LOOSE_PACKED(true, true),
        NETWORK(false, false);

        private final boolean loose;
        private final boolean packed;

        a(boolean z, boolean z2) {
            this.loose = z;
            this.packed = z2;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.InterfaceC0783b0.a[] valuesCustom() {
            e60.InterfaceC0783b0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            e60.InterfaceC0783b0.a[] aVarArr = new e60.InterfaceC0783b0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }

        public boolean isLoose() {
            return this.loose;
        }

        public boolean isPacked() {
            return this.packed;
        }
    }

    @A50.b
    e60.M a();

    @A50.a
    e60.InterfaceC0783b0.a c();

    @A50.b
    e60.M d();

    boolean e();

    @A50.a
    e60.InterfaceC0783b0 g();

    @A50.a
    java.lang.String getName();

    @A50.a
    e60.InterfaceC0783b0 getTarget();

    default long h() {
        throw new java.lang.UnsupportedOperationException();
    }

    boolean i();
}
