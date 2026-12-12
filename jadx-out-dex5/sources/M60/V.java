package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V extends n60.k {
    public static final int h = 1;
    public static final int i = 4;
    public final int f;
    public final t60.C1601g g;

    public V(m60.O o, u60.l lVar) {
        this(o, lVar, 0);
    }

    public static boolean e(F50.e eVar) {
        return eVar.e() == F50.e.a.RENAME || eVar.e() == F50.e.a.COPY;
    }

    @Override // n60.k
    /* renamed from: a */
    public n60.k clone() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // n60.k
    public boolean b(m60.O o, m60.F f) throws java.io.IOException, H50.K {
        m60.F[] fArr = f.o;
        int length = fArr.length;
        t60.C1601g c1601g = this.g;
        e60.M[] mArr = new e60.M[length + 1];
        for (int i2 = 0; i2 < length; i2++) {
            m60.F f2 = f.o[i2];
            if ((1 & f2.l) == 0) {
                f2.a1(o);
            }
            mArr[i2] = f2.z1();
        }
        mArr[length] = f.z1();
        c1601g.H1(mArr);
        if (length == 1) {
            int i3 = 0;
            int i4 = 0;
            while (c1601g.k1()) {
                i3++;
                if (c1601g.o0(0) != 0 || c1601g.o0(1) == 0) {
                    break;
                }
                i4++;
            }
            if (i3 == 0) {
                f.l |= this.f;
                return false;
            }
            if (i4 > 0 && (c1601g.B() instanceof m60.r)) {
                f(mArr, ((m60.r) c1601g.B()).d);
            }
            return true;
        }
        if (length == 0) {
            if (c1601g.k1()) {
                return true;
            }
            f.l |= this.f;
            return false;
        }
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        while (c1601g.k1()) {
            int iO0 = c1601g.o0(length);
            for (int i5 = 0; i5 < length; i5++) {
                int iO02 = c1601g.o0(i5);
                if (iO0 != iO02 || !c1601g.I0(i5, length)) {
                    iArr[i5] = iArr[i5] + 1;
                    if (iO02 == 0 && iO0 != 0) {
                        iArr2[i5] = iArr2[i5] + 1;
                    }
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = iArr[i6];
            if (i7 == 0) {
                m60.F f3 = fArr[i6];
                if ((f3.l & 4) == 0) {
                    f.l |= this.f;
                    f.o = new m60.F[]{f3};
                    return false;
                }
                z2 = true;
            } else {
                if (i7 == iArr2[i6]) {
                    fArr[i6].o = m60.F.t;
                }
                z = true;
            }
        }
        if (z && !z2) {
            return true;
        }
        f.l |= this.f;
        return false;
    }

    @Override // n60.k
    public boolean d() {
        return false;
    }

    public final void f(e60.M[] mArr, F50.d dVar) throws java.io.IOException {
        t60.C1601g c1601g = this.g;
        m60.r rVar = (m60.r) c1601g.B();
        c1601g.Q1(u60.l.b);
        c1601g.H1(mArr);
        java.util.List<F50.e> listU = F50.e.u(c1601g);
        F50.s sVar = new F50.s(c1601g.a0(), dVar);
        sVar.c(listU);
        java.util.Iterator<F50.e> it = sVar.h().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            F50.e next = it.next();
            if (e(next) && next.k().equals(rVar.g())) {
                m60.r rVarF = m60.r.f(next.n(), dVar);
                m60.D dH = rVar.h();
                if (dH != null) {
                    dH.a(next);
                    rVarF.i(dH);
                }
                rVar = rVarF;
            }
        }
        c1601g.Q1(rVar);
    }

    public V(m60.O o, u60.l lVar, int i2) {
        t60.C1601g c1601g = new t60.C1601g(o.a);
        this.g = c1601g;
        c1601g.Q1(lVar);
        c1601g.f2(lVar.e());
        this.f = i2;
    }
}
