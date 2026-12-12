package com.mihoyo.platform.account.sdk.config;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ManufacturerCheckResult {
    private final boolean inBlackList;
    private final int timeout;

    public ManufacturerCheckResult(boolean z, int i) {
        this.inBlackList = z;
        this.timeout = i;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult copy$default(com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult manufacturerCheckResult, boolean z, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            z = manufacturerCheckResult.inBlackList;
        }
        if ((i2 & 2) != 0) {
            i = manufacturerCheckResult.timeout;
        }
        return manufacturerCheckResult.copy(z, i);
    }

    public final boolean component1() {
        return this.inBlackList;
    }

    public final int component2() {
        return this.timeout;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult copy(boolean z, int i) {
        return new com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult(z, i);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult manufacturerCheckResult = (com.mihoyo.platform.account.sdk.config.ManufacturerCheckResult) obj;
        return this.inBlackList == manufacturerCheckResult.inBlackList && this.timeout == manufacturerCheckResult.timeout;
    }

    public final boolean getInBlackList() {
        return this.inBlackList;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.inBlackList;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + java.lang.Integer.hashCode(this.timeout);
    }

    @D60.l
    public java.lang.String toString() {
        return "ManufacturerCheckResult(inBlackList=" + this.inBlackList + ", timeout=" + this.timeout + ')';
    }
}
