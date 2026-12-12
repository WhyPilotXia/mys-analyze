package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class G extends org.eclipse.jgit.transport.E {

    public static final class a {
        public int a;
        public final java.util.Set<e60.M> b = new java.util.HashSet();
        public final java.util.Set<e60.M> c = new java.util.HashSet();
        public org.eclipse.jgit.transport.I d = org.eclipse.jgit.transport.I.d;
        public final java.util.Set<java.lang.String> e = new java.util.HashSet();
        public java.lang.String f;

        public org.eclipse.jgit.transport.G.a a(java.util.Collection<java.lang.String> collection) {
            this.e.addAll(collection);
            return this;
        }

        public org.eclipse.jgit.transport.G.a b(e60.M m) {
            this.c.add(m);
            return this;
        }

        public org.eclipse.jgit.transport.G.a c(e60.M m) {
            this.b.add(m);
            return this;
        }

        public org.eclipse.jgit.transport.G d() {
            return new org.eclipse.jgit.transport.G(this.b, this.a, this.c, this.d, this.e, this.f);
        }

        public org.eclipse.jgit.transport.G.a e(java.lang.String str) {
            this.f = str;
            return this;
        }

        public org.eclipse.jgit.transport.G.a f(int i) {
            this.a = i;
            return this;
        }

        public org.eclipse.jgit.transport.G.a g(@A50.a org.eclipse.jgit.transport.I i) {
            java.util.Objects.requireNonNull(i);
            this.d = i;
            return this;
        }
    }

    public G(@A50.a java.util.Set<e60.M> set, int i, @A50.a java.util.Set<e60.M> set2, @A50.a org.eclipse.jgit.transport.I i2, @A50.a java.util.Set<java.lang.String> set3, @A50.b java.lang.String str) {
        super(set, i, set2, i2, set3, 0, java.util.Collections.emptyList(), str);
    }
}
