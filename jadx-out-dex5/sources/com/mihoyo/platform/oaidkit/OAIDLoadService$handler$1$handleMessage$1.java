package com.mihoyo.platform.oaidkit;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OAIDLoadService$handler$1$handleMessage$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
    final /* synthetic */ int $pid;
    final /* synthetic */ com.mihoyo.platform.oaidkit.OAIDLoadService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OAIDLoadService$handler$1$handleMessage$1(com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService, int i) {
        super(0);
        this.this$0 = oAIDLoadService;
        this.$pid = i;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m49invoke();
        return Ky.N0.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m49invoke() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_OAID, this.this$0.oaid);
        bundle.putString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_VAID, this.this$0.vaid);
        bundle.putString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_AAID, this.this$0.aaid);
        bundle.putInt(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_PID, this.$pid);
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = 102;
        messageObtain.setData(bundle);
        try {
            android.os.Messenger messenger = this.this$0.replyTo;
            if (messenger != null) {
                messenger.send(messageObtain);
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }
}
