package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1352n {
    public final e60.n0 a;
    public final e60.V b;
    public final java.util.Map<java.lang.String, e60.M> c;
    public final java.util.Set<m60.F> d;
    public final java.util.Set<e60.M> e;
    public final java.util.List<W50.d> f;
    public p60.C1432a g;
    public org.eclipse.jgit.transport.Y h;

    public C1352n(e60.n0 n0Var) {
        this.f = new java.util.ArrayList();
        this.a = n0Var;
        this.b = null;
        this.c = new java.util.TreeMap();
        this.d = new java.util.HashSet();
        this.e = new java.util.HashSet();
    }

    public void a(java.util.Collection<? extends W50.d> collection) {
        this.f.addAll(collection);
    }

    public void b(m60.F f) {
        if (f != null) {
            this.d.add(f);
        }
    }

    public void c(e60.InterfaceC0783b0 interfaceC0783b0) {
        d(interfaceC0783b0.getName(), interfaceC0783b0.a());
        if (interfaceC0783b0.d() != null) {
            this.e.add(interfaceC0783b0.d());
        } else {
            if (interfaceC0783b0.a() == null || !interfaceC0783b0.getName().startsWith(e60.C0805v.B)) {
                return;
            }
            this.e.add(interfaceC0783b0.a());
        }
    }

    public void d(java.lang.String str, e60.AbstractC0782b abstractC0782b) {
        if (!e60.n0.c1(str) && !"HEAD".equals(str)) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().l6, str));
        }
        if (!this.c.containsKey(str)) {
            this.c.put(str, abstractC0782b.a0());
        } else {
            throw new java.lang.IllegalStateException(java.lang.String.valueOf(P50.a.d().z3) + str);
        }
    }

    public final W50.v e() {
        p60.C1432a c1432a = this.g;
        if (c1432a == null) {
            e60.n0 n0Var = this.a;
            c1432a = n0Var != null ? new p60.C1432a(n0Var) : new p60.C1432a();
        }
        e60.V vM1 = this.b;
        if (vM1 == null) {
            vM1 = this.a.m1();
        }
        return new W50.v(c1432a, vM1);
    }

    public org.eclipse.jgit.transport.C1352n f(org.eclipse.jgit.transport.Y y) {
        this.h = y;
        return this;
    }

    public void g(p60.C1432a c1432a) {
        this.g = c1432a;
    }

    public void h(e60.Y y, java.io.OutputStream outputStream) throws java.io.IOException {
        try {
            W50.v vVarE = e();
            try {
                vVarE.H2(this.h);
                vVarE.G2(true);
                vVarE.D2(true);
                vVarE.K2(false);
                if (this.f.isEmpty()) {
                    java.util.HashSet hashSet = new java.util.HashSet();
                    java.util.HashSet hashSet2 = new java.util.HashSet();
                    hashSet.addAll(this.c.values());
                    java.util.Iterator<m60.F> it = this.d.iterator();
                    while (it.hasNext()) {
                        hashSet2.add(it.next().U0());
                    }
                    if (hashSet2.isEmpty()) {
                        vVarE.M2(this.e);
                    }
                    vVarE.N2(true ^ hashSet2.isEmpty());
                    vVarE.O1(y, hashSet, hashSet2);
                } else {
                    vVarE.f2(this.f);
                }
                java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(outputStream, java.nio.charset.StandardCharsets.UTF_8);
                outputStreamWriter.write(org.eclipse.jgit.transport.InterfaceC1371t1.C4);
                outputStreamWriter.write(10);
                char[] cArr = new char[40];
                for (m60.F f : this.d) {
                    outputStreamWriter.write(45);
                    f.u(cArr, outputStreamWriter);
                    if (f.w1() != null) {
                        outputStreamWriter.write(32);
                        outputStreamWriter.write(f.y1());
                    }
                    outputStreamWriter.write(10);
                }
                for (java.util.Map.Entry<java.lang.String, e60.M> entry : this.c.entrySet()) {
                    entry.getValue().u(cArr, outputStreamWriter);
                    outputStreamWriter.write(32);
                    outputStreamWriter.write(entry.getKey());
                    outputStreamWriter.write(10);
                }
                outputStreamWriter.write(10);
                outputStreamWriter.flush();
                vVarE.c3(y, y, outputStream);
                vVarE.close();
            } finally {
            }
        } finally {
        }
    }

    public C1352n(e60.V v) {
        this.f = new java.util.ArrayList();
        this.a = null;
        this.b = v;
        this.c = new java.util.TreeMap();
        this.d = new java.util.HashSet();
        this.e = new java.util.HashSet();
    }
}
