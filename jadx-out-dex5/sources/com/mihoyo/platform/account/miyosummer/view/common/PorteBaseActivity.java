package com.mihoyo.platform.account.miyosummer.view.common;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class PorteBaseActivity extends androidx.appcompat.app.AppCompatActivity {
    /* JADX WARN: Multi-variable type inference failed */
    private final void setStatusBarFullTransparent() {
        getWindow().clearFlags(x60.c.A);
        getWindow().getDecorView().setSystemUiVisibility(9472);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
    }

    public void attachBaseContext(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "newBase");
        getDelegate().N(1);
        super.attachBaseContext(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(com.mihoyo.platform.account.miyosummer.R.anim.porte_no_animation, com.mihoyo.platform.account.miyosummer.R.anim.porte_push_bottom_out);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        android.view.View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.K.o(decorView, "window.decorView");
        com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView);
        setStatusBarFullTransparent();
        setStatusBarColor();
        overridePendingTransition(com.mihoyo.platform.account.miyosummer.R.anim.porte_push_bottom_in, com.mihoyo.platform.account.miyosummer.R.anim.porte_no_animation);
    }

    public void setStatusBarColor() {
    }
}
