package ws;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class H0 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.j};

    public static final class a implements As.q.a {
        public final /* synthetic */ yu.i a;

        public a(yu.i iVar) {
            this.a = iVar;
        }

        @Override // As.q.a
        public void a(java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "path");
        }

        @Override // As.q.a
        public void b(android.graphics.Bitmap bitmap) {
            kotlin.jvm.internal.K.p(bitmap, "bitmap");
            this.a.a(bitmap);
        }
    }

    public static final void A(final yu.f fVar, final android.app.Activity activity, final ws.H0 h0, final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        yu.i iVar = new yu.i() { // from class: ws.F0
            public final void a(android.graphics.Bitmap bitmap) {
                ws.H0.B(activity, h0, fVar, jSParams, bitmap);
            }
        };
        if (fVar.getScreenshot(iVar)) {
            return;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("ShareMethodImpl", "长截图失败，使用默认截图方案");
        As.q.a.v(fVar, new ws.H0.a(iVar));
    }

    public static final void B(final android.app.Activity activity, final ws.H0 h0, final yu.f fVar, final com.mihoyo.hyperion.web2.bean.JSParams jSParams, final android.graphics.Bitmap bitmap) {
        kotlin.jvm.internal.K.p(bitmap, "screenshot");
        Sy.b.c(true, false, (java.lang.ClassLoader) null, (java.lang.String) null, 0, new kotlin.jvm.functions.Function0() { // from class: ws.C0
            public final java.lang.Object invoke() {
                return ws.H0.C(activity, bitmap, h0, fVar, jSParams);
            }
        }, 30, (java.lang.Object) null);
    }

    public static final Ky.N0 C(final android.app.Activity activity, android.graphics.Bitmap bitmap, final ws.H0 h0, final yu.f fVar, final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        final java.io.File fileF = com.mihoyo.hyperion.kit.share.Share.a.f(activity, bitmap);
        if (fileF != null) {
            activity.runOnUiThread(new java.lang.Runnable() { // from class: ws.G0
                @Override // java.lang.Runnable
                public final void run() {
                    ws.H0.D(this.a, fVar, jSParams, activity, fileF);
                }
            });
        }
        return Ky.N0.a;
    }

    public static final void D(ws.H0 h0, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, android.app.Activity activity, java.io.File file) {
        xs.AbstractC1873a.i(h0, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.D0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.H0.E((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
        h0.z(activity, jSParams, file);
    }

    public static final Ky.N0 E(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.getData().put("type", "screenshot");
        return Ky.N0.a;
    }

    public static final void G(androidx.appcompat.app.AppCompatActivity appCompatActivity, com.mihoyo.hyperion.kit.share.Share.ShareInfo shareInfo) {
        new com.mihoyo.hyperion.option.b(appCompatActivity, (com.mihoyo.hyperion.editor.post.bean.req.PostMoreOpVoBean) null, com.mihoyo.hyperion.kit.share.ShareInfoData.Companion.a(shareInfo), (com.mihoyo.hyperion.model.bean.vo.UserMoreOpVoBean) null, (java.util.List) null, (java.lang.String) null, (java.lang.String) null, F20.a.e, (kotlin.jvm.internal.DefaultConstructorMarker) null).show();
    }

    public final void F(android.app.Activity activity, final com.mihoyo.hyperion.kit.share.Share.ShareInfo shareInfo) {
        final androidx.appcompat.app.AppCompatActivity appCompatActivity = activity instanceof androidx.appcompat.app.AppCompatActivity ? (androidx.appcompat.app.AppCompatActivity) activity : null;
        if (appCompatActivity == null) {
            return;
        }
        appCompatActivity.runOnUiThread(new java.lang.Runnable() { // from class: ws.E0
            @Override // java.lang.Runnable
            public final void run() {
                ws.H0.G(appCompatActivity, shareInfo);
            }
        });
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        final android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity == null) {
            return;
        }
        if (kotlin.jvm.internal.K.g(jSParams.getOptPayload().getType(), "screenshot")) {
            activityHostActivity.runOnUiThread(new java.lang.Runnable() { // from class: ws.B0
                @Override // java.lang.Runnable
                public final void run() {
                    ws.H0.A(fVar, activityHostActivity, this, jSParams);
                }
            });
        } else {
            z(activityHostActivity, jSParams, null);
        }
    }

    public final void z(android.app.Activity activity, com.mihoyo.hyperion.web2.bean.JSParams jSParams, java.io.File file) {
        java.lang.String path;
        if (jSParams.getOptPayload().getContent().getPreview()) {
            com.mihoyo.hyperion.ui.SharePreviewActivity.i.f(activity, jSParams, file);
            return;
        }
        com.mihoyo.hyperion.kit.share.Share.a aVar = com.mihoyo.hyperion.kit.share.Share.a.a;
        if (file == null || (path = file.getPath()) == null) {
            path = "";
        }
        F(activity, aVar.b(activity, jSParams, path));
    }
}
