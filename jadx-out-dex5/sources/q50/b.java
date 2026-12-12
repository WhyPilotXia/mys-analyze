package Q50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends org.eclipse.jgit.transport.AbstractC1314a0 {
    public final java.util.zip.CRC32 H;
    public final T50.g0 I;
    public final java.util.Set<Q50.a.b> J;
    public long K;
    public long L;
    public int M;

    public static class a extends e60.N.b {
        public a(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }
    }

    public b(e60.L l, T50.g0 g0Var) {
        super(l, java.nio.channels.Channels.newInputStream(g0Var));
        this.J = new java.util.HashSet();
        this.K = -1L;
        this.I = g0Var;
        l0(false);
        this.H = new java.util.zip.CRC32();
        this.M = g0Var.v1() > 0 ? g0Var.v1() : 65536;
    }

    public void A0(long j) {
        this.K = j;
    }

    public int B0(long j, byte[] bArr, int i, int i2) throws java.io.IOException {
        long j2 = j / this.M;
        byte[] bArrC0 = C0(j2);
        if (bArrC0 == null) {
            return -1;
        }
        int i3 = (int) (j - (j2 * this.M));
        int iMin = java.lang.Math.min(i2, bArrC0.length - i3);
        if (iMin < 1) {
            return -1;
        }
        java.lang.System.arraycopy(bArrC0, i3, bArr, i, iMin);
        return iMin;
    }

    public final byte[] C0(long j) throws java.io.IOException {
        this.I.position(j * this.M);
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(this.M);
        int i = 0;
        while (i < this.M) {
            int i2 = this.I.read(byteBufferAllocate);
            if (i2 == -1) {
                if (i == 0) {
                    return null;
                }
                return java.util.Arrays.copyOf(byteBufferAllocate.array(), i);
            }
            i += i2;
        }
        return byteBufferAllocate.array();
    }

    public void D0(U50.AbstractC0411r0 abstractC0411r0) throws H50.C0248i {
        e60.N n = new e60.N();
        for (int i = 0; i < p(); i++) {
            org.eclipse.jgit.transport.C1320c0 c1320c0O = o(i);
            n.c(new Q50.b.a(c1320c0O));
            long jD = abstractC0411r0.d(c1320c0O);
            if (jD == -1) {
                throw new H50.C0248i(java.text.MessageFormat.format(P50.a.d().t7, java.lang.Integer.valueOf(c1320c0O.U0()), c1320c0O.getName()), H50.C0248i.a.MISSING_OBJ);
            }
            if (jD != c1320c0O.S0()) {
                throw new H50.C0248i(java.text.MessageFormat.format(P50.a.d().l7, c1320c0O.getName()), H50.C0248i.a.MISMATCH_OFFSET);
            }
            try {
                if (abstractC0411r0.n() && ((int) abstractC0411r0.c(c1320c0O)) != c1320c0O.Q0()) {
                    throw new H50.C0248i(java.text.MessageFormat.format(P50.a.d().m7, c1320c0O.getName()), H50.C0248i.a.MISMATCH_CRC);
                }
            } catch (H50.C0260v e) {
                H50.C0248i c0248i = new H50.C0248i(java.text.MessageFormat.format(P50.a.d().q7, c1320c0O.getName()), H50.C0248i.a.MISSING_CRC);
                c0248i.initCause(e);
                throw c0248i;
            }
        }
        java.util.Iterator<U50.AbstractC0411r0.b> it = abstractC0411r0.iterator();
        while (it.hasNext()) {
            U50.AbstractC0411r0.b next = it.next();
            if (!n.o(next.e())) {
                throw new H50.C0248i(java.text.MessageFormat.format(P50.a.d().Tc, next.d()), H50.C0248i.a.UNKNOWN_OBJ);
            }
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public boolean E(int i, byte[] bArr, org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException {
        return false;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void F(long j, long j2, long j3) throws java.io.IOException {
        this.H.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void G(long j, e60.AbstractC0782b abstractC0782b, long j2) throws java.io.IOException {
        this.H.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void H(long j, int i, long j2) throws java.io.IOException {
        this.H.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.f I() throws java.io.IOException {
        org.eclipse.jgit.transport.AbstractC1314a0.f fVar = new org.eclipse.jgit.transport.AbstractC1314a0.f();
        fVar.c((int) this.H.getValue());
        return fVar;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void J() throws java.io.IOException {
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void K(org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException {
        c1320c0.V0((int) this.H.getValue());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void L(org.eclipse.jgit.transport.C1320c0 c1320c0, int i, byte[] bArr) throws java.io.IOException {
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void M(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException {
        this.H.update(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void N(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException {
        this.H.update(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void O(byte[] bArr) throws java.io.IOException {
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void P(long j) throws java.io.IOException {
        long j2 = this.K;
        if (j2 >= 0) {
            n0(j2);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void Q(byte[] bArr, int i, int i2) throws java.io.IOException {
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public int W(byte[] bArr, int i, int i2) throws java.io.IOException {
        int iB0 = B0(this.L, bArr, i, i2);
        if (iB0 > 0) {
            this.L += iB0;
        }
        return iB0;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public boolean d(int i) {
        return i == ((int) this.H.getValue());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.d h0(org.eclipse.jgit.transport.AbstractC1314a0.f fVar, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.H.reset();
        this.L = fVar.b();
        return Y(dVar);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.d i0(org.eclipse.jgit.transport.C1320c0 c1320c0, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.H.reset();
        this.L = c1320c0.S0();
        return Y(dVar);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void x0(e60.AbstractC0782b abstractC0782b, int i, byte[] bArr) {
        try {
            super.x0(abstractC0782b, i, bArr);
        } catch (H50.C0247h e) {
            this.J.add(new Q50.a.b(abstractC0782b.a0(), i, e.a()));
        }
    }

    public java.util.Set<Q50.a.b> z0() {
        return this.J;
    }
}
