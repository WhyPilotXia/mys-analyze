package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class E0 {
    public static final java.lang.String n = "-----BEGIN PGP SIGNATURE-----";
    public static final java.lang.String o = "-----END PGP SIGNATURE-----";
    public static final java.lang.String p = "certificate version";
    public static final java.lang.String q = "pusher";
    public static final java.lang.String r = "pushee";
    public static final java.lang.String s = "nonce";
    public static final java.lang.String t = "push-cert-end";
    public static final java.lang.String u = "0.1";
    public boolean a;
    public java.lang.String b;
    public org.eclipse.jgit.transport.D0 c;
    public java.lang.String d;
    public java.lang.String e;
    public java.lang.String f;
    public org.eclipse.jgit.transport.C0.a g;
    public java.lang.String h;
    public final e60.n0 i;
    public final int j;
    public final boolean k;
    public final org.eclipse.jgit.transport.X l;
    public final java.util.List<org.eclipse.jgit.transport.M0> m;

    public interface c {
        java.lang.String read() throws java.io.IOException;
    }

    public E0(e60.n0 n0Var, org.eclipse.jgit.transport.C1330f1 c1330f1) {
        this.m = new java.util.ArrayList();
        if (c1330f1 != null) {
            this.j = c1330f1.b();
            this.l = c1330f1.c();
        } else {
            this.j = 0;
            this.l = null;
        }
        this.i = n0Var;
        this.k = this.l != null;
    }

    public static org.eclipse.jgit.transport.C0 e(java.io.Reader reader) throws java.io.IOException {
        return new org.eclipse.jgit.transport.E0().h(reader);
    }

    public static org.eclipse.jgit.transport.C0 f(java.lang.String str) throws java.io.IOException {
        return e(new java.io.StringReader(str));
    }

    public static java.lang.String i(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        if (str.isEmpty()) {
            throw new java.io.EOFException();
        }
        if (str.length() > str2.length() && str.startsWith(str2) && str.charAt(str2.length()) == ' ') {
            return str.substring(str2.length() + 1);
        }
        throw new H50.F(java.text.MessageFormat.format(P50.a.d().l9, str2));
    }

    public static java.lang.String j(org.eclipse.jgit.transport.E0.c cVar, java.lang.String str) throws java.io.IOException {
        return i(cVar.read(), str);
    }

    public void a(java.lang.String str) throws H50.F {
        this.m.add(org.eclipse.jgit.transport.P0.j0(str));
    }

    public void b(org.eclipse.jgit.transport.M0 m0) {
        this.m.add(m0);
    }

    public org.eclipse.jgit.transport.C0 c() throws java.io.IOException {
        if (!this.a || !this.k) {
            return null;
        }
        try {
            return new org.eclipse.jgit.transport.C0(this.b, this.c, this.d, this.f, this.g, java.util.Collections.unmodifiableList(this.m), this.h);
        } catch (java.lang.IllegalArgumentException e) {
            throw new java.io.IOException(e.getMessage(), e);
        }
    }

    public boolean d() {
        return this.k;
    }

    public java.lang.String g() {
        java.lang.String strO = o();
        if (strO == null) {
            return null;
        }
        return "push-cert=" + strO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        n(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public org.eclipse.jgit.transport.C0 h(java.io.Reader reader) throws java.io.IOException {
        org.eclipse.jgit.transport.E0.b bVar = new org.eclipse.jgit.transport.E0.b(reader, null);
        l(bVar, true);
        while (true) {
            try {
                java.lang.String str = bVar.read();
                if (str.isEmpty()) {
                    break;
                }
                if (str.equals(n)) {
                    break;
                }
                a(str);
            } catch (java.io.EOFException unused) {
            }
        }
        return c();
    }

    public void k(org.eclipse.jgit.transport.C1323d0 c1323d0, boolean z) throws java.io.IOException {
        l(new org.eclipse.jgit.transport.E0.a(c1323d0, null), z);
    }

    public final void l(org.eclipse.jgit.transport.E0.c cVar, boolean z) throws java.io.IOException {
        try {
            java.lang.String strJ = j(cVar, p);
            this.b = strJ;
            try {
                this.a = true;
                if (!strJ.equals(u)) {
                    throw new H50.F(java.text.MessageFormat.format(P50.a.d().m9, p, this.b));
                }
                java.lang.String strJ2 = j(cVar, q);
                org.eclipse.jgit.transport.D0 d0H = org.eclipse.jgit.transport.D0.h(strJ2);
                this.c = d0H;
                if (d0H == null) {
                    throw new H50.F(java.text.MessageFormat.format(P50.a.d().m9, q, strJ2));
                }
                java.lang.String str = cVar.read();
                if (str.startsWith(r)) {
                    this.d = i(str, r);
                    this.f = j(cVar, s);
                } else {
                    this.f = i(str, s);
                }
                org.eclipse.jgit.transport.X x = this.l;
                this.g = x != null ? x.a(this.f, o(), this.i, z, this.j) : org.eclipse.jgit.transport.C0.a.UNSOLICITED;
                if (!cVar.read().isEmpty()) {
                    throw new H50.F(P50.a.d().n9);
                }
            } catch (java.io.EOFException e) {
                throw new H50.F(P50.a.d().n9, e);
            }
        } catch (java.io.EOFException unused) {
        }
    }

    public void m(org.eclipse.jgit.transport.C1323d0 c1323d0) throws java.io.IOException {
        org.eclipse.jgit.transport.E0.a aVar = new org.eclipse.jgit.transport.E0.a(c1323d0, null);
        n(aVar);
        if (!aVar.read().equals(t)) {
            throw new H50.F(P50.a.d().o9);
        }
    }

    public final void n(org.eclipse.jgit.transport.E0.c cVar) throws java.io.IOException {
        this.a = true;
        try {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(n);
            sb.append('\n');
            while (true) {
                java.lang.String str = cVar.read();
                if (str.equals(o)) {
                    sb.append(o);
                    sb.append('\n');
                    this.h = sb.toString();
                    return;
                }
                sb.append(str);
                sb.append('\n');
            }
        } catch (java.io.EOFException e) {
            throw new H50.F(P50.a.d().o9, e);
        }
    }

    public final java.lang.String o() {
        org.eclipse.jgit.transport.X x;
        if (this.e == null && (x = this.l) != null) {
            this.e = x.b(this.i, java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(java.lang.System.currentTimeMillis()));
        }
        return this.e;
    }

    public static class a implements org.eclipse.jgit.transport.E0.c {
        public final org.eclipse.jgit.transport.C1323d0 a;

        public a(org.eclipse.jgit.transport.C1323d0 c1323d0) {
            this.a = c1323d0;
        }

        @Override // org.eclipse.jgit.transport.E0.c
        public java.lang.String read() throws java.io.IOException {
            return this.a.j();
        }

        public /* synthetic */ a(org.eclipse.jgit.transport.C1323d0 c1323d0, org.eclipse.jgit.transport.E0.a aVar) {
            this(c1323d0);
        }
    }

    public static class b implements org.eclipse.jgit.transport.E0.c {
        public final java.io.Reader a;

        public b(java.io.Reader reader) {
            this.a = reader;
        }

        @Override // org.eclipse.jgit.transport.E0.c
        public java.lang.String read() throws java.io.IOException {
            java.lang.String strF = v60.A.f(this.a, 146);
            if (strF.isEmpty()) {
                throw new java.io.EOFException();
            }
            return strF.charAt(strF.length() + (-1)) == '\n' ? strF.substring(0, strF.length() - 1) : strF;
        }

        public /* synthetic */ b(java.io.Reader reader, org.eclipse.jgit.transport.E0.b bVar) {
            this(reader);
        }
    }

    public E0() {
        this.m = new java.util.ArrayList();
        this.i = null;
        this.j = 0;
        this.l = null;
        this.k = true;
    }
}
