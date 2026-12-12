package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q0 {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;

    public static class a {
        public long a;
        public long b;
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;
        public long l;
        public long m;

        public org.eclipse.jgit.transport.Q0.a a(int i) {
            if (i == 1) {
                this.j++;
            } else if (i == 2) {
                this.k++;
            } else if (i == 3) {
                this.l++;
            } else {
                if (i != 4) {
                    throw new java.lang.IllegalArgumentException("delta should be a delta to a whole object. " + i + " cannot be a whole object");
                }
                this.m++;
            }
            return this;
        }

        public org.eclipse.jgit.transport.Q0.a b() {
            this.g++;
            return this;
        }

        public org.eclipse.jgit.transport.Q0.a c() {
            this.h++;
            return this;
        }

        public org.eclipse.jgit.transport.Q0.a d(int i) {
            if (i == 1) {
                this.c++;
            } else if (i == 2) {
                this.d++;
            } else if (i == 3) {
                this.e++;
            } else {
                if (i != 4) {
                    throw new java.lang.IllegalArgumentException(java.lang.String.valueOf(i) + " cannot be a whole object");
                }
                this.f++;
            }
            return this;
        }

        public org.eclipse.jgit.transport.Q0 e() {
            org.eclipse.jgit.transport.Q0 q0 = new org.eclipse.jgit.transport.Q0();
            q0.a = this.a;
            q0.b = this.b;
            q0.c = this.c;
            q0.d = this.d;
            q0.e = this.e;
            q0.f = this.f;
            q0.g = this.g;
            q0.h = this.h;
            q0.j = this.j;
            q0.k = this.k;
            q0.l = this.l;
            q0.m = this.m;
            q0.i = this.i;
            return q0;
        }

        public org.eclipse.jgit.transport.Q0.a f(long j) {
            this.b += j;
            return this;
        }

        public org.eclipse.jgit.transport.Q0.a g() {
            this.i++;
            return this;
        }

        public org.eclipse.jgit.transport.Q0.a h(long j) {
            this.a = j;
            return this;
        }
    }

    public long n() {
        return this.b;
    }

    public long o() {
        return this.a;
    }

    public long p() {
        return this.l;
    }

    public long q() {
        return this.j;
    }

    public long r() {
        return this.m;
    }

    public long s() {
        return this.k;
    }

    public long t() {
        return this.i;
    }

    public long u() {
        return this.g;
    }

    public long v() {
        return this.h;
    }

    public long w() {
        return this.e;
    }

    public long x() {
        return this.c;
    }

    public long y() {
        return this.f;
    }

    public long z() {
        return this.d;
    }
}
