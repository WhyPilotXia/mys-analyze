package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class BaseJSParams<T> extends com.mihoyo.sora.web.core.bean.JSJsonParamsBean<T> {
    public static final int $stable = 8;

    @D60.l
    private final kotlin.Lazy optPayload$delegate = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ss.a
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.bean.BaseJSParams.optPayload_delegate$lambda$1(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object optPayload_delegate$lambda$1(final com.mihoyo.hyperion.web2.bean.BaseJSParams baseJSParams) {
        return baseJSParams.optPayload(new kotlin.jvm.functions.Function0() { // from class: ss.b
            public final java.lang.Object invoke() {
                return this.a.createDefaultPayload();
            }
        });
    }

    @D60.l
    public abstract T createDefaultPayload();

    @D60.l
    public final T getOptPayload() {
        return (T) this.optPayload$delegate.getValue();
    }
}
