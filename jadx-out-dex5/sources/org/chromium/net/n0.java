package org.chromium.net;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class n0 {

    @i.O
    public final java.util.List<org.chromium.net.C1292g0> a;

    @i.b0
    public @interface a {
    }

    public n0(@i.O java.util.List<org.chromium.net.C1292g0> proxyList) {
        java.util.Objects.requireNonNull(proxyList);
        if (proxyList.isEmpty()) {
            throw new java.lang.IllegalArgumentException("ProxyList cannot be empty");
        }
        int iIndexOf = proxyList.indexOf(null);
        if (iIndexOf != -1 && iIndexOf != proxyList.size() - 1) {
            throw new java.lang.IllegalArgumentException("Null is allowed only as the last element in the proxy list");
        }
        this.a = new java.util.ArrayList(proxyList);
    }

    @i.O
    public java.util.List<org.chromium.net.C1292g0> a() {
        return java.util.Collections.unmodifiableList(this.a);
    }
}
