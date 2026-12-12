package h60;

/* renamed from: h60.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0998j {

    @A50.b
    public final e60.n0 a;
    public e60.V b;
    public m60.O c;
    public e60.T d;
    public m60.J[] e;
    public m60.F[] f;
    public m60.N[] g;
    public e60.Y h;

    public AbstractC0998j(e60.n0 n0Var) {
        this.h = e60.J.b;
        if (n0Var == null) {
            throw new java.lang.NullPointerException(P50.a.d().ka);
        }
        this.a = n0Var;
        e60.T tK1 = n0Var.k1();
        this.d = tK1;
        e60.V vZ = tK1.z();
        this.b = vZ;
        this.c = new m60.O(vZ);
    }

    public m60.F a(m60.F f, m60.F f2) throws java.io.IOException {
        this.c.J2();
        this.c.R2(n60.k.e);
        this.c.v2(f);
        this.c.v2(f2);
        m60.F fY2 = this.c.y2();
        if (fY2 == null) {
            return null;
        }
        m60.F fY22 = this.c.y2();
        if (fY22 == null) {
            return fY2;
        }
        throw new H50.C0262x(H50.C0262x.a.MULTIPLE_MERGE_BASES_NOT_SUPPORTED, java.text.MessageFormat.format(P50.a.d().D7, f.Q(), f2.Q(), fY2.Q(), fY22.Q()));
    }

    public abstract e60.M b();

    public e60.T c() {
        return this.d;
    }

    @A50.b
    public e60.n0 d() {
        return this.a;
    }

    public abstract e60.M e();

    public boolean f(boolean z, e60.AbstractC0782b... abstractC0782bArr) throws java.io.IOException {
        m60.J[] jArr;
        this.e = new m60.J[abstractC0782bArr.length];
        int i = 0;
        for (int i2 = 0; i2 < abstractC0782bArr.length; i2++) {
            this.e[i2] = this.c.B2(abstractC0782bArr[i2]);
        }
        this.f = new m60.F[this.e.length];
        int i3 = 0;
        while (true) {
            jArr = this.e;
            if (i3 >= jArr.length) {
                break;
            }
            try {
                this.f[i3] = this.c.D2(jArr[i3]);
            } catch (H50.C0253n unused) {
                this.f[i3] = null;
            }
            i3++;
        }
        this.g = new m60.N[jArr.length];
        while (true) {
            m60.J[] jArr2 = this.e;
            if (i >= jArr2.length) {
                try {
                    break;
                } finally {
                    if (z) {
                        this.d.close();
                    }
                    this.b.close();
                }
            }
            this.g[i] = this.c.H2(jArr2[i]);
            i++;
        }
        boolean zH = h();
        if (zH && z) {
            this.d.flush();
        }
        return zH;
    }

    public boolean g(e60.AbstractC0782b... abstractC0782bArr) throws java.io.IOException {
        return f(true, abstractC0782bArr);
    }

    public abstract boolean h() throws java.io.IOException;

    public e60.n0 i() {
        e60.n0 n0Var = this.a;
        if (n0Var != null) {
            return n0Var;
        }
        throw new java.lang.NullPointerException(P50.a.d().ka);
    }

    public t60.AbstractC1595a j(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return new t60.C1596b(null, this.b, abstractC0782b);
    }

    public void k(e60.T t) {
        this.c.close();
        this.b.close();
        this.d.close();
        this.d = t;
        e60.V vZ = t.z();
        this.b = vZ;
        this.c = new m60.O(vZ);
    }

    public void l(e60.Y y) {
        if (y == null) {
            this.h = e60.J.b;
        } else {
            this.h = y;
        }
    }

    public AbstractC0998j(e60.T t) {
        this.h = e60.J.b;
        this.a = null;
        this.d = t;
        e60.V vZ = t.z();
        this.b = vZ;
        this.c = new m60.O(vZ);
    }
}
