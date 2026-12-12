package org.chromium.net;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Y implements org.chromium.net.NetworkChangeNotifier.c {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.NetworkChangeNotifier.c h() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.Y() : (org.chromium.net.NetworkChangeNotifier.c) obj;
    }

    public static void i(org.chromium.net.NetworkChangeNotifier.c impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void a(long nativePtr, long netId) {
        Mw.c.h1(nativePtr, netId);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void b(long nativePtr, long[] activeNetIds) {
        Mw.c.i1(nativePtr, activeNetIds);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void c(long nativePtr, long netId) {
        Mw.c.g1(nativePtr, netId);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void d(long nativePtr, int newConnectionType, long defaultNetId) {
        Mw.c.e1(nativePtr, newConnectionType, defaultNetId);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void e(long nativePtr, int subType) {
        Mw.c.d1(nativePtr, subType);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void f(long nativePtr, long netId, int connectionType) {
        Mw.c.f1(nativePtr, netId, connectionType);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void g(long nativePtr, int newConnectionCost) {
        Mw.c.c1(nativePtr, newConnectionCost);
    }
}
