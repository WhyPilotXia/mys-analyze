package y40;

@Q30.c
/* renamed from: y40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1886b implements y40.InterfaceC1893i, y40.n, y40.o, java.lang.Cloneable {
    public final java.util.List<P30.v> a = new java.util.ArrayList();
    public final java.util.List<P30.y> b = new java.util.ArrayList();

    @Override // y40.n, y40.o
    public void a(java.util.List<?> list) {
        if (list == null) {
            throw new java.lang.IllegalArgumentException("List must not be null.");
        }
        this.a.clear();
        this.b.clear();
        for (int i = 0; i < list.size(); i++) {
            java.lang.Object obj = list.get(i);
            if (obj instanceof P30.v) {
                o((P30.v) obj);
            }
            if (obj instanceof P30.y) {
                q((P30.y) obj);
            }
        }
    }

    @Override // y40.o
    public void b(java.lang.Class<? extends P30.y> cls) {
        java.util.Iterator<P30.y> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                it.remove();
            }
        }
    }

    @Override // y40.n
    public int c() {
        return this.a.size();
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        y40.C1886b c1886b = (y40.C1886b) super.clone();
        u(c1886b);
        return c1886b;
    }

    @Override // y40.o
    public int d() {
        return this.b.size();
    }

    @Override // y40.o
    public void e(P30.y yVar) {
        if (yVar == null) {
            return;
        }
        this.b.add(yVar);
    }

    @Override // y40.n
    public void f(java.lang.Class<? extends P30.v> cls) {
        java.util.Iterator<P30.v> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                it.remove();
            }
        }
    }

    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        for (int i = 0; i < this.b.size(); i++) {
            this.b.get(i).g(wVar, interfaceC1890f);
        }
    }

    @Override // y40.n
    public void h(P30.v vVar, int i) {
        if (vVar == null) {
            return;
        }
        this.a.add(i, vVar);
    }

    @Override // y40.n
    public void i(P30.v vVar) {
        if (vVar == null) {
            return;
        }
        this.a.add(vVar);
    }

    @Override // y40.n
    public void j() {
        this.a.clear();
    }

    @Override // y40.o
    public P30.y k(int i) {
        if (i < 0 || i >= this.b.size()) {
            return null;
        }
        return this.b.get(i);
    }

    @Override // y40.o
    public void l() {
        this.b.clear();
    }

    @Override // y40.n
    public P30.v m(int i) {
        if (i < 0 || i >= this.a.size()) {
            return null;
        }
        return this.a.get(i);
    }

    @Override // y40.o
    public void n(P30.y yVar, int i) {
        if (yVar == null) {
            return;
        }
        this.b.add(i, yVar);
    }

    public final void o(P30.v vVar) {
        i(vVar);
    }

    public final void p(P30.v vVar, int i) {
        h(vVar, i);
    }

    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).process(tVar, interfaceC1890f);
        }
    }

    public final void q(P30.y yVar) {
        e(yVar);
    }

    public final void r(P30.y yVar, int i) {
        n(yVar, i);
    }

    public void s() {
        j();
        l();
    }

    public y40.C1886b t() {
        y40.C1886b c1886b = new y40.C1886b();
        u(c1886b);
        return c1886b;
    }

    public void u(y40.C1886b c1886b) {
        c1886b.a.clear();
        c1886b.a.addAll(this.a);
        c1886b.b.clear();
        c1886b.b.addAll(this.b);
    }
}
