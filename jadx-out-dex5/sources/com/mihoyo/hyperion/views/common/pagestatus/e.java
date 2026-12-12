package com.mihoyo.hyperion.views.common.pagestatus;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.pagestatus.e.a c = new com.mihoyo.hyperion.views.common.pagestatus.e.a(null);
    public static final int d = 8;

    @D60.m
    public android.graphics.Bitmap a;

    @D60.m
    public java.lang.Integer b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.hyperion.views.common.pagestatus.e a(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.views.common.pagestatus.e, Ky.N0> function1) {
            kotlin.jvm.internal.K.p(function1, "body");
            com.mihoyo.hyperion.views.common.pagestatus.e eVar = new com.mihoyo.hyperion.views.common.pagestatus.e(null);
            function1.invoke(eVar);
            return eVar;
        }

        public a() {
        }
    }

    public /* synthetic */ e(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @D60.m
    public final android.graphics.Bitmap a() {
        return this.a;
    }

    @D60.m
    public final java.lang.Integer b() {
        return this.b;
    }

    public final void c(@D60.m android.graphics.Bitmap bitmap) {
        this.a = bitmap;
    }

    public final void d(@D60.m java.lang.Integer num) {
        this.b = num;
    }

    public final void e(@D60.l android.widget.ImageView imageView) {
        kotlin.jvm.internal.K.p(imageView, "image");
        android.graphics.Bitmap bitmap = this.a;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
        java.lang.Integer num = this.b;
        if (num != null) {
            imageView.setImageResource(num.intValue());
        }
    }

    public e() {
    }
}
