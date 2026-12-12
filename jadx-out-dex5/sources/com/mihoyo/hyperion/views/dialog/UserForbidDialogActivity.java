package com.mihoyo.hyperion.views.dialog;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nUserForbidDialogActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserForbidDialogActivity.kt\ncom/mihoyo/hyperion/views/dialog/UserForbidDialogActivity\n+ 2 ActivityUserForbidDialog.kt\nkotlinx/android/synthetic/main/activity_user_forbid_dialog/ActivityUserForbidDialogKt\n*L\n1#1,54:1\n21#2:55\n19#2:56\n39#2:57\n37#2:58\n39#2:59\n37#2:60\n*S KotlinDebug\n*F\n+ 1 UserForbidDialogActivity.kt\ncom/mihoyo/hyperion/views/dialog/UserForbidDialogActivity\n*L\n42#1:55\n42#1:56\n45#1:57\n45#1:58\n46#1:59\n46#1:60\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserForbidDialogActivity extends com.mihoyo.commlib.base.BaseActivity {

    @D60.l
    public static final com.mihoyo.hyperion.views.dialog.UserForbidDialogActivity.a a = new com.mihoyo.hyperion.views.dialog.UserForbidDialogActivity.a(null);
    public static final int b = 0;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "context");
            if (!com.mihoyo.hyperion.utils.DialogActivityHelper.INSTANCE.canShowDialogActivity()) {
                Xf.k.a.b("UserForbidDialogActivity not show");
                return;
            }
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.hyperion.views.dialog.UserForbidDialogActivity.class);
            if (!(context instanceof android.app.Activity)) {
                intent.addFlags(x60.c.C);
            }
            context.startActivity(intent);
        }

        public a() {
        }
    }

    public static final Ky.N0 E4(com.mihoyo.hyperion.views.dialog.UserForbidDialogActivity userForbidDialogActivity) {
        userForbidDialogActivity.finish();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 F4(com.mihoyo.hyperion.views.dialog.UserForbidDialogActivity userForbidDialogActivity) {
        com.mihoyo.hyperion.utils.AppUtils appUtils = com.mihoyo.hyperion.utils.AppUtils.INSTANCE;
        kotlin.jvm.internal.K.n(userForbidDialogActivity, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        appUtils.callPhone(userForbidDialogActivity, ((android.widget.TextView) userForbidDialogActivity.findViewByIdCached(userForbidDialogActivity, al.f1.j.bO, android.widget.TextView.class)).getText().toString());
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        int i = al.f1.a.a0;
        overridePendingTransition(i, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        int i = al.f1.a.a0;
        overridePendingTransition(i, i);
        setContentView(al.f1.m.t1);
        setFinishOnTouchOutside(true);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.ImageView imageView = (android.widget.ImageView) findViewByIdCached(this, al.f1.j.ml0, android.widget.ImageView.class);
        kotlin.jvm.internal.K.o(imageView, "<get-userCloseIv>(...)");
        Re.P.o0(imageView, new kotlin.jvm.functions.Function0() { // from class: gs.a
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.dialog.UserForbidDialogActivity.E4(this.a);
            }
        });
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView = (android.widget.TextView) findViewByIdCached(this, al.f1.j.bO, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-mUserForbidPhoneDiaTips>(...)");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: gs.b
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.dialog.UserForbidDialogActivity.F4(this.a);
            }
        });
    }
}
