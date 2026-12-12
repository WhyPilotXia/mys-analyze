package com.mihoyo.hyperion.views.upload;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPicSelectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PicSelectDialog.kt\ncom/mihoyo/hyperion/views/upload/PicSelectDialog\n+ 2 PostPicSelectDialog.kt\nkotlinx/android/synthetic/main/post_pic_select_dialog/view/PostPicSelectDialogKt\n*L\n1#1,68:1\n8#2:69\n11#2:70\n14#2:71\n17#2:72\n*S KotlinDebug\n*F\n+ 1 PicSelectDialog.kt\ncom/mihoyo/hyperion/views/upload/PicSelectDialog\n*L\n48#1:69\n49#1:70\n58#1:71\n63#1:72\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b extends androidx.appcompat.app.g implements cu.a {
    public static final int d = 8;

    @D60.l
    public java.lang.String a;

    @D60.m
    public com.mihoyo.hyperion.views.upload.b.a b;

    @D60.l
    public cu.j c;

    public interface a {
        void a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.m com.mihoyo.hyperion.views.upload.b.a aVar) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "imgUrl");
        this.a = "";
        this.c = new cu.j();
        this.b = aVar;
        this.a = str;
        new com.mihoyo.hyperion.views.upload.b(context, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 l(com.mihoyo.hyperion.views.upload.b bVar) {
        com.draggable.library.extension.a aVar = com.draggable.library.extension.a.a;
        android.content.Context context = bVar.getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        java.lang.String str = bVar.a;
        com.draggable.library.extension.a.p(aVar, context, new com.draggable.library.extension.a.a(str, (java.lang.String) null, 0L, false, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 0, 0, (hd.r) null, Ie.p.a.b(str, new Ie.p.a.a.d()), n30.C1175b.w, (kotlin.jvm.internal.DefaultConstructorMarker) null), (android.view.View) null, false, (java.lang.String) null, (java.lang.String) null, 60, (java.lang.Object) null);
        return Ky.N0.a;
    }

    public static final Ky.N0 m(com.mihoyo.hyperion.views.upload.b bVar) {
        com.mihoyo.hyperion.views.upload.b.a aVar = bVar.b;
        if (aVar != null) {
            aVar.a();
        }
        bVar.dismiss();
        return Ky.N0.a;
    }

    public static final Ky.N0 n(com.mihoyo.hyperion.views.upload.b bVar) {
        bVar.dismiss();
        return Ky.N0.a;
    }

    @D60.m
    public final <T extends android.view.View> T findViewByIdCached(@D60.l cu.c cVar, int i, @D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cVar, "owner");
        kotlin.jvm.internal.K.p(cls, "viewClass");
        return (T) this.c.findViewByIdCached(cVar, i, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        android.view.View viewInflate = android.view.LayoutInflater.from(getContext()).inflate(wn.m.m.F3, (android.view.ViewGroup) null);
        setContentView(viewInflate);
        android.view.Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Ge.n nVar = Ge.n.a;
        kotlin.jvm.internal.K.m(viewInflate);
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageViewA = cu.l.a(viewInflate, wn.m.j.vc, com.mihoyo.commlib.image.MiHoYoImageView.class);
        kotlin.jvm.internal.K.o(miHoYoImageViewA, "<get-mPicSelectDiaIv>(...)");
        Ge.n.i(nVar, miHoYoImageViewA, this.a, Re.P.Z(4), false, false, (android.widget.ImageView.ScaleType) null, (android.graphics.drawable.Drawable) null, 0, 0, 0, 0, false, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, (android.graphics.drawable.Drawable) null, false, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 524280, (java.lang.Object) null);
        android.widget.TextView textView = (android.widget.TextView) cu.l.a(viewInflate, wn.m.j.wc, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-mPicSelectDiaOpenBigTv>(...)");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: ls.h
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.upload.b.l(this.a);
            }
        });
        android.widget.TextView textView2 = (android.widget.TextView) cu.l.a(viewInflate, wn.m.j.uc, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView2, "<get-mPicSelectDiaCoverTv>(...)");
        Re.P.o0(textView2, new kotlin.jvm.functions.Function0() { // from class: ls.i
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.upload.b.m(this.a);
            }
        });
        android.widget.ImageView imageView = (android.widget.ImageView) cu.l.a(viewInflate, wn.m.j.tc, android.widget.ImageView.class);
        kotlin.jvm.internal.K.o(imageView, "<get-mPicSelectDiaCloseIv>(...)");
        Re.P.o0(imageView, new kotlin.jvm.functions.Function0() { // from class: ls.j
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.upload.b.n(this.a);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@D60.l android.content.Context context, int i) {
        super(context, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = "";
        this.c = new cu.j();
    }
}
