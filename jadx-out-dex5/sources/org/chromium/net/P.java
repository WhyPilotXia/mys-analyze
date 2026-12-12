package org.chromium.net;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P implements org.chromium.net.NetworkActiveNotifier.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.NetworkActiveNotifier.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.P() : (org.chromium.net.NetworkActiveNotifier.a) obj;
    }

    public static void c(org.chromium.net.NetworkActiveNotifier.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.NetworkActiveNotifier.a
    public void a(long nativePtr) {
        Mw.c.b1(nativePtr);
    }
}
