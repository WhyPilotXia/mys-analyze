package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class U {
    public final java.util.List<java.lang.String> a;
    public final boolean b;
    public final boolean c;

    @A50.b
    public final java.lang.String d;

    @A50.a
    public final java.util.List<java.lang.String> e;

    public U(java.util.List<java.lang.String> list, boolean z, boolean z2, @A50.b java.lang.String str, @A50.a java.util.List<java.lang.String> list2) {
        this.a = list;
        this.b = z;
        this.c = z2;
        this.d = str;
        java.util.Objects.requireNonNull(list2);
        this.e = list2;
    }

    public static org.eclipse.jgit.transport.U.a a() {
        return new org.eclipse.jgit.transport.U.a(null);
    }

    @A50.b
    public java.lang.String b() {
        return this.d;
    }

    public boolean c() {
        return this.c;
    }

    public java.util.List<java.lang.String> d() {
        return this.a;
    }

    @A50.a
    public java.util.List<java.lang.String> e() {
        return this.e;
    }

    public boolean f() {
        return this.b;
    }

    public static final class a {
        public java.util.List<java.lang.String> a;
        public boolean b;
        public boolean c;
        public final java.util.List<java.lang.String> d;
        public java.lang.String e;

        public a() {
            this.a = java.util.Collections.emptyList();
            this.d = new java.util.ArrayList();
        }

        public org.eclipse.jgit.transport.U.a a(@A50.a java.lang.String str) {
            this.d.add(str);
            return this;
        }

        public org.eclipse.jgit.transport.U b() {
            return new org.eclipse.jgit.transport.U(java.util.Collections.unmodifiableList(this.a), this.b, this.c, this.e, java.util.Collections.unmodifiableList(this.d), null);
        }

        public org.eclipse.jgit.transport.U.a c(@A50.b java.lang.String str) {
            this.e = str;
            return this;
        }

        public org.eclipse.jgit.transport.U.a d(boolean z) {
            this.c = z;
            return this;
        }

        public org.eclipse.jgit.transport.U.a e(java.util.List<java.lang.String> list) {
            this.a = list;
            return this;
        }

        public org.eclipse.jgit.transport.U.a f(boolean z) {
            this.b = z;
            return this;
        }

        public /* synthetic */ a(org.eclipse.jgit.transport.U.a aVar) {
            this();
        }
    }

    public /* synthetic */ U(java.util.List list, boolean z, boolean z2, java.lang.String str, java.util.List list2, org.eclipse.jgit.transport.U u) {
        this(list, z, z2, str, list2);
    }
}
