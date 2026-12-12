package org.chromium.net.impl;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements android.net.http.UrlRequest.Callback {
    public final org.chromium.net.D0.b a;
    public org.chromium.net.impl.e b;

    public d(org.chromium.net.D0.b backend) {
        java.util.Objects.requireNonNull(backend, "Callback is required.");
        this.a = backend;
    }

    public final /* synthetic */ java.lang.Object d(android.net.http.UrlResponseInfo urlResponseInfo, java.nio.ByteBuffer byteBuffer) throws java.lang.Exception {
        this.a.onReadCompleted(this.b, v50.P0.l(urlResponseInfo), byteBuffer);
        return null;
    }

    public final /* synthetic */ java.lang.Object e(android.net.http.UrlResponseInfo urlResponseInfo, java.lang.String str) throws java.lang.Exception {
        this.a.onRedirectReceived(this.b, v50.P0.l(urlResponseInfo), str);
        return null;
    }

    public final /* synthetic */ java.lang.Object f(android.net.http.UrlResponseInfo urlResponseInfo) throws java.lang.Exception {
        this.a.onResponseStarted(this.b, v50.P0.l(urlResponseInfo));
        return null;
    }

    public void g(org.chromium.net.impl.e request) {
        this.b = request;
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onCanceled(@i.O android.net.http.UrlRequest request, @i.Q android.net.http.UrlResponseInfo info) {
        v50.P0 p0L = v50.P0.l(info);
        try {
            this.a.onCanceled(this.b, p0L);
        } finally {
            this.b.h(2, p0L, null);
        }
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onFailed(android.net.http.UrlRequest request, android.net.http.UrlResponseInfo info, android.net.http.HttpException error) {
        v50.P0 p0L = v50.P0.l(info);
        org.chromium.net.AbstractC1306t abstractC1306tD = org.chromium.net.impl.i.d(error);
        try {
            this.a.onFailed(this.b, p0L, abstractC1306tD);
        } finally {
            this.b.h(1, p0L, abstractC1306tD);
        }
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onReadCompleted(android.net.http.UrlRequest request, final android.net.http.UrlResponseInfo info, final java.nio.ByteBuffer byteBuffer) throws java.lang.Exception {
        org.chromium.net.impl.i.a(new org.chromium.net.impl.i.a() { // from class: v50.H0
            @Override // org.chromium.net.impl.i.a
            public final java.lang.Object run() {
                return this.a.d(info, byteBuffer);
            }
        }, java.lang.Exception.class);
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onRedirectReceived(android.net.http.UrlRequest request, final android.net.http.UrlResponseInfo info, final java.lang.String newLocationUrl) throws java.lang.Exception {
        org.chromium.net.impl.i.a(new org.chromium.net.impl.i.a() { // from class: v50.I0
            @Override // org.chromium.net.impl.i.a
            public final java.lang.Object run() {
                return this.a.e(info, newLocationUrl);
            }
        }, java.lang.Exception.class);
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onResponseStarted(android.net.http.UrlRequest request, final android.net.http.UrlResponseInfo info) throws java.lang.Exception {
        org.chromium.net.impl.i.a(new org.chromium.net.impl.i.a() { // from class: v50.G0
            @Override // org.chromium.net.impl.i.a
            public final java.lang.Object run() {
                return this.a.f(info);
            }
        }, java.lang.Exception.class);
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onSucceeded(android.net.http.UrlRequest request, android.net.http.UrlResponseInfo info) {
        v50.P0 p0L = v50.P0.l(info);
        try {
            this.a.onSucceeded(this.b, p0L);
        } finally {
            this.b.h(0, p0L, null);
        }
    }
}
