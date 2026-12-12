package h60;

/* renamed from: h60.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1007s extends h60.AbstractC0998j {
    public m60.N i;
    public e60.M j;

    public AbstractC1007s(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // h60.AbstractC0998j
    public e60.M b() {
        return this.j;
    }

    @Override // h60.AbstractC0998j
    public boolean g(e60.AbstractC0782b... abstractC0782bArr) throws java.io.IOException {
        if (abstractC0782bArr.length != 2) {
            return false;
        }
        return super.g(abstractC0782bArr);
    }

    public t60.AbstractC1595a m() throws java.io.IOException {
        m60.F fA;
        m60.N n = this.i;
        if (n != null) {
            return j(n);
        }
        e60.M m = this.j;
        if (m != null) {
            fA = this.c.D2(m);
        } else {
            m60.F[] fArr = this.f;
            fA = a(fArr[0], fArr[1]);
        }
        if (fA == null) {
            this.j = null;
            return new t60.C1597c();
        }
        this.j = fA.a0();
        return j(fA.z1());
    }

    public void n(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (abstractC0782b != null) {
            this.i = this.c.H2(abstractC0782b);
        } else {
            this.i = null;
        }
    }

    public AbstractC1007s(e60.n0 n0Var, boolean z) {
        this(n0Var);
    }

    public AbstractC1007s(e60.T t) {
        super(t);
    }
}
