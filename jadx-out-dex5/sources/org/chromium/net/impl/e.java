package org.chromium.net.impl;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends org.chromium.net.A {
    public final android.net.http.UrlRequest a;
    public final org.chromium.net.impl.b b;
    public final java.lang.String c;
    public final java.util.Collection<java.lang.Object> d;
    public final org.chromium.net.impl.VersionSafeCallbacks.f e;

    public e(android.net.http.UrlRequest backend, org.chromium.net.impl.b engine, java.lang.String url, java.util.Collection<java.lang.Object> annotations, org.chromium.net.t0.a requestFinishedInfoListener) {
        this.a = backend;
        this.b = engine;
        this.c = url;
        this.d = annotations;
        this.e = requestFinishedInfoListener == null ? null : new org.chromium.net.impl.VersionSafeCallbacks.f(requestFinishedInfoListener);
    }

    public static org.chromium.net.impl.e g(android.net.http.UrlRequest backend, org.chromium.net.impl.d callback, org.chromium.net.impl.b engine, java.lang.String url, java.util.Collection<java.lang.Object> annotations, org.chromium.net.t0.a requestFinishedInfoListener) {
        org.chromium.net.impl.e eVar = new org.chromium.net.impl.e(backend, engine, url, annotations, requestFinishedInfoListener);
        callback.g(eVar);
        return eVar;
    }

    @Override // org.chromium.net.D0
    public void a() {
        K3.S.a(this.a);
    }

    @Override // org.chromium.net.D0
    public void b() {
        K3.Q.a(this.a);
    }

    @Override // org.chromium.net.D0
    public void c(org.chromium.net.D0.e listener) {
        K3.V.a(this.a, new v50.J0(listener));
    }

    @Override // org.chromium.net.D0
    public boolean d() {
        return this.a.isDone();
    }

    @Override // org.chromium.net.D0
    public void e(java.nio.ByteBuffer buffer) {
        K3.T.a(this.a, buffer);
    }

    @Override // org.chromium.net.D0
    public void f() {
        K3.U.a(this.a);
    }

    public void h(int finishedReason, v50.P0 responseInfo, org.chromium.net.AbstractC1306t exception) {
        org.chromium.net.impl.c.g(this.b, this.c, this.d, this.e, finishedReason, responseInfo, exception);
    }
}
