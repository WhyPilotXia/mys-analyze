package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYTurboCookies")
@kotlin.jvm.internal.r0({"SMAP\nMHYTurboCookieModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYTurboCookieModule.kt\ncom/mihoyo/reactlibrary/custom/turbomodules/MHYTurboCookieModule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1374#2:291\n1460#2,5:292\n774#2:297\n865#2,2:298\n1869#2,2:300\n*S KotlinDebug\n*F\n+ 1 MHYTurboCookieModule.kt\ncom/mihoyo/reactlibrary/custom/turbomodules/MHYTurboCookieModule\n*L\n253#1:291\n253#1:292,5\n256#1:297\n256#1:298,2\n259#1:300,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboCookieModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCookiesSpec {

    @D60.l
    private final java.lang.String CLEAR_BY_NAME_NOT_SUPPORTED;

    @D60.l
    private final java.lang.String GET_ALL_NOT_SUPPORTED;
    private final boolean HTTP_ONLY_SUPPORTED;

    @D60.l
    private final java.lang.String INVALID_COOKIE_VALUES;

    @D60.l
    private final java.lang.String INVALID_DOMAINS;

    @D60.l
    private final java.lang.String INVALID_URL_MISSING_HTTP;
    private final boolean USES_LEGACY_STORE;

    @D60.l
    private final com.facebook.react.bridge.ReactApplicationContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboCookieModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.HTTP_ONLY_SUPPORTED = true;
        this.USES_LEGACY_STORE = false;
        this.INVALID_URL_MISSING_HTTP = "Invalid URL: It may be missing a protocol (ex. http:// or https://).";
        this.INVALID_COOKIE_VALUES = "Unable to add cookie - invalid values";
        this.GET_ALL_NOT_SUPPORTED = "Get all cookies not supported for Android (iOS only)";
        this.CLEAR_BY_NAME_NOT_SUPPORTED = "Cannot remove a single cookie by name on Android";
        this.INVALID_DOMAINS = "Cookie URL host %s and domain %s mismatched. The cookie won't set correctly.";
    }

    private final java.text.DateFormat RFC1123dateFormatter() {
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", java.util.Locale.US);
        simpleDateFormat.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private final void addCookies(final java.lang.String str, java.lang.String str2) {
        getMCookieManager().setCookie(str, str2, new android.webkit.ValueCallback() { // from class: Zs.b
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(java.lang.Object obj) {
                com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboCookieModule.addCookies$lambda$0(str, (java.lang.Boolean) obj);
            }
        });
        getMCookieManager().flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCookies$lambda$0(java.lang.String str, java.lang.Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        at.f.a.b("MHYTurboCookie", "Failed to set cookie for URL: " + str);
    }

    private final com.facebook.react.bridge.WritableMap createCookieData(java.net.HttpCookie httpCookie) {
        java.lang.String date;
        com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
        kotlin.jvm.internal.K.o(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putString("name", httpCookie.getName());
        writableMapCreateMap.putString("value", httpCookie.getValue());
        writableMapCreateMap.putString("domain", httpCookie.getDomain());
        writableMapCreateMap.putString("path", httpCookie.getPath());
        writableMapCreateMap.putBoolean(g40.InterfaceC0959a.a4, httpCookie.getSecure());
        if (this.HTTP_ONLY_SUPPORTED) {
            writableMapCreateMap.putBoolean("httpOnly", httpCookie.isHttpOnly());
        }
        long maxAge = httpCookie.getMaxAge();
        if (maxAge > 0 && (date = formatDate(new java.util.Date(maxAge))) != null && date.length() > 0) {
            writableMapCreateMap.putString(g40.InterfaceC0959a.c4, date);
        }
        return writableMapCreateMap;
    }

    private final com.facebook.react.bridge.WritableMap createCookieList(java.lang.String str) {
        com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
        kotlin.jvm.internal.K.o(writableMapCreateMap, "createMap(...)");
        if (str.length() > 0) {
            java.util.List listO5 = JA.P.o5(str, new java.lang.String[]{";"}, false, 0, 6, (java.lang.Object) null);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.Iterator it = listO5.iterator();
            while (it.hasNext()) {
                java.util.List<java.net.HttpCookie> list = java.net.HttpCookie.parse((java.lang.String) it.next());
                kotlin.jvm.internal.K.o(list, "parse(...)");
                Ny.M.r0(arrayList, Ny.S.v2(list));
            }
            java.util.ArrayList<java.net.HttpCookie> arrayList2 = new java.util.ArrayList();
            for (java.lang.Object obj : arrayList) {
                java.net.HttpCookie httpCookie = (java.net.HttpCookie) obj;
                java.lang.String name = httpCookie.getName();
                kotlin.jvm.internal.K.o(name, "getName(...)");
                if (name.length() > 0) {
                    java.lang.String value = httpCookie.getValue();
                    kotlin.jvm.internal.K.o(value, "getValue(...)");
                    if (value.length() > 0) {
                        arrayList2.add(obj);
                    }
                }
            }
            for (java.net.HttpCookie httpCookie2 : arrayList2) {
                com.facebook.react.bridge.WritableMap writableMapCreateCookieData = createCookieData(httpCookie2);
                java.lang.String name2 = httpCookie2.getName();
                kotlin.jvm.internal.K.o(name2, "getName(...)");
                writableMapCreateMap.putMap(name2, writableMapCreateCookieData);
            }
        }
        return writableMapCreateMap;
    }

    private final java.text.DateFormat dateFormatter() {
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ", java.util.Locale.US);
        simpleDateFormat.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private final java.lang.String formatDate(java.util.Date date) {
        return formatDate(date, false);
    }

    private final android.webkit.CookieManager getMCookieManager() {
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        kotlin.jvm.internal.K.o(cookieManager, "getInstance(...)");
        return cookieManager;
    }

    private final java.net.HttpCookie makeHTTPCookieObject(java.lang.String str, com.facebook.react.bridge.ReadableMap readableMap) throws java.lang.Exception {
        java.util.Date date;
        try {
            java.lang.String host = new java.net.URL(str).getHost();
            if (host == null || host.length() == 0) {
                throw new java.lang.Exception(this.INVALID_URL_MISSING_HTTP);
            }
            java.net.HttpCookie httpCookie = new java.net.HttpCookie(readableMap.getString("name"), readableMap.getString("value"));
            java.lang.String string = readableMap.getString("domain");
            if (string == null || string.length() == 0) {
                httpCookie.setDomain(host);
            } else {
                if (JA.K.J2(string, ".", false, 2, (java.lang.Object) null)) {
                    string = string.substring(1);
                    kotlin.jvm.internal.K.o(string, "substring(...)");
                }
                if (!JA.P.n3(host, string, false, 2, (java.lang.Object) null) && !kotlin.jvm.internal.K.g(host, string)) {
                    kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
                    java.lang.String str2 = java.lang.String.format(this.INVALID_DOMAINS, java.util.Arrays.copyOf(new java.lang.Object[]{host, string}, 2));
                    kotlin.jvm.internal.K.o(str2, "format(...)");
                    throw new java.lang.Exception(str2);
                }
                httpCookie.setDomain(string);
            }
            java.lang.String string2 = readableMap.getString("path");
            if (string2 != null && string2.length() > 0) {
                httpCookie.setPath(readableMap.getString("path"));
            }
            java.lang.String string3 = readableMap.getString(g40.InterfaceC0959a.c4);
            if (string3 != null && string3.length() > 0 && (date = parseDate(string3)) != null) {
                httpCookie.setMaxAge(date.getTime());
            }
            if (readableMap.hasKey(g40.InterfaceC0959a.a4) && readableMap.getBoolean(g40.InterfaceC0959a.a4)) {
                httpCookie.setSecure(true);
            }
            if (this.HTTP_ONLY_SUPPORTED && readableMap.hasKey("httpOnly") && readableMap.getBoolean("httpOnly")) {
                httpCookie.setHttpOnly(true);
            }
            return httpCookie;
        } catch (java.lang.Exception unused) {
            throw new java.lang.Exception(this.INVALID_URL_MISSING_HTTP);
        }
    }

    private final java.util.Date parseDate(java.lang.String str) {
        return parseDate(str, false);
    }

    private final java.lang.String toRFC6265string(java.net.HttpCookie httpCookie) {
        java.lang.String date;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(httpCookie.getName());
        sb.append('=');
        sb.append(httpCookie.getValue());
        if (!httpCookie.hasExpired()) {
            long maxAge = httpCookie.getMaxAge();
            if (maxAge > 0 && (date = formatDate(new java.util.Date(maxAge), true)) != null && date.length() != 0) {
                sb.append("; expires=");
                sb.append(date);
            }
        }
        java.lang.String domain = httpCookie.getDomain();
        if (domain != null && domain.length() != 0) {
            sb.append("; domain=");
            sb.append(httpCookie.getDomain());
        }
        java.lang.String path = httpCookie.getPath();
        if (path != null && path.length() != 0) {
            sb.append("; path=");
            sb.append(httpCookie.getPath());
        }
        if (httpCookie.getSecure()) {
            sb.append("; secure");
        }
        if (this.HTTP_ONLY_SUPPORTED && httpCookie.isHttpOnly()) {
            sb.append("; httponly");
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        return string;
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCookiesSpec
    @D60.m
    public com.facebook.react.bridge.WritableMap getCookies(@D60.m java.lang.String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            java.lang.String cookie = getMCookieManager().getCookie(str);
            kotlin.jvm.internal.K.m(cookie);
            return createCookieList(cookie);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return com.facebook.react.bridge.Arguments.createMap();
        }
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCookiesSpec
    public void getCookiesUseWebKit(@D60.m java.lang.String str, @D60.m com.facebook.react.bridge.Promise promise) {
        at.f.a.a("MHYTurboCookie", "getCookiesUseWebKit is not supported on Android");
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboCookiesSpec
    public boolean setCookie(@D60.m java.lang.String str, @D60.m com.facebook.react.bridge.ReadableMap readableMap, @D60.m java.lang.Boolean bool) {
        if (str != null) {
            try {
                if (str.length() != 0 && readableMap != null) {
                    getMCookieManager().setAcceptCookie(true);
                    java.lang.String rFC6265string = toRFC6265string(makeHTTPCookieObject(str, readableMap));
                    if (rFC6265string.length() == 0) {
                        return false;
                    }
                    addCookies(str, rFC6265string);
                    return true;
                }
            } catch (java.lang.Exception unused) {
            }
        }
        return false;
    }

    private final java.lang.String formatDate(java.util.Date date, boolean z) {
        try {
            return (z ? RFC1123dateFormatter() : dateFormatter()).format(date);
        } catch (java.lang.Exception e) {
            java.lang.String message = e.getMessage();
            if (message == null) {
                message = "Unable to format date";
            }
            android.util.Log.i("Cookies", message);
            return null;
        }
    }

    private final java.util.Date parseDate(java.lang.String str, boolean z) {
        try {
            return (z ? RFC1123dateFormatter() : dateFormatter()).parse(str);
        } catch (java.lang.Exception e) {
            java.lang.String message = e.getMessage();
            if (message == null) {
                message = "Unable to parse date";
            }
            android.util.Log.i("Cookies", message);
            return null;
        }
    }
}
