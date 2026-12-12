package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements org.chromium.base.JavaHandlerThread.d {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.JavaHandlerThread.d c() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.g() : (org.chromium.base.JavaHandlerThread.d) obj;
    }

    public static void d(org.chromium.base.JavaHandlerThread.d impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.JavaHandlerThread.d
    public void a(long nativeJavaHandlerThread, long nativeEvent) {
        Mw.c.U(nativeJavaHandlerThread, nativeEvent);
    }

    @Override // org.chromium.base.JavaHandlerThread.d
    public void b(long nativeJavaHandlerThread) {
        Mw.c.V(nativeJavaHandlerThread);
    }
}
