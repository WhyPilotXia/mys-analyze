package com.mihoyo.platform.account.sdk.risk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RiskVerifyInfo {

    @com.google.gson.annotations.SerializedName("action_ticket")
    @D60.l
    private final java.lang.String actionTicket;

    @com.google.gson.annotations.SerializedName("verify_str")
    @D60.l
    private final java.lang.String verifyStr;

    public RiskVerifyInfo(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "actionTicket");
        kotlin.jvm.internal.K.p(str2, "verifyStr");
        this.actionTicket = str;
        this.verifyStr = str2;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo copy$default(com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo riskVerifyInfo, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = riskVerifyInfo.actionTicket;
        }
        if ((i & 2) != 0) {
            str2 = riskVerifyInfo.verifyStr;
        }
        return riskVerifyInfo.copy(str, str2);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.actionTicket;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.verifyStr;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo copy(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "actionTicket");
        kotlin.jvm.internal.K.p(str2, "verifyStr");
        return new com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo(str, str2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo riskVerifyInfo = (com.mihoyo.platform.account.sdk.risk.RiskVerifyInfo) obj;
        return kotlin.jvm.internal.K.g(this.actionTicket, riskVerifyInfo.actionTicket) && kotlin.jvm.internal.K.g(this.verifyStr, riskVerifyInfo.verifyStr);
    }

    @D60.l
    public final java.lang.String getActionTicket() {
        return this.actionTicket;
    }

    @D60.l
    public final java.lang.String getVerifyStr() {
        return this.verifyStr;
    }

    public int hashCode() {
        return (this.actionTicket.hashCode() * 31) + this.verifyStr.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "RiskVerifyInfo(actionTicket=" + this.actionTicket + ", verifyStr=" + this.verifyStr + ')';
    }
}
