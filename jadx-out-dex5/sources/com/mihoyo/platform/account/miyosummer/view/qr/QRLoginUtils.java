package com.mihoyo.platform.account.miyosummer.view.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class QRLoginUtils {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.qr.QRLoginUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.view.qr.QRLoginUtils();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.account.sdk.PorteEnv.values().length];
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRODUCT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.SANDBOX.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.DEV.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.UE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PTS.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QRLoginUtils() {
    }

    private final java.lang.String getPandaUrl(com.mihoyo.platform.account.sdk.PorteEnv porteEnv, java.lang.String str) {
        java.lang.String str2;
        java.lang.String strSubstring = str.substring(0, JA.P.J3(str, "_", 0, false, 6, (java.lang.Object) null));
        kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        switch (com.mihoyo.platform.account.miyosummer.view.qr.QRLoginUtils.WhenMappings.$EnumSwitchMapping$0[porteEnv.ordinal()]) {
            case 1:
                if (!Ny.z0.u(new java.lang.String[]{"bh2_cn", "bh3_cn", "nxx_cn"}).contains(str)) {
                    str2 = "https://" + strSubstring + "-sdk.mihoyo.com";
                    break;
                } else {
                    str2 = "https://api-sdk.mihoyo.com";
                    break;
                }
            case 2:
                if (!Ny.z0.u(new java.lang.String[]{"bh2_cn", "bh3_cn", "nxx_cn", "hk4e_cn", "hkrpg_cn", "nap_cn"}).contains(str)) {
                    str2 = "https://" + strSubstring + "-sdk-pre.mihoyo.com";
                    break;
                } else {
                    str2 = "https://preapi-takumi.mihoyo.com";
                    break;
                }
            case 3:
                str2 = com.mihoyo.platform.account.sdk.constant.SDKHost.LOGIN_BASE_URL_SANDBOX;
                break;
            case 4:
            case 5:
                str2 = com.mihoyo.platform.account.sdk.constant.SDKHost.LOGIN_BASE_URL_DEV;
                break;
            case 6:
                str2 = "https://ptsapi-takumi.mihoyo.com";
                break;
            default:
                str2 = "";
                break;
        }
        return str2 + '/' + str + "/combo/panda/qrcode/scan";
    }

    private final void initPandaQRHost(java.lang.String str) {
        android.net.Uri uri;
        try {
            uri = android.net.Uri.parse(str);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            uri = null;
        }
        java.lang.String queryParameter = uri != null ? uri.getQueryParameter("biz_key") : null;
        if (queryParameter == null || queryParameter.length() == 0) {
            return;
        }
        com.mihoyo.platform.account.sdk.login.qr.PorteQRLoginManager.INSTANCE.initPandaQRUrl(getPandaUrl(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getEnv(), queryParameter));
    }

    public final void confirmQRLoginUI(@D60.l final android.content.Context context, @D60.l java.lang.String str, @D60.m final com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "url");
        initPandaQRHost(str);
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.fetchQRStatus(str, new com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.QRLoginUtils.confirmQRLoginUI.1
            @Override // com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback
            public void onFailed(int i, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.sdk.callback.IQRLoginCallback iQRLoginCallback2 = iQRLoginCallback;
                if (iQRLoginCallback2 != null) {
                    iQRLoginCallback2.onFailed(i, str2);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IFetchQRStatusCallback
            public void onSuccess(@D60.l java.lang.String str2, @D60.l com.mihoyo.platform.account.sdk.login.qr.ScanQRLoginEntity scanQRLoginEntity) {
                kotlin.jvm.internal.K.p(str2, "retUrl");
                kotlin.jvm.internal.K.p(scanQRLoginEntity, "response");
                com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.Companion.open$mys_release(context, str2, scanQRLoginEntity, iQRLoginCallback);
            }
        });
    }
}
