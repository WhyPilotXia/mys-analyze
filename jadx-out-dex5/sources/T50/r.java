package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends W50.y {
    public static volatile /* synthetic */ int[] j;
    public final T50.G e;
    public int f;
    public long g;
    public long h;
    public e60.M i;

    public r(T50.G g) {
        this.e = g;
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = j;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[T50.AbstractC0348p.d.valuesCustom().length];
        try {
            iArr2[T50.AbstractC0348p.d.COMPACT.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.GC.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.GC_REST.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.GC_TXN.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.INSERT.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.RECEIVE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.UNREACHABLE_GARBAGE.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        j = iArr2;
        return iArr2;
    }

    @Override // W50.y
    public e60.M a() {
        return this.i;
    }

    @Override // W50.y
    public int b() {
        return this.f;
    }

    @Override // W50.y
    public int c() {
        return (int) java.lang.Math.min(this.h, 2147483647L);
    }

    @Override // W50.y
    public boolean d() {
        int i = e()[this.e.C().q().ordinal()];
        return i == 4 || i == 5 || i == 6;
    }
}
