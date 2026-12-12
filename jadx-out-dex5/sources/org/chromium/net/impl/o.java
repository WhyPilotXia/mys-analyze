package org.chromium.net.impl;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o implements org.chromium.net.impl.CronetUploadDataStream.d {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.impl.CronetUploadDataStream.d g() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.impl.o() : (org.chromium.net.impl.CronetUploadDataStream.d) obj;
    }

    public static void h(org.chromium.net.impl.CronetUploadDataStream.d impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void a(long nativePtr) {
        Mw.c.C1(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void b(long nativePtr, int bytesRead, boolean finalChunk) {
        Mw.c.D1(nativePtr, bytesRead, finalChunk);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void c(long nativePtr) {
        Mw.c.E1(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public long d(org.chromium.net.impl.CronetUploadDataStream caller) {
        return Mw.c.A1(caller);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public long e(org.chromium.net.impl.CronetUploadDataStream caller, long length, long adapter) {
        return Mw.c.B1(caller, length, adapter);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public long f(org.chromium.net.impl.CronetUploadDataStream caller, long urlRequestAdapter, long length) {
        return Mw.c.z1(caller, urlRequestAdapter, length);
    }
}
