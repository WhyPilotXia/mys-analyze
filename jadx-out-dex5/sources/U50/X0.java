package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class X0 extends e60.V implements W50.o {
    public final byte[] c;
    public java.util.zip.Inflater d;
    public U50.AbstractC0387f e;
    public U50.C0393i f;

    @A50.b
    public final e60.T g;
    public final U50.AbstractC0395j h;

    public X0(U50.AbstractC0395j abstractC0395j) {
        this.c = new byte[20];
        this.h = abstractC0395j;
        this.g = null;
        this.a = U50.R0.p();
    }

    private void M0() {
        java.util.zip.Inflater inflater = this.d;
        if (inflater == null) {
            this.d = e60.H.a();
        } else {
            inflater.reset();
        }
    }

    @Override // e60.V
    public boolean B(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return this.h.d(abstractC0782b);
    }

    @Override // W50.o
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public U50.C0382c0 d(e60.AbstractC0782b abstractC0782b, int i) {
        return new U50.C0382c0(abstractC0782b, i);
    }

    public void I0(U50.C0408p0 c0408p0, long j) throws java.io.IOException {
        U50.AbstractC0387f abstractC0387f = this.e;
        if (abstractC0387f == null || !abstractC0387f.a(c0408p0, j)) {
            this.e = null;
            this.e = U50.R0.l(c0408p0, j);
        }
    }

    @Override // e60.V
    public e60.V Q() {
        return new U50.X0(this.h);
    }

    public U50.C0383d R0(U50.C0408p0 c0408p0, long j, long j2) throws java.io.IOException {
        I0(c0408p0, j);
        U50.AbstractC0387f abstractC0387f = this.e;
        if ((abstractC0387f instanceof U50.C0383d) && abstractC0387f.a(c0408p0, j + (j2 - 1))) {
            return (U50.C0383d) this.e;
        }
        return null;
    }

    @Override // e60.V
    public e60.U X(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        e60.U uT = this.h.t(this, abstractC0782b);
        if (uT == null) {
            if (i == -1) {
                throw new H50.C0260v(abstractC0782b.e(), P50.a.d().Vc);
            }
            throw new H50.C0260v(abstractC0782b.e(), i);
        }
        if (i == -1 || uT.h() == i) {
            return uT;
        }
        throw new H50.C0253n(abstractC0782b.e(), i);
    }

    @Override // W50.o
    public void a(W50.v vVar, e60.Y y, java.lang.Iterable<W50.p> iterable) throws java.io.IOException {
        java.util.Iterator<W50.p> it = iterable.iterator();
        while (it.hasNext()) {
            this.h.w(vVar, it.next(), this);
            y.update(1);
        }
    }

    @Override // e60.V
    public java.util.Collection<e60.M> a0(e60.C0780a c0780a) throws java.io.IOException {
        if (c0780a.g()) {
            return java.util.Collections.singleton(c0780a.p());
        }
        java.util.HashSet hashSet = new java.util.HashSet(4);
        this.h.v(hashSet, c0780a);
        return hashSet;
    }

    @Override // W50.o
    public java.util.Collection<W50.d> b(e60.InterfaceC0794j.b bVar) throws java.io.IOException {
        for (U50.C0408p0 c0408p0 : this.h.o()) {
            if (bVar.s(c0408p0.y())) {
                return java.util.Collections.singletonList(new U50.C0378a0(java.util.Collections.singletonList(c0408p0)));
            }
        }
        return java.util.Collections.emptyList();
    }

    @Override // W50.o
    public void c(W50.r rVar, W50.d dVar) throws java.io.IOException {
        ((U50.C0378a0) dVar).d(rVar, this);
    }

    @Override // e60.V, java.lang.AutoCloseable
    public void close() {
        this.e = null;
        this.f = null;
        try {
            e60.H.c(this.d);
        } finally {
            this.d = null;
        }
    }

    @Override // W50.o
    public void e(W50.r rVar, java.util.List<W50.p> list) throws java.io.IOException {
        java.util.Iterator<W50.p> it = list.iterator();
        while (it.hasNext()) {
            rVar.r(it.next());
        }
    }

    @Override // W50.o
    public void f(W50.r rVar, W50.p pVar, boolean z) throws java.io.IOException, H50.L {
        U50.C0382c0 c0382c0 = (U50.C0382c0) pVar;
        c0382c0.E.h(rVar, c0382c0, z, this);
    }

    public int m0(U50.C0408p0 c0408p0, long j, byte[] bArr, int i, int i2) throws java.io.IOException {
        long j2 = c0408p0.h;
        int i3 = i2;
        while (i3 > 0 && j < j2) {
            I0(c0408p0, j);
            int iC = this.e.c(j, bArr, i, i3);
            j += iC;
            i += iC;
            i3 -= iC;
        }
        return i2 - i3;
    }

    @Override // e60.V
    public e60.InterfaceC0794j o() throws java.io.IOException {
        java.util.Iterator<U50.C0408p0> it = this.h.o().iterator();
        while (it.hasNext()) {
            U50.AbstractC0394i0 abstractC0394i0Y = it.next().y();
            if (abstractC0394i0Y != null) {
                return new U50.C0381c(abstractC0394i0Y);
            }
        }
        return null;
    }

    public void o0(U50.C0408p0 c0408p0, long j, W50.r rVar) throws java.io.IOException {
        long j2 = j - 32;
        long j3 = 12;
        while (0 < j2) {
            I0(c0408p0, j3);
            U50.AbstractC0387f abstractC0387f = this.e;
            int iMin = (int) java.lang.Math.min(abstractC0387f.f() - ((int) (j3 - abstractC0387f.b)), j2);
            this.e.g(rVar, j3, iMin);
            long j4 = iMin;
            j3 += j4;
            j2 -= j4;
        }
    }

    public U50.C0393i p0() {
        if (this.f == null) {
            this.f = new U50.C0393i();
        }
        return this.f;
    }

    @Override // e60.V
    @A50.b
    public e60.T r() {
        return this.g;
    }

    @Override // e60.V
    public long s(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        long jN = this.h.n(this, abstractC0782b);
        if (jN >= 0) {
            return jN;
        }
        if (i == -1) {
            throw new H50.C0260v(abstractC0782b.e(), P50.a.d().Vc);
        }
        throw new H50.C0260v(abstractC0782b.e(), i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int v0(U50.C0408p0 c0408p0, long j, byte[] bArr, boolean z) throws java.util.zip.DataFormatException, java.io.IOException {
        M0();
        I0(c0408p0, j);
        long jE = j + this.e.e(j, this.d);
        int i = 0;
        while (true) {
            int iInflate = this.d.inflate(bArr, i, bArr.length - i);
            i += iInflate;
            if (this.d.finished() || (z && i == bArr.length)) {
                break;
            }
            if (this.d.needsInput()) {
                I0(c0408p0, jE);
                jE += this.e.e(jE, this.d);
            } else if (iInflate == 0) {
                throw new java.util.zip.DataFormatException();
            }
        }
    }

    public java.util.zip.Inflater w0() {
        M0();
        return this.d;
    }

    @Override // e60.V
    public java.util.Set<e60.M> x() throws java.io.IOException {
        return this.h.p();
    }

    public X0(U50.AbstractC0395j abstractC0395j, @A50.b U50.C0390g0 c0390g0) {
        this.c = new byte[20];
        this.h = abstractC0395j;
        this.g = c0390g0;
        this.a = U50.R0.p();
    }
}
