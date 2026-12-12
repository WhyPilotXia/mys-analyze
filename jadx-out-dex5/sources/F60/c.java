package F60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final java.util.Map<java.lang.String, java.util.List<java.lang.String>> a = java.util.Collections.unmodifiableMap(new java.util.HashMap());
    public static final java.lang.String b = "; ";
    public static final java.lang.String c = "Cookie";
    public static final java.lang.String d = "Cookie2";

    public static void a(F60.e.d dVar, java.net.HttpURLConnection httpURLConnection) throws java.io.IOException {
        java.util.HashSet hashSet;
        java.util.HashSet hashSet2;
        java.util.LinkedHashSet<java.lang.String> linkedHashSetC = c(dVar);
        java.util.HashSet hashSet3 = null;
        for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry : dVar.d0().get(b(dVar.a), a).entrySet()) {
            java.util.List<java.lang.String> value = entry.getValue();
            if (value != null && value.size() != 0) {
                java.lang.String key = entry.getKey();
                if ("Cookie".equals(key)) {
                    hashSet = hashSet3;
                    hashSet2 = linkedHashSetC;
                } else if ("Cookie2".equals(key)) {
                    hashSet2 = new java.util.HashSet();
                    hashSet = hashSet2;
                }
                hashSet2.addAll(value);
                hashSet3 = hashSet;
            }
        }
        if (linkedHashSetC.size() > 0) {
            httpURLConnection.addRequestProperty("Cookie", G60.f.k(linkedHashSetC, b));
        }
        if (hashSet3 == null || hashSet3.size() <= 0) {
            return;
        }
        httpURLConnection.addRequestProperty("Cookie2", G60.f.k(hashSet3, b));
    }

    public static java.net.URI b(java.net.URL url) throws java.io.IOException {
        try {
            return url.toURI();
        } catch (java.net.URISyntaxException e) {
            java.net.MalformedURLException malformedURLException = new java.net.MalformedURLException(e.getMessage());
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    public static java.util.LinkedHashSet<java.lang.String> c(E60.a.d dVar) {
        java.util.LinkedHashSet<java.lang.String> linkedHashSet = new java.util.LinkedHashSet<>();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : dVar.G().entrySet()) {
            linkedHashSet.add(entry.getKey() + "=" + entry.getValue());
        }
        return linkedHashSet;
    }

    public static void d(F60.e.d dVar, java.net.URL url, java.util.Map<java.lang.String, java.util.List<java.lang.String>> map) throws java.io.IOException {
        dVar.d0().put(b(url), map);
    }
}
