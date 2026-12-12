package ws;

@kotlin.jvm.internal.r0({"SMAP\nStartRpVerifyMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StartRpVerifyMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/StartRpVerifyMethodImpl\n+ 2 LifeClean.kt\ncom/mihoyo/lifeclean/LifeClean\n+ 3 LifeClean.kt\ncom/mihoyo/lifeclean/LifeClean$PresenterFactory\n*L\n1#1,91:1\n57#2,2:92\n180#3,3:94\n*S KotlinDebug\n*F\n+ 1 StartRpVerifyMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/StartRpVerifyMethodImpl\n*L\n48#1:92,2\n48#1:94,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i1 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.P};

    public static final class a implements Xo.n {
        public final /* synthetic */ yu.f b;
        public final /* synthetic */ com.mihoyo.hyperion.web2.bean.JSParams c;

        public a(yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
            this.b = fVar;
            this.c = jSParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ky.N0 g(int i, java.lang.String str, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(i);
            jsCallbackBean.setMessage(str);
            return Ky.N0.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ky.N0 h(java.lang.String str, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put("isRealPerson", java.lang.Boolean.FALSE);
            jsCallbackBean.getData().put("failRealson", java.lang.String.valueOf(str));
            return Ky.N0.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ky.N0 i(java.lang.String str, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.setMessage(str);
            jsCallbackBean.getData().put("isRealPerson", java.lang.Boolean.TRUE);
            return Ky.N0.a;
        }

        public void a(final int i, final java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            xs.AbstractC1873a.i(ws.i1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.g1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.i1.a.g(i, str, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("rprp", "onRequestError, code=" + i + ", msg=" + str);
        }

        public void b(final java.lang.String str, java.lang.String str2) {
            xs.AbstractC1873a.i(ws.i1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.f1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.i1.a.h(str, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("rprp", "onVerifyError, code=" + str + ", msg=" + str2);
        }

        public void c(final java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            xs.AbstractC1873a.i(ws.i1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.h1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.i1.a.i(str, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("rprp", Mt.f.b);
        }
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public boolean q() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        try {
            aq.a.e("bridge_real_person_call", Ny.o0.M(new Ky.V[]{Ky.r0.a("is_by_token", "false"), Ky.r0.a("url", java.lang.String.valueOf(fVar.getUrl()))}), new java.util.HashMap());
        } catch (java.lang.Throwable unused) {
        }
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        androidx.appcompat.app.AppCompatActivity appCompatActivity = appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        Bs.b bVar = Bs.b.a;
        ws.i1.a aVarS = s(fVar, jSParams);
        Bs.b.C0009b c0009bA = bVar.a(appCompatActivity);
        java.lang.Object objNewInstance = Xo.l.class.getConstructor(Xo.n.class).newInstance(aVarS);
        Xo.l lVar = (Fs.d) objNewInstance;
        kotlin.jvm.internal.K.m(lVar);
        c0009bA.e(lVar);
        kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
        lVar.dispatch(new Xo.n.a());
    }

    public final ws.i1.a s(yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        return new ws.i1.a(fVar, jSParams);
    }
}
