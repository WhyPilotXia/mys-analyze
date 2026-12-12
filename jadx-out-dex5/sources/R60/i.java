package R60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public static R60.b a;

    static {
        T60.j jVarN = R60.e.n();
        if (jVarN != null) {
            a = jVarN.b();
            return;
        }
        org.slf4j.helpers.p.b("Failed to find provider");
        org.slf4j.helpers.p.b("Defaulting to BasicMarkerFactory.");
        a = new org.slf4j.helpers.d();
    }

    public static R60.h a(java.lang.String str) {
        return a.c(str);
    }

    public static R60.b b() {
        return a;
    }

    public static R60.h c(java.lang.String str) {
        return a.a(str);
    }
}
