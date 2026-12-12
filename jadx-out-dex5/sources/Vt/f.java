package Vt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f extends Vt.a {

    @D60.l
    public final kotlin.Lazy d;

    public static final class a extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<android.os.Handler> {
        public static final Vt.f.a d = new Vt.f.a();

        public a() {
            super(0);
        }

        @D60.l
        /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final android.os.Handler m0invoke() {
            return new android.os.Handler(android.os.Looper.getMainLooper());
        }
    }

    public f() {
        super(Ut.a.ALI_APP_PAY);
        this.d = Ky.G.c(Vt.f.a.d);
    }

    public static final void p(final android.app.Activity activity, final Vt.f fVar, java.lang.String str, final Rt.d dVar) {
        kotlin.jvm.internal.K.p(activity, "$activity");
        kotlin.jvm.internal.K.p(fVar, "this$0");
        kotlin.jvm.internal.K.p(str, "$payInfo");
        kotlin.jvm.internal.K.p(dVar, "$payResultCallback");
        com.alipay.sdk.app.PayTask payTask = new com.alipay.sdk.app.PayTask(activity);
        fVar.t().post(new java.lang.Runnable() { // from class: Vt.d
            @Override // java.lang.Runnable
            public final void run() {
                Vt.f.q(this.a);
            }
        });
        final java.util.Map mapPayV2 = payTask.payV2(str, true);
        fVar.h().b(kotlin.jvm.internal.K.C("ali pay result ", mapPayV2));
        final java.lang.String str2 = (java.lang.String) mapPayV2.get("memo");
        final java.lang.String str3 = (java.lang.String) mapPayV2.get(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
        fVar.t().post(new java.lang.Runnable() { // from class: Vt.e
            @Override // java.lang.Runnable
            public final void run() {
                Vt.f.r(this.a, activity, dVar, mapPayV2, str2, str3);
            }
        });
    }

    public static final void q(Vt.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "this$0");
        fVar.i();
    }

    public static final void r(Vt.f fVar, android.app.Activity activity, Rt.d dVar, java.util.Map map, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.K.p(fVar, "this$0");
        kotlin.jvm.internal.K.p(activity, "$activity");
        kotlin.jvm.internal.K.p(dVar, "$payResultCallback");
        fVar.j();
        if (activity.isFinishing()) {
            dVar.a(Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7501", "ali pay failed cashier activity is destroyed", null);
            return;
        }
        java.lang.String str3 = (java.lang.String) map.get("resultStatus");
        if (kotlin.jvm.internal.K.g(str3, Tt.c.b)) {
            dVar.onSuccess(str, str2);
        } else if (kotlin.jvm.internal.K.g(str3, Tt.c.c)) {
            dVar.onCancel(str, str2);
        } else {
            dVar.a(Tt.a.THIRD_DEFINED_TYPE.getValue(), str3, str, str2);
        }
    }

    public static final void s(Vt.f fVar, Rt.d dVar, java.lang.Thread thread, java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(fVar, "this$0");
        kotlin.jvm.internal.K.p(dVar, "$payResultCallback");
        fVar.h().b("ali pay failed thread:" + thread.getId() + " throw exception " + ((java.lang.Object) th.getMessage()));
        java.lang.String value = Tt.a.CUSTOM_DEFINED_TYPE.getValue();
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        Rt.d.a.a(dVar, value, "7701", message, null, 8, null);
    }

    @Override // Vt.a
    public void e(int i, @D60.l final android.app.Activity activity, @D60.l final java.lang.String str, @D60.l final Rt.d dVar) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "payInfo");
        kotlin.jvm.internal.K.p(dVar, "payResultCallback");
        h().b(kotlin.jvm.internal.K.C("startAliPay ", str));
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: Vt.b
            @Override // java.lang.Runnable
            public final void run() {
                Vt.f.p(activity, this, str, dVar);
            }
        });
        thread.setUncaughtExceptionHandler(new java.lang.Thread.UncaughtExceptionHandler() { // from class: Vt.c
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(java.lang.Thread thread2, java.lang.Throwable th) {
                Vt.f.s(this.a, dVar, thread2, th);
            }
        });
        thread.start();
    }

    public final android.os.Handler t() {
        return (android.os.Handler) this.d.getValue();
    }
}
