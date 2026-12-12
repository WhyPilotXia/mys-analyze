package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JSParams extends com.mihoyo.hyperion.web2.bean.BaseJSParams<com.mihoyo.hyperion.web2.bean.Payload> {
    public static final int $stable = 0;

    @D60.l
    public static final com.mihoyo.hyperion.web2.bean.JSParams.Companion Companion = new com.mihoyo.hyperion.web2.bean.JSParams.Companion(null);

    @kotlin.jvm.internal.r0({"SMAP\nJsBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsBean.kt\ncom/mihoyo/hyperion/web2/bean/JSParams$Companion\n+ 2 JSJsonParamsBean.kt\ncom/mihoyo/sora/web/core/bean/JSJsonParamsBean$Companion\n*L\n1#1,288:1\n26#2,2:289\n*S KotlinDebug\n*F\n+ 1 JsBean.kt\ncom/mihoyo/hyperion/web2/bean/JSParams$Companion\n*L\n31#1:289,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getParamsJson(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.sora.web.core.bean.JSJsonParamsBean<com.mihoyo.hyperion.web2.bean.Payload>, Ky.N0> function1) {
            kotlin.jvm.internal.K.p(function1, Mt.a.b);
            com.google.gson.Gson gsonB = Me.e.b();
            com.mihoyo.sora.web.core.bean.JSJsonParamsBean jSJsonParamsBean = new com.mihoyo.sora.web.core.bean.JSJsonParamsBean();
            function1.invoke(jSJsonParamsBean);
            java.lang.String json = gsonB.toJson(jSJsonParamsBean);
            kotlin.jvm.internal.K.o(json, "toJson(...)");
            return json;
        }

        @D60.l
        public final com.mihoyo.hyperion.web2.bean.JSParams parse(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "value");
            try {
                com.mihoyo.sora.web.core.bean.JSJsonParamsBean.Companion companion = com.mihoyo.sora.web.core.bean.JSJsonParamsBean.Companion;
                au.d dVarA = au.a.a.a();
                java.lang.reflect.Type type = new com.mihoyo.gson.reflect.a<com.mihoyo.hyperion.web2.bean.JSParams>() { // from class: com.mihoyo.hyperion.web2.bean.JSParams$Companion$parse$$inlined$toParamsObj$1
                }.getType();
                kotlin.jvm.internal.K.o(type, "object : TypeToken<T>() {}.type");
                com.mihoyo.hyperion.web2.bean.JSParams jSParams = (com.mihoyo.hyperion.web2.bean.JSParams) ((com.mihoyo.sora.web.core.bean.JSJsonParamsBean) dVarA.fromJson(str, type));
                return jSParams == null ? new com.mihoyo.hyperion.web2.bean.JSParams() : jSParams;
            } catch (java.lang.NullPointerException e) {
                e.printStackTrace();
                return new com.mihoyo.hyperion.web2.bean.JSParams();
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mihoyo.hyperion.web2.bean.BaseJSParams
    @D60.l
    public com.mihoyo.hyperion.web2.bean.Payload createDefaultPayload() {
        return new com.mihoyo.hyperion.web2.bean.Payload(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, false, null, null, null, 0, null, null, 0, null, null, null, null, null, null, 0, null, 0.0f, 0.0f, null, null, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, 0L, false, null, -1, 536870911, null);
    }
}
