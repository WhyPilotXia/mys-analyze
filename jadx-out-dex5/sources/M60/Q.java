package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q extends m60.AbstractC1161u {
    public static final int h = 8;
    public static final int i = 16;
    public final m60.AbstractC1161u g;

    public Q(m60.AbstractC1161u abstractC1161u) {
        super(abstractC1161u.a);
        this.g = abstractC1161u;
    }

    @Override // m60.AbstractC1161u
    public m60.F a() throws java.io.IOException {
        m60.F fA = this.g.a();
        if (fA == null) {
            return null;
        }
        m60.F[] fArr = fA.o;
        int length = fArr.length;
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            m60.F f = fArr[i2];
            m60.F fE = e(f);
            if (this.a) {
                if (fE == null) {
                    fA.o = m60.F.t;
                } else {
                    fA.o = new m60.F[]{fE};
                }
                return fA;
            }
            if (f != fE) {
                fArr[i2] = fE;
                z = true;
            }
        }
        if (z) {
            fA.o = d(fArr);
        }
        return fA;
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return this.g.b() & (-5);
    }

    @Override // m60.AbstractC1161u
    public void c(m60.AbstractC1150i abstractC1150i) {
        this.g.c(abstractC1150i);
    }

    public final m60.F[] d(m60.F[] fArr) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < fArr.length; i4++) {
            m60.F f = fArr[i4];
            if (f != null) {
                int i5 = f.l;
                if ((i5 & 16) != 0) {
                    fArr[i4] = null;
                } else {
                    f.l = i5 | 16;
                    i3++;
                }
            }
        }
        if (i3 == fArr.length) {
            int length = fArr.length;
            while (i2 < length) {
                fArr[i2].l &= -17;
                i2++;
            }
            return fArr;
        }
        m60.F[] fArr2 = new m60.F[i3];
        int length2 = fArr.length;
        int i6 = 0;
        while (i2 < length2) {
            m60.F f2 = fArr[i2];
            if (f2 != null) {
                fArr2[i6] = f2;
                f2.l &= -17;
                i6++;
            }
            i2++;
        }
        return fArr2;
    }

    public final m60.F e(m60.F f) {
        while (true) {
            m60.F[] fArr = f.o;
            if (fArr.length > 1) {
                return f;
            }
            int i2 = f.l;
            if ((i2 & 4) != 0 || (i2 & 8) == 0) {
                return f;
            }
            if (fArr.length == 0) {
                return null;
            }
            f = fArr[0];
        }
    }
}
