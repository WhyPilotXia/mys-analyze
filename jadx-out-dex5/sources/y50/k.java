package y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k implements java.net.URLStreamHandlerFactory {
    public final org.chromium.net.AbstractC1311y a;

    public k(org.chromium.net.AbstractC1311y cronetEngine) {
        java.util.Objects.requireNonNull(cronetEngine, "CronetEngine is null.");
        this.a = cronetEngine;
    }

    @Override // java.net.URLStreamHandlerFactory
    public java.net.URLStreamHandler createURLStreamHandler(java.lang.String protocol) {
        if ("http".equals(protocol) || "https".equals(protocol)) {
            return new y50.C1905h(this.a);
        }
        return null;
    }
}
