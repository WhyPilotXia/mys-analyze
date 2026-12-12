package k60;

/* renamed from: k60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1088a {
    public static final byte[] f = e60.C0805v.d("literal ");
    public static final byte[] g = e60.C0805v.d("delta ");
    public final k60.d a;
    public final int b;
    public int c;
    public k60.C1088a.EnumC0141a d;
    public int e;

    /* renamed from: k60.a$a, reason: collision with other inner class name */
    public enum EnumC0141a {
        LITERAL_DEFLATED,
        DELTA_DEFLATED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static k60.C1088a.EnumC0141a[] valuesCustom() {
            k60.C1088a.EnumC0141a[] enumC0141aArrValuesCustom = values();
            int length = enumC0141aArrValuesCustom.length;
            k60.C1088a.EnumC0141a[] enumC0141aArr = new k60.C1088a.EnumC0141a[length];
            java.lang.System.arraycopy(enumC0141aArrValuesCustom, 0, enumC0141aArr, 0, length);
            return enumC0141aArr;
        }
    }

    public C1088a(k60.d dVar, int i) {
        this.a = dVar;
        this.b = i;
    }

    public byte[] a() {
        return this.a.n;
    }

    public int b() {
        return this.c;
    }

    public k60.d c() {
        return this.a;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.b;
    }

    public k60.C1088a.EnumC0141a f() {
        return this.d;
    }

    public int g(int i, int i2) {
        byte[] bArr = this.a.n;
        byte[] bArr2 = f;
        if (v60.O.v(bArr, i, bArr2) >= 0) {
            this.d = k60.C1088a.EnumC0141a.LITERAL_DEFLATED;
            this.e = v60.O.z(bArr, bArr2.length + i, null);
        } else {
            byte[] bArr3 = g;
            if (v60.O.v(bArr, i, bArr3) < 0) {
                return -1;
            }
            this.d = k60.C1088a.EnumC0141a.DELTA_DEFLATED;
            this.e = v60.O.z(bArr, bArr3.length + i, null);
        }
        int iX = v60.O.x(bArr, i);
        while (iX < i2) {
            boolean z = bArr[iX] == 10;
            iX = v60.O.x(bArr, iX);
            if (z) {
                break;
            }
        }
        return iX;
    }
}
