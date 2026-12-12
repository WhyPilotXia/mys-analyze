package com.mihoyo.platform.account.miyosummer.view.common;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class LoadingFragment extends com.mihoyo.platform.account.miyosummer.view.common.BaseFragment {
    private android.widget.LinearLayout ivClose;
    private android.widget.ImageView ivLoading;

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.common_loading_lay_close);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.…common_loading_lay_close)");
        this.ivClose = (android.widget.LinearLayout) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.common_loading_iv_icon);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.id.common_loading_iv_icon)");
        this.ivLoading = (android.widget.ImageView) viewFindViewById2;
    }

    private final void setupViews() {
        android.widget.LinearLayout linearLayout = this.ivClose;
        android.widget.ImageView imageView = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("ivClose");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: Rs.c
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.common.LoadingFragment.setupViews$lambda$0(this.a, view);
            }
        });
        android.view.animation.RotateAnimation rotateAnimation = new android.view.animation.RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(500L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new android.view.animation.LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        android.widget.ImageView imageView2 = this.ivLoading;
        if (imageView2 == null) {
            kotlin.jvm.internal.K.S("ivLoading");
        } else {
            imageView = imageView2;
        }
        imageView.startAnimation(rotateAnimation);
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new java.lang.Runnable() { // from class: Rs.d
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.miyosummer.view.common.LoadingFragment.setupViews$lambda$2(this.a);
            }
        }, 600L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(com.mihoyo.platform.account.miyosummer.view.common.LoadingFragment loadingFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(loadingFragment, "this$0");
        loadingFragment.userClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(com.mihoyo.platform.account.miyosummer.view.common.LoadingFragment loadingFragment) {
        kotlin.jvm.internal.K.p(loadingFragment, "this$0");
        loadingFragment.startLoading();
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_common_loading, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        setupViews();
        return viewInflate;
    }

    public abstract void startLoading();

    public abstract void userClose();
}
