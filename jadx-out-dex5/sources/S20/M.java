package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M extends S20.u {
    public int k;
    public final S20.u l;
    public final S20.u m;
    public int n;

    public M(int i, S20.u uVar, S20.u uVar2) throws S20.G {
        if (i <= 0) {
            throw new S20.G("Cannot have a RunCodec for a negative number of numbers");
        }
        if (uVar == null || uVar2 == null) {
            throw new S20.G("Must supply both codecs for a RunCodec");
        }
        this.k = i;
        this.l = uVar;
        this.m = uVar2;
    }

    @Override // S20.u
    public int a(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        return b(inputStream, this.n);
    }

    @Override // S20.u
    public int b(java.io.InputStream inputStream, long j) throws S20.G, java.io.IOException {
        int i = this.k - 1;
        this.k = i;
        if (i >= 0) {
            int iB = this.l.b(inputStream, this.n);
            this.n = this.k == 0 ? 0 : iB;
            return k(iB, this.l);
        }
        int iB2 = this.m.b(inputStream, this.n);
        this.n = iB2;
        return k(iB2, this.m);
    }

    @Override // S20.u
    public int[] c(int i, java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int[] iArr = new int[i];
        int[] iArrC = this.l.c(this.k, inputStream);
        l(iArrC, this.l);
        int[] iArrC2 = this.m.c(i - this.k, inputStream);
        l(iArrC2, this.m);
        java.lang.System.arraycopy(iArrC, 0, iArr, 0, this.k);
        int i2 = this.k;
        java.lang.System.arraycopy(iArrC2, 0, iArr, i2, i - i2);
        this.a = this.l.a + this.m.a;
        return iArr;
    }

    @Override // S20.u
    public byte[] e(int i) throws S20.G {
        throw new S20.G("Must encode entire band at once with a RunCodec");
    }

    @Override // S20.u
    public byte[] f(int i, int i2) throws S20.G {
        throw new S20.G("Must encode entire band at once with a RunCodec");
    }

    public S20.u h() {
        return this.l;
    }

    public S20.u i() {
        return this.m;
    }

    public int j() {
        return this.k;
    }

    public final int k(int i, S20.u uVar) {
        if (uVar instanceof S20.C0320c) {
            S20.C0320c c0320c = (S20.C0320c) uVar;
            if (c0320c.p()) {
                long j = c0320c.j();
                while (true) {
                    long j2 = i;
                    if (j2 <= c0320c.r()) {
                        break;
                    }
                    i = (int) (j2 - j);
                }
                while (true) {
                    long j3 = i;
                    if (j3 >= c0320c.s()) {
                        break;
                    }
                    i = (int) (j3 + j);
                }
            }
        }
        return i;
    }

    public final void l(int[] iArr, S20.u uVar) {
        int i = 0;
        if (uVar instanceof S20.C0320c) {
            S20.C0320c c0320c = (S20.C0320c) uVar;
            if (c0320c.p()) {
                long j = c0320c.j();
                while (i < iArr.length) {
                    while (iArr[i] > c0320c.r()) {
                        iArr[i] = (int) (iArr[i] - j);
                    }
                    while (iArr[i] < c0320c.s()) {
                        iArr[i] = (int) (iArr[i] + j);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (uVar instanceof S20.L) {
            S20.L l = (S20.L) uVar;
            int[] iArr2 = (int[]) l.i().clone();
            java.util.Arrays.sort(iArr2);
            while (i < iArr.length) {
                S20.u uVarJ = java.util.Arrays.binarySearch(iArr2, iArr[i]) > -1 ? l.j() : l.l();
                if (uVarJ instanceof S20.C0320c) {
                    S20.C0320c c0320c2 = (S20.C0320c) uVarJ;
                    if (c0320c2.p()) {
                        long j2 = c0320c2.j();
                        while (iArr[i] > c0320c2.r()) {
                            iArr[i] = (int) (iArr[i] - j2);
                        }
                        while (iArr[i] < c0320c2.s()) {
                            iArr[i] = (int) (iArr[i] + j2);
                        }
                    }
                }
                i++;
            }
        }
    }

    public java.lang.String toString() {
        return "RunCodec[k=" + this.k + ";aCodec=" + this.l + "bCodec=" + this.m + "]";
    }
}
