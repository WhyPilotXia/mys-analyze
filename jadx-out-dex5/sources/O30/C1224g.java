package o30;

/* renamed from: o30.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1224g extends o30.AbstractC1227j {
    public final java.util.List<o30.C1224g.a> e;

    /* renamed from: o30.g$a */
    public static class a {
        public final int a;
        public final int b;
        public final int[] c;

        public a(int i, int i2, int[] iArr) {
            this.a = i;
            this.b = i2;
            this.c = iArr;
        }

        public int[] a() {
            return this.c;
        }
    }

    public C1224g(int i, byte[] bArr) throws Z20.h, java.io.IOException {
        this(i, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    @Override // o30.AbstractC1227j
    public java.lang.String getDescription() {
        return "DQT (" + p() + ")";
    }

    public C1224g(int i, int i2, java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        super(i, i2);
        this.e = new java.util.ArrayList();
        while (i2 > 0) {
            byte bR = b30.C0522d.r("QuantizationTablePrecisionAndDestination", inputStream, "Not a Valid JPEG File");
            i2--;
            int i3 = (bR >> 4) & 15;
            int i4 = bR & 15;
            int[] iArr = new int[64];
            for (int i5 = 0; i5 < 64; i5++) {
                if (i3 == 0) {
                    iArr[i5] = b30.C0522d.r("QuantizationTableElement", inputStream, "Not a Valid JPEG File") & v60.C1740a.b;
                    i2--;
                } else {
                    if (i3 != 1) {
                        throw new Z20.h("Quantization table precision '" + i3 + "' is invalid");
                    }
                    iArr[i5] = b30.C0522d.m("QuantizationTableElement", inputStream, "Not a Valid JPEG File", j());
                    i2 -= 2;
                }
            }
            this.e.add(new o30.C1224g.a(i3, i4, iArr));
        }
    }
}
