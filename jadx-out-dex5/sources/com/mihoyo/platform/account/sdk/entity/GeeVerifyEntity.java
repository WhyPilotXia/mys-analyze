package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GeeVerifyEntity {

    @com.google.gson.annotations.SerializedName("data")
    @D60.m
    private final java.lang.String data;

    @com.google.gson.annotations.SerializedName("mmt_type")
    private final int mmtType;

    @com.google.gson.annotations.SerializedName("session_id")
    @D60.m
    private final java.lang.String sessionId;

    public GeeVerifyEntity(@D60.m java.lang.String str, int i, @D60.m java.lang.String str2) {
        this.data = str;
        this.mmtType = i;
        this.sessionId = str2;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity copy$default(com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity geeVerifyEntity, java.lang.String str, int i, java.lang.String str2, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = geeVerifyEntity.data;
        }
        if ((i2 & 2) != 0) {
            i = geeVerifyEntity.mmtType;
        }
        if ((i2 & 4) != 0) {
            str2 = geeVerifyEntity.sessionId;
        }
        return geeVerifyEntity.copy(str, i, str2);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.data;
    }

    public final int component2() {
        return this.mmtType;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.sessionId;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity copy(@D60.m java.lang.String str, int i, @D60.m java.lang.String str2) {
        return new com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity(str, i, str2);
    }

    @D60.l
    public final org.json.JSONObject dataJson() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            java.lang.String str = this.data;
            if (str == null) {
                str = "";
            }
            return new org.json.JSONObject(str);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity geeVerifyEntity = (com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity) obj;
        return kotlin.jvm.internal.K.g(this.data, geeVerifyEntity.data) && this.mmtType == geeVerifyEntity.mmtType && kotlin.jvm.internal.K.g(this.sessionId, geeVerifyEntity.sessionId);
    }

    @D60.m
    public final java.lang.String getData() {
        return this.data;
    }

    public final int getMmtType() {
        return this.mmtType;
    }

    @D60.m
    public final java.lang.String getSessionId() {
        return this.sessionId;
    }

    @D60.l
    public final java.lang.String gtId() {
        java.lang.String strOptString = dataJson().optString("gt", "");
        kotlin.jvm.internal.K.o(strOptString, "dataJson().optString(\"gt\", \"\")");
        return strOptString;
    }

    public int hashCode() {
        java.lang.String str = this.data;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + java.lang.Integer.hashCode(this.mmtType)) * 31;
        java.lang.String str2 = this.sessionId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @D60.l
    public final java.lang.String riskType() {
        java.lang.String strOptString = dataJson().optString("risk_type", "");
        kotlin.jvm.internal.K.o(strOptString, "dataJson().optString(\"risk_type\", \"\")");
        return strOptString;
    }

    @D60.l
    public java.lang.String toString() {
        return "GeeVerifyEntity(data=" + this.data + ", mmtType=" + this.mmtType + ", sessionId=" + this.sessionId + ')';
    }

    public final boolean useV4() {
        return dataJson().optBoolean("use_v4", false);
    }
}
