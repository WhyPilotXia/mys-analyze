package s60;

/* renamed from: s60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1567a<C> implements s60.InterfaceC1571e<C> {
    public volatile boolean b;
    public final java.util.Map<java.lang.String, e60.n0> c;
    public final java.util.Collection<java.io.File> d;

    public C1567a() {
        this.c = new java.util.concurrent.ConcurrentHashMap();
        this.d = new java.util.concurrent.CopyOnWriteArrayList();
    }

    public static boolean h(java.lang.String str) {
        return str.length() == 0 || str.indexOf(92) >= 0 || new java.io.File(str).isAbsolute() || str.startsWith(org.eclipse.jgit.transport.m2.a) || str.contains("/../") || str.contains("/./") || str.contains("//");
    }

    public static java.lang.String i(java.lang.String str) {
        if (str.endsWith(".git")) {
            return str;
        }
        return str + ".git";
    }

    @Override // s60.InterfaceC1571e
    public e60.n0 c(C c, java.lang.String str) throws H50.H, s60.C1573g {
        if (h(str)) {
            throw new H50.H(str);
        }
        e60.n0 n0Var = this.c.get(i(str));
        if (n0Var != null) {
            n0Var.R0();
            return n0Var;
        }
        java.util.Iterator<java.io.File> it = this.d.iterator();
        while (it.hasNext()) {
            java.io.File file = new java.io.File(it.next(), str);
            v60.AbstractC1745f abstractC1745f = v60.AbstractC1745f.f;
            java.io.File fileI = e60.r0.a.i(file, abstractC1745f);
            if (fileI != null) {
                try {
                    e60.n0 n0VarO = e60.r0.o(e60.r0.a.c(fileI, abstractC1745f), true);
                    try {
                        if (g(c, str, n0VarO)) {
                            return n0VarO;
                        }
                        throw new s60.C1573g();
                    } catch (java.io.IOException e) {
                        e = e;
                        n0VarO.close();
                        throw new H50.H(str, e);
                    } catch (java.lang.RuntimeException e2) {
                        e = e2;
                        n0VarO.close();
                        throw new H50.H(str, e);
                    } catch (s60.C1573g e3) {
                        n0VarO.close();
                        throw e3;
                    }
                } catch (java.io.IOException e4) {
                    throw new H50.H(str, e4);
                }
            }
        }
        if (this.d.size() == 1) {
            throw new H50.H(str, new H50.H(new java.io.File(this.d.iterator().next(), str)));
        }
        throw new H50.H(str);
    }

    public void d(java.io.File file) {
        this.d.add(file);
    }

    public void e(java.lang.String str, e60.n0 n0Var) {
        this.c.put(i(str), n0Var);
    }

    public boolean f() {
        return this.b;
    }

    public boolean g(C c, java.lang.String str, e60.n0 n0Var) throws java.io.IOException {
        if (f()) {
            return true;
        }
        if (n0Var.B() != null) {
            return new java.io.File(n0Var.B(), "git-daemon-export-ok").exists();
        }
        return false;
    }

    public void j(boolean z) {
        this.b = z;
    }

    public C1567a(java.io.File file, boolean z) {
        this();
        d(file);
        j(z);
    }
}
