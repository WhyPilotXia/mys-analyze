package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f2 {
    public static volatile /* synthetic */ int[] N;
    public static volatile /* synthetic */ int[] O;
    public boolean A;
    public java.util.Set<e60.M> B;
    public final m60.H C;
    public final m60.H D;
    public final m60.H E;
    public final m60.H F;
    public final m60.I G;
    public boolean J;
    public p60.b K;
    public org.eclipse.jgit.transport.E L;
    public W50.e M;
    public final e60.n0 a;
    public final m60.O b;
    public p60.C1432a c;
    public org.eclipse.jgit.transport.C1363q1 d;
    public int e;
    public w60.h g;
    public boolean h;
    public java.io.InputStream i;
    public org.eclipse.jgit.transport.f2.k j;
    public org.eclipse.jgit.transport.C1323d0 k;
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> n;
    public boolean q;
    public java.lang.String u;
    public int y;
    public java.lang.Boolean z;
    public boolean f = true;
    public java.io.OutputStream l = w60.p.a;
    public org.eclipse.jgit.transport.f2.c m = new org.eclipse.jgit.transport.f2.f(this, null);
    public org.eclipse.jgit.transport.InterfaceC1373u0 o = org.eclipse.jgit.transport.InterfaceC1373u0.a;
    public org.eclipse.jgit.transport.InterfaceC1316b p = org.eclipse.jgit.transport.InterfaceC1316b.a;
    public org.eclipse.jgit.transport.T0 r = org.eclipse.jgit.transport.T0.a;
    public org.eclipse.jgit.transport.InterfaceC1359p0 s = org.eclipse.jgit.transport.InterfaceC1359p0.a;
    public org.eclipse.jgit.transport.InterfaceC1341j0 t = org.eclipse.jgit.transport.InterfaceC1341j0.a;
    public java.util.Set<e60.M> v = new java.util.HashSet();
    public final java.util.Set<m60.J> w = new java.util.HashSet();
    public final java.util.Set<m60.J> x = new java.util.HashSet();
    public org.eclipse.jgit.transport.f2.j H = new org.eclipse.jgit.transport.f2.a();
    public org.eclipse.jgit.transport.K.a I = org.eclipse.jgit.transport.K.a.OFF;

    public static final class a implements org.eclipse.jgit.transport.f2.j {
        @Override // org.eclipse.jgit.transport.f2.j
        public void a(org.eclipse.jgit.transport.f2 f2Var, java.util.List<e60.M> list) throws java.io.IOException {
            if (!f2Var.Z()) {
                new org.eclipse.jgit.transport.f2.g().a(f2Var, list);
            } else if (!list.isEmpty()) {
                throw new org.eclipse.jgit.transport.o2(list.iterator().next());
            }
        }
    }

    public static final class b implements org.eclipse.jgit.transport.f2.j {
        @Override // org.eclipse.jgit.transport.f2.j
        public void a(org.eclipse.jgit.transport.f2 f2Var, java.util.List<e60.M> list) throws java.io.IOException {
        }
    }

    public interface c {
        void a(java.lang.String str) throws java.io.IOException;
    }

    @java.lang.Deprecated
    public static class d {
        public final c60.C0573b a;

        public d(java.lang.String str) {
            try {
                this.a = c60.C0573b.a(str);
            } catch (H50.F e) {
                throw new java.io.UncheckedIOException(e);
            }
        }

        public java.lang.String a() {
            return this.a.d();
        }

        public java.util.Set<java.lang.String> b() {
            if (this.a.b() == null) {
                return this.a.c();
            }
            java.util.HashSet hashSet = new java.util.HashSet(this.a.c());
            hashSet.add(c60.C0573b.d + this.a.b());
            return hashSet;
        }
    }

    @java.lang.FunctionalInterface
    public interface e<R> {
        void accept(R r) throws java.io.IOException;
    }

    public class f implements org.eclipse.jgit.transport.f2.c {
        public f() {
        }

        @Override // org.eclipse.jgit.transport.f2.c
        public void a(java.lang.String str) throws java.io.IOException {
            org.eclipse.jgit.transport.f2.k kVar = org.eclipse.jgit.transport.f2.this.j;
            java.util.Objects.requireNonNull(kVar);
            new org.eclipse.jgit.transport.C1326e0(kVar).k("ERR " + str + '\n');
        }

        public /* synthetic */ f(org.eclipse.jgit.transport.f2 f2Var, org.eclipse.jgit.transport.f2.f fVar) {
            this();
        }
    }

    public static final class g implements org.eclipse.jgit.transport.f2.j {
        @Override // org.eclipse.jgit.transport.f2.j
        public void a(org.eclipse.jgit.transport.f2 f2Var, java.util.List<e60.M> list) throws java.io.IOException {
            org.eclipse.jgit.transport.f2.z(f2Var, list, f2Var.H().values());
        }
    }

    public static final class h implements org.eclipse.jgit.transport.f2.j {
        @Override // org.eclipse.jgit.transport.f2.j
        public void a(org.eclipse.jgit.transport.f2 f2Var, java.util.List<e60.M> list) throws java.io.IOException {
            org.eclipse.jgit.transport.f2.z(f2Var, list, f2Var.S().m0().n());
        }
    }

    public enum i {
        ADVERTISED,
        REACHABLE_COMMIT,
        TIP,
        REACHABLE_COMMIT_TIP,
        ANY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.f2.i[] valuesCustom() {
            org.eclipse.jgit.transport.f2.i[] iVarArrValuesCustom = values();
            int length = iVarArrValuesCustom.length;
            org.eclipse.jgit.transport.f2.i[] iVarArr = new org.eclipse.jgit.transport.f2.i[length];
            java.lang.System.arraycopy(iVarArrValuesCustom, 0, iVarArr, 0, length);
            return iVarArr;
        }
    }

    public interface j {
        void a(org.eclipse.jgit.transport.f2 f2Var, java.util.List<e60.M> list) throws java.io.IOException;
    }

    public static class k extends java.io.OutputStream {
        public final java.io.OutputStream a;
        public java.io.OutputStream b = new java.io.ByteArrayOutputStream();

        public k(java.io.OutputStream outputStream) {
            this.a = outputStream;
        }

        public void a() throws java.io.IOException {
            java.io.OutputStream outputStream = this.b;
            java.io.OutputStream outputStream2 = this.a;
            if (outputStream != outputStream2) {
                ((java.io.ByteArrayOutputStream) outputStream).writeTo(outputStream2);
                this.b = this.a;
            }
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            this.b.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws java.io.IOException {
            this.b.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            this.b.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws java.io.IOException {
            this.b.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.b.write(bArr, i, i2);
        }
    }

    public class l implements org.eclipse.jgit.transport.f2.c {
        public l() {
        }

        @Override // org.eclipse.jgit.transport.f2.c
        public void a(java.lang.String str) throws java.io.IOException {
            org.eclipse.jgit.transport.f2.k kVar = org.eclipse.jgit.transport.f2.this.j;
            java.util.Objects.requireNonNull(kVar);
            org.eclipse.jgit.transport.C1321c1 c1321c1 = new org.eclipse.jgit.transport.C1321c1(3, 1000, kVar);
            c1321c1.write(e60.C0805v.b(str));
            c1321c1.flush();
        }

        public /* synthetic */ l(org.eclipse.jgit.transport.f2 f2Var, org.eclipse.jgit.transport.f2.l lVar) {
            this();
        }
    }

    public static final class m implements org.eclipse.jgit.transport.f2.j {
        @Override // org.eclipse.jgit.transport.f2.j
        public void a(org.eclipse.jgit.transport.f2 f2Var, java.util.List<e60.M> list) throws java.io.IOException {
            if (!f2Var.Z()) {
                new org.eclipse.jgit.transport.f2.h().a(f2Var, list);
                return;
            }
            if (list.isEmpty()) {
                return;
            }
            java.util.Set setC0 = org.eclipse.jgit.transport.f2.C0(f2Var.S().m0().n());
            for (e60.M m : list) {
                if (!setC0.contains(m)) {
                    throw new org.eclipse.jgit.transport.o2(m);
                }
            }
        }
    }

    public f2(e60.n0 n0Var) {
        this.a = n0Var;
        m60.O o = new m60.O(n0Var);
        this.b = o;
        o.Q2(false);
        m60.H hX2 = o.x2("WANT");
        this.C = hX2;
        m60.H hX22 = o.x2("PEER_HAS");
        this.D = hX22;
        m60.H hX23 = o.x2("COMMON");
        this.E = hX23;
        m60.H hX24 = o.x2("SATISFIED");
        this.F = hX24;
        o.m0(hX22);
        m60.I i2 = new m60.I();
        this.G = i2;
        i2.add(hX2);
        i2.add(hX22);
        i2.add(hX23);
        i2.add(hX24);
        Z0(null);
    }

    public static java.util.Set<e60.M> C0(java.util.Collection<e60.InterfaceC0783b0> collection) {
        java.util.HashSet hashSet = new java.util.HashSet(collection.size());
        for (e60.InterfaceC0783b0 interfaceC0783b0 : collection) {
            e60.M mA = interfaceC0783b0.a();
            if (mA != null) {
                hashSet.add(mA);
            }
            e60.M mD = interfaceC0783b0.d();
            if (mD != null) {
                hashSet.add(mD);
            }
        }
        return hashSet;
    }

    public static e60.M D0(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.a() != null ? interfaceC0783b0.a() : interfaceC0783b0.d();
    }

    public static void E(org.eclipse.jgit.transport.R0 r0, java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
        e60.InterfaceC0783b0 interfaceC0783b0 = map.get("HEAD");
        if (interfaceC0783b0 == null || !interfaceC0783b0.i()) {
            return;
        }
        r0.a("HEAD", interfaceC0783b0.g().getName());
    }

    public static java.util.stream.Stream<e60.InterfaceC0783b0> Y(java.util.Collection<e60.InterfaceC0783b0> collection) {
        final java.util.function.Predicate<? super e60.InterfaceC0783b0> predicate = new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.Q1
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return org.eclipse.jgit.transport.f2.l0((e60.InterfaceC0783b0) obj);
            }
        };
        final java.util.function.Predicate<? super e60.InterfaceC0783b0> predicate2 = new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.R1
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return org.eclipse.jgit.transport.f2.m0((e60.InterfaceC0783b0) obj);
            }
        };
        return java.util.stream.Stream.concat(collection.stream().filter(predicate), java.util.stream.Stream.concat(collection.stream().filter(predicate2), collection.stream().filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.S1
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return org.eclipse.jgit.transport.f2.n0(predicate, predicate2, (e60.InterfaceC0783b0) obj);
            }
        })));
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = O;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.K.a.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.K.a.CONTINUE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.K.a.DETAILED.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.K.a.OFF.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        O = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = N;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.f2.i.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.f2.i.ADVERTISED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.f2.i.ANY.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT_TIP.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.f2.i.TIP.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        N = iArr2;
        return iArr2;
    }

    public static /* synthetic */ e60.InterfaceC0783b0 b0(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return interfaceC0783b02;
    }

    public static /* synthetic */ e60.InterfaceC0783b0 c0(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return interfaceC0783b02;
    }

    public static /* synthetic */ boolean f0(m60.J j2) {
        return j2 instanceof m60.F;
    }

    public static /* synthetic */ m60.F g0(m60.J j2) {
        return (m60.F) j2;
    }

    public static /* synthetic */ boolean h0(m60.J j2) {
        return !(j2 instanceof m60.F);
    }

    public static /* synthetic */ boolean k0(java.util.Collection collection, e60.InterfaceC0783b0 interfaceC0783b0) {
        java.util.stream.Stream stream = collection.stream();
        final java.lang.String name = interfaceC0783b0.getName();
        name.getClass();
        return stream.anyMatch(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.U1
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return name.startsWith((java.lang.String) obj);
            }
        });
    }

    public static /* synthetic */ boolean l0(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.getName().startsWith(e60.C0805v.B);
    }

    public static /* synthetic */ boolean m0(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.getName().startsWith(e60.C0805v.D);
    }

    public static /* synthetic */ boolean n0(java.util.function.Predicate predicate, java.util.function.Predicate predicate2, e60.InterfaceC0783b0 interfaceC0783b0) {
        return (predicate.test(interfaceC0783b0) || predicate2.test(interfaceC0783b0)) ? false : true;
    }

    public static /* synthetic */ e60.InterfaceC0783b0 o0(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return interfaceC0783b02;
    }

    public static /* synthetic */ e60.InterfaceC0783b0 p0(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return interfaceC0783b02;
    }

    public static /* synthetic */ void q0(org.eclipse.jgit.transport.C1326e0 c1326e0, e60.M m2) throws java.io.IOException {
        c1326e0.k("shallow " + m2.Q() + '\n');
    }

    public static /* synthetic */ void r0(org.eclipse.jgit.transport.C1326e0 c1326e0, java.util.List list, e60.M m2) throws java.io.IOException {
        c1326e0.k("unshallow " + m2.Q() + '\n');
        list.add(m2);
    }

    @A50.a
    public static java.util.Map<java.lang.String, e60.InterfaceC0783b0> t0(final java.util.Map<java.lang.String, e60.InterfaceC0783b0> map, java.util.List<java.lang.String> list) {
        java.util.stream.Stream<java.lang.String> stream = list.stream();
        map.getClass();
        return java.util.Collections.unmodifiableMap((java.util.Map) stream.map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.b2
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return (e60.InterfaceC0783b0) map.get((java.lang.String) obj);
            }
        }).filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.c2
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return java.util.Objects.nonNull((e60.InterfaceC0783b0) obj);
            }
        }).collect(v60.X.i(new java.util.function.BinaryOperator() { // from class: org.eclipse.jgit.transport.d2
            @Override // java.util.function.BiFunction
            public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                return org.eclipse.jgit.transport.f2.p0((e60.InterfaceC0783b0) obj, (e60.InterfaceC0783b0) obj2);
            }
        })));
    }

    @A50.b
    public static m60.F v0(m60.O o, e60.M m2) {
        if (m2 == null) {
            return null;
        }
        try {
            return o.D2(m2);
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    @A50.b
    public static m60.J w0(m60.O o, e60.M m2) {
        if (m2 == null) {
            return null;
        }
        try {
            return o.B2(m2);
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    public static java.util.List<m60.J> x0(m60.O o, java.lang.Iterable<e60.M> iterable) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<e60.M> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(o.B2(it.next()));
        }
        return arrayList;
    }

    public static void z(org.eclipse.jgit.transport.f2 f2Var, java.util.List<e60.M> list, java.util.Collection<e60.InterfaceC0783b0> collection) throws java.io.IOException {
        e60.V vC1 = f2Var.U().c1();
        try {
            final m60.O o = new m60.O(vC1);
            try {
                o.Q2(false);
                java.util.List<m60.J> listX0 = x0(o, list);
                java.util.List list2 = (java.util.List) listX0.stream().filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.e2
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return org.eclipse.jgit.transport.f2.f0((m60.J) obj);
                    }
                }).map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.J1
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return org.eclipse.jgit.transport.f2.g0((m60.J) obj);
                    }
                }).collect(java.util.stream.Collectors.toList());
                boolean z = true;
                boolean z2 = listX0.size() == list2.size();
                if (vC1.o() == null) {
                    z = false;
                }
                if (z2) {
                    java.util.Optional<m60.F> optionalA = o.v0().a(list2, Y(collection).map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.L1
                        @Override // java.util.function.Function
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return org.eclipse.jgit.transport.f2.D0((e60.InterfaceC0783b0) obj);
                        }
                    }).map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.O1
                        @Override // java.util.function.Function
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return org.eclipse.jgit.transport.f2.v0(o, (e60.M) obj);
                        }
                    }).filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.P1
                        @Override // java.util.function.Predicate
                        public final boolean test(java.lang.Object obj) {
                            return java.util.Objects.nonNull((m60.F) obj);
                        }
                    }));
                    if (optionalA.isPresent()) {
                        throw new org.eclipse.jgit.transport.o2(optionalA.get());
                    }
                    o.close();
                    return;
                }
                if (!z && !f2Var.d.e()) {
                    throw new org.eclipse.jgit.transport.o2((m60.J) ((java.util.List) listX0.stream().filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.K1
                        @Override // java.util.function.Predicate
                        public final boolean test(java.lang.Object obj) {
                            return org.eclipse.jgit.transport.f2.h0((m60.J) obj);
                        }
                    }).limit(1L).collect(java.util.stream.Collectors.toList())).get(0));
                }
                try {
                    final m60.y yVarW2 = o.W2();
                    try {
                        java.util.Optional<m60.J> optionalA2 = yVarW2.Z2().a(listX0, Y(collection).map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.L1
                            @Override // java.util.function.Function
                            public final java.lang.Object apply(java.lang.Object obj) {
                                return org.eclipse.jgit.transport.f2.D0((e60.InterfaceC0783b0) obj);
                            }
                        }).map(new java.util.function.Function() { // from class: org.eclipse.jgit.transport.M1
                            @Override // java.util.function.Function
                            public final java.lang.Object apply(java.lang.Object obj) {
                                return org.eclipse.jgit.transport.f2.w0(yVarW2, (e60.M) obj);
                            }
                        }).filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.N1
                            @Override // java.util.function.Predicate
                            public final boolean test(java.lang.Object obj) {
                                return java.util.Objects.nonNull((m60.J) obj);
                            }
                        }));
                        if (optionalA2.isPresent()) {
                            throw new org.eclipse.jgit.transport.o2(optionalA2.get());
                        }
                        yVarW2.close();
                        o.close();
                    } finally {
                    }
                } finally {
                }
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    public final void A(org.eclipse.jgit.transport.E e2, org.eclipse.jgit.transport.f2.e<e60.M> eVar, org.eclipse.jgit.transport.f2.e<e60.M> eVar2, java.util.List<e60.M> list) throws java.io.IOException {
        if (e2.b().contains(org.eclipse.jgit.transport.K.i)) {
            throw new java.lang.UnsupportedOperationException();
        }
        int iF = e2.f() == 0 ? Integer.MAX_VALUE : e2.f() - 1;
        try {
            m60.InterfaceC1155n.c cVar = new m60.InterfaceC1155n.c(this.b.c1(), iF);
            try {
                cVar.Z2(e2.e());
                java.util.Iterator<e60.M> it = e2.h().iterator();
                while (it.hasNext()) {
                    try {
                        cVar.X2(cVar.D2(it.next()));
                    } catch (H50.C0253n unused) {
                    }
                }
                cVar.Y2(list);
                boolean z = false;
                while (true) {
                    m60.F fY2 = cVar.y2();
                    if (fY2 == null) {
                        break;
                    }
                    m60.InterfaceC1155n.a aVar = (m60.InterfaceC1155n.a) fY2;
                    boolean z2 = aVar.H1() == iF || aVar.I1();
                    if (z2 && !e2.c().contains(aVar)) {
                        eVar.accept(aVar.e());
                    }
                    if (!z2 && e2.c().remove(aVar)) {
                        eVar2.accept(aVar.e());
                    }
                    z = true;
                }
                if (!z) {
                    throw new H50.F(P50.a.d().K7);
                }
                cVar.close();
            } catch (java.lang.Throwable th) {
                cVar.close();
                throw th;
            }
        } finally {
        }
    }

    public final void A0(p60.b.a aVar) throws java.io.IOException {
        java.util.ArrayList arrayList = null;
        for (e60.M m2 : this.v) {
            if (!this.B.contains(m2)) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(m2);
            }
        }
        if (arrayList != null) {
            aVar.d = arrayList.size();
            java.time.Instant instantNow = java.time.Instant.now();
            this.H.a(this, arrayList);
            aVar.z = java.time.Duration.between(instantNow, java.time.Instant.now()).toMillis();
        }
        m60.InterfaceC1143b interfaceC1143bA2 = this.b.A2(this.v, true);
        while (true) {
            try {
                try {
                    m60.J next = interfaceC1143bA2.next();
                    if (next == null) {
                        this.v.clear();
                        return;
                    }
                    e1(next);
                    if (!(next instanceof m60.F)) {
                        next.Q0(this.F);
                    }
                    if (next instanceof m60.M) {
                        m60.J jI2 = this.b.I2(next);
                        if (jI2 instanceof m60.F) {
                            e1(jI2);
                        }
                    }
                } catch (H50.C0260v e2) {
                    throw new org.eclipse.jgit.transport.o2(e2.a(), e2);
                }
            } finally {
                interfaceC1143bA2.release();
            }
        }
    }

    @A50.a
    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> B(java.util.List<java.lang.String> list) throws java.io.IOException {
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> map = this.n;
        if (map != null) {
            return t0(map, list);
        }
        if (!this.q) {
            this.p.a(this);
            this.q = true;
        }
        if (this.n != null || this.r != org.eclipse.jgit.transport.T0.a || !this.d.c()) {
            return t0(G(), list);
        }
        return java.util.Collections.unmodifiableMap(this.a.m0().g((java.lang.String[]) list.toArray(new java.lang.String[0])));
    }

    public final e60.M B0(java.util.List<e60.M> list, e60.M m2, org.eclipse.jgit.transport.C1326e0 c1326e0, p60.b.a aVar) throws java.io.IOException {
        m60.J next;
        int i2;
        this.s.a(this, this.v, list.size());
        if (this.w.isEmpty() && !this.v.isEmpty()) {
            A0(aVar);
        }
        if (list.isEmpty()) {
            return m2;
        }
        boolean z = false;
        this.A = false;
        this.b.c1().k0(true);
        m60.InterfaceC1143b interfaceC1143bA2 = this.b.A2(list, false);
        int i3 = 0;
        while (true) {
            try {
                try {
                    next = interfaceC1143bA2.next();
                } catch (java.lang.Throwable th) {
                    interfaceC1143bA2.release();
                    this.b.c1().k0(false);
                    throw th;
                }
            } catch (H50.C0260v unused) {
            }
            if (next == null) {
                break;
            }
            i3++;
            if (next instanceof m60.F) {
                m60.F f2 = (m60.F) next;
                if (this.y == 0 || f2.l1() < this.y) {
                    this.y = f2.l1();
                }
            }
            if (!next.W0(this.D)) {
                next.Q0(this.D);
                if (next instanceof m60.F) {
                    ((m60.F) next).d1(this.D);
                }
                x(next);
                int i4 = a()[this.I.ordinal()];
                if (i4 != 1) {
                    if (i4 == 2) {
                        c1326e0.k("ACK " + next.Q() + " continue\n");
                    } else if (i4 == 3) {
                        c1326e0.k("ACK " + next.Q() + " common\n");
                    }
                } else if (this.x.size() == 1) {
                    c1326e0.k("ACK " + next.Q() + b60.C0535b.h);
                }
            }
            m2 = next;
        }
        interfaceC1143bA2.release();
        this.b.c1().k0(false);
        int size = list.size() - i3;
        if (size > 0) {
            int size2 = list.size() - 1;
            while (true) {
                if (size2 < 0) {
                    break;
                }
                e60.M m3 = list.get(size2);
                if (this.b.f2(m3) == null) {
                    if (y0() && (i2 = a()[this.I.ordinal()]) != 1) {
                        if (i2 == 2) {
                            c1326e0.k("ACK " + m3.Q() + " continue\n");
                        } else if (i2 == 3) {
                            c1326e0.k("ACK " + m3.Q() + " ready\n");
                            this.A = true;
                        }
                    }
                    z = true;
                } else {
                    size2--;
                }
            }
        }
        if (this.I == org.eclipse.jgit.transport.K.a.DETAILED && !z && y0()) {
            c1326e0.k("ACK " + list.get(list.size() - 1).Q() + " ready\n");
            this.A = true;
        }
        this.s.b(this, this.w, i3, size, this.A);
        list.clear();
        return m2;
    }

    public final void C(org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.io.IOException {
        org.eclipse.jgit.transport.f2.j jVar = this.H;
        if ((jVar instanceof org.eclipse.jgit.transport.f2.m) || (jVar instanceof org.eclipse.jgit.transport.f2.h) || (jVar instanceof org.eclipse.jgit.transport.f2.b)) {
            this.B = java.util.Collections.emptySet();
        } else {
            this.B = C0(G().values());
        }
        p60.b.a aVar = new p60.b.a();
        java.time.Instant instantNow = java.time.Instant.now();
        org.eclipse.jgit.transport.H hJ = new org.eclipse.jgit.transport.B0(this.d).j(this.k);
        this.L = hJ;
        this.j.a();
        this.o.a(hJ);
        boolean z = true;
        if (hJ.m()) {
            c1326e0.g(true);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : hJ.d()) {
            e60.InterfaceC0783b0 interfaceC0783b0D = D(str);
            if (interfaceC0783b0D == null) {
                throw new H50.F(java.text.MessageFormat.format(P50.a.d().l6, str));
            }
            arrayList.add(interfaceC0783b0D.a());
        }
        java.util.Map<java.lang.String, e60.M> mapG1 = g1(hJ);
        hJ.h().addAll(mapG1.values());
        this.v = hJ.h();
        boolean z2 = false;
        boolean z3 = (hJ.f() == 0 && hJ.e() == 0 && hJ.d().isEmpty()) ? false : true;
        final java.util.ArrayList arrayList2 = new java.util.ArrayList();
        final java.util.ArrayList arrayList3 = new java.util.ArrayList();
        if (!hJ.c().isEmpty()) {
            d1(hJ.c());
        }
        if (z3) {
            A(hJ, new org.eclipse.jgit.transport.f2.e() { // from class: org.eclipse.jgit.transport.Z1
                @Override // org.eclipse.jgit.transport.f2.e
                public final void accept(java.lang.Object obj) {
                    arrayList2.add((e60.M) obj);
                }
            }, new org.eclipse.jgit.transport.f2.e() { // from class: org.eclipse.jgit.transport.a2
                @Override // org.eclipse.jgit.transport.f2.e
                public final void accept(java.lang.Object obj) {
                    arrayList3.add((e60.M) obj);
                }
            }, arrayList);
        }
        if (!hJ.c().isEmpty()) {
            this.b.a0(hJ.c());
        }
        if (hJ.o()) {
            B0(hJ.k(), e60.M.P0(), new org.eclipse.jgit.transport.C1326e0(w60.p.a), aVar);
        } else {
            c1326e0.k("acknowledgments\n");
            for (e60.M m2 : hJ.k()) {
                if (this.b.c1().B(m2)) {
                    c1326e0.k("ACK " + m2.getName() + b60.C0535b.h);
                }
            }
            B0(hJ.k(), e60.M.P0(), new org.eclipse.jgit.transport.C1326e0(w60.p.a), aVar);
            if (y0()) {
                c1326e0.k("ready\n");
            } else if (this.x.isEmpty()) {
                c1326e0.k("NAK\n");
            }
            z2 = true;
        }
        if (!hJ.o() && !y0()) {
            c1326e0.a();
            return;
        }
        if (z3) {
            if (z2) {
                c1326e0.h();
            }
            c1326e0.k("shallow-info\n");
            java.util.Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                c1326e0.k("shallow " + ((e60.M) it.next()).getName() + '\n');
            }
            java.util.Iterator<e60.M> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                c1326e0.k("unshallow " + it2.next().getName() + '\n');
            }
            z2 = true;
        }
        if (mapG1.isEmpty()) {
            z = z2;
        } else {
            if (z2) {
                c1326e0.h();
            }
            c1326e0.k("wanted-refs\n");
            for (java.util.Map.Entry<java.lang.String, e60.M> entry : mapG1.entrySet()) {
                c1326e0.k(java.lang.String.valueOf(entry.getValue().getName()) + ' ' + entry.getKey() + '\n');
            }
        }
        if (z) {
            c1326e0.h();
        }
        if (!c1326e0.e()) {
            c1326e0.k("packfile\n");
        }
        aVar.e = java.time.Duration.between(instantNow, java.time.Instant.now()).toMillis();
        I0(aVar, hJ, hJ.b().contains("include-tag") ? this.a.m0().p(e60.C0805v.D) : null, arrayList3, arrayList, c1326e0);
    }

    @A50.b
    public final e60.InterfaceC0783b0 D(java.lang.String str) throws java.io.IOException {
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> map = this.n;
        if (map != null) {
            return e60.g0.i(map, str);
        }
        if (!this.q) {
            this.p.a(this);
            this.q = true;
        }
        return (this.n == null && this.r == org.eclipse.jgit.transport.T0.a && this.d.c()) ? this.a.m0().h(str) : e60.g0.i(G(), str);
    }

    public void E0(org.eclipse.jgit.transport.R0 r0) throws java.io.IOException {
        F0(r0, null);
    }

    public org.eclipse.jgit.transport.InterfaceC1316b F() {
        return this.p;
    }

    public void F0(org.eclipse.jgit.transport.R0 r0, @A50.b java.lang.String str) throws java.io.IOException {
        if (c1()) {
            this.o.c(org.eclipse.jgit.transport.C1355o.a().a());
            java.util.Iterator<java.lang.String> it = X().iterator();
            while (it.hasNext()) {
                r0.o(it.next());
            }
            r0.h();
            return;
        }
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapG = G();
        if (str != null) {
            r0.o("# service=" + str + '\n');
            r0.h();
        }
        r0.i(this.a);
        r0.d("include-tag");
        r0.d("multi_ack_detailed");
        r0.d("multi_ack");
        r0.d("ofs-delta");
        r0.d("side-band");
        r0.d("side-band-64k");
        r0.d("thin-pack");
        r0.d("no-progress");
        r0.d("shallow");
        if (!this.f) {
            r0.d("no-done");
        }
        org.eclipse.jgit.transport.f2.i iVarT = T();
        if (iVarT == org.eclipse.jgit.transport.f2.i.TIP || iVarT == org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT_TIP || iVarT == null) {
            r0.d("allow-tip-sha1-in-want");
        }
        if (iVarT == org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT || iVarT == org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT_TIP || iVarT == null) {
            r0.d("allow-reachable-sha1-in-want");
        }
        r0.e(org.eclipse.jgit.transport.K.z, org.eclipse.jgit.transport.h2.d());
        if (this.d.e()) {
            r0.d("filter");
        }
        r0.m(true);
        E(r0, mapG);
        this.B = r0.k(mapG.values());
        if (r0.j()) {
            r0.g(e60.M.P0(), "capabilities^{}");
        }
        r0.h();
    }

    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> G() throws java.io.IOException {
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> map = this.n;
        if (map != null) {
            return map;
        }
        if (!this.q) {
            this.p.a(this);
            this.q = true;
        }
        if (this.n == null) {
            N0((java.util.Map) this.a.m0().n().stream().collect(v60.X.i(new java.util.function.BinaryOperator() { // from class: org.eclipse.jgit.transport.Y1
                @Override // java.util.function.BiFunction
                public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                    return org.eclipse.jgit.transport.f2.b0((e60.InterfaceC0783b0) obj, (e60.InterfaceC0783b0) obj2);
                }
            })));
        }
        return this.n;
    }

    public void G0(java.lang.String str) throws java.io.IOException {
        try {
            this.l.write(e60.C0805v.b(java.lang.String.valueOf(str) + b60.C0535b.h));
        } catch (java.io.IOException unused) {
        }
    }

    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> H() {
        return this.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0115 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:10:0x0043, B:12:0x0051, B:16:0x0062, B:18:0x0068, B:20:0x0072, B:24:0x0083, B:26:0x00b5, B:28:0x00b9, B:29:0x00c8, B:31:0x00ce, B:32:0x00d2, B:34:0x00de, B:35:0x00e6, B:38:0x00ed, B:40:0x00f9, B:41:0x0101, B:43:0x0109, B:45:0x010f, B:52:0x014c, B:54:0x0154, B:56:0x0176, B:59:0x0184, B:60:0x0188, B:63:0x018f, B:66:0x019c, B:68:0x01a4, B:76:0x01bc, B:78:0x01c2, B:79:0x01cc, B:83:0x01d9, B:85:0x01e3, B:87:0x01e9, B:71:0x01ad, B:73:0x01b3, B:88:0x01f4, B:90:0x01fa, B:92:0x01fe, B:94:0x0202, B:96:0x020f, B:97:0x0221, B:98:0x0226, B:100:0x0233, B:55:0x0160, B:47:0x0115, B:51:0x0125, B:50:0x011f, B:15:0x0058), top: B:111:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c2 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:10:0x0043, B:12:0x0051, B:16:0x0062, B:18:0x0068, B:20:0x0072, B:24:0x0083, B:26:0x00b5, B:28:0x00b9, B:29:0x00c8, B:31:0x00ce, B:32:0x00d2, B:34:0x00de, B:35:0x00e6, B:38:0x00ed, B:40:0x00f9, B:41:0x0101, B:43:0x0109, B:45:0x010f, B:52:0x014c, B:54:0x0154, B:56:0x0176, B:59:0x0184, B:60:0x0188, B:63:0x018f, B:66:0x019c, B:68:0x01a4, B:76:0x01bc, B:78:0x01c2, B:79:0x01cc, B:83:0x01d9, B:85:0x01e3, B:87:0x01e9, B:71:0x01ad, B:73:0x01b3, B:88:0x01f4, B:90:0x01fa, B:92:0x01fe, B:94:0x0202, B:96:0x020f, B:97:0x0221, B:98:0x0226, B:100:0x0233, B:55:0x0160, B:47:0x0115, B:51:0x0125, B:50:0x011f, B:15:0x0058), top: B:111:0x0043 }] */
    /* JADX WARN: Type inference failed for: r3v17, types: [m60.O] */
    /* JADX WARN: Type inference failed for: r3v21, types: [m60.O, m60.n$c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(e60.Y y, org.eclipse.jgit.transport.C1326e0 c1326e0, java.io.OutputStream outputStream, org.eclipse.jgit.transport.E e2, p60.b.a aVar, @A50.b java.util.Collection<e60.InterfaceC0783b0> collection, java.util.List<e60.M> list, java.util.List<e60.M> list2) throws java.io.IOException {
        m60.y yVar;
        m60.y yVar2;
        e60.M mD;
        if (this.w.isEmpty()) {
            this.s.c(this, this.v, this.x);
        } else {
            this.s.c(this, this.w, this.x);
        }
        this.l.flush();
        this.B = null;
        this.n = null;
        p60.C1432a c1432a = this.c;
        if (c1432a == null) {
            c1432a = new p60.C1432a(this.a);
        }
        W50.v vVar = new W50.v(c1432a, this.b.c1(), aVar);
        try {
            vVar.G2(true);
            if (e2.g().f()) {
                vVar.P2(true);
            } else {
                vVar.E2(e2.g());
                vVar.P2(false);
            }
            vVar.O2(e2.f() == 0 && e2.c().isEmpty() && e2.g().e() == -1);
            vVar.C2(e2.c());
            vVar.J2(true);
            vVar.D2(e2.b().contains("ofs-delta"));
            vVar.N2(e2.b().contains("thin-pack"));
            vVar.K2(false);
            if (this.x.isEmpty() && this.n != null) {
                java.util.HashSet hashSet = new java.util.HashSet();
                for (e60.InterfaceC0783b0 interfaceC0783b0 : this.n.values()) {
                    if (interfaceC0783b0.d() != null) {
                        hashSet.add(interfaceC0783b0.d());
                    } else if (interfaceC0783b0.a() != null && interfaceC0783b0.getName().startsWith(e60.C0805v.B)) {
                        hashSet.add(interfaceC0783b0.a());
                    }
                }
                vVar.M2(hashSet);
            }
            ?? r3 = this.b;
            if (e2.f() > 0 || e2.e() != 0) {
                int iF = e2.f() == 0 ? Integer.MAX_VALUE : e2.f() - 1;
                vVar.L2(e2.f(), list);
                ?? cVar = new m60.InterfaceC1155n.c(this.b.c1(), iF);
                cVar.Z2(e2.e());
                cVar.Y2(list2);
                cVar.a0(e2.c());
                yVar = cVar;
            } else {
                yVar = r3;
                if (!list2.isEmpty()) {
                }
            }
            if (this.w.isEmpty()) {
                vVar.Q1(y, this.v, this.x, e2.c());
                yVar2 = yVar;
            } else {
                this.b.J2();
                m60.y yVarW2 = yVar.W2();
                vVar.b2(y, yVarW2, this.w, this.x, W50.v.N);
                yVar2 = yVarW2;
            }
            if (e2.b().contains("include-tag") && collection != null) {
                for (e60.InterfaceC0783b0 interfaceC0783b0C : collection) {
                    e60.M mA = interfaceC0783b0C.a();
                    if (mA != null) {
                        if (!this.w.isEmpty()) {
                            m60.J jF2 = yVar2.f2(mA);
                            if (jF2 == null || !jF2.W0(this.C)) {
                                if (!interfaceC0783b0C.e()) {
                                }
                                mD = interfaceC0783b0C.d();
                                e60.M mA2 = interfaceC0783b0C.a();
                                if (mD != null) {
                                    e60.M mA3 = interfaceC0783b0C.a();
                                    if (!vVar.S2(mD)) {
                                    }
                                }
                            }
                        } else if (!this.v.contains(mA)) {
                            if (!interfaceC0783b0C.e()) {
                                interfaceC0783b0C = this.a.m0().C(interfaceC0783b0C);
                            }
                            mD = interfaceC0783b0C.d();
                            e60.M mA22 = interfaceC0783b0C.a();
                            if (mD != null && mA22 != null) {
                                e60.M mA32 = interfaceC0783b0C.a();
                                if (!vVar.S2(mD) && !vVar.S2(mA32)) {
                                    m60.J jB2 = yVar2.B2(mA32);
                                    y(jB2, vVar);
                                    vVar.g(jB2);
                                }
                            }
                        }
                    }
                }
            }
            if (c1326e0.e()) {
                if (!(e2 instanceof org.eclipse.jgit.transport.H) || this.M == null || ((org.eclipse.jgit.transport.H) e2).j().isEmpty()) {
                    c1326e0.k("packfile\n");
                } else {
                    vVar.I2(new W50.v.e(c1326e0, ((org.eclipse.jgit.transport.H) e2).j(), this.M));
                }
            }
            vVar.c3(y, e60.J.b, outputStream);
            if (this.l != w60.p.a) {
                this.l.write(e60.C0805v.b(java.lang.String.valueOf(vVar.M0().j()) + '\n'));
                this.l.flush();
            }
            p60.b bVarM0 = vVar.M0();
            this.K = bVarM0;
            if (bVarM0 != null) {
                this.t.a(bVarM0);
            }
            vVar.close();
        } catch (java.lang.Throwable th) {
            p60.b bVarM02 = vVar.M0();
            this.K = bVarM02;
            if (bVarM02 != null) {
                this.t.a(bVarM02);
            }
            vVar.close();
            throw th;
        }
    }

    public int I() {
        org.eclipse.jgit.transport.E e2 = this.L;
        if (e2 != null) {
            return e2.f();
        }
        throw new org.eclipse.jgit.transport.Z0();
    }

    public final void I0(p60.b.a aVar, org.eclipse.jgit.transport.E e2, @A50.b java.util.Collection<e60.InterfaceC0783b0> collection, java.util.List<e60.M> list, java.util.List<e60.M> list2, org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.io.IOException {
        java.util.Set<java.lang.String> setB = e2.b();
        if (!setB.contains("side-band") && !setB.contains("side-band-64k")) {
            H0(e60.J.b, c1326e0, this.j, e2, aVar, collection, list, list2);
            return;
        }
        this.m = new org.eclipse.jgit.transport.f2.l(this, null);
        int i2 = e2.b().contains("side-band-64k") ? org.eclipse.jgit.transport.C1321c1.h : 1000;
        org.eclipse.jgit.transport.C1321c1 c1321c1 = new org.eclipse.jgit.transport.C1321c1(1, i2, this.j);
        e60.Y c1324d1 = e60.J.b;
        if (!e2.b().contains("no-progress")) {
            org.eclipse.jgit.transport.C1321c1 c1321c12 = new org.eclipse.jgit.transport.C1321c1(2, i2, this.j);
            this.l = c1321c12;
            c1324d1 = new org.eclipse.jgit.transport.C1324d1(c1321c12);
        }
        H0(c1324d1, c1326e0, c1321c1, e2, aVar, collection, list, list2);
        c1326e0.a();
    }

    @java.lang.Deprecated
    public final long J() {
        return K().d();
    }

    public final boolean J0(org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.io.IOException {
        try {
            java.lang.String strJ = this.k.j();
            if (org.eclipse.jgit.transport.C1323d0.g(strJ)) {
                return true;
            }
            if (strJ.equals("command=ls-refs")) {
                s0(c1326e0);
                return false;
            }
            if (!strJ.equals("command=fetch")) {
                throw new H50.F(java.text.MessageFormat.format(P50.a.d().Zc, strJ));
            }
            C(c1326e0);
            return false;
        } catch (java.io.EOFException unused) {
            return true;
        }
    }

    public final org.eclipse.jgit.transport.I K() {
        org.eclipse.jgit.transport.E e2 = this.L;
        if (e2 != null) {
            return e2.g();
        }
        throw new org.eclipse.jgit.transport.Z0();
    }

    public final void K0(final org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.lang.Throwable {
        p60.b.a aVar = new p60.b.a();
        final java.util.ArrayList arrayList = new java.util.ArrayList();
        boolean z = false;
        try {
            if (this.f) {
                E0(new org.eclipse.jgit.transport.R0.a(c1326e0));
            } else if (this.H instanceof org.eclipse.jgit.transport.f2.b) {
                this.B = java.util.Collections.emptySet();
            } else {
                this.B = C0(G().values());
            }
            java.time.Instant instantNow = java.time.Instant.now();
            aVar.a = this.B.size();
            org.eclipse.jgit.transport.G gA = new org.eclipse.jgit.transport.C1370t0(this.d).a(this.k);
            this.L = gA;
            this.v = gA.h();
            if (gA.h().isEmpty()) {
                this.s.a(this, gA.h(), 0);
                this.s.b(this, gA.h(), 0, 0, false);
                if (!this.f) {
                    while (true) {
                        if (0 >= this.i.skip(2048L) && this.i.read() < 0) {
                            break;
                        }
                    }
                }
                this.j.a();
                return;
            }
            aVar.b = gA.h().size();
            if (gA.b().contains("multi_ack_detailed")) {
                this.I = org.eclipse.jgit.transport.K.a.DETAILED;
                this.J = gA.b().contains("no-done");
            } else if (gA.b().contains("multi_ack")) {
                this.I = org.eclipse.jgit.transport.K.a.CONTINUE;
            } else {
                this.I = org.eclipse.jgit.transport.K.a.OFF;
            }
            if (!gA.c().isEmpty()) {
                d1(gA.c());
            }
            if (gA.f() != 0 || gA.e() != 0) {
                A(gA, new org.eclipse.jgit.transport.f2.e() { // from class: org.eclipse.jgit.transport.V1
                    @Override // org.eclipse.jgit.transport.f2.e
                    public final void accept(java.lang.Object obj) throws java.io.IOException {
                        org.eclipse.jgit.transport.f2.q0(c1326e0, (e60.M) obj);
                    }
                }, new org.eclipse.jgit.transport.f2.e() { // from class: org.eclipse.jgit.transport.W1
                    @Override // org.eclipse.jgit.transport.f2.e
                    public final void accept(java.lang.Object obj) throws java.io.IOException {
                        org.eclipse.jgit.transport.f2.r0(c1326e0, arrayList, (e60.M) obj);
                    }
                }, java.util.Collections.emptyList());
                c1326e0.a();
            }
            if (!gA.c().isEmpty()) {
                this.b.a0(gA.c());
            }
            boolean zU0 = u0(gA, aVar, c1326e0);
            try {
                aVar.e = java.time.Duration.between(instantNow, java.time.Instant.now()).toMillis();
                if (zU0 && !this.f) {
                    int i2 = this.i.read();
                    if (i2 >= 0) {
                        throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().s4, "\\x" + java.lang.Integer.toHexString(i2)));
                    }
                }
                if (!zU0 && !this.f) {
                    while (true) {
                        if (0 >= this.i.skip(2048L) && this.i.read() < 0) {
                            break;
                        }
                    }
                }
                this.j.a();
                if (zU0) {
                    java.util.Map<java.lang.String, e60.InterfaceC0783b0> map = this.n;
                    I0(aVar, gA, map == null ? null : map.values(), arrayList, java.util.Collections.emptyList(), c1326e0);
                }
            } catch (java.lang.Throwable th) {
                th = th;
                z = zU0;
                if (!z && !this.f) {
                    while (true) {
                        if (0 >= this.i.skip(2048L) && this.i.read() < 0) {
                            break;
                        }
                    }
                }
                this.j.a();
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> L(final java.util.Collection<java.lang.String> collection) throws java.io.IOException {
        if (collection.isEmpty()) {
            return G();
        }
        if (this.n == null && !this.q) {
            this.p.a(this);
            this.q = true;
        }
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> map = this.n;
        if (map != null) {
            return (java.util.Map) map.values().stream().filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.T1
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj) {
                    return org.eclipse.jgit.transport.f2.k0(collection, (e60.InterfaceC0783b0) obj);
                }
            }).collect(v60.X.i(new java.util.function.BinaryOperator() { // from class: org.eclipse.jgit.transport.X1
                @Override // java.util.function.BiFunction
                public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                    return org.eclipse.jgit.transport.f2.o0((e60.InterfaceC0783b0) obj, (e60.InterfaceC0783b0) obj2);
                }
            }));
        }
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> map2 = (java.util.Map) this.a.m0().q((java.lang.String[]) collection.toArray(new java.lang.String[0])).stream().collect(v60.X.i(new java.util.function.BinaryOperator() { // from class: org.eclipse.jgit.transport.I1
            @Override // java.util.function.BiFunction
            public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                return org.eclipse.jgit.transport.f2.c0((e60.InterfaceC0783b0) obj, (e60.InterfaceC0783b0) obj2);
            }
        }));
        org.eclipse.jgit.transport.T0 t0 = this.r;
        return t0 != org.eclipse.jgit.transport.T0.a ? t0.a(map2) : this.d.b().a(map2);
    }

    public final void L0(org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.io.IOException {
        if (this.f) {
            this.o.c(org.eclipse.jgit.transport.C1355o.a().a());
            java.util.Iterator<java.lang.String> it = X().iterator();
            while (it.hasNext()) {
                c1326e0.k(java.lang.String.valueOf(it.next()) + b60.C0535b.h);
            }
            c1326e0.a();
            while (!J0(c1326e0)) {
            }
            return;
        }
        try {
            J0(c1326e0);
            while (true) {
                if (0 >= this.i.skip(2048L) && this.i.read() < 0) {
                    this.j.a();
                    return;
                }
            }
        } catch (java.lang.Throwable th) {
            while (true) {
                if (0 >= this.i.skip(2048L) && this.i.read() < 0) {
                    this.j.a();
                    throw th;
                }
            }
        }
    }

    public java.io.OutputStream M() {
        return this.l;
    }

    public void M0(@A50.b org.eclipse.jgit.transport.InterfaceC1316b interfaceC1316b) {
        if (interfaceC1316b == null) {
            interfaceC1316b = org.eclipse.jgit.transport.InterfaceC1316b.a;
        }
        this.p = interfaceC1316b;
    }

    public java.lang.String N() {
        org.eclipse.jgit.transport.E e2 = this.L;
        return (e2 == null || e2.a() == null) ? this.u : this.L.a();
    }

    public void N0(@A50.b java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
        if (map != null) {
            this.n = map;
        } else {
            this.n = this.a.s();
        }
        org.eclipse.jgit.transport.T0 t0 = this.r;
        if (t0 == org.eclipse.jgit.transport.T0.a) {
            this.n = this.d.b().a(this.n);
        } else {
            this.n = t0.a(this.n);
        }
    }

    public org.eclipse.jgit.transport.InterfaceC1341j0 O() {
        return this.t;
    }

    public void O0(boolean z) {
        this.f = z;
    }

    public org.eclipse.jgit.transport.InterfaceC1359p0 P() {
        return this.s;
    }

    public void P0(@A50.b W50.e eVar) {
        this.M = eVar;
    }

    public org.eclipse.jgit.transport.InterfaceC1373u0 Q() {
        org.eclipse.jgit.transport.InterfaceC1373u0 interfaceC1373u0 = this.o;
        return interfaceC1373u0 != null ? interfaceC1373u0 : org.eclipse.jgit.transport.InterfaceC1373u0.a;
    }

    public void Q0(java.util.Collection<java.lang.String> collection) {
        this.h = collection.contains("version=2");
    }

    public org.eclipse.jgit.transport.T0 R() {
        return this.r;
    }

    public void R0(@A50.b p60.C1432a c1432a) {
        this.c = c1432a;
    }

    public final e60.n0 S() {
        return this.a;
    }

    public void S0(@A50.b org.eclipse.jgit.transport.InterfaceC1341j0 interfaceC1341j0) {
        if (interfaceC1341j0 == null) {
            interfaceC1341j0 = org.eclipse.jgit.transport.InterfaceC1341j0.a;
        }
        this.t = interfaceC1341j0;
    }

    public org.eclipse.jgit.transport.f2.i T() {
        org.eclipse.jgit.transport.f2.j jVar = this.H;
        if (jVar instanceof org.eclipse.jgit.transport.f2.a) {
            return org.eclipse.jgit.transport.f2.i.ADVERTISED;
        }
        if (jVar instanceof org.eclipse.jgit.transport.f2.g) {
            return org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT;
        }
        if (jVar instanceof org.eclipse.jgit.transport.f2.m) {
            return org.eclipse.jgit.transport.f2.i.TIP;
        }
        if (jVar instanceof org.eclipse.jgit.transport.f2.h) {
            return org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT_TIP;
        }
        if (jVar instanceof org.eclipse.jgit.transport.f2.b) {
            return org.eclipse.jgit.transport.f2.i.ANY;
        }
        return null;
    }

    public void T0(@A50.b org.eclipse.jgit.transport.InterfaceC1359p0 interfaceC1359p0) {
        if (interfaceC1359p0 == null) {
            interfaceC1359p0 = org.eclipse.jgit.transport.InterfaceC1359p0.a;
        }
        this.s = interfaceC1359p0;
    }

    public final m60.O U() {
        return this.b;
    }

    public void U0(@A50.b org.eclipse.jgit.transport.InterfaceC1373u0 interfaceC1373u0) {
        if (interfaceC1373u0 == null) {
            interfaceC1373u0 = org.eclipse.jgit.transport.InterfaceC1373u0.a;
        }
        this.o = interfaceC1373u0;
    }

    public p60.b V() {
        return this.K;
    }

    public void V0(@A50.b org.eclipse.jgit.transport.T0 t0) {
        if (t0 == null) {
            t0 = org.eclipse.jgit.transport.T0.a;
        }
        this.r = t0;
    }

    public int W() {
        return this.e;
    }

    public void W0(org.eclipse.jgit.transport.f2.i iVar) {
        int i2 = b()[iVar.ordinal()];
        if (i2 == 2) {
            this.H = new org.eclipse.jgit.transport.f2.g();
            return;
        }
        if (i2 == 3) {
            this.H = new org.eclipse.jgit.transport.f2.m();
            return;
        }
        if (i2 == 4) {
            this.H = new org.eclipse.jgit.transport.f2.h();
        } else if (i2 != 5) {
            this.H = new org.eclipse.jgit.transport.f2.a();
        } else {
            this.H = new org.eclipse.jgit.transport.f2.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.util.List<java.lang.String> X() {
        boolean z;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add("version 2");
        arrayList.add(org.eclipse.jgit.transport.K.E);
        if (this.d.g()) {
            z = this.a.z().o(org.eclipse.jgit.transport.W0.q, null, "advertiserefinwant", true);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("fetch=");
        sb.append(this.d.e() ? "filter " : "");
        sb.append(z ? "ref-in-want " : "");
        sb.append(this.d.d() ? "sideband-all " : "");
        sb.append(this.M != null ? "packfile-uris " : "");
        sb.append("shallow");
        arrayList.add(sb.toString());
        arrayList.add("server-option");
        return arrayList;
    }

    public void X0(@A50.b org.eclipse.jgit.transport.f2.j jVar) {
        if (jVar == null) {
            jVar = new org.eclipse.jgit.transport.f2.a();
        }
        this.H = jVar;
    }

    public void Y0(int i2) {
        this.e = i2;
    }

    public boolean Z() {
        return this.f;
    }

    public void Z0(@A50.b org.eclipse.jgit.transport.C1363q1 c1363q1) {
        if (c1363q1 == null) {
            c1363q1 = new org.eclipse.jgit.transport.C1363q1(this.a);
        }
        this.d = c1363q1;
        if (c1363q1.i()) {
            W0(this.d.f() ? org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT_TIP : org.eclipse.jgit.transport.f2.i.TIP);
        } else {
            W0(this.d.f() ? org.eclipse.jgit.transport.f2.i.REACHABLE_COMMIT : org.eclipse.jgit.transport.f2.i.ADVERTISED);
        }
    }

    public boolean a0() throws org.eclipse.jgit.transport.Z0 {
        org.eclipse.jgit.transport.E e2 = this.L;
        if (e2 == null) {
            throw new org.eclipse.jgit.transport.Z0();
        }
        java.util.Set<java.lang.String> setB = e2.b();
        return setB.contains("side-band") || setB.contains("side-band-64k");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a1(java.io.InputStream inputStream, java.io.OutputStream outputStream, @A50.b java.io.OutputStream outputStream2) throws java.io.IOException {
        try {
            b1(inputStream, outputStream, outputStream2);
        } catch (java.lang.Error e2) {
            e = e2;
            if (this.j == null) {
                throw e;
            }
            try {
                this.m.a(e instanceof H50.F ? e.getMessage() : P50.a.d().w5);
                throw new org.eclipse.jgit.transport.g2(e);
            } catch (java.io.IOException e3) {
                e.addSuppressed(e3);
                throw e;
            }
        } catch (org.eclipse.jgit.transport.C1315a1 e4) {
            if (!e4.b() && e4.getMessage() != null) {
                try {
                    this.m.a(e4.getMessage());
                    e4.c();
                } catch (java.io.IOException e5) {
                    e4.addSuppressed(e5);
                    throw e4;
                }
            }
            throw e4;
        } catch (java.io.IOException e6) {
            e = e6;
            if (this.j == null) {
            }
        } catch (java.lang.RuntimeException e7) {
            e = e7;
            if (this.j == null) {
            }
        }
    }

    public void b1(java.io.InputStream inputStream, java.io.OutputStream outputStream, @A50.b java.io.OutputStream outputStream2) throws java.io.IOException {
        try {
            this.i = inputStream;
            if (outputStream2 != null) {
                this.l = outputStream2;
            }
            if (this.e > 0) {
                this.g = new w60.h(java.lang.String.valueOf(java.lang.Thread.currentThread().getName()) + "-Timer");
                w60.w wVar = new w60.w(this.i, this.g);
                w60.x xVar = new w60.x(outputStream, this.g);
                wVar.e(this.e * 1000);
                xVar.d(this.e * 1000);
                this.i = wVar;
                outputStream = xVar;
            }
            org.eclipse.jgit.transport.f2.k kVar = new org.eclipse.jgit.transport.f2.k(outputStream);
            this.j = kVar;
            if (this.f) {
                kVar.a();
            }
            this.k = new org.eclipse.jgit.transport.C1323d0(this.i);
            org.eclipse.jgit.transport.C1326e0 c1326e0 = new org.eclipse.jgit.transport.C1326e0(this.j);
            if (c1()) {
                L0(c1326e0);
            } else {
                K0(c1326e0);
            }
            this.l = w60.p.a;
            this.b.close();
            w60.h hVar = this.g;
            if (hVar != null) {
                try {
                    hVar.c();
                } finally {
                }
            }
        } catch (java.lang.Throwable th) {
            this.l = w60.p.a;
            this.b.close();
            w60.h hVar2 = this.g;
            if (hVar2 != null) {
                try {
                    hVar2.c();
                } finally {
                }
            }
            throw th;
        }
    }

    public final boolean c1() {
        return org.eclipse.jgit.transport.C1363q1.d.V2.equals(this.d.n) && this.h;
    }

    public final void d1(java.util.Set<e60.M> set) throws java.io.IOException {
        m60.J next;
        m60.InterfaceC1143b interfaceC1143bA2 = this.b.A2(set, true);
        while (true) {
            try {
                try {
                    next = interfaceC1143bA2.next();
                } catch (H50.C0260v e2) {
                    set.remove(e2.a());
                }
                if (next == null) {
                    return;
                }
                if (!(next instanceof m60.F)) {
                    throw new H50.F(java.text.MessageFormat.format(P50.a.d().q6, next.Q()));
                }
            } finally {
                interfaceC1143bA2.release();
            }
        }
    }

    public final void e1(m60.J j2) {
        if (j2.W0(this.C)) {
            return;
        }
        j2.Q0(this.C);
        this.w.add(j2);
    }

    public final boolean f1(m60.J j2) throws java.io.IOException {
        m60.F fY2;
        if (j2.W0(this.F)) {
            return true;
        }
        this.b.L2(this.G);
        this.b.v2((m60.F) j2);
        int i2 = this.y;
        if (i2 != 0) {
            this.b.R2(n60.c.e(i2 * 1000));
        }
        do {
            fY2 = this.b.y2();
            if (fY2 == null) {
                return false;
            }
        } while (!fY2.W0(this.D));
        x(fY2);
        j2.Q0(this.F);
        return true;
    }

    public final java.util.Map<java.lang.String, e60.M> g1(org.eclipse.jgit.transport.H h2) throws java.io.IOException {
        java.util.TreeMap treeMap = new java.util.TreeMap();
        java.util.List<java.lang.String> listN = h2.n();
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapB = B(listN);
        for (java.lang.String str : listN) {
            e60.InterfaceC0783b0 interfaceC0783b0 = mapB.get(str);
            if (interfaceC0783b0 == null) {
                throw new H50.F(java.text.MessageFormat.format(P50.a.d().l6, str));
            }
            e60.M mA = interfaceC0783b0.a();
            if (mA == null) {
                throw new H50.F(java.text.MessageFormat.format(P50.a.d().l6, str));
            }
            treeMap.put(str, mA);
        }
        return treeMap;
    }

    public final void s0(org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.io.IOException {
        org.eclipse.jgit.transport.U uK = new org.eclipse.jgit.transport.B0(this.d).k(this.k);
        this.o.b(uK);
        this.j.a();
        org.eclipse.jgit.transport.R0.a aVar = new org.eclipse.jgit.transport.R0.a(c1326e0);
        aVar.n(true);
        if (uK.c()) {
            aVar.m(true);
        }
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapL = L(uK.d());
        if (uK.f()) {
            E(aVar, mapL);
        }
        aVar.k(mapL.values());
        aVar.h();
    }

    public final boolean u0(org.eclipse.jgit.transport.E e2, p60.b.a aVar, org.eclipse.jgit.transport.C1326e0 c1326e0) throws java.io.IOException {
        java.lang.String strJ;
        this.z = java.lang.Boolean.FALSE;
        e60.M mP0 = e60.M.P0();
        java.util.ArrayList arrayList = new java.util.ArrayList(64);
        while (true) {
            try {
                strJ = this.k.j();
                if (org.eclipse.jgit.transport.C1323d0.g(strJ)) {
                    mP0 = B0(arrayList, mP0, c1326e0, aVar);
                    if (this.x.isEmpty() || this.I != org.eclipse.jgit.transport.K.a.OFF) {
                        c1326e0.k("NAK\n");
                    }
                    if (this.J && this.A) {
                        c1326e0.k("ACK " + mP0.Q() + b60.C0535b.h);
                        return true;
                    }
                    if (!this.f) {
                        return false;
                    }
                    c1326e0.b();
                } else {
                    if (!strJ.startsWith("have ") || strJ.length() != 45) {
                        break;
                    }
                    arrayList.add(e60.M.J0(strJ.substring(5)));
                    aVar.c++;
                }
            } catch (java.io.EOFException e3) {
                if (this.f || e2.f() <= 0) {
                    throw e3;
                }
                return false;
            }
        }
        if (!strJ.equals(B50.S.s)) {
            throw new H50.F(java.text.MessageFormat.format(P50.a.d().t4, "have", strJ));
        }
        e60.M mB0 = B0(arrayList, mP0, c1326e0, aVar);
        if (this.x.isEmpty()) {
            c1326e0.k("NAK\n");
        } else if (this.I != org.eclipse.jgit.transport.K.a.OFF) {
            c1326e0.k("ACK " + mB0.Q() + b60.C0535b.h);
        }
        return true;
    }

    public final void x(m60.J j2) {
        if (j2.W0(this.E)) {
            return;
        }
        j2.Q0(this.E);
        this.x.add(j2);
        this.z = null;
    }

    public final void y(m60.J j2, W50.v vVar) throws java.io.IOException {
        while (4 == j2.V0()) {
            j2 = ((m60.M) j2).f1();
            if (j2.V0() == 4 && !vVar.S2(j2.U0())) {
                this.b.C2(j2);
                vVar.g(j2);
            }
        }
    }

    public final boolean y0() throws H50.F {
        if (this.z == null) {
            this.z = java.lang.Boolean.valueOf(z0());
        }
        return this.z.booleanValue();
    }

    public final boolean z0() throws H50.F {
        if (this.x.isEmpty()) {
            return false;
        }
        try {
            java.util.Iterator<m60.J> it = this.w.iterator();
            while (it.hasNext()) {
                if (!f1(it.next())) {
                    return false;
                }
            }
            return true;
        } catch (java.io.IOException e2) {
            throw new H50.F(P50.a.d().v5, e2);
        }
    }
}
