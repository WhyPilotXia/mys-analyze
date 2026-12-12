package E20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d {
    public static final C20.h a;

    static {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(".tar.bz2", ".tar");
        linkedHashMap.put(".tbz2", ".tar");
        linkedHashMap.put(".tbz", ".tar");
        linkedHashMap.put(".bz2", "");
        linkedHashMap.put(".bz", "");
        a = new C20.h(linkedHashMap, ".bz2");
    }

    public static java.lang.String a(java.lang.String str) {
        return a.a(str);
    }

    public static java.lang.String b(java.lang.String str) {
        return a.b(str);
    }

    public static boolean c(java.lang.String str) {
        return a.c(str);
    }
}
