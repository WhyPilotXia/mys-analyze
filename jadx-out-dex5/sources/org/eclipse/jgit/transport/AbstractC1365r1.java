package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.r1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1365r1 implements java.lang.AutoCloseable {
    public static final java.util.List<java.lang.ref.WeakReference<org.eclipse.jgit.transport.C1>> u = new java.util.concurrent.CopyOnWriteArrayList();
    public static final boolean v = true;
    public static final boolean w = false;
    public static final org.eclipse.jgit.transport.V0 x;
    public static final org.eclipse.jgit.transport.V0 y;
    public static volatile /* synthetic */ int[] z;
    public final e60.n0 a;
    public final org.eclipse.jgit.transport.G1 b;
    public java.lang.String c;
    public java.util.List<org.eclipse.jgit.transport.V0> d;
    public org.eclipse.jgit.transport.EnumC1348l1 e;
    public boolean f;
    public java.lang.String g;
    public java.util.List<org.eclipse.jgit.transport.V0> h;
    public boolean i;
    public boolean j;
    public boolean k;
    public e60.K l;
    public boolean m;
    public org.eclipse.jgit.transport.I n;
    public int o;
    public p60.C1432a p;
    public org.eclipse.jgit.transport.AbstractC1369t q;
    public java.util.List<java.lang.String> r;
    public java.io.PrintStream s;
    public M50.f t;

    /* renamed from: org.eclipse.jgit.transport.r1$a */
    public enum a {
        FETCH,
        PUSH;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.AbstractC1365r1.a[] valuesCustom() {
            org.eclipse.jgit.transport.AbstractC1365r1.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.AbstractC1365r1.a[] aVarArr = new org.eclipse.jgit.transport.AbstractC1365r1.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    static {
        O1(org.eclipse.jgit.transport.B1.B);
        O1(org.eclipse.jgit.transport.C1374u1.B);
        O1(org.eclipse.jgit.transport.C1368s1.F);
        O1(org.eclipse.jgit.transport.C1380w1.B);
        O1(org.eclipse.jgit.transport.D1.C);
        O1(org.eclipse.jgit.transport.C1386y1.R);
        O1(org.eclipse.jgit.transport.C1386y1.Q);
        O1(org.eclipse.jgit.transport.C1383x1.D);
        Q1();
        x = new org.eclipse.jgit.transport.V0("refs/tags/*:refs/tags/*");
        y = new org.eclipse.jgit.transport.V0("refs/heads/*:refs/heads/*");
    }

    public AbstractC1365r1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) {
        this.c = "git-upload-pack";
        this.d = java.util.Collections.emptyList();
        this.e = org.eclipse.jgit.transport.EnumC1348l1.NO_TAGS;
        this.f = true;
        this.g = "git-receive-pack";
        this.h = java.util.Collections.emptyList();
        this.i = false;
        this.n = org.eclipse.jgit.transport.I.d;
        org.eclipse.jgit.transport.C1363q1 c1363q1 = (org.eclipse.jgit.transport.C1363q1) n0Var.z().l(org.eclipse.jgit.transport.C1363q1.q);
        this.a = n0Var;
        this.b = g1;
        this.l = c1363q1.j();
        this.q = org.eclipse.jgit.transport.AbstractC1369t.c();
        this.t = M50.c.g(n0Var, this.s);
    }

    public static void G2(org.eclipse.jgit.transport.C1 c1) {
        for (java.lang.ref.WeakReference<org.eclipse.jgit.transport.C1> weakReference : u) {
            org.eclipse.jgit.transport.C1 c12 = weakReference.get();
            if (c12 == null || c12 == c1) {
                u.remove(weakReference);
            }
        }
    }

    public static void M0(java.lang.ClassLoader classLoader, java.lang.String str) {
        try {
            for (java.lang.reflect.Field field : java.lang.Class.forName(str, false, classLoader).getDeclaredFields()) {
                if ((field.getModifiers() & 8) == 8 && org.eclipse.jgit.transport.C1.class.isAssignableFrom(field.getType())) {
                    try {
                        org.eclipse.jgit.transport.C1 c1 = (org.eclipse.jgit.transport.C1) field.get(null);
                        if (c1 != null) {
                            O1(c1);
                        }
                    } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException unused) {
                    }
                }
            }
        } catch (java.lang.ClassNotFoundException unused2) {
        }
    }

    public static void O1(org.eclipse.jgit.transport.C1 c1) {
        u.add(0, new java.lang.ref.WeakReference<>(c1));
    }

    public static void Q1() {
        java.lang.ClassLoader contextClassLoader = java.lang.Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null) {
            contextClassLoader = org.eclipse.jgit.transport.AbstractC1365r1.class.getClassLoader();
        }
        java.util.Enumeration<java.net.URL> enumerationC = c(contextClassLoader);
        while (enumerationC.hasMoreElements()) {
            Y1(contextClassLoader, enumerationC.nextElement());
        }
    }

    public static org.eclipse.jgit.transport.AbstractC1365r1 R0(e60.n0 n0Var, java.lang.String str) throws H50.T, java.net.URISyntaxException, H50.B {
        return U0(n0Var, str, org.eclipse.jgit.transport.AbstractC1365r1.a.FETCH);
    }

    public static org.eclipse.jgit.transport.AbstractC1365r1 U0(e60.n0 n0Var, java.lang.String str, org.eclipse.jgit.transport.AbstractC1365r1.a aVar) throws H50.T, java.net.URISyntaxException, H50.B {
        if (n0Var == null) {
            return g1(new org.eclipse.jgit.transport.G1(str));
        }
        org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(n0Var.z(), str);
        return d(w0) ? e1(n0Var, new org.eclipse.jgit.transport.G1(str), null) : a1(n0Var, w0, aVar);
    }

    public static org.eclipse.jgit.transport.AbstractC1365r1 W0(e60.n0 n0Var, org.eclipse.jgit.transport.W0 w0) throws H50.T, H50.B {
        return a1(n0Var, w0, org.eclipse.jgit.transport.AbstractC1365r1.a.FETCH);
    }

    public static void Y1(java.lang.ClassLoader classLoader, java.net.URL url) {
        int iIndexOf;
        java.lang.Throwable th = null;
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(url.openStream(), java.nio.charset.StandardCharsets.UTF_8));
            while (true) {
                try {
                    java.lang.String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return;
                    }
                    java.lang.String strTrim = line.trim();
                    if (strTrim.length() != 0 && (iIndexOf = strTrim.indexOf(35)) != 0) {
                        if (iIndexOf != -1) {
                            strTrim = strTrim.substring(0, iIndexOf).trim();
                        }
                        M0(classLoader, strTrim);
                    }
                } catch (java.lang.Throwable th2) {
                    bufferedReader.close();
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.io.IOException unused) {
                    return;
                }
            }
            throw null;
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = z;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.AbstractC1365r1.a.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.AbstractC1365r1.a.FETCH.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.AbstractC1365r1.a.PUSH.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        z = iArr2;
        return iArr2;
    }

    public static org.eclipse.jgit.transport.AbstractC1365r1 a1(e60.n0 n0Var, org.eclipse.jgit.transport.W0 w0, org.eclipse.jgit.transport.AbstractC1365r1.a aVar) throws H50.T, H50.B {
        java.util.List<org.eclipse.jgit.transport.G1> listM0 = m0(w0, aVar);
        if (listM0.isEmpty()) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().S9, w0.getName()));
        }
        org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1E1 = e1(n0Var, listM0.get(0), w0.getName());
        abstractC1365r1E1.b(w0);
        return abstractC1365r1E1;
    }

    public static java.util.Enumeration<java.net.URL> c(java.lang.ClassLoader classLoader) {
        try {
            return classLoader.getResources("META-INF/services/" + org.eclipse.jgit.transport.AbstractC1365r1.class.getName());
        } catch (java.io.IOException unused) {
            return new java.util.Vector().elements();
        }
    }

    public static org.eclipse.jgit.transport.AbstractC1365r1 c1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1) throws H50.T, H50.B {
        return e1(n0Var, g1, null);
    }

    public static boolean d(org.eclipse.jgit.transport.W0 w0) {
        return w0.m().isEmpty() && w0.h().isEmpty();
    }

    public static java.util.Collection<org.eclipse.jgit.transport.V0> e(e60.n0 n0Var, java.util.Collection<org.eclipse.jgit.transport.V0> collection) throws java.io.IOException {
        java.util.List<e60.InterfaceC0783b0> listN = n0Var.m0().n();
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        for (org.eclipse.jgit.transport.V0 v0 : collection) {
            if (v0.n()) {
                for (e60.InterfaceC0783b0 interfaceC0783b0 : listN) {
                    if (v0.s(interfaceC0783b0)) {
                        linkedHashSet.add(v0.f(interfaceC0783b0));
                    }
                }
            } else {
                linkedHashSet.add(v0);
            }
        }
        return linkedHashSet;
    }

    public static org.eclipse.jgit.transport.AbstractC1365r1 e1(e60.n0 n0Var, org.eclipse.jgit.transport.G1 g1, java.lang.String str) throws H50.T, H50.B {
        for (java.lang.ref.WeakReference<org.eclipse.jgit.transport.C1> weakReference : u) {
            org.eclipse.jgit.transport.C1 c1 = weakReference.get();
            if (c1 == null) {
                u.remove(weakReference);
            } else if (c1.c(g1, n0Var, str)) {
                org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1J = c1.j(g1, n0Var, str);
                M50.f fVarG = M50.c.g(n0Var, abstractC1365r1J.s);
                abstractC1365r1J.t = fVarG;
                fVarG.n(g1.toString());
                abstractC1365r1J.t.o(str);
                return abstractC1365r1J;
            }
        }
        throw new H50.B(java.text.MessageFormat.format(P50.a.d().Cd, g1));
    }

    public static java.util.Collection<org.eclipse.jgit.transport.X0> g(e60.n0 n0Var, java.util.Collection<org.eclipse.jgit.transport.V0> collection, java.util.Collection<org.eclipse.jgit.transport.V0> collection2) throws java.io.IOException {
        return j(n0Var, collection, java.util.Collections.emptyMap(), collection2);
    }

    public static org.eclipse.jgit.transport.AbstractC1365r1 g1(org.eclipse.jgit.transport.G1 g1) throws H50.T, H50.B {
        for (java.lang.ref.WeakReference<org.eclipse.jgit.transport.C1> weakReference : u) {
            org.eclipse.jgit.transport.C1 c1 = weakReference.get();
            if (c1 == null) {
                u.remove(weakReference);
            } else if (c1.c(g1, null, null)) {
                return c1.i(g1);
            }
        }
        throw new H50.B(java.text.MessageFormat.format(P50.a.d().Cd, g1));
    }

    public static java.util.Collection<org.eclipse.jgit.transport.X0> j(e60.n0 n0Var, java.util.Collection<org.eclipse.jgit.transport.V0> collection, java.util.Map<java.lang.String, org.eclipse.jgit.transport.U0> map, java.util.Collection<org.eclipse.jgit.transport.V0> collection2) throws java.io.IOException {
        if (collection2 == null) {
            collection2 = java.util.Collections.emptyList();
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        for (org.eclipse.jgit.transport.V0 v0 : e(n0Var, collection)) {
            java.lang.String strK = v0.k();
            e60.InterfaceC0783b0 interfaceC0783b0J = n0Var.j(strK);
            if (interfaceC0783b0J != null) {
                strK = interfaceC0783b0J.getName();
            }
            java.lang.String str = strK;
            java.lang.String strJ = v0.j();
            if (strJ == null) {
                strJ = str;
            }
            if (interfaceC0783b0J != null && !strJ.startsWith(e60.C0805v.G)) {
                java.lang.String name = interfaceC0783b0J.getName();
                strJ = java.lang.String.valueOf(name.substring(0, name.indexOf(47, 5) + 1)) + strJ;
            }
            java.lang.String str2 = strJ;
            boolean zL = v0.l();
            java.lang.String strS = s(str2, collection2);
            org.eclipse.jgit.transport.U0 u0 = map.get(str2);
            linkedList.add(new org.eclipse.jgit.transport.X0(n0Var, str, str2, zL, strS, u0 == null ? null : n0Var.A2(u0.a())));
        }
        return linkedList;
    }

    public static java.util.List<org.eclipse.jgit.transport.C1> k0() {
        java.util.List<java.lang.ref.WeakReference<org.eclipse.jgit.transport.C1>> list = u;
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (java.lang.ref.WeakReference<org.eclipse.jgit.transport.C1> weakReference : list) {
            org.eclipse.jgit.transport.C1 c1 = weakReference.get();
            if (c1 != null) {
                arrayList.add(c1);
            } else {
                u.remove(weakReference);
            }
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public static java.util.List<org.eclipse.jgit.transport.AbstractC1365r1> k1(e60.n0 n0Var, java.lang.String str) throws H50.T, java.net.URISyntaxException, H50.B {
        return m1(n0Var, str, org.eclipse.jgit.transport.AbstractC1365r1.a.FETCH);
    }

    public static java.util.List<org.eclipse.jgit.transport.G1> m0(org.eclipse.jgit.transport.W0 w0, org.eclipse.jgit.transport.AbstractC1365r1.a aVar) {
        int i = a()[aVar.ordinal()];
        if (i == 1) {
            return w0.m();
        }
        if (i != 2) {
            throw new java.lang.IllegalArgumentException(aVar.toString());
        }
        java.util.List<org.eclipse.jgit.transport.G1> listH = w0.h();
        return listH.isEmpty() ? w0.m() : listH;
    }

    public static java.util.List<org.eclipse.jgit.transport.AbstractC1365r1> m1(e60.n0 n0Var, java.lang.String str, org.eclipse.jgit.transport.AbstractC1365r1.a aVar) throws H50.T, java.net.URISyntaxException, H50.B {
        org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(n0Var.z(), str);
        if (!d(w0)) {
            return w1(n0Var, w0, aVar);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(1);
        arrayList.add(e1(n0Var, new org.eclipse.jgit.transport.G1(str), null));
        return arrayList;
    }

    public static java.lang.String s(java.lang.String str, java.util.Collection<org.eclipse.jgit.transport.V0> collection) {
        for (org.eclipse.jgit.transport.V0 v0 : collection) {
            if (v0.t(str)) {
                return v0.n() ? v0.g(str).j() : v0.j();
            }
        }
        return null;
    }

    public static java.util.List<org.eclipse.jgit.transport.AbstractC1365r1> u1(e60.n0 n0Var, org.eclipse.jgit.transport.W0 w0) throws H50.T, H50.B {
        return w1(n0Var, w0, org.eclipse.jgit.transport.AbstractC1365r1.a.FETCH);
    }

    public static java.util.List<org.eclipse.jgit.transport.AbstractC1365r1> w1(e60.n0 n0Var, org.eclipse.jgit.transport.W0 w0, org.eclipse.jgit.transport.AbstractC1365r1.a aVar) throws H50.T, H50.B {
        java.util.List<org.eclipse.jgit.transport.G1> listM0 = m0(w0, aVar);
        java.util.ArrayList arrayList = new java.util.ArrayList(listM0.size());
        java.util.Iterator<org.eclipse.jgit.transport.G1> it = listM0.iterator();
        while (it.hasNext()) {
            org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1E1 = e1(n0Var, it.next(), w0.getName());
            abstractC1365r1E1.b(w0);
            arrayList.add(abstractC1365r1E1);
        }
        return arrayList;
    }

    public void A2(boolean z2) {
        this.j = z2;
    }

    public e60.K B() {
        return this.l;
    }

    public abstract org.eclipse.jgit.transport.B B1() throws H50.T, H50.B;

    public void B2(java.util.List<java.lang.String> list) {
        this.r = list;
    }

    public void C2(boolean z2) {
        this.i = z2;
    }

    public void D2(boolean z2) {
        this.m = z2;
    }

    public abstract org.eclipse.jgit.transport.J0 E1() throws H50.T, H50.B;

    public void E2(org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1) {
        if (enumC1348l1 == null) {
            enumC1348l1 = org.eclipse.jgit.transport.EnumC1348l1.AUTO_FOLLOW;
        }
        this.e = enumC1348l1;
    }

    public boolean F0() {
        return this.i;
    }

    public org.eclipse.jgit.transport.L0 F1(e60.Y y2, java.util.Collection<org.eclipse.jgit.transport.X0> collection) throws H50.T, H50.B {
        return H1(y2, collection, null);
    }

    public void F2(int i) {
        this.o = i;
    }

    public org.eclipse.jgit.transport.L0 H1(e60.Y y2, java.util.Collection<org.eclipse.jgit.transport.X0> collection, java.io.OutputStream outputStream) throws H50.T, H50.B {
        if (collection == null || collection.isEmpty()) {
            try {
                collection = o(this.h);
                if (collection.isEmpty()) {
                    throw new H50.T(P50.a.d().h8);
                }
            } catch (java.io.IOException e) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().e9, e.getMessage()), e);
            }
        }
        M50.f fVar = this.t;
        if (fVar != null) {
            try {
                fVar.m(collection);
                this.t.call();
            } catch (C50.C0220a | java.io.IOException e2) {
                throw new H50.T(e2.getMessage(), e2);
            }
        }
        return new org.eclipse.jgit.transport.K0(this, collection, outputStream).a(y2);
    }

    public boolean I0() {
        return this.m;
    }

    public java.lang.String P() {
        return this.g;
    }

    public java.lang.String Q() {
        return this.c;
    }

    public p60.C1432a R() {
        if (this.p == null) {
            this.p = new p60.C1432a(this.a);
        }
        return this.p;
    }

    public java.util.List<java.lang.String> V() {
        return this.r;
    }

    public org.eclipse.jgit.transport.EnumC1348l1 X() {
        return this.e;
    }

    public int a0() {
        return this.o;
    }

    public void b(org.eclipse.jgit.transport.W0 w0) {
        y2(w0.n());
        x2(w0.i());
        E2(w0.k());
        this.d = w0.f();
        this.h = w0.g();
        this.o = w0.l();
    }

    public void b2(boolean z2) {
        if (z2 && this.l == null) {
            w2(new e60.K());
        } else {
            if (z2 || this.l == null) {
                return;
            }
            w2(null);
        }
    }

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public org.eclipse.jgit.transport.F f(e60.Y y2, java.util.Collection<org.eclipse.jgit.transport.V0> collection) throws H50.T, H50.B {
        if (collection == null || collection.isEmpty()) {
            if (this.d.isEmpty()) {
                throw new H50.T(P50.a.d().g8);
            }
            collection = this.d;
        } else if (!this.d.isEmpty()) {
            java.util.ArrayList arrayList = new java.util.ArrayList(collection);
            java.util.Iterator<org.eclipse.jgit.transport.V0> it = collection.iterator();
            while (it.hasNext()) {
                java.lang.String strK = it.next().k();
                java.util.Iterator<org.eclipse.jgit.transport.V0> it2 = this.d.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    org.eclipse.jgit.transport.V0 next = it2.next();
                    java.lang.String strK2 = next.k();
                    java.lang.String strJ = next.j();
                    if (strK2.equals(strK) && strJ != null) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
            collection = arrayList;
        }
        org.eclipse.jgit.transport.F f = new org.eclipse.jgit.transport.F();
        new org.eclipse.jgit.transport.D(this, collection).g(y2, f);
        this.a.b(y2);
        return f;
    }

    public void f2(org.eclipse.jgit.transport.AbstractC1369t abstractC1369t) {
        this.q = abstractC1369t;
    }

    public void i2(boolean z2) {
        this.k = z2;
    }

    public void k2(boolean z2) {
        this.f = z2;
    }

    public org.eclipse.jgit.transport.G1 l0() {
        return this.b;
    }

    public java.util.Collection<org.eclipse.jgit.transport.X0> o(java.util.Collection<org.eclipse.jgit.transport.V0> collection) throws java.io.IOException {
        return j(this.a, collection, java.util.Collections.emptyMap(), this.d);
    }

    public boolean o0() {
        return B() != null;
    }

    public boolean p0() {
        return this.k;
    }

    public java.util.Collection<org.eclipse.jgit.transport.X0> r(java.util.Collection<org.eclipse.jgit.transport.V0> collection, java.util.Map<java.lang.String, org.eclipse.jgit.transport.U0> map) throws java.io.IOException {
        return j(this.a, collection, map, this.d);
    }

    @java.lang.Deprecated
    public final void u2(long j) {
        v2(org.eclipse.jgit.transport.I.g(j));
    }

    public boolean v0() {
        return this.f;
    }

    public final void v2(@A50.a org.eclipse.jgit.transport.I i) {
        java.util.Objects.requireNonNull(i);
        this.n = i;
    }

    public org.eclipse.jgit.transport.AbstractC1369t w() {
        return this.q;
    }

    public boolean w0() {
        return this.j;
    }

    public void w2(e60.K k) {
        this.l = k;
    }

    @java.lang.Deprecated
    public final long x() {
        return this.n.d();
    }

    public void x2(java.lang.String str) {
        if (str == null || str.length() <= 0) {
            this.g = "git-receive-pack";
        } else {
            this.g = str;
        }
    }

    public void y2(java.lang.String str) {
        if (str == null || str.length() <= 0) {
            this.c = "git-upload-pack";
        } else {
            this.c = str;
        }
    }

    public final org.eclipse.jgit.transport.I z() {
        return this.n;
    }

    public void z2(p60.C1432a c1432a) {
        this.p = c1432a;
    }

    public AbstractC1365r1(org.eclipse.jgit.transport.G1 g1) {
        this.c = "git-upload-pack";
        this.d = java.util.Collections.emptyList();
        this.e = org.eclipse.jgit.transport.EnumC1348l1.NO_TAGS;
        this.f = true;
        this.g = "git-receive-pack";
        this.h = java.util.Collections.emptyList();
        this.i = false;
        this.n = org.eclipse.jgit.transport.I.d;
        this.b = g1;
        this.a = null;
        this.l = new e60.K();
        this.q = org.eclipse.jgit.transport.AbstractC1369t.c();
    }
}
