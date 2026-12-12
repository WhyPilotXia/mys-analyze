package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w {
    public final R50.g a;
    public final java.util.Collection<org.eclipse.jgit.transport.M0> b;
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> c;
    public java.lang.Throwable d;
    public boolean e;

    public w(R50.g gVar, java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        this.a = gVar;
        this.b = collection;
    }

    public final java.lang.String a(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("push to ");
        sb.append(this.a.h());
        sb.append(' ');
        sb.append(str);
        sb.append(":\n");
        for (org.eclipse.jgit.transport.M0 m0 : this.b) {
            sb.append(java.lang.String.format("  %-12s %-12s %s %s", R50.k.i(m0.k()), R50.k.i(m0.i()), m0.o(), m0.p()));
            if (m0.h() != null) {
                sb.append(' ');
                sb.append(m0.h());
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public void b(e60.n0 n0Var) {
        R60.c cVar = R50.g.s;
        if (cVar.f()) {
            cVar.h(a("completed"));
        }
        if (this.e) {
            return;
        }
        this.e = true;
        this.a.b(n0Var, this);
    }

    public java.util.Collection<org.eclipse.jgit.transport.M0> c() {
        return this.b;
    }

    @A50.b
    public java.lang.Throwable d() {
        return this.d;
    }

    @A50.b
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> e() {
        return this.c;
    }

    public void f(@A50.b e60.n0 n0Var, java.lang.Throwable th) {
        R60.c cVar = R50.g.s;
        if (cVar.c()) {
            cVar.b(a(Mt.f.c), th);
        }
        if (this.e) {
            return;
        }
        this.e = true;
        this.d = th;
        this.a.b(n0Var, this);
    }

    public void g(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
        this.c = map;
    }
}
