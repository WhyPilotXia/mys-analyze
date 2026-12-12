package Xs;

@kotlin.jvm.internal.r0({"SMAP\nRNImageUrl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RNImageUrl.kt\ncom/mihoyo/reactlibrary/custom/image/RNImageUrl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,315:1\n1869#2:316\n1869#2,2:317\n1870#2:319\n*S KotlinDebug\n*F\n+ 1 RNImageUrl.kt\ncom/mihoyo/reactlibrary/custom/image/RNImageUrl\n*L\n110#1:316\n112#1:317,2\n110#1:319\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {

    @D60.l
    public static final Xs.h.a q = new Xs.h.a(null);

    @D60.l
    public static final java.lang.String r = "auth_key";

    @D60.l
    public static final java.lang.String s = "cache_type";

    @D60.l
    public static final java.lang.String t = "image_url_path";

    @D60.l
    public static final java.lang.String u = "is_success";

    @D60.l
    public static final java.lang.String v = "error_code";

    @D60.l
    public static final java.lang.String w = "error_message";

    @D60.l
    public static final java.lang.String x = "file_ext";

    @D60.l
    public static final java.lang.String y = "file_size_range";

    @D60.m
    public final java.lang.String a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;

    @D60.l
    public final java.lang.String d;

    @D60.l
    public java.lang.String e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;

    @D60.m
    public java.lang.Exception k;

    @D60.m
    public vc.q l;
    public boolean m;
    public boolean n;

    @D60.m
    public tc.a o;
    public boolean p;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[tc.a.values().length];
            try {
                iArr[tc.a.LOCAL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[tc.a.RESOURCE_DISK_CACHE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[tc.a.DATA_DISK_CACHE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[tc.a.MEMORY_CACHE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[tc.a.REMOTE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public h(@D60.m java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str2, "metricsId");
        kotlin.jvm.internal.K.p(str3, "page");
        kotlin.jvm.internal.K.p(str4, e60.C0805v.i);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = "";
        this.g = android.os.SystemClock.elapsedRealtime();
    }

    public static /* synthetic */ Xs.h f(Xs.h hVar, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = hVar.a;
        }
        if ((i & 2) != 0) {
            str2 = hVar.b;
        }
        if ((i & 4) != 0) {
            str3 = hVar.c;
        }
        if ((i & 8) != 0) {
            str4 = hVar.d;
        }
        return hVar.e(str, str2, str3, str4);
    }

    @D60.m
    public final java.lang.String a() {
        return this.a;
    }

    @D60.l
    public final java.lang.String b() {
        return this.b;
    }

    @D60.l
    public final java.lang.String c() {
        return this.c;
    }

    @D60.l
    public final java.lang.String d() {
        return this.d;
    }

    @D60.l
    public final Xs.h e(@D60.m java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str2, "metricsId");
        kotlin.jvm.internal.K.p(str3, "page");
        kotlin.jvm.internal.K.p(str4, e60.C0805v.i);
        return new Xs.h(str, str2, str3, str4);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Xs.h)) {
            return false;
        }
        Xs.h hVar = (Xs.h) obj;
        return kotlin.jvm.internal.K.g(this.a, hVar.a) && kotlin.jvm.internal.K.g(this.b, hVar.b) && kotlin.jvm.internal.K.g(this.c, hVar.c) && kotlin.jvm.internal.K.g(this.d, hVar.d);
    }

    @D60.m
    public final java.lang.String g() throws java.io.UnsupportedEncodingException {
        java.lang.String str = this.a;
        if (str == null || str.length() == 0 || !JA.P.n3(str, "auth_key", false, 2, (java.lang.Object) null)) {
            return str;
        }
        try {
            android.net.Uri uri = android.net.Uri.parse(str);
            if (uri.getQuery() == null || !uri.getQueryParameterNames().contains("auth_key")) {
                return str;
            }
            android.net.Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            java.util.Set<java.lang.String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.K.o(queryParameterNames, "getQueryParameterNames(...)");
            for (java.lang.String str2 : queryParameterNames) {
                if (!kotlin.jvm.internal.K.g(str2, "auth_key")) {
                    java.util.List<java.lang.String> queryParameters = uri.getQueryParameters(str2);
                    kotlin.jvm.internal.K.o(queryParameters, "getQueryParameters(...)");
                    java.util.Iterator<T> it = queryParameters.iterator();
                    while (it.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, (java.lang.String) it.next());
                    }
                }
            }
            java.lang.String strDecode = java.net.URLDecoder.decode(builderClearQuery.build().toString(), "UTF-8");
            android.util.Log.d("imageShow", "getCacheKeyUrl URL: " + strDecode + ", originUrl: " + str);
            return strDecode;
        } catch (java.lang.Exception e) {
            android.util.Log.e("imageShow", "Error processing URL: " + str + " e: " + e + org.eclipse.jgit.transport.M.c);
            return str;
        }
    }

    public final long h() {
        return this.g;
    }

    public int hashCode() {
        java.lang.String str = this.a;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final long i() {
        return this.j;
    }

    @D60.l
    public final java.lang.String j() {
        return this.e;
    }

    public final long k() {
        return this.f;
    }

    @D60.l
    public final java.lang.String l() {
        return this.b;
    }

    @D60.l
    public final java.lang.String m() {
        return this.c;
    }

    public final long n() {
        return this.i;
    }

    public final long o() {
        return this.h;
    }

    @D60.l
    public final java.lang.String p() {
        return this.d;
    }

    @D60.m
    public final java.lang.String q() {
        return this.a;
    }

    public final void r(boolean z, @D60.m tc.a aVar, @D60.m vc.q qVar) {
        this.o = aVar;
        this.n = z;
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        this.j = jElapsedRealtime;
        this.l = qVar;
        if (this.p) {
            return;
        }
        this.p = true;
        Ks.a aVar2 = Ks.a.a;
        java.lang.String str = this.b;
        long j = this.g;
        long j2 = this.h;
        long j3 = this.i;
        int i = aVar == null ? -1 : Xs.h.b.a[aVar.ordinal()];
        java.lang.String str2 = (i == 1 || i == 2 || i == 3) ? ds.C0726n0.d : i != 4 ? i != 5 ? "unknown" : "none" : "memory";
        java.lang.String str3 = this.c;
        java.lang.String str4 = this.d;
        java.lang.String str5 = this.e;
        java.lang.String strValueOf = java.lang.String.valueOf(this.n);
        long j4 = this.f;
        java.lang.String str6 = this.a;
        if (str6 == null) {
            str6 = "";
        }
        aVar2.c(str, new com.mihoyo.metrics.bean.ImageLoadMetricsData(j, j2, jElapsedRealtime, j3, null, null, str2, str3, str4, str5, strValueOf, com.mihoyo.metrics.bean.PlatformConstant.RN, j4, str6, 48, null));
    }

    public final void s(boolean z, @D60.m java.lang.Exception exc) {
        this.m = z;
        this.i = android.os.SystemClock.elapsedRealtime();
        this.k = exc;
    }

    public final void t() {
        this.h = android.os.SystemClock.elapsedRealtime();
    }

    @D60.l
    public java.lang.String toString() {
        return "RNImageUrl(url=" + this.a + ", metricsId=" + this.b + ", page=" + this.c + ", tag=" + this.d + ")";
    }

    public final void u(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.e = str;
    }

    public final void v(long j) {
        this.f = j;
    }

    public /* synthetic */ h(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
