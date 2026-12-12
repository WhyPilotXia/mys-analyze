package H20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public static final C20.h a;

    static {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        linkedHashMap.put(".tgz", ".tar");
        linkedHashMap.put(".taz", ".tar");
        linkedHashMap.put(".svgz", ".svg");
        linkedHashMap.put(".cpgz", ".cpio");
        linkedHashMap.put(".wmz", ".wmf");
        linkedHashMap.put(".emz", ".emf");
        linkedHashMap.put(".gz", "");
        linkedHashMap.put(".z", "");
        linkedHashMap.put("-gz", "");
        linkedHashMap.put("-z", "");
        linkedHashMap.put("_z", "");
        a = new C20.h(linkedHashMap, ".gz");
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
