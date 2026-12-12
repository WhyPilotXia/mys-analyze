package ds;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nUserForbidDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserForbidDialog.kt\ncom/mihoyo/hyperion/views/UserForbidDialog\n+ 2 UserForbidDialog.kt\nkotlinx/android/synthetic/main/user_forbid_dialog/UserForbidDialogKt\n*L\n1#1,51:1\n25#2:52\n19#2:53\n43#2:54\n37#2:55\n43#2:56\n37#2:57\n*S KotlinDebug\n*F\n+ 1 UserForbidDialog.kt\ncom/mihoyo/hyperion/views/UserForbidDialog\n*L\n32#1:52\n32#1:53\n35#1:54\n35#1:55\n36#1:56\n36#1:57\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class K0 extends androidx.appcompat.app.g implements cu.a {
    public static final int b = 0;

    @D60.l
    public cu.j a;

    public /* synthetic */ K0(android.app.Activity activity, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i2 & 2) != 0 ? al.f1.s.J4 : i);
    }

    public static final Ky.N0 k(ds.K0 k0) {
        k0.dismiss();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 l(ds.K0 k0) {
        com.mihoyo.hyperion.utils.AppUtils appUtils = com.mihoyo.hyperion.utils.AppUtils.INSTANCE;
        android.content.Context context = k0.getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        kotlin.jvm.internal.K.n(k0, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        appUtils.callPhone(context, ((android.widget.TextView) k0.findViewByIdCached(k0, al.f1.j.YN, android.widget.TextView.class)).getText().toString());
        return Ky.N0.a;
    }

    @D60.m
    public final <T extends android.view.View> T findViewByIdCached(@D60.l cu.c cVar, int i, @D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cVar, "owner");
        kotlin.jvm.internal.K.p(cls, "viewClass");
        return (T) this.a.findViewByIdCached(cVar, i, cls);
    }

    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(al.f1.m.Ig);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.ImageView imageView = (android.widget.ImageView) findViewByIdCached(this, al.f1.j.rl0, android.widget.ImageView.class);
        kotlin.jvm.internal.K.o(imageView, "<get-userDialogCloseIv>(...)");
        Re.P.o0(imageView, new kotlin.jvm.functions.Function0() { // from class: ds.I0
            public final java.lang.Object invoke() {
                return ds.K0.k(this.a);
            }
        });
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView = (android.widget.TextView) findViewByIdCached(this, al.f1.j.YN, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-mUserForbidDiaTips2>(...)");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: ds.J0
            public final java.lang.Object invoke() {
                return ds.K0.l(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStart() {
        super/*android.app.Dialog*/.onStart();
        Ve.x.a.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        if (isShowing()) {
            dismiss();
        }
        super/*android.app.Dialog*/.show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K0(@D60.l android.app.Activity activity, int i) {
        super(activity, i);
        kotlin.jvm.internal.K.p(activity, "activity");
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.a = new cu.j();
    }
}
