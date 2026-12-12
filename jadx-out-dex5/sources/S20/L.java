package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L extends S20.u {
    public final S20.u k;
    public S20.u l;
    public final S20.u m;
    public int n;
    public int[] o;

    public L(S20.u uVar, S20.u uVar2, S20.u uVar3) {
        this.k = uVar;
        this.l = uVar2;
        this.m = uVar3;
    }

    @Override // S20.u
    public int a(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        throw new S20.G("Population encoding does not work unless the number of elements are known");
    }

    @Override // S20.u
    public int b(java.io.InputStream inputStream, long j) throws S20.G, java.io.IOException {
        throw new S20.G("Population encoding does not work unless the number of elements are known");
    }

    @Override // S20.u
    public int[] c(int i, java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        this.a = 0;
        this.o = new int[i];
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        int i4 = -1;
        while (true) {
            int iB = this.k.b(inputStream, i3);
            if (i4 > -1 && (iB == i2 || iB == i3)) {
                break;
            }
            i4++;
            this.o[i4] = iB;
            int iAbs = java.lang.Math.abs(i2);
            int iAbs2 = java.lang.Math.abs(iB);
            if (iAbs > iAbs2) {
                i2 = iB;
            } else if (iAbs == iAbs2) {
                i2 = iAbs;
            }
            i3 = iB;
        }
        this.a += i4;
        if (this.l == null) {
            if (i4 < 256) {
                this.l = S20.u.d;
            } else {
                int i5 = 1;
                while (true) {
                    i5++;
                    if (i5 >= 5) {
                        break;
                    }
                    S20.C0320c c0320c = new S20.C0320c(i5, 256 - this.n, 0);
                    if (c0320c.k(i4)) {
                        this.l = c0320c;
                        break;
                    }
                }
                if (this.l == null) {
                    throw new S20.G("Cannot calculate token codec from " + i4 + " and " + this.n);
                }
            }
        }
        this.a += i;
        int[] iArrC = this.l.c(i, inputStream);
        int iB2 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = iArrC[i6];
            if (i7 == 0) {
                this.a++;
                iB2 = this.m.b(inputStream, iB2);
                iArrC[i6] = iB2;
            } else {
                iArrC[i6] = this.o[i7 - 1];
            }
        }
        return iArrC;
    }

    @Override // S20.u
    public byte[] e(int i) throws S20.G {
        throw new S20.G("Population encoding does not work unless the number of elements are known");
    }

    @Override // S20.u
    public byte[] f(int i, int i2) throws S20.G {
        throw new S20.G("Population encoding does not work unless the number of elements are known");
    }

    public byte[] h(int[] iArr, int[] iArr2, int[] iArr3) throws S20.G {
        int length = iArr.length;
        int[] iArr4 = new int[length + 1];
        java.lang.System.arraycopy(iArr, 0, iArr4, 0, iArr.length);
        iArr4[length] = iArr[iArr.length - 1];
        byte[] bArrG = this.k.g(iArr4);
        byte[] bArrG2 = this.l.g(iArr2);
        byte[] bArrG3 = this.m.g(iArr3);
        byte[] bArr = new byte[bArrG.length + bArrG2.length + bArrG3.length];
        java.lang.System.arraycopy(bArrG, 0, bArr, 0, bArrG.length);
        java.lang.System.arraycopy(bArrG2, 0, bArr, bArrG.length, bArrG2.length);
        java.lang.System.arraycopy(bArrG3, 0, bArr, bArrG.length + bArrG2.length, bArrG3.length);
        return bArr;
    }

    public int[] i() {
        return this.o;
    }

    public S20.u j() {
        return this.k;
    }

    public S20.u k() {
        return this.l;
    }

    public S20.u l() {
        return this.m;
    }

    public L(S20.u uVar, int i, S20.u uVar2) {
        if (i < 256 && i > 0) {
            this.k = uVar;
            this.n = i;
            this.m = uVar2;
            return;
        }
        throw new java.lang.IllegalArgumentException("L must be between 1..255");
    }
}
