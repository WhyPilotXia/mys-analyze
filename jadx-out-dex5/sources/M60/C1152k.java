package m60;

/* renamed from: m60.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1152k extends m60.AbstractC1142a {
    public static final int p = 1000;
    public m60.C1152k.a i;
    public m60.C1152k.a j;
    public int k;
    public int l;
    public m60.C1152k.a[] m;
    public int n;
    public int o;

    /* renamed from: m60.k$a */
    public static class a {
        public m60.C1152k.a a;
        public m60.F b;
    }

    public C1152k() {
        super(false);
        this.o = -1;
    }

    @Override // m60.AbstractC1142a, m60.AbstractC1161u
    public m60.F a() {
        m60.C1152k.a aVar = this.i;
        if (aVar == null) {
            return null;
        }
        m60.C1152k.a[] aVarArr = this.m;
        if (aVarArr != null) {
            int i = this.n;
            if (aVar == aVarArr[i]) {
                this.n = i + 1;
                aVarArr[i] = null;
            }
        }
        this.k--;
        this.i = aVar.a;
        l(aVar);
        return aVar.b;
    }

    @Override // m60.AbstractC1142a, m60.AbstractC1161u
    public int b() {
        return this.g | 1;
    }

    @Override // m60.AbstractC1142a
    public void d(m60.F f) {
        m60.C1152k.a aVar;
        int i = this.l + 1;
        this.l = i;
        int i2 = this.k + 1;
        this.k = i2;
        if (i2 > 1000 && i > 1000) {
            k();
        }
        m60.C1152k.a aVar2 = this.i;
        long j = f.p;
        int i3 = this.n;
        int i4 = this.o;
        if (i3 <= i4 && this.m[i3].b.p > j) {
            while (true) {
                if (i3 <= i4) {
                    int i5 = (i3 + i4) >>> 1;
                    long j2 = this.m[i5].b.p;
                    if (j2 >= j) {
                        if (j2 <= j) {
                            i3 = i5 - 1;
                            break;
                        }
                        i3 = i5 + 1;
                    } else {
                        i4 = i5 - 1;
                    }
                } else {
                    break;
                }
            }
            int iMin = java.lang.Math.min(i3, i4);
            while (iMin > this.n && j == this.m[iMin].b.p) {
                iMin--;
            }
            aVar2 = this.m[iMin];
        }
        m60.C1152k.a aVarM = m(f);
        if (aVar2 == null || (aVar2 == this.i && j > aVar2.b.p)) {
            aVarM.a = aVar2;
            this.i = aVarM;
            return;
        }
        m60.C1152k.a aVar3 = aVar2.a;
        while (true) {
            m60.C1152k.a aVar4 = aVar3;
            aVar = aVar2;
            aVar2 = aVar4;
            if (aVar2 == null || aVar2.b.p <= j) {
                break;
            } else {
                aVar3 = aVar2.a;
            }
        }
        aVarM.a = aVar.a;
        aVar.a = aVarM;
    }

    @Override // m60.AbstractC1142a
    public boolean g(int i) {
        for (m60.C1152k.a aVar = this.i; aVar != null; aVar = aVar.a) {
            if ((aVar.b.l & i) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // m60.AbstractC1142a
    public void h() {
        this.i = null;
        this.j = null;
        this.m = null;
        this.k = 0;
        this.l = 0;
        this.o = -1;
    }

    @Override // m60.AbstractC1142a
    public boolean j(int i) {
        for (m60.C1152k.a aVar = this.i; aVar != null; aVar = aVar.a) {
            if ((aVar.b.l & i) == 0) {
                return false;
            }
        }
        return true;
    }

    public final void k() {
        int i = 0;
        this.l = 0;
        this.n = 0;
        this.m = new m60.C1152k.a[(this.k / 100) + 1];
        int i2 = 0;
        for (m60.C1152k.a aVar = this.i; aVar != null; aVar = aVar.a) {
            i++;
            if (i % 100 == 0) {
                this.m[i2] = aVar;
                i2++;
            }
        }
        this.o = i2 - 1;
    }

    public final void l(m60.C1152k.a aVar) {
        aVar.a = this.j;
        this.j = aVar;
    }

    public final m60.C1152k.a m(m60.F f) {
        m60.C1152k.a aVar = this.j;
        if (aVar == null) {
            aVar = new m60.C1152k.a();
        } else {
            this.j = aVar.a;
        }
        aVar.b = f;
        return aVar;
    }

    public m60.F n() {
        m60.C1152k.a aVar = this.i;
        if (aVar != null) {
            return aVar.b;
        }
        return null;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (m60.C1152k.a aVar = this.i; aVar != null; aVar = aVar.a) {
            m60.AbstractC1142a.i(sb, aVar.b);
        }
        return sb.toString();
    }

    public C1152k(boolean z) {
        super(z);
        this.o = -1;
    }

    public C1152k(m60.AbstractC1161u abstractC1161u) throws java.io.IOException {
        super(abstractC1161u.a);
        this.o = -1;
        while (true) {
            m60.F fA = abstractC1161u.a();
            if (fA == null) {
                return;
            } else {
                d(fA);
            }
        }
    }
}
