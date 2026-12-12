package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V extends t20.AbstractC1579d {
    public static final int C1 = 0;
    public static final int E = 512;
    public static final int F = 0;
    public static final int G = 4;
    public static final int H = 6;
    public static final int I = 8;
    public static final int J = 10;
    public static final int K = 14;
    public static final int K0 = 32;
    public static final java.lang.String K1 = "UTF8";
    public static final int L = 18;
    public static final int L0 = 34;

    @java.lang.Deprecated
    public static final int L1 = 2048;
    public static final int M = 22;
    public static final int N = 26;
    public static final int O = 28;
    public static final int P = 30;
    public static final int P0 = 36;
    public static final int Q = 0;
    public static final int R = 4;
    public static final int S = 6;
    public static final int S0 = 38;
    public static final int T = 8;
    public static final int U = 10;
    public static final int V = 12;
    public static final int V0 = 42;
    public static final int W = 16;
    public static final int X = 20;
    public static final int Y = 24;
    public static final int Z = 28;
    public static final int k0 = 30;
    public static final int k1 = 46;
    public static final int x1 = 8;
    public static final int y1 = -1;
    public final byte[] A;
    public final java.util.Calendar B;
    public final boolean C;
    public final java.util.Map<java.lang.Integer, java.lang.Integer> D;
    public boolean d;
    public org.apache.commons.compress.archivers.zip.V.b e;
    public java.lang.String f;
    public int g;
    public boolean h;
    public int i;
    public final java.util.List<org.apache.commons.compress.archivers.zip.P> j;
    public final org.apache.commons.compress.archivers.zip.AbstractC1274v k;
    public long l;
    public long m;
    public long n;
    public long o;
    public final java.util.Map<org.apache.commons.compress.archivers.zip.P, org.apache.commons.compress.archivers.zip.V.c> p;
    public java.lang.String q;
    public org.apache.commons.compress.archivers.zip.Y r;
    public final java.util.zip.Deflater s;
    public final java.nio.channels.SeekableByteChannel t;
    public final java.io.OutputStream u;
    public boolean v;
    public boolean w;
    public org.apache.commons.compress.archivers.zip.V.d x;
    public boolean y;
    public org.apache.commons.compress.archivers.zip.N z;
    public static final byte[] M1 = {0, 0};
    public static final byte[] P1 = {0, 0, 0, 0};
    public static final byte[] S1 = org.apache.commons.compress.archivers.zip.f0.b(1);
    public static final byte[] x2 = org.apache.commons.compress.archivers.zip.f0.d.a();
    public static final byte[] y2 = org.apache.commons.compress.archivers.zip.f0.e.a();
    public static final byte[] C2 = org.apache.commons.compress.archivers.zip.f0.c.a();
    public static final byte[] K2 = org.apache.commons.compress.archivers.zip.f0.b(101010256);
    public static final byte[] V2 = org.apache.commons.compress.archivers.zip.f0.b(101075792);
    public static final byte[] K3 = org.apache.commons.compress.archivers.zip.f0.b(117853008);

    public static final class b {
        public final org.apache.commons.compress.archivers.zip.P a;
        public long b;
        public long c;
        public long d;
        public boolean e;
        public boolean f;

        public b(org.apache.commons.compress.archivers.zip.P p) {
            this.a = p;
        }
    }

    public static final class c {
        public final long a;
        public final boolean b;

        public c(long j, boolean z) {
            this.a = j;
            this.b = z;
        }
    }

    public static final class d {
        public static final org.apache.commons.compress.archivers.zip.V.d b = new org.apache.commons.compress.archivers.zip.V.d(e60.C0802s.i0);
        public static final org.apache.commons.compress.archivers.zip.V.d c = new org.apache.commons.compress.archivers.zip.V.d(e60.C0802s.j0);
        public static final org.apache.commons.compress.archivers.zip.V.d d = new org.apache.commons.compress.archivers.zip.V.d("not encodeable");
        public final java.lang.String a;

        public d(java.lang.String str) {
            this.a = str;
        }

        public java.lang.String toString() {
            return this.a;
        }
    }

    public V(java.io.OutputStream outputStream) {
        this.f = "";
        this.g = -1;
        this.i = 8;
        this.j = new java.util.LinkedList();
        this.p = new java.util.HashMap();
        this.q = "UTF8";
        this.r = org.apache.commons.compress.archivers.zip.Z.a("UTF8");
        this.v = true;
        this.x = org.apache.commons.compress.archivers.zip.V.d.c;
        this.z = org.apache.commons.compress.archivers.zip.N.AsNeeded;
        this.A = new byte[32768];
        this.B = java.util.Calendar.getInstance();
        this.D = new java.util.HashMap();
        this.u = outputStream;
        this.t = null;
        java.util.zip.Deflater deflater = new java.util.zip.Deflater(this.g, true);
        this.s = deflater;
        this.k = org.apache.commons.compress.archivers.zip.AbstractC1274v.e(outputStream, deflater);
        this.C = false;
    }

    public final void A2(byte[] bArr) throws java.io.IOException {
        this.k.t2(bArr, 0, bArr.length);
    }

    public final void B(java.io.InputStream inputStream) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.V.b bVar = this.e;
        if (bVar == null) {
            throw new java.lang.IllegalStateException("No current entry");
        }
        org.apache.commons.compress.archivers.zip.k0.d(bVar.a);
        this.e.f = true;
        while (true) {
            int i = inputStream.read(this.A);
            if (i < 0) {
                return;
            }
            this.k.R(this.A, 0, i);
            c(i);
        }
    }

    public void B1(int i) {
        this.i = i;
    }

    public void B2(byte[] bArr) throws java.io.IOException {
        C2(bArr, 0, bArr.length);
    }

    public void C2(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.e != null) {
            throw new java.lang.IllegalStateException("Preamble must be written before creating an entry");
        }
        this.k.R(bArr, i, i2);
    }

    public void D2() throws java.io.IOException, java.lang.IllegalArgumentException {
        long jD;
        if (this.z == org.apache.commons.compress.archivers.zip.N.Never) {
            return;
        }
        if (!this.y && O1()) {
            this.y = true;
        }
        if (this.y) {
            long jZ = this.k.z();
            if (this.C) {
                org.apache.commons.compress.archivers.zip.i0 i0Var = (org.apache.commons.compress.archivers.zip.i0) this.u;
                jZ = i0Var.c();
                jD = i0Var.d();
            } else {
                jD = 0;
            }
            A2(V2);
            A2(org.apache.commons.compress.archivers.zip.X.b(44L));
            A2(org.apache.commons.compress.archivers.zip.h0.b(45));
            A2(org.apache.commons.compress.archivers.zip.h0.b(45));
            int size = 0;
            int iD = this.C ? ((org.apache.commons.compress.archivers.zip.i0) this.u).d() : 0;
            A2(org.apache.commons.compress.archivers.zip.f0.b(iD));
            A2(org.apache.commons.compress.archivers.zip.f0.b(this.n));
            if (!this.C) {
                size = this.j.size();
            } else if (this.D.get(java.lang.Integer.valueOf(iD)) != null) {
                size = this.D.get(java.lang.Integer.valueOf(iD)).intValue();
            }
            A2(org.apache.commons.compress.archivers.zip.X.b(size));
            A2(org.apache.commons.compress.archivers.zip.X.b(this.j.size()));
            A2(org.apache.commons.compress.archivers.zip.X.b(this.m));
            A2(org.apache.commons.compress.archivers.zip.X.b(this.l));
            if (this.C) {
                ((org.apache.commons.compress.archivers.zip.i0) this.u).f(this.o + 20);
            }
            A2(K3);
            A2(org.apache.commons.compress.archivers.zip.f0.b(jD));
            A2(org.apache.commons.compress.archivers.zip.X.b(jZ));
            if (this.C) {
                A2(org.apache.commons.compress.archivers.zip.f0.b(((org.apache.commons.compress.archivers.zip.i0) this.u).d() + 1));
            } else {
                A2(S1);
            }
        }
    }

    public void E1(boolean z) {
        this.v = z && org.apache.commons.compress.archivers.zip.Z.c(this.q);
    }

    public final void F0(org.apache.commons.compress.archivers.zip.P p, long j, boolean z) {
        org.apache.commons.compress.archivers.zip.N n;
        if (z) {
            org.apache.commons.compress.archivers.zip.M mV0 = v0(p);
            if (p.getCompressedSize() >= 4294967295L || p.getSize() >= 4294967295L || (n = this.z) == org.apache.commons.compress.archivers.zip.N.Always || n == org.apache.commons.compress.archivers.zip.N.AlwaysWithCompatibility) {
                mV0.n(new org.apache.commons.compress.archivers.zip.X(p.getCompressedSize()));
                mV0.q(new org.apache.commons.compress.archivers.zip.X(p.getSize()));
            } else {
                mV0.n(null);
                mV0.q(null);
            }
            boolean z2 = true;
            boolean z3 = j >= 4294967295L || this.z == org.apache.commons.compress.archivers.zip.N.Always;
            if (p.n() < 65535 && this.z != org.apache.commons.compress.archivers.zip.N.Always) {
                z2 = false;
            }
            if (z3 || z2) {
                mV0.p(new org.apache.commons.compress.archivers.zip.X(j));
            }
            if (z2) {
                mV0.o(new org.apache.commons.compress.archivers.zip.f0(p.n()));
            }
            p.T();
        }
    }

    public void F1(org.apache.commons.compress.archivers.zip.N n) {
        this.z = n;
    }

    public final boolean H1(org.apache.commons.compress.archivers.zip.P p, org.apache.commons.compress.archivers.zip.N n) {
        return n == org.apache.commons.compress.archivers.zip.N.Always || n == org.apache.commons.compress.archivers.zip.N.AlwaysWithCompatibility || p.getSize() >= 4294967295L || p.getCompressedSize() >= 4294967295L || !(p.getSize() != -1 || this.t == null || n == org.apache.commons.compress.archivers.zip.N.Never);
    }

    public final boolean I0(org.apache.commons.compress.archivers.zip.P p) {
        return p.p(org.apache.commons.compress.archivers.zip.M.f) instanceof org.apache.commons.compress.archivers.zip.M;
    }

    public boolean M0() {
        return this.t != null;
    }

    public final boolean O1() {
        int iD = this.C ? ((org.apache.commons.compress.archivers.zip.i0) this.u).d() : 0;
        return iD >= 65535 || this.n >= 65535 || (this.D.get(java.lang.Integer.valueOf(iD)) == null ? 0 : this.D.get(java.lang.Integer.valueOf(iD)).intValue()) >= 65535 || this.j.size() >= 65535 || this.m >= 4294967295L || this.l >= 4294967295L;
    }

    public final byte[] P(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.N n;
        org.apache.commons.compress.archivers.zip.V.c cVar = this.p.get(p);
        boolean z = I0(p) || p.getCompressedSize() >= 4294967295L || p.getSize() >= 4294967295L || cVar.a >= 4294967295L || p.n() >= 65535 || (n = this.z) == org.apache.commons.compress.archivers.zip.N.Always || n == org.apache.commons.compress.archivers.zip.N.AlwaysWithCompatibility;
        if (z && this.z == org.apache.commons.compress.archivers.zip.N.Never) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.f);
        }
        F0(p, cVar.a, z);
        return Q(p, p0(p), cVar, z);
    }

    public final byte[] Q(org.apache.commons.compress.archivers.zip.P p, java.nio.ByteBuffer byteBuffer, org.apache.commons.compress.archivers.zip.V.c cVar, boolean z) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.N n;
        if (this.C) {
            int iD = ((org.apache.commons.compress.archivers.zip.i0) this.u).d();
            if (this.D.get(java.lang.Integer.valueOf(iD)) == null) {
                this.D.put(java.lang.Integer.valueOf(iD), 1);
            } else {
                this.D.put(java.lang.Integer.valueOf(iD), java.lang.Integer.valueOf(this.D.get(java.lang.Integer.valueOf(iD)).intValue() + 1));
            }
        }
        byte[] bArrL = p.l();
        int length = bArrL.length;
        java.lang.String comment = p.getComment();
        if (comment == null) {
            comment = "";
        }
        java.nio.ByteBuffer byteBufferE = m0(p).e(comment);
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        int iLimit2 = byteBufferE.limit() - byteBufferE.position();
        int i = iLimit + 46;
        int i2 = i + length;
        byte[] bArr = new byte[i2 + iLimit2];
        java.lang.System.arraycopy(C2, 0, bArr, 0, 4);
        org.apache.commons.compress.archivers.zip.h0.f((p.B() << 8) | (!this.y ? 20 : 45), bArr, 4);
        int method = p.getMethod();
        boolean zA = this.r.a(p.getName());
        org.apache.commons.compress.archivers.zip.h0.f(f2(method, z, cVar.b), bArr, 6);
        o0(!zA && this.w, cVar.b).a(bArr, 8);
        org.apache.commons.compress.archivers.zip.h0.f(method, bArr, 10);
        org.apache.commons.compress.archivers.zip.k0.r(this.B, p.getTime(), bArr, 12);
        org.apache.commons.compress.archivers.zip.f0.g(p.getCrc(), bArr, 16);
        if (p.getCompressedSize() >= 4294967295L || p.getSize() >= 4294967295L || (n = this.z) == org.apache.commons.compress.archivers.zip.N.Always || n == org.apache.commons.compress.archivers.zip.N.AlwaysWithCompatibility) {
            org.apache.commons.compress.archivers.zip.f0 f0Var = org.apache.commons.compress.archivers.zip.f0.f;
            f0Var.h(bArr, 20);
            f0Var.h(bArr, 24);
        } else {
            org.apache.commons.compress.archivers.zip.f0.g(p.getCompressedSize(), bArr, 20);
            org.apache.commons.compress.archivers.zip.f0.g(p.getSize(), bArr, 24);
        }
        org.apache.commons.compress.archivers.zip.h0.f(iLimit, bArr, 28);
        org.apache.commons.compress.archivers.zip.h0.f(length, bArr, 30);
        org.apache.commons.compress.archivers.zip.h0.f(iLimit2, bArr, 32);
        if (!this.C) {
            java.lang.System.arraycopy(M1, 0, bArr, 34, 2);
        } else if (p.n() >= 65535 || this.z == org.apache.commons.compress.archivers.zip.N.Always) {
            org.apache.commons.compress.archivers.zip.h0.f(65535, bArr, 34);
        } else {
            org.apache.commons.compress.archivers.zip.h0.f((int) p.n(), bArr, 34);
        }
        org.apache.commons.compress.archivers.zip.h0.f(p.u(), bArr, 36);
        org.apache.commons.compress.archivers.zip.f0.g(p.o(), bArr, 38);
        if (cVar.a >= 4294967295L || this.z == org.apache.commons.compress.archivers.zip.N.Always) {
            org.apache.commons.compress.archivers.zip.f0.g(4294967295L, bArr, 42);
        } else {
            org.apache.commons.compress.archivers.zip.f0.g(java.lang.Math.min(cVar.a, 4294967295L), bArr, 42);
        }
        java.lang.System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset(), bArr, 46, iLimit);
        java.lang.System.arraycopy(bArrL, 0, bArr, i, length);
        java.lang.System.arraycopy(byteBufferE.array(), byteBufferE.arrayOffset(), bArr, i2, iLimit2);
        return bArr;
    }

    public final boolean Q1(int i, boolean z) {
        return !z && i == 8 && this.t == null;
    }

    public final byte[] R(org.apache.commons.compress.archivers.zip.P p, java.nio.ByteBuffer byteBuffer, boolean z, boolean z2, long j) {
        org.apache.commons.compress.archivers.zip.h0 h0Var = org.apache.commons.compress.archivers.zip.C1271s.d;
        org.apache.commons.compress.archivers.zip.a0 a0VarP = p.p(h0Var);
        if (a0VarP != null) {
            p.L(h0Var);
        }
        org.apache.commons.compress.archivers.zip.C1271s c1271s = a0VarP instanceof org.apache.commons.compress.archivers.zip.C1271s ? (org.apache.commons.compress.archivers.zip.C1271s) a0VarP : null;
        int i = p.i();
        if (i <= 0 && c1271s != null) {
            i = c1271s.i();
        }
        if (i > 1 || (c1271s != null && !c1271s.h())) {
            p.e(new org.apache.commons.compress.archivers.zip.C1271s(i, c1271s != null && c1271s.h(), (int) ((((-j) - (((byteBuffer.limit() + 30) - byteBuffer.position()) + p.v().length)) - 6) & (i - 1))));
        }
        byte[] bArrV = p.v();
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        int i2 = iLimit + 30;
        byte[] bArr = new byte[bArrV.length + i2];
        java.lang.System.arraycopy(x2, 0, bArr, 0, 4);
        int method = p.getMethod();
        boolean zQ1 = Q1(method, z2);
        org.apache.commons.compress.archivers.zip.h0.f(f2(method, I0(p), zQ1), bArr, 4);
        o0(!z && this.w, zQ1).a(bArr, 6);
        org.apache.commons.compress.archivers.zip.h0.f(method, bArr, 8);
        org.apache.commons.compress.archivers.zip.k0.r(this.B, p.getTime(), bArr, 10);
        if (z2 || (method != 8 && this.t == null)) {
            org.apache.commons.compress.archivers.zip.f0.g(p.getCrc(), bArr, 14);
        } else {
            java.lang.System.arraycopy(P1, 0, bArr, 14, 4);
        }
        if (I0(this.e.a)) {
            org.apache.commons.compress.archivers.zip.f0 f0Var = org.apache.commons.compress.archivers.zip.f0.f;
            f0Var.h(bArr, 18);
            f0Var.h(bArr, 22);
        } else if (z2) {
            org.apache.commons.compress.archivers.zip.f0.g(p.getCompressedSize(), bArr, 18);
            org.apache.commons.compress.archivers.zip.f0.g(p.getSize(), bArr, 22);
        } else if (method == 8 || this.t != null) {
            byte[] bArr2 = P1;
            java.lang.System.arraycopy(bArr2, 0, bArr, 18, 4);
            java.lang.System.arraycopy(bArr2, 0, bArr, 22, 4);
        } else {
            org.apache.commons.compress.archivers.zip.f0.g(p.getSize(), bArr, 18);
            org.apache.commons.compress.archivers.zip.f0.g(p.getSize(), bArr, 22);
        }
        org.apache.commons.compress.archivers.zip.h0.f(iLimit, bArr, 26);
        org.apache.commons.compress.archivers.zip.h0.f(bArrV.length, bArr, 28);
        java.lang.System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset(), bArr, 30, iLimit);
        java.lang.System.arraycopy(bArrV, 0, bArr, i2, bArrV.length);
        return bArr;
    }

    public final boolean R0(org.apache.commons.compress.archivers.zip.P p) {
        return p.getSize() >= 4294967295L || p.getCompressedSize() >= 4294967295L;
    }

    public final boolean U0(org.apache.commons.compress.archivers.zip.P p, org.apache.commons.compress.archivers.zip.N n) {
        return n == org.apache.commons.compress.archivers.zip.N.Always || n == org.apache.commons.compress.archivers.zip.N.AlwaysWithCompatibility || R0(p);
    }

    public final void V() throws java.io.IOException {
        this.k.g();
    }

    public final void W0() throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Stream has already been finished");
        }
        org.apache.commons.compress.archivers.zip.V.b bVar = this.e;
        if (bVar == null) {
            throw new java.io.IOException("No current entry to close");
        }
        if (bVar.f) {
            return;
        }
        write(Y20.f.a, 0, 0);
    }

    public void X() throws java.io.IOException {
        try {
            java.nio.channels.SeekableByteChannel seekableByteChannel = this.t;
            if (seekableByteChannel != null) {
                seekableByteChannel.close();
            }
        } finally {
            java.io.OutputStream outputStream = this.u;
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }

    public final void Y1() throws org.apache.commons.compress.archivers.zip.O {
        if (this.z != org.apache.commons.compress.archivers.zip.N.Never) {
            return;
        }
        int iD = this.C ? ((org.apache.commons.compress.archivers.zip.i0) this.u).d() : 0;
        if (iD >= 65535) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.b);
        }
        if (this.n >= 65535) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.c);
        }
        if ((this.D.get(java.lang.Integer.valueOf(iD)) != null ? this.D.get(java.lang.Integer.valueOf(iD)).intValue() : 0) >= 65535) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.d);
        }
        if (this.j.size() >= 65535) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.g);
        }
        if (this.m >= 4294967295L) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.e);
        }
        if (this.l >= 4294967295L) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.f);
        }
    }

    @Override // t20.AbstractC1579d
    public boolean a(t20.InterfaceC1576a interfaceC1576a) {
        if (!(interfaceC1576a instanceof org.apache.commons.compress.archivers.zip.P)) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.P p = (org.apache.commons.compress.archivers.zip.P) interfaceC1576a;
        return (p.getMethod() == org.apache.commons.compress.archivers.zip.g0.IMPLODING.getCode() || p.getMethod() == org.apache.commons.compress.archivers.zip.g0.UNSHRINKING.getCode() || !org.apache.commons.compress.archivers.zip.k0.c(p)) ? false : true;
    }

    public final void a0() throws java.io.IOException {
        if (this.e.a.getMethod() == 8) {
            this.k.r();
        }
    }

    public final void a1(t20.InterfaceC1576a interfaceC1576a, boolean z) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.X x;
        org.apache.commons.compress.archivers.zip.X x3;
        if (this.d) {
            throw new java.io.IOException("Stream has already been finished");
        }
        if (this.e != null) {
            b();
        }
        org.apache.commons.compress.archivers.zip.P p = (org.apache.commons.compress.archivers.zip.P) interfaceC1576a;
        org.apache.commons.compress.archivers.zip.V.b bVar = new org.apache.commons.compress.archivers.zip.V.b(p);
        this.e = bVar;
        this.j.add(bVar.a);
        k1(this.e.a);
        org.apache.commons.compress.archivers.zip.N nK0 = k0(this.e.a);
        b2(nK0);
        if (H1(this.e.a, nK0)) {
            org.apache.commons.compress.archivers.zip.M mV0 = v0(this.e.a);
            if (z) {
                x = new org.apache.commons.compress.archivers.zip.X(this.e.a.getSize());
                x3 = new org.apache.commons.compress.archivers.zip.X(this.e.a.getCompressedSize());
            } else {
                x = (this.e.a.getMethod() != 0 || this.e.a.getSize() == -1) ? org.apache.commons.compress.archivers.zip.X.z : new org.apache.commons.compress.archivers.zip.X(this.e.a.getSize());
                x3 = x;
            }
            mV0.q(x);
            mV0.n(x3);
            this.e.a.T();
        }
        if (this.e.a.getMethod() == 8 && this.h) {
            this.s.setLevel(this.g);
            this.h = false;
        }
        z2(p, z);
    }

    @Override // t20.AbstractC1579d
    public void b() throws java.io.IOException {
        W0();
        a0();
        long jZ = this.k.z() - this.e.c;
        long jX = this.k.x();
        this.e.d = this.k.s();
        z(w0(jZ, jX, k0(this.e.a)), false);
        this.k.B();
    }

    public final void b2(org.apache.commons.compress.archivers.zip.N n) throws java.util.zip.ZipException {
        if (this.e.a.getMethod() == 0 && this.t == null) {
            if (this.e.a.getSize() == -1) {
                throw new java.util.zip.ZipException("Uncompressed size is required for STORED method when not writing to a file");
            }
            if (this.e.a.getCrc() == -1) {
                throw new java.util.zip.ZipException("CRC checksum is required for STORED method when not writing to a file");
            }
            this.e.a.setCompressedSize(this.e.a.getSize());
        }
        if ((this.e.a.getSize() >= 4294967295L || this.e.a.getCompressedSize() >= 4294967295L) && n == org.apache.commons.compress.archivers.zip.N.Never) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.a(this.e.a));
        }
    }

    public final void c1(boolean z) throws java.io.IOException {
        long jPosition = this.t.position();
        this.t.position(this.e.b);
        A2(org.apache.commons.compress.archivers.zip.f0.b(this.e.a.getCrc()));
        if (I0(this.e.a) && z) {
            org.apache.commons.compress.archivers.zip.f0 f0Var = org.apache.commons.compress.archivers.zip.f0.f;
            A2(f0Var.a());
            A2(f0Var.a());
        } else {
            A2(org.apache.commons.compress.archivers.zip.f0.b(this.e.a.getCompressedSize()));
            A2(org.apache.commons.compress.archivers.zip.f0.b(this.e.a.getSize()));
        }
        if (I0(this.e.a)) {
            java.nio.ByteBuffer byteBufferP0 = p0(this.e.a);
            this.t.position(this.e.b + 16 + (byteBufferP0.limit() - byteBufferP0.position()) + 4);
            A2(org.apache.commons.compress.archivers.zip.X.b(this.e.a.getSize()));
            A2(org.apache.commons.compress.archivers.zip.X.b(this.e.a.getCompressedSize()));
            if (!z) {
                this.t.position(this.e.b - 10);
                A2(org.apache.commons.compress.archivers.zip.h0.b(f2(this.e.a.getMethod(), false, false)));
                this.e.a.L(org.apache.commons.compress.archivers.zip.M.f);
                this.e.a.T();
                if (this.e.e) {
                    this.y = false;
                }
            }
        }
        this.t.position(jPosition);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            if (!this.d) {
                g();
            }
        } finally {
            X();
        }
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a e(java.io.File file, java.lang.String str) throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new org.apache.commons.compress.archivers.zip.P(file, str);
    }

    public void e1(java.lang.String str) {
        this.f = str;
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a f(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new org.apache.commons.compress.archivers.zip.P(path, str, new java.nio.file.LinkOption[0]);
    }

    public final int f2(int i, boolean z, boolean z2) {
        if (z) {
            return 45;
        }
        if (z2) {
            return 20;
        }
        return i2(i);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        java.io.OutputStream outputStream = this.u;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    @Override // t20.AbstractC1579d
    public void g() throws java.io.IOException, java.lang.IllegalArgumentException {
        if (this.d) {
            throw new java.io.IOException("This archive has already been finished");
        }
        if (this.e != null) {
            throw new java.io.IOException("This archive contains unclosed entries.");
        }
        long jZ = this.k.z();
        this.l = jZ;
        if (this.C) {
            this.l = ((org.apache.commons.compress.archivers.zip.i0) this.u).c();
            this.n = r2.d();
        }
        u2();
        this.m = this.k.z() - jZ;
        java.nio.ByteBuffer byteBufferE = this.r.e(this.f);
        this.o = (byteBufferE.limit() - byteBufferE.position()) + 22;
        D2();
        k2();
        this.p.clear();
        this.j.clear();
        this.k.close();
        if (this.C) {
            this.u.close();
        }
        this.d = true;
    }

    public void g1(org.apache.commons.compress.archivers.zip.V.d dVar) {
        this.x = dVar;
    }

    public final int i2(int i) {
        return i == 8 ? 20 : 10;
    }

    public final org.apache.commons.compress.archivers.zip.N k0(org.apache.commons.compress.archivers.zip.P p) {
        return (this.z == org.apache.commons.compress.archivers.zip.N.AsNeeded && this.t == null && p.getMethod() == 8 && p.getSize() == -1) ? org.apache.commons.compress.archivers.zip.N.Never : this.z;
    }

    public final void k1(org.apache.commons.compress.archivers.zip.P p) {
        if (p.getMethod() == -1) {
            p.setMethod(this.i);
        }
        if (p.getTime() == -1) {
            p.setTime(java.lang.System.currentTimeMillis());
        }
    }

    public void k2() throws java.io.IOException, java.lang.IllegalArgumentException {
        if (!this.y && this.C) {
            ((org.apache.commons.compress.archivers.zip.i0) this.u).f(this.o);
        }
        Y1();
        w2(K2);
        int iIntValue = 0;
        int iD = this.C ? ((org.apache.commons.compress.archivers.zip.i0) this.u).d() : 0;
        w2(org.apache.commons.compress.archivers.zip.h0.b(iD));
        w2(org.apache.commons.compress.archivers.zip.h0.b((int) this.n));
        int size = this.j.size();
        if (!this.C) {
            iIntValue = size;
        } else if (this.D.get(java.lang.Integer.valueOf(iD)) != null) {
            iIntValue = this.D.get(java.lang.Integer.valueOf(iD)).intValue();
        }
        w2(org.apache.commons.compress.archivers.zip.h0.b(java.lang.Math.min(iIntValue, 65535)));
        w2(org.apache.commons.compress.archivers.zip.h0.b(java.lang.Math.min(size, 65535)));
        w2(org.apache.commons.compress.archivers.zip.f0.b(java.lang.Math.min(this.m, 4294967295L)));
        w2(org.apache.commons.compress.archivers.zip.f0.b(java.lang.Math.min(this.l, 4294967295L)));
        java.nio.ByteBuffer byteBufferE = this.r.e(this.f);
        int iLimit = byteBufferE.limit() - byteBufferE.position();
        w2(org.apache.commons.compress.archivers.zip.h0.b(iLimit));
        this.k.R(byteBufferE.array(), byteBufferE.arrayOffset(), iLimit);
    }

    public java.lang.String l0() {
        return this.q;
    }

    public final org.apache.commons.compress.archivers.zip.Y m0(org.apache.commons.compress.archivers.zip.P p) {
        return (this.r.a(p.getName()) || !this.w) ? this.r : org.apache.commons.compress.archivers.zip.Z.b;
    }

    public void m1(java.lang.String str) {
        this.q = str;
        this.r = org.apache.commons.compress.archivers.zip.Z.a(str);
        if (!this.v || org.apache.commons.compress.archivers.zip.Z.c(str)) {
            return;
        }
        this.v = false;
    }

    @Override // t20.AbstractC1579d
    public void o(t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException {
        a1(interfaceC1576a, false);
    }

    public final org.apache.commons.compress.archivers.zip.C1263j o0(boolean z, boolean z2) {
        org.apache.commons.compress.archivers.zip.C1263j c1263j = new org.apache.commons.compress.archivers.zip.C1263j();
        c1263j.i(this.v || z);
        if (z2) {
            c1263j.f(true);
        }
        return c1263j;
    }

    public final java.nio.ByteBuffer p0(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        return m0(p).e(p.getName());
    }

    public void r(org.apache.commons.compress.archivers.zip.P p, java.io.InputStream inputStream) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.P p2 = new org.apache.commons.compress.archivers.zip.P(p);
        if (I0(p2)) {
            p2.L(org.apache.commons.compress.archivers.zip.M.f);
        }
        boolean z = (p2.getCrc() == -1 || p2.getSize() == -1 || p2.getCompressedSize() == -1) ? false : true;
        a1(p2, z);
        B(inputStream);
        x(z);
    }

    public final void s(org.apache.commons.compress.archivers.zip.P p, boolean z, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.V.d dVar = this.x;
        org.apache.commons.compress.archivers.zip.V.d dVar2 = org.apache.commons.compress.archivers.zip.V.d.b;
        if (dVar == dVar2 || !z) {
            p.e(new org.apache.commons.compress.archivers.zip.C1276x(p.getName(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position()));
        }
        java.lang.String comment = p.getComment();
        if (comment == null || "".equals(comment)) {
            return;
        }
        boolean zA = this.r.a(comment);
        if (this.x == dVar2 || !zA) {
            java.nio.ByteBuffer byteBufferE = m0(p).e(comment);
            p.e(new org.apache.commons.compress.archivers.zip.C1275w(comment, byteBufferE.array(), byteBufferE.arrayOffset(), byteBufferE.limit() - byteBufferE.position()));
        }
    }

    public final void t2(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.k.t2(bArr, i, i2);
    }

    public void u1(boolean z) {
        this.w = z;
    }

    public final void u2() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(70000);
        java.util.Iterator<org.apache.commons.compress.archivers.zip.P> it = this.j.iterator();
        while (true) {
            int i = 0;
            while (it.hasNext()) {
                byteArrayOutputStream.write(P(it.next()));
                i++;
                if (i > 1000) {
                    break;
                }
            }
            w2(byteArrayOutputStream.toByteArray());
            return;
            w2(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.reset();
        }
    }

    public final org.apache.commons.compress.archivers.zip.M v0(org.apache.commons.compress.archivers.zip.P p) {
        org.apache.commons.compress.archivers.zip.V.b bVar = this.e;
        if (bVar != null) {
            bVar.e = !this.y;
        }
        this.y = true;
        org.apache.commons.compress.archivers.zip.a0 a0VarP = p.p(org.apache.commons.compress.archivers.zip.M.f);
        org.apache.commons.compress.archivers.zip.M m = a0VarP instanceof org.apache.commons.compress.archivers.zip.M ? (org.apache.commons.compress.archivers.zip.M) a0VarP : null;
        if (m == null) {
            m = new org.apache.commons.compress.archivers.zip.M();
        }
        p.d(m);
        return m;
    }

    public void v2(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        w2(P(p));
    }

    public final boolean w(org.apache.commons.compress.archivers.zip.N n) throws java.util.zip.ZipException {
        boolean zU0 = U0(this.e.a, n);
        if (zU0 && n == org.apache.commons.compress.archivers.zip.N.Never) {
            throw new org.apache.commons.compress.archivers.zip.O(org.apache.commons.compress.archivers.zip.O.a(this.e.a));
        }
        return zU0;
    }

    public final boolean w0(long j, long j2, org.apache.commons.compress.archivers.zip.N n) throws java.util.zip.ZipException {
        if (this.e.a.getMethod() == 8) {
            this.e.a.setSize(this.e.d);
            this.e.a.setCompressedSize(j);
            this.e.a.setCrc(j2);
        } else if (this.t != null) {
            this.e.a.setSize(j);
            this.e.a.setCompressedSize(j);
            this.e.a.setCrc(j2);
        } else {
            if (this.e.a.getCrc() != j2) {
                throw new java.util.zip.ZipException("Bad CRC checksum for entry " + this.e.a.getName() + ": " + java.lang.Long.toHexString(this.e.a.getCrc()) + " instead of " + java.lang.Long.toHexString(j2));
            }
            if (this.e.a.getSize() != j) {
                throw new java.util.zip.ZipException("Bad size for entry " + this.e.a.getName() + ": " + this.e.a.getSize() + " instead of " + j);
            }
        }
        return w(n);
    }

    public void w1(int i) {
        if (i < -1 || i > 9) {
            throw new java.lang.IllegalArgumentException("Invalid compression level: " + i);
        }
        if (this.g == i) {
            return;
        }
        this.h = true;
        this.g = i;
    }

    public final void w2(byte[] bArr) throws java.io.IOException {
        this.k.Q(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.V.b bVar = this.e;
        if (bVar == null) {
            throw new java.lang.IllegalStateException("No current entry");
        }
        org.apache.commons.compress.archivers.zip.k0.d(bVar.a);
        d(this.k.P(bArr, i, i2, this.e.a.getMethod()));
    }

    public final void x(boolean z) throws java.io.IOException {
        W0();
        org.apache.commons.compress.archivers.zip.V.b bVar = this.e;
        bVar.d = bVar.a.getSize();
        z(w(k0(this.e.a)), z);
    }

    public void x2(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        if (Q1(p.getMethod(), false)) {
            w2(y2);
            w2(org.apache.commons.compress.archivers.zip.f0.b(p.getCrc()));
            if (I0(p)) {
                w2(org.apache.commons.compress.archivers.zip.X.b(p.getCompressedSize()));
                w2(org.apache.commons.compress.archivers.zip.X.b(p.getSize()));
            } else {
                w2(org.apache.commons.compress.archivers.zip.f0.b(p.getCompressedSize()));
                w2(org.apache.commons.compress.archivers.zip.f0.b(p.getSize()));
            }
        }
    }

    public void y2(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        z2(p, false);
    }

    public final void z(boolean z, boolean z2) throws java.io.IOException {
        if (!z2 && this.t != null) {
            c1(z);
        }
        if (!z2) {
            x2(this.e.a);
        }
        this.e = null;
    }

    public final void z2(org.apache.commons.compress.archivers.zip.P p, boolean z) throws java.io.IOException {
        boolean zA = this.r.a(p.getName());
        java.nio.ByteBuffer byteBufferP0 = p0(p);
        if (this.x != org.apache.commons.compress.archivers.zip.V.d.c) {
            s(p, zA, byteBufferP0);
        }
        long jZ = this.k.z();
        if (this.C) {
            org.apache.commons.compress.archivers.zip.i0 i0Var = (org.apache.commons.compress.archivers.zip.i0) this.u;
            p.R(i0Var.d());
            jZ = i0Var.c();
        }
        byte[] bArrR = R(p, byteBufferP0, zA, z, jZ);
        this.p.put(p, new org.apache.commons.compress.archivers.zip.V.c(jZ, Q1(p.getMethod(), z)));
        this.e.b = jZ + 14;
        w2(bArrR);
        this.e.c = this.k.z();
    }

    public V(java.io.File file) throws java.io.IOException {
        this(file.toPath(), new java.nio.file.OpenOption[0]);
    }

    public V(java.nio.file.Path path, java.nio.file.OpenOption... openOptionArr) throws java.io.IOException {
        java.nio.channels.SeekableByteChannel seekableByteChannelNewByteChannel;
        org.apache.commons.compress.archivers.zip.AbstractC1274v abstractC1274vE;
        this.f = "";
        this.g = -1;
        this.i = 8;
        this.j = new java.util.LinkedList();
        this.p = new java.util.HashMap();
        this.q = "UTF8";
        this.r = org.apache.commons.compress.archivers.zip.Z.a("UTF8");
        this.v = true;
        this.x = org.apache.commons.compress.archivers.zip.V.d.c;
        this.z = org.apache.commons.compress.archivers.zip.N.AsNeeded;
        this.A = new byte[32768];
        this.B = java.util.Calendar.getInstance();
        this.D = new java.util.HashMap();
        java.util.zip.Deflater deflater = new java.util.zip.Deflater(this.g, true);
        this.s = deflater;
        java.io.OutputStream outputStream = null;
        try {
            seekableByteChannelNewByteChannel = java.nio.file.Files.newByteChannel(path, java.util.EnumSet.of(java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.WRITE, java.nio.file.StandardOpenOption.READ, java.nio.file.StandardOpenOption.TRUNCATE_EXISTING), new java.nio.file.attribute.FileAttribute[0]);
        } catch (java.io.IOException unused) {
            seekableByteChannelNewByteChannel = null;
        }
        try {
            abstractC1274vE = org.apache.commons.compress.archivers.zip.AbstractC1274v.f(seekableByteChannelNewByteChannel, deflater);
        } catch (java.io.IOException unused2) {
            Y20.r.a(seekableByteChannelNewByteChannel);
            java.io.OutputStream outputStreamNewOutputStream = java.nio.file.Files.newOutputStream(path, openOptionArr);
            seekableByteChannelNewByteChannel = null;
            outputStream = outputStreamNewOutputStream;
            abstractC1274vE = org.apache.commons.compress.archivers.zip.AbstractC1274v.e(outputStreamNewOutputStream, this.s);
            this.u = outputStream;
            this.t = seekableByteChannelNewByteChannel;
            this.k = abstractC1274vE;
            this.C = false;
        }
        this.u = outputStream;
        this.t = seekableByteChannelNewByteChannel;
        this.k = abstractC1274vE;
        this.C = false;
    }

    public V(java.io.File file, long j) throws java.io.IOException {
        this.f = "";
        this.g = -1;
        this.i = 8;
        this.j = new java.util.LinkedList();
        this.p = new java.util.HashMap();
        this.q = "UTF8";
        this.r = org.apache.commons.compress.archivers.zip.Z.a("UTF8");
        this.v = true;
        this.x = org.apache.commons.compress.archivers.zip.V.d.c;
        this.z = org.apache.commons.compress.archivers.zip.N.AsNeeded;
        this.A = new byte[32768];
        this.B = java.util.Calendar.getInstance();
        this.D = new java.util.HashMap();
        java.util.zip.Deflater deflater = new java.util.zip.Deflater(this.g, true);
        this.s = deflater;
        org.apache.commons.compress.archivers.zip.i0 i0Var = new org.apache.commons.compress.archivers.zip.i0(file, j);
        this.u = i0Var;
        this.k = org.apache.commons.compress.archivers.zip.AbstractC1274v.e(i0Var, deflater);
        this.t = null;
        this.C = true;
    }

    public V(java.nio.channels.SeekableByteChannel seekableByteChannel) throws java.io.IOException {
        this.f = "";
        this.g = -1;
        this.i = 8;
        this.j = new java.util.LinkedList();
        this.p = new java.util.HashMap();
        this.q = "UTF8";
        this.r = org.apache.commons.compress.archivers.zip.Z.a("UTF8");
        this.v = true;
        this.x = org.apache.commons.compress.archivers.zip.V.d.c;
        this.z = org.apache.commons.compress.archivers.zip.N.AsNeeded;
        this.A = new byte[32768];
        this.B = java.util.Calendar.getInstance();
        this.D = new java.util.HashMap();
        this.t = seekableByteChannel;
        java.util.zip.Deflater deflater = new java.util.zip.Deflater(this.g, true);
        this.s = deflater;
        this.k = org.apache.commons.compress.archivers.zip.AbstractC1274v.f(seekableByteChannel, deflater);
        this.u = null;
        this.C = false;
    }
}
