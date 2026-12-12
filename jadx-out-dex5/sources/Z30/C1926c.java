package z30;

/* renamed from: z30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1926c extends z30.e {
    public final int d;
    public final java.util.List<z30.f> e;
    public final long f;
    public z30.h g;
    public z30.C1924a h;
    public final java.nio.ByteOrder i;

    /* renamed from: z30.c$a */
    public static final class a extends z30.e {
        public a(long j, int i) {
            super(j, i);
        }

        @Override // z30.e
        public java.lang.String b() {
            return "ImageDataElement";
        }
    }

    public C1926c(int i, java.util.List<z30.f> list, long j, long j2, java.nio.ByteOrder byteOrder) {
        super(j, (list.size() * 12) + 6);
        this.d = i;
        this.e = java.util.Collections.unmodifiableList(list);
        this.f = j2;
        this.i = byteOrder;
    }

    public static java.lang.String e(int i) {
        switch (i) {
            case -4:
                return "Interoperability";
            case -3:
                return "Gps";
            case -2:
                return "Exif";
            case -1:
                return "Unknown";
            case 0:
                return "Root";
            case 1:
                return "Sub";
            case 2:
                return "Thumbnail";
            default:
                return "Bad Type";
        }
    }

    public float[] A(F30.m mVar, boolean z) throws Z20.h {
        z30.f fVarG = g(mVar);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + mVar.a + "\" is missing");
        }
        if (mVar.c.contains(fVarG.l())) {
            return mVar.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + mVar.a + "\" has incorrect type " + fVarG.l().b());
    }

    public int[] B(F30.q qVar, boolean z) throws Z20.h {
        z30.f fVarG = g(qVar);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + qVar.a + "\" is missing");
        }
        if (qVar.c.contains(fVarG.l())) {
            return qVar.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + qVar.a + "\" has incorrect type " + fVarG.l().b());
    }

    public int[] C(F30.w wVar, boolean z) throws Z20.h {
        z30.f fVarG = g(wVar);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + wVar.a + "\" is missing");
        }
        if (wVar.c.contains(fVarG.l())) {
            return wVar.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + wVar.a + "\" has incorrect type " + fVarG.l().b());
    }

    public int[] D(F30.C c, boolean z) throws Z20.h {
        z30.f fVarG = g(c);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + c.a + "\" is missing");
        }
        if (c.c.contains(fVarG.l())) {
            byte[] bArrD = fVarG.d();
            return fVarG.l() == C30.a.f ? b30.g.R(bArrD, fVarG.e()) : b30.g.F(bArrD, fVarG.e());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + c.a + "\" has incorrect type " + fVarG.l().b());
    }

    public b30.m[] E(F30.s sVar, boolean z) throws Z20.h {
        z30.f fVarG = g(sVar);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + sVar.a + "\" is missing");
        }
        if (sVar.c.contains(fVarG.l())) {
            return sVar.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + sVar.a + "\" has incorrect type " + fVarG.l().b());
    }

    public b30.m[] F(F30.y yVar, boolean z) throws Z20.h {
        z30.f fVarG = g(yVar);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + yVar.a + "\" is missing");
        }
        if (yVar.c.contains(fVarG.l())) {
            return yVar.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + yVar.a + "\" has incorrect type " + fVarG.l().b());
    }

    public java.lang.String[] G(F30.C0231c c0231c, boolean z) throws Z20.h {
        z30.f fVarG = g(c0231c);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + c0231c.a + "\" is missing");
        }
        if (c0231c.c.contains(fVarG.l())) {
            return c0231c.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + c0231c.a + "\" has incorrect type " + fVarG.l().b());
    }

    public short[] H(F30.A a2, boolean z) throws Z20.h {
        z30.f fVarG = g(a2);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + a2.a + "\" is missing");
        }
        if (a2.c.contains(fVarG.l())) {
            return a2.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + a2.a + "\" has incorrect type " + fVarG.l().b());
    }

    public short[] I(F30.F f, boolean z) throws Z20.h {
        z30.f fVarG = g(f);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + f.a + "\" is missing");
        }
        if (f.c.contains(fVarG.l())) {
            return f.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + f.a + "\" has incorrect type " + fVarG.l().b());
    }

    public z30.C1924a J() {
        return this.h;
    }

    public z30.C1926c.a K() throws Z20.h {
        z30.f fVarG = g(A30.v.Y1);
        z30.f fVarG2 = g(A30.v.Z1);
        if (fVarG == null || fVarG2 == null) {
            throw new Z20.h("Couldn't find image data.");
        }
        return new z30.C1926c.a(fVarG.n()[0], fVarG2.n()[0]);
    }

    public z30.l L(z30.k kVar) throws Z20.h, java.io.IOException {
        return new z30.j().g1(this, this.i, kVar);
    }

    public final java.util.List<z30.C1926c.a> M(z30.f fVar, z30.f fVar2) throws Z20.h {
        int[] iArrN = fVar.n();
        int[] iArrN2 = fVar2.n();
        if (iArrN.length == iArrN2.length) {
            java.util.ArrayList arrayList = new java.util.ArrayList(iArrN.length);
            for (int i = 0; i < iArrN.length; i++) {
                arrayList.add(new z30.C1926c.a(iArrN[i], iArrN2[i]));
            }
            return arrayList;
        }
        throw new Z20.h("offsets.length(" + iArrN.length + ") != byteCounts.length(" + iArrN2.length + ")");
    }

    public int N(F30.C c) throws Z20.h {
        int[] iArrD = D(c, true);
        if (iArrD.length == 1) {
            return iArrD[0];
        }
        throw new Z20.h("Field \"" + c.a + "\" has incorrect length " + iArrD.length);
    }

    public java.lang.String O(F30.C0231c c0231c) throws Z20.h {
        java.lang.String[] strArrG = G(c0231c, true);
        if (strArrG.length == 1) {
            return strArrG[0];
        }
        throw new Z20.h("Field \"" + c0231c.a + "\" has incorrect length " + strArrG.length);
    }

    public java.awt.image.BufferedImage P() throws Z20.h, java.io.IOException {
        if (this.g == null) {
            return null;
        }
        return new z30.j().Z0(this, this.i, null);
    }

    public java.awt.image.BufferedImage Q(java.nio.ByteOrder byteOrder) throws Z20.h, java.io.IOException {
        return R(byteOrder, new z30.k());
    }

    public java.awt.image.BufferedImage R(java.nio.ByteOrder byteOrder, z30.k kVar) throws Z20.h, java.io.IOException {
        if (this.g == null) {
            return null;
        }
        return new z30.j().Z0(this, byteOrder, kVar);
    }

    public java.awt.image.BufferedImage S(z30.k kVar) throws Z20.h, java.io.IOException {
        if (this.g == null) {
            return null;
        }
        return new z30.j().Z0(this, this.i, kVar);
    }

    public z30.h T() {
        return this.g;
    }

    public java.util.List<z30.C1926c.a> U() throws Z20.h {
        z30.f fVarG = g(A30.v.z1);
        z30.f fVarG2 = g(A30.v.A1);
        z30.f fVarG3 = g(A30.v.x0);
        z30.f fVarG4 = g(A30.v.J0);
        if (fVarG != null && fVarG2 != null) {
            return M(fVarG, fVarG2);
        }
        if (fVarG3 == null || fVarG4 == null) {
            throw new Z20.h("Couldn't find image data.");
        }
        return M(fVarG3, fVarG4);
    }

    public boolean V() throws Z20.h {
        return g(A30.v.Y1) != null;
    }

    public boolean W() throws Z20.h {
        short[] sArrI;
        return X() && (sArrI = I(A30.v.L1, false)) != null && sArrI.length > 0 && sArrI[0] == 3;
    }

    public boolean X() throws Z20.h {
        return (g(A30.v.z1) == null && g(A30.v.x0) == null) ? false : true;
    }

    public boolean Y() throws Z20.h {
        short[] sArrI;
        if (!X() || (sArrI = I(A30.v.L1, false)) == null || sArrI.length <= 0) {
            return false;
        }
        short s = sArrI[0];
        return s == 3 || s == 2;
    }

    public boolean Z() throws Z20.h {
        z30.f fVarG = g(A30.v.z1);
        z30.f fVarG2 = g(A30.v.A1);
        z30.f fVarG3 = g(A30.v.x0);
        z30.f fVarG4 = g(A30.v.J0);
        if (fVarG != null && fVarG2 != null) {
            return false;
        }
        if (fVarG3 == null || fVarG4 == null) {
            throw new Z20.h("Couldn't find image data.");
        }
        return true;
    }

    public void a0(z30.C1924a c1924a) {
        this.h = c1924a;
    }

    @Override // z30.e
    public java.lang.String b() {
        long j = this.a + 2;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (z30.f fVar : this.e) {
            sb.append(java.lang.String.format("\t[%d]: %s (%d, 0x%x), %s, %d: %s%n", java.lang.Long.valueOf(j), fVar.v().a, java.lang.Integer.valueOf(fVar.u()), java.lang.Integer.valueOf(fVar.u()), fVar.l().b(), java.lang.Integer.valueOf(fVar.f()), fVar.y()));
            j += 12;
        }
        return sb.toString();
    }

    public void b0(z30.h hVar) {
        this.g = hVar;
    }

    public java.lang.String d() {
        return e(this.d);
    }

    public void f() throws java.io.IOException {
        java.util.Iterator<z30.f> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public z30.f g(F30.C0229a c0229a) throws Z20.h {
        return h(c0229a, false);
    }

    public z30.f h(F30.C0229a c0229a, boolean z) throws Z20.h {
        java.util.List<z30.f> list = this.e;
        if (list == null) {
            return null;
        }
        for (z30.f fVar : list) {
            if (fVar.u() == c0229a.b) {
                return fVar;
            }
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Missing expected field: " + c0229a.b());
    }

    public java.nio.ByteOrder i() {
        return this.i;
    }

    public java.util.List<z30.f> j() {
        return new java.util.ArrayList(this.e);
    }

    public byte k(F30.C0234f c0234f) throws Z20.h {
        z30.f fVarG = g(c0234f);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + c0234f.a + "\" is missing");
        }
        if (!c0234f.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + c0234f.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return fVarG.d()[0];
        }
        throw new Z20.h("Field \"" + c0234f.a + "\" has wrong count " + fVarG.g());
    }

    public byte l(F30.t tVar) throws Z20.h {
        z30.f fVarG = g(tVar);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + tVar.a + "\" is missing");
        }
        if (!tVar.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + tVar.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return fVarG.d()[0];
        }
        throw new Z20.h("Field \"" + tVar.a + "\" has wrong count " + fVarG.g());
    }

    public double m(F30.C0238j c0238j) throws Z20.h {
        z30.f fVarG = g(c0238j);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + c0238j.a + "\" is missing");
        }
        if (!c0238j.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + c0238j.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return c0238j.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + c0238j.a + "\" has wrong count " + fVarG.g());
    }

    public float n(F30.l lVar) throws Z20.h {
        z30.f fVarG = g(lVar);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + lVar.a + "\" is missing");
        }
        if (!lVar.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + lVar.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return lVar.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + lVar.a + "\" has wrong count " + fVarG.g());
    }

    public int o(F30.o oVar) throws Z20.h {
        z30.f fVarG = g(oVar);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + oVar.a + "\" is missing");
        }
        if (!oVar.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + oVar.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return oVar.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + oVar.a + "\" has wrong count " + fVarG.g());
    }

    public int p(F30.v vVar) throws Z20.h {
        z30.f fVarG = g(vVar);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + vVar.a + "\" is missing");
        }
        if (!vVar.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + vVar.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return vVar.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + vVar.a + "\" has wrong count " + fVarG.g());
    }

    public b30.m q(F30.r rVar) throws Z20.h {
        z30.f fVarG = g(rVar);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + rVar.a + "\" is missing");
        }
        if (!rVar.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + rVar.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return rVar.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + rVar.a + "\" has wrong count " + fVarG.g());
    }

    public b30.m r(F30.x xVar) throws Z20.h {
        z30.f fVarG = g(xVar);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + xVar.a + "\" is missing");
        }
        if (!xVar.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + xVar.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return xVar.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + xVar.a + "\" has wrong count " + fVarG.g());
    }

    public java.lang.Object s(F30.C0229a c0229a) throws Z20.h {
        z30.f fVarG = g(c0229a);
        if (fVarG == null) {
            return null;
        }
        return fVarG.x();
    }

    public java.lang.String t(F30.n nVar, boolean z) throws Z20.h {
        z30.f fVarG = g(nVar);
        if (fVarG != null) {
            return nVar.c(fVarG);
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + nVar.a + "\" is missing");
    }

    public java.lang.String u(F30.K k, boolean z) throws Z20.h {
        z30.f fVarG = g(k);
        if (fVarG != null) {
            return k.c(fVarG);
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + k.a + "\" is missing");
    }

    public short v(F30.z zVar) throws Z20.h {
        z30.f fVarG = g(zVar);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + zVar.a + "\" is missing");
        }
        if (!zVar.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + zVar.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return zVar.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + zVar.a + "\" has wrong count " + fVarG.g());
    }

    public short w(F30.B b) throws Z20.h {
        z30.f fVarG = g(b);
        if (fVarG == null) {
            throw new Z20.h("Required field \"" + b.a + "\" is missing");
        }
        if (!b.c.contains(fVarG.l())) {
            throw new Z20.h("Required field \"" + b.a + "\" has incorrect type " + fVarG.l().b());
        }
        if (fVarG.g() == 1) {
            return b.g(fVarG.e(), fVarG.d());
        }
        throw new Z20.h("Field \"" + b.a + "\" has wrong count " + fVarG.g());
    }

    public byte[] x(F30.C0236h c0236h, boolean z) throws Z20.h {
        z30.f fVarG = g(c0236h);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + c0236h.a + "\" is missing");
        }
        if (c0236h.c.contains(fVarG.l())) {
            return fVarG.d();
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + c0236h.a + "\" has incorrect type " + fVarG.l().b());
    }

    public byte[] y(F30.u uVar, boolean z) throws Z20.h {
        z30.f fVarG = g(uVar);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + uVar.a + "\" is missing");
        }
        if (uVar.c.contains(fVarG.l())) {
            return fVarG.d();
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + uVar.a + "\" has incorrect type " + fVarG.l().b());
    }

    public double[] z(F30.C0239k c0239k, boolean z) throws Z20.h {
        z30.f fVarG = g(c0239k);
        if (fVarG == null) {
            if (!z) {
                return null;
            }
            throw new Z20.h("Required field \"" + c0239k.a + "\" is missing");
        }
        if (c0239k.c.contains(fVarG.l())) {
            return c0239k.g(fVarG.e(), fVarG.d());
        }
        if (!z) {
            return null;
        }
        throw new Z20.h("Required field \"" + c0239k.a + "\" has incorrect type " + fVarG.l().b());
    }
}
