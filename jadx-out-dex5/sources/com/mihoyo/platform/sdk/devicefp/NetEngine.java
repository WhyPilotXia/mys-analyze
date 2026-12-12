package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NetEngine {

    @D60.l
    public static final com.mihoyo.platform.sdk.devicefp.NetEngine INSTANCE = new com.mihoyo.platform.sdk.devicefp.NetEngine();

    @D60.l
    private static final kotlin.Lazy client$delegate = Ky.G.c(com.mihoyo.platform.sdk.devicefp.NetEngine$client$2.INSTANCE);

    @D60.m
    private static com.mihoyo.platform.sdk.devicefp.Env netEnv;

    public interface CommonCallback<T> {
        void onFailure(@D60.l java.lang.Exception exc);

        void onSuccess(T t);
    }

    public static abstract class DefaultCommonCallback<T> implements com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<T> {
        @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback
        public void onFailure(@D60.l java.lang.Exception exc) {
            kotlin.jvm.internal.K.p(exc, "exception");
            exc.printStackTrace();
        }
    }

    public interface IConverter<T, R> {
        @D60.l
        java.lang.String requestToString(T t);

        R stringToResponse(@D60.l java.lang.String str) throws java.lang.RuntimeException;
    }

    private NetEngine() {
    }

    private final okhttp3.OkHttpClient getClient() {
        return (okhttp3.OkHttpClient) client$delegate.getValue();
    }

    private final void realCall(Q10.E e, Q10.f fVar) {
        getClient().newCall(e).enqueue(fVar);
    }

    public final <T, R> void beginGetRequest(@D60.l java.lang.String str, T t, @D60.l final com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<R> commonCallback, @D60.l final com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter<T, R> iConverter) {
        kotlin.jvm.internal.K.p(str, "urlPath");
        kotlin.jvm.internal.K.p(commonCallback, Mt.a.b);
        kotlin.jvm.internal.K.p(iConverter, "converter");
        final Q10.E eB = new Q10.E.a().C(str).g().a("Content-Type", "application/json").b();
        realCall(eB, new Q10.f() { // from class: com.mihoyo.platform.sdk.devicefp.NetEngine.beginGetRequest.1
            public void onFailure(@D60.l Q10.e eVar, @D60.l java.io.IOException iOException) {
                kotlin.jvm.internal.K.p(eVar, "call");
                kotlin.jvm.internal.K.p(iOException, "e");
                commonCallback.onFailure(iOException);
            }

            public void onResponse(@D60.l Q10.e eVar, @D60.l Q10.G g) {
                kotlin.jvm.internal.K.p(eVar, "call");
                kotlin.jvm.internal.K.p(g, "response");
                if (g.R() != 200) {
                    commonCallback.onFailure(new java.io.IOException("http request " + eB.q() + " has response code :" + g.R()));
                    return;
                }
                Q10.H hZ = g.z();
                java.lang.String strString = hZ != null ? hZ.string() : null;
                if (strString == null) {
                    commonCallback.onFailure(new java.io.IOException("http request " + eB.q() + " has response code :" + g.R()));
                    return;
                }
                try {
                    org.json.JSONObject jSONObject = new org.json.JSONObject(strString);
                    com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<R> commonCallback2 = commonCallback;
                    com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter<T, R> iConverter2 = iConverter;
                    java.lang.String strOptString = jSONObject.optString("data");
                    kotlin.jvm.internal.K.o(strOptString, "json.optString(\"data\")");
                    commonCallback2.onSuccess(iConverter2.stringToResponse(strOptString));
                } catch (java.lang.Exception e) {
                    commonCallback.onFailure(e);
                }
            }
        });
    }

    public final <T, R> void beginPostRequest(@D60.l java.lang.String str, T t, @D60.l final com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<R> commonCallback, @D60.l final com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter<T, R> iConverter) {
        kotlin.jvm.internal.K.p(str, "urlPath");
        kotlin.jvm.internal.K.p(commonCallback, Mt.a.b);
        kotlin.jvm.internal.K.p(iConverter, "converter");
        final Q10.E eB = new Q10.E.a().C(str).a("Content-Type", "application/json").r(Q10.F.a.p(Q10.F.Companion, iConverter.requestToString(t), (Q10.z) null, 1, (java.lang.Object) null)).b();
        realCall(eB, new Q10.f() { // from class: com.mihoyo.platform.sdk.devicefp.NetEngine.beginPostRequest.1
            public void onFailure(@D60.l Q10.e eVar, @D60.l java.io.IOException iOException) {
                kotlin.jvm.internal.K.p(eVar, "call");
                kotlin.jvm.internal.K.p(iOException, "e");
                commonCallback.onFailure(iOException);
            }

            public void onResponse(@D60.l Q10.e eVar, @D60.l Q10.G g) {
                kotlin.jvm.internal.K.p(eVar, "call");
                kotlin.jvm.internal.K.p(g, "response");
                if (g.R() != 200) {
                    commonCallback.onFailure(new java.io.IOException("http request " + eB.q() + " has response code :" + g.R()));
                    return;
                }
                Q10.H hZ = g.z();
                java.lang.String strString = hZ != null ? hZ.string() : null;
                if (strString == null) {
                    commonCallback.onFailure(new java.io.IOException("http request " + eB.q() + " has response code :" + g.R()));
                    return;
                }
                try {
                    org.json.JSONObject jSONObject = new org.json.JSONObject(strString);
                    com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<R> commonCallback2 = commonCallback;
                    com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter<T, R> iConverter2 = iConverter;
                    java.lang.String strOptString = jSONObject.optString("data");
                    kotlin.jvm.internal.K.o(strOptString, "json.optString(\"data\")");
                    commonCallback2.onSuccess(iConverter2.stringToResponse(strOptString));
                } catch (java.lang.Exception e) {
                    commonCallback.onFailure(e);
                }
            }
        });
    }

    public final void setEnv(@D60.l com.mihoyo.platform.sdk.devicefp.Env env) {
        kotlin.jvm.internal.K.p(env, "env");
        netEnv = env;
    }

    public final <T, R> void syncPostRequest(@D60.l java.lang.String str, T t, @D60.l com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<R> commonCallback, @D60.l com.mihoyo.platform.sdk.devicefp.NetEngine.IConverter<T, R> iConverter) {
        kotlin.jvm.internal.K.p(str, "urlPath");
        kotlin.jvm.internal.K.p(commonCallback, Mt.a.b);
        kotlin.jvm.internal.K.p(iConverter, "converter");
        Q10.E eB = new Q10.E.a().C(str).a("Content-Type", "application/json").r(Q10.F.a.p(Q10.F.Companion, iConverter.requestToString(t), (Q10.z) null, 1, (java.lang.Object) null)).b();
        try {
            Q10.G gExecute = getClient().newCall(eB).execute();
            java.lang.String strI = gExecute.m0().i("x-trace-id");
            if (gExecute.R() != 200) {
                commonCallback.onFailure(new java.io.IOException("http request id:" + strI + " url:" + eB.q() + " has response code :" + gExecute.R()));
                return;
            }
            Q10.H hZ = gExecute.z();
            java.lang.String strString = hZ != null ? hZ.string() : null;
            if (strString == null) {
                commonCallback.onFailure(new java.io.IOException("http request " + eB.q() + " has response code :" + gExecute.R()));
                return;
            }
            try {
                java.lang.String strOptString = new org.json.JSONObject(strString).optString("data");
                kotlin.jvm.internal.K.o(strOptString, "json.optString(\"data\")");
                commonCallback.onSuccess(iConverter.stringToResponse(strOptString));
            } catch (java.lang.Exception e) {
                commonCallback.onFailure(e);
            }
        } catch (java.lang.Exception e2) {
            commonCallback.onFailure(e2);
        }
    }
}
