package org.chromium.net;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class D0 {

    public static abstract class a {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;

        public abstract org.chromium.net.D0.a a(java.lang.String header, java.lang.String value);

        public org.chromium.net.D0.a b(java.lang.Object annotation) {
            return this;
        }

        public abstract org.chromium.net.D0.a c();

        public org.chromium.net.D0.a d(long networkHandle) {
            return this;
        }

        public abstract org.chromium.net.D0 e();

        public abstract org.chromium.net.D0.a f();

        public abstract org.chromium.net.D0.a g(java.lang.String method);

        public abstract org.chromium.net.D0.a h(int priority);

        @org.chromium.net.D0.c
        public org.chromium.net.D0.a i(byte[] dictionarySha256Hash, java.nio.ByteBuffer dictionary, java.lang.String dictionaryId) {
            return this;
        }

        public org.chromium.net.D0.a j(org.chromium.net.t0.a listener) {
            return this;
        }

        public org.chromium.net.D0.a k(int tag) {
            return this;
        }

        public org.chromium.net.D0.a l(int uid) {
            return this;
        }

        public abstract org.chromium.net.D0.a m(org.chromium.net.A0 uploadDataProvider, java.util.concurrent.Executor executor);
    }

    public static abstract class b {
        public void onCanceled(org.chromium.net.D0 request, org.chromium.net.E0 info) {
        }

        public abstract void onFailed(org.chromium.net.D0 request, org.chromium.net.E0 info, org.chromium.net.AbstractC1306t error);

        public abstract void onReadCompleted(org.chromium.net.D0 request, org.chromium.net.E0 info, java.nio.ByteBuffer byteBuffer) throws java.lang.Exception;

        public abstract void onRedirectReceived(org.chromium.net.D0 request, org.chromium.net.E0 info, java.lang.String newLocationUrl) throws java.lang.Exception;

        public abstract void onResponseStarted(org.chromium.net.D0 request, org.chromium.net.E0 info) throws java.lang.Exception;

        public abstract void onSucceeded(org.chromium.net.D0 request, org.chromium.net.E0 info);
    }

    @i.b0
    public @interface c {
    }

    public static class d {
        public static final int a = -1;
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;
        public static final int e = 3;
        public static final int f = 4;
        public static final int g = 5;
        public static final int h = 6;
        public static final int i = 7;
        public static final int j = 8;
        public static final int k = 9;
        public static final int l = 10;
        public static final int m = 11;
        public static final int n = 12;
        public static final int o = 13;
        public static final int p = 14;
    }

    public static abstract class e {
        public abstract void a(int status);
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(final org.chromium.net.D0.e listener);

    public abstract boolean d();

    public abstract void e(java.nio.ByteBuffer buffer);

    public abstract void f();
}
