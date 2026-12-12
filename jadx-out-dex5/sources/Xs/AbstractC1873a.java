package xs;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nBaseJsMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseJsMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/base/BaseJsMethodImpl\n*L\n1#1,108:1\n95#1,11:109\n*S KotlinDebug\n*F\n+ 1 BaseJsMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/base/BaseJsMethodImpl\n*L\n91#1:109,11\n*E\n"})
/* renamed from: xs.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1873a implements xs.InterfaceC1874b {

    @D60.l
    public static final xs.AbstractC1873a.C0189a c = new xs.AbstractC1873a.C0189a(null);
    public static final int d = 0;
    public final boolean a;
    public final boolean b;

    /* renamed from: xs.a$a, reason: collision with other inner class name */
    public static final class C0189a {
        public /* synthetic */ C0189a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T extends xs.AbstractC1873a> void a(@D60.l T t, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
            kotlin.jvm.internal.K.p(t, "method");
            kotlin.jvm.internal.K.p(hVar, "host");
            kotlin.jvm.internal.K.p(jSParams, ht.c.e);
            t.r(hVar.hostWebView(), hVar, jSParams);
        }

        public C0189a() {
        }
    }

    public static /* synthetic */ void i(xs.AbstractC1873a abstractC1873a, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, zu.g gVar, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callbackWebMethod");
        }
        if ((i & 4) != 0) {
            gVar = zu.g.SUCCESS;
        }
        abstractC1873a.f(fVar, jSParams, gVar, function1);
    }

    public boolean a() {
        return o();
    }

    public void c(@D60.l yu.h hVar, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(str, ht.c.e);
        r(hVar.hostWebView(), hVar, com.mihoyo.hyperion.web2.bean.JSParams.Companion.parse(str));
    }

    public boolean d() {
        return q();
    }

    public final void f(@D60.l yu.f fVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams, @D60.l zu.g gVar, @D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.web2.bean.JsCallbackBean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        kotlin.jvm.internal.K.p(gVar, Mt.a.e);
        kotlin.jvm.internal.K.p(function1, "callbackInfo");
        g(fVar, jSParams.getCallback(), n(gVar, function1));
    }

    public final void g(@D60.l yu.f fVar, @D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(str, "methodName");
        kotlin.jvm.internal.K.p(jsCallbackBean, "callbackBean");
        As.q.a.m(fVar, str, jsCallbackBean);
    }

    public final void h(@D60.l yu.f fVar, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(str, "methodName");
        kotlin.jvm.internal.K.p(str2, "callbackInfo");
        As.q.a.n(fVar, str, str2);
    }

    public final /* synthetic */ <T> T k(yu.h hVar) {
        kotlin.jvm.internal.K.p(hVar, "host");
        T t = (T) hVar.hostActivity();
        kotlin.jvm.internal.K.y(3, "T");
        if (t != null) {
            return t;
        }
        T t2 = (T) hVar.hostWebView();
        kotlin.jvm.internal.K.y(3, "T");
        if (t2 != null) {
            return t2;
        }
        return null;
    }

    public final /* synthetic */ <T> void l(yu.h hVar, kotlin.jvm.functions.Function1<? super T, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        android.app.Activity activityHostActivity = hVar.hostActivity();
        kotlin.jvm.internal.K.y(3, "T");
        if (activityHostActivity == null) {
            activityHostActivity = hVar.hostWebView();
            kotlin.jvm.internal.K.y(3, "T");
            if (activityHostActivity == null) {
                activityHostActivity = null;
            }
        }
        if (activityHostActivity != null) {
            function1.invoke(activityHostActivity);
        }
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.JsCallbackBean m(int i, @D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.web2.bean.JsCallbackBean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "run");
        com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean = new com.mihoyo.hyperion.web2.bean.JsCallbackBean(i, null, null, 6, null);
        function1.invoke(jsCallbackBean);
        return jsCallbackBean;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.JsCallbackBean n(@D60.l zu.g gVar, @D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.web2.bean.JsCallbackBean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(gVar, Mt.a.e);
        kotlin.jvm.internal.K.p(function1, "run");
        return m(gVar.getCode(), function1);
    }

    public boolean o() {
        return this.b;
    }

    public boolean q() {
        return this.a;
    }

    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
    }
}
