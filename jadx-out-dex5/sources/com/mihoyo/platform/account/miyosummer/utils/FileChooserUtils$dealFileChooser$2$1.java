package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FileChooserUtils$dealFileChooser$2$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
    final /* synthetic */ android.app.Activity $currentActivity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileChooserUtils$dealFileChooser$2$1(android.app.Activity activity) {
        super(0);
        this.$currentActivity = activity;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m2invoke();
        return Ky.N0.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m2invoke() {
        com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.INSTANCE.openCameraPhoto(this.$currentActivity);
    }
}
