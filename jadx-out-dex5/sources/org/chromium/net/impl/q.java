package org.chromium.net.impl;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q implements org.chromium.net.impl.CronetUrlRequest.i {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.impl.CronetUrlRequest.i j() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.impl.q() : (org.chromium.net.impl.CronetUrlRequest.i) obj;
    }

    public static void k(org.chromium.net.impl.CronetUrlRequest.i impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public void a(long nativePtr) {
        Mw.c.b2(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public boolean b(long nativePtr, java.nio.ByteBuffer byteBuffer, int position, int capacity) {
        return Mw.c.Y1(nativePtr, byteBuffer, position, capacity);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public void c(long nativePtr, org.chromium.net.impl.VersionSafeCallbacks.UrlRequestStatusListener listener) {
        Mw.c.X1(nativePtr, listener);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public boolean d(long nativePtr, java.lang.String method) {
        return Mw.c.a2(nativePtr, method);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public boolean e(long nativePtr, java.lang.String pathGroupOrPolicyId, int policyFlags, boolean safeReplayAllowed, int policyVersion, boolean excludeStreamStallDetector, java.lang.String excludeReason) {
        return Mw.c.Z1(nativePtr, pathGroupOrPolicyId, policyFlags, safeReplayAllowed, policyVersion, excludeStreamStallDetector, excludeReason);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public long f(org.chromium.net.impl.CronetUrlRequest self, long urlRequestContextAdapter, java.lang.String url, int priority, boolean disableCache, boolean disableConnectionMigration, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, int idempotency, byte[] dictionarySha256Hash, java.nio.ByteBuffer dictionary, int dictionaryPosition, int dictionaryCapacity, java.lang.String dictionaryId, long networkHandle) {
        return Mw.c.U1(self, urlRequestContextAdapter, url, priority, disableCache, disableConnectionMigration, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, idempotency, dictionarySha256Hash, dictionary, dictionaryPosition, dictionaryCapacity, dictionaryId, networkHandle);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public boolean g(long nativePtr, java.lang.String name, java.lang.String value) {
        return Mw.c.T1(nativePtr, name, value);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public void h(long nativePtr) {
        Mw.c.W1(nativePtr);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public void i(long nativePtr, boolean sendOnCanceled) {
        Mw.c.V1(nativePtr, sendOnCanceled);
    }
}
