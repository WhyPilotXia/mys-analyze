package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class G extends T50.AbstractC0335c {
    public static final int n = 28;
    public static final long o = 0;
    public static final /* synthetic */ boolean p = false;
    public final java.lang.Object i;
    public volatile U50.AbstractC0411r0 j;
    public volatile U50.A0 k;
    public volatile U50.AbstractC0394i0 l;
    public volatile v60.E m;

    public static class a {
        public final T50.G.a a;
        public final long b;
        public final int c;
        public final int d;
        public final long e;

        public a(T50.G.a aVar, long j, int i, int i2, long j2) {
            this.a = aVar;
            this.b = j;
            this.c = i;
            this.d = i2;
            this.e = j2;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public G(T50.C0338f c0338f, T50.B b) {
        W50.q qVar = W50.q.d;
        super(c0338f, b, qVar);
        this.i = new java.lang.Object();
        int iG = b.g(qVar);
        if (iG > 0) {
            i(iG);
        }
        long jK = b.k(qVar);
        this.f = jK <= 0 ? -1L : jK;
    }

    public static /* synthetic */ T50.g0 N(T50.g0 g0Var) throws java.io.IOException {
        return g0Var;
    }

    public long A(T50.M m, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        long jD = G(m).d(abstractC0782b);
        if (0 < jD) {
            return z(m, jD);
        }
        return -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int B(T50.M m, long j) throws java.io.IOException {
        byte[] bArr = m.c;
        while (true) {
            U(j, bArr, 0, 20, m);
            int i = bArr[0] & v60.C1740a.b;
            int i2 = (i >> 4) & 7;
            int i3 = 1;
            if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                break;
            }
            if (i2 == 6) {
                while ((i & 128) != 0) {
                    int i4 = bArr[i3] & v60.C1740a.b;
                    i3++;
                    i = i4;
                }
                int i5 = i3 + 1;
                byte b = bArr[i3];
                int i6 = b & v60.C1740a.b;
                long j2 = b & 127;
                while ((i6 & 128) != 0) {
                    int i7 = i5 + 1;
                    i6 = bArr[i5] & v60.C1740a.b;
                    j2 = ((j2 + 1) << 7) + (r0 & 127);
                    i5 = i7;
                }
                j -= j2;
            } else {
                if (i2 != 7) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i2)));
                }
                while ((i & 128) != 0) {
                    int i8 = bArr[i3] & v60.C1740a.b;
                    i3++;
                    i = i8;
                }
                U(j + i3, bArr, 0, 20, m);
                j = t(m, e60.M.v0(bArr));
            }
        }
    }

    public T50.B C() {
        return this.c;
    }

    public U50.AbstractC0411r0 D(T50.M m) throws java.io.IOException {
        return G(m);
    }

    public U50.A0 E(T50.M m) throws java.io.IOException {
        if (this.k != null) {
            return this.k;
        }
        synchronized (this.i) {
            try {
                if (this.k != null) {
                    return this.k;
                }
                final U50.AbstractC0411r0 abstractC0411r0G = G(m);
                final T50.b0.b bVar = new T50.b0.b(this.c.u(W50.q.e));
                U50.A0 a0 = (U50.A0) this.a.o(bVar, 0L, new T50.C0338f.d() { // from class: T50.C
                    @Override // T50.C0338f.d
                    public final T50.C0338f.c load() {
                        return this.a.M(bVar, abstractC0411r0G);
                    }
                }).a();
                if (this.k == null && a0 != null) {
                    this.k = a0;
                }
                return this.k;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean F(T50.M m, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        long jD = G(m).d(abstractC0782b);
        return 0 < jD && !H(jD);
    }

    public final U50.AbstractC0411r0 G(final T50.M m) throws java.io.IOException {
        if (this.j != null) {
            return this.j;
        }
        if (this.g) {
            throw new H50.D(d(), this.h);
        }
        e60.n0.V().g(new T50.C0333a(this));
        synchronized (this.i) {
            if (this.j != null) {
                return this.j;
            }
            try {
                final T50.b0 b0VarU = this.c.u(W50.q.e);
                U50.AbstractC0411r0 abstractC0411r0 = (U50.AbstractC0411r0) this.a.o(b0VarU, 0L, new T50.C0338f.d() { // from class: T50.D
                    @Override // T50.C0338f.d
                    public final T50.C0338f.c load() {
                        return this.a.K(m, b0VarU);
                    }
                }).a();
                if (this.j == null && abstractC0411r0 != null) {
                    this.j = abstractC0411r0;
                }
                return this.j;
            } catch (java.io.IOException e) {
                this.g = true;
                this.h = e;
                throw e;
            }
        }
    }

    public boolean H(long j) {
        boolean zC;
        v60.E e = this.m;
        if (e == null) {
            return false;
        }
        synchronized (e) {
            zC = e.c(j);
        }
        return zC;
    }

    public final boolean I() {
        return this.c.q() == T50.AbstractC0348p.d.UNREACHABLE_GARBAGE;
    }

    public boolean J() {
        return this.j != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        r12 = r3;
        r15 = 0;
        r3 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f3, code lost:
    
        r6 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f4, code lost:
    
        if (r12 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f6, code lost:
    
        r9 = s(r19 + r11, (int) r6, r26);
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016f, code lost:
    
        if (r6 >= r26.z()) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0171, code lost:
    
        r1 = s(r19 + r11, (int) r6, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0179, code lost:
    
        if (r1 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0180, code lost:
    
        return new e60.U.b(r3, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0190, code lost:
    
        return new T50.e0(r3, r6, r19, r11, r25, r26.d);
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0162 A[Catch: DataFormatException -> 0x0089, TRY_ENTER, TryCatch #0 {DataFormatException -> 0x0089, blocks: (B:6:0x0014, B:7:0x0029, B:18:0x003e, B:50:0x011c, B:47:0x0108, B:49:0x010c, B:72:0x0162, B:73:0x0167, B:21:0x0073, B:23:0x007f, B:28:0x0091, B:29:0x00a8, B:30:0x00a9, B:31:0x00b7, B:33:0x00bb, B:36:0x00d0, B:38:0x00dc, B:39:0x00e1, B:42:0x00f6, B:74:0x0168, B:76:0x0171, B:78:0x017b, B:80:0x0181, B:82:0x0191), top: B:88:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e60.U O(T50.M m, long j) throws java.io.IOException {
        long j2;
        int i;
        int i2;
        int i3;
        long jT;
        T50.G.a aVar;
        int i4;
        try {
            byte[] bArr = m.c;
            byte[] bArrS = null;
            j2 = j;
            T50.G.a aVar2 = null;
            while (true) {
                try {
                    U(j2, bArr, 0, 20, m);
                    byte b = bArr[0];
                    int i5 = b & v60.C1740a.b;
                    int i6 = 7;
                    i = (i5 >> 4) & 7;
                    int i7 = 1;
                    long j3 = b & 15;
                    int i8 = 1;
                    int i9 = 4;
                    while ((i5 & 128) != 0) {
                        long j4 = j3;
                        int i10 = i7;
                        int i11 = i8 + 1;
                        int i12 = bArr[i8] & v60.C1740a.b;
                        j3 = ((r4 & 127) << i9) + j4;
                        i6 = 7;
                        i9 += 7;
                        i7 = i10;
                        i8 = i11;
                        i5 = i12;
                    }
                    if (i == i7 || i == 2 || i == 3 || i == 4) {
                        break;
                    }
                    if (i == 6) {
                        long j5 = j3;
                        i3 = i7;
                        byte b2 = bArr[i8];
                        int i13 = b2 & v60.C1740a.b;
                        long j6 = b2 & 127;
                        int i14 = i8 + 1;
                        while ((i13 & 128) != 0) {
                            i13 = bArr[i14] & v60.C1740a.b;
                            j6 = ((j6 + 1) << i6) + (r2 & 127);
                            i14++;
                            i6 = 7;
                        }
                        jT = j2 - j6;
                        aVar = new T50.G.a(aVar2, j2, (int) j5, i14, jT);
                        if (j5 != aVar.c) {
                            break;
                        }
                        T50.C0336d.a aVarA = m.U0().a(this.b, jT);
                        if (aVarA != null) {
                            i4 = aVarA.c;
                            bArrS = aVarA.d;
                            break;
                        }
                        j2 = jT;
                        aVar2 = aVar;
                    } else {
                        if (i != i6) {
                            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i)));
                        }
                        U(j2 + i8, bArr, 0, 20, m);
                        jT = t(m, e60.M.v0(bArr));
                        long j7 = j3;
                        i3 = i7;
                        aVar = new T50.G.a(aVar2, j2, (int) j3, i8 + 20, jT);
                        if (j7 != aVar.c) {
                            break;
                        }
                        T50.C0336d.a aVarA2 = m.U0().a(this.b, jT);
                        if (aVarA2 != null) {
                            i4 = aVarA2.c;
                            bArrS = aVarA2.d;
                            break;
                        }
                        j2 = jT;
                        aVar2 = aVar;
                    }
                    if (bArrS != null) {
                        throw new H50.C0257s();
                    }
                    int i15 = i2;
                    while (true) {
                        if (i15 != 0) {
                            i15 = 0;
                        } else if (aVar2.a == null) {
                            m.U0().i(this.b, aVar2.e, i, bArrS);
                        }
                        long j8 = aVar2.b;
                        try {
                            byte[] bArrS2 = s(aVar2.d + j8, aVar2.c, m);
                            if (bArrS2 == null) {
                                throw new H50.C0257s();
                            }
                            long jF = W50.b.f(bArrS2);
                            if (2147483647L <= jF) {
                                throw new H50.C0257s.a();
                            }
                            try {
                                byte[] bArr2 = new byte[(int) jF];
                                W50.b.b(bArrS, bArrS2, bArr2);
                                aVar2 = aVar2.a;
                                if (aVar2 == null) {
                                    return new e60.U.b(i, bArr2);
                                }
                                bArrS = bArr2;
                            } catch (java.lang.OutOfMemoryError e) {
                                throw new H50.C0257s.c(e);
                            }
                        } catch (java.util.zip.DataFormatException e2) {
                            e = e2;
                            j2 = j8;
                            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(j2), d()), e);
                        }
                    }
                } catch (java.util.zip.DataFormatException e3) {
                    e = e3;
                }
            }
            aVar2 = aVar;
            i2 = i3;
            i = i4;
            if (bArrS != null) {
            }
        } catch (java.util.zip.DataFormatException e4) {
            e = e4;
            j2 = j;
        }
    }

    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final T50.C0338f.c<U50.AbstractC0394i0> L(T50.M m, T50.b0 b0Var, U50.AbstractC0411r0 abstractC0411r0, U50.A0 a0) throws java.io.IOException {
        m.e.c++;
        long jNanoTime = java.lang.System.nanoTime();
        java.lang.Throwable th = null;
        try {
            T50.g0 g0VarB = m.d.B(this.c, W50.q.g);
            try {
                try {
                    java.io.InputStream inputStreamNewInputStream = java.nio.channels.Channels.newInputStream(g0VarB);
                    int iV1 = g0VarB.v1();
                    if (iV1 > 0 && iV1 < 8192) {
                        iV1 *= 8192 / iV1;
                    } else if (iV1 <= 0) {
                        iV1 = 8192;
                    }
                    U50.AbstractC0394i0 abstractC0394i0M = U50.AbstractC0394i0.m(new java.io.BufferedInputStream(inputStreamNewInputStream, iV1), abstractC0411r0, a0);
                    long jPosition = g0VarB.position();
                    T50.N.a aVar = m.e;
                    aVar.d += jPosition;
                    aVar.e += T50.AbstractC0335c.c(jNanoTime);
                    this.l = abstractC0394i0M;
                    T50.C0338f.c<U50.AbstractC0394i0> cVar = new T50.C0338f.c<>(b0Var, 0L, jPosition, abstractC0394i0M);
                    g0VarB.close();
                    return cVar;
                } catch (java.lang.Throwable th2) {
                    long jPosition2 = g0VarB.position();
                    T50.N.a aVar2 = m.e;
                    aVar2.d += jPosition2;
                    aVar2.e += T50.AbstractC0335c.c(jNanoTime);
                    throw th2;
                }
            } finally {
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (java.io.EOFException e) {
                throw new java.io.IOException(java.text.MessageFormat.format(T50.c0.d().e, this.c.j(W50.q.g)), e);
            } catch (java.io.IOException e2) {
                throw new java.io.IOException(java.text.MessageFormat.format(T50.c0.d().c, this.c.j(W50.q.g)), e2);
            }
        }
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final T50.C0338f.c<U50.AbstractC0411r0> K(T50.M m, T50.b0 b0Var) throws java.io.IOException {
        try {
            m.e.b++;
            long jNanoTime = java.lang.System.nanoTime();
            java.lang.Throwable th = null;
            try {
                T50.g0 g0VarB = m.d.B(this.c, W50.q.e);
                try {
                    java.io.InputStream inputStreamNewInputStream = java.nio.channels.Channels.newInputStream(g0VarB);
                    int iV1 = g0VarB.v1();
                    if (iV1 > 0 && iV1 < 8192) {
                        iV1 *= 8192 / iV1;
                    } else if (iV1 <= 0) {
                        iV1 = 8192;
                    }
                    U50.AbstractC0411r0 abstractC0411r0T = U50.AbstractC0411r0.t(new java.io.BufferedInputStream(inputStreamNewInputStream, iV1));
                    m.e.d += g0VarB.position();
                    this.j = abstractC0411r0T;
                    T50.C0338f.c<U50.AbstractC0411r0> cVar = new T50.C0338f.c<>(b0Var, 0L, abstractC0411r0T.h() * 28, abstractC0411r0T);
                    g0VarB.close();
                    m.e.e += T50.AbstractC0335c.c(jNanoTime);
                    return cVar;
                } finally {
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null == th2) {
                    throw null;
                }
                try {
                    th.addSuppressed(th2);
                    throw null;
                } catch (java.lang.Throwable th3) {
                    m.e.e += T50.AbstractC0335c.c(jNanoTime);
                    throw th3;
                }
            }
        } catch (java.io.EOFException e) {
            throw new java.io.IOException(java.text.MessageFormat.format(T50.c0.d().e, this.c.j(W50.q.e)), e);
        } catch (java.io.IOException e2) {
            throw new java.io.IOException(java.text.MessageFormat.format(T50.c0.d().c, this.c.j(W50.q.e)), e2);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final T50.C0338f.c<U50.A0> M(T50.b0 b0Var, U50.AbstractC0411r0 abstractC0411r0) {
        U50.A0 a0 = new U50.A0(abstractC0411r0);
        this.k = a0;
        return new T50.C0338f.c<>(b0Var, 0L, abstractC0411r0.h() * 8, a0);
    }

    public final java.nio.ByteBuffer S(W50.r rVar, T50.g0 g0Var) {
        int iB = b(g0Var);
        byte[] bArrB = rVar.b();
        if (iB > bArrB.length) {
            bArrB = new byte[iB];
        }
        return java.nio.ByteBuffer.wrap(bArrB, 0, iB);
    }

    public final java.io.IOException T() {
        this.g = true;
        java.io.IOException iOException = new java.io.IOException(java.text.MessageFormat.format(P50.a.d().I8, d()));
        this.h = iOException;
        return iOException;
    }

    public final void U(long j, byte[] bArr, int i, int i2, T50.M m) throws java.io.IOException {
        if (m.w0(this, j, bArr, i, i2) != i2) {
            throw new java.io.EOFException();
        }
    }

    public void V(T50.r rVar, long j, T50.M m, U50.A0 a0) throws java.io.IOException {
        rVar.g = j;
        byte[] bArr = m.c;
        U(j, bArr, 0, 20, m);
        int i = bArr[0] & v60.C1740a.b;
        int i2 = 7;
        int i3 = (i >> 4) & 7;
        int i4 = 1;
        while ((i & 128) != 0) {
            int i5 = bArr[i4] & v60.C1740a.b;
            i4++;
            i = i5;
            i2 = 7;
        }
        long jB = a0.b(j, this.f - 20) - j;
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            rVar.f = 1;
            rVar.i = null;
            rVar.h = jB - i4;
            return;
        }
        if (i3 != 6) {
            if (i3 != i2) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i3)));
            }
            long j2 = i4;
            U(j + j2, bArr, 0, 20, m);
            rVar.f = 0;
            rVar.i = e60.M.v0(bArr);
            rVar.h = (jB - j2) - 20;
            return;
        }
        int i6 = i4 + 1;
        byte b = bArr[i4];
        int i7 = b & v60.C1740a.b;
        long j3 = b & 127;
        while ((i7 & 128) != 0) {
            int i8 = i6 + 1;
            int i9 = bArr[i6] & v60.C1740a.b;
            j3 = ((j3 + 1) << i2) + (r1 & 127);
            i6 = i8;
            i7 = i9;
            i2 = 7;
        }
        rVar.f = 0;
        rVar.i = a0.c(j - j3);
        rVar.h = jB - i6;
    }

    public void W(T50.M m, java.util.Set<e60.M> set, e60.C0780a c0780a, int i) throws java.io.IOException {
        G(m).u(set, c0780a, i);
    }

    public final void X(long j) {
        v60.E e = this.m;
        if (e == null) {
            synchronized (this.i) {
                try {
                    e = this.m;
                    if (e == null) {
                        e = new v60.E();
                        this.m = e;
                    }
                } finally {
                }
            }
        }
        synchronized (e) {
            e.a(j);
        }
    }

    public void Y(U50.AbstractC0411r0 abstractC0411r0) {
        this.a.z(this.c.u(W50.q.e), abstractC0411r0.h() * 28, abstractC0411r0);
        this.j = abstractC0411r0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:61|(6:(1:63)(4:65|(2:66|(5:132|91|(2:95|92)|147|94)(0))|68|(6:74|138|75|76|77|78)(2:72|73))|138|75|76|77|78)|134|68|(1:70)|74) */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01be, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0224  */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23, types: [T50.s] */
    /* JADX WARN: Type inference failed for: r8v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o(W50.r rVar, T50.C0350s c0350s, boolean z, T50.M m) throws java.lang.UnsupportedOperationException, java.io.IOException, H50.L {
        long j;
        T50.C0350s c0350s2;
        T50.C0350s c0350s3;
        long jC;
        long j2;
        long j3;
        T50.C0337e c0337e;
        T50.C0350s c0350s4;
        long j4;
        byte[] bArr;
        ?? r8;
        long j5;
        int i;
        T50.G g = this;
        T50.C0350s c0350s5 = c0350s;
        T50.M m2 = m;
        java.util.zip.CRC32 crc32 = z ? new java.util.zip.CRC32() : null;
        java.util.zip.CRC32 crc322 = z ? new java.util.zip.CRC32() : null;
        byte[] bArrB = rVar.b();
        try {
            U(c0350s5.F, bArrB, 0, 20, m);
            int i2 = 0;
            byte b = bArrB[0];
            int i3 = b & v60.C1740a.b;
            int i4 = (i3 >> 4) & 7;
            long j6 = b & 15;
            int i5 = 4;
            int i6 = 1;
            long j7 = j6;
            while ((i3 & 128) != 0) {
                byte[] bArr2 = bArrB;
                int i7 = bArr2[i6] & v60.C1740a.b;
                long j8 = (r10 & 127) << i5;
                i5 += 7;
                m2 = m;
                crc322 = crc322;
                bArrB = bArr2;
                i6++;
                i3 = i7;
                i2 = 0;
                j7 = j8 + j7;
                c0350s5 = c0350s5;
                g = this;
            }
            if (i4 == 6) {
                while (true) {
                    i = i6 + 1;
                    if ((bArrB[i6] & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                        break;
                    } else {
                        i6 = i;
                    }
                }
                if (z) {
                    crc32.update(bArrB, i2, i);
                    crc322.update(bArrB, i2, i);
                }
                i6 = i;
                j = j7;
            } else if (i4 == 7) {
                if (z) {
                    crc32.update(bArrB, i2, i6);
                    crc322.update(bArrB, i2, i6);
                }
                j = j7;
                U(c0350s5.F + i6, bArrB, 0, 20, m);
                if (z) {
                    crc32.update(bArrB, i2, 20);
                    crc322.update(bArrB, i2, 20);
                }
                i6 += 20;
            } else {
                j = j7;
                if (z) {
                    crc32.update(bArrB, i2, i6);
                    crc322.update(bArrB, i2, i6);
                }
            }
            long j9 = c0350s5.F + i6;
            long j10 = c0350s5.G;
            java.util.zip.CRC32 crc323 = crc322;
            byte[] bArr3 = bArrB;
            long j11 = j9;
            try {
                T50.C0337e c0337eH1 = m.H1(this, j9, j10);
                if (z) {
                    try {
                        if (g.G(m2).n()) {
                            jC = g.G(m2).c(c0350s5);
                            if (c0337eH1 != null) {
                                j2 = j10;
                                c0337eH1.e(crc32, j11, (int) j2);
                            } else {
                                j2 = j10;
                                long j12 = j2;
                                long j13 = j11;
                                while (j12 > 0) {
                                    byte[] bArr4 = bArr3;
                                    long j14 = j13;
                                    int iMin = (int) java.lang.Math.min(j12, bArr4.length);
                                    U(j14, bArr4, 0, iMin, m);
                                    crc32.update(bArr4, 0, iMin);
                                    long j15 = iMin;
                                    bArr3 = bArr4;
                                    j2 = j2;
                                    c0337eH1 = c0337eH1;
                                    g = this;
                                    c0350s5 = c0350s;
                                    j13 = j14 + j15;
                                    j12 -= j15;
                                }
                            }
                            if (crc32.getValue() != jC) {
                                g.X(c0350s5.F);
                                throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0350s5.F), d()));
                            }
                            j3 = j2;
                            c0337e = c0337eH1;
                            c0350s4 = c0350s5;
                            j4 = j11;
                            bArr = bArr3;
                        }
                        if (c0337e == null) {
                            rVar.o(c0350s4, j);
                            c0337e.h(rVar, j4, (int) j3);
                            return;
                        }
                        long j16 = j;
                        long j17 = j3;
                        long j18 = j4;
                        if (j17 <= bArr.length) {
                            if (!z) {
                                long j19 = j18;
                                long j20 = j17;
                                while (j20 > 0) {
                                    int iMin2 = (int) java.lang.Math.min(j20, bArr.length);
                                    U(j19, bArr, 0, iMin2, m);
                                    long j21 = iMin2;
                                    j19 += j21;
                                    j20 -= j21;
                                    bArr = bArr;
                                }
                            }
                            byte[] bArr5 = bArr;
                            rVar.o(c0350s4, j16);
                            rVar.write(bArr5, 0, (int) j17);
                            return;
                        }
                        rVar.o(c0350s4, j16);
                        long j22 = j18;
                        while (j17 > 0) {
                            int iMin3 = (int) java.lang.Math.min(j17, bArr.length);
                            U(j22, bArr, 0, iMin3, m);
                            java.util.zip.CRC32 crc324 = crc323;
                            if (z) {
                                crc324.update(bArr, 0, iMin3);
                            }
                            rVar.write(bArr, 0, iMin3);
                            long j23 = iMin3;
                            j22 += j23;
                            j17 -= j23;
                            crc323 = crc324;
                        }
                        if (z && crc323.getValue() != jC) {
                            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0350s4.F), d()));
                        }
                        return;
                    } catch (java.io.IOException e) {
                        e = e;
                        c0350s3 = c0350s;
                        throw new H50.L(c0350s3, e);
                    } catch (java.util.zip.DataFormatException e2) {
                        e = e2;
                        c0350s2 = c0350s;
                        X(c0350s2.F);
                        throw new H50.L(c0350s2, new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0350s2.F), d()), e));
                    }
                }
                long j24 = j10;
                c0337e = c0337eH1;
                byte[] bArr6 = bArr3;
                if (z) {
                    java.util.zip.Inflater inflaterK1 = m.k1();
                    byte[] bArr7 = new byte[1024];
                    try {
                        if (c0337e != null) {
                            c0337e.a(inflaterK1, bArr7, j11, (int) j24);
                            j5 = j24;
                        } else {
                            long j25 = j24;
                            long j26 = j11;
                            r8 = j24;
                            while (true) {
                                j5 = r8;
                                if (j25 > 0) {
                                    try {
                                        long j27 = r8;
                                        byte[] bArr8 = bArr6;
                                        int iMin4 = (int) java.lang.Math.min(j25, bArr6.length);
                                        long j28 = j25;
                                        byte[] bArr9 = bArr7;
                                        long j29 = j11;
                                        U(j26, bArr8, 0, iMin4, m);
                                        crc32.update(bArr8, 0, iMin4);
                                        inflaterK1.setInput(bArr8, 0, iMin4);
                                        for (int i8 = 0; inflaterK1.inflate(bArr9, i8, 1024) > 0; i8 = 0) {
                                        }
                                        long j31 = iMin4;
                                        j26 += j31;
                                        j25 = j28 - j31;
                                        bArr6 = bArr8;
                                        bArr7 = bArr9;
                                        r8 = j27;
                                        j11 = j29;
                                    } catch (java.io.IOException e3) {
                                        e = e3;
                                        c0350s3 = r8;
                                        throw new H50.L(c0350s3, e);
                                    } catch (java.util.zip.DataFormatException e4) {
                                        e = e4;
                                        c0350s2 = r8;
                                        X(c0350s2.F);
                                        throw new H50.L(c0350s2, new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0350s2.F), d()), e));
                                    }
                                }
                            }
                            if (inflaterK1.finished() || inflaterK1.getBytesRead() != j5) {
                                r8 = c0350s;
                                X(r8.F);
                                throw new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().Qa, java.lang.Long.valueOf(r8.F)));
                            }
                            jC = crc32.getValue();
                            j3 = j5;
                            j4 = j11;
                            c0350s4 = c0350s;
                            bArr = bArr6;
                        }
                        X(r8.F);
                        throw new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().Qa, java.lang.Long.valueOf(r8.F)));
                    } catch (java.io.IOException e5) {
                        e = e5;
                        c0350s3 = r8;
                        throw new H50.L(c0350s3, e);
                    } catch (java.util.zip.DataFormatException e6) {
                        e = e6;
                        c0350s2 = r8;
                        X(c0350s2.F);
                        throw new H50.L(c0350s2, new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c0350s2.F), d()), e));
                    }
                    if (inflaterK1.finished()) {
                    }
                    r8 = c0350s;
                } else {
                    j3 = j24;
                    j4 = j11;
                    c0350s4 = c0350s;
                    bArr = bArr6;
                    jC = -1;
                }
                if (c0337e == null) {
                }
            } catch (java.io.IOException e7) {
                e = e7;
                c0350s3 = c0350s5;
            } catch (java.util.zip.DataFormatException e8) {
                e = e8;
                c0350s2 = c0350s5;
            }
        } catch (java.io.IOException e9) {
            throw new H50.L(c0350s5, e9);
        }
    }

    public void p(W50.r rVar, T50.M m) throws java.io.IOException {
        if (this.f == -1) {
            m.E1(this, 0L);
            m.f2();
        }
        try {
            T50.g0 g0VarB = m.d.B(this.c, W50.q.d);
            try {
                int iD = m.c1().d();
                if (iD > 0) {
                    g0VarB.G0(iD);
                }
                if (this.a.E(this.f)) {
                    r(rVar, m, g0VarB);
                } else {
                    q(rVar, g0VarB);
                }
                if (g0VarB != null) {
                    g0VarB.close();
                }
            } finally {
            }
        } finally {
        }
    }

    public final long q(W50.r rVar, T50.g0 g0Var) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferS = S(rVar, g0Var);
        long j = this.f - 32;
        long j2 = 12;
        boolean z = false;
        while (0 < j) {
            T50.C0337e c0337e = (T50.C0337e) this.a.e(this.b, a(j2));
            if (c0337e != null) {
                if (c0337e.g() <= ((int) (j2 - c0337e.b))) {
                    throw T();
                }
                int iMin = (int) java.lang.Math.min(c0337e.g() - r6, j);
                c0337e.h(rVar, j2, iMin);
                long j3 = iMin;
                j2 += j3;
                j -= j3;
                g0Var.position(j2);
            } else {
                int i = z ? 0 : 12;
                byteBufferS.position(0);
                if (T50.AbstractC0335c.g(g0Var, byteBufferS) <= i) {
                    throw T();
                }
                int iMin2 = (int) java.lang.Math.min(r7 - i, j);
                rVar.write(byteBufferS.array(), i, iMin2);
                long j4 = iMin2;
                j2 += j4;
                j -= j4;
            }
            z = true;
        }
        return j2;
    }

    public final void r(W50.r rVar, T50.M m, final T50.g0 g0Var) throws java.io.IOException {
        long j = this.f - 32;
        long j2 = 12;
        while (0 < j) {
            T50.C0337e c0337eN = this.a.n(this, j2, m, new T50.C0338f.b() { // from class: T50.E
                @Override // T50.C0338f.b
                public final T50.g0 get() {
                    return T50.G.N(g0Var);
                }
            });
            if (c0337eN.g() <= ((int) (j2 - c0337eN.b))) {
                throw T();
            }
            int iMin = (int) java.lang.Math.min(c0337eN.g() - r3, j);
            c0337eN.h(rVar, j2, iMin);
            long j3 = iMin;
            j2 += j3;
            j -= j3;
        }
    }

    public final byte[] s(long j, int i, T50.M m) throws java.util.zip.DataFormatException, java.io.IOException {
        try {
            byte[] bArr = new byte[i];
            if (m.g1(this, j, bArr, false) == i) {
                return bArr;
            }
            throw new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().Qa, java.lang.Long.valueOf(j)));
        } catch (java.lang.OutOfMemoryError unused) {
            return null;
        }
    }

    public final long t(T50.M m, e60.M m2) throws java.io.IOException {
        long jD = G(m).d(m2);
        if (jD >= 0) {
            return jD;
        }
        throw new H50.C0260v(m2, P50.a.d().r7);
    }

    public long u(T50.M m, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return G(m).d(abstractC0782b);
    }

    public e60.U v(T50.M m, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        long jD = G(m).d(abstractC0782b);
        if (0 >= jD || H(jD)) {
            return null;
        }
        return O(m, jD);
    }

    public U50.AbstractC0394i0 w(final T50.M m) throws java.io.IOException {
        if (this.g || I()) {
            return null;
        }
        T50.B b = this.c;
        W50.q qVar = W50.q.g;
        if (!b.v(qVar)) {
            return null;
        }
        if (this.l != null) {
            return this.l;
        }
        synchronized (this.i) {
            try {
                if (this.l != null) {
                    return this.l;
                }
                final U50.AbstractC0411r0 abstractC0411r0G = G(m);
                final U50.A0 a0E = E(m);
                final T50.b0 b0VarU = this.c.u(qVar);
                U50.AbstractC0394i0 abstractC0394i0 = (U50.AbstractC0394i0) this.a.o(b0VarU, 0L, new T50.C0338f.d() { // from class: T50.F
                    @Override // T50.C0338f.d
                    public final T50.C0338f.c load() {
                        return this.a.L(m, b0VarU, abstractC0411r0G, a0E);
                    }
                }).a();
                if (this.l == null && abstractC0394i0 != null) {
                    this.l = abstractC0394i0;
                }
                return this.l;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public byte[] x(T50.M m, long j) throws java.util.zip.DataFormatException, java.io.IOException {
        byte[] bArr = new byte[32];
        m.g1(this, j, bArr, true);
        return bArr;
    }

    public long y(T50.M m) throws java.io.IOException {
        return G(m).h();
    }

    public long z(T50.M m, long j) throws java.io.IOException {
        long j2;
        byte[] bArr = m.c;
        U(j, bArr, 0, 20, m);
        byte b = bArr[0];
        int i = b & v60.C1740a.b;
        int i2 = (i >> 4) & 7;
        long j3 = b & 15;
        int i3 = 4;
        int i4 = 1;
        while ((i & 128) != 0) {
            int i5 = i4 + 1;
            int i6 = bArr[i4] & v60.C1740a.b;
            j3 += (r9 & 127) << i3;
            i3 += 7;
            i4 = i5;
            i = i6;
        }
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return j3;
        }
        if (i2 == 6) {
            int i7 = i4 + 1;
            int i8 = bArr[i4] & v60.C1740a.b;
            while ((i8 & 128) != 0) {
                i8 = bArr[i7] & v60.C1740a.b;
                i7++;
            }
            j2 = j + i7;
        } else {
            if (i2 != 7) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Uc, java.lang.Integer.valueOf(i2)));
            }
            j2 = j + i4 + 20;
        }
        try {
            return W50.b.f(x(m, j2));
        } catch (java.util.zip.DataFormatException e) {
            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(j), d()), e);
        }
    }
}
