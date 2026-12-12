package com.mihoyo.platform.account.miyosummer.report;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MysReportUtils {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.report.MysReportUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.report.MysReportUtils();

    /* renamed from: com.mihoyo.platform.account.miyosummer.report.MysReportUtils$registerReportTracing$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> {
        public static final com.mihoyo.platform.account.miyosummer.report.MysReportUtils.AnonymousClass1 INSTANCE = new com.mihoyo.platform.account.miyosummer.report.MysReportUtils.AnonymousClass1();

        public AnonymousClass1() {
            super(7);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5, java.lang.Object obj6, java.lang.Object obj7) {
            invoke(((java.lang.Number) obj).intValue(), ((java.lang.Number) obj2).intValue(), (java.lang.Integer) obj3, (java.lang.Integer) obj4, (java.lang.Integer) obj5, (java.lang.String) obj6, (java.util.HashMap<java.lang.String, java.lang.Object>) obj7);
            return Ky.N0.a;
        }

        public final void invoke(int i, int i2, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2, @D60.m java.lang.Integer num3, @D60.m java.lang.String str, @D60.m java.util.HashMap<java.lang.String, java.lang.Object> map) {
            if (i == com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_SMS_LOGIN.getActionId()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, i, "smsLogin", null, i2, null, null, null, null, N20.h.k, null);
                return;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_PWD_LOGIN.getActionId()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, i, "pwdLogin", null, i2, null, null, null, null, N20.h.k, null);
                return;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_ONEKEY_LOGIN.getActionId()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, i, "oneKeyLogin", num, i2, null, num3, str, map, 16, null);
                return;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_QR_LOGIN.getActionId()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, i, "QRCodeLogin", null, i2, null, null, null, map, 116, null);
                return;
            }
            if (i == com.mihoyo.platform.account.sdk.constant.PorteActionType.AUTH_LOGIN.getActionId()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, i, "AuthorizeLogin", null, i2, null, null, null, map, 116, null);
            } else if (i == com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_ACCOUNT_LIST.getActionId()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, i, "accountManage", null, i2, null, null, null, map, 116, null);
            } else if (i == com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_ACCOUNT_LOCK.getActionId()) {
                com.mihoyo.platform.account.sdk.report.PorteReportUtils.reportMessage$default(com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE, i, "passportLock", null, i2, null, null, null, null, N20.h.k, null);
            }
        }
    }

    private MysReportUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void reportAccountListLogin$default(com.mihoyo.platform.account.miyosummer.report.MysReportUtils mysReportUtils, int i, java.util.HashMap map, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            map = new java.util.HashMap();
        }
        mysReportUtils.reportAccountListLogin(i, map);
    }

    public final void registerReportTracing() {
        com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.registerMysTracing(com.mihoyo.platform.account.miyosummer.report.MysReportUtils.AnonymousClass1.INSTANCE);
    }

    public final void reportAccountListLogin(int i, @D60.m java.util.HashMap<java.lang.String, java.lang.Object> map) {
        lz.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> mysTrackInvoke = com.mihoyo.platform.account.sdk.report.PorteReportUtils.INSTANCE.getMysTrackInvoke();
        if (mysTrackInvoke != null) {
            mysTrackInvoke.invoke(java.lang.Integer.valueOf(com.mihoyo.platform.account.sdk.constant.PorteActionType.MYS_ACCOUNT_LIST.getActionId()), java.lang.Integer.valueOf(i), (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, (java.lang.Object) null, map);
        }
    }
}
