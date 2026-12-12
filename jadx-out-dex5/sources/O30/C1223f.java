package o30;

/* renamed from: o30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1223f extends o30.AbstractC1227j {
    public final java.util.List<o30.C1223f.a> e;

    /* renamed from: o30.f$a */
    public static class a {
        public final int a;
        public final int b;
        public final int[] c;
        public final int[] e;
        public final int[] d = new int[4096];
        public final int[] f = new int[17];
        public final int[] g = new int[17];
        public final int[] h = new int[17];

        public a(int i, int i2, int[] iArr, int[] iArr2) {
            this.a = i;
            this.b = i2;
            this.c = iArr2;
            int i3 = 0;
            int i4 = 0;
            int i5 = 1;
            int i6 = 1;
            while (true) {
                if (i5 > iArr[i6]) {
                    i6++;
                    if (i6 > 16) {
                        break;
                    } else {
                        i5 = 1;
                    }
                } else {
                    this.d[i4] = i6;
                    i4++;
                    i5++;
                }
            }
            int[] iArr3 = this.d;
            iArr3[i4] = 0;
            int i7 = iArr3[0];
            this.e = new int[i4];
            int i8 = 0;
            int i9 = 0;
            while (i8 < i4) {
                this.e[i8] = i9;
                i9++;
                i8++;
                int i10 = this.d[i8];
                if (i10 != i7) {
                    if (i10 == 0) {
                        break;
                    }
                    do {
                        i9 <<= 1;
                        i7++;
                    } while (this.d[i8] != i7);
                }
            }
            int i11 = 0;
            while (true) {
                i3++;
                if (i3 > 16) {
                    return;
                }
                if (iArr[i3] == 0) {
                    this.g[i3] = -1;
                } else {
                    this.h[i3] = i11;
                    int[] iArr4 = this.f;
                    int[] iArr5 = this.e;
                    iArr4[i3] = iArr5[i11];
                    int i12 = i11 + (iArr[i3] - 1);
                    this.g[i3] = iArr5[i12];
                    i11 = i12 + 1;
                }
            }
        }

        public int a(int i) {
            return this.c[i];
        }

        public int b(int i) {
            return this.g[i];
        }

        public int c(int i) {
            return this.f[i];
        }

        public int d(int i) {
            return this.h[i];
        }
    }

    public C1223f(int i, byte[] bArr) throws java.io.IOException {
        this(i, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    @Override // o30.AbstractC1227j
    public java.lang.String getDescription() {
        return "DHT (" + p() + ")";
    }

    public C1223f(int i, int i2, java.io.InputStream inputStream) throws java.io.IOException {
        super(i, i2);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (i2 > 0) {
            byte bR = b30.C0522d.r("TableClassAndDestinationId", inputStream, "Not a Valid JPEG File");
            i2--;
            int i3 = ((bR & v60.C1740a.b) >> 4) & 15;
            int i4 = bR & 15;
            int[] iArr = new int[17];
            int i5 = 0;
            for (int i6 = 1; i6 < 17; i6++) {
                int iR = b30.C0522d.r("Li", inputStream, "Not a Valid JPEG File") & v60.C1740a.b;
                iArr[i6] = iR;
                i2--;
                i5 += iR;
            }
            int[] iArr2 = new int[i5];
            for (int i7 = 0; i7 < i5; i7++) {
                iArr2[i7] = b30.C0522d.r("Vij", inputStream, "Not a Valid JPEG File") & v60.C1740a.b;
                i2--;
            }
            arrayList.add(new o30.C1223f.a(i3, i4, iArr, iArr2));
        }
        this.e = java.util.Collections.unmodifiableList(arrayList);
    }
}
