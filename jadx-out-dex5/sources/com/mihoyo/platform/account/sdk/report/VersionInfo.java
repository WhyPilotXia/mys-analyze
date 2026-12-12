package com.mihoyo.platform.account.sdk.report;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VersionInfo {

    @D60.l
    private java.lang.String clientVersion = "";

    @D60.l
    private java.lang.String sdkVersion = "";

    @D60.l
    private java.lang.String logVersion = "";

    @D60.l
    public final java.lang.String getClientVersion() {
        return this.clientVersion;
    }

    @D60.l
    public final java.lang.String getLogVersion() {
        return this.logVersion;
    }

    @D60.l
    public final java.lang.String getSdkVersion() {
        return this.sdkVersion;
    }

    public final void setClientVersion(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.clientVersion = str;
    }

    public final void setLogVersion(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.logVersion = str;
    }

    public final void setSdkVersion(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.sdkVersion = str;
    }
}
