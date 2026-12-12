package com.mihoyo.platform.account.miyosummer.dialog;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoadingDialog extends android.app.Dialog {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.Companion Companion = new com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.Companion(null);

    @D60.m
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog loading;

    @D60.m
    private android.widget.ImageView ivIcon;

    @D60.m
    private android.widget.TextView tvText;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void close() {
            if (com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading != null) {
                com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog loadingDialog = com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading;
                if (loadingDialog != null) {
                    loadingDialog.dismiss();
                }
                com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading = null;
            }
        }

        public final void show(@D60.l android.app.Activity activity) {
            kotlin.jvm.internal.K.p(activity, "avtivity");
            if (com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading != null) {
                com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog loadingDialog = com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading;
                if (loadingDialog != null) {
                    loadingDialog.dismiss();
                }
                com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading = null;
            }
            com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading = new com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog(activity);
            com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog loadingDialog2 = com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.loading;
            if (loadingDialog2 != null) {
                loadingDialog2.show();
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingDialog(@D60.l android.content.Context context) {
        super(context, com.mihoyo.platform.account.miyosummer.R.style.LoadingDialog);
        kotlin.jvm.internal.K.p(context, "context");
    }

    private final void initView() {
        this.tvText = (android.widget.TextView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_loading_text);
        android.widget.ImageView imageView = (android.widget.ImageView) findViewById(com.mihoyo.platform.account.miyosummer.R.id.dialog_loading_icon);
        this.ivIcon = imageView;
        if (imageView != null) {
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "context");
            imageView.startAnimation(new com.mihoyo.platform.account.miyosummer.dialog.LoadingAnimation(context, org.chromium.base.DeviceInfo.i));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.View decorView;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        setContentView(com.mihoyo.platform.account.miyosummer.R.layout.porte_dialog_loading);
        android.view.Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView);
        }
        android.view.Window window2 = getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        android.view.Window window3 = getWindow();
        if (window3 != null) {
            window3.setGravity(17);
        }
        initView();
    }
}
