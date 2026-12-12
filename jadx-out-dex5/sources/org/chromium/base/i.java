package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i implements org.chromium.base.MemoryPressureListener.a {
    public static Mw.f a;

    public static org.chromium.base.MemoryPressureListener.a d() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.i() : (org.chromium.base.MemoryPressureListener.a) obj;
    }

    public static void e(org.chromium.base.MemoryPressureListener.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.MemoryPressureListener.a
    public void a() {
        Mw.c.a0();
    }

    @Override // org.chromium.base.MemoryPressureListener.a
    public void b(int pressure) {
        Mw.c.Z(pressure);
    }

    @Override // org.chromium.base.MemoryPressureListener.a
    public boolean c() {
        return Mw.c.Y();
    }
}
