package org.chromium.net.impl;

@Mw.d("cronet")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ProxyCallbackRequestImpl extends org.chromium.net.C1292g0.a.AbstractC0156a {
    public final long a;
    public boolean b;

    public interface a {
        boolean a(long nativeProxyCallbackRequestAdapter, java.lang.String[] extraHeaders);

        void b(long nativeProxyCallbackRequestAdapter);
    }

    @internal.org.jni_zero.CalledByNative
    public ProxyCallbackRequestImpl(long proxyCallbackRequestAdapter) {
        this.a = proxyCallbackRequestAdapter;
    }

    @Override // org.chromium.net.C1292g0.a.AbstractC0156a
    public void a(@i.O java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> extraHeaders) {
        if (this.b) {
            throw new java.lang.IllegalStateException("This request has already been consumed: either proceed or close has already been called");
        }
        java.util.Objects.requireNonNull(extraHeaders);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : extraHeaders) {
            arrayList.add(entry.getKey());
            arrayList.add(entry.getValue());
        }
        if (!org.chromium.net.impl.x.c().a(this.a, (java.lang.String[]) arrayList.toArray(new java.lang.String[arrayList.size()]))) {
            throw new java.lang.IllegalArgumentException("One of the headers is invalid");
        }
        this.b = true;
    }

    @Override // org.chromium.net.C1292g0.a.AbstractC0156a, java.lang.AutoCloseable
    public void close() {
        if (this.b) {
            return;
        }
        org.chromium.net.impl.x.c().b(this.a);
        this.b = true;
    }
}
