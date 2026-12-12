package Mt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final Mt.b a = new Mt.b();

    @D60.l
    public static final com.google.gson.Gson b = new com.google.gson.Gson();

    public final void a(java.util.Map<java.lang.String, java.lang.Object> map) {
        It.b bVarE;
        java.lang.String strB = b(map);
        if (strB.length() <= 0 || (bVarE = It.c.d().e()) == null) {
            return;
        }
        bVarE.a(strB);
    }

    public final java.lang.String b(java.lang.Object obj) {
        try {
            java.lang.String json = b.toJson(obj);
            return json == null ? "" : json;
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    public final void c(@D60.m java.lang.Integer num, @D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.lang.String str4) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(Mt.c.b, Mt.c.f);
        linkedHashMap.put(Mt.a.e, java.lang.Integer.valueOf(num == null ? K60.a.K : num.intValue()));
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put(Mt.a.b, str3);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("message", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("data", str2);
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put(Mt.a.f, str4);
        a(linkedHashMap);
    }

    public final void d(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(Mt.c.b, Mt.c.e);
        linkedHashMap.put(Mt.e.c, Mt.f.d);
        f(str, linkedHashMap, str2);
    }

    public final void e(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(Mt.c.b, Mt.c.e);
        linkedHashMap.put(Mt.e.c, Mt.f.c);
        f(str, linkedHashMap, str2);
    }

    public final void f(java.lang.String str, java.util.Map<java.lang.String, java.lang.Object> map, java.lang.String str2) {
        if (str != null) {
            map.put("pay_channel", str);
        }
        if (str2 != null) {
            map.put(Mt.e.d, str2);
        }
        a(map);
    }

    public final void g(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(Mt.c.b, Mt.c.e);
        linkedHashMap.put(Mt.e.c, Mt.f.b);
        f(str, linkedHashMap, str2);
    }

    public final void h(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(Mt.c.b, Mt.c.c);
        if (str != null) {
            linkedHashMap.put(Mt.g.b, str);
        }
        if (str2 != null) {
            linkedHashMap.put(Mt.g.c, str2);
        }
        a(linkedHashMap);
    }

    public final void i(@D60.m java.lang.String str, @D60.m java.lang.String str2) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(Mt.c.b, Mt.c.d);
        if (str != null) {
            linkedHashMap.put("pay_channel", str);
        }
        if (str2 != null) {
            linkedHashMap.put(Mt.h.c, str2);
        }
        a(linkedHashMap);
    }
}
