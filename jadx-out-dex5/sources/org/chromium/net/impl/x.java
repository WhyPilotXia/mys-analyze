package org.chromium.net.impl;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x implements org.chromium.net.impl.ProxyCallbackRequestImpl.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.impl.ProxyCallbackRequestImpl.a c() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.impl.x() : (org.chromium.net.impl.ProxyCallbackRequestImpl.a) obj;
    }

    public static void d(org.chromium.net.impl.ProxyCallbackRequestImpl.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.impl.ProxyCallbackRequestImpl.a
    public boolean a(long nativeProxyCallbackRequestAdapter, java.lang.String[] extraHeaders) {
        return Mw.c.d2(nativeProxyCallbackRequestAdapter, extraHeaders);
    }

    @Override // org.chromium.net.impl.ProxyCallbackRequestImpl.a
    public void b(long nativeProxyCallbackRequestAdapter) {
        Mw.c.c2(nativeProxyCallbackRequestAdapter);
    }
}
