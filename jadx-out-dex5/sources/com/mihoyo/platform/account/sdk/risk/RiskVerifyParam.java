package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RiskVerifyParam {

    @com.google.gson.annotations.SerializedName("risk_actions")
    @D60.l
    private final java.util.List<com.mihoyo.platform.account.sdk.risk.RiskActionsParam> riskActions;

    @com.google.gson.annotations.SerializedName("ticket")
    @D60.l
    private final java.lang.String ticket;

    @com.google.gson.annotations.SerializedName("verify_type")
    @D60.l
    private final java.lang.String verifyType;

    public RiskVerifyParam(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.util.List<com.mihoyo.platform.account.sdk.risk.RiskActionsParam> list) {
        kotlin.jvm.internal.K.p(str, "ticket");
        kotlin.jvm.internal.K.p(str2, "verifyType");
        kotlin.jvm.internal.K.p(list, "riskActions");
        this.ticket = str;
        this.verifyType = str2;
        this.riskActions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.platform.account.sdk.risk.RiskVerifyParam copy$default(com.mihoyo.platform.account.sdk.risk.RiskVerifyParam riskVerifyParam, java.lang.String str, java.lang.String str2, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = riskVerifyParam.ticket;
        }
        if ((i & 2) != 0) {
            str2 = riskVerifyParam.verifyType;
        }
        if ((i & 4) != 0) {
            list = riskVerifyParam.riskActions;
        }
        return riskVerifyParam.copy(str, str2, list);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.ticket;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.verifyType;
    }

    @D60.l
    public final java.util.List<com.mihoyo.platform.account.sdk.risk.RiskActionsParam> component3() {
        return this.riskActions;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.risk.RiskVerifyParam copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.util.List<com.mihoyo.platform.account.sdk.risk.RiskActionsParam> list) {
        kotlin.jvm.internal.K.p(str, "ticket");
        kotlin.jvm.internal.K.p(str2, "verifyType");
        kotlin.jvm.internal.K.p(list, "riskActions");
        return new com.mihoyo.platform.account.sdk.risk.RiskVerifyParam(str, str2, list);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.risk.RiskVerifyParam)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.risk.RiskVerifyParam riskVerifyParam = (com.mihoyo.platform.account.sdk.risk.RiskVerifyParam) obj;
        return kotlin.jvm.internal.K.g(this.ticket, riskVerifyParam.ticket) && kotlin.jvm.internal.K.g(this.verifyType, riskVerifyParam.verifyType) && kotlin.jvm.internal.K.g(this.riskActions, riskVerifyParam.riskActions);
    }

    @D60.l
    public final java.util.List<com.mihoyo.platform.account.sdk.risk.RiskActionsParam> getRiskActions() {
        return this.riskActions;
    }

    @D60.l
    public final java.lang.String getTicket() {
        return this.ticket;
    }

    @D60.l
    public final java.lang.String getVerifyType() {
        return this.verifyType;
    }

    public int hashCode() {
        return (((this.ticket.hashCode() * 31) + this.verifyType.hashCode()) * 31) + this.riskActions.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "RiskVerifyParam(ticket=" + this.ticket + ", verifyType=" + this.verifyType + ", riskActions=" + this.riskActions + ')';
    }
}
