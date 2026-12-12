package com.mihoyo.platform.account.sdk.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OneKeyLoginInfo {

    @D60.m
    private final java.lang.String number;

    @D60.m
    private final java.lang.String operatorType;

    @D60.m
    private final java.lang.String protocolName;

    @D60.m
    private final java.lang.String protocolUrl;

    @D60.m
    private final java.lang.String telecom;

    public OneKeyLoginInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo copy$default(com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = oneKeyLoginInfo.number;
        }
        if ((i & 2) != 0) {
            str2 = oneKeyLoginInfo.telecom;
        }
        java.lang.String str6 = str2;
        if ((i & 4) != 0) {
            str3 = oneKeyLoginInfo.protocolName;
        }
        java.lang.String str7 = str3;
        if ((i & 8) != 0) {
            str4 = oneKeyLoginInfo.protocolUrl;
        }
        java.lang.String str8 = str4;
        if ((i & 16) != 0) {
            str5 = oneKeyLoginInfo.operatorType;
        }
        return oneKeyLoginInfo.copy(str, str6, str7, str8, str5);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.number;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.telecom;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.protocolName;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.protocolUrl;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.operatorType;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5) {
        return new com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo(str, str2, str3, str4, str5);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo = (com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo) obj;
        return kotlin.jvm.internal.K.g(this.number, oneKeyLoginInfo.number) && kotlin.jvm.internal.K.g(this.telecom, oneKeyLoginInfo.telecom) && kotlin.jvm.internal.K.g(this.protocolName, oneKeyLoginInfo.protocolName) && kotlin.jvm.internal.K.g(this.protocolUrl, oneKeyLoginInfo.protocolUrl) && kotlin.jvm.internal.K.g(this.operatorType, oneKeyLoginInfo.operatorType);
    }

    @D60.m
    public final java.lang.String getNumber() {
        return this.number;
    }

    @D60.m
    public final java.lang.String getOperatorType() {
        return this.operatorType;
    }

    @D60.m
    public final java.lang.String getProtocolName() {
        return this.protocolName;
    }

    @D60.m
    public final java.lang.String getProtocolUrl() {
        return this.protocolUrl;
    }

    @D60.m
    public final java.lang.String getTelecom() {
        return this.telecom;
    }

    public int hashCode() {
        java.lang.String str = this.number;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.telecom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.protocolName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.String str4 = this.protocolUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.String str5 = this.operatorType;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "OneKeyLoginInfo(number=" + this.number + ", telecom=" + this.telecom + ", protocolName=" + this.protocolName + ", protocolUrl=" + this.protocolUrl + ", operatorType=" + this.operatorType + ')';
    }

    public OneKeyLoginInfo(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4, @D60.m java.lang.String str5) {
        this.number = str;
        this.telecom = str2;
        this.protocolName = str3;
        this.protocolUrl = str4;
        this.operatorType = str5;
    }

    public /* synthetic */ OneKeyLoginInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }
}
