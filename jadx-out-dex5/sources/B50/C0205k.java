package B50;

/* renamed from: B50.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0205k extends B50.C<java.util.Set<java.lang.String>> {
    public java.util.Set<java.lang.String> c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    public C0205k(e60.n0 n0Var) {
        super(n0Var);
        this.c = java.util.Collections.emptySet();
        this.f = true;
        this.g = false;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.util.Set<java.lang.String> call() throws C50.AbstractC0228i, H50.A {
        java.util.Set<java.lang.String> treeSet = new java.util.TreeSet<>();
        try {
            try {
                B50.j0 j0VarCall = new B50.k0(this.a).call();
                java.util.TreeSet treeSet2 = new java.util.TreeSet(j0VarCall.j());
                java.util.TreeSet treeSet3 = new java.util.TreeSet(j0VarCall.k());
                v60.AbstractC1745f abstractC1745fP = b().P();
                for (java.lang.String str : j0VarCall.e()) {
                    java.io.File file = new java.io.File(this.a.I0(), str);
                    if (abstractC1745fP.z(file) || abstractC1745fP.B(file)) {
                        treeSet2.add(str);
                    } else if (abstractC1745fP.y(file)) {
                        treeSet3.add(str);
                    }
                }
                java.util.Set<java.lang.String> setH = h(g(treeSet2, treeSet3), j0VarCall.e(), true);
                java.util.Set<java.lang.String> setH2 = h(treeSet3, j0VarCall.e(), false);
                for (java.lang.String str2 : setH) {
                    if (this.c.isEmpty() || this.c.contains(str2)) {
                        treeSet = f(str2, treeSet);
                    }
                }
                for (java.lang.String str3 : setH2) {
                    if (this.c.isEmpty() || this.c.contains(str3)) {
                        treeSet = f(str3, treeSet);
                    }
                }
                if (!this.d && !treeSet.isEmpty()) {
                    this.a.o(new I50.k(null, treeSet));
                }
                return treeSet;
            } catch (java.io.IOException e) {
                throw new C50.p(e.getMessage(), e);
            }
        } catch (java.lang.Throwable th) {
            if (!this.d && !treeSet.isEmpty()) {
                this.a.o(new I50.k(null, treeSet));
            }
            throw th;
        }
    }

    public final java.util.Set<java.lang.String> f(java.lang.String str, java.util.Set<java.lang.String> set) throws java.io.IOException {
        java.io.File file = new java.io.File(this.a.I0(), str);
        if (!file.isDirectory()) {
            if (!this.d) {
                v60.C1758t.h(file, 4);
            }
            set.add(str);
        } else if (this.e) {
            if (!new java.io.File(file, ".git").exists()) {
                if (!this.d) {
                    v60.C1758t.h(file, 5);
                }
                set.add(java.lang.String.valueOf(str) + K50.c.r);
            } else if (this.g) {
                if (!this.d) {
                    v60.C1758t.h(file, 5);
                }
                set.add(java.lang.String.valueOf(str) + K50.c.r);
            }
        }
        return set;
    }

    public final java.util.Set<java.lang.String> g(java.util.Set<java.lang.String> set, java.util.Set<java.lang.String> set2) {
        java.util.TreeSet treeSet = new java.util.TreeSet(set);
        for (java.lang.String str : set) {
            java.util.Iterator<java.lang.String> it = set2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (str.startsWith(it.next())) {
                        treeSet.remove(str);
                        break;
                    }
                }
            }
        }
        return treeSet;
    }

    public final java.util.Set<java.lang.String> h(java.util.Set<java.lang.String> set, java.util.Set<java.lang.String> set2, boolean z) {
        if (!this.f) {
            return set;
        }
        java.util.TreeSet treeSet = new java.util.TreeSet(set);
        for (java.lang.String str : set) {
            for (java.lang.String str2 : set2) {
                if ((z && str.equals(str2)) || (!z && str.startsWith(str2))) {
                    treeSet.remove(str);
                    break;
                }
            }
        }
        return treeSet;
    }

    public B50.C0205k i(boolean z) {
        this.e = z;
        return this;
    }

    public B50.C0205k j(boolean z) {
        this.d = z;
        return this;
    }

    public B50.C0205k k(boolean z) {
        this.g = z;
        return this;
    }

    public B50.C0205k l(boolean z) {
        this.f = z;
        return this;
    }

    public B50.C0205k m(java.util.Set<java.lang.String> set) {
        this.c = set;
        return this;
    }
}
