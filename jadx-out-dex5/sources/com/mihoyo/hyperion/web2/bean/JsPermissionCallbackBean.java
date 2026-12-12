package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 1)
@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JsPermissionCallbackBean {
    public static final int $stable = 0;

    @com.google.gson.annotations.SerializedName("authorized")
    private final boolean isGranted;

    public JsPermissionCallbackBean() {
        this(false, 1, null);
    }

    public final boolean isGranted() {
        return this.isGranted;
    }

    public JsPermissionCallbackBean(boolean z) {
        this.isGranted = z;
    }

    public /* synthetic */ JsPermissionCallbackBean(boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
