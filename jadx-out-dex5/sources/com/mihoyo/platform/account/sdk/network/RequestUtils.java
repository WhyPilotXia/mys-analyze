package com.mihoyo.platform.account.sdk.network;

@kotlin.jvm.internal.r0({"SMAP\nRequestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestUtils.kt\ncom/mihoyo/platform/account/sdk/network/RequestUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,117:1\n2634#2:118\n1#3:119\n1174#4,2:120\n*S KotlinDebug\n*F\n+ 1 RequestUtils.kt\ncom/mihoyo/platform/account/sdk/network/RequestUtils\n*L\n83#1:118\n83#1:119\n24#1:120,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RequestUtils {

    @D60.l
    private static final java.lang.String SALT_PROD = "JwYDpKvLj6MrMqqYU6jTKF17KNO2PXoS";
    private static boolean autoTest = false;

    @D60.l
    private static java.util.List<java.lang.Character> dictChars = null;

    @D60.l
    private static final java.lang.String randomRange = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";

    @D60.l
    public static final com.mihoyo.platform.account.sdk.network.RequestUtils INSTANCE = new com.mihoyo.platform.account.sdk.network.RequestUtils();

    @D60.l
    private static final java.lang.String SALT_DEV = "IZPgfb0dRPtBeLuFkdDznSZ6f4wWt6y2";

    @D60.l
    private static java.lang.String salt = SALT_DEV;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.account.sdk.PorteEnv.values().length];
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.DEV.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.SANDBOX.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.UE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PRODUCT.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.platform.account.sdk.PorteEnv.PTS.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < randomRange.length(); i++) {
            arrayList.add(java.lang.Character.valueOf(randomRange.charAt(i)));
        }
        dictChars = arrayList;
    }

    private RequestUtils() {
    }

    @D60.l
    public final Q10.F createBody(@D60.l java.util.HashMap<java.lang.String, java.lang.Object> map) {
        java.lang.String json;
        kotlin.jvm.internal.K.p(map, ht.c.e);
        try {
            json = new com.google.gson.Gson().toJson(map);
            kotlin.jvm.internal.K.o(json, "Gson().toJson(params)");
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            json = "";
        }
        return Q10.F.Companion.h(json, Q10.z.i.d("application/json; charset=utf-8"));
    }

    @D60.l
    public final java.lang.String createSign(@D60.l java.util.HashMap<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(map, ht.c.e);
        try {
            java.lang.String strValueOf = java.lang.String.valueOf(java.lang.System.currentTimeMillis() / 1000);
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            Ny.g0 it = new uz.l(1, 6).iterator();
            while (it.hasNext()) {
                it.e();
                sb.append(((java.lang.Character) Ny.S.N4(dictChars, sz.f.a)).charValue());
            }
            java.lang.String string = sb.toString();
            kotlin.jvm.internal.K.o(string, "StringBuilder().apply {\n…\n            }.toString()");
            return strValueOf + v40.C1658g.c + string + v40.C1658g.c + com.mihoyo.platform.utilities.CryptoExtendKt.md5("salt=" + salt + "&t=" + strValueOf + "&r=" + string + "&b=" + new com.google.gson.Gson().toJson(map) + "&q=");
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
            return "";
        }
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> getHeader() {
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        java.util.Map mapJ0 = Ny.o0.j0(new Ky.V[]{Ky.r0.a("x-rpc-app_id", java.net.URLEncoder.encode(porteInfo.getAppId(), "utf-8")), Ky.r0.a("x-rpc-client_type", porteInfo.getClientType()), Ky.r0.a("x-rpc-device_id", porteInfo.getDeviceID()), Ky.r0.a("x-rpc-device_fp", java.net.URLEncoder.encode(com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.getDeviceFp(), "utf-8")), Ky.r0.a("x-rpc-device_name", java.net.URLEncoder.encode(porteInfo.getDeviceName(), "utf-8")), Ky.r0.a("x-rpc-device_model", java.net.URLEncoder.encode(porteInfo.getDeviceModel(), "utf-8")), Ky.r0.a("x-rpc-sys_version", java.net.URLEncoder.encode(porteInfo.getDeviceOs(), "utf-8")), Ky.r0.a("x-rpc-game_biz", java.net.URLEncoder.encode(porteInfo.getGameBiz(), "utf-8")), Ky.r0.a("x-rpc-app_version", java.net.URLEncoder.encode(porteInfo.getAppVersion(), "utf-8")), Ky.r0.a("x-rpc-sdk_version", "2.44.0"), Ky.r0.a("x-rpc-lifecycle_id", porteInfo.getLifecycleId()), Ky.r0.a("x-rpc-account_version", "2.44.0")});
        if (autoTest) {
            mapJ0.put("x-rpc-auto_test", "true");
        }
        return Ny.o0.F0(mapJ0);
    }

    public final void setAutoTest(boolean z) {
        autoTest = z;
    }

    public final void setEnv(@D60.l com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        kotlin.jvm.internal.K.p(porteEnv, "env");
        int i = com.mihoyo.platform.account.sdk.network.RequestUtils.WhenMappings.$EnumSwitchMapping$0[porteEnv.ordinal()];
        java.lang.String str = SALT_DEV;
        switch (i) {
            case 1:
            case 3:
                break;
            case 2:
            case 4:
            case 5:
            case 6:
                str = SALT_PROD;
                break;
            default:
                throw new Ky.J();
        }
        salt = str;
    }

    @D60.l
    public final Q10.F createBody(@D60.m java.lang.String str) {
        if (str == null) {
            str = "";
        }
        return Q10.F.Companion.h(str, Q10.z.i.d("application/json; charset=utf-8"));
    }
}
