package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JsCallbackBean extends com.mihoyo.sora.web.core.bridge.WebViewJsCallbackBean {
    public static final int $stable = 8;

    @D60.l
    private java.lang.String message;

    public JsCallbackBean() {
        this(0, null, null, 7, null);
    }

    @D60.l
    public final java.lang.String getMessage() {
        return this.message;
    }

    public final void setMessage(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.message = str;
    }

    @D60.l
    public final java.lang.String toJson() {
        java.lang.String json = Me.e.b().toJson(this);
        kotlin.jvm.internal.K.o(json, "toJson(...)");
        return json;
    }

    public /* synthetic */ JsCallbackBean(int i, java.lang.String str, java.util.Map map, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? new z.a() : map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsCallbackBean(int i, @D60.l java.lang.String str, @D60.l java.util.Map<java.lang.String, java.lang.Object> map) {
        super(i, map);
        kotlin.jvm.internal.K.p(str, "message");
        kotlin.jvm.internal.K.p(map, "data");
        this.message = str;
    }
}
