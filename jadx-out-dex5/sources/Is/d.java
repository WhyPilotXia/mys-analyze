package is;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    public static final int g = 8;

    @D60.l
    public final java.lang.CharSequence a;
    public final int b;
    public final boolean c;
    public final boolean d;

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> e;

    @D60.m
    public final kotlin.jvm.functions.Function1<android.view.View, Ky.N0> f;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@D60.l java.lang.CharSequence charSequence, int i, boolean z, boolean z2, @D60.l java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> list, @D60.m kotlin.jvm.functions.Function1<? super android.view.View, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(charSequence, "title");
        kotlin.jvm.internal.K.p(list, "images");
        this.a = charSequence;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = list;
        this.f = function1;
    }

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel> a() {
        return this.e;
    }

    @D60.l
    public final java.lang.CharSequence b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    @D60.m
    public final kotlin.jvm.functions.Function1<android.view.View, Ky.N0> d() {
        return this.f;
    }

    public final boolean e() {
        return this.c;
    }

    public final boolean f() {
        return this.d;
    }

    public /* synthetic */ d(java.lang.CharSequence charSequence, int i, boolean z, boolean z2, java.util.List list, kotlin.jvm.functions.Function1 function1, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, i, z, z2, list, (i2 & 32) != 0 ? null : function1);
    }
}
