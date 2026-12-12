package at;

@kotlin.jvm.internal.r0({"SMAP\nCacheKeyGlideUrl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheKeyGlideUrl.kt\ncom/mihoyo/reactlibrary/custom/utils/CacheKeyGlideUrl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1869#2:66\n1869#2,2:67\n1870#2:69\n*S KotlinDebug\n*F\n+ 1 CacheKeyGlideUrl.kt\ncom/mihoyo/reactlibrary/custom/utils/CacheKeyGlideUrl\n*L\n50#1:66\n52#1:67,2\n50#1:69\n*E\n"})
/* renamed from: at.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0517a extends Ac.g {

    @D60.l
    public static final at.C0517a.C0086a l = new at.C0517a.C0086a(null);

    @D60.l
    public static final java.lang.String m = "auth_key";

    @D60.l
    public final java.lang.String k;

    /* renamed from: at.a$a, reason: collision with other inner class name */
    public static final class C0086a {
        public /* synthetic */ C0086a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0086a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0517a(@D60.l java.lang.String str) {
        super(str);
        kotlin.jvm.internal.K.p(str, "mUrl");
        this.k = str;
    }

    @D60.l
    public java.lang.String a() throws java.io.UnsupportedEncodingException {
        java.lang.String strH = h();
        return strH == null ? this.k : strH;
    }

    public final java.lang.String h() throws java.io.UnsupportedEncodingException {
        java.lang.String str = this.k;
        if (str.length() == 0 || !JA.P.n3(str, "auth_key", false, 2, (java.lang.Object) null)) {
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
            at.f.a.a("FastImageViewManager", "getCacheKeyUrl URL: " + strDecode + ", originUrl: " + str);
            return strDecode;
        } catch (java.lang.Exception e) {
            at.f.a.b("FastImageViewManager", "Error processing URL: " + str + " e: " + e + org.eclipse.jgit.transport.M.c);
            return str;
        }
    }

    @D60.l
    public final java.lang.String i() {
        return this.k;
    }
}
