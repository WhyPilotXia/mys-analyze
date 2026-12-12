package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {
    public static final boolean r = false;
    public static final boolean s = true;
    public final p60.C1432a a;
    public final W50.f b;
    public final e60.V c;
    public final e60.Y d;
    public final long e;
    public long f;
    public final long g;
    public final int h;
    public final W50.p[] i;
    public int j;
    public int k;
    public long l;
    public W50.m m;
    public W50.m n;
    public int o;
    public java.lang.Object p;
    public java.util.zip.Deflater q;

    public l(p60.C1432a c1432a, W50.f fVar, e60.V v, e60.Y y, long j, W50.p[] pVarArr, int i, int i2) {
        this.a = c1432a;
        this.b = fVar;
        this.c = v;
        this.d = y;
        this.e = j;
        this.i = pVarArr;
        this.j = i;
        this.k = i2;
        this.g = java.lang.Math.max(0L, c1432a.n());
        this.h = c1432a.r();
        this.m = W50.m.a(c1432a.o());
    }

    public static int f(int i) {
        return ((i + 7) >> 3) + i + ((i + 63) >> 6) + 11;
    }

    public static long j(W50.m mVar) {
        byte[] bArr = mVar.d;
        if (bArr == null) {
            return k(mVar.c);
        }
        int length = bArr.length;
        return W50.h.e(length) - length;
    }

    public static long k(W50.p pVar) {
        return W50.h.e(pVar.m1());
    }

    public final byte[] a(W50.m mVar) throws H50.C0257s, java.io.IOException {
        byte[] bArrS = mVar.d;
        if (bArrS == null) {
            c(mVar, mVar.f());
            bArrS = W50.v.s(this.a, this.c, mVar.c);
            if (this.g != 0) {
                this.l += bArrS.length;
            }
            mVar.d = bArrS;
        }
        return bArrS;
    }

    public final void b(W50.p pVar, W50.p pVar2) {
        if (this.b.b(this.o, pVar, pVar2)) {
            try {
                byte[] bArr = new byte[f(this.o)];
                W50.l.b bVar = new W50.l.b(g(), bArr);
                java.lang.Object obj = this.p;
                if (obj instanceof byte[]) {
                    bVar.write((byte[]) obj, 0, this.o);
                } else {
                    ((v60.h0.d) obj).B(bVar, null);
                }
                this.p = null;
                pVar2.w1(this.b.a(bArr, bVar.a(), this.o));
                pVar2.x1(this.o);
            } catch (java.io.IOException | java.lang.OutOfMemoryError unused) {
                this.b.d(this.o);
            }
        }
    }

    public final void c(W50.m mVar, long j) {
        if (this.g == 0) {
            return;
        }
        W50.m mVar2 = this.m.b;
        while (this.g < this.l + j) {
            d(mVar2);
            if (mVar2 == mVar) {
                throw new H50.C0257s.b(this.g, this.l + j);
            }
            mVar2 = mVar2.b;
        }
    }

    public final void d(W50.m mVar) {
        W50.h hVar = mVar.e;
        if (hVar != null) {
            this.l -= hVar.g();
        } else {
            if (mVar.d != null) {
                this.l -= r0.length;
            }
        }
        mVar.e(null);
    }

    public final void e() {
        W50.m mVar = this.m.a;
        if (mVar.c() || this.m.g() == mVar.g()) {
            return;
        }
        while (mVar != this.m) {
            d(mVar);
            mVar = mVar.a;
        }
    }

    public final java.util.zip.Deflater g() {
        java.util.zip.Deflater deflater = this.q;
        if (deflater == null) {
            this.q = new java.util.zip.Deflater(this.a.j());
        } else {
            deflater.reset();
        }
        return this.q;
    }

    public final boolean h(W50.m mVar) throws java.io.IOException {
        int i;
        if (this.m.f() < (mVar.f() >>> 4) || (i = i(mVar)) <= 8 || this.m.f() - mVar.f() > i) {
            return true;
        }
        try {
            W50.h hVarL = l(mVar);
            try {
                byte[] bArrA = a(this.m);
                try {
                    java.io.OutputStream aVar = i <= 8192 ? new W50.l.a(i) : new v60.h0.d(i);
                    if (hVarL.d(aVar, bArrA, i)) {
                        q(mVar, aVar);
                    }
                } catch (java.io.IOException unused) {
                }
                return true;
            } catch (H50.C0257s unused2) {
                return false;
            }
        } catch (H50.C0257s unused3) {
            return true;
        } catch (java.io.IOException e) {
            if (mVar.c.p1()) {
                return true;
            }
            throw e;
        }
    }

    public final int i(W50.m mVar) {
        W50.m mVar2 = this.n;
        if (mVar2 == null) {
            return ((this.m.f() >>> 1) * (this.h - mVar.b())) / this.h;
        }
        return (this.o * (this.h - mVar.b())) / (this.h - mVar2.b());
    }

    public final W50.h l(W50.m mVar) throws H50.C0257s, java.io.IOException {
        W50.h hVar = mVar.e;
        if (hVar == null) {
            c(mVar, j(mVar));
            try {
                hVar = new W50.h(a(mVar));
                if (this.g != 0) {
                    this.l += hVar.g() - hVar.h();
                }
                mVar.e = hVar;
            } catch (java.lang.OutOfMemoryError e) {
                H50.C0257s.c cVar = new H50.C0257s.c(e);
                cVar.c(mVar.c);
                throw cVar;
            }
        }
        return hVar;
    }

    public final void m() {
        this.m = this.m.b;
    }

    public synchronized W50.k.b n() {
        int i = this.k;
        int i2 = (i - this.j) >>> 1;
        if (i2 == 0) {
            return null;
        }
        int i3 = i - i2;
        int iL1 = this.i[i3].l1();
        for (int i4 = i3 + 1; i4 < i; i4++) {
            if (iL1 != this.i[i4].l1()) {
                return new W50.k.b(i4, i);
            }
        }
        if (iL1 != this.i[this.j].l1()) {
            do {
                i3--;
                if (this.j >= i3) {
                }
            } while (iL1 == this.i[i3].l1());
            return new W50.k.b(i3 + 1, i);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        if (r8.g == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0024, code lost:
    
        d(r8.m);
        r1 = k(r0);
        r3 = r8.m.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (r8.g >= (r8.l + r1)) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r3 != r8.m) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        d(r3);
        r3 = r3.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        r8.m.e(r0);
        e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r8.m.c.p1() != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r8.m.c.d1() == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        r1 = r8.e;
        r3 = r8.f + r0.m1();
        r8.f = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (r1 > r3) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        r0 = (int) (r3 / r8.e);
        r8.d.update(r0);
        r8.f -= r0 * r8.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        m();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o() throws java.io.IOException {
        while (true) {
            try {
                synchronized (this) {
                    int i = this.k;
                    int i2 = this.j;
                    if (i <= i2) {
                        break;
                    }
                    W50.p[] pVarArr = this.i;
                    this.j = i2 + 1;
                    W50.p pVar = pVarArr[i2];
                }
            } catch (java.lang.Throwable th) {
                java.util.zip.Deflater deflater = this.q;
                if (deflater != null) {
                    deflater.end();
                }
                throw th;
            }
        }
        java.util.zip.Deflater deflater2 = this.q;
        if (deflater2 != null) {
            deflater2.end();
        }
    }

    public final void p() throws java.io.IOException {
        W50.m mVar = this.m;
        do {
            mVar = mVar.a;
            if (mVar == this.m || mVar.c()) {
                W50.m mVar2 = this.n;
                if (mVar2 == null) {
                    m();
                    return;
                }
                W50.p pVar = mVar2.c;
                W50.p pVar2 = this.m.c;
                if (pVar.p1()) {
                    pVar2.A1(pVar.e());
                } else {
                    pVar2.A1(pVar);
                }
                int iI1 = pVar.i1() + 1;
                pVar2.B1(iI1);
                pVar2.c1();
                b(pVar, pVar2);
                if (iI1 < this.h) {
                    this.m.d(this.n);
                    this.m = this.n.b;
                }
                this.n = null;
                this.p = null;
                return;
            }
        } while (h(mVar));
        this.n = null;
        this.p = null;
    }

    public final void q(W50.m mVar, java.io.OutputStream outputStream) {
        this.n = mVar;
        if (outputStream instanceof W50.l.a) {
            W50.l.a aVar = (W50.l.a) outputStream;
            this.p = aVar.a;
            this.o = aVar.b;
        } else {
            v60.h0.d dVar = (v60.h0.d) outputStream;
            this.p = dVar;
            this.o = (int) dVar.f();
        }
    }

    public synchronized boolean r(W50.k.b bVar) {
        int i = bVar.a;
        if (i > this.j && this.k > i) {
            this.k = i;
            return true;
        }
        return false;
    }

    public static final class a extends java.io.OutputStream {
        public final byte[] a;
        public int b;

        public a(int i) {
            this.a = new byte[i];
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            int i2 = this.b;
            byte[] bArr = this.a;
            if (i2 == bArr.length) {
                throw new java.io.IOException();
            }
            this.b = i2 + 1;
            bArr[i2] = (byte) i;
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            byte[] bArr2 = this.a;
            int length = bArr2.length;
            int i3 = this.b;
            if (i2 <= length - i3) {
                java.lang.System.arraycopy(bArr, i, bArr2, i3, i2);
                this.b += i2;
                return;
            }
            throw new java.io.IOException();
        }
    }

    public static final class b extends java.io.OutputStream {
        public final java.util.zip.Deflater a;
        public final byte[] b;
        public int c;

        public b(java.util.zip.Deflater deflater, byte[] bArr) {
            this.a = deflater;
            this.b = bArr;
        }

        public int a() throws java.io.IOException {
            this.a.finish();
            while (true) {
                int i = this.c;
                byte[] bArr = this.b;
                if (i == bArr.length) {
                    throw new java.io.EOFException();
                }
                int iDeflate = this.a.deflate(bArr, i, bArr.length - i);
                if (iDeflate == 0) {
                    if (this.a.finished()) {
                        return this.c;
                    }
                    throw new java.io.IOException();
                }
                this.c += iDeflate;
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.a.setInput(bArr, i, i2);
            while (true) {
                int i3 = this.c;
                byte[] bArr2 = this.b;
                if (i3 == bArr2.length) {
                    throw new java.io.EOFException();
                }
                int iDeflate = this.a.deflate(bArr2, i3, bArr2.length - i3);
                if (iDeflate == 0) {
                    if (!this.a.needsInput()) {
                        throw new java.io.IOException();
                    }
                    return;
                }
                this.c += iDeflate;
            }
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            throw new java.lang.UnsupportedOperationException();
        }
    }
}
