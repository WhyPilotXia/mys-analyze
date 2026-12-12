package y50;

/* renamed from: y50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1905h extends java.net.URLStreamHandler {
    public final org.chromium.net.AbstractC1311y a;

    public C1905h(org.chromium.net.AbstractC1311y cronetEngine) {
        this.a = cronetEngine;
    }

    @Override // java.net.URLStreamHandler
    public java.net.URLConnection openConnection(java.net.URL url) throws java.io.IOException {
        return this.a.p(url);
    }

    @Override // java.net.URLStreamHandler
    public java.net.URLConnection openConnection(java.net.URL url, java.net.Proxy proxy) throws java.io.IOException {
        return this.a.z(url, proxy);
    }
}
