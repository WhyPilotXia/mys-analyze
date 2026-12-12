package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements org.chromium.base.DeviceInfo.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.DeviceInfo.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.d() : (org.chromium.base.DeviceInfo.a) obj;
    }

    public static void c(org.chromium.base.DeviceInfo.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.DeviceInfo.a
    public void a(java.lang.String gmsVersionCode, boolean isTV, boolean isAutomotive, boolean isFoldable, boolean isDesktop, int vulkanDeqpLevel, boolean isXr, boolean wasLaunchedOnLargeDisplay) {
        Mw.c.n(gmsVersionCode, isTV, isAutomotive, isFoldable, isDesktop, vulkanDeqpLevel, isXr, wasLaunchedOnLargeDisplay);
    }
}
