package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface r {

    public static class a {
        public e60.n0 a;
        public org.eclipse.jgit.transport.AbstractC1314a0 b;
        public boolean c;
        public java.util.List<org.eclipse.jgit.transport.M0> d;
        public m60.O e;

        public java.util.List<org.eclipse.jgit.transport.M0> a() {
            return this.d;
        }

        public org.eclipse.jgit.transport.AbstractC1314a0 b() {
            return this.b;
        }

        public e60.n0 c() {
            return this.a;
        }

        public m60.O d() {
            return this.e;
        }

        public boolean e() {
            return this.c;
        }

        public void f(boolean z) {
            this.c = z;
        }

        public void g(java.util.List<org.eclipse.jgit.transport.M0> list) {
            this.d = list;
        }

        public void h(org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0) {
            this.b = abstractC1314a0;
        }

        public void i(e60.n0 n0Var) {
            this.a = n0Var;
        }

        public void j(m60.O o) {
            this.e = o;
        }
    }

    void a(org.eclipse.jgit.transport.r.a aVar, java.util.Set<e60.M> set, e60.Y y) throws java.io.IOException;
}
