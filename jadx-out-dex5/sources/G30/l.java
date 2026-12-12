package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {
    public static final java.lang.String c = java.lang.System.getProperty("line.separator");
    public final java.nio.ByteOrder a;
    public final java.util.List<G30.i> b;

    public l() {
        this(A30.q.a);
    }

    public void a(G30.i iVar) throws Z20.i {
        if (g(iVar.c) != null) {
            throw new Z20.i("Output set already contains a directory of that type.");
        }
        this.b.add(iVar);
    }

    public G30.i b() throws Z20.i {
        G30.i iVar = new G30.i(-2, this.a);
        a(iVar);
        return iVar;
    }

    public G30.i c() throws Z20.i {
        G30.i iVar = new G30.i(-3, this.a);
        a(iVar);
        return iVar;
    }

    public G30.i d() throws Z20.i {
        n();
        G30.i iVar = new G30.i(-4, this.a);
        a(iVar);
        return iVar;
    }

    public G30.i e() throws Z20.i {
        G30.i iVar = new G30.i(0, this.a);
        a(iVar);
        return iVar;
    }

    public void f() {
        L30.a.c(toString());
    }

    public G30.i g(int i) {
        for (G30.i iVar : this.b) {
            if (iVar.c == i) {
                return iVar;
            }
        }
        return null;
    }

    public G30.j h(int i) {
        java.util.Iterator<G30.i> it = this.b.iterator();
        while (it.hasNext()) {
            G30.j jVarS = it.next().S(i);
            if (jVarS != null) {
                return jVarS;
            }
        }
        return null;
    }

    public G30.j i(F30.C0229a c0229a) {
        return h(c0229a.b);
    }

    public java.util.List<G30.i> j() {
        return new java.util.ArrayList(this.b);
    }

    public G30.i k() {
        return g(-2);
    }

    public G30.i l() {
        return g(-3);
    }

    public G30.i m() {
        return g(-4);
    }

    public G30.i n() throws Z20.i {
        p();
        G30.i iVarG = g(-2);
        return iVarG != null ? iVarG : b();
    }

    public G30.i o() throws Z20.i {
        n();
        G30.i iVarG = g(-3);
        return iVarG != null ? iVarG : c();
    }

    public G30.i p() throws Z20.i {
        G30.i iVarG = g(0);
        return iVarG != null ? iVarG : e();
    }

    public java.util.List<G30.k> q(G30.m mVar) throws Z20.i {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<G30.i> it = this.b.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().V(mVar));
        }
        return arrayList;
    }

    public G30.i r() {
        return g(0);
    }

    public void s(int i) {
        java.util.Iterator<G30.i> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a0(i);
        }
    }

    public void t(F30.C0229a c0229a) {
        s(c0229a.b);
    }

    public java.lang.String toString() {
        return v(null);
    }

    public void u(double d, double d2) throws Z20.i {
        G30.i iVarO = o();
        F30.C0236h c0236h = A30.i.a;
        iVarO.b0(c0236h);
        iVarO.o(c0236h, A30.i.a());
        java.lang.String str = d < 0.0d ? "W" : "E";
        double dAbs = java.lang.Math.abs(d);
        java.lang.String str2 = d2 < 0.0d ? "S" : "N";
        double dAbs2 = java.lang.Math.abs(d2);
        F30.C0231c c0231c = A30.i.g;
        iVarO.b0(c0231c);
        iVarO.h(c0231c, str);
        F30.C0231c c0231c2 = A30.i.c;
        iVarO.b0(c0231c2);
        iVarO.h(c0231c2, str2);
        F30.s sVar = A30.i.j;
        iVarO.b0(sVar);
        iVarO.x(sVar, b30.m.e((long) dAbs), b30.m.e((long) r11), b30.m.e((((dAbs % 1.0d) * 60.0d) % 1.0d) * 60.0d));
        F30.s sVar2 = A30.i.f;
        iVarO.b0(sVar2);
        iVarO.x(sVar2, b30.m.e((long) dAbs2), b30.m.e((long) r13), b30.m.e((((dAbs2 % 1.0d) * 60.0d) % 1.0d) * 60.0d));
    }

    public java.lang.String v(java.lang.String str) {
        if (str == null) {
            str = "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(39);
        sb.append(str);
        sb.append("TiffOutputSet {");
        java.lang.String str2 = c;
        sb.append(str2);
        sb.append(str);
        sb.append("byteOrder: ");
        sb.append(this.a);
        sb.append(str2);
        for (int i = 0; i < this.b.size(); i++) {
            G30.i iVar = this.b.get(i);
            sb.append(java.lang.String.format("%s\tdirectory %d: %s (%d)%n", str, java.lang.Integer.valueOf(i), iVar.R(), java.lang.Integer.valueOf(iVar.c)));
            for (G30.j jVar : iVar.U()) {
                sb.append(str);
                sb.append("\t\tfield ");
                sb.append(i);
                sb.append(": ");
                sb.append(jVar.b);
                sb.append(c);
            }
        }
        sb.append(str);
        sb.append(org.slf4j.helpers.i.b);
        sb.append(c);
        return sb.toString();
    }

    public l(java.nio.ByteOrder byteOrder) {
        this.b = new java.util.ArrayList();
        this.a = byteOrder;
    }
}
