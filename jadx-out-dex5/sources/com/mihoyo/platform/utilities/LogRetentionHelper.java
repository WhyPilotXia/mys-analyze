package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LogRetentionHelper {

    @D60.l
    public static final java.lang.String H5LOG_TOPIC_COMBO_MINOR = "plat_explog_sdk_v2_minor";

    @D60.l
    public static final java.lang.String LRSAG = "lrsag";

    @D60.l
    public static final java.lang.String LRSAG_HEADER = "x-rpc-lrsag";
    public static final int REPORT_DISK_CACHE_SIZE_DEFAULT = 2000;
    public static final int REPORT_DISK_CACHE_SIZE_MINOR = 0;
    public static final int REPORT_MEM_CACHE_SIZE_DEFAULT = 30;
    public static final int REPORT_MEM_CACHE_SIZE_MINOR = 100;

    @D60.l
    public static final com.mihoyo.platform.utilities.LogRetentionHelper INSTANCE = new com.mihoyo.platform.utilities.LogRetentionHelper();

    @D60.l
    private static com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag lrsag = com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag.DEFAULT;

    public enum Lrsag {
        DEFAULT(0),
        MINOR(1);


        @D60.l
        public static final com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag.Companion Companion = new com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag.Companion(null);
        private final int code;

        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.l
            public final com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag fromString(@D60.m java.lang.String str) {
                return kotlin.jvm.internal.K.g(str, "1") ? com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag.MINOR : com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag.DEFAULT;
            }

            private Companion() {
            }
        }

        Lrsag(int i) {
            this.code = i;
        }

        public final int getCode() {
            return this.code;
        }
    }

    private LogRetentionHelper() {
    }

    @D60.l
    public final java.lang.String addLrsagQueryIfMinor(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        return isMinor() ? com.mihoyo.platform.utilities.URLUtils.addURLQuery$default(com.mihoyo.platform.utilities.URLUtils.INSTANCE, str, LRSAG, java.lang.String.valueOf(lrsag.getCode()), false, null, 24, null) : str;
    }

    @D60.l
    public final com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag getLrsag() {
        return lrsag;
    }

    public final boolean isMinor() {
        return lrsag == com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag.MINOR;
    }

    public final void resetLrsag() {
        lrsag = com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag.DEFAULT;
    }

    public final void setLrsag(@D60.l com.mihoyo.platform.utilities.LogRetentionHelper.Lrsag lrsag2) {
        kotlin.jvm.internal.K.p(lrsag2, "value");
        lrsag = lrsag2;
    }

    public final void setLrsagCookie(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        com.mihoyo.platform.utilities.URLUtils.INSTANCE.setCookieOnSecondDomain(Ny.n0.k(Ky.r0.a(LRSAG, java.lang.String.valueOf(lrsag.getCode()))), str);
    }
}
