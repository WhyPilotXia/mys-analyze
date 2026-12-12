package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class A {
    public final java.lang.String a;
    public final e60.r.b<org.eclipse.jgit.transport.A.a> b;
    public boolean c;
    public boolean d;

    public static class a {
        public final boolean a;

        public a(org.eclipse.jgit.transport.A a, e60.r rVar, java.lang.String str) {
            this.a = rVar.p("daemon", str, a.f());
        }
    }

    public A(java.lang.String str, final java.lang.String str2) {
        if (!str.startsWith("git-")) {
            str = "git-" + str;
        }
        this.a = str;
        this.b = new e60.r.b() { // from class: org.eclipse.jgit.transport.z
            @Override // e60.r.b
            public final java.lang.Object a(e60.r rVar) {
                return this.a.i(str2, rVar);
            }
        };
        this.d = true;
    }

    public abstract void b(org.eclipse.jgit.transport.C1384y c1384y, e60.n0 n0Var, @A50.b java.util.Collection<java.lang.String> collection) throws s60.C1572f, java.io.IOException, s60.C1573g;

    public void c(org.eclipse.jgit.transport.C1384y c1384y, java.lang.String str, @A50.b java.util.Collection<java.lang.String> collection) throws s60.C1572f, java.io.IOException, s60.C1573g {
        java.lang.Throwable th = null;
        try {
            e60.n0 n0VarN = c1384y.b().n(c1384y, str.substring(this.a.length() + 1));
            try {
                if (g(n0VarN)) {
                    b(c1384y, n0VarN, collection);
                }
                if (n0VarN != null) {
                    n0VarN.close();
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
                } catch (org.eclipse.jgit.transport.C1315a1 e) {
                    new org.eclipse.jgit.transport.C1326e0(c1384y.d()).k("ERR " + e.getMessage() + b60.C0535b.h);
                    return;
                }
            }
            throw null;
        }
    }

    public java.lang.String d() {
        return this.a;
    }

    public boolean e(java.lang.String str) {
        return this.a.length() + 1 < str.length() && str.charAt(this.a.length()) == ' ' && str.startsWith(this.a);
    }

    public boolean f() {
        return this.c;
    }

    public final boolean g(e60.n0 n0Var) {
        return h() ? ((org.eclipse.jgit.transport.A.a) n0Var.z().l(this.b)).a : f();
    }

    public boolean h() {
        return this.d;
    }

    public final /* synthetic */ org.eclipse.jgit.transport.A.a i(java.lang.String str, e60.r rVar) {
        return new org.eclipse.jgit.transport.A.a(this, rVar, str);
    }

    public void j(boolean z) {
        this.c = z;
    }

    public void k(boolean z) {
        this.d = z;
    }
}
