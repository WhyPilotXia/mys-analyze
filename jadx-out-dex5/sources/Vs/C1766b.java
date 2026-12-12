package vs;

@x0.v(parameters = 1)
/* renamed from: vs.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1766b extends Au.c {
    public static final int b = 0;

    @D60.l
    public static final vs.C1766b.a a = new vs.C1766b.a(null);

    @D60.l
    public static final java.lang.String[] c = {"^(.+\\.)*mihoyo\\.com$", "^(.+\\.)*mihayo\\.com$", "^(.+\\.)*mihoyomall\\.com$", "^(.+\\.)*mihoyogift(\\.)com$", "^(.+\\.)*miyoushe(\\.)com$"};

    @D60.l
    public static final java.lang.String[] d = {".mihoyo.com", ".mihayo.com", ".mihoyomall.com", ".mihoyogift.com", ".miyoushe.com"};

    @kotlin.jvm.internal.r0({"SMAP\nHyperionDomainFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionDomainFilter.kt\ncom/mihoyo/hyperion/web2/filter/HyperionDomainFilter$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,72:1\n12637#2,2:73\n*S KotlinDebug\n*F\n+ 1 HyperionDomainFilter.kt\ncom/mihoyo/hyperion/web2/filter/HyperionDomainFilter$Companion\n*L\n58#1:73,2\n*E\n"})
    /* renamed from: vs.b$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String[] a() {
            return vs.C1766b.d;
        }

        public final boolean b(@D60.m java.lang.String str) {
            if (str == null) {
                return false;
            }
            for (java.lang.String str2 : vs.C1766b.c) {
                if (java.util.regex.Pattern.matches(str2, str)) {
                    return true;
                }
            }
            return false;
        }

        public a() {
        }
    }

    @D60.l
    public Au.b.a a(@D60.l yu.h hVar, @D60.l java.lang.String str, @D60.l zu.e eVar) {
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(str, "jSJsonParamsBean");
        kotlin.jvm.internal.K.p(eVar, "method");
        java.lang.String url = hVar.hostWebView().getUrl();
        if (url == null) {
            url = "";
        }
        return (eh.a.c.g() && JA.K.J2(url, "file:///android_asset", false, 2, (java.lang.Object) null)) ? Au.b.a.b.b.b() : super.a(hVar, str, eVar);
    }

    public boolean c(@D60.m java.lang.String str) {
        return a.b(str);
    }
}
