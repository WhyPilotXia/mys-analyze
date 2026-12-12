package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j0 {
    public final e60.C0779G a;
    public final boolean b;
    public final boolean c;

    public j0(e60.C0779G c0779g) {
        this.a = c0779g;
        boolean z = (c0779g.f().isEmpty() && c0779g.h().isEmpty() && c0779g.p().isEmpty() && c0779g.m().isEmpty() && c0779g.n().isEmpty() && c0779g.i().isEmpty()) ? false : true;
        this.c = z;
        this.b = !z && c0779g.q().isEmpty();
    }

    public java.util.Set<java.lang.String> a() {
        return java.util.Collections.unmodifiableSet(this.a.f());
    }

    public java.util.Set<java.lang.String> b() {
        return java.util.Collections.unmodifiableSet(this.a.h());
    }

    public java.util.Set<java.lang.String> c() {
        return java.util.Collections.unmodifiableSet(this.a.i());
    }

    public java.util.Map<java.lang.String, e60.C0779G.b> d() {
        return java.util.Collections.unmodifiableMap(this.a.j());
    }

    public java.util.Set<java.lang.String> e() {
        return java.util.Collections.unmodifiableSet(this.a.k());
    }

    public java.util.Set<java.lang.String> f() {
        return java.util.Collections.unmodifiableSet(this.a.m());
    }

    public java.util.Set<java.lang.String> g() {
        return java.util.Collections.unmodifiableSet(this.a.n());
    }

    public java.util.Set<java.lang.String> h() {
        return java.util.Collections.unmodifiableSet(this.a.p());
    }

    public java.util.Set<java.lang.String> i() {
        java.util.HashSet hashSet = new java.util.HashSet();
        hashSet.addAll(this.a.f());
        hashSet.addAll(this.a.h());
        hashSet.addAll(this.a.p());
        hashSet.addAll(this.a.m());
        hashSet.addAll(this.a.n());
        hashSet.addAll(this.a.i());
        return hashSet;
    }

    public java.util.Set<java.lang.String> j() {
        return java.util.Collections.unmodifiableSet(this.a.q());
    }

    public java.util.Set<java.lang.String> k() {
        return java.util.Collections.unmodifiableSet(this.a.r());
    }

    public boolean l() {
        return this.c;
    }

    public boolean m() {
        return this.b;
    }
}
