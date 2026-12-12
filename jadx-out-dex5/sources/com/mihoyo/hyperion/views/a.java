package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static final int b = 8;

    @D60.l
    public final kotlin.Lazy a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ds.p0
        public final java.lang.Object invoke() {
            return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.a.d());
        }
    });

    public static final boolean d() {
        return Ie.q.a.e() && com.mihoyo.hyperion.manager.AppConfig.get().isImageTemplateEnableV2();
    }

    @android.annotation.SuppressLint({"CheckResult"})
    public final void b(@D60.l com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView, @D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.views.MaskImageView.b bVar, int i, int i2, int i3, int i4, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, int i5) {
        kotlin.jvm.internal.K.p(miHoYoImageView, "imageView");
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(bVar, "measureInfo");
        kotlin.jvm.internal.K.p(str2, "trackPageName");
        kotlin.jvm.internal.K.p(str3, "trackPageTag");
        kotlin.jvm.internal.K.p(str4, "metricsId");
        android.content.Context context = miHoYoImageView.getContext();
        if (e()) {
            new Ie.p.a(miHoYoImageView, str, new Ie.p.a.a.e(bVar.h().getImageViewWidth(), bVar.h().getImageViewHeight(), bVar.g(), bVar.f())).y(i, i2, i4, i3).e(tc.b.PREFER_RGB_565).c(false).v(Re.S0.a.c(context, zi.b.f.E2)).D(str2).E(str3).r(str4).f();
        } else {
            Ge.n.a.t(context, miHoYoImageView, str, i, i2, i3, i4, str2, str3, str4);
        }
    }

    public final boolean e() {
        return ((java.lang.Boolean) this.a.getValue()).booleanValue();
    }
}
