package com.mihoyo.platform.oaidkit;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OAIDLoadService$loadMsaSDK$syncAction$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
    final /* synthetic */ kotlin.jvm.functions.Function0<Ky.N0> $resultAction;
    final /* synthetic */ com.mihoyo.platform.oaidkit.OAIDLoadService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OAIDLoadService$loadMsaSDK$syncAction$1(com.mihoyo.platform.oaidkit.OAIDLoadService oAIDLoadService, kotlin.jvm.functions.Function0<Ky.N0> function0) {
        super(0);
        this.this$0 = oAIDLoadService;
        this.$resultAction = function0;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m50invoke();
        return Ky.N0.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m50invoke() {
        if (this.this$0.isOAIDInitFinish.compareAndSet(false, true)) {
            com.mihoyo.platform.oaidkit.util.LogUtil.INSTANCE.i("oaid-service load msa sdk finish");
            this.$resultAction.invoke();
        }
    }
}
