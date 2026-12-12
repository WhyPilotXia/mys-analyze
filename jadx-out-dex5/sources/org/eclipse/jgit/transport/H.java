package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class H extends org.eclipse.jgit.transport.E {
    public final java.util.List<e60.M> i;
    public final java.util.List<java.lang.String> j;
    public final boolean k;

    @A50.a
    public final java.util.List<java.lang.String> l;
    public final boolean m;

    @A50.a
    public final java.util.List<java.lang.String> n;

    public H(@A50.a java.util.List<e60.M> list, @A50.a java.util.List<java.lang.String> list2, @A50.a java.util.Set<e60.M> set, @A50.a java.util.Set<e60.M> set2, int i, @A50.a java.util.List<java.lang.String> list3, int i2, @A50.a org.eclipse.jgit.transport.I i3, boolean z, @A50.a java.util.Set<java.lang.String> set3, @A50.b java.lang.String str, @A50.a java.util.List<java.lang.String> list4, boolean z2, @A50.a java.util.List<java.lang.String> list5) {
        super(set, i2, set2, i3, set3, i, list3, str);
        java.util.Objects.requireNonNull(list);
        this.i = list;
        java.util.Objects.requireNonNull(list2);
        this.j = list2;
        this.k = z;
        java.util.Objects.requireNonNull(list4);
        this.l = list4;
        this.m = z2;
        this.n = list5;
    }

    public static org.eclipse.jgit.transport.H.a i() {
        return new org.eclipse.jgit.transport.H.a(null);
    }

    @A50.a
    public java.util.List<java.lang.String> j() {
        return this.n;
    }

    @A50.a
    public java.util.List<e60.M> k() {
        return this.i;
    }

    @A50.a
    public java.util.List<java.lang.String> l() {
        return this.l;
    }

    public boolean m() {
        return this.m;
    }

    @A50.a
    public java.util.List<java.lang.String> n() {
        return this.j;
    }

    public boolean o() {
        return this.k;
    }

    public static final class a {
        public final java.util.List<e60.M> a;
        public final java.util.List<java.lang.String> b;
        public final java.util.Set<e60.M> c;
        public final java.util.Set<e60.M> d;
        public final java.util.List<java.lang.String> e;
        public final java.util.Set<java.lang.String> f;
        public int g;
        public int h;
        public org.eclipse.jgit.transport.I i;
        public boolean j;

        @A50.b
        public java.lang.String k;
        public final java.util.List<java.lang.String> l;
        public boolean m;
        public final java.util.List<java.lang.String> n;

        public a() {
            this.a = new java.util.ArrayList();
            this.b = new java.util.ArrayList();
            this.c = new java.util.HashSet();
            this.d = new java.util.HashSet();
            this.e = new java.util.ArrayList();
            this.f = new java.util.HashSet();
            this.i = org.eclipse.jgit.transport.I.d;
            this.l = new java.util.ArrayList();
            this.n = new java.util.ArrayList();
        }

        public org.eclipse.jgit.transport.H.a a(java.lang.String str) {
            this.f.add(str);
            return this;
        }

        public org.eclipse.jgit.transport.H.a b(e60.M m) {
            this.d.add(m);
            return this;
        }

        public org.eclipse.jgit.transport.H.a c(java.lang.String str) {
            this.e.add(str);
            return this;
        }

        public org.eclipse.jgit.transport.H.a d(@A50.a java.lang.String str) {
            this.n.add(str);
            return this;
        }

        public org.eclipse.jgit.transport.H.a e(e60.M m) {
            this.a.add(m);
            return this;
        }

        public org.eclipse.jgit.transport.H.a f(@A50.a java.lang.String str) {
            this.l.add(str);
            return this;
        }

        public org.eclipse.jgit.transport.H.a g(e60.M m) {
            this.c.add(m);
            return this;
        }

        public org.eclipse.jgit.transport.H.a h(java.lang.String str) {
            this.b.add(str);
            return this;
        }

        public org.eclipse.jgit.transport.H i() {
            return new org.eclipse.jgit.transport.H(this.a, this.b, this.c, this.d, this.h, this.e, this.g, this.i, this.j, this.f, this.k, java.util.Collections.unmodifiableList(this.l), this.m, java.util.Collections.unmodifiableList(this.n));
        }

        public int j() {
            return this.h;
        }

        public int k() {
            return this.g;
        }

        public boolean l() {
            return !this.e.isEmpty();
        }

        public org.eclipse.jgit.transport.H.a m(@A50.b java.lang.String str) {
            this.k = str;
            return this;
        }

        public org.eclipse.jgit.transport.H.a n(int i) {
            this.h = i;
            return this;
        }

        public org.eclipse.jgit.transport.H.a o(int i) {
            this.g = i;
            return this;
        }

        public org.eclipse.jgit.transport.H.a p() {
            this.j = true;
            return this;
        }

        public org.eclipse.jgit.transport.H.a q(@A50.a org.eclipse.jgit.transport.I i) {
            java.util.Objects.requireNonNull(i);
            this.i = i;
            return this;
        }

        public org.eclipse.jgit.transport.H.a r(boolean z) {
            this.m = z;
            return this;
        }

        public /* synthetic */ a(org.eclipse.jgit.transport.H.a aVar) {
            this();
        }
    }
}
