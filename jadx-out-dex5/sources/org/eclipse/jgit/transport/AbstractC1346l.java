package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1346l extends org.eclipse.jgit.transport.AbstractC1337i implements org.eclipse.jgit.transport.J0 {
    public static final java.lang.String F = "report-status";
    public static final java.lang.String G = "delete-refs";
    public static final java.lang.String H = "ofs-delta";
    public static final java.lang.String I = "side-band-64k";
    public static final java.lang.String J = "push-options";
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public long E;
    public final boolean t;
    public final boolean u;
    public java.util.List<java.lang.String> v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* renamed from: org.eclipse.jgit.transport.l$a */
    public static class a extends java.io.OutputStream {
        public final java.io.InputStream a;
        public final java.io.OutputStream b;

        public a(java.io.InputStream inputStream, java.io.OutputStream outputStream) {
            this.a = inputStream;
            this.b = outputStream;
        }

        public final java.io.IOException a(java.io.IOException iOException) throws java.io.IOException {
            try {
                this.a.read();
                return iOException;
            } catch (H50.T e) {
                return e;
            } catch (java.io.IOException unused) {
                return iOException;
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws java.io.IOException {
            try {
                this.b.flush();
            } catch (java.io.IOException e) {
                throw a(e);
            }
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            write(new byte[]{(byte) i});
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            try {
                this.b.write(bArr, i, i2);
            } catch (java.io.IOException e) {
                throw a(e);
            }
        }
    }

    public AbstractC1346l(org.eclipse.jgit.transport.InterfaceC1317b0 interfaceC1317b0) {
        super(interfaceC1317b0);
        this.t = this.g.F0();
        this.u = this.g.w0();
        this.v = this.g.V();
    }

    @Override // org.eclipse.jgit.transport.J0
    public void Q0(e60.Y y, java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map, java.io.OutputStream outputStream) throws H50.T {
        c();
        R(y, map, outputStream);
    }

    public void R(e60.Y y, java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map, java.io.OutputStream outputStream) throws H50.T {
        int i;
        try {
            try {
                try {
                    m0(map.values(), y, outputStream);
                    if (this.v != null && this.B) {
                        l0();
                    }
                    if (this.D) {
                        o0(map, y);
                    }
                    if (this.C) {
                        if (this.y) {
                            a0(map);
                        }
                        if (this.z && (i = this.k.read()) >= 0) {
                            throw new H50.T(this.f, java.text.MessageFormat.format(P50.a.d().s4, java.lang.Character.valueOf((char) i)));
                        }
                    }
                } catch (java.lang.Exception e) {
                    throw new H50.T(this.f, e.getMessage(), e);
                }
            } catch (H50.T e2) {
                throw e2;
            }
        } finally {
            close();
        }
    }

    public final java.lang.String V(e60.Y y, java.io.OutputStream outputStream) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.u) {
            this.w = Q(sb, org.eclipse.jgit.transport.K.s);
        }
        this.y = Q(sb, "report-status");
        this.x = Q(sb, "delete-refs");
        this.A = Q(sb, "ofs-delta");
        if (this.v != null) {
            this.B = Q(sb, "push-options");
        }
        boolean zQ = Q(sb, "side-band-64k");
        this.z = zQ;
        if (zQ) {
            this.k = new org.eclipse.jgit.transport.C1318b1(this.k, y, b(), outputStream);
            this.m = new org.eclipse.jgit.transport.C1323d0(this.k);
        }
        f(sb);
        if (sb.length() > 0) {
            sb.setCharAt(0, (char) 0);
        }
        return sb.toString();
    }

    public java.util.List<java.lang.String> X() {
        return this.v;
    }

    public final void a0(java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map) throws java.io.IOException {
        boolean z;
        int iIndexOf;
        java.lang.String strK0 = k0();
        if (!strK0.startsWith("unpack ")) {
            throw new H50.F(this.f, java.text.MessageFormat.format(P50.a.d().Mc, strK0));
        }
        java.lang.String strSubstring = strK0.substring(7);
        if (strSubstring.startsWith("error Pack exceeds the limit of")) {
            throw new H50.O(this.f, strSubstring.substring(6));
        }
        if (strSubstring.startsWith("error Object too large")) {
            throw new H50.N(this.f, strSubstring.substring(6));
        }
        if (!strSubstring.equals("ok")) {
            throw new H50.T(this.f, java.text.MessageFormat.format(P50.a.d().R3, strSubstring));
        }
        java.util.Iterator<java.lang.String> it = this.m.l().iterator();
        while (it.hasNext()) {
            java.lang.String next = it.next();
            if (next.startsWith("ok ")) {
                iIndexOf = next.length();
                z = true;
            } else {
                z = false;
                iIndexOf = next.startsWith("ng ") ? next.indexOf(32, 3) : -1;
            }
            if (iIndexOf == -1) {
                throw new H50.F(java.text.MessageFormat.format(P50.a.d().Nc, this.f, next));
            }
            java.lang.String strSubstring2 = next.substring(3, iIndexOf);
            java.lang.String strSubstring3 = z ? null : next.substring(iIndexOf + 1);
            org.eclipse.jgit.transport.X0 x0 = map.get(strSubstring2);
            if (x0 == null) {
                throw new H50.F(java.text.MessageFormat.format(P50.a.d().Lc, this.f, strSubstring2));
            }
            if (z) {
                x0.p(org.eclipse.jgit.transport.X0.a.OK);
            } else {
                x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON);
                x0.o(strSubstring3);
            }
        }
        for (org.eclipse.jgit.transport.X0 x02 : map.values()) {
            if (x02.f() == org.eclipse.jgit.transport.X0.a.AWAITING_REPORT) {
                throw new H50.F(java.text.MessageFormat.format(P50.a.d().x4, this.f, x02.d()));
            }
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    @Override // org.eclipse.jgit.transport.J0
    public void j2(e60.Y y, java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map) throws H50.T {
        Q0(y, map, null);
    }

    public final java.lang.String k0() throws java.io.IOException {
        w60.w wVar = this.h;
        if (wVar == null) {
            return this.m.j();
        }
        int iC = wVar.c();
        try {
            int iMax = java.lang.Math.max((int) java.lang.Math.min(this.E, 28800000L), iC) * 10;
            w60.w wVar2 = this.h;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            wVar2.e(iMax);
            return this.m.j();
        } finally {
            this.h.e(iC);
        }
    }

    public final void l0() throws java.io.IOException {
        java.util.Iterator<java.lang.String> it = this.v.iterator();
        while (it.hasNext()) {
            this.n.k(it.next());
        }
        this.n.a();
    }

    public final void m0(java.util.Collection<org.eclipse.jgit.transport.X0> collection, e60.Y y, java.io.OutputStream outputStream) throws java.io.IOException {
        java.lang.String strV = V(y, outputStream);
        if (this.u && !this.w) {
            throw new H50.T(this.f, P50.a.d().w);
        }
        if (this.v != null && !this.B) {
            throw new H50.T(this.f, java.text.MessageFormat.format(P50.a.d().r9, this.v.toString()));
        }
        for (org.eclipse.jgit.transport.X0 x0 : collection) {
            if (this.x || !x0.i()) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                e60.M mA = x0.a();
                if (mA == null) {
                    e60.InterfaceC0783b0 interfaceC0783b0G0 = g0(x0.d());
                    mA = interfaceC0783b0G0 != null ? interfaceC0783b0G0.a() : null;
                    if (mA == null) {
                        mA = e60.M.P0();
                    }
                }
                sb.append(mA.Q());
                sb.append(' ');
                sb.append(x0.c().Q());
                sb.append(' ');
                sb.append(x0.d());
                if (!this.C) {
                    this.C = true;
                    sb.append(strV);
                }
                this.n.k(sb.toString());
                x0.p(org.eclipse.jgit.transport.X0.a.AWAITING_REPORT);
                if (!x0.i()) {
                    this.D = true;
                }
            } else {
                x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_NODELETE);
            }
        }
        if (y.isCancelled()) {
            throw new H50.T(this.f, P50.a.d().k9);
        }
        this.n.a();
        this.o = false;
    }

    public final void o0(java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map, e60.Y y) throws java.io.IOException {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.HashSet hashSet2 = new java.util.HashSet();
        try {
            W50.v vVar = new W50.v(this.g.R(), this.e.m1());
            try {
                java.util.Iterator<e60.InterfaceC0783b0> it = b1().iterator();
                while (it.hasNext()) {
                    e60.M mA = it.next().a();
                    if (this.e.l0().d(mA)) {
                        hashSet.add(mA);
                    }
                }
                hashSet.addAll(this.r);
                for (org.eclipse.jgit.transport.X0 x0 : map.values()) {
                    if (!e60.M.P0().w(x0.c())) {
                        hashSet2.add(x0.c());
                    }
                }
                vVar.G2(true);
                vVar.P2(true);
                vVar.O2(true);
                vVar.N2(this.t);
                vVar.K2(false);
                vVar.D2(this.A);
                vVar.O1(y, hashSet2, hashSet);
                java.io.OutputStream aVar = this.l;
                if (this.z) {
                    aVar = new org.eclipse.jgit.transport.AbstractC1346l.a(this.k, this.l);
                }
                vVar.c3(y, y, aVar);
                this.E = vVar.M0().A();
                vVar.close();
            } catch (java.lang.Throwable th) {
                vVar.close();
                throw th;
            }
        } finally {
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q
    public /* bridge */ /* synthetic */ java.lang.String u0() {
        return super.u0();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1337i
    public H50.T x() {
        try {
            this.g.B1().close();
        } catch (H50.B | H50.T unused) {
        } catch (H50.C0264z e) {
            return e;
        }
        return new H50.T(this.f, P50.a.d().q9);
    }
}
