package h60;

/* renamed from: h60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0991c {
    public final int a;
    public final int b;
    public final int c;
    public final h60.C0991c.a d;

    /* renamed from: h60.c$a */
    public enum a {
        NO_CONFLICT,
        FIRST_CONFLICTING_RANGE,
        NEXT_CONFLICTING_RANGE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static h60.C0991c.a[] valuesCustom() {
            h60.C0991c.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            h60.C0991c.a[] aVarArr = new h60.C0991c.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C0991c(int i, int i2, int i3, h60.C0991c.a aVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = aVar;
    }

    public int a() {
        return this.b;
    }

    public h60.C0991c.a b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }
}
