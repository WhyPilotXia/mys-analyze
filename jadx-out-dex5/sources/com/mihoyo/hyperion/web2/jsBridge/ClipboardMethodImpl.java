package com.mihoyo.hyperion.web2.jsBridge;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nClipboardMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/ClipboardMethodImpl\n+ 2 JSJsonParamsBean.kt\ncom/mihoyo/sora/web/core/bean/JSJsonParamsBean$Companion\n*L\n1#1,73:1\n26#2,2:74\n*S KotlinDebug\n*F\n+ 1 ClipboardMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/ClipboardMethodImpl\n*L\n26#1:74,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ClipboardMethodImpl extends xs.AbstractC1873a {
    public static final int g = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.X, rs.C1539a.Y};
    public final boolean f = true;

    @x0.v(parameters = 1)
    @androidx.annotation.Keep
    public static final class ContentBean {
        public static final int $stable = 0;

        @D60.l
        private final java.lang.String content;

        public ContentBean(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "content");
            this.content = str;
        }

        public static /* synthetic */ com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean copy$default(com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean contentBean, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = contentBean.content;
            }
            return contentBean.copy(str);
        }

        @D60.l
        public final java.lang.String component1() {
            return this.content;
        }

        @D60.l
        public final com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean copy(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "content");
            return new com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean(str);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean) && kotlin.jvm.internal.K.g(this.content, ((com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean) obj).content);
        }

        @D60.l
        public final java.lang.String getContent() {
            return this.content;
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "ContentBean(content=" + this.content + ")";
        }
    }

    public static final class a extends com.mihoyo.gson.reflect.a<com.mihoyo.sora.web.core.bean.JSJsonParamsBean<com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean>> {
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void c(@D60.l yu.h hVar, @D60.l java.lang.String str) {
        int i;
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(str, ht.c.e);
        com.mihoyo.sora.web.core.bean.JSJsonParamsBean.Companion companion = com.mihoyo.sora.web.core.bean.JSJsonParamsBean.Companion;
        au.d dVarA = au.a.a.a();
        java.lang.reflect.Type type = new com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.a().getType();
        kotlin.jvm.internal.K.o(type, "object : TypeToken<T>() {}.type");
        com.mihoyo.sora.web.core.bean.JSJsonParamsBean jSJsonParamsBean = (com.mihoyo.sora.web.core.bean.JSJsonParamsBean) dVarA.fromJson(str, type);
        java.lang.String method = jSJsonParamsBean.getMethod();
        if (kotlin.jvm.internal.K.g(method, rs.C1539a.X)) {
            yu.f fVarHostWebView = hVar.hostWebView();
            java.lang.String callback = jSJsonParamsBean.getCallback();
            android.util.ArrayMap arrayMap = new android.util.ArrayMap();
            arrayMap.put("content", mf.j.r(mf.j.a, false, (android.content.ClipboardManager) null, 3, (java.lang.Object) null));
            Ky.N0 n0 = Ky.N0.a;
            g(fVarHostWebView, callback, new com.mihoyo.hyperion.web2.bean.JsCallbackBean(0, null, arrayMap, 2, null));
            return;
        }
        if (kotlin.jvm.internal.K.g(method, rs.C1539a.Y)) {
            if (jSJsonParamsBean.getPayload() == null) {
                i = -1;
            } else {
                try {
                    mf.j jVar = mf.j.a;
                    java.lang.Object payload = jSJsonParamsBean.getPayload();
                    kotlin.jvm.internal.K.m(payload);
                    mf.j.F(jVar, ((com.mihoyo.hyperion.web2.jsBridge.ClipboardMethodImpl.ContentBean) payload).getContent(), (android.content.ClipboardManager) null, 2, (java.lang.Object) null);
                    i = 0;
                } catch (java.lang.Exception unused) {
                }
            }
            g(hVar.hostWebView(), jSJsonParamsBean.getCallback(), new com.mihoyo.hyperion.web2.bean.JsCallbackBean(i, null, null, 6, null));
        }
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return this.f;
    }
}
