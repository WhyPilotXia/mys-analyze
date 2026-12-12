package k60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public final byte[] a;
    public final int b;
    public final k60.e.a c;
    public final java.lang.String d;

    public enum a {
        WARNING,
        ERROR;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static k60.e.a[] valuesCustom() {
            k60.e.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            k60.e.a[] aVarArr = new k60.e.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public e(byte[] bArr, int i, k60.e.a aVar, java.lang.String str) {
        this.a = bArr;
        this.b = i;
        this.c = aVar;
        this.d = str;
    }

    public byte[] a() {
        return this.a;
    }

    public java.lang.String b() {
        return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, this.a, this.b, v60.O.x(this.a, this.b));
    }

    public java.lang.String c() {
        return this.d;
    }

    public int d() {
        return this.b;
    }

    public k60.e.a e() {
        return this.c;
    }

    public java.lang.String toString() {
        return e().name().toLowerCase(java.util.Locale.ROOT) + ": at offset " + d() + ": " + c() + b60.C0535b.h + "  in " + b();
    }
}
