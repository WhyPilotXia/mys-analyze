package org.chromium.net;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m0 implements org.chromium.net.ProxyChangeListener.b {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.ProxyChangeListener.b c() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.m0() : (org.chromium.net.ProxyChangeListener.b) obj;
    }

    public static void d(org.chromium.net.ProxyChangeListener.b impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.ProxyChangeListener.b
    public void a(long nativePtr) {
        Mw.c.j1(nativePtr);
    }

    @Override // org.chromium.net.ProxyChangeListener.b
    public void b(long nativePtr, java.lang.String host, int port, java.lang.String pacUrl, java.lang.String[] exclusionList) {
        Mw.c.k1(nativePtr, host, port, pacUrl, exclusionList);
    }
}
