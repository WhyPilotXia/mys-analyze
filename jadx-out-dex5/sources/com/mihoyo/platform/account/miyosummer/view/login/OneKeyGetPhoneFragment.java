package com.mihoyo.platform.account.miyosummer.view.login;

@kotlin.jvm.internal.r0({"SMAP\nOneKeyGetPhoneFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneKeyGetPhoneFragment.kt\ncom/mihoyo/platform/account/miyosummer/view/login/OneKeyGetPhoneFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OneKeyGetPhoneFragment extends com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment<com.mihoyo.platform.account.miyosummer.presenter.OneKeyGetPhonePresenter> {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment.Companion Companion = new com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment.Companion(null);

    @D60.l
    private static final java.lang.String TAG = "OneKeyGetPhoneFragment";
    private android.widget.ImageView ivLoading;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String getTAG() {
            return com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment.TAG;
        }

        @kz.n
        @D60.l
        public final com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment newInstance() {
            return new com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment();
        }

        private Companion() {
        }
    }

    private final void initViews(android.view.View view) {
        android.view.View viewFindViewById = view.findViewById(com.mihoyo.platform.account.miyosummer.R.id.onekey_getphone_iv_loading);
        kotlin.jvm.internal.K.o(viewFindViewById, "rootView.findViewById(R.…ekey_getphone_iv_loading)");
        this.ivLoading = (android.widget.ImageView) viewFindViewById;
    }

    @kz.n
    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.OneKeyGetPhoneFragment newInstance() {
        return Companion.newInstance();
    }

    private final void setupViews(android.content.Context context) {
        android.view.animation.RotateAnimation rotateAnimation = new android.view.animation.RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(500L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new android.view.animation.LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        android.widget.ImageView imageView = this.ivLoading;
        if (imageView == null) {
            kotlin.jvm.internal.K.S("ivLoading");
            imageView = null;
        }
        imageView.startAnimation(rotateAnimation);
        com.mihoyo.platform.account.miyosummer.presenter.OneKeyGetPhonePresenter presenter = getPresenter();
        if (presenter != null) {
            presenter.getPhone();
        }
    }

    @D60.m
    public android.view.View onCreateView(@D60.l android.view.LayoutInflater layoutInflater, @D60.m android.view.ViewGroup viewGroup, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(layoutInflater, "inflater");
        android.view.View viewInflate = layoutInflater.inflate(com.mihoyo.platform.account.miyosummer.R.layout.porte_fragment_onekey_loading, viewGroup, false);
        kotlin.jvm.internal.K.o(viewInflate, "rootView");
        initViews(viewInflate);
        com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.setCurrentFragment(com.mihoyo.platform.account.miyosummer.constant.LoginFragments.ONEKEY_GET_PHONE);
        android.content.Context context = getContext();
        if (context != null) {
            setupViews(context);
        }
        return viewInflate;
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    public void setLoginTopImage() {
    }

    @Override // com.mihoyo.platform.account.miyosummer.view.login.BaseLoginFragment
    @D60.m
    public com.mihoyo.platform.account.miyosummer.presenter.OneKeyGetPhonePresenter getPresenter() {
        androidx.fragment.app.FragmentActivity baseActivity = getBaseActivity();
        if (baseActivity != null) {
            return new com.mihoyo.platform.account.miyosummer.presenter.OneKeyGetPhonePresenter(baseActivity, null, 2, null);
        }
        return null;
    }
}
