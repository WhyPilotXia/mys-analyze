package com.mihoyo.platform.account.sdk.jiyan;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JiyanUtils {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.jiyan.JiyanUtils INSTANCE = new com.mihoyo.platform.account.sdk.jiyan.JiyanUtils();

    @D60.m
    private static com.mihoyo.platform.account.sdk.ui.IPorteGeeVerifyEventListener listener;
    private static long startTimeStamp;

    public interface GeeTestCallback {
        void onClosed();

        void onFailed(int i, @D60.l java.lang.String str);

        void onSuccess(@D60.l java.lang.String str);
    }

    public interface GeeVerifyCallback {

        public static final class DefaultImpls {
            public static /* synthetic */ void onSuccess$default(com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback geeVerifyCallback, java.lang.String str, int i, java.lang.Object obj) {
                if (obj != null) {
                    throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
                }
                if ((i & 1) != 0) {
                    str = "";
                }
                geeVerifyCallback.onSuccess(str);
            }
        }

        void onCancel();

        void onFailed(int i, @D60.l java.lang.String str);

        void onSuccess(@D60.m java.lang.String str);
    }

    static {
        java.lang.String version;
        java.lang.String str = "";
        try {
            version = com.geetest.sdk.GT3GeetestUtils.getVersion();
            kotlin.jvm.internal.K.o(version, "getVersion()");
            try {
                java.lang.String version2 = com.geetest.captcha.GTCaptcha4Client.getVersion();
                kotlin.jvm.internal.K.o(version2, "getVersion()");
                str = version2;
            } catch (java.lang.Throwable unused) {
            }
        } catch (java.lang.Throwable unused2) {
            version = "";
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("jiyan", "init", Ny.o0.M(new Ky.V[]{Ky.r0.a("gt3_version", version), Ky.r0.a("gt4_version", str)}));
    }

    private JiyanUtils() {
    }

    private final void startGeeTest(android.app.Activity activity, final com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity geeVerifyEntity, final com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback geeTestCallback) throws org.json.JSONException {
        if (geeVerifyEntity.useV4()) {
            startGeeTestV4(activity, geeVerifyEntity, geeTestCallback);
            return;
        }
        final com.geetest.sdk.GT3GeetestUtils gT3GeetestUtils = new com.geetest.sdk.GT3GeetestUtils(activity);
        final com.geetest.sdk.GT3ConfigBean gT3ConfigBean = new com.geetest.sdk.GT3ConfigBean();
        gT3ConfigBean.setPattern(1);
        gT3ConfigBean.setCanceledOnTouchOutside(false);
        gT3ConfigBean.setLang((java.lang.String) null);
        gT3ConfigBean.setTimeout(10000);
        gT3ConfigBean.setWebviewTimeout(10000);
        gT3ConfigBean.setGt3ServiceNode(com.geetest.sdk.utils.GT3ServiceNode.NODE_IPV6);
        gT3ConfigBean.setListener(new com.geetest.sdk.GT3Listener() { // from class: com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.startGeeTest.1
            public void actionAfterDialogShow(@D60.l android.app.Dialog dialog) {
                kotlin.jvm.internal.K.p(dialog, "dialog");
                android.view.Window window = dialog.getWindow();
                android.view.View decorView = window != null ? window.getDecorView() : null;
                if (decorView != null) {
                    decorView.setSystemUiVisibility(5894);
                }
                android.view.Window window2 = dialog.getWindow();
                if (window2 != null) {
                    window2.clearFlags(8);
                }
                android.view.Window window3 = dialog.getWindow();
                android.view.WindowManager.LayoutParams attributes = window3 != null ? window3.getAttributes() : null;
                if (attributes != null) {
                    attributes.layoutInDisplayCutoutMode = 1;
                }
                android.view.Window window4 = dialog.getWindow();
                if (window4 == null) {
                    return;
                }
                window4.setAttributes(attributes);
            }

            public void actionBeforeDialogShow(@D60.l android.app.Dialog dialog) {
                kotlin.jvm.internal.K.p(dialog, "dialog");
                android.view.Window window = dialog.getWindow();
                if (window != null) {
                    window.setFlags(8, 8);
                }
            }

            public void onButtonClick() {
                gT3ConfigBean.setApi1Json(geeVerifyEntity.dataJson());
                gT3GeetestUtils.getGeetest();
            }

            public void onClosed(int i) {
                geeTestCallback.onClosed();
            }

            public void onDialogResult(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
                gT3GeetestUtils.dismissGeetestDialog();
                gT3GeetestUtils.destory();
                geeTestCallback.onSuccess(str);
            }

            public void onFailed(@D60.l com.geetest.sdk.GT3ErrorBean gT3ErrorBean) {
                kotlin.jvm.internal.K.p(gT3ErrorBean, "gt3ErrorBean");
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils porteH5logUtils = com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE;
                java.lang.String string = gT3ErrorBean.toString();
                kotlin.jvm.internal.K.o(string, "gt3ErrorBean.toString()");
                porteH5logUtils.alarm("jiyan", (16 & 2) != 0 ? null : "gt3_verify", -1, string, (16 & 16) != 0 ? null : null);
                com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
                if (loginFlowErrorListener != null) {
                    java.lang.String string2 = gT3ErrorBean.toString();
                    kotlin.jvm.internal.K.o(string2, "gt3ErrorBean.toString()");
                    loginFlowErrorListener.onGeeTestError(string2);
                }
                geeTestCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.GEETEST_FAILED_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.GEETEST_ERR_TIP);
            }

            public void onReceiveCaptchaCode(int i) {
            }

            public void onStatistics(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, org.chromium.net.AbstractC1305s.a);
            }

            public void onSuccess(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, org.chromium.net.AbstractC1305s.a);
            }
        });
        gT3GeetestUtils.init(gT3ConfigBean);
        gT3GeetestUtils.startCustomFlow();
    }

    private final void startGeeTestV4(android.app.Activity activity, com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity geeVerifyEntity, final com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback geeTestCallback) throws org.json.JSONException {
        com.geetest.captcha.GTCaptcha4Config.Builder builder = new com.geetest.captcha.GTCaptcha4Config.Builder();
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("session_id", geeVerifyEntity.getSessionId());
        builder.setCanceledOnTouchOutside(false).setTimeOut(10000);
        builder.setParams(Ny.o0.W(new Ky.V[]{Ky.r0.a("riskType", geeVerifyEntity.riskType()), Ky.r0.a("userInfo", jSONObject.toString()), Ky.r0.a("loading", ""), Ky.r0.a("hideSuccess", java.lang.Boolean.TRUE), Ky.r0.a("bgColor", "rgba(0,0,0,0)")}));
        builder.setDialogShowListener(new com.geetest.captcha.GTCaptcha4Client.OnDialogShowListener() { // from class: com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.startGeeTestV4.1
            public void actionAfterDialogShow(@D60.m android.app.Dialog dialog) {
                android.view.Window window;
                android.view.Window window2;
                android.view.Window window3;
                android.view.View decorView = (dialog == null || (window3 = dialog.getWindow()) == null) ? null : window3.getDecorView();
                if (decorView != null) {
                    decorView.setSystemUiVisibility(5894);
                }
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    window2.clearFlags(8);
                }
                android.view.WindowManager.LayoutParams attributes = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getAttributes();
                if (attributes != null) {
                    attributes.layoutInDisplayCutoutMode = 1;
                }
                android.view.Window window4 = dialog != null ? dialog.getWindow() : null;
                if (window4 == null) {
                    return;
                }
                window4.setAttributes(attributes);
            }

            public void actionBeforeDialogShow(@D60.m android.app.Dialog dialog) {
                android.view.Window window;
                android.view.Window window2;
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    window2.setFlags(16777216, 16777216);
                }
                if (dialog == null || (window = dialog.getWindow()) == null) {
                    return;
                }
                window.setFlags(8, 8);
            }

            public void onDialogFocusChanged(@D60.m android.app.Dialog dialog, boolean z) {
            }
        });
        com.geetest.captcha.GTCaptcha4Client client = com.geetest.captcha.GTCaptcha4Client.getClient(activity);
        client.init(geeVerifyEntity.gtId(), builder.build());
        client.addOnSuccessListener(new com.geetest.captcha.GTCaptcha4Client.OnSuccessListener() { // from class: com.mihoyo.platform.account.sdk.jiyan.a
            public final void onSuccess(boolean z, java.lang.String str) {
                com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.startGeeTestV4$lambda$0(geeTestCallback, z, str);
            }
        });
        client.addOnFailureListener(new com.geetest.captcha.GTCaptcha4Client.OnFailureListener() { // from class: com.mihoyo.platform.account.sdk.jiyan.b
            public final void onFailure(java.lang.String str) {
                com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.startGeeTestV4$lambda$1(geeTestCallback, str);
            }
        });
        client.verifyWithCaptcha();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGeeTestV4$lambda$0(com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback geeTestCallback, boolean z, java.lang.String str) {
        kotlin.jvm.internal.K.p(geeTestCallback, "$callback");
        if (z) {
            if (str == null) {
                str = "";
            }
            geeTestCallback.onSuccess(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGeeTestV4$lambda$1(com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback geeTestCallback, java.lang.String str) {
        org.json.JSONObject jSONObject;
        kotlin.jvm.internal.K.p(geeTestCallback, "$callback");
        try {
            jSONObject = new org.json.JSONObject(str);
        } catch (java.lang.Exception unused) {
            jSONObject = null;
        }
        if (kotlin.jvm.internal.K.g(jSONObject != null ? jSONObject.optString(Mt.a.e, "") : null, "-14460")) {
            geeTestCallback.onClosed();
            return;
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("jiyan", (16 & 2) != 0 ? null : "gt4_verify", -1, java.lang.String.valueOf(jSONObject), (16 & 16) != 0 ? null : null);
        com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
        if (loginFlowErrorListener != null) {
            loginFlowErrorListener.onGeeTestError(java.lang.String.valueOf(jSONObject));
        }
        geeTestCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.GEETEST_FAILED_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.GEETEST_ERR_TIP);
    }

    public final void loginGeeTest(@D60.l android.app.Activity activity, @D60.m java.lang.String str, @D60.l final com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback geeVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(geeVerifyCallback, Mt.a.b);
        final kotlin.jvm.internal.k0.h hVar = new kotlin.jvm.internal.k0.h();
        try {
            hVar.a = new com.google.gson.Gson().fromJson(str, com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity.class);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
        }
        if (hVar.a != null) {
            startTimeStamp = java.lang.System.currentTimeMillis();
            startGeeTest(activity, (com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity) hVar.a, new com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback() { // from class: com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.loginGeeTest.1
                @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback
                public void onClosed() {
                    geeVerifyCallback.onCancel();
                    java.lang.String strValueOf = java.lang.String.valueOf(java.lang.System.currentTimeMillis() - com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.startTimeStamp);
                    com.mihoyo.platform.account.sdk.ui.IPorteGeeVerifyEventListener iPorteGeeVerifyEventListener = com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.listener;
                    if (iPorteGeeVerifyEventListener != null) {
                        iPorteGeeVerifyEventListener.onCancel(rs.C1539a.h, strValueOf);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback
                public void onFailed(int i, @D60.l java.lang.String str2) {
                    kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    geeVerifyCallback.onFailed(i, str2);
                    java.lang.String strValueOf = java.lang.String.valueOf(java.lang.System.currentTimeMillis() - com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.startTimeStamp);
                    com.mihoyo.platform.account.sdk.ui.IPorteGeeVerifyEventListener iPorteGeeVerifyEventListener = com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.listener;
                    if (iPorteGeeVerifyEventListener != null) {
                        iPorteGeeVerifyEventListener.onFailed(rs.C1539a.h, strValueOf);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback
                public void onSuccess(@D60.l java.lang.String str2) {
                    java.lang.String str3;
                    kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
                    try {
                        byte[] bytes = str2.getBytes(JA.g.b);
                        kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
                        str3 = ((com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity) hVar.a).getSessionId() + v40.C1658g.b + com.mihoyo.platform.utilities.CryptoExtendKt.toBase64String(bytes);
                    } catch (java.lang.Exception e2) {
                        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e2.getMessage());
                        str3 = "";
                    }
                    geeVerifyCallback.onSuccess(str3);
                    java.lang.String strValueOf = java.lang.String.valueOf(java.lang.System.currentTimeMillis() - com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.startTimeStamp);
                    com.mihoyo.platform.account.sdk.ui.IPorteGeeVerifyEventListener iPorteGeeVerifyEventListener = com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.listener;
                    if (iPorteGeeVerifyEventListener != null) {
                        iPorteGeeVerifyEventListener.onSuccess(rs.C1539a.h, strValueOf);
                    }
                }
            });
        } else {
            com.mihoyo.platform.account.sdk.callback.ILoginFlowErrorListener loginFlowErrorListener = com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.getLoginFlowErrorListener();
            if (loginFlowErrorListener != null) {
                loginFlowErrorListener.onGeeTestError("GeeTest param error");
            }
            geeVerifyCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.GEETEST_FAILED_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.GEETEST_ERR_TIP);
        }
    }

    public final void registerGeeVerifyEventListener(@D60.l com.mihoyo.platform.account.sdk.ui.IPorteGeeVerifyEventListener iPorteGeeVerifyEventListener) {
        kotlin.jvm.internal.K.p(iPorteGeeVerifyEventListener, "listener");
        listener = iPorteGeeVerifyEventListener;
    }

    public final void riskGeeTest(@D60.l android.app.Activity activity, @D60.m com.mihoyo.platform.account.sdk.entity.GeeVerifyEntity geeVerifyEntity, @D60.l final com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeVerifyCallback geeVerifyCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(geeVerifyCallback, Mt.a.b);
        if (geeVerifyEntity != null) {
            startGeeTest(activity, geeVerifyEntity, new com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback() { // from class: com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.riskGeeTest.1
                @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback
                public void onClosed() {
                    geeVerifyCallback.onCancel();
                }

                @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback
                public void onFailed(int i, @D60.l java.lang.String str) {
                    kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    geeVerifyCallback.onFailed(i, str);
                }

                @Override // com.mihoyo.platform.account.sdk.jiyan.JiyanUtils.GeeTestCallback
                public void onSuccess(@D60.l java.lang.String str) {
                    java.lang.String base64String;
                    kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
                    try {
                        byte[] bytes = str.getBytes(JA.g.b);
                        kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
                        base64String = com.mihoyo.platform.utilities.CryptoExtendKt.toBase64String(bytes);
                    } catch (java.lang.Exception e) {
                        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e.getMessage());
                        base64String = "";
                    }
                    geeVerifyCallback.onSuccess(base64String);
                }
            });
        } else {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("GeeTest param error");
            geeVerifyCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.GEETEST_FAILED_ERROR, com.mihoyo.platform.account.sdk.constant.Tips.GEETEST_ERR_TIP);
        }
    }
}
