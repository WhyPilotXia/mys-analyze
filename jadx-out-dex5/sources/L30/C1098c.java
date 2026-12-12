package l30;

/* renamed from: l30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1098c extends b30.C0521c implements k30.C1078f.b {
    public o30.C1228k f;
    public o30.C1229l g;
    public java.awt.image.BufferedImage i;
    public Z20.h j;
    public java.io.IOException k;
    public final o30.C1224g.a[] c = new o30.C1224g.a[4];
    public final o30.C1223f.a[] d = new o30.C1223f.a[4];
    public final o30.C1223f.a[] e = new o30.C1223f.a[4];
    public final float[][] h = new float[4][];
    public final int[] l = new int[64];
    public final int[] m = new int[64];
    public final float[] n = new float[64];

    public static int s(float f) {
        return (int) (f + 0.5f);
    }

    public static java.util.List<java.lang.Integer> u(int[] iArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(0);
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < iArr.length; i++) {
            if (z) {
                int i2 = iArr[i];
                if (i2 < 208 || i2 > 215) {
                    z = false;
                } else {
                    z2 = true;
                }
            }
            boolean z3 = iArr[i] != 255 ? z : true;
            if (z3 && z2) {
                arrayList.add(java.lang.Integer.valueOf(i + 1));
                z = false;
                z2 = false;
            } else {
                z = z3;
            }
        }
        return arrayList;
    }

    public static l30.C1099d[] y(int[] iArr) {
        java.util.List<java.lang.Integer> listU = u(iArr);
        int size = listU.size();
        l30.C1099d[] c1099dArr = new l30.C1099d[size];
        int i = 0;
        while (i < size) {
            c1099dArr[i] = new l30.C1099d(java.util.Arrays.copyOfRange(iArr, listU.get(i).intValue(), i < size + (-1) ? listU.get(i + 1).intValue() - 2 : iArr.length));
            i++;
        }
        return c1099dArr;
    }

    @Override // k30.C1078f.b
    public boolean a() {
        return true;
    }

    @Override // k30.C1078f.b
    public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
        o30.C1223f.a[] aVarArr;
        if (java.util.Arrays.binarySearch(new int[]{k30.C1073a.p, k30.C1073a.q, k30.C1073a.r, k30.C1073a.s, k30.C1073a.u, k30.C1073a.v, k30.C1073a.w, k30.C1073a.y, k30.C1073a.z, k30.C1073a.A, k30.C1073a.C, k30.C1073a.D, k30.C1073a.E}, i) >= 0) {
            if (i != 65472) {
                throw new Z20.h("Only sequential, baseline JPEGs are supported at the moment");
            }
            this.f = new o30.C1228k(i, bArr3);
        } else {
            if (i == 65499) {
                for (o30.C1224g.a aVar : new o30.C1224g(i, bArr3).e) {
                    int i3 = aVar.b;
                    if (i3 >= 0) {
                        o30.C1224g.a[] aVarArr2 = this.c;
                        if (i3 < aVarArr2.length) {
                            aVarArr2[i3] = aVar;
                            l30.C1101f.b(aVar.a(), new int[64]);
                            float[] fArr = new float[64];
                            for (int i4 = 0; i4 < 64; i4++) {
                                fArr[i4] = r8[i4];
                            }
                            l30.C1097b.e(fArr);
                            this.h[aVar.b] = fArr;
                        }
                    }
                    throw new Z20.h("Invalid quantization table identifier " + aVar.b);
                }
            }
            if (i == 65476) {
                for (o30.C1223f.a aVar2 : new o30.C1223f(i, bArr3).e) {
                    int i5 = aVar2.a;
                    if (i5 == 0) {
                        aVarArr = this.d;
                    } else {
                        if (i5 != 1) {
                            throw new Z20.h("Invalid huffman table class " + aVar2.a);
                        }
                        aVarArr = this.e;
                    }
                    int i6 = aVar2.b;
                    if (i6 < 0 || i6 >= aVarArr.length) {
                        throw new Z20.h("Invalid huffman table identifier " + aVar2.b);
                    }
                    aVarArr[i6] = aVar2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x022c, code lost:
    
        r15 = r15 + r3;
        r0 = r30;
        r2 = r20;
        r16 = r21;
        r12 = r22;
        r13 = r13;
        r7 = r25;
        r11 = r26;
     */
    @Override // k30.C1078f.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(int i, byte[] bArr, byte[] bArr2) throws Z20.h {
        o30.C1228k c1228k;
        java.awt.image.DirectColorModel directColorModel;
        java.awt.image.WritableRaster writableRasterCreatePackedRaster;
        l30.C1099d c1099d;
        java.awt.image.WritableRaster writableRaster;
        java.awt.image.DirectColorModel directColorModel2;
        int[] iArr;
        java.awt.image.WritableRaster writableRaster2;
        java.awt.image.DirectColorModel directColorModel3;
        int i2;
        java.awt.image.WritableRaster writableRaster3;
        java.awt.image.DirectColorModel directColorModel4;
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr2);
        try {
            int iM = b30.C0522d.m("segmentLength", byteArrayInputStream, "Not a Valid JPEG File", j());
            this.g = new o30.C1229l(i, b30.C0522d.u("SosSegment", byteArrayInputStream, iM - 2, "Not a Valid JPEG File"));
            int length = bArr2.length - iM;
            int[] iArr2 = new int[length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr2[i3] = byteArrayInputStream.read();
            }
            int i4 = 0;
            int iMax = 0;
            int iMax2 = 0;
            while (true) {
                c1228k = this.f;
                if (i4 >= c1228k.g) {
                    break;
                }
                iMax = java.lang.Math.max(iMax, c1228k.q(i4).b);
                iMax2 = java.lang.Math.max(iMax2, this.f.q(i4).c);
                i4++;
            }
            int i5 = iMax * 8;
            int i6 = iMax2 * 8;
            int i7 = ((c1228k.e + i5) - 1) / i5;
            int i8 = ((c1228k.f + i6) - 1) / i6;
            l30.C1096a[] c1096aArrO = o();
            int length2 = c1096aArrO.length;
            l30.C1096a[] c1096aArr = new l30.C1096a[length2];
            for (int i9 = 0; i9 < length2; i9++) {
                c1096aArr[i9] = new l30.C1096a(i5, i6);
            }
            int i10 = this.f.g;
            int[] iArr3 = new int[i10];
            if (i10 == 1) {
                directColorModel = new java.awt.image.DirectColorModel(24, org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255);
                o30.C1228k c1228k2 = this.f;
                writableRasterCreatePackedRaster = java.awt.image.Raster.createPackedRaster(3, c1228k2.e, c1228k2.f, new int[]{org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255}, (java.awt.Point) null);
            } else if (i10 == 3) {
                directColorModel = new java.awt.image.DirectColorModel(24, org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255);
                o30.C1228k c1228k3 = this.f;
                writableRasterCreatePackedRaster = java.awt.image.Raster.createPackedRaster(3, c1228k3.e, c1228k3.f, new int[]{org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255}, (java.awt.Point) null);
            } else {
                if (i10 != 4) {
                    throw new Z20.h(this.f.g + " components are invalid or unsupported");
                }
                directColorModel = new java.awt.image.DirectColorModel(24, org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255);
                int[] iArr4 = {org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255};
                o30.C1228k c1228k4 = this.f;
                writableRasterCreatePackedRaster = java.awt.image.Raster.createPackedRaster(3, c1228k4.e, c1228k4.f, iArr4, (java.awt.Point) null);
            }
            java.awt.image.DataBuffer dataBuffer = writableRasterCreatePackedRaster.getDataBuffer();
            l30.C1099d[] c1099dArrY = y(iArr2);
            l30.C1099d c1099d2 = c1099dArrY[0];
            int i11 = 0;
            int i12 = 0;
            while (i12 < i6 * i8) {
                int i13 = i11;
                int i14 = i8;
                l30.C1099d c1099d3 = c1099d2;
                int i15 = 0;
                while (i15 < i5 * i7) {
                    if (!c1099d3.a() && (i13 = i13 + 1) < c1099dArrY.length) {
                        c1099d3 = c1099dArrY[i13];
                    }
                    l30.C1099d c1099d4 = c1099d3;
                    v(c1099d4, iArr3, c1096aArrO);
                    x(c1096aArrO, i5, i6, c1096aArr);
                    int i16 = i7;
                    int i17 = (this.f.e * i12) + i15;
                    l30.C1099d[] c1099dArr = c1099dArrY;
                    int i18 = 0;
                    int i19 = 0;
                    while (true) {
                        if (i18 >= i6) {
                            c1099d = c1099d4;
                            writableRaster = writableRasterCreatePackedRaster;
                            directColorModel2 = directColorModel;
                            iArr = iArr3;
                            break;
                        }
                        c1099d = c1099d4;
                        iArr = iArr3;
                        if (i12 + i18 >= this.f.f) {
                            writableRaster = writableRasterCreatePackedRaster;
                            directColorModel2 = directColorModel;
                            break;
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 >= i5) {
                                writableRaster2 = writableRasterCreatePackedRaster;
                                directColorModel3 = directColorModel;
                                i2 = i13;
                                break;
                            }
                            i2 = i13;
                            if (i15 + i20 >= this.f.e) {
                                writableRaster2 = writableRasterCreatePackedRaster;
                                directColorModel3 = directColorModel;
                                break;
                            }
                            if (length2 == 4) {
                                int i21 = i19 + i20;
                                writableRaster3 = writableRasterCreatePackedRaster;
                                directColorModel4 = directColorModel;
                                dataBuffer.setElem(i17 + i20, a30.C0487f.p(c1096aArr[0].a[i21], c1096aArr[1].a[i21], c1096aArr[2].a[i21], c1096aArr[3].a[i21]));
                            } else {
                                writableRaster3 = writableRasterCreatePackedRaster;
                                directColorModel4 = directColorModel;
                                if (length2 == 3) {
                                    int i22 = i19 + i20;
                                    dataBuffer.setElem(i17 + i20, l30.C1100e.a(c1096aArr[0].a[i22], c1096aArr[1].a[i22], c1096aArr[2].a[i22]));
                                } else {
                                    if (c1096aArrO.length != 1) {
                                        throw new Z20.h("Unsupported JPEG with " + c1096aArrO.length + " components");
                                    }
                                    int i23 = c1096aArr[0].a[i19 + i20];
                                    dataBuffer.setElem(i17 + i20, (i23 << 16) | (i23 << 8) | i23);
                                    i20++;
                                    i13 = i2;
                                    writableRasterCreatePackedRaster = writableRaster3;
                                    directColorModel = directColorModel4;
                                }
                            }
                            i20++;
                            i13 = i2;
                            writableRasterCreatePackedRaster = writableRaster3;
                            directColorModel = directColorModel4;
                        }
                        i19 += i5;
                        i17 += this.f.e;
                        i18++;
                        c1099d4 = c1099d;
                        iArr3 = iArr;
                        i13 = i2;
                        writableRasterCreatePackedRaster = writableRaster2;
                        directColorModel = directColorModel3;
                    }
                }
                i12 += i6;
                i8 = i14;
                i7 = i7;
                i11 = i13;
                c1099d2 = c1099d3;
                writableRasterCreatePackedRaster = writableRasterCreatePackedRaster;
                directColorModel = directColorModel;
            }
            java.awt.image.DirectColorModel directColorModel5 = directColorModel;
            this.i = new java.awt.image.BufferedImage(directColorModel5, writableRasterCreatePackedRaster, directColorModel5.isAlphaPremultiplied(), new java.util.Properties());
        } catch (Z20.h e) {
            this.j = e;
        } catch (java.io.IOException e2) {
            this.k = e2;
        } catch (java.lang.RuntimeException e3) {
            this.j = new Z20.h("Error parsing JPEG", e3);
        }
    }

    public final l30.C1096a[] o() throws Z20.h {
        o30.C1228k.a aVarQ;
        l30.C1096a[] c1096aArr = new l30.C1096a[this.g.e];
        int i = 0;
        while (true) {
            o30.C1229l c1229l = this.g;
            if (i >= c1229l.e) {
                return c1096aArr;
            }
            o30.C1229l.a aVarQ2 = c1229l.q(i);
            int i2 = 0;
            while (true) {
                o30.C1228k c1228k = this.f;
                if (i2 >= c1228k.g) {
                    aVarQ = null;
                    break;
                }
                if (c1228k.q(i2).a == aVarQ2.a) {
                    aVarQ = this.f.q(i2);
                    break;
                }
                i2++;
            }
            if (aVarQ == null) {
                throw new Z20.h("Invalid component");
            }
            c1096aArr[i] = new l30.C1096a(aVarQ.b * 8, aVarQ.c * 8);
            i++;
        }
    }

    public final int p(l30.C1099d c1099d, o30.C1223f.a aVar) throws Z20.h {
        int iB = c1099d.b();
        int i = 1;
        while (iB > aVar.b(i)) {
            i++;
            iB = (iB << 1) | c1099d.b();
        }
        return aVar.a(aVar.d(i) + (iB - aVar.c(i)));
    }

    public java.awt.image.BufferedImage q(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        new k30.C1078f().q(abstractC0542a, this);
        Z20.h hVar = this.j;
        if (hVar != null) {
            throw hVar;
        }
        java.io.IOException iOException = this.k;
        if (iOException == null) {
            return this.i;
        }
        throw iOException;
    }

    public final int r(int i, int i2) {
        return i < (1 << (i2 + (-1))) ? i + ((-1) << i2) + 1 : i;
    }

    public final void v(l30.C1099d c1099d, int[] iArr, l30.C1096a[] c1096aArr) throws Z20.h {
        o30.C1228k.a aVarQ;
        int i = 0;
        int i2 = 0;
        while (true) {
            o30.C1229l c1229l = this.g;
            if (i2 >= c1229l.e) {
                return;
            }
            o30.C1229l.a aVarQ2 = c1229l.q(i2);
            int i3 = i;
            while (true) {
                o30.C1228k c1228k = this.f;
                if (i3 >= c1228k.g) {
                    aVarQ = null;
                    break;
                } else {
                    if (c1228k.q(i3).a == aVarQ2.a) {
                        aVarQ = this.f.q(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (aVarQ == null) {
                throw new Z20.h("Invalid component");
            }
            l30.C1096a c1096a = c1096aArr[i2];
            int i4 = i;
            while (i4 < aVarQ.c) {
                int i5 = i;
                while (i5 < aVarQ.b) {
                    java.util.Arrays.fill(this.l, i);
                    int iP = p(c1099d, this.d[aVarQ2.b]);
                    int iR = r(w(iP, c1099d), iP);
                    int[] iArr2 = this.l;
                    int i6 = iArr[i2] + iR;
                    iArr2[i] = i6;
                    iArr[i2] = i6;
                    int i7 = 1;
                    while (true) {
                        int iP2 = p(c1099d, this.e[aVarQ2.c]);
                        int i8 = iP2 & 15;
                        int i9 = iP2 >> 4;
                        if (i8 != 0) {
                            int i10 = i7 + i9;
                            this.l[i10] = w(i8, c1099d);
                            int[] iArr3 = this.l;
                            iArr3[i10] = r(iArr3[i10], i8);
                            if (i10 == 63) {
                                break;
                            }
                            i7 = i10 + 1;
                            i = 0;
                        } else {
                            if (i9 != 15) {
                                break;
                            }
                            i7 += 16;
                            i = 0;
                        }
                    }
                    int i11 = this.f.h;
                    int i12 = 1 << (i11 - 1);
                    int i13 = (1 << i11) - 1;
                    float[] fArr = this.h[aVarQ.d];
                    l30.C1101f.b(this.l, this.m);
                    for (int i14 = i; i14 < 64; i14++) {
                        this.n[i14] = this.m[i14] * fArr[i14];
                    }
                    l30.C1097b.d(this.n);
                    int i15 = (i4 * 64 * aVarQ.b) + (i5 * 8);
                    int i16 = i;
                    int i17 = i16;
                    while (i16 < 8) {
                        int i18 = i;
                        while (i18 < 8) {
                            int i19 = i17 + 1;
                            float f = this.n[i17] + i12;
                            c1096a.a[i15 + i18] = f < 0.0f ? 0 : f > ((float) i13) ? i13 : s(f);
                            i18++;
                            i17 = i19;
                        }
                        i15 += aVarQ.b * 8;
                        i16++;
                        i = 0;
                    }
                    i5++;
                    i = 0;
                }
                i4++;
                i = 0;
            }
            i2++;
            i = 0;
        }
    }

    public final int w(int i, l30.C1099d c1099d) throws Z20.h {
        int i2 = 0;
        int iB = 0;
        while (i2 != i) {
            i2++;
            iB = (iB << 1) + c1099d.b();
        }
        return iB;
    }

    public final void x(l30.C1096a[] c1096aArr, int i, int i2, l30.C1096a[] c1096aArr2) {
        for (int i3 = 0; i3 < c1096aArr.length; i3++) {
            l30.C1096a c1096a = c1096aArr[i3];
            int i4 = c1096a.b;
            if (i4 == i && c1096a.c == i2) {
                java.lang.System.arraycopy(c1096a.a, 0, c1096aArr2[i3].a, 0, i * i2);
            } else {
                int i5 = i / i4;
                int i6 = i2 / c1096a.c;
                if (i5 == 2 && i6 == 2) {
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 0; i9 < c1096a.c; i9++) {
                        for (int i10 = 0; i10 < i; i10++) {
                            int i11 = c1096a.a[(i10 >> 1) + i7];
                            int[] iArr = c1096aArr2[i3].a;
                            iArr[i8 + i10] = i11;
                            iArr[i8 + i + i10] = i11;
                        }
                        i7 += c1096a.b;
                        i8 += i * 2;
                    }
                } else {
                    int i12 = 0;
                    for (int i13 = 0; i13 < i2; i13++) {
                        for (int i14 = 0; i14 < i; i14++) {
                            c1096aArr2[i3].a[i12 + i14] = c1096a.a[((i13 / i6) * c1096a.b) + (i14 / i5)];
                        }
                        i12 += i;
                    }
                }
            }
        }
    }
}
