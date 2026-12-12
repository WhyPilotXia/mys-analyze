package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k2 extends org.eclipse.jgit.transport.AbstractC1334h {
    public final e60.n0 e;
    public final e60.K f;
    public final java.util.List<org.eclipse.jgit.transport.m2> g;
    public int h;
    public final m60.O i;
    public final t60.C1601g j;
    public final m60.H k;
    public final m60.H l;
    public final m60.H m;
    public final m60.C1152k n;
    public java.util.LinkedList<e60.M> o;
    public final java.util.LinkedList<org.eclipse.jgit.transport.m2> p;
    public final java.util.LinkedList<org.eclipse.jgit.transport.m2> q;
    public final java.util.LinkedList<org.eclipse.jgit.transport.k2.a> r;
    public final java.util.Set<java.lang.String> s;
    public final e60.I t = new e60.I();
    public final java.util.HashMap<e60.M, java.util.List<java.lang.Throwable>> u;
    public java.lang.String v;
    public final java.util.List<U50.C0427z0> w;
    public final e60.T x;
    public final e60.V y;

    public class a {
        public final org.eclipse.jgit.transport.m2 a;
        public final java.lang.String b;
        public final java.lang.String c;
        public java.io.File d;
        public U50.AbstractC0411r0 e;

        public a(org.eclipse.jgit.transport.m2 m2Var, java.lang.String str) {
            this.a = m2Var;
            this.b = str;
            java.lang.String strSubstring = java.lang.String.valueOf(str.substring(0, str.length() - 5)) + ".idx";
            this.c = strSubstring;
            strSubstring = strSubstring.startsWith("pack-") ? strSubstring.substring(5) : strSubstring;
            strSubstring = strSubstring.endsWith(".idx") ? strSubstring.substring(0, strSubstring.length() - 4) : strSubstring;
            if (org.eclipse.jgit.transport.k2.this.e.l0() instanceof U50.C0388f0) {
                this.d = new java.io.File(((U50.C0388f0) org.eclipse.jgit.transport.k2.this.e.l0()).l(), "walk-" + strSubstring + ".walkidx");
            }
        }

        public void a(e60.Y y) throws java.io.IOException {
            org.eclipse.jgit.transport.m2.a aVarH = this.a.h("pack/" + this.b);
            try {
                org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0X = org.eclipse.jgit.transport.k2.this.x.x(aVarH.a);
                abstractC1314a0X.j0(false);
                abstractC1314a0X.s0(org.eclipse.jgit.transport.k2.this.f);
                abstractC1314a0X.o0(org.eclipse.jgit.transport.k2.this.v);
                U50.C0427z0 c0427z0T = abstractC1314a0X.T(y);
                if (c0427z0T != null) {
                    org.eclipse.jgit.transport.k2.this.w.add(c0427z0T);
                }
            } finally {
                aVarH.a.close();
            }
        }

        public void b(e60.Y y) throws java.io.IOException {
            int i;
            if (this.e != null) {
                return;
            }
            java.io.File file = this.d;
            if (file == null) {
                this.d = java.io.File.createTempFile("jgit-walk-", ".idx");
            } else if (file.isFile()) {
                try {
                    this.e = U50.AbstractC0411r0.r(this.d);
                    return;
                } catch (java.io.FileNotFoundException unused) {
                }
            }
            org.eclipse.jgit.transport.m2.a aVarH = this.a.h("pack/" + this.c);
            java.lang.String str = "Get " + this.c.substring(0, 12) + "..idx";
            long j = aVarH.b;
            y.b(str, j < 0 ? 0 : (int) (j / e60.r.e));
            java.lang.Throwable th = null;
            try {
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(this.d);
                try {
                    byte[] bArr = new byte[2048];
                    while (!y.isCancelled() && (i = aVarH.a.read(bArr)) >= 0) {
                        fileOutputStream.write(bArr, 0, i);
                        y.update(i / 1024);
                    }
                    aVarH.a.close();
                    y.c();
                    if (y.isCancelled()) {
                        v60.C1758t.g(this.d);
                        return;
                    }
                    try {
                        this.e = U50.AbstractC0411r0.r(this.d);
                    } catch (java.io.IOException e) {
                        v60.C1758t.g(this.d);
                        throw e;
                    }
                } finally {
                    fileOutputStream.close();
                }
            } catch (java.lang.Throwable th2) {
                try {
                    if (0 == 0) {
                        throw th2;
                    }
                    if (null != th2) {
                        try {
                            th.addSuppressed(th2);
                        } catch (java.io.IOException e2) {
                            v60.C1758t.g(this.d);
                            throw e2;
                        }
                    }
                    throw null;
                } catch (java.lang.Throwable th3) {
                    aVarH.a.close();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k2(org.eclipse.jgit.transport.n2 n2Var, org.eclipse.jgit.transport.m2 m2Var) {
        org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1 = (org.eclipse.jgit.transport.AbstractC1365r1) n2Var;
        e60.n0 n0Var = abstractC1365r1.a;
        this.e = n0Var;
        this.f = abstractC1365r1.B();
        e60.T tK1 = n0Var.k1();
        this.x = tK1;
        e60.V vZ = tK1.z();
        this.y = vZ;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.g = arrayList;
        arrayList.add(m2Var);
        this.r = new java.util.LinkedList<>();
        this.s = new java.util.HashSet();
        java.util.LinkedList<org.eclipse.jgit.transport.m2> linkedList = new java.util.LinkedList<>();
        this.p = linkedList;
        linkedList.add(m2Var);
        java.util.LinkedList<org.eclipse.jgit.transport.m2> linkedList2 = new java.util.LinkedList<>();
        this.q = linkedList2;
        linkedList2.add(m2Var);
        this.u = new java.util.HashMap<>();
        this.w = new java.util.ArrayList(4);
        m60.O o = new m60.O(vZ);
        this.i = o;
        o.Q2(false);
        this.j = new t60.C1601g(vZ);
        this.k = o.x2("COMPLETE");
        this.l = o.x2("IN_WORK_QUEUE");
        this.m = o.x2("LOCALLY_SEEN");
        this.n = new m60.C1152k();
        this.o = new java.util.LinkedList<>();
    }

    public final void B(m60.N n) throws java.io.IOException {
        if (n.W0(this.k)) {
            return;
        }
        n.Q0(this.k);
        this.j.F1(n);
        while (this.j.k1()) {
            e60.AbstractC0773A abstractC0773AZ = this.j.z(0);
            int iG = abstractC0773AZ.g();
            if (iG == 2) {
                this.j.X(this.t, 0);
                m60.J jQ1 = this.i.Q1(this.t, iG);
                if (!jQ1.W0(this.k)) {
                    jQ1.Q0(this.k);
                    this.j.c();
                }
            } else if (iG == 3) {
                this.j.X(this.t, 0);
                this.i.Q1(this.t, iG).Q0(this.k);
            } else if (!e60.AbstractC0773A.n.equals(abstractC0773AZ)) {
                this.j.X(this.t, 0);
                throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().U1, abstractC0773AZ, this.t.Q(), this.j.m0(), n.Q()));
            }
        }
    }

    @Override // org.eclipse.jgit.transport.B
    public boolean I1() {
        return true;
    }

    public final void P(m60.J j) {
        if (j.W0(this.k) || j.W0(this.l)) {
            return;
        }
        j.Q0(this.l);
        this.o.add(j);
    }

    public final void Q(e60.M m) throws H50.C0247h, H50.T {
        m60.J jB2;
        try {
            if (m instanceof m60.J) {
                jB2 = (m60.J) m;
                if (jB2.W0(this.k)) {
                    return;
                } else {
                    this.i.E2(jB2);
                }
            } else {
                jB2 = this.i.B2(m);
                if (jB2.W0(this.k)) {
                    return;
                }
            }
            int iV0 = jB2.V0();
            if (iV0 == 1) {
                V(jB2);
            } else if (iV0 == 2) {
                a0(jB2);
            } else if (iV0 == 3) {
                R(jB2);
            } else {
                if (iV0 != 4) {
                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().Uc, m.Q()));
                }
                X(jB2);
            }
            this.u.remove(m);
        } catch (java.io.IOException e) {
            throw new H50.T(java.text.MessageFormat.format(P50.a.d().M0, m.Q()), e);
        }
    }

    public final void R(m60.J j) throws H50.T {
        try {
            if (!this.y.P(j, 3)) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().O0, j.Q()), new H50.C0260v(j, e60.C0805v.g));
            }
            j.Q0(this.k);
        } catch (java.io.IOException e) {
            throw new H50.T(java.text.MessageFormat.format(P50.a.d().O0, j.Q()), e);
        }
    }

    public final void V(m60.J j) throws H50.T {
        m60.F f = (m60.F) j;
        w(f.l1());
        P(f.z1());
        for (m60.F f2 : f.v1()) {
            P(f2);
        }
        j.Q0(this.k);
    }

    public final void X(m60.J j) {
        P(((m60.M) j).f1());
        j.Q0(this.k);
    }

    @Override // org.eclipse.jgit.transport.B
    public void X0(java.lang.String str) {
        this.v = str;
    }

    public final void a0(m60.J j) throws H50.C0247h, H50.T {
        try {
            this.j.F1(j);
            while (this.j.k1()) {
                e60.AbstractC0773A abstractC0773AZ = this.j.z(0);
                int iG = abstractC0773AZ.g();
                if (iG == 2 || iG == 3) {
                    this.j.X(this.t, 0);
                    P(this.i.Q1(this.t, iG));
                } else if (!e60.AbstractC0773A.n.equals(abstractC0773AZ)) {
                    this.j.X(this.t, 0);
                    throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().a6, abstractC0773AZ, this.t.Q(), this.j.m0(), j.U0().Q()));
                }
            }
            j.Q0(this.k);
        } catch (java.io.IOException e) {
            throw new H50.T(java.text.MessageFormat.format(P50.a.d().V0, j.Q()), e);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public void close() {
        this.x.close();
        this.y.close();
        java.util.Iterator<org.eclipse.jgit.transport.k2.a> it = this.r.iterator();
        while (it.hasNext()) {
            java.io.File file = it.next().d;
            if (file != null) {
                file.delete();
            }
        }
        java.util.Iterator<org.eclipse.jgit.transport.m2> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    @Override // org.eclipse.jgit.transport.B
    public java.util.Collection<U50.C0427z0> d1() {
        return this.w;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1334h
    public void f(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set) throws H50.C0247h, H50.T {
        z(set);
        l0(collection);
        while (!y.isCancelled() && !this.o.isEmpty()) {
            e60.M mRemoveFirst = this.o.removeFirst();
            if (!(mRemoveFirst instanceof m60.J) || !((m60.J) mRemoveFirst).W0(this.k)) {
                o(y, mRemoveFirst);
            }
            Q(mRemoveFirst);
        }
        try {
            this.x.flush();
        } catch (java.io.IOException e) {
            throw new H50.T(e.getMessage(), e);
        }
    }

    public final boolean g(e60.AbstractC0782b abstractC0782b) throws H50.T {
        try {
            return this.y.B(abstractC0782b);
        } catch (java.io.IOException e) {
            throw new H50.T(java.text.MessageFormat.format(P50.a.d().T0, abstractC0782b.Q()), e);
        }
    }

    public final boolean j(e60.AbstractC0782b abstractC0782b, java.lang.String str, org.eclipse.jgit.transport.m2 m2Var) throws H50.T, H50.C0257s {
        try {
            p0(abstractC0782b, m2Var.h(str).a());
            return true;
        } catch (java.io.FileNotFoundException e) {
            m0(abstractC0782b, e);
            return false;
        } catch (java.io.IOException e2) {
            throw new H50.T(java.text.MessageFormat.format(P50.a.d().s0, abstractC0782b.Q()), e2);
        }
    }

    public final void k0(m60.F f) throws java.io.IOException {
        if (f.W0(this.m)) {
            return;
        }
        this.i.E2(f);
        f.Q0(this.m);
        f.Q0(this.k);
        f.d1(this.k);
        this.n.d(f);
    }

    public final void l0(java.util.Collection<e60.InterfaceC0783b0> collection) throws H50.T {
        java.util.HashSet hashSet = new java.util.HashSet();
        for (e60.InterfaceC0783b0 interfaceC0783b0 : collection) {
            e60.M mA = interfaceC0783b0.a();
            if (mA == null) {
                throw new java.lang.NullPointerException(java.text.MessageFormat.format(P50.a.d().oc, interfaceC0783b0.getName()));
            }
            try {
                m60.J jB2 = this.i.B2(mA);
                if (!jB2.W0(this.k) && hashSet.add(mA)) {
                    jB2.Q0(this.l);
                    this.o.add(jB2);
                }
            } catch (H50.C0260v unused) {
                if (hashSet.add(mA)) {
                    this.o.add(mA);
                }
            } catch (java.io.IOException e) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().M0, mA.Q()), e);
            }
        }
    }

    public final void m0(e60.AbstractC0782b abstractC0782b, java.lang.Throwable th) {
        e60.M mE = abstractC0782b.e();
        java.util.List<java.lang.Throwable> arrayList = this.u.get(mE);
        if (arrayList == null) {
            arrayList = new java.util.ArrayList<>(2);
            this.u.put(mE, arrayList);
        }
        arrayList.add(th);
    }

    public final void o(e60.Y y, e60.AbstractC0782b abstractC0782b) throws H50.T {
        if (g(abstractC0782b)) {
            return;
        }
        while (!r(y, abstractC0782b)) {
            java.lang.String strQ = abstractC0782b.Q();
            java.lang.String strSubstring = strQ.substring(0, 2);
            java.lang.String str = java.lang.String.valueOf(strSubstring) + K50.c.r + strQ.substring(2);
            for (int i = this.h; i < this.g.size(); i++) {
                if (j(abstractC0782b, str, this.g.get(i))) {
                    this.h = i;
                    return;
                }
            }
            for (int i2 = 0; i2 < this.h; i2++) {
                if (j(abstractC0782b, str, this.g.get(i2))) {
                    this.h = i2;
                    return;
                }
            }
            while (!this.p.isEmpty()) {
                org.eclipse.jgit.transport.m2 m2VarRemoveFirst = this.p.removeFirst();
                try {
                    y.b(P50.a.d().O6, 0);
                    java.util.Collection<java.lang.String> collectionF = m2VarRemoveFirst.f();
                    if (collectionF != null && !collectionF.isEmpty()) {
                        for (java.lang.String str2 : collectionF) {
                            if (this.s.add(str2)) {
                                this.r.add(new org.eclipse.jgit.transport.k2.a(m2VarRemoveFirst, str2));
                            }
                        }
                        if (r(y, abstractC0782b)) {
                            return;
                        }
                    }
                } catch (java.io.IOException e) {
                    m0(abstractC0782b, e);
                } finally {
                    y.c();
                }
            }
            java.util.Collection<org.eclipse.jgit.transport.m2> collectionS = s(abstractC0782b, y);
            if (collectionS == null || collectionS.isEmpty()) {
                java.util.List<java.lang.Throwable> list = this.u.get(abstractC0782b);
                H50.T t = new H50.T(java.text.MessageFormat.format(P50.a.d().x0, abstractC0782b.Q()));
                if (list != null && !list.isEmpty()) {
                    if (list.size() == 1) {
                        t.initCause(list.get(0));
                    } else {
                        t.initCause(new H50.C0245f(list));
                    }
                }
                throw t;
            }
            for (org.eclipse.jgit.transport.m2 m2Var : collectionS) {
                this.g.add(m2Var);
                this.p.add(m2Var);
                this.q.add(m2Var);
            }
        }
    }

    public final java.util.Iterator<e60.M> o0() {
        java.util.Iterator<e60.M> it = this.o.iterator();
        this.o = new java.util.LinkedList<>();
        return it;
    }

    public final void p0(e60.AbstractC0782b abstractC0782b, byte[] bArr) throws H50.C0257s, java.io.IOException {
        try {
            e60.U uH = U50.P0.h(bArr, abstractC0782b);
            int iH = uH.h();
            byte[] bArrE = uH.e();
            e60.K k = this.f;
            if (k != null) {
                try {
                    k.b(abstractC0782b, iH, bArrE);
                } catch (H50.C0247h e) {
                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().cc, e60.C0805v.g(iH), abstractC0782b.Q(), e.getMessage()));
                }
            }
            e60.M mJ = this.x.j(iH, bArrE);
            if (!e60.AbstractC0782b.C(abstractC0782b, mJ)) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().h5, abstractC0782b.Q(), mJ.Q(), e60.C0805v.g(iH), java.lang.Integer.valueOf(bArr.length)));
            }
        } catch (H50.C0247h e2) {
            java.io.FileNotFoundException fileNotFoundException = new java.io.FileNotFoundException(abstractC0782b.Q());
            fileNotFoundException.initCause(e2);
            throw fileNotFoundException;
        }
    }

    public final boolean r(e60.Y y, e60.AbstractC0782b abstractC0782b) throws H50.C0247h, H50.T {
        java.util.Iterator<org.eclipse.jgit.transport.k2.a> it = this.r.iterator();
        while (it.hasNext() && !y.isCancelled()) {
            org.eclipse.jgit.transport.k2.a next = it.next();
            try {
                next.b(y);
            } catch (java.io.IOException e) {
                m0(abstractC0782b, e);
                it.remove();
            }
            if (y.isCancelled()) {
                return false;
            }
            if (next.e.p(abstractC0782b)) {
                try {
                    try {
                        next.a(y);
                        try {
                            java.io.File file = next.d;
                            if (file != null) {
                                v60.C1758t.g(file);
                            }
                            it.remove();
                            if (g(abstractC0782b)) {
                                java.util.Iterator<e60.M> itO0 = o0();
                                while (itO0.hasNext()) {
                                    e60.M next2 = itO0.next();
                                    if (next.e.p(next2)) {
                                        itO0.remove();
                                        Q(next2);
                                    } else {
                                        this.o.add(next2);
                                    }
                                }
                                return true;
                            }
                            m0(abstractC0782b, new java.io.FileNotFoundException(java.text.MessageFormat.format(P50.a.d().p8, abstractC0782b.Q(), next.b)));
                        } catch (java.io.IOException e2) {
                            throw new H50.T(e2.getMessage(), e2);
                        }
                    } catch (java.io.IOException e3) {
                        m0(abstractC0782b, e3);
                        try {
                            if (next.d != null) {
                                v60.C1758t.g(next.d);
                            }
                            it.remove();
                        } catch (java.io.IOException e4) {
                            throw new H50.T(e4.getMessage(), e4);
                        }
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        java.io.File file2 = next.d;
                        if (file2 != null) {
                            v60.C1758t.g(file2);
                        }
                        it.remove();
                        throw th;
                    } catch (java.io.IOException e5) {
                        throw new H50.T(e5.getMessage(), e5);
                    }
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final java.util.Collection<org.eclipse.jgit.transport.m2> s(e60.AbstractC0782b abstractC0782b, e60.Y y) {
        java.util.Collection<org.eclipse.jgit.transport.m2> collectionE;
        while (!this.q.isEmpty()) {
            org.eclipse.jgit.transport.m2 m2VarRemoveFirst = this.q.removeFirst();
            try {
                try {
                    y.b(P50.a.d().N6, 0);
                    collectionE = m2VarRemoveFirst.e();
                } catch (java.io.IOException e) {
                    m0(abstractC0782b, e);
                }
                if (collectionE != null && !collectionE.isEmpty()) {
                    return collectionE;
                }
            } finally {
                y.c();
            }
        }
        return null;
    }

    public final void w(int i) throws H50.T {
        while (true) {
            try {
                m60.F fN = this.n.n();
                if (fN != null && fN.l1() >= i) {
                    this.n.a();
                    B(fN.z1());
                    for (m60.F f : fN.v1()) {
                        k0(f);
                    }
                }
                return;
            } catch (java.io.IOException e) {
                throw new H50.T(P50.a.d().P6, e);
            }
        }
    }

    public final void x(m60.J j) throws java.io.IOException {
        while (j.V0() == 4) {
            j.Q0(this.k);
            j = ((m60.M) j).f1();
            this.i.E2(j);
        }
        int iV0 = j.V0();
        if (iV0 == 1) {
            k0((m60.F) j);
        } else if (iV0 == 2) {
            B((m60.N) j);
        } else {
            if (iV0 != 3) {
                return;
            }
            j.Q0(this.k);
        }
    }

    public final void z(java.util.Set<e60.M> set) throws H50.T {
        try {
            for (e60.InterfaceC0783b0 interfaceC0783b0 : this.e.m0().n()) {
                try {
                    x(this.i.B2(interfaceC0783b0.a()));
                } catch (java.io.IOException e) {
                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().Q6, interfaceC0783b0.getName()), e);
                }
            }
            for (e60.M m : set) {
                try {
                    x(this.i.B2(m));
                } catch (java.io.IOException e2) {
                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().dc, m.Q()), e2);
                }
            }
        } catch (java.io.IOException e3) {
            throw new H50.T(e3.getMessage(), e3);
        }
    }
}
