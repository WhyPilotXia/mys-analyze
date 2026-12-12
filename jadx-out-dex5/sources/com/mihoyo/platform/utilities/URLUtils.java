package com.mihoyo.platform.utilities;

@kotlin.jvm.internal.r0({"SMAP\nURLUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URLUtils.kt\ncom/mihoyo/platform/utilities/URLUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,143:1\n215#2,2:144\n215#2,2:146\n*S KotlinDebug\n*F\n+ 1 URLUtils.kt\ncom/mihoyo/platform/utilities/URLUtils\n*L\n111#1:144,2\n134#1:146,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class URLUtils {

    @D60.l
    public static final com.mihoyo.platform.utilities.URLUtils INSTANCE = new com.mihoyo.platform.utilities.URLUtils();

    private URLUtils() {
    }

    public static /* synthetic */ java.lang.String addURLQuery$default(com.mihoyo.platform.utilities.URLUtils uRLUtils, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            function0 = null;
        }
        return uRLUtils.addURLQuery(str, str2, str3, z2, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:4:0x0011, B:7:0x001e, B:9:0x0024, B:11:0x002a, B:14:0x0031, B:16:0x003b, B:19:0x0042, B:21:0x0048, B:23:0x0061), top: B:27:0x0011 }] */
    @D60.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.String addURLQuery(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, boolean z, @D60.m kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        android.net.Uri uri;
        java.lang.String scheme;
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, "key");
        kotlin.jvm.internal.K.p(str3, "value");
        if (function0 != null) {
            try {
                if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
                    if (!JA.P.O3(str) && !JA.P.O3(str2) && !JA.P.O3(str3) && (scheme = (uri = android.net.Uri.parse(str)).getScheme()) != null && scheme.length() != 0) {
                        if (uri.getQueryParameter(str2) == null) {
                            java.lang.String string = uri.buildUpon().appendQueryParameter(str2, str3).build().toString();
                            kotlin.jvm.internal.K.o(string, "{\n                val ne….toString()\n            }");
                            str = string;
                        } else if (z) {
                            str = replaceQueryParamIfExist(str, str2, str3);
                        }
                    }
                }
            } catch (java.lang.Throwable unused) {
            }
        }
        return str;
    }

    @D60.l
    public final java.lang.String replaceQueryParamIfExist(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        android.net.Uri uri;
        java.lang.String scheme;
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, "key");
        kotlin.jvm.internal.K.p(str3, "newValue");
        if (JA.P.O3(str) || (scheme = (uri = android.net.Uri.parse(str)).getScheme()) == null || scheme.length() == 0 || uri.getQueryParameters(str2).isEmpty()) {
            return str;
        }
        android.net.Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (java.lang.String str4 : uri.getQueryParameterNames()) {
            java.util.List<java.lang.String> queryParameters = uri.getQueryParameters(str4);
            if (kotlin.jvm.internal.K.g(str4, str2)) {
                builderClearQuery.appendQueryParameter(str4, str3);
            } else {
                java.util.Iterator<java.lang.String> it = queryParameters.iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str4, it.next());
                }
            }
        }
        java.lang.String string = builderClearQuery.build().toString();
        kotlin.jvm.internal.K.o(string, "builder.build().toString()");
        return string;
    }

    public final void setCookie(@D60.l java.util.Map<java.lang.String, java.lang.String> map, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(map, "cookieMap");
        kotlin.jvm.internal.K.p(str, "url");
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            cookieManager.setCookie(str, entry.getKey() + '=' + entry.getValue() + "; path=/; domain=.hoyoverse.com");
        }
        cookieManager.flush();
    }

    public final void setCookieOnSecondDomain(@D60.l java.util.Map<java.lang.String, java.lang.String> map, @D60.l java.lang.String str) {
        java.lang.String host;
        kotlin.jvm.internal.K.p(map, "cookieMap");
        kotlin.jvm.internal.K.p(str, "url");
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        try {
            host = new java.net.URL(str).getHost();
            kotlin.jvm.internal.K.o(host, "host");
            java.util.List listO5 = JA.P.o5(host, new java.lang.String[]{"."}, false, 0, 6, (java.lang.Object) null);
            if (listO5.size() >= 2) {
                host = Ny.S.p3(Ny.S.N5(listO5, 2), ".", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
            }
        } catch (java.lang.Exception unused) {
            host = str;
        }
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            cookieManager.setCookie(str, entry.getKey() + '=' + entry.getValue() + "; path=/; domain=." + host);
        }
        cookieManager.flush();
    }
}
