package ws;

@kotlin.jvm.internal.r0({"SMAP\nPublishPostMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishPostMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/PublishPostMethodImpl\n+ 2 JSJsonParamsBean.kt\ncom/mihoyo/sora/web/core/bean/JSJsonParamsBean$Companion\n*L\n1#1,91:1\n26#2,2:92\n*S KotlinDebug\n*F\n+ 1 PublishPostMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/PublishPostMethodImpl\n*L\n34#1:92,2\n*E\n"})
/* renamed from: ws.u0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1840u0 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.V};

    /* renamed from: ws.u0$a */
    public static final class a extends com.mihoyo.gson.reflect.a<com.mihoyo.sora.web.core.bean.JSJsonParamsBean<com.mihoyo.hyperion.utils.BridgeUtils.Data>> {
    }

    /* renamed from: ws.u0$b */
    public static final class b implements com.mihoyo.hyperion.utils.share.ShareFlow.WebCallback {
        public void cancel() {
        }

        public void result(com.mihoyo.hyperion.kit.share.Share.b bVar, boolean z) {
            kotlin.jvm.internal.K.p(bVar, "platform");
        }
    }

    public static final Ky.N0 t(com.mihoyo.commlib.views.GlobalLoadingView globalLoadingView, ws.C1840u0 c1840u0, yu.h hVar, com.mihoyo.sora.web.core.bean.JSJsonParamsBean jSJsonParamsBean, int i, boolean z) {
        globalLoadingView.c();
        c1840u0.g(hVar.hostWebView(), jSJsonParamsBean.getCallback(), new com.mihoyo.hyperion.web2.bean.JsCallbackBean(z ? 0 : -1, null, null, 6, null));
        if (!z) {
            com.mihoyo.hyperion.utils.share.ShareHelper.INSTANCE.cleanFlow(i);
        }
        return Ky.N0.a;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void c(@D60.l final yu.h hVar, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(str, ht.c.e);
        super.c(hVar, str);
        com.mihoyo.sora.web.core.bean.JSJsonParamsBean.Companion companion = com.mihoyo.sora.web.core.bean.JSJsonParamsBean.Companion;
        au.d dVarA = au.a.a.a();
        java.lang.reflect.Type type = new ws.C1840u0.a().getType();
        kotlin.jvm.internal.K.o(type, "object : TypeToken<T>() {}.type");
        final com.mihoyo.sora.web.core.bean.JSJsonParamsBean jSJsonParamsBean = (com.mihoyo.sora.web.core.bean.JSJsonParamsBean) dVarA.fromJson(str, type);
        if (Qq.e.a.Q()) {
            com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(com.mihoyo.hyperion.R.string.O3);
            g(hVar.hostWebView(), jSJsonParamsBean.getCallback(), new com.mihoyo.hyperion.web2.bean.JsCallbackBean(-1, null, null, 6, null));
            return;
        }
        com.mihoyo.hyperion.utils.BridgeUtils.Data data = (com.mihoyo.hyperion.utils.BridgeUtils.Data) jSJsonParamsBean.getPayload();
        if (data == null) {
            g(hVar.hostWebView(), jSJsonParamsBean.getCallback(), new com.mihoyo.hyperion.web2.bean.JsCallbackBean(-1, null, null, 6, null));
            return;
        }
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        androidx.appcompat.app.AppCompatActivity appCompatActivity = appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        final com.mihoyo.commlib.views.GlobalLoadingView globalLoadingView = new com.mihoyo.commlib.views.GlobalLoadingView(appCompatActivity, false, true, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        globalLoadingView.g();
        com.mihoyo.hyperion.utils.share.ShareFlow shareFlow = new com.mihoyo.hyperion.utils.share.ShareFlow("", new ws.C1840u0.b(), (com.mihoyo.hyperion.utils.share.ShareFlow.General) null, com.mihoyo.hyperion.utils.BridgeUtils.INSTANCE.getSharePost(data), (com.mihoyo.hyperion.utils.share.ShareFlow.Comment) null, (com.mihoyo.hyperion.utils.share.ShareFlow.Forward) null, (com.mihoyo.hyperion.utils.share.ShareFlow.VillaRoom) null, new com.mihoyo.hyperion.utils.share.ShareFlow.PublishConfig(true));
        final int iAddFlow = com.mihoyo.hyperion.utils.share.ShareHelper.INSTANCE.addFlow(shareFlow);
        shareFlow.shareToPost(appCompatActivity, new kotlin.jvm.functions.Function1() { // from class: ws.t0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1840u0.t(globalLoadingView, this, hVar, jSJsonParamsBean, iAddFlow, ((java.lang.Boolean) obj).booleanValue());
            }
        });
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public boolean q() {
        return true;
    }
}
