package G60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    public static java.lang.String a(java.lang.String str) {
        return str != null ? str.toLowerCase(java.util.Locale.ENGLISH) : "";
    }

    public static java.lang.String b(java.lang.String str) {
        return a(str).trim();
    }

    public static java.lang.String c(java.lang.String str, boolean z) {
        return z ? a(str) : b(str);
    }
}
