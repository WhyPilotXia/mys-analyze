package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.u, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1273u implements java.io.Closeable {
    public final X20.c b;
    public final org.apache.commons.compress.archivers.zip.AbstractC1274v c;
    public org.apache.commons.compress.archivers.zip.C1273u.b e;
    public final java.util.Queue<org.apache.commons.compress.archivers.zip.C1273u.a> a = new java.util.concurrent.ConcurrentLinkedQueue();
    public final java.util.concurrent.atomic.AtomicBoolean d = new java.util.concurrent.atomic.AtomicBoolean();

    /* renamed from: org.apache.commons.compress.archivers.zip.u$a */
    public static class a {
        public final org.apache.commons.compress.archivers.zip.S a;
        public final long b;
        public final long c;
        public final long d;

        public a(org.apache.commons.compress.archivers.zip.S s, long j, long j2, long j3) {
            this.a = s;
            this.b = j;
            this.c = j2;
            this.d = j3;
        }

        public org.apache.commons.compress.archivers.zip.P a() {
            org.apache.commons.compress.archivers.zip.P pD = this.a.d();
            pD.setCompressedSize(this.c);
            pD.setSize(this.d);
            pD.setCrc(this.b);
            pD.setMethod(this.a.b());
            return pD;
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.zip.u$b */
    public static class b implements java.io.Closeable {
        public final java.util.Iterator<org.apache.commons.compress.archivers.zip.C1273u.a> a;
        public final java.io.InputStream b;

        public b(org.apache.commons.compress.archivers.zip.C1273u c1273u) throws java.io.IOException {
            c1273u.b.L0();
            this.a = c1273u.a.iterator();
            this.b = c1273u.b.getInputStream();
        }

        public void a(org.apache.commons.compress.archivers.zip.V v) throws java.io.IOException {
            org.apache.commons.compress.archivers.zip.C1273u.a next = this.a.next();
            Y20.d dVar = new Y20.d(this.b, next.c);
            try {
                v.r(next.a(), dVar);
                dVar.close();
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    try {
                        dVar.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            java.io.InputStream inputStream = this.b;
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    public C1273u(X20.c cVar, org.apache.commons.compress.archivers.zip.AbstractC1274v abstractC1274v) {
        this.b = cVar;
        this.c = abstractC1274v;
    }

    public static org.apache.commons.compress.archivers.zip.C1273u d(java.io.File file) throws java.io.FileNotFoundException {
        return e(file, -1);
    }

    public static org.apache.commons.compress.archivers.zip.C1273u e(java.io.File file, int i) throws java.io.FileNotFoundException {
        X20.a aVar = new X20.a(file);
        return new org.apache.commons.compress.archivers.zip.C1273u(aVar, org.apache.commons.compress.archivers.zip.AbstractC1274v.a(i, aVar));
    }

    public void c(org.apache.commons.compress.archivers.zip.S s) throws java.io.IOException {
        java.io.InputStream inputStreamC = s.c();
        try {
            this.c.j(inputStreamC, s.b());
            if (inputStreamC != null) {
                inputStreamC.close();
            }
            this.a.add(new org.apache.commons.compress.archivers.zip.C1273u.a(s, this.c.x(), this.c.w(), this.c.s()));
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                if (inputStreamC != null) {
                    try {
                        inputStreamC.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.d.compareAndSet(false, true)) {
            try {
                org.apache.commons.compress.archivers.zip.C1273u.b bVar = this.e;
                if (bVar != null) {
                    bVar.close();
                }
                this.b.close();
                this.c.close();
            } catch (java.lang.Throwable th) {
                this.c.close();
                throw th;
            }
        }
    }

    public void f(org.apache.commons.compress.archivers.zip.V v) throws java.io.IOException {
        this.b.L0();
        java.io.InputStream inputStream = this.b.getInputStream();
        try {
            for (org.apache.commons.compress.archivers.zip.C1273u.a aVar : this.a) {
                Y20.d dVar = new Y20.d(inputStream, aVar.c);
                try {
                    v.r(aVar.a(), dVar);
                    dVar.close();
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        try {
                            dVar.close();
                        } catch (java.lang.Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (java.lang.Throwable th4) {
            try {
                throw th4;
            } catch (java.lang.Throwable th5) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (java.lang.Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        }
    }

    public org.apache.commons.compress.archivers.zip.C1273u.b g() throws java.io.IOException {
        if (this.e == null) {
            this.e = new org.apache.commons.compress.archivers.zip.C1273u.b(this);
        }
        return this.e;
    }
}
