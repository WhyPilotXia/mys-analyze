package com.mihoyo.platform.account.sdk.login.realperson;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealPersonTracking {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking INSTANCE = new com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking();

    private RealPersonTracking() {
    }

    public final void realPersonCallPermission() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 2, null, null, 4, null);
    }

    public final void realPersonCallPermissionFailed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 3, 2, null, 4, null);
    }

    public final void realPersonCallPermissionSucceed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 3, 1, null, 4, null);
    }

    public final void realPersonCallRPSDK() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 4, null, null, 4, null);
    }

    public final void realPersonFailed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 6, 2, null, 4, null);
    }

    public final void realPersonRPVerifyFailed(@D60.m java.lang.String str) {
        java.util.HashMap<java.lang.String, java.lang.Object> map = new java.util.HashMap<>();
        if (str == null) {
            str = "";
        }
        map.put("AliCode", str);
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.reportRealPerson(5, 2, map);
    }

    public final void realPersonRPVerifySucceed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 5, 1, null, 4, null);
    }

    public final void realPersonStart() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 1, null, null, 4, null);
    }

    public final void realPersonSucceed() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportRealPerson$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, 6, 1, null, 4, null);
    }
}
