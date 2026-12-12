package com.mihoyo.platform.account.miyosummer.presenter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class BaseLoginPresenter {

    @D60.l
    private final androidx.fragment.app.FragmentActivity activity;

    @D60.m
    private com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener;

    public interface ILoginStateListener {

        public static final class DefaultImpls {
            public static void onLoginEnd(@D60.l com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
            }

            public static void onLoginStart(@D60.l com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
            }
        }

        void onLoginEnd();

        void onLoginStart();
    }

    public BaseLoginPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
        this.activity = fragmentActivity;
        this.listener = iLoginStateListener;
        com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.setListener(new com.mihoyo.platform.account.sdk.network.INetworkProgressListener() { // from class: com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.1
            @Override // com.mihoyo.platform.account.sdk.network.INetworkProgressListener
            public void onNetworkStart(int i) {
                try {
                    com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.Companion.show(com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.this.getActivity());
                } catch (java.lang.Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mihoyo.platform.account.sdk.network.INetworkProgressListener
            public void onNetworkStop() {
                try {
                    com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.Companion.close();
                } catch (java.lang.Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @D60.l
    public final androidx.fragment.app.FragmentActivity getActivity() {
        return this.activity;
    }

    @D60.m
    public final com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener getListener() {
        return this.listener;
    }

    public final void onClose() {
        this.listener = null;
        com.mihoyo.platform.account.miyosummer.dialog.LoadingDialog.Companion.close();
        com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.cleanListener();
    }

    public final void setListener(@D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        this.listener = iLoginStateListener;
    }

    public /* synthetic */ BaseLoginPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iLoginStateListener);
    }
}
