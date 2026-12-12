package org.chromium.net.impl;

@i.Z(extension = 31, version = 7)
/* renamed from: org.chromium.net.impl.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1296a extends org.chromium.net.AbstractC1310x {
    public final android.net.http.BidirectionalStream a;
    public final org.chromium.net.impl.b b;
    public final java.lang.String c;
    public final java.util.Collection<java.lang.Object> d;

    public C1296a(android.net.http.BidirectionalStream backend, org.chromium.net.impl.b engine, java.lang.String url, java.util.Collection<java.lang.Object> annotations) {
        this.a = backend;
        this.b = engine;
        this.c = url;
        this.d = annotations;
    }

    public static org.chromium.net.impl.C1296a g(android.net.http.BidirectionalStream backend, v50.C1677a callback, org.chromium.net.impl.b engine, java.lang.String url, java.util.Collection<java.lang.Object> annotations) {
        org.chromium.net.impl.C1296a c1296a = new org.chromium.net.impl.C1296a(backend, engine, url, annotations);
        callback.a(c1296a);
        return c1296a;
    }

    @Override // org.chromium.net.AbstractC1285d
    public void a() {
        this.a.cancel();
    }

    @Override // org.chromium.net.AbstractC1285d
    public void b() {
        this.a.flush();
    }

    @Override // org.chromium.net.AbstractC1285d
    public boolean c() {
        return this.a.isDone();
    }

    @Override // org.chromium.net.AbstractC1285d
    public void d(java.nio.ByteBuffer buffer) {
        this.a.read(buffer);
    }

    @Override // org.chromium.net.AbstractC1285d
    public void e() {
        this.a.start();
    }

    @Override // org.chromium.net.AbstractC1285d
    public void f(java.nio.ByteBuffer buffer, boolean endOfStream) {
        this.a.write(buffer, endOfStream);
    }

    public void h(int finishedReason, v50.P0 responseInfo, org.chromium.net.AbstractC1306t exception) {
        org.chromium.net.impl.c.g(this.b, this.c, this.d, null, finishedReason, responseInfo, exception);
    }
}
