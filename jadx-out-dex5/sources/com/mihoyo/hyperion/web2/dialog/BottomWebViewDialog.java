package com.mihoyo.hyperion.web2.dialog;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nBottomWebViewDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomWebViewDialog.kt\ncom/mihoyo/hyperion/web2/dialog/BottomWebViewDialog\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n*L\n1#1,261:1\n14#2:262\n*S KotlinDebug\n*F\n+ 1 BottomWebViewDialog.kt\ncom/mihoyo/hyperion/web2/dialog/BottomWebViewDialog\n*L\n66#1:262\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BottomWebViewDialog extends com.mihoyo.hyperion.kit.villa.ui.dialog.VillaFixUnderActionBarBottomDialogFragment implements yu.e, yu.h, cu.a {

    @D60.l
    private static final java.lang.String KEY_TITLE = "key_title";

    @D60.l
    private static final java.lang.String KEY_URL = "key_url";

    @D60.m
    private ys.i webMonitor;

    @D60.l
    public static final com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.a Companion = new com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.a(null);
    public static final int $stable = 8;

    @D60.l
    private final kotlin.Lazy binding$delegate = Ky.G.c(new com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.b(this));

    @D60.l
    private final kotlin.Lazy webBlankDelegate$delegate = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: us.a
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.webBlankDelegate_delegate$lambda$0(this.a);
        }
    });

    @D60.l
    private cu.j $$androidExtensionsImpl = new cu.j();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog b(com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.a aVar, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                str2 = "";
            }
            return aVar.a(str, str2);
        }

        @D60.l
        public final com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog a(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
            kotlin.jvm.internal.K.p(str, "url");
            kotlin.jvm.internal.K.p(str2, "title");
            com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog bottomWebViewDialog = new com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog();
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putString(com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.KEY_URL, str);
            bundle.putString(com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.KEY_TITLE, str2);
            bottomWebViewDialog.setArguments(bundle);
            return bottomWebViewDialog;
        }

        public a() {
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nViewBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$2\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n*L\n1#1,115:1\n27#2:116\n59#2,11:117\n86#2:128\n*S KotlinDebug\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$2\n*L\n14#1:116\n14#1:117,11\n14#1:128\n*E\n"})
    public static final class b implements kotlin.jvm.functions.Function0<cl.M0> {
        public final /* synthetic */ androidx.fragment.app.Fragment a;

        public b(androidx.fragment.app.Fragment fragment) {
            this.a = fragment;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final cl.M0 invoke() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            android.view.LayoutInflater layoutInflater = this.a.getLayoutInflater();
            kotlin.jvm.internal.K.o(layoutInflater, "getLayoutInflater(...)");
            java.lang.Object objInvoke = cl.M0.class.getMethod("inflate", android.view.LayoutInflater.class).invoke(null, layoutInflater);
            if (objInvoke instanceof cl.M0) {
                return (q5.b) objInvoke;
            }
            throw new android.view.InflateException("Cant inflate ViewBinding " + cl.M0.class.getName());
        }
    }

    public static final class c implements Cg.c {
        public c() {
        }

        public java.lang.String a() {
            return com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.this.hostUrl();
        }

        public boolean b() {
            return false;
        }
    }

    public static final class d implements Cg.b {
        public boolean isLogin() {
            return Qq.e.a.k0();
        }

        public void logD(java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(str);
        }

        public void report(java.lang.String str, java.util.HashMap<java.lang.String, java.lang.String> map, java.util.HashMap<java.lang.String, java.lang.Double> map2, org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.K.p(str, "name");
            kotlin.jvm.internal.K.p(map, "dimension");
            kotlin.jvm.internal.K.p(map2, "metrics");
            kotlin.jvm.internal.K.p(jSONObject, "extra");
            aq.a.f(str, map, map2, jSONObject);
        }
    }

    private final java.lang.String getTitle() {
        java.lang.String string;
        android.os.Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString(KEY_TITLE)) == null) ? "" : string;
    }

    private final java.lang.String getUrl() {
        java.lang.String string;
        android.os.Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString(KEY_URL)) == null) ? "" : string;
    }

    private final Jg.c getWebBlankDelegate() {
        return (Jg.c) this.webBlankDelegate$delegate.getValue();
    }

    private final void initView() {
        getBinding().d.loadUrl(getUrl());
        getBinding().d.setNestedScrollingEnabled(true);
        getBinding().d.setOverScrollMode(2);
        Jg.c webBlankDelegate = getWebBlankDelegate();
        if (webBlankDelegate != null) {
            webBlankDelegate.p(Ny.H.O(new java.lang.Long[]{1500L, 2000L, 2000L, 2000L}));
        }
    }

    private final void initWebView() {
        ys.i iVar = new ys.i(hostWebView());
        this.webMonitor = iVar;
        iVar.r(getUrl());
        getBinding().d.L(new zu.b.b() { // from class: us.c
            public final yu.h getHost() {
                return com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.initWebView$lambda$3(this.a);
            }
        }, null);
        ys.i iVar2 = this.webMonitor;
        if (iVar2 != null) {
            iVar2.q(getUrl(), getBinding().d.getBridgeWrapper(), false);
        }
        getBinding().d.setWebClientListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yu.h initWebView$lambda$3(com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog bottomWebViewDialog) {
        return bottomWebViewDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 onStart$lambda$2(com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog bottomWebViewDialog) {
        bottomWebViewDialog.dismiss();
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Jg.c webBlankDelegate_delegate$lambda$0(com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog bottomWebViewDialog) {
        try {
            return new Jg.c(bottomWebViewDialog.getBinding().d.getWebView(), bottomWebViewDialog.new c(), new com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.d());
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @D60.m
    public final <T extends android.view.View> T findViewByIdCached(@D60.l cu.c cVar, int i, @D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cVar, "owner");
        kotlin.jvm.internal.K.p(cls, "viewClass");
        return (T) this.$$androidExtensionsImpl.findViewByIdCached(cVar, i, cls);
    }

    @D60.l
    public final cl.M0 getBinding() {
        return (cl.M0) this.binding$delegate.getValue();
    }

    @D60.m
    public android.app.Activity hostActivity() {
        return requireActivity();
    }

    @D60.m
    public androidx.lifecycle.K hostLifecycleOwner() {
        return this;
    }

    @D60.l
    public java.lang.String hostUrl() {
        return getUrl();
    }

    @D60.l
    public yu.f hostWebView() {
        com.mihoyo.hyperion.web2.MihoyoWebViewWrapper mihoyoWebViewWrapper = getBinding().d;
        kotlin.jvm.internal.K.o(mihoyoWebViewWrapper, "webView");
        return mihoyoWebViewWrapper;
    }

    @D60.l
    public android.app.Dialog onCreateDialog(@D60.m android.os.Bundle bundle) {
        android.content.Context contextRequireContext = requireContext();
        kotlin.jvm.internal.K.o(contextRequireContext, "requireContext(...)");
        ek.c0 c0Var = new ek.c0(contextRequireContext);
        c0Var.x(fg.b.f.n1);
        c0Var.getBehavior().setDraggable(false);
        return c0Var;
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        return getBinding().a();
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        ys.i iVar = this.webMonitor;
        if (iVar != null) {
            iVar.j();
        }
        Jg.c webBlankDelegate = getWebBlankDelegate();
        if (webBlankDelegate != null) {
            webBlankDelegate.B();
        }
        this.webMonitor = null;
    }

    public void onPageFinished(@D60.m java.lang.String str) {
        if (str != null) {
            aq.G.a.c(true, str, "", "");
            ys.i iVar = this.webMonitor;
            if (iVar != null) {
                iVar.k(str);
            }
            getBinding().d.j0();
        }
    }

    public void onPageStarted(@D60.m java.lang.String str) {
        if (str != null) {
            ys.i iVar = this.webMonitor;
            if (iVar != null) {
                ys.i.n(iVar, str, null, 2, null);
            }
            aq.G.a.b(str);
        }
    }

    public void onPermissionRequest(@D60.m android.webkit.PermissionRequest permissionRequest) {
    }

    public void onProgressChanged(int i) {
    }

    public void onReceivedError(@D60.m java.lang.String str) {
        java.lang.String url = getBinding().d.getUrl();
        if (url != null) {
            aq.G.a.c(false, url, "", str == null ? "" : str);
            ys.i iVar = this.webMonitor;
            if (iVar != null) {
                if (str == null) {
                    str = "";
                }
                iVar.p(url, "", str);
            }
        }
    }

    public boolean onReceivedSslError(@D60.m android.webkit.WebView webView, @D60.m android.webkit.SslErrorHandler sslErrorHandler, @D60.m android.net.http.SslError sslError) {
        return false;
    }

    public void onReceivedTitle(@D60.m java.lang.String str) {
    }

    public boolean onRenderProcessGone(@D60.m android.webkit.WebView webView, @D60.m android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        com.mihoyo.hyperion.web2.WebViewCrashManager.a.g("webViewBottomDialog", renderProcessGoneDetail, 1L);
        return false;
    }

    public void onScaleChanged(@D60.m android.webkit.WebView webView, float f, float f2) {
    }

    public boolean onShowFileChooser(@D60.m android.webkit.ValueCallback<android.net.Uri[]> valueCallback) {
        return false;
    }

    public void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        initView();
        getBinding().c.setText(getTitle());
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = getBinding().b;
        kotlin.jvm.internal.K.o(appCompatImageView, "ivBack");
        Re.P.o0(appCompatImageView, new kotlin.jvm.functions.Function0() { // from class: us.b
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.dialog.BottomWebViewDialog.onStart$lambda$2(this.a);
            }
        });
    }

    public void onViewCreated(@D60.l android.view.View view, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        initWebView();
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m android.webkit.WebResourceRequest webResourceRequest) {
        return null;
    }

    public boolean shouldOverrideCallSuper() {
        return yu.e.a.a(this);
    }

    public boolean shouldOverrideUrlLoading(@D60.m java.lang.String str) {
        ys.i iVar;
        if (str == null || (iVar = this.webMonitor) == null) {
            return false;
        }
        iVar.t(str);
        return false;
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
        return null;
    }
}
