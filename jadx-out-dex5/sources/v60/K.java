package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K {
    public final int a;
    public final v60.K.a b;

    public enum a {
        OK,
        NOT_PRESENT,
        NOT_SUPPORTED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static v60.K.a[] valuesCustom() {
            v60.K.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            v60.K.a[] aVarArr = new v60.K.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public K(v60.K.a aVar) {
        this(-1, aVar);
    }

    public int a() {
        return this.a;
    }

    public v60.K.a b() {
        return this.b;
    }

    public boolean c() {
        return b() == v60.K.a.OK && a() != 0;
    }

    public K(int i, v60.K.a aVar) {
        this.a = i;
        this.b = aVar;
    }
}
