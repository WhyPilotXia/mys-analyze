package B30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b extends B30.d {
    public final int l;
    public final int m;
    public final int n;
    public final A30.u o;
    public final java.nio.ByteOrder p;
    public int q;
    public int r;
    public final z30.h.c s;

    public b(z30.C1926c c1926c, D30.a aVar, int i, int[] iArr, int i2, int i3, int i4, int i5, int i6, int i7, A30.u uVar, java.nio.ByteOrder byteOrder, int i8, z30.h.c cVar) {
        super(c1926c, aVar, iArr, i2, i3, i4, i5, i6, uVar);
        this.l = i;
        this.m = i7;
        this.n = i8;
        this.o = uVar;
        this.s = cVar;
        this.p = byteOrder;
    }

    @Override // B30.d
    public b30.j f(java.awt.Rectangle rectangle, boolean z, boolean z2) throws java.util.zip.DataFormatException, Z20.h, java.io.IOException {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        java.awt.Rectangle rectangle2 = rectangle == null ? new java.awt.Rectangle(0, 0, this.h, this.i) : rectangle;
        int i5 = rectangle2.y / this.n;
        int i6 = (rectangle2.y + rectangle2.height) - 1;
        int i7 = this.n;
        int i8 = i6 / i7;
        int i9 = ((i8 - i5) + 1) * i7;
        int i10 = i5 * i7;
        int i11 = (rectangle2.y - i10) + rectangle2.height;
        b30.j jVar = new b30.j(this.h, i9, z, z2);
        long j = 4294967295L;
        if (this.o != A30.u.PLANAR) {
            int i12 = i5;
            while (i12 <= i8) {
                long j2 = this.n & j;
                long jMin = java.lang.Math.min(this.i - (i12 * j2), j2);
                int i13 = this.l;
                m(jVar, c(this.s.f(i12).d(), this.m, (int) ((((i13 * r3) + 7) / 8) * jMin), this.h, (int) jMin), (int) (this.h * jMin), i11);
                i12++;
                i9 = i9;
                i10 = i10;
                j = 4294967295L;
            }
            i = i9;
            i2 = i10;
        } else {
            i = i9;
            i2 = i10;
            int i14 = 3;
            int iG = this.s.g() / 3;
            int i15 = i5;
            while (i15 <= i8) {
                long j3 = this.n & 4294967295L;
                long jMin2 = java.lang.Math.min(this.i - (i15 * j3), j3);
                int i16 = this.l;
                long j4 = (((i16 * r1) + 7) / 8) * jMin2;
                long j5 = this.h * jMin2;
                int i17 = (int) j4;
                byte[] bArr = new byte[i17];
                while (i4 < i14) {
                    int i18 = i8;
                    int i19 = iG;
                    int i20 = i15;
                    b30.j jVar2 = jVar;
                    long j6 = j5;
                    byte[] bArr2 = bArr;
                    int i21 = i17;
                    long j7 = jMin2;
                    byte[] bArrC = c(this.s.f((i4 * iG) + i15).d(), this.m, i17, this.h, (int) jMin2);
                    int i22 = i4;
                    for (byte b : bArrC) {
                        bArr2[i22] = b;
                        i22 += 3;
                    }
                    i4++;
                    bArr = bArr2;
                    j5 = j6;
                    i17 = i21;
                    i8 = i18;
                    iG = i19;
                    jVar = jVar2;
                    i15 = i20;
                    i14 = 3;
                    jMin2 = j7;
                }
                b30.j jVar3 = jVar;
                m(jVar3, bArr, (int) j5, this.i);
                i15++;
                jVar = jVar3;
                i14 = i14;
                i4 = 0;
            }
        }
        b30.j jVar4 = jVar;
        if (rectangle2.x == 0) {
            i3 = i2;
            if (rectangle2.y == i3 && rectangle2.width == this.h && rectangle2.height == i) {
                return jVar4;
            }
        } else {
            i3 = i2;
        }
        return jVar4.g(rectangle2.x, rectangle2.y - i3, rectangle2.width, rectangle2.height);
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

    public final void m(b30.j jVar, byte[] bArr, int i, int i2) throws Z20.h, java.io.IOException {
        int i3 = this.r;
        if (i3 >= i2) {
            return;
        }
        if (this.j == 3) {
            int i4 = this.h;
            int i5 = i / i4;
            if (i3 + i5 > i2) {
                i5 = i2 - i3;
            }
            int i6 = i3 + i5;
            this.q = 0;
            this.r = i5 + i3;
            int[] iArrK = k(i4, i6 - i3, i4, bArr, this.l, this.p);
            int i7 = 0;
            while (i3 < i6) {
                for (int i8 = 0; i8 < this.h; i8++) {
                    int[] iArr = {iArrK[i7]};
                    i7 += this.g;
                    this.b.b(jVar, iArr, i8, i3);
                }
                i3++;
            }
            return;
        }
        boolean zE = e(8);
        int i9 = this.f;
        if (i9 != 2 && this.l == 8 && zE) {
            int i10 = i / this.h;
            int i11 = this.r;
            if (i11 + i10 > i2) {
                i10 = i2 - i11;
            }
            int i12 = i11 + i10;
            this.q = 0;
            this.r = i10 + i11;
            int i13 = 0;
            while (i11 < i12) {
                int i14 = 0;
                while (i14 < this.h) {
                    this.b.b(jVar, new int[]{bArr[i13] & 255}, i14, i11);
                    i14++;
                    i13++;
                }
                i11++;
            }
            return;
        }
        int i15 = this.l;
        if ((i15 != 24 && i15 != 32) || !zE || !(this.b instanceof D30.g)) {
            B30.a aVar = new B30.a(new java.io.ByteArrayInputStream(bArr), this.p);
            try {
                int[] iArrA = new int[this.d];
                h();
                for (int i16 = 0; i16 < i; i16++) {
                    d(aVar, iArrA);
                    if (this.q < this.h) {
                        iArrA = a(iArrA);
                        this.b.b(jVar, iArrA, this.q, this.r);
                    }
                    int i17 = this.q + 1;
                    this.q = i17;
                    if (i17 >= this.h) {
                        this.q = 0;
                        h();
                        this.r++;
                        aVar.a();
                        if (this.r >= i2) {
                            break;
                        }
                    }
                }
                aVar.close();
                return;
            } catch (java.lang.Throwable th) {
                try {
                    aVar.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        int i18 = this.h;
        int i19 = i / i18;
        int i20 = this.r;
        if (i20 + i19 > i2) {
            i19 = i2 - i20;
        }
        int i21 = i20 + i19;
        this.q = 0;
        this.r = i20 + i19;
        if (i9 == 2) {
            b(i18, i19, this.g, bArr);
        }
        if (this.l == 24) {
            int i22 = 0;
            while (i20 < i21) {
                int i23 = 0;
                while (i23 < this.h) {
                    jVar.j(i23, i20, (bArr[i22] << 16) | (-16777216) | ((bArr[i22 + 1] & v60.C1740a.b) << 8) | (bArr[i22 + 2] & v60.C1740a.b));
                    i23++;
                    i22 += 3;
                }
                i20++;
            }
            return;
        }
        int i24 = 0;
        while (i20 < i21) {
            int i25 = 0;
            while (i25 < this.h) {
                jVar.j(i25, i20, ((bArr[i24] & v60.C1740a.b) << 16) | ((bArr[i24 + 1] & v60.C1740a.b) << 8) | (bArr[i24 + 2] & v60.C1740a.b) | (bArr[i24 + 3] << 24));
                i25++;
                i24 += 4;
            }
            i20++;
        }
    }

    public final z30.l n(java.awt.Rectangle rectangle) throws java.util.zip.DataFormatException, Z20.h, java.io.IOException {
        int i;
        int i2;
        int i3;
        int i4;
        if (rectangle != null) {
            int i5 = rectangle.x;
            int i6 = rectangle.y;
            i = rectangle.width;
            i2 = rectangle.height;
            i3 = i5;
            i4 = i6;
        } else {
            i = this.h;
            i2 = this.i;
            i3 = 0;
            i4 = 0;
        }
        int i7 = i;
        float[] fArr = new float[i7 * i2 * this.g];
        int i8 = this.n;
        int i9 = i4 / i8;
        for (int i10 = ((i4 + i2) - 1) / i8; i9 <= i10; i10 = i10) {
            int i11 = this.n;
            int i12 = i9 * i11;
            int iMin = java.lang.Math.min(this.i - i12, i11);
            byte[] bArrC = c(this.s.f(i9).d(), this.m, iMin * (((this.l * this.h) + 7) / 8), this.h, iMin);
            int i13 = this.h;
            float[] fArr2 = fArr;
            i(0, i12, this.h, iMin, k(i13, iMin, i13, bArrC, this.l, this.p), i3, i4, i7, i2, this.g, fArr2);
            i9++;
            fArr = fArr2;
            i7 = i7;
            i3 = i3;
        }
        return new z30.n(i7, i2, this.g, fArr);
    }

    public final z30.l o(java.awt.Rectangle rectangle) throws java.util.zip.DataFormatException, Z20.h, java.io.IOException {
        int i;
        int i2;
        int i3;
        int i4;
        if (rectangle != null) {
            int i5 = rectangle.x;
            int i6 = rectangle.y;
            i = rectangle.width;
            i2 = rectangle.height;
            i3 = i5;
            i4 = i6;
        } else {
            i = this.h;
            i2 = this.i;
            i3 = 0;
            i4 = 0;
        }
        int i7 = i;
        int[] iArr = new int[i7 * i2];
        int i8 = this.n;
        int i9 = i4 / i8;
        for (int i10 = ((i4 + i2) - 1) / i8; i9 <= i10; i10 = i10) {
            int i11 = this.n;
            int i12 = i9 * i11;
            int iMin = java.lang.Math.min(this.i - i12, i11);
            byte[] bArrC = c(this.s.f(i9).d(), this.m, iMin * (((this.l * this.h) + 7) / 8), this.h, iMin);
            int i13 = this.h;
            j(0, i12, this.h, iMin, l(i13, iMin, i13, bArrC, this.f, this.l, this.p), i3, i4, i7, i2, iArr);
            i9++;
        }
        return new z30.o(i7, i2, iArr);
    }
}
