package com.mihoyo.hyperion.web2;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CustomServiceLogUploadJob {

    @D60.l
    public static final com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.a d = new com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.a(null);
    public static final int e = 8;

    @D60.l
    public static final java.lang.String f = "uploadLog";
    public boolean a;

    @D60.m
    public java.lang.Runnable b;

    @D60.m
    public com.mihoyo.sora.web.core.WebViewContainer c;

    @x0.v(parameters = 1)
    @androidx.annotation.Keep
    public static final class CustomerServiceWebViewInterface {
        public static final int $stable = 0;

        @android.webkit.JavascriptInterface
        public final void onButtonClick() {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.f, "uid: " + Qq.e.a.B() + org.slf4j.helpers.c.f + Re.l0.a.q());
            com.mihoyo.hyperion.utils.mlog.report.MLogReporter.INSTANCE.uploadNow(false);
        }
    }

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@D60.m com.mihoyo.sora.web.core.WebViewContainer webViewContainer) {
            try {
                if (!com.mihoyo.hyperion.manager.AppConfig.get().isCustomerServiceLogEnable()) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.f, "tryAddBridge isCustomerServiceLogEnable is false, return");
                } else if (webViewContainer != null) {
                    webViewContainer.addJavascriptInterface(new com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.CustomerServiceWebViewInterface(), "Android");
                }
            } catch (java.lang.Exception e) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("CustomServiceLogUploadJob", "tryAddBridge error: " + e.getMessage());
            }
        }

        public a() {
        }
    }

    public static final void d(com.mihoyo.sora.web.core.WebViewContainer webViewContainer) {
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        boolean z = webViewContainer == null;
        logUtils.i(f, "runnable: " + z + " className: " + com.mihoyo.hyperion.manager.AppConfig.get().getCustomerServiceLogBtnClassName());
        java.lang.String customerServiceLogBtnClassName = com.mihoyo.hyperion.manager.AppConfig.get().getCustomerServiceLogBtnClassName();
        if (customerServiceLogBtnClassName.length() == 0) {
            customerServiceLogBtnClassName = "channel-main__submit";
        }
        if (webViewContainer == null) {
            return;
        }
        webViewContainer.evaluateJavascript(JA.D.v("\n                        javascript:(function() {\n                        try {\n                            const buttonList = document.getElementsByClassName('" + customerServiceLogBtnClassName + "') || [];\n                            if (buttonList.length === 0) {\n                                return;\n                            }\n                             const __submit_button = buttonList[0];\n                             if (__submit_button !== undefined) {\n                                 __submit_button.addEventListener(\"click\", () => {\n                                    Android.onButtonClick();\n                                 });\n                             }\n                        } catch (e) {\n                        }\n                        \n                        })();\n                    "), new kotlin.jvm.functions.Function1() { // from class: qs.c
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.e((java.lang.String) obj);
            }
        });
    }

    public static final Ky.N0 e(java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<unused var>");
        return Ky.N0.a;
    }

    public final void c(@D60.m java.lang.String str, @D60.m final com.mihoyo.sora.web.core.WebViewContainer webViewContainer) {
        if (!com.mihoyo.hyperion.manager.AppConfig.get().isCustomerServiceLogEnable()) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(f, "checkCustomerServiceLogUpload isCustomerServiceLogEnable is false, return");
            return;
        }
        if (this.a || str == null || str.length() == 0) {
            return;
        }
        if (JA.P.n3(str, "/csc-custom-channel-fe", false, 2, (java.lang.Object) null) && JA.P.n3(str, "game_biz=bbs_cn", false, 2, (java.lang.Object) null)) {
            if (this.c == null) {
                this.c = webViewContainer;
            }
            if (this.b == null) {
                this.b = new java.lang.Runnable() { // from class: qs.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.d(webViewContainer);
                    }
                };
            }
            try {
                Ky.e0.a aVar = Ky.e0.b;
                Ky.e0.b(webViewContainer != null ? java.lang.Boolean.valueOf(webViewContainer.postDelayed(this.b, com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.i)) : null);
            } catch (java.lang.Throwable th) {
                Ky.e0.a aVar2 = Ky.e0.b;
                Ky.e0.b(Ky.f0.a(th));
            }
            this.a = true;
        }
    }

    @D60.m
    public final com.mihoyo.sora.web.core.WebViewContainer f() {
        return this.c;
    }

    @D60.m
    public final java.lang.Runnable g() {
        return this.b;
    }

    public final boolean h() {
        return this.a;
    }

    public final void i() {
        try {
            Ky.e0.a aVar = Ky.e0.b;
            com.mihoyo.sora.web.core.WebViewContainer webViewContainer = this.c;
            if (webViewContainer != null) {
                webViewContainer.removeCallbacks(this.b);
            }
            this.c = null;
            Ky.e0.b(Ky.N0.a);
        } catch (java.lang.Throwable th) {
            Ky.e0.a aVar2 = Ky.e0.b;
            Ky.e0.b(Ky.f0.a(th));
        }
    }

    public final void j(boolean z) {
        this.a = z;
    }

    public final void k(@D60.m com.mihoyo.sora.web.core.WebViewContainer webViewContainer) {
        this.c = webViewContainer;
    }

    public final void l(@D60.m java.lang.Runnable runnable) {
        this.b = runnable;
    }
}
