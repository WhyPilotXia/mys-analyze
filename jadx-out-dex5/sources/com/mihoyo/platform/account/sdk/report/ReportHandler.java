package com.mihoyo.platform.account.sdk.report;

@kotlin.jvm.internal.r0({"SMAP\nReportHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportHandler.kt\ncom/mihoyo/platform/account/sdk/report/ReportHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReportHandler {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.report.ReportHandler INSTANCE = new com.mihoyo.platform.account.sdk.report.ReportHandler();

    @D60.l
    private static final com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity baseInfo = new com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity();

    public static final class InfoEntity {
        private long applicationId;

        @D60.l
        private java.lang.String applicationName = "";

        @D60.l
        private java.lang.String clientVersion = "";

        public final void copy(@D60.m com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity infoEntity) {
            java.lang.String str;
            java.lang.String str2;
            if ((infoEntity != null ? java.lang.Long.valueOf(infoEntity.applicationId) : null) != null) {
                this.applicationId = infoEntity.applicationId;
            }
            java.lang.String str3 = "";
            if (!android.text.TextUtils.isEmpty(infoEntity != null ? infoEntity.applicationName : null)) {
                if (infoEntity == null || (str2 = infoEntity.applicationName) == null) {
                    str2 = "";
                }
                this.applicationName = str2;
            }
            if (android.text.TextUtils.isEmpty(infoEntity != null ? infoEntity.clientVersion : null)) {
                return;
            }
            if (infoEntity != null && (str = infoEntity.clientVersion) != null) {
                str3 = str;
            }
            this.clientVersion = str3;
        }

        public final long getApplicationId() {
            return this.applicationId;
        }

        @D60.l
        public final java.lang.String getApplicationName() {
            return this.applicationName;
        }

        @D60.l
        public final java.lang.String getClientVersion() {
            return this.clientVersion;
        }

        public final void setApplicationId(long j) {
            this.applicationId = j;
        }

        public final void setApplicationName(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "<set-?>");
            this.applicationName = str;
        }

        public final void setClientVersion(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "<set-?>");
            this.clientVersion = str;
        }
    }

    public static final class PorteReportEntity {

        @com.google.gson.annotations.SerializedName("event_id")
        @com.google.gson.annotations.Expose
        private int eventId = -1;

        @com.google.gson.annotations.SerializedName("event_name")
        @D60.l
        @com.google.gson.annotations.Expose
        private java.lang.String eventName = "";

        @com.google.gson.annotations.SerializedName("c_body")
        @D60.l
        @com.google.gson.annotations.Expose
        private java.lang.String cBody = "";

        @D60.l
        public final java.lang.String getCBody() {
            return this.cBody;
        }

        public final int getEventId() {
            return this.eventId;
        }

        @D60.l
        public final java.lang.String getEventName() {
            return this.eventName;
        }

        public final boolean isNotEmpty() {
            if (this.eventId != -1) {
                com.mihoyo.platform.account.sdk.report.ReportHandler reportHandler = com.mihoyo.platform.account.sdk.report.ReportHandler.INSTANCE;
                if (((int) reportHandler.getBaseInfo().getApplicationId()) != 0 && !android.text.TextUtils.isEmpty(this.eventName) && !android.text.TextUtils.isEmpty(reportHandler.getBaseInfo().getApplicationName())) {
                    return true;
                }
            }
            return false;
        }

        public final void setCBody(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "<set-?>");
            this.cBody = str;
        }

        public final void setEventId(int i) {
            this.eventId = i;
        }

        public final void setEventName(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "<set-?>");
            this.eventName = str;
        }
    }

    private ReportHandler() {
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity getBaseInfo() {
        return baseInfo;
    }

    public final void reportEvent(@D60.m java.lang.String str) {
        java.lang.String operatorType;
        java.lang.String aid;
        java.lang.String mid;
        if (android.text.TextUtils.isEmpty(str)) {
            return;
        }
        com.mihoyo.platform.utilities.JsonHelper jsonHelper = com.mihoyo.platform.utilities.JsonHelper.INSTANCE;
        com.mihoyo.platform.account.sdk.report.ReportHandler.PorteReportEntity porteReportEntity = (com.mihoyo.platform.account.sdk.report.ReportHandler.PorteReportEntity) jsonHelper.fromJSON(str, com.mihoyo.platform.account.sdk.report.ReportHandler.PorteReportEntity.class);
        if (porteReportEntity == null || !porteReportEntity.isNotEmpty()) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError("report action error ,the params is empty");
            return;
        }
        com.mihoyo.platform.account.sdk.report.ReportEntity reportEntity = new com.mihoyo.platform.account.sdk.report.ReportEntity();
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() / 1000;
        reportEntity.setEventTime(java.lang.String.valueOf(jCurrentTimeMillis));
        com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity infoEntity = baseInfo;
        reportEntity.setApplicationId(infoEntity.getApplicationId());
        reportEntity.setApplicationName(infoEntity.getApplicationName());
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        sb.append(porteInfo.getDeviceID());
        sb.append('_');
        sb.append(java.util.UUID.randomUUID());
        reportEntity.setMsgId(sb.toString());
        com.mihoyo.platform.account.sdk.report.UploadContent uploadContent = new com.mihoyo.platform.account.sdk.report.UploadContent();
        com.mihoyo.platform.account.sdk.report.DeviceInfo deviceInfo = new com.mihoyo.platform.account.sdk.report.DeviceInfo();
        deviceInfo.setClientType(porteInfo.getClientType());
        deviceInfo.setDeviceId(porteInfo.getDeviceID());
        deviceInfo.setSourceDeviceId(porteInfo.getSourceDeviceID());
        deviceInfo.setDeviceFp(com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.getDeviceFp());
        deviceInfo.setDeviceName(porteInfo.getDeviceName());
        deviceInfo.setPlatform(kotlin.jvm.internal.K.g(deviceInfo.getClientType(), "28") ? "douyin_android" : kotlin.jvm.internal.K.g(deviceInfo.getClientType(), "27") ? "douyin_ios" : "android");
        com.mihoyo.platform.utilities.XDeviceUtils xDeviceUtils = com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE;
        deviceInfo.setDeviceModel(xDeviceUtils.getDeviceModel());
        deviceInfo.setBundleId(porteInfo.getPackageName());
        java.lang.String str2 = "";
        deviceInfo.setRegisterCPS("");
        deviceInfo.setIp("");
        deviceInfo.setCps("");
        android.content.Context applicationContext = porteInfo.getApplicationContext();
        if (applicationContext == null || (operatorType = xDeviceUtils.getOperatorType(applicationContext)) == null) {
            operatorType = "unknown";
        }
        deviceInfo.setIsp(operatorType);
        deviceInfo.setSciX(porteInfo.getSciX());
        deviceInfo.setSciY(porteInfo.getSciY());
        deviceInfo.setSystemInfo(porteInfo.getDeviceOs());
        uploadContent.setDeviceInfo(deviceInfo);
        com.mihoyo.platform.account.sdk.report.UserInfo userInfo = new com.mihoyo.platform.account.sdk.report.UserInfo();
        userInfo.setAccountType(1);
        userInfo.setUserId(0);
        com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE;
        com.mihoyo.platform.account.sdk.bean.Account currentAccount = porteAccountManager.getCurrentAccount();
        if (currentAccount == null || (aid = currentAccount.getAid()) == null) {
            aid = "";
        }
        userInfo.setAccountId(aid);
        com.mihoyo.platform.account.sdk.bean.Account currentAccount2 = porteAccountManager.getCurrentAccount();
        if (currentAccount2 != null && (mid = currentAccount2.getMid()) != null) {
            str2 = mid;
        }
        userInfo.setMid(str2);
        userInfo.setChannelId(0);
        uploadContent.setUserInfo(userInfo);
        com.mihoyo.platform.account.sdk.report.VersionInfo versionInfo = new com.mihoyo.platform.account.sdk.report.VersionInfo();
        versionInfo.setClientVersion(porteInfo.getAppVersion());
        versionInfo.setSdkVersion("2.44.0");
        versionInfo.setLogVersion("1.1.0");
        uploadContent.setVersionInfo(versionInfo);
        com.mihoyo.platform.account.sdk.report.LogInfo logInfo = new com.mihoyo.platform.account.sdk.report.LogInfo();
        logInfo.setActionId(porteReportEntity.getEventId());
        logInfo.setActionName(porteReportEntity.getEventName());
        logInfo.setCBody(porteReportEntity.getCBody());
        logInfo.setLogTime(java.lang.String.valueOf(jCurrentTimeMillis));
        uploadContent.setLogInfo(logInfo);
        reportEntity.setUploadContent(uploadContent);
        com.mihoyo.platform.account.sdk.report.PersistenceWorker.INSTANCE.recordEvent(jsonHelper.toJSONString(reportEntity));
        com.mihoyo.platform.account.sdk.report.ReportWorker.INSTANCE.start();
    }

    public final void setInfo(@D60.m java.lang.String str) {
        baseInfo.copy((com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(str, com.mihoyo.platform.account.sdk.report.ReportHandler.InfoEntity.class));
    }
}
