package com.mihoyo.platform.h5log.sdk;

@kotlin.jvm.internal.r0({"SMAP\nEntities.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Entities.kt\ncom/mihoyo/platform/h5log/sdk/SingleDataEntity\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,125:1\n215#2,2:126\n*S KotlinDebug\n*F\n+ 1 Entities.kt\ncom/mihoyo/platform/h5log/sdk/SingleDataEntity\n*L\n120#1:126,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SingleDataEntity {

    @com.google.gson.annotations.SerializedName("app_id")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String appId;

    @com.google.gson.annotations.SerializedName("app_version")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String appVersion;

    @com.google.gson.annotations.SerializedName("bundle_id")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String bundleId;

    @com.google.gson.annotations.SerializedName("client_type")
    @D60.m
    @com.google.gson.annotations.Expose
    private java.lang.String clientType;

    @com.google.gson.annotations.SerializedName("device_fp")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String deviceFp;

    @com.google.gson.annotations.SerializedName(com.mihoyo.platform.account.sdk.utils.DeviceUtils.DEVICE_ID_KEY)
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String deviceId;

    @com.google.gson.annotations.SerializedName("device_model")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String deviceModel;

    @com.google.gson.annotations.SerializedName("device_name")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String deviceName;

    @com.google.gson.annotations.SerializedName("game_biz")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String gameBiz;

    @com.google.gson.annotations.SerializedName("sdk_env")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String sdkEnv;

    @com.google.gson.annotations.SerializedName("sdk_version")
    @D60.m
    @com.google.gson.annotations.Expose
    private final java.lang.String sdkVersion;

    @com.google.gson.annotations.SerializedName("sys_version")
    @D60.m
    @com.google.gson.annotations.Expose
    private java.lang.String sysVersion;

    @com.google.gson.annotations.SerializedName("tk_code")
    @com.google.gson.annotations.Expose
    private int tkCode;

    @com.google.gson.annotations.SerializedName("tk_message")
    @D60.l
    @com.google.gson.annotations.Expose
    private java.lang.String tkMessage = "";

    @com.google.gson.annotations.SerializedName("tk_time")
    @D60.m
    @com.google.gson.annotations.Expose
    private java.lang.String tkTime = com.mihoyo.platform.h5log.sdk.EntitiesKt.mRecordLogTimeDataFormat.format(new java.util.Date());

    @com.google.gson.annotations.SerializedName("tk_timestamp")
    @D60.m
    @com.google.gson.annotations.Expose
    private java.lang.Long tkTimeStamp = java.lang.Long.valueOf(new java.util.Date().getTime());

    public SingleDataEntity(@D60.m com.mihoyo.platform.h5log.sdk.BaseParams baseParams) {
        this.clientType = baseParams != null ? baseParams.getClientType() : null;
        this.sysVersion = baseParams != null ? baseParams.getSysVersion() : null;
        this.deviceId = baseParams != null ? baseParams.getDeviceId() : null;
        this.deviceFp = baseParams != null ? baseParams.getDeviceFp() : null;
        this.deviceModel = baseParams != null ? baseParams.getDeviceModel() : null;
        this.deviceName = baseParams != null ? baseParams.getDeviceName() : null;
        this.bundleId = baseParams != null ? baseParams.getPackageName() : null;
        this.appId = baseParams != null ? baseParams.getAppId() : null;
        this.appVersion = baseParams != null ? baseParams.getAppVersion() : null;
        this.gameBiz = baseParams != null ? baseParams.getGameBiz() : null;
        this.sdkEnv = baseParams != null ? baseParams.getSdkEnv() : null;
        this.sdkVersion = baseParams != null ? baseParams.getSdkVersion() : null;
    }

    @D60.m
    public final java.lang.String getAppId() {
        return this.appId;
    }

    @D60.m
    public final java.lang.String getAppVersion() {
        return this.appVersion;
    }

    @D60.m
    public final java.lang.String getBundleId() {
        return this.bundleId;
    }

    @D60.m
    public final java.lang.String getClientType() {
        return this.clientType;
    }

    @D60.m
    public final java.lang.String getDeviceFp() {
        return this.deviceFp;
    }

    @D60.m
    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    @D60.m
    public final java.lang.String getDeviceModel() {
        return this.deviceModel;
    }

    @D60.m
    public final java.lang.String getDeviceName() {
        return this.deviceName;
    }

    @D60.m
    public final java.lang.String getGameBiz() {
        return this.gameBiz;
    }

    @D60.m
    public final java.lang.String getSdkEnv() {
        return this.sdkEnv;
    }

    @D60.m
    public final java.lang.String getSdkVersion() {
        return this.sdkVersion;
    }

    @D60.m
    public final java.lang.String getSysVersion() {
        return this.sysVersion;
    }

    public final int getTkCode() {
        return this.tkCode;
    }

    @D60.l
    public final java.lang.String getTkMessage() {
        return this.tkMessage;
    }

    @D60.m
    public final java.lang.String getTkTime() {
        return this.tkTime;
    }

    @D60.m
    public final java.lang.Long getTkTimeStamp() {
        return this.tkTimeStamp;
    }

    public final void setClientType(@D60.m java.lang.String str) {
        this.clientType = str;
    }

    public final void setSysVersion(@D60.m java.lang.String str) {
        this.sysVersion = str;
    }

    public final void setTkCode(int i) {
        this.tkCode = i;
    }

    public final void setTkMessage(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.tkMessage = str;
    }

    public final void setTkTime(@D60.m java.lang.String str) {
        this.tkTime = str;
    }

    public final void setTkTimeStamp(@D60.m java.lang.Long l) {
        this.tkTimeStamp = l;
    }

    @D60.l
    public final java.lang.String toJson(@D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map) throws org.json.JSONException {
        org.json.JSONObject jSONObject = new org.json.JSONObject(com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(this));
        if (map != null) {
            for (java.util.Map.Entry<java.lang.String, ? extends java.lang.Object> entry : map.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        java.lang.String string = jSONObject.toString();
        kotlin.jvm.internal.K.o(string, "jsonObject.toString()");
        return string;
    }
}
