package com.mihoyo.hyperion.web2;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class WebViewCrashManager {

    @D60.l
    public static final com.mihoyo.hyperion.web2.WebViewCrashManager a = new com.mihoyo.hyperion.web2.WebViewCrashManager();

    @D60.l
    public static final java.util.HashMap<java.lang.String, java.lang.Long> b = new java.util.HashMap<>();

    @D60.l
    public static final java.lang.String c = "WebViewCrash";
    public static boolean d = com.mihoyo.hyperion.manager.AppConfig.get().isOpenWebCrashFix();
    public static final int e = 8;

    @x0.v(parameters = 1)
    @androidx.annotation.Keep
    public static final class TrackBean {
        public static final int $stable = 0;

        @D60.l
        private final java.lang.String brand;

        @D60.l
        private final java.lang.String c_reason;
        private final long c_times;

        @D60.l
        private final java.lang.String device;

        @D60.l
        private final java.lang.String url;

        public TrackBean() {
            this(null, null, null, 0L, null, 31, null);
        }

        public static /* synthetic */ com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean copy$default(com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean trackBean, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, java.lang.String str4, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = trackBean.brand;
            }
            if ((i & 2) != 0) {
                str2 = trackBean.device;
            }
            java.lang.String str5 = str2;
            if ((i & 4) != 0) {
                str3 = trackBean.url;
            }
            java.lang.String str6 = str3;
            if ((i & 8) != 0) {
                j = trackBean.c_times;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                str4 = trackBean.c_reason;
            }
            return trackBean.copy(str, str5, str6, j2, str4);
        }

        @D60.l
        public final java.lang.String component1() {
            return this.brand;
        }

        @D60.l
        public final java.lang.String component2() {
            return this.device;
        }

        @D60.l
        public final java.lang.String component3() {
            return this.url;
        }

        public final long component4() {
            return this.c_times;
        }

        @D60.l
        public final java.lang.String component5() {
            return this.c_reason;
        }

        @D60.l
        public final com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, long j, @D60.l java.lang.String str4) {
            kotlin.jvm.internal.K.p(str, "brand");
            kotlin.jvm.internal.K.p(str2, "device");
            kotlin.jvm.internal.K.p(str3, "url");
            kotlin.jvm.internal.K.p(str4, "c_reason");
            return new com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean(str, str2, str3, j, str4);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean)) {
                return false;
            }
            com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean trackBean = (com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean) obj;
            return kotlin.jvm.internal.K.g(this.brand, trackBean.brand) && kotlin.jvm.internal.K.g(this.device, trackBean.device) && kotlin.jvm.internal.K.g(this.url, trackBean.url) && this.c_times == trackBean.c_times && kotlin.jvm.internal.K.g(this.c_reason, trackBean.c_reason);
        }

        @D60.l
        public final java.lang.String getBrand() {
            return this.brand;
        }

        @D60.l
        public final java.lang.String getC_reason() {
            return this.c_reason;
        }

        public final long getC_times() {
            return this.c_times;
        }

        @D60.l
        public final java.lang.String getDevice() {
            return this.device;
        }

        @D60.l
        public final java.lang.String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (((((((this.brand.hashCode() * 31) + this.device.hashCode()) * 31) + this.url.hashCode()) * 31) + java.lang.Long.hashCode(this.c_times)) * 31) + this.c_reason.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "TrackBean(brand=" + this.brand + ", device=" + this.device + ", url=" + this.url + ", c_times=" + this.c_times + ", c_reason=" + this.c_reason + ")";
        }

        public TrackBean(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, long j, @D60.l java.lang.String str4) {
            kotlin.jvm.internal.K.p(str, "brand");
            kotlin.jvm.internal.K.p(str2, "device");
            kotlin.jvm.internal.K.p(str3, "url");
            kotlin.jvm.internal.K.p(str4, "c_reason");
            this.brand = str;
            this.device = str2;
            this.url = str3;
            this.c_times = j;
            this.c_reason = str4;
        }

        public /* synthetic */ TrackBean(java.lang.String str, java.lang.String str2, java.lang.String str3, long j, java.lang.String str4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? "" : str4);
        }
    }

    public final boolean a(@D60.m android.webkit.WebView webView, @D60.m android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        return d;
    }

    public final boolean b() {
        return d;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Long> c() {
        return b;
    }

    @D60.l
    public final java.lang.String d() {
        return c;
    }

    public final void e(@D60.l java.lang.String str, @D60.m android.webkit.RenderProcessGoneDetail renderProcessGoneDetail, @D60.l kotlin.jvm.functions.Function1<? super java.lang.Long, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        java.util.HashMap<java.lang.String, java.lang.Long> map = b;
        java.lang.Long l = map.get(str);
        long jLongValue = (l != null ? l.longValue() : 0L) + 1;
        map.put(str, java.lang.Long.valueOf(jLongValue));
        g(str, renderProcessGoneDetail, jLongValue);
        function1.invoke(java.lang.Long.valueOf(jLongValue));
    }

    public final void f(boolean z) {
        d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(@D60.l java.lang.String str, @D60.m android.webkit.RenderProcessGoneDetail renderProcessGoneDetail, long j) {
        java.lang.String str2;
        kotlin.jvm.internal.K.p(str, "url");
        if (renderProcessGoneDetail != null) {
            try {
                str2 = renderProcessGoneDetail.didCrash() ? "webCrash" : "sysCrash";
            } catch (java.lang.Exception unused) {
                return;
            }
        }
        java.lang.String str3 = str2;
        Re.u uVar = Re.u.a;
        com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean trackBean = new com.mihoyo.hyperion.web2.WebViewCrashManager.TrackBean(uVar.j(), uVar.u(), str, j, str3);
        nq.r.z(new nq.g0("ProcessCrash", (java.lang.String) null, "Tech", (java.lang.Integer) null, (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("tech_info", Me.e.b().toJson(trackBean))}), (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4058, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        aq.a.e("webview_crash", Ny.o0.M(new Ky.V[]{Ky.r0.a("brand", trackBean.getBrand()), Ky.r0.a("device", trackBean.getDevice()), Ky.r0.a("c_times", java.lang.String.valueOf(trackBean.getC_times())), Ky.r0.a("c_reason", trackBean.getC_reason()), Ky.r0.a("url", trackBean.getUrl())}), new java.util.HashMap());
    }
}
