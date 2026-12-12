package org.chromium.net;

/* renamed from: org.chromium.net.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1285d {

    /* renamed from: org.chromium.net.d$a */
    public static abstract class a {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;

        public abstract org.chromium.net.AbstractC1285d.a a(java.lang.String header, java.lang.String value);

        public org.chromium.net.AbstractC1285d.a b(java.lang.Object annotation) {
            return this;
        }

        public org.chromium.net.AbstractC1285d.a c(long networkHandle) {
            return this;
        }

        @android.annotation.SuppressLint({"WrongConstant"})
        public abstract org.chromium.net.AbstractC1285d d();

        public abstract org.chromium.net.AbstractC1285d.a e(boolean delayRequestHeadersUntilFirstFlush);

        public abstract org.chromium.net.AbstractC1285d.a f(java.lang.String method);

        public abstract org.chromium.net.AbstractC1285d.a g(int priority);

        public org.chromium.net.AbstractC1285d.a h(int tag) {
            return this;
        }

        public org.chromium.net.AbstractC1285d.a i(int uid) {
            return this;
        }
    }

    /* renamed from: org.chromium.net.d$b */
    public static abstract class b {
        public void a(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info) {
        }

        public abstract void b(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, org.chromium.net.AbstractC1306t error);

        public abstract void c(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, java.nio.ByteBuffer buffer, boolean endOfStream);

        public abstract void d(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info);

        public void e(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, org.chromium.net.E0.a trailers) {
        }

        public abstract void f(org.chromium.net.AbstractC1285d stream);

        public abstract void g(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info);

        public abstract void h(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, java.nio.ByteBuffer buffer, boolean endOfStream);
    }

    public abstract void a();

    public abstract void b();

    public abstract boolean c();

    public abstract void d(java.nio.ByteBuffer buffer);

    public abstract void e();

    public abstract void f(java.nio.ByteBuffer buffer, boolean endOfStream);
}
