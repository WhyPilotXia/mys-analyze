package B30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c extends B30.d {
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final java.nio.ByteOrder p;
    public final z30.h.d q;

    public c(z30.C1926c c1926c, D30.a aVar, int i, int i2, int i3, int[] iArr, int i4, int i5, int i6, int i7, int i8, int i9, A30.u uVar, java.nio.ByteOrder byteOrder, z30.h.d dVar) {
        super(c1926c, aVar, iArr, i4, i5, i6, i7, i8, uVar);
        this.l = i;
        this.m = i2;
        this.n = i3;
        this.o = i9;
        this.q = dVar;
        this.p = byteOrder;
    }

    private z30.l n(java.awt.Rectangle rectangle) throws java.util.zip.DataFormatException, Z20.h, java.io.IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = (((this.l * this.n) + 7) / 8) * this.m;
        if (rectangle != null) {
            int i6 = rectangle.x;
            int i7 = rectangle.y;
            i = rectangle.width;
            i2 = rectangle.height;
            i3 = i6;
            i4 = i7;
        } else {
            i = this.h;
            i2 = this.i;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i;
        float[] fArr = new float[i8 * i2 * this.g];
        int i9 = this.l;
        int i10 = i3 / i9;
        int i11 = ((i3 + i8) - 1) / i9;
        int i12 = this.m;
        int i13 = ((i4 + i2) - 1) / i12;
        int i14 = ((this.h + i9) - 1) / i9;
        int i15 = i4 / i12;
        while (i15 <= i13) {
            int i16 = i10;
            while (i16 <= i11) {
                byte[] bArrC = c(this.q.a[(i15 * i14) + i16].d(), this.o, i5, this.l, this.m);
                int i17 = this.l;
                int i18 = this.m;
                float[] fArr2 = fArr;
                i(i16 * i17, i15 * i18, this.l, this.m, k(i17, i18, i17, bArrC, this.n, this.p), i3, i4, i8, i2, this.g, fArr2);
                i16++;
                fArr = fArr2;
                i8 = i8;
                i5 = i5;
                i15 = i15;
                i13 = i13;
                i11 = i11;
            }
            i15++;
            i5 = i5;
        }
        return new z30.n(i8, i2, this.g, fArr);
    }

    private z30.l o(java.awt.Rectangle rectangle) throws java.util.zip.DataFormatException, Z20.h, java.io.IOException {
        int i;
        int i2;
        int i3;
        int i4;
        B30.c cVar = this;
        int i5 = (((cVar.l * cVar.n) + 7) / 8) * cVar.m;
        if (rectangle != null) {
            int i6 = rectangle.x;
            int i7 = rectangle.y;
            i = rectangle.width;
            i2 = rectangle.height;
            i3 = i6;
            i4 = i7;
        } else {
            i = cVar.h;
            i2 = cVar.i;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i;
        int[] iArr = new int[i8 * i2];
        int i9 = cVar.l;
        int i10 = i3 / i9;
        int i11 = ((i3 + i8) - 1) / i9;
        int i12 = cVar.m;
        int i13 = ((i4 + i2) - 1) / i12;
        int i14 = ((cVar.h + i9) - 1) / i9;
        int i15 = i4 / i12;
        while (i15 <= i13) {
            int i16 = i10;
            while (i16 <= i11) {
                int i17 = i16;
                byte[] bArrC = c(cVar.q.a[(i15 * i14) + i16].d(), cVar.o, i5, cVar.l, cVar.m);
                int i18 = cVar.l;
                int i19 = cVar.m;
                int[] iArr2 = iArr;
                j(i17 * i18, i15 * i19, cVar.l, cVar.m, l(i18, i19, i18, bArrC, cVar.f, cVar.n, cVar.p), i3, i4, i8, i2, iArr2);
                i16 = i17 + 1;
                iArr = iArr2;
                i8 = i8;
                i11 = i11;
                i13 = i13;
                i15 = i15;
                cVar = this;
            }
            i15++;
            cVar = this;
        }
        return new z30.o(i8, i2, iArr);
    }

    @Override // B30.d
    public b30.j f(java.awt.Rectangle rectangle, boolean z, boolean z2) throws Z20.h, java.io.IOException {
        B30.c cVar = this;
        java.awt.Rectangle rectangle2 = rectangle == null ? new java.awt.Rectangle(0, 0, cVar.h, cVar.i) : rectangle;
        int i = (((cVar.l * cVar.n) + 7) / 8) * cVar.m;
        int i2 = rectangle2.x / cVar.l;
        int i3 = ((rectangle2.x + rectangle2.width) - 1) / cVar.l;
        int i4 = rectangle2.y / cVar.m;
        int i5 = (rectangle2.y + rectangle2.height) - 1;
        int i6 = cVar.m;
        int i7 = i5 / i6;
        int i8 = cVar.l;
        int i9 = ((i3 - i2) + 1) * i8;
        int i10 = ((i7 - i4) + 1) * i6;
        int i11 = ((cVar.h + i8) - 1) / i8;
        int i12 = i2 * i8;
        int i13 = i4 * i6;
        b30.j jVar = new b30.j(i9, i10, z, z2);
        int i14 = i4;
        while (i14 <= i7) {
            int i15 = i2;
            while (i15 <= i3) {
                b30.j jVar2 = jVar;
                int i16 = i13;
                int i17 = i15;
                int i18 = i14;
                m(jVar2, c(cVar.q.a[(i14 * i11) + i15].d(), cVar.o, i, cVar.l, cVar.m), (cVar.l * i17) - i12, (cVar.m * i18) - i16, cVar.h, cVar.i);
                i15 = i17 + 1;
                jVar = jVar2;
                i12 = i12;
                i13 = i16;
                i14 = i18;
                cVar = this;
                i = i;
            }
            i14++;
            cVar = this;
            i = i;
        }
        b30.j jVar3 = jVar;
        int i19 = i13;
        int i20 = i12;
        return (rectangle2.x == i20 && rectangle2.y == i19 && rectangle2.width == i9 && rectangle2.height == i10) ? jVar3 : jVar3.g(rectangle2.x - i20, rectangle2.y - i19, rectangle2.width, rectangle2.height);
    }

    @Override // B30.d
    public z30.l g(java.awt.Rectangle rectangle) throws Z20.h, java.io.IOException {
        int i = this.j;
        if (i == 2) {
            return o(rectangle);
        }
        if (i == 3) {
            return n(rectangle);
        }
        throw new Z20.h("Unsupported sample format, value=" + this.j);
    }

    public final void m(b30.j jVar, byte[] bArr, int i, int i2, int i3, int i4) throws Z20.h, java.io.IOException {
        int i5 = i4;
        if (this.j == 3) {
            int i6 = i2 + this.m;
            int i7 = i6 > i5 ? i5 : i6;
            int i8 = this.l;
            int i9 = i + i8;
            int i10 = i9 > i3 ? i3 : i9;
            int[] iArr = new int[4];
            int[] iArrK = k(i10 - i, i7 - i2, i8, bArr, this.n, this.p);
            for (int i11 = i2; i11 < i7; i11++) {
                int i12 = (i11 - i2) * this.l;
                for (int i13 = i; i13 < i10; i13++) {
                    iArr[0] = iArrK[((i13 - i) + i12) * this.g];
                    this.b.b(jVar, iArr, i13, i11);
                }
            }
            return;
        }
        boolean zE = e(8);
        int i14 = this.n;
        if ((i14 == 24 || i14 == 32) && zE && (this.b instanceof D30.g)) {
            int i15 = i2 + this.m;
            if (i15 <= i5) {
                i5 = i15;
            }
            int i16 = this.l;
            int i17 = i + i16;
            if (i17 > i3) {
                i17 = i3;
            }
            if (this.f == 2) {
                b(i16, i5 - i2, this.g, bArr);
            }
            int i18 = this.n;
            if (i18 == 24) {
                for (int i19 = i2; i19 < i5; i19++) {
                    int i20 = (i19 - i2) * this.l * 3;
                    int i21 = i;
                    while (i21 < i17) {
                        jVar.j(i21, i19, (bArr[i20] << 16) | (-16777216) | ((bArr[i20 + 1] & v60.C1740a.b) << 8) | (bArr[i20 + 2] & v60.C1740a.b));
                        i21++;
                        i20 += 3;
                    }
                }
                return;
            }
            if (i18 == 32) {
                for (int i22 = i2; i22 < i5; i22++) {
                    int i23 = (i22 - i2) * this.l * 4;
                    int i24 = i;
                    while (i24 < i17) {
                        jVar.j(i24, i22, ((bArr[i23] & v60.C1740a.b) << 16) | ((bArr[i23 + 1] & v60.C1740a.b) << 8) | (bArr[i23 + 2] & v60.C1740a.b) | (bArr[i23 + 3] << 24));
                        i24++;
                        i23 += 4;
                    }
                }
                return;
            }
            return;
        }
        B30.a aVar = new B30.a(new java.io.ByteArrayInputStream(bArr), this.p);
        try {
            int i25 = this.l * this.m;
            int[] iArrA = new int[this.d];
            h();
            int i26 = 0;
            int i27 = 0;
            for (int i28 = 0; i28 < i25; i28++) {
                int i29 = i26 + i;
                int i31 = i27 + i2;
                d(aVar, iArrA);
                if (i29 < i3 && i31 < i5) {
                    iArrA = a(iArrA);
                    this.b.b(jVar, iArrA, i29, i31);
                }
                i26++;
                if (i26 >= this.l) {
                    h();
                    i27++;
                    aVar.a();
                    if (i27 >= this.m) {
                        break;
                    } else {
                        i26 = 0;
                    }
                }
            }
            aVar.close();
        } finally {
        }
    }
}
