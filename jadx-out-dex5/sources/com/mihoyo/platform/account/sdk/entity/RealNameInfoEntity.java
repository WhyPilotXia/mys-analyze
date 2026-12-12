package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealNameInfoEntity {

    @com.google.gson.annotations.SerializedName("action_ticket")
    @D60.m
    private final java.lang.String actionTicket;

    @com.google.gson.annotations.SerializedName("action_type")
    @D60.m
    private final java.lang.String actionType;

    @com.google.gson.annotations.SerializedName(e60.C0802s.S0)
    private final boolean required;

    public RealNameInfoEntity(boolean z, @D60.m java.lang.String str, @D60.m java.lang.String str2) {
        this.required = z;
        this.actionType = str;
        this.actionTicket = str2;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity copy$default(com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity, boolean z, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = realNameInfoEntity.required;
        }
        if ((i & 2) != 0) {
            str = realNameInfoEntity.actionType;
        }
        if ((i & 4) != 0) {
            str2 = realNameInfoEntity.actionTicket;
        }
        return realNameInfoEntity.copy(z, str, str2);
    }

    public final boolean component1() {
        return this.required;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.actionType;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.actionTicket;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity copy(boolean z, @D60.m java.lang.String str, @D60.m java.lang.String str2) {
        return new com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity(z, str, str2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity realNameInfoEntity = (com.mihoyo.platform.account.sdk.entity.RealNameInfoEntity) obj;
        return this.required == realNameInfoEntity.required && kotlin.jvm.internal.K.g(this.actionType, realNameInfoEntity.actionType) && kotlin.jvm.internal.K.g(this.actionTicket, realNameInfoEntity.actionTicket);
    }

    @D60.m
    public final java.lang.String getActionTicket() {
        return this.actionTicket;
    }

    @D60.m
    public final java.lang.String getActionType() {
        return this.actionType;
    }

    public final boolean getRequired() {
        return this.required;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.required;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        java.lang.String str = this.actionType;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.String str2 = this.actionTicket;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "RealNameInfoEntity(required=" + this.required + ", actionType=" + this.actionType + ", actionTicket=" + this.actionTicket + ')';
    }
}
