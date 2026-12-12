package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H extends org.eclipse.jgit.transport.AbstractC1314a0 {
    public final T50.AbstractC0348p H;
    public final T50.C0346n I;
    public final java.util.zip.CRC32 J;
    public final java.security.MessageDigest K;
    public int L;
    public long M;
    public byte[] N;
    public java.util.zip.Deflater O;
    public boolean P;
    public T50.B Q;
    public T50.b0 R;
    public U50.AbstractC0411r0 S;
    public T50.AbstractC0351t T;
    public byte[] U;
    public long V;
    public int W;
    public T50.C0338f X;
    public long Y;
    public T50.C0337e Z;

    public H(T50.AbstractC0348p abstractC0348p, T50.C0346n c0346n, java.io.InputStream inputStream) {
        super(abstractC0348p, inputStream);
        this.H = abstractC0348p;
        this.I = c0346n;
        this.J = new java.util.zip.CRC32();
        this.K = e60.C0805v.f();
    }

    private int C0(long j, byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i2 > 0) {
            int iA = this.T.a(j, java.nio.ByteBuffer.wrap(bArr, i, i2));
            if (iA <= 0) {
                break;
            }
            j += iA;
            i += iA;
            i2 -= iA;
            i3 += iA;
        }
        if (i3 != 0) {
            return i3;
        }
        return -1;
    }

    public final T50.C0337e A0() throws java.io.IOException {
        if (this.P) {
            throw new java.io.IOException(T50.c0.d().f);
        }
        this.T.write(this.U, 0, this.W);
        int i = this.W;
        byte[] bArr = this.U;
        if (i != bArr.length) {
            byte[] bArr2 = new byte[i];
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, i);
            bArr = bArr2;
        }
        T50.C0337e c0337e = new T50.C0337e(this.R, this.V, bArr);
        this.Z = c0337e;
        this.X.y(c0337e);
        return c0337e;
    }

    public T50.B B0() {
        return this.Q;
    }

    public final long D0(long j) {
        int i = this.L;
        return (j / i) * i;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public boolean E(int i, byte[] bArr, org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException {
        c1320c0.W0(this.M);
        byte[] bArrC = c();
        int length = bArr.length;
        bArrC[0] = (byte) ((i << 4) | (length & 15));
        int i2 = length >>> 4;
        int i3 = 1;
        while (i2 > 0) {
            int i4 = i3 - 1;
            bArrC[i4] = (byte) (bArrC[i4] | org.apache.commons.compress.archivers.zip.X.y);
            bArrC[i3] = (byte) (i2 & 127);
            i2 >>>= 7;
            i3++;
        }
        this.K.update(bArrC, 0, i3);
        this.J.reset();
        this.J.update(bArrC, 0, i3);
        z0(bArrC, 0, i3);
        java.util.zip.Deflater deflater = this.O;
        if (deflater == null) {
            this.O = new java.util.zip.Deflater(-1, false);
        } else {
            deflater.reset();
        }
        this.O.setInput(bArr);
        this.O.finish();
        while (!this.O.finished()) {
            int iDeflate = this.O.deflate(bArrC);
            this.K.update(bArrC, 0, iDeflate);
            this.J.update(bArrC, 0, iDeflate);
            z0(bArrC, 0, iDeflate);
        }
        c1320c0.V0((int) this.J.getValue());
        return true;
    }

    public final void E0() throws java.io.IOException {
        this.S = this.I.v0(this.Q, this.N, s(null));
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void F(long j, long j2, long j3) throws java.io.IOException {
        this.J.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void G(long j, e60.AbstractC0782b abstractC0782b, long j2) throws java.io.IOException {
        this.J.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void H(long j, int i, long j2) throws java.io.IOException {
        this.J.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.f I() throws java.io.IOException {
        org.eclipse.jgit.transport.AbstractC1314a0.f fVar = new org.eclipse.jgit.transport.AbstractC1314a0.f();
        fVar.c((int) this.J.getValue());
        return fVar;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void J() throws java.io.IOException {
        this.N = this.K.digest();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void K(org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException {
        c1320c0.V0((int) this.J.getValue());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void L(org.eclipse.jgit.transport.C1320c0 c1320c0, int i, byte[] bArr) throws java.io.IOException {
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void M(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException {
        this.J.update(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void N(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException {
        this.J.update(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void O(byte[] bArr) throws java.io.IOException {
        this.N = bArr;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void P(long j) throws java.io.IOException {
        if (j == 0) {
            this.P = true;
            this.U = new byte[256];
            return;
        }
        T50.B bY = this.H.y(T50.AbstractC0348p.d.RECEIVE);
        this.Q = bY;
        T50.AbstractC0348p abstractC0348p = this.H;
        W50.q qVar = W50.q.d;
        this.T = abstractC0348p.J(bY, qVar);
        this.R = this.Q.u(qVar);
        int iV1 = this.T.v1();
        if (iV1 <= 0) {
            iV1 = this.X.f();
        } else if (iV1 < this.X.f()) {
            iV1 *= this.X.f() / iV1;
        }
        this.L = iV1;
        this.U = new byte[iV1];
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void Q(byte[] bArr, int i, int i2) throws java.io.IOException {
        z0(bArr, i, i2);
        this.K.update(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public U50.C0427z0 U(e60.Y y, e60.Y y2) throws java.lang.Throwable {
        T50.B b;
        boolean z = true;
        try {
            this.X = T50.C0338f.l();
            super.U(y, y2);
            if (this.P) {
                this.X = null;
                this.U = null;
                this.Z = null;
                java.util.zip.Deflater deflater = this.O;
                if (deflater != null) {
                    deflater.end();
                    this.O = null;
                }
                T50.AbstractC0351t abstractC0351t = this.T;
                if (abstractC0351t != null) {
                    try {
                        abstractC0351t.close();
                    } catch (java.io.IOException unused) {
                    }
                    this.T = null;
                }
                T50.B b2 = this.Q;
                if (b2 != null) {
                    try {
                        this.H.F(java.util.Collections.singletonList(b2));
                    } finally {
                    }
                }
                return null;
            }
            byte[] bArr = this.N;
            z0(bArr, 0, bArr.length);
            if (this.W != 0) {
                A0();
            }
            this.T.close();
            this.T = null;
            this.U = null;
            this.Z = null;
            T50.B b3 = this.Q;
            W50.q qVar = W50.q.d;
            b3.e(qVar);
            this.Q.H(qVar, this.M);
            this.Q.E(qVar, this.L);
            E0();
            this.H.m(java.util.Collections.singletonList(this.Q), null);
            try {
                T50.G g = new T50.G(this.X, this.Q);
                g.i(this.L);
                U50.AbstractC0411r0 abstractC0411r0 = this.S;
                if (abstractC0411r0 != null) {
                    g.Y(abstractC0411r0);
                }
                this.H.j(g);
                this.X = null;
                this.U = null;
                this.Z = null;
                java.util.zip.Deflater deflater2 = this.O;
                if (deflater2 != null) {
                    deflater2.end();
                    this.O = null;
                }
                T50.AbstractC0351t abstractC0351t2 = this.T;
                if (abstractC0351t2 != null) {
                    try {
                        abstractC0351t2.close();
                    } catch (java.io.IOException unused2) {
                    }
                    this.T = null;
                }
                return null;
            } catch (java.lang.Throwable th) {
                th = th;
                z = false;
                this.X = null;
                this.U = null;
                this.Z = null;
                java.util.zip.Deflater deflater3 = this.O;
                if (deflater3 != null) {
                    deflater3.end();
                    this.O = null;
                }
                T50.AbstractC0351t abstractC0351t3 = this.T;
                if (abstractC0351t3 != null) {
                    try {
                        abstractC0351t3.close();
                    } catch (java.io.IOException unused3) {
                    }
                    this.T = null;
                }
                if (!z || (b = this.Q) == null) {
                    throw th;
                }
                try {
                    this.H.F(java.util.Collections.singletonList(b));
                    throw th;
                } finally {
                }
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public int W(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.V;
        long j2 = this.Y;
        if (j <= j2) {
            int i3 = (int) (j2 - j);
            int iMin = java.lang.Math.min(i2, this.W - i3);
            if (iMin == 0) {
                throw new java.io.EOFException();
            }
            java.lang.System.arraycopy(this.U, i3, bArr, i, iMin);
            this.Y += iMin;
            return iMin;
        }
        T50.C0337e c0337e = this.Z;
        if (c0337e == null || !c0337e.b(this.R, j2)) {
            long jD0 = D0(this.Y);
            T50.C0337e c0337e2 = (T50.C0337e) this.X.e(this.R, jD0);
            this.Z = c0337e2;
            if (c0337e2 == null) {
                int iMin2 = (int) java.lang.Math.min(this.L, this.M - jD0);
                byte[] bArr2 = new byte[iMin2];
                if (C0(jD0, bArr2, 0, iMin2) != iMin2) {
                    throw new java.io.EOFException();
                }
                T50.C0337e c0337e3 = new T50.C0337e(this.R, jD0, bArr2);
                this.Z = c0337e3;
                this.X.y(c0337e3);
            }
        }
        int iD = this.Z.d(this.Y, bArr, i, i2);
        this.Y += iD;
        return iD;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public boolean d(int i) {
        return i == ((int) this.J.getValue());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.d h0(org.eclipse.jgit.transport.AbstractC1314a0.f fVar, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.Y = fVar.b();
        this.J.reset();
        return Y(dVar);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.d i0(org.eclipse.jgit.transport.C1320c0 c1320c0, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.Y = c1320c0.S0();
        this.J.reset();
        return Y(dVar);
    }

    public final void z0(byte[] bArr, int i, int i2) throws java.io.IOException {
        while (i2 > 0) {
            int iMin = java.lang.Math.min(i2, this.U.length - this.W);
            if (iMin == 0) {
                T50.C0337e c0337eA0 = A0();
                this.U = new byte[this.L];
                this.W = 0;
                this.V += c0337eA0.g();
            } else {
                java.lang.System.arraycopy(bArr, i, this.U, this.W, iMin);
                i += iMin;
                i2 -= iMin;
                this.W += iMin;
                this.M += iMin;
            }
        }
    }
}
