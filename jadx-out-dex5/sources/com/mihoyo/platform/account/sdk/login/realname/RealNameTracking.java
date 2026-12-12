package com.mihoyo.platform.account.sdk.login.realname;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealNameTracking {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.realname.RealNameTracking INSTANCE = new com.mihoyo.platform.account.sdk.login.realname.RealNameTracking();

    private RealNameTracking() {
    }

    public final void realNameFailed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        porteReportUtils.reportRealName(1, 2, 2);
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(porteReportUtils, false, null, 2, null);
    }

    public final void realNameStart() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRealName(1, 1, null);
    }

    public final void realNameSucceed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRealName(1, 2, 1);
    }

    public final void rebindRealNameFailed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils porteReportUtils = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE;
        porteReportUtils.reportRealName(2, 2, 2);
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportLoginFinish$default(porteReportUtils, false, null, 2, null);
    }

    public final void rebindRealNameStart() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRealName(2, 1, null);
    }

    public final void rebindRealNameSucceed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRealName(2, 2, 1);
    }
}
