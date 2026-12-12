package com.mihoyo.platform.account.sdk.report;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LogInfo {
    private int actionId;

    @D60.l
    private java.lang.String actionName = "";

    @D60.l
    private java.lang.String logTime = java.lang.String.valueOf(java.lang.System.currentTimeMillis() / 1000);

    @D60.l
    private java.lang.String cBody = "";

    public final int getActionId() {
        return this.actionId;
    }

    @D60.l
    public final java.lang.String getActionName() {
        return this.actionName;
    }

    @D60.l
    public final java.lang.String getCBody() {
        return this.cBody;
    }

    @D60.l
    public final java.lang.String getLogTime() {
        return this.logTime;
    }

    public final void setActionId(int i) {
        this.actionId = i;
    }

    public final void setActionName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.actionName = str;
    }

    public final void setCBody(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.cBody = str;
    }

    public final void setLogTime(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.logTime = str;
    }
}
