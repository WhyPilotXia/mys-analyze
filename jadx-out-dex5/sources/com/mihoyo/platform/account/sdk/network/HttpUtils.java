package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HttpUtils {
    private static final int TIME_OUT = 20;

    @D60.l
    private static okhttp3.OkHttpClient okHttpClient;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.network.HttpUtils INSTANCE = new com.mihoyo.platform.account.sdk.network.HttpUtils();

    @D60.l
    private static final java.util.WeakHashMap<java.lang.String, X60.u> mRetrofits = new java.util.WeakHashMap<>();

    static {
        i20.a aVar = new i20.a(new i20.a.b() { // from class: com.mihoyo.platform.account.sdk.network.HttpUtils$httpLoggingInterceptor$1
            public void log(@D60.l java.lang.String str) {
                kotlin.jvm.internal.K.p(str, "message");
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("http message:" + str);
            }
        });
        aVar.g(i20.a.a.BODY);
        okhttp3.OkHttpClient.a aVarC = new okhttp3.OkHttpClient.a().c(aVar).c(new com.mihoyo.platform.account.sdk.network.ReportInterceptor());
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
        okHttpClient = bn.f.a(aVarC.k(20L, timeUnit).j0(20L, timeUnit).R0(20L, timeUnit).m(new Q10.k(5, 20L, timeUnit)));
    }

    private HttpUtils() {
    }

    public static /* synthetic */ java.lang.Object create$default(com.mihoyo.platform.account.sdk.network.HttpUtils httpUtils, java.lang.Class cls, java.lang.String str, int i, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            i = 20;
        }
        return httpUtils.create(cls, str, i);
    }

    private final X60.u getRetrofit(java.lang.String str, int i) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        java.util.WeakHashMap<java.lang.String, X60.u> weakHashMap = mRetrofits;
        X60.u uVarF = weakHashMap.get(str);
        if (uVarF == null) {
            uVarF = new X60.u.b().d(str).b(Z60.a.a()).a(Y60.h.d()).j(okHttpClient).f();
            weakHashMap.put(str, uVarF);
        }
        if (i != 20) {
            setTimeOut(uVarF, i);
        }
        return uVarF;
    }

    private final void setTimeOut(X60.u uVar, int i) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        if (uVar == null) {
            return;
        }
        try {
            java.lang.reflect.Field declaredField = X60.u.class.getDeclaredField("callFactory");
            kotlin.jvm.internal.K.o(declaredField, "retrofit::class.java.get…laredField(\"callFactory\")");
            declaredField.setAccessible(true);
            java.lang.Object obj = declaredField.get(uVar);
            kotlin.jvm.internal.K.n(obj, "null cannot be cast to non-null type okhttp3.OkHttpClient");
            okhttp3.OkHttpClient okHttpClient2 = (okhttp3.OkHttpClient) obj;
            java.lang.reflect.Field declaredField2 = okHttpClient2.getClass().getDeclaredField("connectTimeout");
            declaredField2.setAccessible(true);
            declaredField2.setInt(okHttpClient2, i * 1000);
        } catch (java.lang.IllegalAccessException e) {
            e.printStackTrace();
        } catch (java.lang.NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    @D60.m
    public final <T> T create(@D60.l java.lang.Class<T> cls, @D60.l java.lang.String str, int i) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        kotlin.jvm.internal.K.p(cls, "clazz");
        kotlin.jvm.internal.K.p(str, "baseUrl");
        X60.u retrofit = getRetrofit(str, i);
        T t = retrofit != null ? (T) retrofit.g(cls) : null;
        if (t == null) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError("create api service failed!");
        }
        return t;
    }
}
