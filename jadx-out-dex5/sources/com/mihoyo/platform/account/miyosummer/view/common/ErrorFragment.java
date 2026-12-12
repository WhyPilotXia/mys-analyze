package com.mihoyo.platform.account.miyosummer.view.common;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class ErrorFragment extends com.mihoyo.platform.account.miyosummer.view.common.BaseFragment {
    private android.widget.Button btnBack;
    private android.widget.LinearLayout ivClose;
    private android.widget.ImageView ivIcon;
    public android.widget.TextView tvErrMsg;
    public android.widget.TextView tvErrTitle;

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.common_error_lay_close);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.id.common_error_lay_close)");
        this.ivClose = (android.widget.LinearLayout) viewFindViewById;
        android.view.View viewFindViewById2 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.common_error_invalid_icon);
        kotlin.jvm.internal.K.o(viewFindViewById2, "rootView.findViewById(R.…ommon_error_invalid_icon)");
        this.ivIcon = (android.widget.ImageView) viewFindViewById2;
        android.view.View viewFindViewById3 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.common_error_btn_back);
        kotlin.jvm.internal.K.o(viewFindViewById3, "rootView.findViewById(R.id.common_error_btn_back)");
        this.btnBack = (android.widget.Button) viewFindViewById3;
        android.view.View viewFindViewById4 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.common_error_tv_title);
        kotlin.jvm.internal.K.o(viewFindViewById4, "rootView.findViewById(R.id.common_error_tv_title)");
        setTvErrTitle((android.widget.TextView) viewFindViewById4);
        android.view.View viewFindViewById5 = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.common_error_tv_tip);
        kotlin.jvm.internal.K.o(viewFindViewById5, "rootView.findViewById(R.id.common_error_tv_tip)");
        setTvErrMsg((android.widget.TextView) viewFindViewById5);
        try {
            android.content.Context context = getContext();
            if (context != null) {
                int screenHeight = com.mihoyo.platform.account.miyosummer.utils.PorteScreenUtils.INSTANCE.getScreenHeight(context) / 3;
                android.widget.ImageView imageView = this.ivIcon;
                if (imageView == null) {
                    kotlin.jvm.internal.K.S("ivIcon");
                    imageView = null;
                }
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                if (marginLayoutParams == null) {
                    return;
                }
                marginLayoutParams.topMargin = screenHeight;
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(com.mihoyo.platform.account.miyosummer.view.common.ErrorFragment errorFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(errorFragment, "this$0");
        errorFragment.userClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(com.mihoyo.platform.account.miyosummer.view.common.ErrorFragment errorFragment, android.view.View view) {
        kotlin.jvm.internal.K.p(errorFragment, "this$0");
        errorFragment.userClose();
    }

    @D60.l
    public final android.widget.TextView getTvErrMsg() {
        android.widget.TextView textView = this.tvErrMsg;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.K.S("tvErrMsg");
        return null;
    }

    @D60.l
    public final android.widget.TextView getTvErrTitle() {
        android.widget.TextView textView = this.tvErrTitle;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.K.S("tvErrTitle");
        return null;
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_common_error, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        setupViews();
        return viewInflate;
    }

    public final void setTvErrMsg(@D60.l android.widget.TextView textView) {
        kotlin.jvm.internal.K.p(textView, "<set-?>");
        this.tvErrMsg = textView;
    }

    public final void setTvErrTitle(@D60.l android.widget.TextView textView) {
        kotlin.jvm.internal.K.p(textView, "<set-?>");
        this.tvErrTitle = textView;
    }

    public void setupViews() {
        android.widget.LinearLayout linearLayout = this.ivClose;
        android.widget.Button button = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("ivClose");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: Rs.a
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.common.ErrorFragment.setupViews$lambda$0(this.a, view);
            }
        });
        android.widget.Button button2 = this.btnBack;
        if (button2 == null) {
            kotlin.jvm.internal.K.S("btnBack");
        } else {
            button = button2;
        }
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: Rs.b
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.platform.account.miyosummer.view.common.ErrorFragment.setupViews$lambda$1(this.a, view);
            }
        });
    }

    public abstract void userClose();
}
