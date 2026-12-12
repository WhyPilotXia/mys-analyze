package js;

@x0.v(parameters = 0)
/* renamed from: js.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1065e {
    public static final int f = 8;

    @D60.l
    public final js.C1061a a;
    public final boolean b;
    public final boolean c;

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> d;

    @D60.m
    public final kotlin.jvm.functions.Function1<android.view.View, Ky.N0> e;

    /* JADX WARN: Multi-variable type inference failed */
    public C1065e(@D60.l js.C1061a c1061a, boolean z, boolean z2, @D60.l java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> list, @D60.m kotlin.jvm.functions.Function1<? super android.view.View, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(c1061a, "feedCardTextViewModel");
        kotlin.jvm.internal.K.p(list, "images");
        this.a = c1061a;
        this.b = z;
        this.c = z2;
        this.d = list;
        this.e = function1;
    }

    @D60.l
    public final js.C1061a a() {
        return this.a;
    }

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> b() {
        return this.d;
    }

    @D60.m
    public final kotlin.jvm.functions.Function1<android.view.View, Ky.N0> c() {
        return this.e;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean e() {
        return this.c;
    }

    public /* synthetic */ C1065e(js.C1061a c1061a, boolean z, boolean z2, java.util.List list, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(c1061a, z, z2, list, (i & 16) != 0 ? null : function1);
    }
}
