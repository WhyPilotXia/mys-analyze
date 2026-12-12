package org.chromium.net.impl;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements org.chromium.net.impl.CronetBidirectionalStream.e {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.impl.CronetBidirectionalStream.e g() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.impl.g() : (org.chromium.net.impl.CronetBidirectionalStream.e) obj;
    }

    public static void h(org.chromium.net.impl.CronetBidirectionalStream.e impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public void a(long nativePtr) {
        Mw.c.p1(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public boolean b(long nativePtr, java.nio.ByteBuffer byteBuffer, int position, int limit) {
        return Mw.c.q1(nativePtr, byteBuffer, position, limit);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public boolean c(long nativePtr, java.nio.ByteBuffer[] buffers, int[] positions, int[] limits, boolean endOfStream) {
        return Mw.c.t1(nativePtr, buffers, positions, limits, endOfStream);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public int d(long nativePtr, java.lang.String url, int priority, java.lang.String method, java.lang.String[] headers, boolean endOfStream) {
        return Mw.c.s1(nativePtr, url, priority, method, headers, endOfStream);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public long e(org.chromium.net.impl.CronetBidirectionalStream self, long urlRequestContextAdapter, boolean sendRequestHeadersAutomatically, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle) {
        return Mw.c.o1(self, urlRequestContextAdapter, sendRequestHeadersAutomatically, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, networkHandle);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.e
    public void f(long nativePtr) {
        Mw.c.r1(nativePtr);
    }
}
