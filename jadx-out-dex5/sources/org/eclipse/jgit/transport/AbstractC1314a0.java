package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.a0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1314a0 {
    public static final int F = 8192;
    public static volatile /* synthetic */ int[] G;
    public java.security.MessageDigest A;
    public e60.V B;
    public java.lang.String C;
    public long D;
    public final e60.L a;
    public org.eclipse.jgit.transport.AbstractC1314a0.c b;
    public byte[] c;
    public byte[] d;
    public final e60.I f;
    public java.io.InputStream g;
    public byte[] h;
    public long i;
    public int j;
    public int k;
    public e60.K l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public long r;
    public org.eclipse.jgit.transport.C1320c0[] s;
    public e60.S<e60.M> t;
    public int u;
    public int v;
    public e60.N<org.eclipse.jgit.transport.AbstractC1314a0.a> w;
    public e60.S<e60.M> x;
    public v60.F<org.eclipse.jgit.transport.AbstractC1314a0.f> y;
    public v60.C1741b<org.eclipse.jgit.transport.C1320c0> z;
    public final x60.a e = x60.a.i();
    public final org.eclipse.jgit.transport.Q0.a E = new org.eclipse.jgit.transport.Q0.a();

    /* renamed from: org.eclipse.jgit.transport.a0$a */
    public static class a extends e60.N.b {
        public org.eclipse.jgit.transport.AbstractC1314a0.f l;

        public a(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }

        public void Q0(org.eclipse.jgit.transport.AbstractC1314a0.f fVar) {
            fVar.c = this.l;
            this.l = fVar;
        }

        public org.eclipse.jgit.transport.AbstractC1314a0.f S0() {
            org.eclipse.jgit.transport.AbstractC1314a0.f fVar = this.l;
            if (fVar != null) {
                this.l = null;
            }
            return fVar;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.a0$d */
    public static class d {
        public int a;
        public long b;
    }

    /* renamed from: org.eclipse.jgit.transport.a0$e */
    public enum e {
        INPUT,
        DATABASE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.AbstractC1314a0.e[] valuesCustom() {
            org.eclipse.jgit.transport.AbstractC1314a0.e[] eVarArrValuesCustom = values();
            int length = eVarArrValuesCustom.length;
            org.eclipse.jgit.transport.AbstractC1314a0.e[] eVarArr = new org.eclipse.jgit.transport.AbstractC1314a0.e[length];
            java.lang.System.arraycopy(eVarArrValuesCustom, 0, eVarArr, 0, length);
            return eVarArr;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.a0$f */
    public static class f {
        public long a;
        public int b;
        public org.eclipse.jgit.transport.AbstractC1314a0.f c;
        public long d;

        public int a() {
            return this.b;
        }

        public long b() {
            return this.a;
        }

        public void c(int i) {
            this.b = i;
        }
    }

    public AbstractC1314a0(e60.L l, java.io.InputStream inputStream) {
        e60.L lE = l.e();
        this.a = lE;
        this.g = inputStream;
        this.b = new org.eclipse.jgit.transport.AbstractC1314a0.c();
        this.B = lE.g();
        this.h = new byte[8192];
        this.c = new byte[8192];
        this.d = new byte[64];
        this.f = new e60.I();
        this.A = e60.C0805v.f();
        this.n = true;
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = G;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.AbstractC1314a0.e.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        G = iArr2;
        return iArr2;
    }

    public static org.eclipse.jgit.transport.AbstractC1314a0.f g0(org.eclipse.jgit.transport.AbstractC1314a0.f fVar) {
        org.eclipse.jgit.transport.AbstractC1314a0.f fVar2 = null;
        while (fVar != null) {
            org.eclipse.jgit.transport.AbstractC1314a0.f fVar3 = fVar.c;
            fVar.c = fVar2;
            fVar2 = fVar;
            fVar = fVar3;
        }
        return fVar2;
    }

    public boolean A() {
        return this.n;
    }

    public boolean B() {
        return this.q;
    }

    public final boolean C() {
        return this.t != null;
    }

    public org.eclipse.jgit.transport.C1320c0 D(e60.AbstractC0782b abstractC0782b, org.eclipse.jgit.transport.AbstractC1314a0.f fVar, e60.M m) {
        org.eclipse.jgit.transport.C1320c0 c1320c0 = new org.eclipse.jgit.transport.C1320c0(abstractC0782b);
        if (fVar != null) {
            c1320c0.V0(fVar.b);
        }
        return c1320c0;
    }

    public abstract boolean E(int i, byte[] bArr, org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException;

    public abstract void F(long j, long j2, long j3) throws java.io.IOException;

    public abstract void G(long j, e60.AbstractC0782b abstractC0782b, long j2) throws java.io.IOException;

    public abstract void H(long j, int i, long j2) throws java.io.IOException;

    public org.eclipse.jgit.transport.AbstractC1314a0.f I() throws java.io.IOException {
        return new org.eclipse.jgit.transport.AbstractC1314a0.f();
    }

    public abstract void J() throws java.io.IOException;

    public abstract void K(org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException;

    public abstract void L(org.eclipse.jgit.transport.C1320c0 c1320c0, int i, byte[] bArr) throws java.io.IOException;

    public abstract void M(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException;

    public abstract void N(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException;

    public abstract void O(byte[] bArr) throws java.io.IOException;

    public abstract void P(long j) throws java.io.IOException;

    public abstract void Q(byte[] bArr, int i, int i2) throws java.io.IOException;

    public final org.eclipse.jgit.transport.AbstractC1314a0.d R(org.eclipse.jgit.transport.AbstractC1314a0.f fVar, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.j = 0;
        this.k = 0;
        return h0(fVar, dVar);
    }

    public final org.eclipse.jgit.transport.AbstractC1314a0.d S(org.eclipse.jgit.transport.C1320c0 c1320c0, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.j = 0;
        this.k = 0;
        return i0(c1320c0, dVar);
    }

    public final U50.C0427z0 T(e60.Y y) throws java.io.IOException {
        return U(y, y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public U50.C0427z0 U(e60.Y y, e60.Y y2) throws java.io.IOException {
        if (y == null) {
            y = e60.J.b;
        }
        if (y2 == null) {
            y2 = e60.J.b;
        }
        if (y == y2) {
            y.a(2);
        }
        try {
            a0();
            this.s = new org.eclipse.jgit.transport.C1320c0[(int) this.r];
            this.w = new e60.N<>();
            this.y = new v60.F<>();
            this.z = new v60.C1741b<>();
            y.b(P50.a.d().F9, (int) this.r);
            for (int i = 0; i < this.r; i++) {
                try {
                    u();
                    y.update(1);
                    if (y.isCancelled()) {
                        throw new java.io.IOException(P50.a.d().w3);
                    }
                } catch (java.lang.Throwable th) {
                    y.c();
                    throw th;
                }
            }
            Z();
            i();
            y.c();
            if (!this.z.isEmpty()) {
                f();
            }
            if (this.u > 0) {
                V(y2);
            }
            this.A = null;
            this.w = null;
            this.y = null;
            try {
                e60.V v = this.B;
                if (v != null) {
                    v.close();
                }
                try {
                    this.b.release();
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            try {
                e60.V v2 = this.B;
                if (v2 != null) {
                    v2.close();
                }
                try {
                    this.b.release();
                    throw th2;
                } finally {
                }
            } finally {
            }
        }
    }

    public final void V(e60.Y y) throws x60.b, java.io.IOException {
        if (y instanceof e60.AbstractC0793i) {
            ((e60.AbstractC0793i) y).h(1000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        }
        y.b(P50.a.d().ya, this.u);
        c0(y);
        if (this.v < this.r) {
            if (!y()) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().L8, java.lang.Long.valueOf(this.r - this.v)));
            }
            f0(y);
            if (this.v < this.r) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().L8, java.lang.Long.valueOf(this.r - this.v)));
            }
        }
        y.c();
    }

    public abstract int W(byte[] bArr, int i, int i2) throws java.io.IOException;

    public final int X(org.eclipse.jgit.transport.AbstractC1314a0.e eVar) throws java.io.IOException {
        if (this.k == 0) {
            j(eVar, 1);
        }
        this.k--;
        byte[] bArr = this.h;
        int i = this.j;
        this.j = i + 1;
        return bArr[i] & v60.C1740a.b;
    }

    public org.eclipse.jgit.transport.AbstractC1314a0.d Y(org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        int iX = X(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE);
        this.d[0] = (byte) iX;
        dVar.a = (iX >> 4) & 7;
        long j = iX & 15;
        int i = 1;
        int i2 = 4;
        while ((iX & 128) != 0) {
            iX = X(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE);
            this.d[i] = (byte) iX;
            j += (iX & 127) << i2;
            i2 += 7;
            i++;
        }
        dVar.b = j;
        int i3 = dVar.a;
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            N(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE, this.d, 0, i);
        } else if (i3 == 6) {
            int iX2 = X(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE);
            int i4 = i + 1;
            this.d[i] = (byte) iX2;
            while ((iX2 & 128) != 0) {
                iX2 = X(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE);
                this.d[i4] = (byte) iX2;
                i4++;
            }
            N(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE, this.d, 0, i4);
        } else {
            if (i3 != 7) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(dVar.a)));
            }
            byte[] bArr = this.h;
            org.eclipse.jgit.transport.AbstractC1314a0.e eVar = org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE;
            java.lang.System.arraycopy(bArr, j(eVar, 20), this.d, i, 20);
            w0(20);
            N(eVar, this.d, 0, i + 20);
        }
        return dVar;
    }

    public final void Z() throws java.io.IOException {
        v0();
        byte[] bArrDigest = this.A.digest();
        byte[] bArr = new byte[20];
        java.lang.System.arraycopy(this.h, j(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT, 20), bArr, 0, 20);
        w0(20);
        if (this.k != 0 && !this.q) {
            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().s4, "\\x" + java.lang.Integer.toHexString(this.h[this.j] & v60.C1740a.b)));
        }
        if (z()) {
            int i = this.g.read();
            if (i >= 0) {
                throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().s4, "\\x" + java.lang.Integer.toHexString(i)));
            }
        } else if (this.k > 0 && this.q) {
            this.g.reset();
            v60.A.k(this.g, this.j);
        }
        if (!java.util.Arrays.equals(bArrDigest, bArr)) {
            throw new H50.C0247h(P50.a.d().A2);
        }
        O(bArr);
    }

    public final void a0() throws java.io.IOException {
        if (this.q) {
            if (!this.g.markSupported()) {
                throw new java.io.IOException(P50.a.d().t5);
            }
            this.g.mark(this.h.length);
        }
        int length = e60.C0805v.w.length + 8;
        int iJ = j(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT, length);
        int i = 0;
        while (true) {
            byte[] bArr = e60.C0805v.w;
            if (i >= bArr.length) {
                long jG = v60.I.g(this.h, iJ + 4);
                if (jG != 2 && jG != 3) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().rd, java.lang.Long.valueOf(jG)));
                }
                long jG2 = v60.I.g(this.h, iJ + 8);
                w0(length);
                n0(jG2);
                P(jG2);
                return;
            }
            if (this.h[iJ + i] != bArr[i]) {
                throw new java.io.IOException(P50.a.d().a8);
            }
            i++;
        }
    }

    public final void b(org.eclipse.jgit.transport.C1320c0 c1320c0) {
        org.eclipse.jgit.transport.C1320c0[] c1320c0Arr = this.s;
        int i = this.v;
        this.v = i + 1;
        c1320c0Arr[i] = c1320c0;
        if (C()) {
            this.t.c(c1320c0);
        }
    }

    public final org.eclipse.jgit.transport.AbstractC1314a0.f b0(e60.AbstractC0782b abstractC0782b) {
        org.eclipse.jgit.transport.AbstractC1314a0.a aVar = (org.eclipse.jgit.transport.AbstractC1314a0.a) this.w.i(abstractC0782b);
        if (aVar != null) {
            return aVar.S0();
        }
        return null;
    }

    public byte[] c() {
        return this.c;
    }

    public final void c0(e60.Y y) throws x60.b, java.io.IOException {
        int i = this.v;
        for (int i2 = 0; i2 < i; i2++) {
            e0(this.s[i2], y);
            if (y.isCancelled()) {
                throw new java.io.IOException(P50.a.d().x3);
            }
        }
    }

    public abstract boolean d(int i);

    public final void d0(org.eclipse.jgit.transport.AbstractC1314a0.b bVar, int i, org.eclipse.jgit.transport.AbstractC1314a0.d dVar, e60.Y y) throws x60.b, java.io.IOException {
        this.E.a(i);
        do {
            y.update(1);
            dVar = R(bVar.a, dVar);
            int i2 = dVar.a;
            if (i2 != 6 && i2 != 7) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(dVar.a)));
            }
            byte[] bArrW = w(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE, dVar.b);
            e(i, W50.b.f(bArrW));
            bVar.c = W50.b.a(bVar.d.c, bArrW);
            if (!d(bVar.a.b)) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().I1, java.lang.Long.valueOf(bVar.a.a)));
            }
            x60.a aVarK = this.e.k();
            aVarK.s(e60.C0805v.e(i));
            aVarK.r((byte) 32);
            aVarK.s(e60.C0805v.c(bVar.c.length));
            aVarK.r((byte) 0);
            aVarK.s(bVar.c);
            aVarK.c(this.f);
            x0(this.f, i, bVar.c);
            if (A() && this.B.B(this.f)) {
                g(this.f, i, bVar.c, bVar.a.d);
            }
            org.eclipse.jgit.transport.C1320c0 c1320c0D = D(this.f, bVar.a, bVar.d.b);
            c1320c0D.W0(bVar.a.a);
            c1320c0D.Y0(i);
            L(c1320c0D, i, bVar.c);
            b(c1320c0D);
            bVar.b = c1320c0D;
            bVar.e = k(c1320c0D);
            bVar = bVar.a();
        } while (bVar != null);
    }

    public final void e(int i, long j) throws java.io.IOException {
        long j2 = this.D;
        if (0 >= j2 || j2 >= j) {
            if (j > 2147483639) {
                throw new H50.N(j, 2147483639L);
            }
        } else {
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                throw new H50.N(j, this.D);
            }
            if (i != 6 && i != 7) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i)));
            }
            throw new H50.N(j, this.D);
        }
    }

    public final void e0(org.eclipse.jgit.transport.C1320c0 c1320c0, e60.Y y) throws x60.b, java.io.IOException {
        org.eclipse.jgit.transport.AbstractC1314a0.f fVarK = k(c1320c0);
        if (fVarK == null) {
            return;
        }
        org.eclipse.jgit.transport.AbstractC1314a0.b bVar = new org.eclipse.jgit.transport.AbstractC1314a0.b();
        bVar.e = fVarK;
        org.eclipse.jgit.transport.AbstractC1314a0.d dVarS = S(c1320c0, new org.eclipse.jgit.transport.AbstractC1314a0.d());
        int i = dVarS.a;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(dVarS.a)));
        }
        bVar.c = w(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE, dVarS.b);
        bVar.b = c1320c0;
        if (!d(c1320c0.Q0())) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().I1, java.lang.Long.valueOf(c1320c0.S0())));
        }
        d0(bVar.a(), dVarS.a, dVarS, y);
    }

    public final void f() throws java.io.IOException {
        java.util.Iterator<org.eclipse.jgit.transport.C1320c0> it = this.z.iterator();
        while (it.hasNext()) {
            org.eclipse.jgit.transport.C1320c0 next = it.next();
            if (this.B.B(next)) {
                h(next);
            }
        }
    }

    public final void f0(e60.Y y) throws x60.b, java.io.IOException {
        t(this.w.size());
        if (this.o) {
            this.x = new e60.S<>();
        }
        java.util.ArrayList<org.eclipse.jgit.transport.AbstractC1314a0.a> arrayList = new java.util.ArrayList(64);
        java.util.Iterator<V> it = this.w.iterator();
        while (it.hasNext()) {
            org.eclipse.jgit.transport.AbstractC1314a0.a aVar = (org.eclipse.jgit.transport.AbstractC1314a0.a) it.next();
            if (aVar.l != null) {
                if (this.o) {
                    this.x.c(aVar);
                }
                try {
                    e60.U uV = this.B.V(aVar);
                    org.eclipse.jgit.transport.AbstractC1314a0.b bVar = new org.eclipse.jgit.transport.AbstractC1314a0.b();
                    bVar.c = uV.f(Integer.MAX_VALUE);
                    bVar.b = aVar;
                    int iH = uV.h();
                    org.eclipse.jgit.transport.C1320c0 c1320c0D = D(aVar, null, null);
                    c1320c0D.Y0(iH);
                    if (E(iH, bVar.c, c1320c0D)) {
                        org.eclipse.jgit.transport.C1320c0[] c1320c0Arr = this.s;
                        int i = this.v;
                        this.v = i + 1;
                        c1320c0Arr[i] = c1320c0D;
                    }
                    bVar.e = k(c1320c0D);
                    d0(bVar.a(), iH, new org.eclipse.jgit.transport.AbstractC1314a0.d(), y);
                    if (y.isCancelled()) {
                        throw new java.io.IOException(P50.a.d().x3);
                    }
                } catch (H50.C0260v unused) {
                    arrayList.add(aVar);
                }
            }
        }
        for (org.eclipse.jgit.transport.AbstractC1314a0.a aVar2 : arrayList) {
            if (aVar2.l != null) {
                throw new H50.C0260v(aVar2, "delta base");
            }
        }
        J();
    }

    public final void g(e60.AbstractC0782b abstractC0782b, int i, byte[] bArr, long j) throws java.io.IOException {
        try {
            if (!java.util.Arrays.equals(bArr, this.B.X(abstractC0782b, i).f(bArr.length))) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().r1, abstractC0782b.Q()));
            }
            this.E.g();
            this.E.f(j);
        } catch (H50.C0260v unused) {
        }
    }

    public final void h(org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException {
        org.eclipse.jgit.transport.AbstractC1314a0.d dVarS = S(c1320c0, new org.eclipse.jgit.transport.AbstractC1314a0.d());
        byte[] bArrC = c();
        byte[] bArr = new byte[bArrC.length];
        long j = dVarS.b;
        java.lang.Throwable th = null;
        try {
            e60.W wJ = this.B.X(c1320c0, dVarS.a).j();
            try {
                if (wJ.getSize() != j) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().r1, c1320c0.Q()));
                }
                try {
                    java.io.InputStream inputStreamV = v(org.eclipse.jgit.transport.AbstractC1314a0.e.DATABASE, j);
                    while (0 < j) {
                        try {
                            int iMin = (int) java.lang.Math.min(bArrC.length, j);
                            v60.A.c(wJ, bArr, 0, iMin);
                            v60.A.c(inputStreamV, bArrC, 0, iMin);
                            for (int i = 0; i < iMin; i++) {
                                if (bArr[i] != bArrC[i]) {
                                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().r1, c1320c0.Q()));
                                }
                            }
                            j -= iMin;
                        } finally {
                        }
                    }
                    if (inputStreamV != null) {
                        inputStreamV.close();
                    }
                    this.E.g();
                    this.E.f(c1320c0.T0());
                    wJ.close();
                } finally {
                }
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (H50.C0260v unused) {
                    return;
                }
            }
            throw null;
        }
    }

    public abstract org.eclipse.jgit.transport.AbstractC1314a0.d h0(org.eclipse.jgit.transport.AbstractC1314a0.f fVar, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException;

    public final void i() {
        this.E.h(u0());
        this.g = null;
    }

    public abstract org.eclipse.jgit.transport.AbstractC1314a0.d i0(org.eclipse.jgit.transport.C1320c0 c1320c0, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException;

    public int j(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, int i) throws java.io.IOException {
        while (true) {
            int i2 = this.k;
            if (i2 >= i) {
                return this.j;
            }
            int iW = this.j + i2;
            int length = this.h.length - iW;
            if (i2 + length < i) {
                int i3 = a()[eVar.ordinal()];
                if (i3 == 1) {
                    v0();
                } else if (i3 == 2) {
                    int i4 = this.k;
                    if (i4 > 0) {
                        byte[] bArr = this.h;
                        java.lang.System.arraycopy(bArr, this.j, bArr, 0, i4);
                    }
                    this.j = 0;
                }
                iW = this.k;
                length = this.h.length - iW;
            }
            int i5 = a()[eVar.ordinal()];
            if (i5 == 1) {
                iW = this.g.read(this.h, iW, length);
            } else if (i5 == 2) {
                iW = W(this.h, iW, length);
            }
            if (iW <= 0) {
                throw new java.io.EOFException(P50.a.d().J8);
            }
            this.k += iW;
        }
    }

    public void j0(boolean z) {
        this.m = z;
    }

    public final org.eclipse.jgit.transport.AbstractC1314a0.f k(org.eclipse.jgit.transport.C1320c0 c1320c0) {
        org.eclipse.jgit.transport.AbstractC1314a0.f fVar;
        org.eclipse.jgit.transport.AbstractC1314a0.f fVarG0 = g0(b0(c1320c0));
        org.eclipse.jgit.transport.AbstractC1314a0.f fVarG02 = g0(this.y.h(c1320c0.S0()));
        if (fVarG0 == null) {
            return fVarG02;
        }
        if (fVarG02 == null) {
            return fVarG0;
        }
        org.eclipse.jgit.transport.AbstractC1314a0.f fVar2 = null;
        org.eclipse.jgit.transport.AbstractC1314a0.f fVar3 = null;
        while (true) {
            if (fVarG0 == null && fVarG02 == null) {
                return fVar2;
            }
            if (fVarG02 == null || (fVarG0 != null && fVarG0.a < fVarG02.a)) {
                fVar = fVarG02;
                fVarG02 = fVarG0;
                fVarG0 = fVarG0.c;
            } else {
                fVar = fVarG02.c;
            }
            if (fVar3 != null) {
                fVar3.c = fVarG02;
            } else {
                fVar2 = fVarG02;
            }
            fVarG02.c = null;
            fVar3 = fVarG02;
            fVarG02 = fVar;
        }
    }

    public void k0(boolean z) {
        this.p = z;
    }

    public e60.S<e60.M> l() {
        e60.S<e60.M> s = this.x;
        return s != null ? s : new e60.S<>();
    }

    public void l0(boolean z) {
        this.n = z;
    }

    public java.lang.String m() {
        return this.C;
    }

    public void m0(boolean z) {
        this.q = z;
    }

    public e60.S<e60.M> n() {
        e60.S<e60.M> s = this.t;
        return s != null ? s : new e60.S<>();
    }

    public void n0(long j) {
        this.r = j;
    }

    public org.eclipse.jgit.transport.C1320c0 o(int i) {
        return this.s[i];
    }

    public void o0(java.lang.String str) {
        this.C = str;
    }

    public int p() {
        return this.v;
    }

    public void p0(long j) {
        this.D = j;
    }

    public long q() {
        return -1L;
    }

    public void q0(boolean z) {
        this.o = z;
    }

    public org.eclipse.jgit.transport.Q0 r() {
        return this.E.e();
    }

    public void r0(boolean z) {
        if (z) {
            this.t = new e60.S<>();
        } else {
            this.t = null;
        }
    }

    public java.util.List<org.eclipse.jgit.transport.C1320c0> s(java.util.Comparator<org.eclipse.jgit.transport.C1320c0> comparator) {
        java.util.Arrays.sort(this.s, 0, this.v, comparator);
        java.util.List<org.eclipse.jgit.transport.C1320c0> listAsList = java.util.Arrays.asList(this.s);
        int i = this.v;
        return i < this.s.length ? listAsList.subList(0, i) : listAsList;
    }

    public void s0(e60.K k) {
        this.l = k;
    }

    public final void t(int i) {
        org.eclipse.jgit.transport.C1320c0[] c1320c0Arr = new org.eclipse.jgit.transport.C1320c0[((int) this.r) + i];
        java.lang.System.arraycopy(this.s, 0, c1320c0Arr, 0, this.v);
        this.s = c1320c0Arr;
    }

    public void t0(boolean z) {
        s0(z ? new e60.K() : null);
    }

    public final void u() throws x60.b, java.io.IOException {
        long jU0 = u0();
        int iX = X(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT);
        this.d[0] = (byte) iX;
        int i = (iX >> 4) & 7;
        long j = iX & 15;
        int i2 = 1;
        int i3 = 4;
        while ((iX & 128) != 0) {
            iX = X(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT);
            this.d[i2] = (byte) iX;
            j += (iX & 127) << i3;
            i3 += 7;
            i2++;
        }
        e(i, j);
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            this.E.d(i);
            long j2 = j;
            H(jU0, i, j2);
            N(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT, this.d, 0, i2);
            y0(jU0, i, j2);
            return;
        }
        if (i != 6) {
            if (i != 7) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i)));
            }
            this.E.c();
            org.eclipse.jgit.transport.AbstractC1314a0.e eVar = org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT;
            int iJ = j(eVar, 20);
            e60.M mW0 = e60.M.w0(this.h, iJ);
            java.lang.System.arraycopy(this.h, iJ, this.d, i2, 20);
            int i4 = i2 + 20;
            w0(20);
            org.eclipse.jgit.transport.AbstractC1314a0.a aVar = (org.eclipse.jgit.transport.AbstractC1314a0.a) this.w.i(mW0);
            if (aVar == null) {
                aVar = new org.eclipse.jgit.transport.AbstractC1314a0.a(mW0);
                this.w.c(aVar);
            }
            org.eclipse.jgit.transport.AbstractC1314a0.a aVar2 = aVar;
            G(jU0, mW0, j);
            N(eVar, this.d, 0, i4);
            x(eVar, j);
            org.eclipse.jgit.transport.AbstractC1314a0.f fVarI = I();
            fVarI.a = jU0;
            fVarI.d = u0() - jU0;
            aVar2.Q0(fVarI);
            this.u++;
            return;
        }
        this.E.b();
        int iX2 = X(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT);
        int i5 = i2 + 1;
        this.d[i2] = (byte) iX2;
        long j3 = iX2 & 127;
        while (true) {
            int i6 = i5;
            if ((iX2 & 128) == 0) {
                long j4 = jU0 - j3;
                F(jU0, j4, j);
                org.eclipse.jgit.transport.AbstractC1314a0.e eVar2 = org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT;
                N(eVar2, this.d, 0, i6);
                x(eVar2, j);
                org.eclipse.jgit.transport.AbstractC1314a0.f fVarI2 = I();
                fVarI2.a = jU0;
                fVarI2.c = this.y.g(j4, fVarI2);
                fVarI2.d = u0() - jU0;
                this.u++;
                return;
            }
            iX2 = X(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT);
            i5 = i6 + 1;
            this.d[i6] = (byte) iX2;
            j3 = ((j3 + 1) << 7) + (iX2 & 127);
        }
    }

    public final long u0() {
        return this.i + this.j;
    }

    public final java.io.InputStream v(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, long j) throws java.io.IOException {
        this.b.a(eVar, j);
        return this.b;
    }

    public final void v0() throws java.io.IOException {
        this.A.update(this.h, 0, this.j);
        Q(this.h, 0, this.j);
        if (this.q) {
            if (this.k > 0) {
                this.g.reset();
                v60.A.k(this.g, this.j);
                this.k = 0;
            }
            this.g.mark(this.h.length);
        } else {
            int i = this.k;
            if (i > 0) {
                byte[] bArr = this.h;
                java.lang.System.arraycopy(bArr, this.j, bArr, 0, i);
            }
        }
        this.i += this.j;
        this.j = 0;
    }

    /* JADX WARN: Finally extract failed */
    public final byte[] w(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, long j) throws java.io.IOException {
        int i = (int) j;
        byte[] bArr = new byte[i];
        try {
            java.io.InputStream inputStreamV = v(eVar, j);
            try {
                v60.A.c(inputStreamV, bArr, 0, i);
                if (inputStreamV != null) {
                    inputStreamV.close();
                }
                return bArr;
            } catch (java.lang.Throwable th) {
                if (inputStreamV != null) {
                    inputStreamV.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public void w0(int i) {
        this.j += i;
        this.k -= i;
    }

    /* JADX WARN: Finally extract failed */
    public final void x(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, long j) throws java.io.IOException {
        try {
            java.io.InputStream inputStreamV = v(eVar, j);
            try {
                v60.A.k(inputStreamV, j);
                if (inputStreamV != null) {
                    inputStreamV.close();
                }
            } catch (java.lang.Throwable th) {
                if (inputStreamV != null) {
                    inputStreamV.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public void x0(e60.AbstractC0782b abstractC0782b, int i, byte[] bArr) throws H50.C0247h {
        e60.K k = this.l;
        if (k != null) {
            try {
                k.b(abstractC0782b, i, bArr);
            } catch (H50.C0247h e2) {
                if (e2.a() == null) {
                    throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().d6, e60.C0805v.g(i), abstractC0782b.Q(), e2.getMessage()), e2);
                }
                throw e2;
            }
        }
    }

    public boolean y() {
        return this.m;
    }

    public final void y0(long j, int i, long j2) throws x60.b, java.io.IOException {
        byte[] bArrW;
        x60.a aVarK = this.e.k();
        aVarK.s(e60.C0805v.e(i));
        aVarK.r((byte) 32);
        aVarK.s(e60.C0805v.c(j2));
        aVarK.r((byte) 0);
        if (i == 3) {
            byte[] bArrC = c();
            e60.K k = this.l;
            e60.InterfaceC0797m interfaceC0797mG = k != null ? k.G() : null;
            if (interfaceC0797mG == null) {
                interfaceC0797mG = e60.InterfaceC0797m.a;
            }
            try {
                java.io.InputStream inputStreamV = v(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT, j2);
                long j3 = 0;
                while (j3 < j2) {
                    try {
                        int i2 = inputStreamV.read(bArrC);
                        if (i2 <= 0) {
                            break;
                        }
                        aVarK.t(bArrC, 0, i2);
                        interfaceC0797mG.update(bArrC, 0, i2);
                        j3 += i2;
                    } finally {
                    }
                }
                if (inputStreamV != null) {
                    inputStreamV.close();
                }
                aVarK.c(this.f);
                interfaceC0797mG.a(this.f);
                bArrW = null;
            } finally {
            }
        } else {
            bArrW = w(org.eclipse.jgit.transport.AbstractC1314a0.e.INPUT, j2);
            aVarK.s(bArrW);
            aVarK.c(this.f);
            x0(this.f, i, bArrW);
        }
        long jU0 = u0() - j;
        org.eclipse.jgit.transport.C1320c0 c1320c0D = D(this.f, null, null);
        c1320c0D.W0(j);
        c1320c0D.Y0(i);
        c1320c0D.X0(jU0);
        K(c1320c0D);
        if (bArrW != null) {
            L(c1320c0D, i, bArrW);
        }
        b(c1320c0D);
        if (A()) {
            this.z.add(c1320c0D);
        }
    }

    public boolean z() {
        return this.p;
    }

    /* renamed from: org.eclipse.jgit.transport.a0$b */
    public static class b {
        public final org.eclipse.jgit.transport.AbstractC1314a0.f a;
        public e60.M b;
        public byte[] c;
        public org.eclipse.jgit.transport.AbstractC1314a0.b d;
        public org.eclipse.jgit.transport.AbstractC1314a0.f e;

        public b() {
            this.a = null;
        }

        public org.eclipse.jgit.transport.AbstractC1314a0.b a() {
            org.eclipse.jgit.transport.AbstractC1314a0.b bVar = this.d;
            if (bVar != null && bVar.e == null) {
                bVar.c = null;
                this.d = bVar.d;
            }
            if (this.e != null) {
                return new org.eclipse.jgit.transport.AbstractC1314a0.b(this);
            }
            org.eclipse.jgit.transport.AbstractC1314a0.b bVar2 = this.d;
            if (bVar2 != null) {
                return new org.eclipse.jgit.transport.AbstractC1314a0.b(bVar2);
            }
            return null;
        }

        public b(org.eclipse.jgit.transport.AbstractC1314a0.b bVar) {
            this.d = bVar;
            org.eclipse.jgit.transport.AbstractC1314a0.f fVar = bVar.e;
            this.a = fVar;
            bVar.e = fVar.c;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.a0$c */
    public class c extends java.io.InputStream {
        public final java.util.zip.Inflater a = e60.H.a();
        public final byte[] b = new byte[512];
        public org.eclipse.jgit.transport.AbstractC1314a0.e c;
        public long d;
        public long e;
        public int f;

        public c() {
        }

        public void a(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, long j) throws java.io.IOException {
            this.c = eVar;
            this.d = j;
            this.e = 0L;
            int iJ = org.eclipse.jgit.transport.AbstractC1314a0.this.j(eVar, 1);
            this.f = iJ;
            java.util.zip.Inflater inflater = this.a;
            org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0 = org.eclipse.jgit.transport.AbstractC1314a0.this;
            inflater.setInput(abstractC1314a0.h, iJ, abstractC1314a0.k);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            if (read(this.b) != -1 || this.e != this.d) {
                throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().G8, P50.a.d().Qd));
            }
            int remaining = org.eclipse.jgit.transport.AbstractC1314a0.this.k - this.a.getRemaining();
            if (remaining > 0) {
                org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0 = org.eclipse.jgit.transport.AbstractC1314a0.this;
                abstractC1314a0.M(this.c, abstractC1314a0.h, this.f, remaining);
                org.eclipse.jgit.transport.AbstractC1314a0.this.w0(remaining);
            }
            this.a.reset();
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            if (read(this.b, 0, 1) == 1) {
                return this.b[0] & v60.C1740a.b;
            }
            return -1;
        }

        public void release() {
            this.a.reset();
            e60.H.c(this.a);
        }

        @Override // java.io.InputStream
        public long skip(long j) throws java.util.zip.DataFormatException, java.io.IOException {
            long j2 = 0;
            while (j2 < j) {
                int i = read(this.b, 0, (int) java.lang.Math.min(this.b.length, j - j2));
                if (i <= 0) {
                    break;
                }
                j2 += i;
            }
            return j2;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.util.zip.DataFormatException, java.io.IOException {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    int iInflate = this.a.inflate(bArr, i + i3, i2 - i3);
                    i3 += iInflate;
                    if (this.a.finished()) {
                        break;
                    }
                    if (this.a.needsInput()) {
                        org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0 = org.eclipse.jgit.transport.AbstractC1314a0.this;
                        abstractC1314a0.M(this.c, abstractC1314a0.h, this.f, abstractC1314a0.k);
                        org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a02 = org.eclipse.jgit.transport.AbstractC1314a0.this;
                        abstractC1314a02.w0(abstractC1314a02.k);
                        int iJ = org.eclipse.jgit.transport.AbstractC1314a0.this.j(this.c, 1);
                        this.f = iJ;
                        java.util.zip.Inflater inflater = this.a;
                        org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a03 = org.eclipse.jgit.transport.AbstractC1314a0.this;
                        inflater.setInput(abstractC1314a03.h, iJ, abstractC1314a03.k);
                    } else if (iInflate == 0) {
                        throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().G8, P50.a.d().ad));
                    }
                } catch (java.util.zip.DataFormatException e) {
                    throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().G8, e.getMessage()));
                }
            }
            this.e += i3;
            if (i3 > 0) {
                return i3;
            }
            return -1;
        }
    }
}
