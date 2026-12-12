package org.chromium.net;

@Lw.m
/* renamed from: org.chromium.net.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1291g {
    public static java.net.URLConnection a(java.net.URL url, java.net.Proxy proxy, org.chromium.net.C1286d0 trafficAnnotation) throws java.io.IOException {
        return url.openConnection(proxy);
    }

    public static java.net.URLConnection b(java.net.URL url, org.chromium.net.C1286d0 trafficAnnotation) throws java.io.IOException {
        return url.openConnection();
    }

    public static java.io.InputStream c(java.net.URL url, org.chromium.net.C1286d0 trafficAnnotation) throws java.io.IOException {
        return url.openStream();
    }
}
