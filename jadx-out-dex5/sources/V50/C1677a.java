package v50;

@i.Z(extension = 31, version = 7)
/* renamed from: v50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1677a implements android.net.http.BidirectionalStream.Callback {
    public final org.chromium.net.AbstractC1285d.b a;
    public org.chromium.net.impl.C1296a b;

    public C1677a(org.chromium.net.AbstractC1285d.b backend) {
        java.util.Objects.requireNonNull(backend, "Callback is required.");
        this.a = backend;
    }

    public void a(org.chromium.net.impl.C1296a stream) {
        this.b = stream;
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onCanceled(@i.O android.net.http.BidirectionalStream bidirectionalStream, @i.Q android.net.http.UrlResponseInfo urlResponseInfo) {
        v50.P0 p0K = v50.P0.k(urlResponseInfo);
        try {
            this.a.a(this.b, p0K);
        } finally {
            this.b.h(2, p0K, null);
        }
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onFailed(android.net.http.BidirectionalStream bidirectionalStream, android.net.http.UrlResponseInfo urlResponseInfo, android.net.http.HttpException e) {
        v50.P0 p0K = v50.P0.k(urlResponseInfo);
        org.chromium.net.AbstractC1306t abstractC1306tD = org.chromium.net.impl.i.d(e);
        try {
            this.a.b(this.b, p0K, abstractC1306tD);
        } finally {
            this.b.h(1, p0K, abstractC1306tD);
        }
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onReadCompleted(android.net.http.BidirectionalStream bidirectionalStream, android.net.http.UrlResponseInfo urlResponseInfo, java.nio.ByteBuffer byteBuffer, boolean endOfStream) {
        this.a.c(this.b, v50.P0.k(urlResponseInfo), byteBuffer, endOfStream);
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onResponseHeadersReceived(android.net.http.BidirectionalStream bidirectionalStream, android.net.http.UrlResponseInfo urlResponseInfo) {
        this.a.d(this.b, v50.P0.k(urlResponseInfo));
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onResponseTrailersReceived(@i.O android.net.http.BidirectionalStream bidirectionalStream, @i.O android.net.http.UrlResponseInfo urlResponseInfo, @i.O android.net.http.HeaderBlock headerBlock) {
        this.a.e(this.b, v50.P0.k(urlResponseInfo), new v50.C1707k(headerBlock));
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onStreamReady(android.net.http.BidirectionalStream bidirectionalStream) {
        this.a.f(this.b);
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onSucceeded(android.net.http.BidirectionalStream bidirectionalStream, android.net.http.UrlResponseInfo urlResponseInfo) {
        v50.P0 p0K = v50.P0.k(urlResponseInfo);
        try {
            this.a.g(this.b, p0K);
        } finally {
            this.b.h(0, p0K, null);
        }
    }

    @Override // android.net.http.BidirectionalStream.Callback
    public void onWriteCompleted(android.net.http.BidirectionalStream bidirectionalStream, android.net.http.UrlResponseInfo urlResponseInfo, java.nio.ByteBuffer byteBuffer, boolean endOfStream) {
        this.a.h(this.b, v50.P0.k(urlResponseInfo), byteBuffer, endOfStream);
    }
}
