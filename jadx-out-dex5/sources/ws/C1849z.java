package ws;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nLoadingMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/LoadingMethodImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1869#2,2:67\n*S KotlinDebug\n*F\n+ 1 LoadingMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/LoadingMethodImpl\n*L\n57#1:67,2\n*E\n"})
/* renamed from: ws.z, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1849z extends xs.AbstractC1873a {
    public static final int g = 8;

    @D60.l
    public java.util.HashMap<java.lang.String, java.lang.ref.WeakReference<com.mihoyo.commlib.views.GlobalLoadingView>> e = new java.util.HashMap<>();

    @D60.l
    public final java.lang.String[] f = {rs.C1539a.l, rs.C1539a.m};

    private final void u() {
        java.util.ArrayList<java.lang.String> arrayList = new java.util.ArrayList();
        arrayList.addAll(this.e.keySet());
        for (java.lang.String str : arrayList) {
            java.lang.ref.WeakReference<com.mihoyo.commlib.views.GlobalLoadingView> weakReference = this.e.get(str);
            if ((weakReference != null ? weakReference.get() : null) == null) {
                this.e.remove(str);
            }
        }
    }

    public static final void w(com.mihoyo.commlib.views.GlobalLoadingView globalLoadingView) {
        globalLoadingView.g();
    }

    public static final void x(com.mihoyo.commlib.views.GlobalLoadingView globalLoadingView) {
        globalLoadingView.c();
    }

    @D60.l
    public java.lang.String[] b() {
        return this.f;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity == null) {
            return;
        }
        final com.mihoyo.commlib.views.GlobalLoadingView globalLoadingViewV = v(activityHostActivity);
        java.lang.String method = jSParams.getMethod();
        if (kotlin.jvm.internal.K.g(method, rs.C1539a.l)) {
            activityHostActivity.runOnUiThread(new java.lang.Runnable() { // from class: ws.x
                @Override // java.lang.Runnable
                public final void run() {
                    ws.C1849z.w(globalLoadingViewV);
                }
            });
        } else if (kotlin.jvm.internal.K.g(method, rs.C1539a.m)) {
            activityHostActivity.runOnUiThread(new java.lang.Runnable() { // from class: ws.y
                @Override // java.lang.Runnable
                public final void run() {
                    ws.C1849z.x(globalLoadingViewV);
                }
            });
            u();
        }
    }

    public final com.mihoyo.commlib.views.GlobalLoadingView v(android.app.Activity activity) {
        com.mihoyo.commlib.views.GlobalLoadingView globalLoadingView;
        java.lang.String str = activity.getClass().getSimpleName() + activity.hashCode();
        java.lang.ref.WeakReference<com.mihoyo.commlib.views.GlobalLoadingView> weakReference = this.e.get(str);
        if (weakReference != null && (globalLoadingView = weakReference.get()) != null && kotlin.jvm.internal.K.g(globalLoadingView.getContext(), activity)) {
            return globalLoadingView;
        }
        com.mihoyo.commlib.views.GlobalLoadingView globalLoadingView2 = new com.mihoyo.commlib.views.GlobalLoadingView(activity);
        this.e.put(str, new java.lang.ref.WeakReference<>(globalLoadingView2));
        return globalLoadingView2;
    }
}
