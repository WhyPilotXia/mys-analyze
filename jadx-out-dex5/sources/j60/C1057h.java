package j60;

/* renamed from: j60.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1057h implements java.lang.Iterable<j60.C1055f> {
    public final e60.V a;
    public j60.AbstractC1052c b;

    public C1057h(e60.V v) {
        this.a = v;
    }

    public static j60.C1057h k() {
        j60.C1057h c1057h = new j60.C1057h(null);
        c1057h.b = new j60.C1053d(0);
        return c1057h;
    }

    public static j60.C1057h l(j60.AbstractC1052c abstractC1052c, e60.V v) {
        j60.C1057h c1057h = new j60.C1057h(v);
        c1057h.b = abstractC1052c;
        return c1057h;
    }

    public static j60.C1057h m(e60.V v, m60.F f) throws java.io.IOException {
        return n(v, f.z1());
    }

    public static j60.C1057h n(e60.V v, m60.N n) throws java.io.IOException {
        return p(v, n);
    }

    public static j60.C1057h p(e60.V v, e60.M m) throws java.io.IOException {
        j60.C1057h c1057h = new j60.C1057h(v);
        c1057h.i(m);
        return c1057h;
    }

    public static java.lang.String t(java.lang.String str) {
        return str.startsWith(e60.C0805v.E) ? str.substring(11) : str;
    }

    public void Q(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        q(abstractC0782b, null);
    }

    public e60.M c(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        j60.C1055f c1055fB = this.b.b(abstractC0782b, this.a);
        if (c1055fB == null) {
            return null;
        }
        return c1055fB.Q0();
    }

    public byte[] d(e60.AbstractC0782b abstractC0782b, int i) throws H50.C0257s, java.io.IOException {
        e60.M mC = c(abstractC0782b);
        if (mC != null) {
            return this.a.V(mC).f(i);
        }
        return null;
    }

    public j60.C1055f g(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return this.b.b(abstractC0782b, this.a);
    }

    public j60.AbstractC1052c h() {
        return this.b;
    }

    public final void i(e60.M m) throws java.io.IOException {
        this.b = j60.C1060k.b0(e60.C0780a.c(""), m, this.a);
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<j60.C1055f> iterator() {
        try {
            return this.b.d(new e60.I(), this.a);
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public boolean o(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return c(abstractC0782b) != null;
    }

    public void q(e60.AbstractC0782b abstractC0782b, e60.M m) throws java.io.IOException {
        j60.AbstractC1052c abstractC1052cE = this.b.e(abstractC0782b, m, this.a);
        if (abstractC1052cE == null) {
            abstractC1052cE = new j60.C1053d(0);
            abstractC1052cE.b = this.b.b;
        }
        this.b = abstractC1052cE;
    }

    public void r(e60.AbstractC0782b abstractC0782b, java.lang.String str, e60.T t) throws java.io.IOException {
        q(abstractC0782b, str != null ? t.j(3, e60.C0805v.b(str)) : null);
    }

    public e60.M u(e60.T t) throws java.io.IOException {
        return this.b.f(t);
    }
}
