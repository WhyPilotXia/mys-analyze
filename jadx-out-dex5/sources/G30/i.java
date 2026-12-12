package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i extends G30.k {
    public static final java.util.Comparator<G30.i> i = java.util.Comparator.comparingInt(new java.util.function.ToIntFunction() { // from class: G30.g
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(java.lang.Object obj) {
            return ((G30.i) obj).c;
        }
    });
    public final int c;
    public final java.util.List<G30.j> d = new java.util.ArrayList();
    public final java.nio.ByteOrder e;
    public G30.i f;
    public z30.C1924a g;
    public z30.h h;

    public i(int i2, java.nio.ByteOrder byteOrder) {
        this.c = i2;
        this.e = byteOrder;
    }

    public static /* synthetic */ int Y(G30.j jVar, G30.j jVar2) {
        int i2 = jVar.a;
        int i3 = jVar2.a;
        return i2 != i3 ? i2 - i3 : jVar.d() - jVar2.d();
    }

    public void A(F30.v vVar, int i2) throws Z20.i {
        if (vVar.d == 1) {
            Q(new G30.j(vVar.b, vVar, C30.a.l, 1, vVar.f(this.e, i2)));
        } else {
            throw new Z20.i("Tag expects " + vVar.d + " value(s), not 1");
        }
    }

    public void B(F30.w wVar, int... iArr) throws Z20.i {
        int i2 = wVar.d;
        if (i2 <= 0 || i2 == iArr.length) {
            Q(new G30.j(wVar.b, wVar, C30.a.l, iArr.length, wVar.f(this.e, iArr)));
            return;
        }
        throw new Z20.i("Tag expects " + wVar.d + " value(s), not " + iArr.length);
    }

    public void C(F30.x xVar, b30.m mVar) throws Z20.i {
        if (xVar.d == 1) {
            Q(new G30.j(xVar.b, xVar, C30.a.m, 1, xVar.f(this.e, mVar)));
        } else {
            throw new Z20.i("Tag expects " + xVar.d + " value(s), not 1");
        }
    }

    public void D(F30.y yVar, b30.m... mVarArr) throws Z20.i {
        int i2 = yVar.d;
        if (i2 <= 0 || i2 == mVarArr.length) {
            Q(new G30.j(yVar.b, yVar, C30.a.m, mVarArr.length, yVar.f(this.e, mVarArr)));
            return;
        }
        throw new Z20.i("Tag expects " + yVar.d + " value(s), not " + mVarArr.length);
    }

    public void E(F30.z zVar, short s) throws Z20.i {
        if (zVar.d == 1) {
            Q(new G30.j(zVar.b, zVar, C30.a.k, 1, zVar.f(this.e, s)));
        } else {
            throw new Z20.i("Tag expects " + zVar.d + " value(s), not 1");
        }
    }

    public void F(F30.A a, short... sArr) throws Z20.i {
        int i2 = a.d;
        if (i2 <= 0 || i2 == sArr.length) {
            Q(new G30.j(a.b, a, C30.a.k, sArr.length, a.f(this.e, sArr)));
            return;
        }
        throw new Z20.i("Tag expects " + a.d + " value(s), not " + sArr.length);
    }

    public void G(F30.B b, short s) throws Z20.i {
        if (b.d == 1) {
            Q(new G30.j(b.b, b, C30.a.f, 1, b.f(this.e, s)));
        } else {
            throw new Z20.i("Tag expects " + b.d + " value(s), not 1");
        }
    }

    public void H(F30.C c, int... iArr) throws Z20.i {
        int i2 = c.d;
        if (i2 <= 0 || i2 == iArr.length) {
            Q(new G30.j(c.b, c, C30.a.g, iArr.length, c.f(this.e, iArr)));
            return;
        }
        throw new Z20.i("Tag expects " + c.d + " value(s), not " + iArr.length);
    }

    public void I(F30.C c, short... sArr) throws Z20.i {
        int i2 = c.d;
        if (i2 <= 0 || i2 == sArr.length) {
            Q(new G30.j(c.b, c, C30.a.f, sArr.length, c.g(this.e, sArr)));
            return;
        }
        throw new Z20.i("Tag expects " + c.d + " value(s), not " + sArr.length);
    }

    public void J(F30.D d, int... iArr) throws Z20.i {
        int i2 = d.d;
        if (i2 <= 0 || i2 == iArr.length) {
            Q(new G30.j(d.b, d, C30.a.g, iArr.length, d.f(this.e, iArr)));
            return;
        }
        throw new Z20.i("Tag expects " + d.d + " value(s), not " + iArr.length);
    }

    public void K(F30.D d, b30.m... mVarArr) throws Z20.i {
        int i2 = d.d;
        if (i2 <= 0 || i2 == mVarArr.length) {
            Q(new G30.j(d.b, d, C30.a.h, mVarArr.length, d.g(this.e, mVarArr)));
            return;
        }
        throw new Z20.i("Tag expects " + d.d + " value(s), not " + mVarArr.length);
    }

    public void L(F30.D d, short... sArr) throws Z20.i {
        int i2 = d.d;
        if (i2 <= 0 || i2 == sArr.length) {
            Q(new G30.j(d.b, d, C30.a.f, sArr.length, d.h(this.e, sArr)));
            return;
        }
        throw new Z20.i("Tag expects " + d.d + " value(s), not " + sArr.length);
    }

    public void M(F30.E e, b30.m... mVarArr) throws Z20.i {
        int i2 = e.d;
        if (i2 <= 0 || i2 == mVarArr.length) {
            Q(new G30.j(e.b, e, C30.a.h, mVarArr.length, e.f(this.e, mVarArr)));
            return;
        }
        throw new Z20.i("Tag expects " + e.d + " value(s), not " + mVarArr.length);
    }

    public void N(F30.E e, short... sArr) throws Z20.i {
        int i2 = e.d;
        if (i2 <= 0 || i2 == sArr.length) {
            Q(new G30.j(e.b, e, C30.a.f, sArr.length, e.g(this.e, sArr)));
            return;
        }
        throw new Z20.i("Tag expects " + e.d + " value(s), not " + sArr.length);
    }

    public void O(F30.F f, short... sArr) throws Z20.i {
        int i2 = f.d;
        if (i2 <= 0 || i2 == sArr.length) {
            Q(new G30.j(f.b, f, C30.a.f, sArr.length, f.f(this.e, sArr)));
            return;
        }
        throw new Z20.i("Tag expects " + f.d + " value(s), not " + sArr.length);
    }

    public void P(F30.K k, java.lang.String str) throws Z20.i {
        C30.c cVar = C30.a.d;
        byte[] bArrA = k.a(cVar, str, this.e);
        Q(new G30.j(k.b, k, cVar, bArrA.length, bArrA));
    }

    public void Q(G30.j jVar) {
        this.d.add(jVar);
    }

    public java.lang.String R() {
        return z30.C1926c.e(this.c);
    }

    public G30.j S(int i2) {
        for (G30.j jVar : this.d) {
            if (jVar.a == i2) {
                return jVar;
            }
        }
        return null;
    }

    public G30.j T(F30.C0229a c0229a) {
        return S(c0229a.b);
    }

    public java.util.List<G30.j> U() {
        return new java.util.ArrayList(this.d);
    }

    public java.util.List<G30.k> V(G30.m mVar) throws Z20.i {
        G30.j jVar;
        F30.o oVar = A30.v.Y1;
        c0(oVar);
        F30.o oVar2 = A30.v.Z1;
        c0(oVar2);
        G30.a aVar = null;
        if (this.g != null) {
            C30.f fVar = C30.a.g;
            jVar = new G30.j(oVar, fVar, 1, new byte[4]);
            Q(jVar);
            Q(new G30.j(oVar2, fVar, 1, fVar.f(java.lang.Integer.valueOf(this.g.b), mVar.a)));
        } else {
            jVar = null;
        }
        F30.C0229a c0229a = A30.v.x0;
        c0(c0229a);
        F30.C c = A30.v.J0;
        c0(c);
        F30.q qVar = A30.v.z1;
        c0(qVar);
        F30.C c2 = A30.v.A1;
        c0(c2);
        z30.h hVar = this.h;
        if (hVar != null) {
            if (!hVar.e()) {
                c0229a = qVar;
                c = c2;
            }
            z30.e.a[] aVarArrD = this.h.d();
            int length = aVarArrD.length;
            int[] iArr = new int[length];
            int length2 = aVarArrD.length;
            int[] iArr2 = new int[length2];
            for (int i2 = 0; i2 < aVarArrD.length; i2++) {
                iArr2[i2] = aVarArrD[i2].b;
            }
            C30.f fVar2 = C30.a.g;
            G30.j jVar2 = new G30.j(c0229a, fVar2, length, fVar2.f(iArr, mVar.a));
            Q(jVar2);
            Q(new G30.j(c, fVar2, length2, fVar2.f(iArr2, mVar.a)));
            aVar = new G30.a(aVarArrD, iArr, jVar2);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(this);
        g0();
        for (G30.j jVar3 : this.d) {
            if (!jVar3.e()) {
                arrayList.add(jVar3.c());
            }
        }
        if (aVar != null) {
            java.util.Collections.addAll(arrayList, aVar.c);
            mVar.b(aVar);
        }
        z30.C1924a c1924a = this.g;
        if (c1924a != null) {
            G30.k.a aVar2 = new G30.k.a("JPEG image data", c1924a.d());
            arrayList.add(aVar2);
            mVar.a(aVar2, jVar);
        }
        return arrayList;
    }

    public z30.C1924a W() {
        return this.g;
    }

    public z30.h X() {
        return this.h;
    }

    @Override // G30.k
    public java.lang.String a() {
        return "Directory: " + A30.s.getExifDirectoryType(this.c).name + " (" + this.c + ")";
    }

    public void a0(int i2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (G30.j jVar : this.d) {
            if (jVar.a == i2) {
                arrayList.add(jVar);
            }
        }
        this.d.removeAll(arrayList);
    }

    @Override // G30.k
    public int b() {
        return (this.d.size() * 12) + 6;
    }

    public void b0(F30.C0229a c0229a) {
        a0(c0229a.b);
    }

    public final void c0(F30.C0229a c0229a) {
        G30.j jVarT = T(c0229a);
        if (jVarT != null) {
            this.d.remove(jVarT);
        }
    }

    public void d0(z30.C1924a c1924a) {
        this.g = c1924a;
    }

    @Override // G30.k
    public void e(b30.e eVar) throws Z20.i, java.io.IOException {
        eVar.d(this.d.size());
        java.util.Iterator<G30.j> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().i(eVar);
        }
        G30.i iVar = this.f;
        long jC = iVar != null ? iVar.c() : 0L;
        if (jC == -1) {
            eVar.f(0);
        } else {
            eVar.f((int) jC);
        }
    }

    public void e0(G30.i iVar) {
        this.f = iVar;
    }

    public void f0(z30.h hVar) {
        this.h = hVar;
    }

    public void g0() {
        this.d.sort(new java.util.Comparator() { // from class: G30.h
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return G30.i.Y((G30.j) obj, (G30.j) obj2);
            }
        });
    }

    public void h(F30.C0231c c0231c, java.lang.String... strArr) throws Z20.i {
        byte[] bArrF = c0231c.f(this.e, strArr);
        int i2 = c0231c.d;
        if (i2 <= 0 || i2 == bArrF.length) {
            Q(new G30.j(c0231c.b, c0231c, C30.a.e, bArrF.length, bArrF));
            return;
        }
        throw new Z20.i("Tag expects " + c0231c.d + " byte(s), not " + strArr.length);
    }

    public void i(F30.C0232d c0232d, java.lang.String... strArr) throws Z20.i {
        C30.b bVar = C30.a.e;
        byte[] bArrA = c0232d.a(bVar, strArr, this.e);
        int i2 = c0232d.d;
        if (i2 <= 0 || i2 == bArrA.length) {
            Q(new G30.j(c0232d.b, c0232d, bVar, bArrA.length, bArrA));
            return;
        }
        throw new Z20.i("Tag expects " + c0232d.d + " byte(s), not " + strArr.length);
    }

    public void j(F30.C0233e c0233e, b30.m... mVarArr) throws Z20.i {
        int i2 = c0233e.d;
        if (i2 <= 0 || i2 == mVarArr.length) {
            C30.g gVar = C30.a.h;
            byte[] bArrA = c0233e.a(gVar, mVarArr, this.e);
            Q(new G30.j(c0233e.b, c0233e, gVar, bArrA.length, bArrA));
        } else {
            throw new Z20.i("Tag expects " + c0233e.d + " value(s), not " + mVarArr.length);
        }
    }

    public void k(F30.C0233e c0233e, java.lang.String... strArr) throws Z20.i {
        C30.b bVar = C30.a.e;
        byte[] bArrA = c0233e.a(bVar, strArr, this.e);
        int i2 = c0233e.d;
        if (i2 <= 0 || i2 == bArrA.length) {
            Q(new G30.j(c0233e.b, c0233e, bVar, bArrA.length, bArrA));
            return;
        }
        throw new Z20.i("Tag expects " + c0233e.d + " byte(s), not " + strArr.length);
    }

    public void l(F30.C0234f c0234f, byte b) throws Z20.i {
        if (c0234f.d == 1) {
            byte[] bArrF = c0234f.f(this.e, b);
            Q(new G30.j(c0234f.b, c0234f, C30.a.d, bArrF.length, bArrF));
        } else {
            throw new Z20.i("Tag expects " + c0234f.d + " value(s), not 1");
        }
    }

    public void m(F30.C0235g c0235g, byte... bArr) throws Z20.i {
        int i2 = c0235g.d;
        if (i2 <= 0 || i2 == bArr.length) {
            Q(new G30.j(c0235g.b, c0235g, C30.a.d, bArr.length, c0235g.f(this.e, bArr)));
            return;
        }
        throw new Z20.i("Tag expects " + c0235g.d + " value(s), not " + bArr.length);
    }

    public void n(F30.C0235g c0235g, short... sArr) throws Z20.i {
        int i2 = c0235g.d;
        if (i2 <= 0 || i2 == sArr.length) {
            Q(new G30.j(c0235g.b, c0235g, C30.a.f, sArr.length, c0235g.g(this.e, sArr)));
            return;
        }
        throw new Z20.i("Tag expects " + c0235g.d + " value(s), not " + sArr.length);
    }

    public void o(F30.C0236h c0236h, byte... bArr) throws Z20.i {
        int i2 = c0236h.d;
        if (i2 <= 0 || i2 == bArr.length) {
            Q(new G30.j(c0236h.b, c0236h, C30.a.d, bArr.length, c0236h.f(this.e, bArr)));
            return;
        }
        throw new Z20.i("Tag expects " + c0236h.d + " value(s), not " + bArr.length);
    }

    public void p(F30.C0238j c0238j, double d) throws Z20.i {
        if (c0238j.d == 1) {
            Q(new G30.j(c0238j.b, c0238j, C30.a.o, 1, c0238j.f(this.e, d)));
        } else {
            throw new Z20.i("Tag expects " + c0238j.d + " value(s), not 1");
        }
    }

    public void q(F30.C0239k c0239k, double... dArr) throws Z20.i {
        int i2 = c0239k.d;
        if (i2 <= 0 || i2 == dArr.length) {
            Q(new G30.j(c0239k.b, c0239k, C30.a.o, dArr.length, c0239k.f(this.e, dArr)));
            return;
        }
        throw new Z20.i("Tag expects " + c0239k.d + " value(s), not " + dArr.length);
    }

    public void r(F30.l lVar, float f) throws Z20.i {
        if (lVar.d == 1) {
            Q(new G30.j(lVar.b, lVar, C30.a.n, 1, lVar.f(this.e, f)));
        } else {
            throw new Z20.i("Tag expects " + lVar.d + " value(s), not 1");
        }
    }

    public void s(F30.m mVar, float... fArr) throws Z20.i {
        int i2 = mVar.d;
        if (i2 <= 0 || i2 == fArr.length) {
            Q(new G30.j(mVar.b, mVar, C30.a.n, fArr.length, mVar.f(this.e, fArr)));
            return;
        }
        throw new Z20.i("Tag expects " + mVar.d + " value(s), not " + fArr.length);
    }

    public void t(F30.n nVar, java.lang.String str) throws Z20.i {
        byte[] bArrA = nVar.a(C30.a.j, str, this.e);
        Q(new G30.j(nVar.b, nVar, nVar.c.get(0), bArrA.length, bArrA));
    }

    public void u(F30.o oVar, int i2) throws Z20.i {
        if (oVar.d == 1) {
            Q(new G30.j(oVar.b, oVar, C30.a.g, 1, oVar.f(this.e, i2)));
        } else {
            throw new Z20.i("Tag expects " + oVar.d + " value(s), not 1");
        }
    }

    public void v(F30.q qVar, int... iArr) throws Z20.i {
        int i2 = qVar.d;
        if (i2 <= 0 || i2 == iArr.length) {
            Q(new G30.j(qVar.b, qVar, C30.a.g, iArr.length, qVar.f(this.e, iArr)));
            return;
        }
        throw new Z20.i("Tag expects " + qVar.d + " value(s), not " + iArr.length);
    }

    public void w(F30.r rVar, b30.m mVar) throws Z20.i {
        if (rVar.d == 1) {
            Q(new G30.j(rVar.b, rVar, C30.a.h, 1, rVar.f(this.e, mVar)));
        } else {
            throw new Z20.i("Tag expects " + rVar.d + " value(s), not 1");
        }
    }

    public void x(F30.s sVar, b30.m... mVarArr) throws Z20.i {
        int i2 = sVar.d;
        if (i2 <= 0 || i2 == mVarArr.length) {
            Q(new G30.j(sVar.b, sVar, C30.a.h, mVarArr.length, sVar.f(this.e, mVarArr)));
            return;
        }
        throw new Z20.i("Tag expects " + sVar.d + " value(s), not " + mVarArr.length);
    }

    public void y(F30.t tVar, byte b) throws Z20.i {
        if (tVar.d == 1) {
            Q(new G30.j(tVar.b, tVar, C30.a.i, 1, tVar.f(this.e, b)));
        } else {
            throw new Z20.i("Tag expects " + tVar.d + " value(s), not 1");
        }
    }

    public void z(F30.u uVar, byte... bArr) throws Z20.i {
        int i2 = uVar.d;
        if (i2 <= 0 || i2 == bArr.length) {
            Q(new G30.j(uVar.b, uVar, C30.a.i, bArr.length, uVar.f(this.e, bArr)));
            return;
        }
        throw new Z20.i("Tag expects " + uVar.d + " value(s), not " + bArr.length);
    }
}
