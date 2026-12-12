package com.mihoyo.hyperion.views.common.pagestatus;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {

    @D60.l
    public static final com.mihoyo.hyperion.views.common.pagestatus.f.a b = new com.mihoyo.hyperion.views.common.pagestatus.f.a(null);
    public static final int c = 8;

    @D60.m
    public java.lang.String a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.hyperion.views.common.pagestatus.f a(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.views.common.pagestatus.f, Ky.N0> function1) {
            kotlin.jvm.internal.K.p(function1, "body");
            com.mihoyo.hyperion.views.common.pagestatus.f fVar = new com.mihoyo.hyperion.views.common.pagestatus.f(null);
            function1.invoke(fVar);
            return fVar;
        }

        public a() {
        }
    }

    public /* synthetic */ f(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @D60.m
    public final java.lang.String a() {
        return this.a;
    }

    public final void b(@D60.m java.lang.String str) {
        this.a = str;
    }

    public final void c(@D60.l android.widget.TextView textView) {
        kotlin.jvm.internal.K.p(textView, "textView");
        textView.setText(this.a);
    }

    public f() {
    }
}
