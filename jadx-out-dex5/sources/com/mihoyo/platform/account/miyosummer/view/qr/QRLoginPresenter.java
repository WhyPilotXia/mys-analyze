package com.mihoyo.platform.account.miyosummer.view.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class QRLoginPresenter extends com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter {
    public /* synthetic */ QRLoginPresenter(androidx.fragment.app.FragmentActivity fragmentActivity, com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : iLoginStateListener);
    }

    public final void cancelQRLogin(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.cancelQRLogin(str);
    }

    public final void confirmLogin(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener = getListener();
        if (listener != null) {
            listener.onLoginStart();
        }
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.confirmQRLogin(getActivity(), str, null, new com.mihoyo.platform.account.sdk.callback.IQRLoginCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.confirmLogin.1
            @Override // com.mihoyo.platform.account.sdk.callback.IQRLoginCallback
            public void onCancel(int i) {
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.callback.IQRLoginCallback callback = com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.Companion.getCallback();
                if (callback != null) {
                    callback.onCancel(i);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IQRLoginCallback
            public void onFailed(int i, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.QR_LOGIN_FAILED.getStage());
                if (i == -3501) {
                    com.mihoyo.platform.account.miyosummer.view.qr.PorteQRInvalidActivity.Companion.open(com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.this.getActivity(), com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.Companion.getCallback());
                    com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.this.getActivity().finish();
                    return;
                }
                com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE.showToast(com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.this.getActivity(), str2);
                com.mihoyo.platform.account.sdk.callback.IQRLoginCallback callback = com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.Companion.getCallback();
                if (callback != null) {
                    callback.onFailed(i, str2);
                }
            }

            @Override // com.mihoyo.platform.account.sdk.callback.IQRLoginCallback
            public void onSuccess() {
                com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener listener2 = com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.this.getListener();
                if (listener2 != null) {
                    listener2.onLoginEnd();
                }
                com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE.reportQRLogin(com.mihoyo.platform.account.sdk.constant.QRLoginStage.QR_LOGIN_SUCCESS.getStage());
                com.mihoyo.platform.account.sdk.callback.IQRLoginCallback callback = com.mihoyo.platform.account.miyosummer.view.qr.PorteQRConfirmActivity.Companion.getCallback();
                if (callback != null) {
                    callback.onSuccess();
                }
                com.mihoyo.platform.account.miyosummer.view.qr.QRLoginPresenter.this.getActivity().finish();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRLoginPresenter(@D60.l androidx.fragment.app.FragmentActivity fragmentActivity, @D60.m com.mihoyo.platform.account.miyosummer.presenter.BaseLoginPresenter.ILoginStateListener iLoginStateListener) {
        super(fragmentActivity, iLoginStateListener);
        kotlin.jvm.internal.K.p(fragmentActivity, "activity");
    }
}
