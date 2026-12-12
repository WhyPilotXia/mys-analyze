package com.mihoyo.platform.account.sdk.report;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReportEntity {
    private long applicationId;

    @D60.m
    private com.mihoyo.platform.account.sdk.report.UploadContent uploadContent;

    @D60.l
    private java.lang.String applicationName = "";

    @D60.l
    private java.lang.String msgId = "";

    @D60.l
    private java.lang.String eventTime = java.lang.String.valueOf(java.lang.System.currentTimeMillis() / 1000);
    private final int eventId = com.mihoyo.platform.account.sdk.report.ReportEntityKt.EVENT_ID;

    @D60.l
    private final java.lang.String eventName = com.mihoyo.platform.account.sdk.report.ReportEntityKt.EVENT_NAME;

    public final long getApplicationId() {
        return this.applicationId;
    }

    @D60.l
    public final java.lang.String getApplicationName() {
        return this.applicationName;
    }

    public final int getEventId() {
        return this.eventId;
    }

    @D60.l
    public final java.lang.String getEventName() {
        return this.eventName;
    }

    @D60.l
    public final java.lang.String getEventTime() {
        return this.eventTime;
    }

    @D60.l
    public final java.lang.String getMsgId() {
        return this.msgId;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.report.UploadContent getUploadContent() {
        return this.uploadContent;
    }

    public final void setApplicationId(long j) {
        this.applicationId = j;
    }

    public final void setApplicationName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.applicationName = str;
    }

    public final void setEventTime(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.eventTime = str;
    }

    public final void setMsgId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.msgId = str;
    }

    public final void setUploadContent(@D60.m com.mihoyo.platform.account.sdk.report.UploadContent uploadContent) {
        this.uploadContent = uploadContent;
    }

    @D60.l
    public java.lang.String toString() {
        return "ReportEntity(applicationId=" + this.applicationId + ", applicationName='" + this.applicationName + "', msgId='" + this.msgId + "', eventTime='" + this.eventTime + "', eventId=" + this.eventId + ", eventName='" + this.eventName + "', uploadContent=" + this.uploadContent + ')';
    }
}
