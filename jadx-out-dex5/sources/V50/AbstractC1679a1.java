package v50;

/* renamed from: v50.a1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1679a1 extends org.chromium.net.AbstractC1311y {
    public static final long t = -1;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    /* renamed from: v50.a1$a */
    public @interface a {
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    /* renamed from: v50.a1$b */
    public @interface b {
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    /* renamed from: v50.a1$c */
    public @interface c {
    }

    public abstract org.chromium.net.AbstractC1310x B(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor, java.lang.String httpMethod, java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, int priority, boolean delayRequestHeadersUntilFirstFlush, java.util.Collection<java.lang.Object> requestAnnotations, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle);

    public abstract org.chromium.net.A C(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor, int priority, java.util.Collection<java.lang.Object> requestAnnotations, boolean disableCache, boolean disableConnectionMigration, boolean allowDirectExecutor, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, @i.Q org.chromium.net.t0.a requestFinishedListener, int idempotency, long networkHandle, java.lang.String method, java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> requestHeaders, org.chromium.net.A0 uploadDataProvider, java.util.concurrent.Executor uploadDataProviderExecutor, byte[] dictionarySha256Hash, java.nio.ByteBuffer dictionary, @i.O java.lang.String dictionaryId, @i.Q java.lang.String h3StreamStallPathGroupOrPolicyId, int h3StreamStallPolicyFlags, boolean h3StreamStallSafeReplayAllowed, int h3StreamStallPolicyVersion, boolean h3StreamStallExclude, @i.O java.lang.String h3StreamStallExcludeReason);

    @Override // org.chromium.net.AbstractC1311y, org.chromium.net.AbstractC1305s
    public /* bridge */ /* synthetic */ org.chromium.net.AbstractC1285d.a n(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor) {
        return super.n(url, callback, executor);
    }

    @Override // org.chromium.net.AbstractC1311y, org.chromium.net.AbstractC1305s
    /* renamed from: y */
    public org.chromium.net.A.a o(java.lang.String url, org.chromium.net.D0.b callback, java.util.concurrent.Executor executor) {
        return new v50.I1(url, callback, executor, this);
    }
}
