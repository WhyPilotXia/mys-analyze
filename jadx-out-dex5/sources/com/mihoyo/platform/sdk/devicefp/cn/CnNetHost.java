package com.mihoyo.platform.sdk.devicefp.cn;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CnNetHost implements com.mihoyo.platform.sdk.devicefp.IHostProvider {

    @D60.l
    private static final java.lang.String DEV_HOST = "https://devop-data-takumi.mihoyo.com";

    @D60.l
    private static final java.lang.String LOG_TAG = "CnNetHostLog";

    @D60.l
    private static final java.lang.String PRE_HOST = "https://pre-op-data-takumi.mihoyo.com";

    @D60.l
    private static final java.lang.String PTS_HOST = "https://ptsop-data-takumi.mihoyo.com";

    @D60.l
    private static final java.lang.String RELEASE_HOST = "https://public-data-api.mihoyo.com";

    @D60.l
    public static final com.mihoyo.platform.sdk.devicefp.cn.CnNetHost INSTANCE = new com.mihoyo.platform.sdk.devicefp.cn.CnNetHost();

    @D60.l
    private static com.mihoyo.platform.sdk.devicefp.Env env = com.mihoyo.platform.sdk.devicefp.Env.DEV;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.sdk.devicefp.Env.values().length];
            try {
                iArr[com.mihoyo.platform.sdk.devicefp.Env.DEV.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.sdk.devicefp.Env.PTS.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.sdk.devicefp.Env.PRE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.sdk.devicefp.Env.RELEASE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CnNetHost() {
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IHostProvider
    @D60.l
    public com.mihoyo.platform.sdk.devicefp.Env getEnv() {
        return env;
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IHostProvider
    @D60.l
    public java.lang.String getHost() {
        int i = com.mihoyo.platform.sdk.devicefp.cn.CnNetHost.WhenMappings.$EnumSwitchMapping$0[getEnv().ordinal()];
        if (i == 1) {
            return DEV_HOST;
        }
        if (i == 2) {
            return PTS_HOST;
        }
        if (i == 3) {
            return PRE_HOST;
        }
        if (i == 4) {
            return RELEASE_HOST;
        }
        android.util.Log.e(LOG_TAG, "Unrecognised env: " + getEnv().name() + ", use dev instead");
        return DEV_HOST;
    }

    @Override // com.mihoyo.platform.sdk.devicefp.IHostProvider
    public void setEnv(@D60.l com.mihoyo.platform.sdk.devicefp.Env env2) {
        kotlin.jvm.internal.K.p(env2, "<set-?>");
        env = env2;
    }
}
