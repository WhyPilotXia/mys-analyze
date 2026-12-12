package com.mihoyo.platform.account.miyosummer.view.common;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class BaseFragment extends androidx.fragment.app.Fragment {

    @D60.m
    private androidx.fragment.app.FragmentActivity baseActivity;

    @D60.m
    public final androidx.fragment.app.FragmentActivity getBaseActivity() {
        return this.baseActivity;
    }

    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.baseActivity = requireActivity();
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }

    public final void setBaseActivity(@D60.m androidx.fragment.app.FragmentActivity fragmentActivity) {
        this.baseActivity = fragmentActivity;
    }
}
