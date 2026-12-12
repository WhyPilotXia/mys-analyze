package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends b30.i {
    public final z30.C1925b c;

    public static class a extends b30.i implements b30.k.a {
        public final int c;
        public final z30.C1926c d;
        public final java.nio.ByteOrder e;

        public a(java.nio.ByteOrder byteOrder, z30.C1926c c1926c) {
            this.c = c1926c.d;
            this.d = c1926c;
            this.e = byteOrder;
        }

        @Override // b30.i, b30.k
        public java.lang.String a(java.lang.String str) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(str != null ? str : "");
            sb.append(this.d.d());
            sb.append(": ");
            sb.append(k() != null ? " (tiffImageData)" : "");
            sb.append(h() != null ? " (jpegImageData)" : "");
            sb.append(b60.C0535b.h);
            sb.append(super.a(str));
            sb.append(b60.C0535b.h);
            return sb.toString();
        }

        public void e(z30.f fVar) {
            b(new z30.i.c(fVar));
        }

        public z30.f f(F30.C0229a c0229a) throws Z20.h {
            return this.d.g(c0229a);
        }

        public java.util.List<z30.f> g() {
            return this.d.j();
        }

        public z30.C1924a h() {
            return this.d.J();
        }

        public G30.i i(java.nio.ByteOrder byteOrder) throws Z20.i {
            try {
                G30.i iVar = new G30.i(this.c, byteOrder);
                java.util.Iterator<? extends b30.k.a> it = getItems().iterator();
                while (it.hasNext()) {
                    z30.f fVarD = ((z30.i.c) it.next()).d();
                    if (iVar.S(fVarD.u()) == null && !fVarD.v().d()) {
                        F30.C0229a c0229aV = fVarD.v();
                        C30.a aVarL = fVarD.l();
                        byte[] bArrA = c0229aV.a(aVarL, fVarD.x(), byteOrder);
                        G30.j jVar = new G30.j(fVarD.u(), c0229aV, aVarL, bArrA.length / aVarL.c(), bArrA);
                        jVar.g(fVarD.s());
                        iVar.Q(jVar);
                    }
                }
                iVar.f0(k());
                iVar.d0(h());
                return iVar;
            } catch (Z20.h e) {
                throw new Z20.i(e.getMessage(), (java.lang.Throwable) e);
            }
        }

        public java.awt.image.BufferedImage j() throws Z20.h, java.io.IOException {
            return this.d.Q(this.e);
        }

        public z30.h k() {
            return this.d.T();
        }
    }

    public static class b {
        public final java.lang.String a;
        public final java.lang.String b;
        public final b30.m c;
        public final b30.m d;
        public final b30.m e;
        public final b30.m f;
        public final b30.m g;
        public final b30.m h;

        public b(java.lang.String str, java.lang.String str2, b30.m mVar, b30.m mVar2, b30.m mVar3, b30.m mVar4, b30.m mVar5, b30.m mVar6) {
            this.a = str;
            this.b = str2;
            this.c = mVar;
            this.d = mVar2;
            this.e = mVar3;
            this.f = mVar4;
            this.g = mVar5;
            this.h = mVar6;
        }

        public double a() throws Z20.h {
            double dDoubleValue = this.c.doubleValue() + (this.d.doubleValue() / 60.0d) + (this.e.doubleValue() / 3600.0d);
            if (this.a.trim().equalsIgnoreCase("n")) {
                return dDoubleValue;
            }
            if (this.a.trim().equalsIgnoreCase(org.chromium.net.AbstractC1305s.a)) {
                return -dDoubleValue;
            }
            throw new Z20.h("Unknown latitude ref: \"" + this.a + q20.g.g);
        }

        public double b() throws Z20.h {
            double dDoubleValue = this.f.doubleValue() + (this.g.doubleValue() / 60.0d) + (this.h.doubleValue() / 3600.0d);
            if (this.b.trim().equalsIgnoreCase("e")) {
                return dDoubleValue;
            }
            if (this.b.trim().equalsIgnoreCase("w")) {
                return -dDoubleValue;
            }
            throw new Z20.h("Unknown longitude ref: \"" + this.b + q20.g.g);
        }

        public java.lang.String toString() {
            return "[GPS. Latitude: " + this.c.d() + " degrees, " + this.d.d() + " minutes, " + this.e.d() + " seconds " + this.a + ", Longitude: " + this.f.d() + " degrees, " + this.g.d() + " minutes, " + this.h.d() + " seconds " + this.b + ']';
        }
    }

    public static class c extends b30.i.a {
        public final z30.f c;

        public c(z30.f fVar) {
            super(fVar.w(), fVar.y());
            this.c = fVar;
        }

        public z30.f d() {
            return this.c;
        }
    }

    public i(z30.C1925b c1925b) {
        this.c = c1925b;
    }

    public z30.C1926c d(int i) {
        java.util.Iterator<? extends b30.k.a> it = h().iterator();
        while (it.hasNext()) {
            z30.i.a aVar = (z30.i.a) it.next();
            if (aVar.c == i) {
                return aVar.d;
            }
        }
        return null;
    }

    public z30.f e(F30.C0229a c0229a) throws Z20.h {
        return f(c0229a, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z30.f f(F30.C0229a c0229a, boolean z) throws Z20.h {
        z30.f fVarF;
        z30.f fVarF2;
        java.util.Iterator<? extends b30.k.a> it;
        java.lang.Integer numE = z30.u.e(c0229a.b);
        int iIntValue = numE == null ? 0 : numE.intValue();
        java.util.List<? extends b30.k.a> listH = h();
        if (z || c0229a.e != A30.s.EXIF_DIRECTORY_UNKNOWN) {
            java.util.Iterator<? extends b30.k.a> it2 = listH.iterator();
            while (it2.hasNext()) {
                z30.i.a aVar = (z30.i.a) it2.next();
                if (aVar.c == c0229a.e.directoryType && (fVarF2 = aVar.f(c0229a)) != null) {
                    return fVarF2;
                }
            }
            if (!z && iIntValue <= 1) {
                java.util.Iterator<? extends b30.k.a> it3 = listH.iterator();
                while (it3.hasNext()) {
                    z30.i.a aVar2 = (z30.i.a) it3.next();
                    if (c0229a.e.isImageDirectory() && aVar2.c >= 0) {
                        z30.f fVarF3 = aVar2.f(c0229a);
                        if (fVarF3 != null) {
                            return fVarF3;
                        }
                    } else if (!c0229a.e.isImageDirectory() && aVar2.c < 0 && (fVarF = aVar2.f(c0229a)) != null) {
                        return fVarF;
                    }
                }
                it = listH.iterator();
                while (it.hasNext()) {
                    z30.f fVarF4 = ((z30.i.a) it.next()).f(c0229a);
                    if (fVarF4 != null) {
                        return fVarF4;
                    }
                }
            }
        } else {
            it = listH.iterator();
            while (it.hasNext()) {
            }
        }
        return null;
    }

    public java.util.List<z30.f> g() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<? extends b30.k.a> it = h().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((z30.i.a) it.next()).g());
        }
        return arrayList;
    }

    @Override // b30.i, b30.k
    public java.util.List<? extends b30.k.a> getItems() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<? extends b30.k.a> it = super.getItems().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((z30.i.a) it.next()).getItems());
        }
        return arrayList;
    }

    public java.util.List<? extends b30.k.a> h() {
        return super.getItems();
    }

    public java.lang.Object i(F30.C0229a c0229a) throws Z20.h {
        z30.f fVarE = e(c0229a);
        if (fVarE == null) {
            return null;
        }
        return fVarE.x();
    }

    public java.lang.String j(F30.n nVar) throws Z20.h {
        z30.f fVarE = e(nVar);
        if (fVarE == null) {
            return null;
        }
        return nVar.c(fVarE);
    }

    public java.lang.String k(F30.K k) throws Z20.h {
        z30.f fVarE = e(k);
        if (fVarE == null) {
            return null;
        }
        return k.c(fVarE);
    }

    public byte[] l(F30.C0234f c0234f) throws Z20.h {
        z30.f fVarE = e(c0234f);
        if (fVarE != null && c0234f.c.contains(fVarE.l())) {
            return fVarE.d();
        }
        return null;
    }

    public byte[] m(F30.u uVar) throws Z20.h {
        z30.f fVarE = e(uVar);
        if (fVarE != null && uVar.c.contains(fVarE.l())) {
            return fVarE.d();
        }
        return null;
    }

    public double[] n(F30.C0239k c0239k) throws Z20.h {
        z30.f fVarE = e(c0239k);
        if (fVarE == null || !c0239k.c.contains(fVarE.l())) {
            return null;
        }
        return c0239k.g(fVarE.e(), fVarE.d());
    }

    public float[] o(F30.m mVar) throws Z20.h {
        z30.f fVarE = e(mVar);
        if (fVarE == null || !mVar.c.contains(fVarE.l())) {
            return null;
        }
        return mVar.g(fVarE.e(), fVarE.d());
    }

    public int[] p(F30.q qVar) throws Z20.h {
        z30.f fVarE = e(qVar);
        if (fVarE == null || !qVar.c.contains(fVarE.l())) {
            return null;
        }
        return qVar.g(fVarE.e(), fVarE.d());
    }

    public int[] q(F30.w wVar) throws Z20.h {
        z30.f fVarE = e(wVar);
        if (fVarE == null || !wVar.c.contains(fVarE.l())) {
            return null;
        }
        return wVar.g(fVarE.e(), fVarE.d());
    }

    public b30.m[] r(F30.s sVar) throws Z20.h {
        z30.f fVarE = e(sVar);
        if (fVarE == null || !sVar.c.contains(fVarE.l())) {
            return null;
        }
        return sVar.g(fVarE.e(), fVarE.d());
    }

    public b30.m[] s(F30.y yVar) throws Z20.h {
        z30.f fVarE = e(yVar);
        if (fVarE == null || !yVar.c.contains(fVarE.l())) {
            return null;
        }
        return yVar.g(fVarE.e(), fVarE.d());
    }

    public java.lang.String[] t(F30.C0231c c0231c) throws Z20.h {
        z30.f fVarE = e(c0231c);
        if (fVarE == null || !c0231c.c.contains(fVarE.l())) {
            return null;
        }
        return c0231c.g(fVarE.e(), fVarE.d());
    }

    public short[] u(F30.A a2) throws Z20.h {
        z30.f fVarE = e(a2);
        if (fVarE == null || !a2.c.contains(fVarE.l())) {
            return null;
        }
        return a2.g(fVarE.e(), fVarE.d());
    }

    public short[] v(F30.F f) throws Z20.h {
        z30.f fVarE = e(f);
        if (fVarE == null || !f.c.contains(fVarE.l())) {
            return null;
        }
        return f.g(fVarE.e(), fVarE.d());
    }

    public z30.i.b w() throws Z20.h {
        z30.C1926c c1926cD = d(-3);
        if (c1926cD == null) {
            return null;
        }
        z30.f fVarG = c1926cD.g(A30.i.c);
        z30.f fVarG2 = c1926cD.g(A30.i.f);
        z30.f fVarG3 = c1926cD.g(A30.i.g);
        z30.f fVarG4 = c1926cD.g(A30.i.j);
        if (fVarG == null || fVarG2 == null || fVarG3 == null || fVarG4 == null) {
            return null;
        }
        java.lang.String strT = fVarG.t();
        b30.m[] mVarArr = (b30.m[]) fVarG2.x();
        java.lang.String strT2 = fVarG3.t();
        b30.m[] mVarArr2 = (b30.m[]) fVarG4.x();
        if (mVarArr.length == 3 && mVarArr2.length == 3) {
            return new z30.i.b(strT, strT2, mVarArr[0], mVarArr[1], mVarArr[2], mVarArr2[0], mVarArr2[1], mVarArr2[2]);
        }
        throw new Z20.h("Expected three values for latitude and longitude.");
    }

    public G30.l x() throws Z20.i {
        java.nio.ByteOrder byteOrder = this.c.a.d;
        G30.l lVar = new G30.l(byteOrder);
        java.util.Iterator<? extends b30.k.a> it = h().iterator();
        while (it.hasNext()) {
            z30.i.a aVar = (z30.i.a) it.next();
            if (lVar.g(aVar.c) == null) {
                lVar.a(aVar.i(byteOrder));
            }
        }
        return lVar;
    }
}
