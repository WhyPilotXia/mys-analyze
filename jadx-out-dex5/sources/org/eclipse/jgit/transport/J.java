package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface J {

    public interface a {
        java.lang.String a();

        long b();

        boolean isDirectory();
    }

    void a(java.lang.String str) throws java.io.IOException;

    void b(java.lang.String str) throws java.io.IOException;

    void c(java.lang.String str) throws java.io.IOException;

    java.io.OutputStream d(java.lang.String str) throws java.io.IOException;

    default void delete(java.lang.String str) throws java.io.IOException {
        try {
            b(str);
        } catch (java.io.FileNotFoundException unused) {
        } catch (org.eclipse.jgit.transport.J.b e) {
            if (e.a() != 2) {
                throw e;
            }
        }
    }

    void disconnect();

    java.lang.String e() throws java.io.IOException;

    void f(java.lang.String str) throws java.io.IOException;

    void g(int i, java.util.concurrent.TimeUnit timeUnit) throws java.io.IOException;

    java.io.InputStream get(java.lang.String str) throws java.io.IOException;

    void h(java.lang.String str, java.lang.String str2) throws java.io.IOException;

    java.util.Collection<org.eclipse.jgit.transport.J.a> i(java.lang.String str) throws java.io.IOException;

    boolean isConnected();

    public static class b extends java.io.IOException {
        public static final long b = 7176525179280330876L;
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public static final int f = 3;
        public static final int g = 4;
        public static final int h = 5;
        public static final int i = 8;
        public final int a;

        public b(java.lang.String str, int i2) {
            super(str);
            this.a = i2;
        }

        public int a() {
            return this.a;
        }

        public b(java.lang.String str, int i2, java.lang.Throwable th) {
            super(str, th);
            this.a = i2;
        }
    }
}
