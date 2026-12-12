package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class VersionSafeCallbacks {

    public static final class UrlRequestStatusListener extends org.chromium.net.D0.e {
        public final org.chromium.net.D0.e a;

        public UrlRequestStatusListener(org.chromium.net.D0.e listener) {
            this.a = listener;
        }

        @Override // org.chromium.net.D0.e
        public void a(int status) {
            this.a.a(status);
        }
    }

    public static final class a {
        public static java.lang.String a() {
            return org.chromium.net.C1283c.b();
        }

        public static int b() {
            return java.lang.Integer.parseInt(a().split("\\.")[0]) < 59 ? org.chromium.net.C1283c.a() : org.chromium.net.C1283c.e();
        }
    }

    public static final class b extends org.chromium.net.AbstractC1285d.b {
        public final org.chromium.net.AbstractC1285d.b a;

        public b(org.chromium.net.AbstractC1285d.b callback) {
            this.a = callback;
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void a(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info) {
            this.a.a(stream, info);
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void b(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, org.chromium.net.AbstractC1306t error) {
            this.a.b(stream, info, error);
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void c(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, java.nio.ByteBuffer buffer, boolean endOfStream) {
            this.a.c(stream, info, buffer, endOfStream);
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void d(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info) {
            this.a.d(stream, info);
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void e(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, org.chromium.net.E0.a trailers) {
            this.a.e(stream, info, trailers);
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void f(org.chromium.net.AbstractC1285d stream) {
            this.a.f(stream);
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void g(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info) {
            this.a.g(stream, info);
        }

        @Override // org.chromium.net.AbstractC1285d.b
        public void h(org.chromium.net.AbstractC1285d stream, org.chromium.net.E0 info, java.nio.ByteBuffer buffer, boolean endOfStream) {
            this.a.h(stream, info, buffer, endOfStream);
        }
    }

    public static final class c extends org.chromium.net.AbstractC1305s.a.b {
        public final org.chromium.net.AbstractC1305s.a.b a;

        public c(org.chromium.net.AbstractC1305s.a.b libraryLoader) {
            this.a = libraryLoader;
        }

        @Override // org.chromium.net.AbstractC1305s.a.b
        public void a(java.lang.String libName) {
            this.a.a(libName);
        }
    }

    public static final class d extends org.chromium.net.AbstractC1282b0 {
        public final org.chromium.net.AbstractC1282b0 b;

        public d(org.chromium.net.AbstractC1282b0 listener) {
            super(listener.a());
            this.b = listener;
        }

        @Override // org.chromium.net.AbstractC1282b0
        public java.util.concurrent.Executor a() {
            return this.b.a();
        }

        @Override // org.chromium.net.AbstractC1282b0
        public void b(int rttMs, long whenMs, int source) {
            this.b.b(rttMs, whenMs, source);
        }

        public boolean equals(java.lang.Object o) {
            if (o == null || !(o instanceof org.chromium.net.impl.VersionSafeCallbacks.d)) {
                return false;
            }
            return this.b.equals(((org.chromium.net.impl.VersionSafeCallbacks.d) o).b);
        }

        public int hashCode() {
            return this.b.hashCode();
        }
    }

    public static final class e extends org.chromium.net.AbstractC1284c0 {
        public final org.chromium.net.AbstractC1284c0 b;

        public e(org.chromium.net.AbstractC1284c0 listener) {
            super(listener.a());
            this.b = listener;
        }

        @Override // org.chromium.net.AbstractC1284c0
        public java.util.concurrent.Executor a() {
            return this.b.a();
        }

        @Override // org.chromium.net.AbstractC1284c0
        public void b(int throughputKbps, long whenMs, int source) {
            this.b.b(throughputKbps, whenMs, source);
        }

        public boolean equals(java.lang.Object o) {
            if (o == null || !(o instanceof org.chromium.net.impl.VersionSafeCallbacks.e)) {
                return false;
            }
            return this.b.equals(((org.chromium.net.impl.VersionSafeCallbacks.e) o).b);
        }

        public int hashCode() {
            return this.b.hashCode();
        }
    }

    public static final class f extends org.chromium.net.t0.a {
        public final org.chromium.net.t0.a a;

        public f(org.chromium.net.t0.a listener) {
            super(listener.getExecutor());
            this.a = listener;
        }

        @Override // org.chromium.net.t0.a
        public java.util.concurrent.Executor getExecutor() {
            return this.a.getExecutor();
        }

        @Override // org.chromium.net.t0.a
        public void onRequestFinished(org.chromium.net.t0 requestInfo) {
            this.a.onRequestFinished(requestInfo);
        }
    }

    public static final class g extends org.chromium.net.A0 {
        public final org.chromium.net.A0 a;

        public g(org.chromium.net.A0 provider) {
            this.a = provider;
        }

        @Override // org.chromium.net.A0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            this.a.close();
        }

        @Override // org.chromium.net.A0
        public long getLength() throws java.io.IOException {
            return this.a.getLength();
        }

        @Override // org.chromium.net.A0
        public void read(org.chromium.net.C0 uploadDataSink, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
            this.a.read(uploadDataSink, byteBuffer);
        }

        @Override // org.chromium.net.A0
        public void rewind(org.chromium.net.C0 uploadDataSink) throws java.io.IOException {
            this.a.rewind(uploadDataSink);
        }
    }

    public static final class h extends org.chromium.net.D0.b {
        public final org.chromium.net.D0.b a;

        public h(org.chromium.net.D0.b callback) {
            this.a = callback;
        }

        @Override // org.chromium.net.D0.b
        public void onCanceled(org.chromium.net.D0 request, org.chromium.net.E0 info) {
            this.a.onCanceled(request, info);
        }

        @Override // org.chromium.net.D0.b
        public void onFailed(org.chromium.net.D0 request, org.chromium.net.E0 info, org.chromium.net.AbstractC1306t error) {
            this.a.onFailed(request, info, error);
        }

        @Override // org.chromium.net.D0.b
        public void onReadCompleted(org.chromium.net.D0 request, org.chromium.net.E0 info, java.nio.ByteBuffer byteBuffer) throws java.lang.Exception {
            this.a.onReadCompleted(request, info, byteBuffer);
        }

        @Override // org.chromium.net.D0.b
        public void onRedirectReceived(org.chromium.net.D0 request, org.chromium.net.E0 info, java.lang.String newLocationUrl) throws java.lang.Exception {
            this.a.onRedirectReceived(request, info, newLocationUrl);
        }

        @Override // org.chromium.net.D0.b
        public void onResponseStarted(org.chromium.net.D0 request, org.chromium.net.E0 info) throws java.lang.Exception {
            this.a.onResponseStarted(request, info);
        }

        @Override // org.chromium.net.D0.b
        public void onSucceeded(org.chromium.net.D0 request, org.chromium.net.E0 info) {
            this.a.onSucceeded(request, info);
        }
    }
}
