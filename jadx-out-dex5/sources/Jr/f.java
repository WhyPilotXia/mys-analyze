package Jr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f extends android.telephony.PhoneStateListener {
    public static final int a = 0;

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, @D60.m java.lang.String str) {
        super.onCallStateChanged(i, str);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("onCallStateChanged " + i);
        if (i == 1) {
            com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Nr.a(Nr.a.i));
        } else {
            if (i != 2) {
                return;
            }
            com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Nr.a(Nr.a.j));
        }
    }
}
