package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReactivateInfoEntity {

    @com.google.gson.annotations.SerializedName(e60.C0802s.S0)
    private final boolean required;

    @com.google.gson.annotations.SerializedName("ticket")
    @D60.m
    private final java.lang.String ticket;

    public ReactivateInfoEntity(boolean z, @D60.m java.lang.String str) {
        this.required = z;
        this.ticket = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity copy$default(com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity, boolean z, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = reactivateInfoEntity.required;
        }
        if ((i & 2) != 0) {
            str = reactivateInfoEntity.ticket;
        }
        return reactivateInfoEntity.copy(z, str);
    }

    public final boolean component1() {
        return this.required;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.ticket;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity copy(boolean z, @D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity(z, str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity reactivateInfoEntity = (com.mihoyo.platform.account.sdk.entity.ReactivateInfoEntity) obj;
        return this.required == reactivateInfoEntity.required && kotlin.jvm.internal.K.g(this.ticket, reactivateInfoEntity.ticket);
    }

    public final boolean getRequired() {
        return this.required;
    }

    @D60.m
    public final java.lang.String getTicket() {
        return this.ticket;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.required;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        java.lang.String str = this.ticket;
        return i + (str == null ? 0 : str.hashCode());
    }

    @D60.l
    public java.lang.String toString() {
        return "ReactivateInfoEntity(required=" + this.required + ", ticket=" + this.ticket + ')';
    }
}
