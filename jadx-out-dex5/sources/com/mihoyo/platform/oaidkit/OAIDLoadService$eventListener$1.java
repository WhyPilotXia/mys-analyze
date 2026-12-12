package com.mihoyo.platform.oaidkit;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OAIDLoadService$eventListener$1 implements com.mihoyo.platform.oaidkit.interf.IOAIDInitListener {
    final /* synthetic */ com.mihoyo.platform.oaidkit.OAIDLoadService this$0;

    public OAIDLoadService$eventListener$1(com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService) {
        this.this$0 = oAIDLoadService;
    }

    @Override // com.mihoyo.platform.oaidkit.interf.IOAIDInitListener
    public void onEvent(@D60.l com.mihoyo.platform.oaidkit.OAIDInitEvent oAIDInitEvent, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(oAIDInitEvent, "event");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = 103;
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("event", oAIDInitEvent.name());
        bundle.putString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, str);
        bundle.putString(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, str2);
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
