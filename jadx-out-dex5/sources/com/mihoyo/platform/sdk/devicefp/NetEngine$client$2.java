package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NetEngine$client$2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<okhttp3.OkHttpClient> {
    public static final com.mihoyo.platform.sdk.devicefp.NetEngine$client$2 INSTANCE = new com.mihoyo.platform.sdk.devicefp.NetEngine$client$2();

    public NetEngine$client$2() {
        super(0);
    }

    @D60.l
    public final okhttp3.OkHttpClient invoke() {
        i20.a aVar = new i20.a(new i20.a.b() { // from class: com.mihoyo.platform.sdk.devicefp.NetEngine$client$2$logInterceptor$1
            public void log(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, "message");
                if (com.mihoyo.platform.sdk.devicefp.NetEngine.netEnv == com.mihoyo.platform.sdk.devicefp.Env.RELEASE || com.mihoyo.platform.sdk.devicefp.NetEngine.netEnv == com.mihoyo.platform.sdk.devicefp.Env.RELEASE_OS) {
                    return;
                }
                android.util.Log.d("fingerprint", str);
            }
        });
        aVar.d(i20.a.a.BODY);
        okhttp3.OkHttpClient.a aVar2 = new okhttp3.OkHttpClient.a();
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
        return bn.f.a(aVar2.k(15L, timeUnit).j0(30L, timeUnit).R0(30L, timeUnit).c(aVar));
    }
}
