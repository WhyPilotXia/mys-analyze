package com.mihoyo.sdk.featureflag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFeatureFlagConfig {

    @D60.l
    private final java.lang.String baseUrl;
    private final boolean debugEnabled;
    private final long timeoutMs;

    public HoYoFeatureFlagConfig(@D60.l java.lang.String str, long j, boolean z) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        this.baseUrl = str;
        this.timeoutMs = j;
        this.debugEnabled = z;
    }

    public static /* synthetic */ com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig copy$default(com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig, java.lang.String str, long j, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = hoYoFeatureFlagConfig.baseUrl;
        }
        if ((i & 2) != 0) {
            j = hoYoFeatureFlagConfig.timeoutMs;
        }
        if ((i & 4) != 0) {
            z = hoYoFeatureFlagConfig.debugEnabled;
        }
        return hoYoFeatureFlagConfig.copy(str, j, z);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.baseUrl;
    }

    public final long component2() {
        return this.timeoutMs;
    }

    public final boolean component3() {
        return this.debugEnabled;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig copy(@D60.l java.lang.String str, long j, boolean z) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        return new com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig(str, j, z);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig hoYoFeatureFlagConfig = (com.mihoyo.sdk.featureflag.HoYoFeatureFlagConfig) obj;
        return kotlin.jvm.internal.K.g(this.baseUrl, hoYoFeatureFlagConfig.baseUrl) && this.timeoutMs == hoYoFeatureFlagConfig.timeoutMs && this.debugEnabled == hoYoFeatureFlagConfig.debugEnabled;
    }

    @D60.l
    public final java.lang.String getBaseUrl() {
        return this.baseUrl;
    }

    public final boolean getDebugEnabled() {
        return this.debugEnabled;
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }

    public int hashCode() {
        return (((this.baseUrl.hashCode() * 31) + java.lang.Long.hashCode(this.timeoutMs)) * 31) + java.lang.Boolean.hashCode(this.debugEnabled);
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoFeatureFlagConfig(baseUrl=" + this.baseUrl + ", timeoutMs=" + this.timeoutMs + ", debugEnabled=" + this.debugEnabled + ')';
    }

    public /* synthetic */ HoYoFeatureFlagConfig(java.lang.String str, long j, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? 10000L : j, (i & 4) != 0 ? false : z);
    }
}
