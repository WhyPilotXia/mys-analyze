package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends t60.AbstractC1595a {
    public static final byte[] t = e60.C0805v.o0.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    public final G50.d k;
    public final G50.m l;
    public final int m;
    public final int n;
    public final byte[] o;
    public int p;
    public int q;
    public G50.j r;
    public G50.m s;

    public static class a extends D50.d {
        public final e60.M b;

        public a(e60.M m) {
            super(java.util.Collections.emptyList());
            this.b = m;
        }

        /* JADX WARN: Finally extract failed */
        public D50.d d(e60.V v) throws java.io.IOException {
            D50.d dVar = new D50.d();
            e60.U uV = v.V(this.b);
            if (uV != null) {
                try {
                    e60.W wJ = uV.j();
                    try {
                        dVar.c(wJ);
                        if (wJ != null) {
                            wJ.close();
                        }
                    } catch (java.lang.Throwable th) {
                        if (wJ != null) {
                            wJ.close();
                        }
                        throw th;
                    }
                } finally {
                }
            }
            if (dVar.b().isEmpty()) {
                return null;
            }
            return dVar;
        }
    }

    public k(G50.d dVar) {
        this.k = dVar;
        G50.m mVarN = dVar.n(true);
        this.l = mVarN;
        this.m = 0;
        this.n = mVarN.g();
        this.o = new byte[20];
        if (g()) {
            return;
        }
        N();
    }

    @Override // t60.AbstractC1595a
    public void C(int i) {
        while (true) {
            i--;
            if (i < 0) {
                return;
            }
            G50.m mVar = this.s;
            if (mVar != null) {
                this.p += mVar.g();
            } else {
                this.p++;
            }
            if (g()) {
                return;
            } else {
                N();
            }
        }
    }

    @Override // t60.AbstractC1595a
    public void H() {
        if (j()) {
            return;
        }
        this.p = this.m;
        this.q = 0;
        this.r = null;
        this.s = null;
        if (g()) {
            return;
        }
        N();
    }

    public G50.j L() {
        if (this.s == null) {
            return this.r;
        }
        return null;
    }

    public D50.d M(e60.V v) throws java.io.IOException {
        D50.d dVar = this.c;
        if (dVar instanceof G50.k.a) {
            this.c = ((G50.k.a) dVar).d(v);
        }
        return this.c;
    }

    public final void N() {
        O(true);
    }

    public final void O(boolean z) {
        int i;
        G50.j jVarP = this.k.p(this.p);
        this.r = jVarP;
        byte[] bArr = jVarP.c;
        if (!z && (i = this.q) > 0) {
            G50.m mVarE = this.l.e(i - 1);
            if (mVarE.d(bArr, this.g, bArr.length)) {
                this.q--;
                this.s = mVarE;
            }
        }
        if (this.q != this.l.f()) {
            G50.m mVarE2 = this.l.e(this.q);
            if (mVarE2.d(bArr, this.g, bArr.length)) {
                this.s = mVarE2;
                this.q++;
                if (mVarE2.l()) {
                    mVarE2.i().n(this.o, 0);
                }
                this.e = e60.AbstractC0773A.j.f();
                this.f = bArr;
                this.h = this.g + mVarE2.n();
                return;
            }
        }
        this.e = this.r.q();
        this.f = bArr;
        this.h = bArr.length;
        this.s = null;
        if (v60.O.v(bArr, this.g, t) == this.f.length) {
            this.c = new G50.k.a(this.r.o());
        }
    }

    @Override // t60.AbstractC1595a
    public void b(int i) {
        while (true) {
            i--;
            if (i < 0) {
                return;
            }
            if (this.s != null) {
                this.q--;
            }
            this.p--;
            O(false);
            if (this.s != null) {
                this.p -= r0.g() - 1;
            }
        }
    }

    @Override // t60.AbstractC1595a
    public t60.C1597c c() {
        byte[] bArr = new byte[java.lang.Math.max(this.h + 1, 128)];
        java.lang.System.arraycopy(this.f, 0, bArr, 0, this.h);
        int i = this.h;
        bArr[i] = 47;
        return new t60.C1597c(this, bArr, i + 1);
    }

    @Override // t60.AbstractC1595a
    public t60.AbstractC1595a d(e60.V v) throws java.io.IOException {
        G50.m mVar = this.s;
        if (mVar != null) {
            return new G50.k(this, mVar);
        }
        throw new H50.C0253n(l(), e60.C0805v.h);
    }

    @Override // t60.AbstractC1595a
    public boolean g() {
        return this.p == this.n;
    }

    @Override // t60.AbstractC1595a
    public boolean j() {
        return this.p == this.m;
    }

    @Override // t60.AbstractC1595a
    public boolean w() {
        G50.m mVar = this.s;
        return mVar != null ? mVar.l() : this.r != null;
    }

    @Override // t60.AbstractC1595a
    public byte[] x() {
        G50.m mVar = this.s;
        if (mVar != null) {
            return mVar.l() ? this.o : t60.AbstractC1595a.j;
        }
        G50.j jVar = this.r;
        return jVar != null ? jVar.t() : t60.AbstractC1595a.j;
    }

    @Override // t60.AbstractC1595a
    public int z() {
        G50.j jVar;
        if (this.s == null && (jVar = this.r) != null) {
            return jVar.u();
        }
        return 0;
    }

    public k(G50.k kVar, G50.m mVar) {
        super(kVar, kVar.f, kVar.h + 1);
        this.k = kVar.k;
        this.l = mVar;
        int i = kVar.p;
        this.m = i;
        this.n = i + mVar.g();
        this.o = kVar.o;
        this.p = kVar.p;
        N();
    }
}
