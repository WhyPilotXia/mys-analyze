package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RiskActionsParam {

    @com.google.gson.annotations.SerializedName("text")
    @D60.m
    private final java.lang.String riskTextItem;

    @com.google.gson.annotations.SerializedName("ticket")
    @D60.l
    private final java.lang.String ticketItem;

    @com.google.gson.annotations.SerializedName("verify_type")
    @D60.l
    private final java.lang.String verifyTypeItem;

    public RiskActionsParam(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "verifyTypeItem");
        kotlin.jvm.internal.K.p(str2, "ticketItem");
        this.verifyTypeItem = str;
        this.ticketItem = str2;
        this.riskTextItem = str3;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.risk.RiskActionsParam copy$default(com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = riskActionsParam.verifyTypeItem;
        }
        if ((i & 2) != 0) {
            str2 = riskActionsParam.ticketItem;
        }
        if ((i & 4) != 0) {
            str3 = riskActionsParam.riskTextItem;
        }
        return riskActionsParam.copy(str, str2, str3);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.verifyTypeItem;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.ticketItem;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.riskTextItem;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.risk.RiskActionsParam copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "verifyTypeItem");
        kotlin.jvm.internal.K.p(str2, "ticketItem");
        return new com.mihoyo.platform.account.sdk.risk.RiskActionsParam(str, str2, str3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.risk.RiskActionsParam)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.risk.RiskActionsParam riskActionsParam = (com.mihoyo.platform.account.sdk.risk.RiskActionsParam) obj;
        return kotlin.jvm.internal.K.g(this.verifyTypeItem, riskActionsParam.verifyTypeItem) && kotlin.jvm.internal.K.g(this.ticketItem, riskActionsParam.ticketItem) && kotlin.jvm.internal.K.g(this.riskTextItem, riskActionsParam.riskTextItem);
    }

    @D60.m
    public final java.lang.String getRiskTextItem() {
        return this.riskTextItem;
    }

    @D60.l
    public final java.lang.String getTicketItem() {
        return this.ticketItem;
    }

    @D60.l
    public final java.lang.String getVerifyTypeItem() {
        return this.verifyTypeItem;
    }

    public int hashCode() {
        int iHashCode = ((this.verifyTypeItem.hashCode() * 31) + this.ticketItem.hashCode()) * 31;
        java.lang.String str = this.riskTextItem;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @D60.l
    public java.lang.String toString() {
        return "RiskActionsParam(verifyTypeItem=" + this.verifyTypeItem + ", ticketItem=" + this.ticketItem + ", riskTextItem=" + this.riskTextItem + ')';
    }
}
