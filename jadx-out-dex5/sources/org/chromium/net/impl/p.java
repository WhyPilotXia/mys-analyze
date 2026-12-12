package org.chromium.net.impl;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p implements org.chromium.net.impl.CronetUrlRequestContext.f {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.impl.CronetUrlRequestContext.f o() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.impl.p() : (org.chromium.net.impl.CronetUrlRequestContext.f) obj;
    }

    public static void p(org.chromium.net.impl.CronetUrlRequestContext.f impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void a(long nativePtr) {
        Mw.c.K1(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public long b(long urlRequestContextConfig) {
        return Mw.c.I1(urlRequestContextConfig);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void c(long nativePtr, boolean useLocalHostRequests, boolean useSmallerResponses, boolean disableOfflineCheck) {
        Mw.c.H1(nativePtr, useLocalHostRequests, useSmallerResponses, disableOfflineCheck);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public boolean d(long nativePtr, java.lang.String fileName, boolean logAll) {
        return Mw.c.R1(nativePtr, fileName, logAll);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void e(long nativePtr, boolean should) {
        Mw.c.O1(nativePtr, should);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void f(long nativePtr, boolean should) {
        Mw.c.P1(nativePtr, should);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public long g(byte[] serializedRequestContextConfigOptions) {
        return Mw.c.J1(serializedRequestContextConfigOptions);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void h(long nativePtr) {
        Mw.c.L1(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void i(long urlRequestContextConfig, java.lang.String host, byte[][] hashes, boolean includeSubdomains, long expirationTime) {
        Mw.c.F1(urlRequestContextConfig, host, hashes, includeSubdomains, expirationTime);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void j(long nativePtr, java.lang.String origin, int action) {
        Mw.c.N1(nativePtr, origin, action);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void k(long nativePtr) {
        Mw.c.S1(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void l(long nativePtr, org.chromium.net.impl.CronetUrlRequestContext self) {
        Mw.c.M1(nativePtr, self);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void m(long urlRequestContextConfig, java.lang.String host, int port, int alternatePort) {
        Mw.c.G1(urlRequestContextConfig, host, port, alternatePort);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void n(long nativePtr, java.lang.String dirPath, boolean logAll, int maxSize) {
        Mw.c.Q1(nativePtr, dirPath, logAll, maxSize);
    }
}
